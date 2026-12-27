package ru.horror.deadnun.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;

/** Ищет потолок, с которого можно свеситься: под ним минимум три пустых блока. */
public final class NunCeiling {
   private NunCeiling() {
   }

   public static BlockPos find(ServerLevel level, Player player) {
      BlockPos me = player.blockPosition();
      for (int i = 0; i < 600; i++) {
         BlockPos pos = me.offset(level.random.nextInt(21) - 10, level.random.nextInt(5) + 3, level.random.nextInt(21) - 10);
         if (pos.distSqr(me) >= 36.0 && level.hasChunkAt(pos) && !level.getBlockState(pos).isAir()
            && level.getBlockState(pos.below()).isAir() && level.getBlockState(pos.below(2)).isAir()
            && level.getBlockState(pos.below(3)).isAir()) {
            return pos;
         }
      }
      return null;
   }
}
