package ru.horror.deadnun.entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.level.BlockEvent;

/** Решает, когда монахиня начинает следить за игроком. */
public final class NunDirector {
   private static final int ORE_CHANCE = 8;          // % за каждый сломанный блок руды
   private static final int AMBIENT_CHANCE = 6;      // % раз в минуту под землёй
   private static final long PAUSE = 20L * 60L * 5L; // не чаще раза в 5 минут
   private static final Map<UUID, Long> NEXT = new HashMap<>();

   private NunDirector() {
   }

   public static void onBreak(BlockEvent.BreakEvent event) {
      if (event.getPlayer() instanceof ServerPlayer player && event.getState().is(Tags.Blocks.ORES)
         && player.getRandom().nextInt(100) < ORE_CHANCE) {
         appear(player);
      }
   }

   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
      if (event.phase == TickEvent.Phase.END && event.player instanceof ServerPlayer player
         && player.tickCount % 1200 == 600 && player.getRandom().nextInt(100) < AMBIENT_CHANCE) {
         appear(player);
      }
   }

   private static void appear(ServerPlayer player) {
      ServerLevel level = player.serverLevel();
      if (player.isCreative() || player.isSpectator() || player.getY() > 60.0 || level.canSeeSky(player.blockPosition())) {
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
