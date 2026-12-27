package ru.horror.deadnun.entity;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Монахиня всегда одна. Она разыгрывает один сценарий и сама исчезает. */
public final class DeadNunEntity extends Monster {
   private static final EntityDataAccessor<Integer> PREY_ID = SynchedEntityData.defineId(DeadNunEntity.class, EntityDataSerializers.INT);
   private static final EntityDataAccessor<Integer> MOOD = SynchedEntityData.defineId(DeadNunEntity.class, EntityDataSerializers.INT);
   private static final EntityDataAccessor<Integer> VICTIM = SynchedEntityData.defineId(DeadNunEntity.class, EntityDataSerializers.INT);

   // позы (их понимает модель)
   public static final int IDLE = 0;
   public static final int GRAB = 1;
   public static final int SCREAM = 3;
   public static final int HIDE = 5;
   public static final int STALK = 8;
   public static final int HUNT = 9;
   public static final int KNOCKING = 4;
   public static final int WAVE = 10;

   // сценарии
   public static final int WATCH = 0;   // стоит вдали, исчезает, когда на неё смотришь
   public static final int CREEP = 1;   // подкрадывается, пока не смотришь, потом скример
   public static final int BEHIND = 2;  // стоит прямо за спиной, скример, когда обернёшься
   public static final int FEAST = 3;   // утаскивает животное хвостом
   public static final int CHASE = 4;   // скример и короткая погоня
   public static final int SCARE = 5;   // сразу скример (после кошмара)
   public static final int KNOCK = 6;   // стучит в двери и окна дома
   public static final int WINDOW = 7;  // машет в окно и смеётся

   public static final int TREE = 8;   // прыгает по деревьям
   public static final int LEAP = 11;
   public static final int HANG = 9;   // свисает с потолка вниз головой
   public static final int HANGING = 12;
   private static final EntityDataAccessor<BlockPos> ANCHOR = SynchedEntityData.defineId(DeadNunEntity.class, EntityDataSerializers.BLOCK_POS);
   private static final EntityDataAccessor<Integer> SCARE_KIND = SynchedEntityData.defineId(DeadNunEntity.class, EntityDataSerializers.INT);
   public int screamTicks;
   private int lastKind = -1;
   private BlockPos perch;
   private Vec3 jumpFrom;
   private int jumps;
   private static final int SCARE_TICKS = 24;
   private static final int CHASE_TICKS = 20 * 20;
   private static WeakReference<DeadNunEntity> active = new WeakReference<>(null);

   private int scenario = -1;
   private UUID victim;
   private int age;
   private int phaseTicks;
   private int watched;
   private int unwatched;
   private int hits;
   private boolean chaseAfterScare;
   private boolean tall;
   public float stand;
   public float standOld;
   public int grabTicks;
   private BlockPos house;
   private int rounds;
   private int noticed;
   public int knockTicks;
   private Vec3 grabFrom = Vec3.ZERO;

   public DeadNunEntity(EntityType<? extends DeadNunEntity> type, Level level) {
      super(type, level);
   }

   public static AttributeSupplier.Builder createAttributes() {
      return Monster.createMonsterAttributes()
         .add(Attributes.MAX_HEALTH, 52.0)
         .add(Attributes.MOVEMENT_SPEED, 0.26)
         .add(Attributes.ATTACK_DAMAGE, 5.0)
         .add(Attributes.FOLLOW_RANGE, 48.0)
         .add(Attributes.KNOCKBACK_RESISTANCE, 0.65);
   }

   /** Есть ли уже монахиня в этом мире. */
   public static boolean isPresent(net.minecraft.server.MinecraftServer server) {
      DeadNunEntity nun = active.get();
      return nun != null && !nun.isRemoved() && nun.getServer() == server;
   }

   @Override
   protected void registerGoals() {
      this.goalSelector.addGoal(0, new FloatGoal(this));
      this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.1, true));
   }

   @Override
   protected void defineSynchedData() {
      super.defineSynchedData();
      this.entityData.define(PREY_ID, -1);
      this.entityData.define(MOOD, IDLE);
      this.entityData.define(VICTIM, -1);
      this.entityData.define(ANCHOR, BlockPos.ZERO);
      this.entityData.define(SCARE_KIND, 0);
   }

   public int getMood() {
      return this.entityData.get(MOOD);
   }

   public int getPreyId() {
      return this.entityData.get(PREY_ID);
   }

   public int getVictimId() {
      return this.entityData.get(VICTIM);
   }

   @Override
   public boolean shouldBeSaved() {
      return false;
   }

   public void start(int scenario, Player player) {
      this.scenario = scenario;
      this.victim = player.getUUID();
      this.entityData.set(VICTIM, player.getId());
      this.face(player.position());
      if ((scenario == KNOCK || scenario == WINDOW) && !this.goToHouse(player)) {
         this.scenario = WATCH;
      }
      if (scenario == TREE) {
         this.perch = NunTrees.find((ServerLevel)this.level(), player, null);
         if (this.perch == null) {
            this.scenario = WATCH;
         }
      }
      if (scenario == HANG) {
         BlockPos top = NunCeiling.find((ServerLevel)this.level(), player);
         if (top == null) {
            this.scenario = WATCH;
         } else {
            this.setNoGravity(true);
            this.teleportTo(top.getX() + 0.5, top.getY() - 2.2, top.getZ() + 0.5);
            this.entityData.set(ANCHOR, top);
         }
      }
      if (this.scenario == HANG) {
         this.pose(HANGING);
      } else if (this.scenario == TREE) {
         this.setNoGravity(true);
         this.noPhysics = true;
         this.teleportTo(this.perch.getX() + 0.5, this.perch.getY() + 1.0, this.perch.getZ() + 0.5);
         this.entityData.set(ANCHOR, this.perch);
         this.pose(LEAP);
      } else if (this.scenario == KNOCK || this.scenario == WINDOW) {
         this.pose(this.scenario == KNOCK ? KNOCKING : WAVE);
      } else if (scenario == SCARE) {
         this.jumpScare(player, false);
      } else {
         this.pose(scenario == BEHIND ? HIDE : STALK);
      }
   }

   private boolean goToHouse(Player player) {
      NunHouse.Place place = NunHouse.find((ServerLevel)this.level(), player, this.scenario == WINDOW);
      if (place == null) {
         return false;
      }
      this.house = place.target();
      this.teleportTo(place.stand().x, place.stand().y, place.stand().z);
      this.face(Vec3.atCenterOf(this.house));
      return true;
   }

   /** Три стука, пауза, переход к другой двери или окну. Всего три захода. */
   private void knock(Player player) {
      this.face(Vec3.atCenterOf(this.house));
      int t = this.phaseTicks % 70;
      if (t == 10 || t == 18 || t == 26) {
         this.level().broadcastEntityEvent(this, (byte)70);
         this.level().playSound(null, this.house, SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR, SoundSource.HOSTILE, 1.6F, 0.6F);
      }
      if (t == 69 && (++this.rounds >= 3 || !this.goToHouse(player))) {
         this.vanish();
      }
   }

   /** Стучит по стеклу, пока не заметят. Заметили: машет, смеётся и уходит. */
   private void window(ServerLevel server, Player player) {
      this.face(player.position());
      if (this.noticed > 0 || NunHouse.seenThroughGlass(server, player, this.position().add(0.0, 1.6, 0.0))) {
         if (this.noticed++ % 35 == 0) {
            this.playSound(SoundEvents.WITCH_CELEBRATE, 2.5F, 0.6F);
         }
      } else if (this.phaseTicks % 60 == 20) {
         server.playSound(null, this.house, SoundEvents.GLASS_HIT, SoundSource.HOSTILE, 2.0F, 0.6F);
      }
      if (this.noticed > 100 || this.phaseTicks > 20 * 30) {
         this.vanish();
      }
   }

   @Override
   public void handleEntityEvent(byte id) {
      if (id == 70) {
         this.knockTicks = 8;
      } else {
         super.handleEntityEvent(id);
      }
   }

   /** Сидит секунду, потом прыгает; хвост держится за прошлую крону. */
   private void leap(ServerLevel server, Player player) {
      int t = this.phaseTicks % 36;
      if (t == 20) {
         BlockPos next = NunTrees.find(server, player, this.perch);
         if (next == null || ++this.jumps > 8) {
            this.vanish();
            return;
         }
         this.jumpFrom = this.position();
         this.entityData.set(ANCHOR, this.perch);
         this.perch = next;
         this.playSound(SoundEvents.AZALEA_LEAVES_BREAK, 2.5F, 0.6F);
      }
      if (t >= 20 && this.jumpFrom != null) {
         double k = (t - 19) / 16.0;
         Vec3 to = new Vec3(this.perch.getX() + 0.5, this.perch.getY() + 1.0, this.perch.getZ() + 0.5);
         Vec3 at = this.jumpFrom.lerp(to, k).add(0.0, Math.sin(Math.PI * k) * 3.0, 0.0);
         this.face(to);
         this.setPos(at.x, at.y, at.z);
         if (t == 35) {
            this.playSound(SoundEvents.AZALEA_LEAVES_BREAK, 2.5F, 0.8F);
            this.playSound(SoundEvents.WITCH_CELEBRATE, 1.5F, 0.6F);
         }
      } else {
         this.face(player.position());
      }
   }

   /** Точка, за которую держится хвост. */
   public Vec3 anchorPoint() {
      return this.getMood() == LEAP || this.getMood() == HANGING ? Vec3.atCenterOf(this.entityData.get(ANCHOR)) : null;
   }

   /** Скрипит и хихикает; подошёл под неё: падает в лицо. */
   private void hang(Player player) {
      this.setDeltaMovement(Vec3.ZERO);
      if (this.phaseTicks % 40 == 5) {
         this.playSound(SoundEvents.LADDER_STEP, 2.0F, 0.4F);
      }
      if (this.phaseTicks % 90 == 45) {
         this.playSound(SoundEvents.WITCH_AMBIENT, 1.5F, 0.6F);
      }
      double dx = player.getX() - this.getX();
      double dz = player.getZ() - this.getZ();
      if (dx * dx + dz * dz < 9.0) {
         this.jumpScare(player, false);
      } else if (this.phaseTicks > 20 * 30) {
         this.vanish();
      }
   }

   public int getScareKind() {
      return this.entityData.get(SCARE_KIND);
   }

   private void pose(int mood) {
      this.entityData.set(MOOD, mood);
      this.phaseTicks = 0;
   }

   @Override
   public void aiStep() {
      super.aiStep();
      this.grabTicks = this.getPreyId() < 0 ? 0 : this.grabTicks + 1;
      int mood = this.getMood();
      this.screamTicks = mood == SCREAM ? this.screamTicks + 1 : 0;
      boolean upright = mood == SCREAM || mood == STALK || mood == KNOCKING || mood == WAVE || mood == LEAP || mood == HANGING;
      if (this.knockTicks > 0) {
         this.knockTicks--;
      }
      this.standOld = this.stand;
      this.stand += upright ? Math.min(0.2F, 1.0F - this.stand) : -Math.min(0.2F, this.stand);
      this.updateHitbox(upright || mood == HUNT);
      if (this.level() instanceof ServerLevel server && this.isAlive()) {
         this.think(server);
      }
   }

   private void think(ServerLevel server) {
      // только одна монахиня: лишние сразу пропадают
      DeadNunEntity current = active.get();
      if (current != this) {
         if (isPresent(server.getServer())) {
            this.discard();
            return;
         }
         active = new WeakReference<>(this);
      }

      Player player = this.victim == null ? server.getNearestPlayer(this, 48.0) : server.getPlayerByUUID(this.victim);
      if (player == null || !player.isAlive() || player.isSpectator()
         || this.distanceTo(player) > 64.0F) {
         if (this.victim != null || this.age++ > 600) {
            this.discard();
         }
         return;
      }
      if (this.scenario < 0) {
         // из яйца или /summon: выбирает сценарий сама
         this.start(this.random.nextBoolean() ? this.random.nextInt(5) : KNOCK + this.random.nextInt(4), player);
      }
      this.age++;
      this.phaseTicks++;
      boolean looking = this.isWatchedBy(player);
      this.watched = looking ? this.watched + 1 : 0;
      this.unwatched = looking ? 0 : this.unwatched + 1;

      // ударили: короткая погоня
      if (this.getMood() != HUNT && this.getMood() != SCREAM && this.getLastHurtByMob() == player && this.hurtTime > 0) {
         this.release();
         this.jumpScare(player, true);
      }

      if (this.getMood() == SCREAM) {
         this.scream(player);
      } else if (this.getMood() == HUNT) {
         this.chase(player);
      } else {
         this.getNavigation().stop();
         if (this.getPreyId() < 0 && this.scenario != KNOCK && this.scenario != TREE) {
            this.face(player.position());
         }
         switch (this.scenario) {
            case WATCH -> this.watch();
            case CREEP -> this.creep(server, player);
            case BEHIND -> this.behind(player);
            case FEAST -> this.feast(server, player);
            case CHASE -> this.waitForChase(player);
            case KNOCK -> this.knock(player);
            case WINDOW -> this.window(server, player);
            case TREE -> this.leap(server, player);
            case HANG -> this.hang(player);
            default -> this.vanish();
         }
      }
   }

   private void watch() {
      if (this.watched > 60 || this.age > 20 * 40) {
         this.vanish();
      }
   }

   private void creep(ServerLevel server, Player player) {
      double distance = this.distanceTo(player);
      if (distance < 7.0 && this.watched > 3) {
         this.jumpScare(player, false);
      } else if (this.unwatched > 70) {
         this.unwatched = 0;
         Vec3 closer = NunSpots.find(server, player, Math.max(3.0, distance * 0.45), Math.max(4.0, distance * 0.65), true);
         if (closer != null) {
            this.teleportTo(closer.x, closer.y, closer.z);
            this.playSound(SoundEvents.SOUL_ESCAPE, 1.5F, 0.5F);
         }
      }
      if (this.age > 20 * 60) {
         this.vanish();
      }
   }

   private void behind(Player player) {
      if (this.phaseTicks % 40 == 10) {
         this.playSound(SoundEvents.WARDEN_HEARTBEAT, 2.0F, 0.8F);
      }
      if (this.watched > 2) {
         this.jumpScare(player, false);
      } else if (this.age > 20 * 15) {
         this.playSound(SoundEvents.SOUL_ESCAPE, 2.0F, 0.4F);
         this.vanish();
      }
   }

   private void waitForChase(Player player) {
      if (this.watched > 15 || this.distanceTo(player) < 6.0F || this.age > 20 * 20) {
         this.jumpScare(player, true);
      }
   }

   private void feast(ServerLevel server, Player player) {
      if (this.getPreyId() < 0) {
         List<Animal> animals = server.getEntitiesOfClass(Animal.class, this.getBoundingBox().inflate(6.0),
            animal -> animal.isAlive() && !animal.hasCustomName() && animal.getBbHeight() <= 2.0F && this.hasLineOfSight(animal));
         if (animals.isEmpty()) {
            this.scenario = WATCH;
            return;
         }
         this.entityData.set(PREY_ID, animals.get(0).getId());
         this.grabTicks = 0;
         this.pose(GRAB);
      } else {
         this.tickTail(server);
      }
      // подошёл слишком близко: бросает добычу и пугает
      if (this.distanceTo(player) < 5.0F) {
         this.release();
         this.jumpScare(player, false);
      }
   }

   private void tickTail(ServerLevel server) {
      if (server.getEntity(this.getPreyId()) instanceof Mob prey && prey.isAlive() && prey.distanceTo(this) <= 9.0F) {
         this.face(this.grabTicks <= 10 ? prey.position() : this.grabFrom);
         if (this.grabTicks < 10) {
            this.grabFrom = prey.position();
         } else {
            float yaw = this.yBodyRot * (float) (Math.PI / 180.0);
            Vec3 mouth = this.position().add(-Math.sin(yaw) * 1.5, 1.0 - prey.getBbHeight() * 0.5, Math.cos(yaw) * 1.5);
            double t = Math.min(1.0, (this.grabTicks - 10) / 20.0);
            Vec3 top = this.grabFrom.lerp(mouth, 0.5).add(0.0, 2.5, 0.0);
            Vec3 pos = this.grabFrom.lerp(top, t).lerp(top.lerp(mouth, t), t);
            prey.getNavigation().stop();
            prey.setDeltaMovement(Vec3.ZERO);
            NunPrey.move(prey, pos.x, pos.y, pos.z);
            if (this.grabTicks >= 30 && this.grabTicks % 5 == 0) {
               this.playSound(SoundEvents.PLAYER_BURP, 1.2F, 0.4F);
            }
            if (this.grabTicks >= 60) {
               prey.discard();
               this.release();
               this.vanish();
            }
         }
      } else {
         this.release();
         this.vanish();
      }
   }

   /** Скример: прыгает прямо в лицо. Картинку на экране рисует клиент. */
   private void jumpScare(Player player, boolean thenChase) {
      Vec3 look = player.getViewVector(1.0F);
      Vec3 flat = new Vec3(look.x, 0.0, look.z).normalize().scale(1.7);
      this.chaseAfterScare = thenChase;
      this.noPhysics = false;
      this.getNavigation().stop();
      this.setTarget(null);
      this.setNoGravity(true);
      this.setDeltaMovement(Vec3.ZERO);
      // голова (2.82 блока от ступней) оказывается на уровне глаз
      this.teleportTo(player.getX() + flat.x, player.getEyeY() - 2.82, player.getZ() + flat.z);
      int kind = this.random.nextInt(5);
      this.lastKind = kind == this.lastKind ? (kind + 1) % 5 : kind;
      this.entityData.set(SCARE_KIND, this.lastKind);
      if (player instanceof ServerPlayer seen) {
         seen.lookAt(EntityAnchorArgument.Anchor.EYES, new Vec3(player.getX() + flat.x * 0.85, player.getEyeY(), player.getZ() + flat.z * 0.85));
      }
      this.face(player.position());
      this.pose(SCREAM);
      player.playNotifySound(SoundEvents.ELDER_GUARDIAN_CURSE, net.minecraft.sounds.SoundSource.HOSTILE, 1.0F, 1.4F);
      player.playNotifySound(SoundEvents.ENDERMAN_SCREAM, net.minecraft.sounds.SoundSource.HOSTILE, 1.4F, 0.6F);
   }

   private void scream(Player player) {
      this.setDeltaMovement(Vec3.ZERO);
      this.face(player.position());
      if (this.phaseTicks >= SCARE_TICKS) {
         this.setNoGravity(false);
         this.teleportTo(this.getX(), player.getY(), this.getZ());
         if (this.chaseAfterScare) {
            // отскакивает, давая фору
            Vec3 away = this.position().subtract(player.position()).normalize().scale(4.0);
            Vec3 back = this.position().add(away.x, 0.0, away.z);
            if (this.level().noCollision(this, this.getBoundingBox().move(away.x, 0.0, away.z))) {
               this.teleportTo(back.x, back.y, back.z);
            }
            this.pose(HUNT);
         } else {
            this.vanish();
         }
      }
   }

   private void chase(Player player) {
      // первые 2 секунды только рычит
      if (this.phaseTicks < 40) {
         this.face(player.position());
         return;
      }
      this.setTarget(player);
      if (this.phaseTicks % 50 == 0) {
         this.playSound(SoundEvents.WARDEN_ROAR, 1.5F, 1.8F);
      }
      if (this.phaseTicks > CHASE_TICKS || this.hits >= 2) {
         this.vanish();
      }
   }

   @Override
   public boolean doHurtTarget(Entity target) {
      if (this.getMood() != HUNT || this.phaseTicks < 40) {
         return false;
      }
      boolean hurt = super.doHurtTarget(target);
      if (hurt) {
         this.hits++;
      }
      return hurt;
   }

   @Override
   public void die(DamageSource source) {
      this.release();
      super.die(source);
   }

   private void vanish() {
      this.setTarget(null);
      this.discard();
   }

   private void release() {
      this.entityData.set(PREY_ID, -1);
   }

   private boolean isWatchedBy(Player player) {
      Vec3 to = this.position().add(0.0, this.getBbHeight() * 0.6, 0.0).subtract(player.getEyePosition()).normalize();
      return player.getViewVector(1.0F).dot(to) > 0.8 && player.hasLineOfSight(this);
   }

   private void face(Vec3 target) {
      float angle = (float)Math.toDegrees(Math.atan2(target.z - this.getZ(), target.x - this.getX())) - 90.0F;
      this.setYRot(angle);
      this.yBodyRot = angle;
      this.yHeadRot = angle;
   }

   private void updateHitbox(boolean upright) {
      boolean next = upright && this.level().noCollision(this,
         this.getBoundingBox().setMaxY(this.getY() + 1.95).deflate(0.01));
      if (next != this.tall) {
         this.tall = next;
         this.refreshDimensions();
      }
   }

   @Override
   public EntityDimensions getDimensions(Pose pose) {
      return EntityDimensions.scalable(0.9F, this.tall ? 1.95F : 1.4F);
   }
}
