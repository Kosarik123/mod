package ru.horror.deadnun.entity;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;

/** Ищет верхушки крон рядом с игроком. */
public final class NunTrees {
   private NunTrees() {
   }

   /** from = null: первая ветка; иначе следующая, в 3–9 блоках от прошлой. */
   public static BlockPos find(ServerLevel level, Player player, BlockPos from) {
      BlockPos me = player.blockPosition();
      List<BlockPos> found = new ArrayList<>();
      for (int i = 0; i < 4000 && found.size() < 20; i++) {
         BlockPos pos = me.offset(level.random.nextInt(37) - 18, level.random.nextInt(16) - 1, level.random.nextInt(37) - 18);
         if (!level.hasChunkAt(pos) || !level.getBlockState(pos).is(BlockTags.LEAVES)
            || !level.getBlockState(pos.above()).isAir() || !level.getBlockState(pos.above(2)).isAir()) {
            continue;
         }
         double gap = from == null ? 36.0 : pos.distSqr(from);
         if (gap >= 9.0 && gap <= 81.0) {
            found.add(pos);
         }
      }
      return found.isEmpty() ? null : found.get(level.random.nextInt(found.size()));
   }
}
