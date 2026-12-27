package ru.horror.deadnun.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public final class NunPrey {
   public static void move(Mob var0, double var1, double var3, double var5) {
      Level var7 = var0.level();
      double var8 = var0.getY();
      if (free(var7, var1, var3, var5)) {
         var0.setPos(var1, var3, var5);
      } else if (free(var7, var1, var8, var5)) {
         var0.setPos(var1, var8, var5);
      }
   }

   private static boolean free(Level var0, double var1, double var3, double var5) {
      BlockPos var7 = new BlockPos((int)Math.floor(var1), (int)Math.floor(var3 + 0.2), (int)Math.floor(var5));
      return var0.getBlockState(var7).getCollisionShape(var0, var7).isEmpty();
   }
}
