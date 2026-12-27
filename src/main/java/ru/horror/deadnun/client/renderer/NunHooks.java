package ru.horror.deadnun.client.renderer;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import ru.horror.deadnun.entity.DeadNunEntity;

public final class NunHooks {
   public static int mood(DeadNunEntity var0) {
      float var1 = var0.getYRot() * (float) (Math.PI / 180.0);
      BlockPos var2 = var0.blockPosition();
      BlockPos var3 = var2.offset(Math.round(-((float)Math.sin(var1))), 0, Math.round((float)Math.cos(var1)));
      Level var4 = var0.level();
      int var5 = 0;

      for (BlockPos var9 : new BlockPos[]{var2, var3}) {
         if (!solid(var4, var9)) {
            if (solid(var4, var9.above(1))) {
               var5 = 2;
            } else if (solid(var4, var9.above(2))) {
               var5 = Math.max(var5, 1);
            }
         }
      }

      if (var0.getMood() == DeadNunEntity.KNOCKING || var0.getMood() == DeadNunEntity.WAVE || var0.getMood() == DeadNunEntity.LEAP || var0.getMood() == DeadNunEntity.HANGING) {
         var5 = 0;
      }
      return var0.getMood() + 100 * var5;
   }

   private static boolean solid(Level var0, BlockPos var1) {
      return !var0.getBlockState(var1).getCollisionShape(var0, var1).isEmpty();
   }
}
