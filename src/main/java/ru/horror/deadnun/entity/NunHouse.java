package ru.horror.deadnun.entity;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;

/** Ищет дверь или окно дома и место снаружи, где встать. */
public final class NunHouse {
   public record Place(Vec3 stand, BlockPos target) {
   }

   private NunHouse() {
   }

   public static Place find(ServerLevel level, Player player, boolean windowOnly) {
      BlockPos me = player.blockPosition();
      if (level.canSeeSky(me)) {
         return null; // игрок не под крышей
      }
      List<Place> found = new ArrayList<>();
      for (BlockPos each : BlockPos.betweenClosed(me.offset(-12, -1, -12), me.offset(12, 2, 12))) {
         BlockState state = level.getBlockState(each);
         boolean door = !windowOnly && state.is(BlockTags.DOORS);
         if (!door && !glass(state)) {
            continue;
         }
         BlockPos pos = each.immutable();
         int dx = pos.getX() - me.getX();
         int dz = pos.getZ() - me.getZ();
         if (dx == 0 && dz == 0) {
            continue;
         }
         // шаг наружу: от игрока по главной оси
         int sx = Math.abs(dx) >= Math.abs(dz) ? Integer.signum(dx) : 0;
         int sz = sx == 0 ? Integer.signum(dz) : 0;
         BlockPos out = pos.offset(sx, 0, sz);
         for (int down = 0; down <= 2; down++) {
            BlockPos feet = out.below(down);
            if (!empty(level, feet.below()) && empty(level, feet) && empty(level, feet.above())) {
               found.add(new Place(Vec3.atBottomCenterOf(feet), pos));
               break;
            }
         }
      }
      return found.isEmpty() ? null : found.get(level.random.nextInt(found.size()));
   }

   static boolean glass(BlockState state) {
      return state.is(Tags.Blocks.GLASS) || state.is(Tags.Blocks.GLASS_PANES);
   }

   private static boolean empty(ServerLevel level, BlockPos pos) {
      return level.getBlockState(pos).getCollisionShape(level, pos).isEmpty();
   }

   /** Игрок смотрит на неё; стекло взгляду не мешает. */
   static boolean seenThroughGlass(ServerLevel level, Player player, Vec3 head) {
      Vec3 eye = player.getEyePosition();
      Vec3 to = head.subtract(eye);
      if (player.getViewVector(1.0F).dot(to.normalize()) < 0.8) {
         return false;
      }
      int steps = (int)(to.length() * 4.0) + 1;
      for (int i = 1; i < steps; i++) {
         BlockPos pos = BlockPos.containing(eye.add(to.scale((double)i / steps)));
         if (!empty(level, pos) && !glass(level.getBlockState(pos))) {
            return false;
         }
      }
      return true;
   }
}
