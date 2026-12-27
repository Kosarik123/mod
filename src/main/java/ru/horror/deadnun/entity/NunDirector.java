package ru.horror.deadnun.entity;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;

/** Решает, когда монахиня начинает следить за игроком. */
public final class NunDirector {
   private static final int ORE_CHANCE = 50;         // % за каждый сломанный блок руды
   private static final int AMBIENT_CHANCE = 50;     // % каждые 15 секунд под землёй
   private static final int SOUND_CHANCE = 50;       // % каждые 7 секунд под землёй
   private static final long PAUSE = 20L * 30L;     // не чаще раза в 30 секунд
   private static final int DREAM_CHANCE = 50;       // % увидеть кошмар, когда ложишься спать
   private static final Map<UUID, Long> NEXT = new HashMap<>();
   private static final Set<UUID> DREAMING = new HashSet<>();

   private NunDirector() {
   }

   public static void onBreak(BlockEvent.BreakEvent event) {
      if (event.getPlayer() instanceof ServerPlayer player && event.getState().is(Tags.Blocks.ORES)
         && player.getRandom().nextInt(100) < ORE_CHANCE) {
         appear(player);
      }
   }

   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
      if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) {
         return;
      }
      dream(player);
      if (player.tickCount % 140 == 70 && player.getRandom().nextInt(100) < SOUND_CHANCE && underground(player)) {
         noise(player);
      }
      if (player.tickCount % 300 == 150 && player.getRandom().nextInt(100) < AMBIENT_CHANCE) {
         appear(player);
      }
   }

   /** Кошмар: шёпот во сне, резкое пробуждение, а она уже в комнате. */
   private static void dream(ServerPlayer player) {
      UUID id = player.getUUID();
      if (!player.isSleeping() || player.isCreative() || player.isSpectator()) {
         DREAMING.remove(id);
         return;
      }
      int time = player.getSleepTimer();
      if (time == 10) {
         if (player.getRandom().nextInt(100) < DREAM_CHANCE) {
            DREAMING.add(id);
         } else {
            DREAMING.remove(id);
         }
      }
      if (!DREAMING.contains(id)) {
         return;
      }
      if (time == 25) {
         player.displayClientMessage(Component.literal("§7Тебе снится коридор монастыря..."), true);
         player.playNotifySound(SoundEvents.SOUL_ESCAPE, SoundSource.HOSTILE, 1.5F, 0.5F);
      } else if (time == 50) {
         player.displayClientMessage(Component.literal("§4Она стоит у твоей кровати."), true);
         player.playNotifySound(SoundEvents.WARDEN_HEARTBEAT, SoundSource.HOSTILE, 2.0F, 0.8F);
      } else if (time == 75) {
         DREAMING.remove(id);
         player.stopSleepInBed(false, true);
         player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80));
         player.playNotifySound(SoundEvents.WARDEN_ROAR, SoundSource.HOSTILE, 2.0F, 1.6F);
         visit(player);
      }
   }

   private static void visit(ServerPlayer player) {
      ServerLevel level = player.serverLevel();
      Vec3 spot = NunSpots.nearBed(level, player);
      if (spot == null) {
         return;
      }
      DeadNunEntity nun = ModEntityTypes.DEAD_NUN.get().create(level);
      if (nun != null) {
         nun.setPhantom();
         nun.moveTo(spot.x, spot.y, spot.z, 0.0F, 0.0F);
         level.addFreshEntity(nun);
         nun.startStalking(player);
      }
   }

   private static boolean underground(ServerPlayer player) {
      return !player.isCreative() && !player.isSpectator() && player.getY() <= 60.0
         && !player.serverLevel().canSeeSky(player.blockPosition());
   }

   /** Шорохи, шаги и дыхание где-то за спиной. */
   private static void noise(ServerPlayer player) {
      SoundEvent[] sounds = {
         SoundEvents.STONE_STEP, SoundEvents.GRAVEL_STEP, SoundEvents.STONE_BREAK, SoundEvents.SOUL_ESCAPE,
         SoundEvents.ZOMBIE_AMBIENT, SoundEvents.WARDEN_HEARTBEAT, SoundEvents.WARDEN_NEARBY_CLOSE
      };
      Vec3 look = player.getViewVector(1.0F);
      double x = player.getX() - look.x * 6.0 + player.getRandom().nextInt(7) - 3;
      double z = player.getZ() - look.z * 6.0 + player.getRandom().nextInt(7) - 3;
      player.serverLevel().playSound(null, x, player.getY(), z,
         sounds[player.getRandom().nextInt(sounds.length)], SoundSource.HOSTILE, 1.6F, 0.5F + player.getRandom().nextFloat() * 0.3F);
   }

   private static void appear(ServerPlayer player) {
      ServerLevel level = player.serverLevel();
      if (!underground(player)) {
         return;
      }
      long now = level.getServer().getTickCount();
      Long next = NEXT.get(player.getUUID());
      // next далеко в будущем = остался от прошлого мира, игнорируем
      if (next != null && now < next && next - now <= PAUSE) {
         return;
      }
      Vec3 spot = NunSpots.find(level, player, 12.0, 28.0, true);
      if (spot == null) {
         return;
      }
      List<DeadNunEntity> near = level.getEntitiesOfClass(DeadNunEntity.class, player.getBoundingBox().inflate(64.0));
      DeadNunEntity nun;
      if (near.isEmpty()) {
         nun = ModEntityTypes.DEAD_NUN.get().create(level);
         if (nun == null) {
            return;
         }
         nun.setPhantom();
         nun.moveTo(spot.x, spot.y, spot.z, 0.0F, 0.0F);
         level.addFreshEntity(nun);
      } else {
         nun = near.get(0);
         if (!nun.isFree()) {
            return;
         }
         nun.teleportTo(spot.x, spot.y, spot.z);
      }
      nun.startStalking(player);
      level.playSound(null, spot.x, spot.y, spot.z, SoundEvents.SOUL_ESCAPE, SoundSource.HOSTILE, 3.0F, 0.6F);
      NEXT.put(player.getUUID(), now + PAUSE);
   }
}
