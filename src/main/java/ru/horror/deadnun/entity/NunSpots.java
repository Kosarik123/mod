package ru.horror.deadnun.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Поиск тёмных мест для монахини, в том числе в пещерах и тоннелях. */
public final class NunSpots {
   private NunSpots() {
   }

   /** visible = true: место за спиной игрока, которое видно, если обернуться. false: место вне поля зрения. */
   public static Vec3 find(ServerLevel level, Player player, double min, double max, boolean visible) {
      Vec3 look = player.getViewVector(1.0F);
      double back = Math.atan2(-look.z, -look.x);
      for (int i = 0; i < 240; i++) {
         double spread = i < 40 ? 0.12 : Math.PI;
         double angle = back + (level.random.nextDouble() * 2.0 - 1.0) * spread;
         double distance = min + level.random.nextDouble() * Math.max(0.0, max - min);
         int x = (int)Math.floor(player.getX() + Math.cos(angle) * distance);
         int z = (int)Math.floor(player.getZ() + Math.sin(angle) * distance);
         for (int dy = 2; dy >= -3; dy--) {
            BlockPos pos = new BlockPos(x, player.getBlockY() + dy, z);
            if (!level.hasChunkAt(pos) || !standable(level, pos) || level.getMaxLocalRawBrightness(pos) > 11) {
               continue;
            }
            Vec3 spot = Vec3.atBottomCenterOf(pos);
            if (sees(level, player, spot) == visible) {
               return spot;
            }
         }
      }
      return null;
   }

   /** Место рядом с кроватью, откуда видно игрока. */
   public static Vec3 nearBed(ServerLevel level, Player player) {
      for (int i = 0; i < 200; i++) {
         BlockPos pos = player.blockPosition().offset(level.random.nextInt(13) - 6, level.random.nextInt(3) - 1, level.random.nextInt(13) - 6);
         if (pos.distSqr(player.blockPosition()) >= 4.0 && level.hasChunkAt(pos) && standable(level, pos)) {
            Vec3 spot = Vec3.atBottomCenterOf(pos);
            if (sees(level, player, spot)) {
               return spot;
            }
         }
      }
      return null;
   }

   private static boolean standable(ServerLevel level, BlockPos pos) {
      return !empty(level, pos.below()) && empty(level, pos) && empty(level, pos.above())
         && level.getFluidState(pos).isEmpty() && level.getFluidState(pos.below()).isEmpty();
   }

   private static boolean empty(ServerLevel level, BlockPos pos) {
      return level.getBlockState(pos).getCollisionShape(level, pos).isEmpty();
   }

   private static boolean sees(ServerLevel level, Player player, Vec3 spot) {
      HitResult hit = level.clip(new ClipContext(player.getEyePosition(), spot.add(0.0, 1.2, 0.0),
         ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
      return hit.getType() == HitResult.Type.MISS;
   }
}
