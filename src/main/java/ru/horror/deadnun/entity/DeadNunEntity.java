package ru.horror.deadnun.entity;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.AbstractGlassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class DeadNunEntity extends Monster {
   private static final EntityDataAccessor<Integer> PREY_ID = SynchedEntityData.defineId(DeadNunEntity.class, EntityDataSerializers.INT);
   private static final EntityDataAccessor<Integer> MOOD = SynchedEntityData.defineId(DeadNunEntity.class, EntityDataSerializers.INT);
   public static final int IDLE = 0;
   public static final int GRAB = 1;
   public static final int PET = 2;
   public static final int SCREAM = 3;
   public static final int FLEE = 4;
   public static final int HIDE = 5;
   public static final int RAGE = 6;
   public static final int KNOCK = 7;
   public static final int STALK = 8;
   public static final int HUNT = 9;
   private UUID preyPlayer;
   private Vec3 lastSeen;
   private int watched;
   private int unwatched;
   private int burst;
   private boolean phantom;
   private boolean tall;
   private static final Set<String> PETS = Set.of("cat", "ocelot", "wolf", "horse", "donkey", "mule");
   private static final Set<String> FRIENDS = Set.of(
      new String[]{
         "villager",
         "wandering_trader",
         "iron_golem",
         "snow_golem",
         "copper_golem",
         "allay",
         "skeleton_horse",
         "zombie_horse",
         "warden",
         "wither",
         "ender_dragon"
      }
   );
   private int moodTicks;
   private int screamCooldown = 60;
   private int petCooldown = 100;
   private int knockCooldown = 200;
   private Mob pet;
   private Vec3 destination;
   private BlockPos knockBlock;
   private int knocked;
   public float stand;
   public float standOld;
   private static final int REACH = 10;
   private static final int CARRY = 30;
   private static final int CHEW = 45;
   private static final double RANGE = 5.0;
   private Vec3 grabFrom = Vec3.ZERO;
   private int cooldown = 60;
   public int grabTicks;

   public DeadNunEntity(EntityType<? extends DeadNunEntity> type, Level level) {
      super(type, level);
   }

   public static Builder createAttributes() {
      return Monster.createMonsterAttributes()
         .add(Attributes.MAX_HEALTH, 52.0)
         .add(Attributes.MOVEMENT_SPEED, 0.23)
         .add(Attributes.ATTACK_DAMAGE, 12.0)
         .add(Attributes.FOLLOW_RANGE, 48.0)
         .add(Attributes.KNOCKBACK_RESISTANCE, 0.65);
   }

   protected void registerGoals() {
      this.goalSelector.addGoal(0, new FloatGoal(this));
      this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.1, true));
      this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.75) {
         public boolean canUse() {
            return DeadNunEntity.this.getMood() == 0 && super.canUse();
         }

         public boolean canContinueToUse() {
            return DeadNunEntity.this.getMood() == 0 && super.canContinueToUse();
         }
      });
   }

   protected void defineSynchedData() {
      super.defineSynchedData();
      this.entityData.define(PREY_ID, -1);
      this.entityData.define(MOOD, 0);
   }

   public int getMood() {
      return (Integer)this.entityData.get(MOOD);
   }

   public int getPreyId() {
      return (Integer)this.entityData.get(PREY_ID);
   }

   public void aiStep() {
      super.aiStep();
      this.grabTicks = this.getPreyId() < 0 ? 0 : this.grabTicks + 1;
      int mood = this.getMood();
      boolean upright = mood == 3 || mood == 6 || mood == 7 || mood == 8;
      this.updateHitbox(upright || mood == 9);
      this.standOld = this.stand;
      this.stand = this.stand + (upright ? Math.min(0.2F, 1.0F - this.stand) : -Math.min(0.2F, this.stand));
      if (this.level() instanceof ServerLevel server && this.isAlive()) {
         this.think(server);
      }
   }

   private void setMood(int mood) {
      this.entityData.set(MOOD, mood);
      this.moodTicks = 0;
   }

   private void calm() {
      this.setTarget(null);
      this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.23);
      this.getNavigation().stop();
      this.setMood(0);
   }

   private void think(ServerLevel server) {
      this.moodTicks++;
      if (this.screamCooldown > 0) {
         this.screamCooldown--;
      }

      if (this.petCooldown > 0) {
         this.petCooldown--;
      }

      if (this.knockCooldown > 0) {
         this.knockCooldown--;
      }

      if (this.getMood() != 6 && this.getLastHurtByMob() instanceof Player attacker && this.hurtTime > 0 && !attacker.isSpectator()) {
         if (this.getPreyId() >= 0) {
            this.release();
         }

         this.setMood(6);
         this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.28);
         this.playSound(SoundEvents.ENDERMAN_SCREAM, 2.0F, 0.6F);
      }

      Player player = server.getNearestPlayer(this, 32.0);
      int mood = this.getMood();
      if (mood == 6) {
         if (player != null && this.moodTicks <= 400) {
            this.setTarget(player);
            if (this.moodTicks % 10 == 0) {
               this.getNavigation().moveTo(player, 1.1);
            }
         } else {
            if (player != null) {
               this.startHunting(player);
            } else {
               this.calm();
            }
         }
      } else {
         boolean sneakedUp = player != null && this.screamCooldown <= 0 && this.distanceTo(player) < 4.0F && this.hasLineOfSight(player);
         if (!sneakedUp || mood != 0 && mood != 2 && mood != 5 && mood != 7 && mood != 1) {
            // нападает первой: увидела игрока, значит начинает бой
            if ((mood == 0 || mood == 1 || mood == 2 || mood == 5 || mood == 7) && player != null && !player.isCreative()
               && this.distanceTo(player) < 24.0F && this.hasLineOfSight(player)) {
               if (this.getPreyId() >= 0) {
                  this.release();
               }
               this.startHunting(player);
               return;
            }
            switch (mood) {
               case 1:
                  this.tickTail(server);
                  break;
               case 2:
                  this.stroke(player);
                  break;
               case 3:
                  if (player != null) {
                     this.face(player.position());
                  }

                  if (this.moodTicks > 25) {
                     if (player != null && !player.isCreative()) {
                        this.startHunting(player);
                     } else {
                        this.calm();
                     }
                  }
                  break;
               case 4:
                  if (this.destination == null) {
                     this.calm();
                  } else {
                     if (this.moodTicks % 10 == 1) {
                        this.getNavigation().moveTo(this.destination.x, this.destination.y, this.destination.z, 1.3);
                     }

                     if (this.position().distanceTo(this.destination) < 1.8 || this.moodTicks > 100) {
                        this.getNavigation().stop();
                        this.setMood(5);
                     }
                  }
                  break;
               case 5:
                  if (player != null) {
                     this.getLookControl().setLookAt(player, 60.0F, 40.0F);
                  }

                  if (this.moodTicks > 100) {
                     Player again = this.preyPlayer(server);
                     if (again != null) {
                        this.startStalking(again);
                     } else {
                        this.calm();
                     }
                  }
                  break;
               case 6:
               default:
                  this.idle(server, player);
                  break;
               case 7:
                  this.knock();
                  break;
               case 8:
                  this.stalk(server);
                  break;
               case 9:
                  this.hunt(server);
            }
         } else {
            this.scream(player);
         }
      }
   }

   public void setPhantom() {
      this.phantom = true;
   }

   public boolean isFree() {
      return this.getMood() == IDLE && this.getTarget() == null;
   }

   public void startStalking(Player player) {
      this.preyPlayer = player.getUUID();
      this.watched = 0;
      this.unwatched = 0;
      this.getNavigation().stop();
      this.face(player.position());
      this.setMood(STALK);
   }

   private void startHunting(Player player) {
      this.preyPlayer = player.getUUID();
      this.lastSeen = player.position();
      this.burst = 0;
      this.setMood(HUNT);
      this.playSound(SoundEvents.ENDERMAN_SCREAM, 2.0F, 0.5F);
   }

   private Player preyPlayer(ServerLevel server) {
      Player player = this.preyPlayer == null ? null : server.getPlayerByUUID(this.preyPlayer);
      return player != null && player.isAlive() && !player.isCreative() && !player.isSpectator()
         && this.distanceTo(player) < 64.0F ? player : null;
   }

   private boolean isWatchedBy(Player player) {
      Vec3 to = this.position().add(0.0, this.getBbHeight() * 0.6, 0.0).subtract(player.getEyePosition()).normalize();
      return player.getViewVector(1.0F).dot(to) > 0.85 && player.hasLineOfSight(this);
   }

   /** Стоит в темноте, смотрит и подбирается ближе, пока на неё не смотрят. */
   private void stalk(ServerLevel server) {
      Player player = this.preyPlayer(server);
      if (player == null) {
         this.vanish(server, player);
         return;
      }
      if (this.moodTicks > 400 || this.moodTicks > 60 && this.distanceTo(player) < 9.0F && this.hasLineOfSight(player)) {
         this.startHunting(player);
         return;
      }
      this.getNavigation().stop();
      this.face(player.position());
      if (this.isWatchedBy(player)) {
         this.unwatched = 0;
         if (++this.watched == 20) {
            int roll = this.random.nextInt(100);
            if (roll < 25) {
               this.vanish(server, player);
            } else if (roll < 50) {
               this.destination = NunSpots.find(server, player, 8.0, 18.0, false);
               this.setMood(FLEE);
            }
         }
      } else {
         this.watched = 0;
         if (++this.unwatched > 100 + this.random.nextInt(200)) {
            this.unwatched = 0;
            double distance = this.distanceTo(player);
            if (distance < 9.0) {
               if (this.random.nextBoolean()) {
                  this.startHunting(player);
               } else {
                  this.playSound(SoundEvents.WARDEN_ROAR, 2.0F, 1.7F);
                  this.vanish(server, player);
               }
            } else {
               Vec3 closer = NunSpots.find(server, player, Math.max(5.0, distance * 0.45), distance * 0.7, true);
               if (closer != null) {
                  this.teleportTo(closer.x, closer.y, closer.z);
                  this.playSound(SoundEvents.SOUL_ESCAPE, 2.0F, 0.5F);
               }
            }
         }
      }
   }

   private void vanish(ServerLevel server, Player player) {
      if (this.phantom) {
         this.discard();
         return;
      }
      Vec3 spot = player == null ? null : NunSpots.find(server, player, 14.0, 28.0, false);
      if (spot != null) {
         this.teleportTo(spot.x, spot.y, spot.z);
      }
      this.calm();
   }

   /** Долгая охота: идёт к месту, где видела игрока, и не сразу сдаётся. */
   private void hunt(ServerLevel server) {
      Player player = this.preyPlayer(server);
      if (player == null) {
         this.calm();
         return;
      }
      if (this.moodTicks > 1800) {
         this.setTarget(null);
         this.startStalking(player);
         return;
      }
      if (this.burst > 0) {
         this.burst--;
      } else if (this.random.nextInt(140) == 0) {
         this.burst = 50;
         this.playSound(SoundEvents.WARDEN_ROAR, 2.0F, 1.8F);
      }
      this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(this.burst > 0 ? 0.36 : 0.25);
      if (this.random.nextInt(160) == 0) {
         this.playSound(SoundEvents.ZOMBIE_AMBIENT, 1.2F, 0.4F);
      }
      if (this.distanceTo(player) < 32.0F && this.hasLineOfSight(player)) {
         this.lastSeen = player.position();
         this.setTarget(player);
      } else {
         this.setTarget(null);
         // след остыл: принюхивается и снова берёт направление на игрока
         if (this.moodTicks % 200 == 0) {
            this.lastSeen = player.position().add(this.random.nextInt(9) - 4, 0.0, this.random.nextInt(9) - 4);
         }
         if (this.moodTicks % 10 == 0) {
            this.getNavigation().moveTo(this.lastSeen.x, this.lastSeen.y, this.lastSeen.z, 1.1);
         }
      }
   }

   /** Хитбокс растёт, когда монахиня выпрямляется, если над ней есть место. */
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

   @Override
   public void addAdditionalSaveData(CompoundTag tag) {
      super.addAdditionalSaveData(tag);
      tag.putBoolean("NunPhantom", this.phantom);
   }

   @Override
   public void readAdditionalSaveData(CompoundTag tag) {
      super.readAdditionalSaveData(tag);
      this.phantom = tag.getBoolean("NunPhantom");
   }

   private void scream(Player player) {
      if (this.getPreyId() >= 0) {
         this.release();
      }

      this.getNavigation().stop();
      this.face(player.position());
      Vec3 jump = player.position().subtract(this.position()).normalize().scale(0.55);
      this.setDeltaMovement(jump.x, 0.3, jump.z);
      this.playSound(SoundEvents.WARDEN_ROAR, 3.0F, 1.6F);
      player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 50));
      this.screamCooldown = 400;
      this.setMood(3);
   }

   private static String kind(Mob mob) {
      return BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).getPath();
   }

   private void idle(ServerLevel server, Player player) {
      if (player != null && this.distanceTo(player) < 20.0F) {
         this.getLookControl().setLookAt(player, 30.0F, 30.0F);
      }

      if (this.petCooldown <= 0 && this.tickCount % 20 == 0) {
         List<Mob> pets = server.getEntitiesOfClass(
            Mob.class, this.getBoundingBox().inflate(10.0), mob -> mob.isAlive() && PETS.contains(kind(mob)) && this.hasLineOfSight(mob)
         );
         if (!pets.isEmpty()) {
            this.pet = (Mob)pets.get(0);
            this.setMood(2);
            return;
         }
      }

      if (this.knockCooldown <= 0
         && this.tickCount % 40 == 0
         && player != null
         && !server.canSeeSky(player.blockPosition())
         && this.findKnockSpot(server, player.blockPosition())) {
         this.setMood(7);
      } else {
         if (this.cooldown > 0) {
            this.cooldown--;
         } else if (this.tickCount % 10 == 0) {
            this.findPrey(server);
         }
      }
   }

   private void stroke(Player player) {
      if (this.pet == null || !this.pet.isAlive() || this.distanceTo(this.pet) > 14.0F || this.moodTicks > 240) {
         this.petCooldown = 300;
         this.calm();
      } else if (this.distanceTo(this.pet) > 2.0F) {
         if (this.moodTicks % 10 == 1) {
            this.getNavigation().moveTo(this.pet, 0.8);
         }
      } else {
         this.getNavigation().stop();
         this.pet.getNavigation().stop();
         this.face(this.pet.position());
         if (player != null) {
            float toPlayer = (float)Math.toDegrees(Math.atan2(player.getZ() - this.getZ(), player.getX() - this.getX())) - 90.0F;
            this.yHeadRot = toPlayer;
            if (this.moodTicks % 40 == 0) {
               this.playSound(SoundEvents.WITCH_CELEBRATE, 1.4F, 0.5F);
            }
         }
      }
   }

   private boolean findKnockSpot(ServerLevel server, BlockPos home) {
      double best = Double.MAX_VALUE;

      for (BlockPos pos : BlockPos.betweenClosed(home.offset(-8, -1, -8), home.offset(8, 2, 8))) {
         BlockState state = server.getBlockState(pos);
         if (state.getBlock() instanceof DoorBlock || state.getBlock() instanceof AbstractGlassBlock || state.getBlock() instanceof IronBarsBlock) {
            for (Direction side : Plane.HORIZONTAL) {
               BlockPos out = pos.relative(side);

               for (int down = 0; down < 3 && server.getBlockState(out.below()).isAir(); down++) {
                  out = out.below();
               }

               if (server.getBlockState(out).isAir() && server.canSeeSky(out)) {
                  double distance = this.distanceToSqr(Vec3.atBottomCenterOf(out));
                  if (distance < best) {
                     best = distance;
                     this.knockBlock = pos.immutable();
                     this.destination = Vec3.atBottomCenterOf(out);
                  }
               }
            }
         }
      }

      return best < Double.MAX_VALUE;
   }

   private void knock() {
      Vec3 window = Vec3.atBottomCenterOf(this.knockBlock);
      if (this.position().distanceTo(this.destination) > 1.6) {
         if (this.moodTicks % 10 == 1) {
            this.getNavigation().moveTo(this.destination.x, this.destination.y, this.destination.z, 1.0);
         }

         if (this.moodTicks > 300) {
            this.knockCooldown = 300;
            this.calm();
         }
      } else {
         this.getNavigation().stop();
         this.face(window);
         if (this.moodTicks % 10 == 0) {
            SoundEvent sound = this.level().getBlockState(this.knockBlock).getBlock() instanceof DoorBlock
               ? SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR
               : SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR;
            this.playSound(sound, 1.6F, this.level().getBlockState(this.knockBlock).getBlock() instanceof DoorBlock ? 0.7F : 1.8F);
         }

         if (++this.knocked > 120) {
            this.knocked = 0;
            this.knockCooldown = 600;
            this.calm();
         }
      }
   }

   private void tickTail(ServerLevel server) {
      if (server.getEntity(this.getPreyId()) instanceof Mob prey && prey.isAlive() && !(prey.distanceTo(this) > 8.0)) {
         this.getNavigation().stop();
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

            if (this.grabTicks >= 45) {
               prey.discard();
               this.heal(10.0F);
               this.release();
            }
         }
      } else {
         this.release();
      }
   }

   private void findPrey(ServerLevel server) {
      List<Mob> near = server.getEntitiesOfClass(
         Mob.class,
         this.getBoundingBox().inflate(5.0),
         mob -> mob != this
            && !(mob instanceof DeadNunEntity)
            && mob.isAlive()
            && !mob.isPassenger()
            && !mob.hasCustomName()
            && !PETS.contains(kind(mob))
            && !FRIENDS.contains(kind(mob))
            && mob.getBbWidth() <= 1.5F
            && mob.getBbHeight() <= 2.2F
            && this.hasLineOfSight(mob)
      );
      if (!near.isEmpty()) {
         this.grabTicks = 0;
         this.entityData.set(PREY_ID, ((Mob)near.get(0)).getId());
         this.setMood(1);
      }
   }

   private void face(Vec3 target) {
      float angle = (float)Math.toDegrees(Math.atan2(target.z - this.getZ(), target.x - this.getX())) - 90.0F;
      this.setYRot(angle);
      this.yBodyRot = angle;
      this.yHeadRot = angle;
   }

   private void release() {
      this.entityData.set(PREY_ID, -1);
      this.cooldown = 100;
      this.setMood(0);
   }
}
