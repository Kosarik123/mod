package ru.horror.deadnun.client.model;

import net.minecraft.client.model.geom.ModelPart;
import ru.horror.deadnun.client.state.DeadNunRenderState;

final class TailCoil {
   private static final int N = 22;
   private static final int LEAD = 6;
   private static final float RADIUS = 8.0F;
   private static final float HEIGHT = 12.0F;
   private static final float THICK = 0.4F;
   private static final float LENGTH = 160.0F;

   private static float dist(float[] var0, float[] var1) {
      float var2 = var1[0] - var0[0];
      float var3 = var1[1] - var0[1];
      float var4 = var1[2] - var0[2];
      return (float)Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
   }

   static void animate(DeadNunModel var0, DeadNunRenderState var1) {
      NunExtras.animate(var0, var1);
      float var2 = Math.min(1.0F, var1.grab);
      float var3 = var2 * var2 * (3.0F - 2.0F * var2);
      ModelPart[] var4 = new ModelPart[]{
         var0.tail0,
         var0.tail1,
         var0.tail2,
         var0.tail3,
         var0.tail4,
         var0.tail5,
         var0.tail6,
         var0.tail7,
         var0.tail8,
         var0.tail9,
         var0.tail10,
         var0.tail11,
         var0.tail12,
         var0.tail13,
         var0.tail14,
         var0.tail15,
         var0.tail16,
         var0.tail17,
         var0.tail18,
         var0.tail19,
         var0.tail20,
         var0.tail21
      };
      float[][] var5 = new float[23][3];

      for (int var6 = 0; var6 < 22; var6++) {
         var5[var6] = new float[]{var4[var6].x, var4[var6].y, var4[var6].z};
      }

      ModelPart var39 = var4[21];
      double var7 = var39.zScale * 3.8;
      double var9 = Math.cos(var39.xRot) * var7;
      var5[22] = new float[]{
         (float)(var39.x + Math.sin(var39.yRot) * var9), (float)(var39.y - Math.sin(var39.xRot) * var7), (float)(var39.z + Math.cos(var39.yRot) * var9)
      };
      float var11 = (var0.hips.y - 5.0F) * (1.0F - var1.stand);

      for (int var12 = 0; var12 <= 22; var12++) {
         var5[var12][1] = var5[var12][1] + var11 * (1.0F - var12 / 22.0F);
      }

      float var40 = 0.0F;

      for (int var13 = 0; var13 < 22; var13++) {
         var40 += dist(var5[var13], var5[var13 + 1]);
      }

      float var41 = Math.max(1.0F, 160.0F / var40);
      float var14 = var5[0][0];
      float var15 = var5[0][2];
      float var16 = var14;
      float var17 = var15;

      for (int var18 = 1; var18 <= 22; var18++) {
         float var19 = var16 + (var5[var18][0] - var14) * var41;
         float var20 = var17 + (var5[var18][2] - var15) * var41;
         var14 = var5[var18][0];
         var15 = var5[var18][2];
         float[] var10000 = var5[var18];
         var16 = var19;
         var10000[0] = var19;
         var10000 = var5[var18];
         var17 = var20;
         var10000[2] = var20;
      }

      float var42 = var5[0][0];
      float var43 = var5[0][1];
      float var44 = var5[0][2];
      double var21 = Math.atan2(var42 - var1.preyX, var44 - var1.preyZ);
      float var23 = var1.preyX + (float)Math.sin(var21) * 8.0F;
      float var24 = var1.preyY + 6.0F;
      float var25 = var1.preyZ + (float)Math.cos(var21) * 8.0F;
      float var26 = (var42 + var23) / 2.0F;
      float var27 = Math.min(var43, var24) - 14.0F;
      float var28 = (var44 + var25) / 2.0F;
      float var29 = 0.0F;
      float[] var30 = new float[]{var42, var43, var44};

      for (int var31 = 1; var31 <= 6; var31++) {
         float var32 = var31 / 6.0F;
         float var33 = 1.0F - var32;
         float[] var34 = new float[]{
            var33 * var33 * var42 + 2.0F * var33 * var32 * var26 + var32 * var32 * var23,
            var33 * var33 * var43 + 2.0F * var33 * var32 * var27 + var32 * var32 * var24,
            var33 * var33 * var44 + 2.0F * var33 * var32 * var28 + var32 * var32 * var25
         };
         var29 += dist(var30, var34);
         var30 = var34;
      }

      float var45 = Math.max(1.5F, Math.min(3.0F, (160.0F - var29) / (float) (Math.PI * 16)));

      for (int var46 = 0; var46 <= 22; var46++) {
         float var35;
         float var48;
         float var50;
         if (var46 <= 6) {
            float var36 = var46 / 6.0F;
            float var37 = 1.0F - var36;
            var48 = var37 * var37 * var42 + 2.0F * var37 * var36 * var26 + var36 * var36 * var23;
            var50 = var37 * var37 * var43 + 2.0F * var37 * var36 * var27 + var36 * var36 * var24;
            var35 = var37 * var37 * var44 + 2.0F * var37 * var36 * var28 + var36 * var36 * var25;
         } else {
            float var53 = (var46 - 6) / 16.0F;
            double var55 = var21 + var53 * var45 * 2.0 * Math.PI;
            var48 = var1.preyX + (float)Math.sin(var55) * 8.0F;
            var50 = var24 - var53 * 12.0F;
            var35 = var1.preyZ + (float)Math.cos(var55) * 8.0F;
         }

         var5[var46][0] = var5[var46][0] + (var48 - var5[var46][0]) * var3;
         var5[var46][1] = var5[var46][1] + (var50 - var5[var46][1]) * var3;
         var5[var46][2] = var5[var46][2] + (var35 - var5[var46][2]) * var3;
      }

      for (int var47 = 0; var47 < 22; var47++) {
         float var49 = var5[var47 + 1][0] - var5[var47][0];
         float var51 = var5[var47 + 1][1] - var5[var47][1];
         float var52 = var5[var47 + 1][2] - var5[var47][2];
         float var54 = (float)Math.sqrt(var49 * var49 + var52 * var52);
         float var56 = (float)Math.sqrt(var54 * var54 + var51 * var51);
         var4[var47].x = var5[var47][0];
         var4[var47].y = var5[var47][1];
         var4[var47].z = var5[var47][2];
         var4[var47].xRot = (float)(-Math.atan2(var51, var54));
         var4[var47].yRot = (float)Math.atan2(var49, var52);
         var4[var47].zScale = Math.max(0.3F, var56 / 3.8F);
         var4[var47].xScale = var4[var47].yScale = 1.0F + 0.4F * var3;
      }

      NunWalls.apply(var0, var1);
   }
}
