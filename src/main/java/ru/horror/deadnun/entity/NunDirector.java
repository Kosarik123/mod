package ru.horror.deadnun.entity;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;

/** Режиссёр: решает, когда и какой сценарий запустить. */
public final class NunDirector {
   private static final int MIN_WAIT = 20 * 60;       // между событиями минимум 1 минута
   private static final int EXTRA_WAIT = 20 * 120;    // плюс до 2 минут
   private static final int FIRST_WAIT = 20 * 30;     // первое событие через 30 секунд
   private static final Map<UUID, Integer> WAIT = new HashMap<>();
   private static final Map<UUID, Integer> LAST = new HashMap<>();
   private static final Set<UUID> DREAMING = new HashSet<>();
   private static final int SOUNDS_ONLY = 100;

   private NunDirector() {
   }

   public static void onBreak(BlockEvent.BreakEvent event) {
      // руда ускоряет следующее событие
      if (event.getPlayer() instanceof ServerPlayer player && event.getState().is(Tags.Blocks.ORES)
         && player.getRandom().nextBoolean()) {
         WAIT.computeIfPresent(player.getUUID(), (id, wait) -> Math.max(40, wait - 20 * 20));
      }
   }

   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
      if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)) {
         return;
      }
      dream(player);
      if (!scary(player) || DeadNunEntity.isPresent(player.server)) {
         return;
      }
      UUID id = player.getUUID();
      int wait = WAIT.getOrDefault(id, FIRST_WAIT) - 1;
      if (wait > 0) {
         WAIT.put(id, wait);
         return;
      }
      if (play(player)) {
         WAIT.put(id, MIN_WAIT + player.getRandom().nextInt(EXTRA_WAIT));
      } else {
         WAIT.put(id, 100); // не нашлось места, попробует ещё
      }
   }

   /** В любое время и где угодно, но не в творческом режиме. */
   private static boolean scary(ServerPlayer player) {
      if (player.isCreative() || player.isSpectator() || !player.isAlive() || player.isSleeping()) {
         return false;
      }
      return true;
   }

   private static boolean play(ServerPlayer player) {
      int[] list = {DeadNunEntity.WATCH, DeadNunEntity.CREEP, DeadNunEntity.BEHIND, DeadNunEntity.FEAST,
         DeadNunEntity.CHASE, DeadNunEntity.KNOCK, DeadNunEntity.WINDOW, DeadNunEntity.TREE, DeadNunEntity.HANG, SOUNDS_ONLY};
      int pick = list[player.getRandom().nextInt(list.length)];
      if (pick == LAST.getOrDefault(player.getUUID(), -1)) {
         pick = list[player.getRandom().nextInt(list.length)];
      }
      boolean done;
      if (pick == SOUNDS_ONLY) {
         noise(player);
         done = true;
      } else if (pick == DeadNunEntity.KNOCK || pick == DeadNunEntity.WINDOW) {
         done = NunHouse.find(player.serverLevel(), player, pick == DeadNunEntity.WINDOW) != null
            && spawn(player, player.position(), pick);
      } else if (pick == DeadNunEntity.TREE) {
         done = NunTrees.find(player.serverLevel(), player, null) != null && spawn(player, player.position(), pick);
      } else if (pick == DeadNunEntity.HANG) {
         done = NunCeiling.find(player.serverLevel(), player) != null && spawn(player, player.position(), pick);
      } else {
         double min = pick == DeadNunEntity.BEHIND ? 2.0 : 10.0;
         double max = pick == DeadNunEntity.BEHIND ? 4.0 : 24.0;
         Vec3 spot = NunSpots.find(player.serverLevel(), player, min, max, true);
         done = spot != null && spawn(player, spot, pick);
      }
      if (done) {
         LAST.put(player.getUUID(), pick);
      }
      return done;
   }

   private static boolean spawn(ServerPlayer player, Vec3 spot, int scenario) {
      ServerLevel level = player.serverLevel();
      DeadNunEntity nun = ModEntityTypes.DEAD_NUN.get().create(level);
      if (nun == null) {
         return false;
      }
      nun.moveTo(spot.x, spot.y, spot.z, 0.0F, 0.0F);
      level.addFreshEntity(nun);
      nun.start(scenario, player);
      if (scenario != DeadNunEntity.BEHIND && scenario != DeadNunEntity.SCARE && scenario != DeadNunEntity.KNOCK && scenario != DeadNunEntity.WINDOW && scenario != DeadNunEntity.TREE && scenario != DeadNunEntity.HANG) {
         level.playSound(null, spot.x, spot.y, spot.z, SoundEvents.SOUL_ESCAPE, SoundSource.HOSTILE, 3.0F, 0.6F);
      }
      return true;
   }

   /** Только звуки: стук, шаги, дыхание за спиной. */
   private static void noise(ServerPlayer player) {
      SoundEvent[] sounds = {
         SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR, SoundEvents.GRAVEL_STEP, SoundEvents.STONE_BREAK,
         SoundEvents.ZOMBIE_AMBIENT, SoundEvents.WARDEN_HEARTBEAT, SoundEvents.WARDEN_NEARBY_CLOSE
      };
      Vec3 look = player.getViewVector(1.0F);
      BlockPos at = BlockPos.containing(player.getX() - look.x * 5.0, player.getY(), player.getZ() - look.z * 5.0);
      player.serverLevel().playSound(null, at, sounds[player.getRandom().nextInt(sounds.length)],
         SoundSource.HOSTILE, 2.0F, 0.5F);
   }

   /** Кошмар: с шансом 50%. */
   private static void dream(ServerPlayer player) {
      UUID id = player.getUUID();
      if (!player.isSleeping() || player.isCreative() || player.isSpectator()) {
         DREAMING.remove(id);
         return;
      }
      int time = player.getSleepTimer();
      if (time == 10 && player.getRandom().nextBoolean()) {
         DREAMING.add(id);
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
         if (!DeadNunEntity.isPresent(player.server)) {
            spawn(player, player.position(), DeadNunEntity.SCARE);
         }
      }
   }
}
