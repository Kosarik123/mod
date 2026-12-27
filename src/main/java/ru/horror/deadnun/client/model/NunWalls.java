package ru.horror.deadnun.client.model;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import ru.horror.deadnun.client.state.DeadNunRenderState;
import ru.horror.deadnun.entity.DeadNunEntity;

public final class NunWalls {
   private static final Map<DeadNunRenderState, NunWalls.Ctx> CTX = new WeakHashMap();
   private static final Map<DeadNunEntity, float[]> LAST = new WeakHashMap();

   public static void capture(DeadNunRenderState var0, DeadNunEntity var1, float var2) {
      NunWalls.Ctx var3 = new NunWalls.Ctx();
      Vec3 var4 = var1.getPosition(var2);
      var3.level = var1.level();
      var3.entity = var1;
      var3.x = var4.x;
      var3.y = var4.y;
      var3.z = var4.z;
      double var5 = var0.bodyRot * (Math.PI / 180.0);
      var3.sin = Math.sin(var5);
      var3.cos = Math.cos(var5);
      CTX.put(var0, var3);
   }

   static void apply(DeadNunModel var0, DeadNunRenderState var1) {
      NunWalls.Ctx var2 = (NunWalls.Ctx)CTX.get(var1);
      if (var2 != null) {
         smooth(var2.entity, var0, var1.ageInTicks);
         hair(var0, var1);
         if (var2.entity.getMood() == DeadNunEntity.LEAP || var2.entity.getMood() == DeadNunEntity.HANGING) {
            return;
         }
         int mood = var2.entity.getMood();
         if (mood != DeadNunEntity.KNOCKING && mood != DeadNunEntity.WAVE) {
            body(var2, var0);
         }
         tail(var2, var0);
      }
   }

   private static void smooth(DeadNunEntity var0, DeadNunModel var1, float var2) {
      ModelPart var3 = var1.hips.getChild("chest");
      ModelPart var4 = var3.getChild("neck");
      ModelPart var5 = var4.getChild("head");
      ModelPart[] var6 = new ModelPart[39];
      int var7 = 0;
      var6[var7++] = var1.hips;
      var6[var7++] = var3;
      var6[var7++] = var4;
      var6[var7++] = var5;
      var6[var7++] = var5.getChild("jaw");

      for (String var11 : new String[]{"left", "right"}) {
         ModelPart var12 = var3.getChild(var11 + "_arm");
         ModelPart var13 = var12.getChild(var11 + "_forearm");
         ModelPart var14 = var1.hips.getChild(var11 + "_leg");
         ModelPart var15 = var14.getChild(var11 + "_shin");
         var6[var7++] = var12;
         var6[var7++] = var13;
         var6[var7++] = var13.getChild(var11 + "_hand");
         var6[var7++] = var14;
         var6[var7++] = var15;
         var6[var7++] = var15.getChild(var11 + "_foot");
      }

      for (ModelPart var32 : tailParts(var1)) {
         var6[var7++] = var32;
      }

      float[] var27 = (float[])LAST.get(var0);
      boolean var29 = var27 == null || var2 - var27[var7 * 6] > 10.0F || var2 < var27[var7 * 6];
      if (var29) {
         var27 = new float[var7 * 6 + 1];
      }

      float var31 = var29 ? 1.0F : (float)(1.0 - Math.exp(-(var2 - var27[var7 * 6]) * 0.45));

      for (int var33 = 0; var33 < var7; var33++) {
         ModelPart var34 = var6[var33];
         float[] var35 = new float[]{var34.x, var34.y, var34.z, var34.xRot, var34.yRot, var34.zRot};

         for (int var36 = 0; var36 < 6; var36++) {
            float var37 = var35[var36] - var27[var33 * 6 + var36];
            if (var36 > 2) {
               var37 = (float)Math.atan2(Math.sin(var37), Math.cos(var37));
            }

            var35[var36] = var27[var33 * 6 + var36] = var29 ? var35[var36] : var27[var33 * 6 + var36] + var37 * var31;
         }

         var34.x = var35[0];
         var34.y = var35[1];
         var34.z = var35[2];
         var34.xRot = var35[3];
         var34.yRot = var35[4];
         var34.zRot = var35[5];
      }

      var27[var7 * 6] = var2;
      LAST.put(var0, var27);
   }

   private static void hair(DeadNunModel var0, DeadNunRenderState var1) {
      ModelPart var2 = var0.hips.getChild("chest");
      ModelPart var3 = var2.getChild("neck");
      ModelPart var4 = var3.getChild("head");
      float var5 = var0.hips.xRot + var2.xRot + var3.xRot + var4.xRot;
      float var6 = var2.zRot + var4.zRot;
      float var7 = var1.ageInTicks;
      float var8 = Math.min(var1.walkAnimationSpeed * 1.6F, 1.0F);

      for (int var9 = 0; var9 < 400; var9++) {
         ModelPart var10 = var4.getChild("h" + var9 + "_0");
         ModelPart var11 = var10.getChild("h" + var9 + "_1");
         ModelPart var12 = var11.getChild("h" + var9 + "_2");
         float var13 = var10.x / 3.9F;
         float var14 = (var10.z + 2.2F) / 3.0F;
         float var15 = var14 < -0.35F ? Math.signum(var13) * 1.0F : var13;
         float var16 = Math.max(var14, 0.0F);
         float var17 = var7 * 0.11F + var9 * 0.07F + var13 * 2.0F;
         float var18 = (float)Math.sin(var17);
         float var19 = (float)Math.sin(var17 - 1.1F);
         float var20 = (float)Math.sin(var17 - 2.2F);
         float var21 = (float)Math.sin(var7 * 0.29F + var9 * 1.7F) * 0.06F;
         var10.xRot = -var5 + var16 * 1.3F + var8 * 0.5F + var18 * 0.12F + var21;
         var10.zRot = -var6 - var15 * 1.4F + var19 * 0.09F;
         var11.xRot = -var16 * 0.8F + var8 * 0.3F + var19 * 0.22F;
         var11.zRot = var15 * 0.9F + var20 * 0.14F;
         var12.xRot = -var16 * 0.4F + var8 * 0.25F + var20 * 0.3F + var21;
         var12.zRot = var15 * 0.35F + var18 * 0.16F;
      }
   }

   private static ModelPart[] tailParts(DeadNunModel var0) {
      return new ModelPart[]{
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
   }

   private static boolean solid(NunWalls.Ctx var0, float[] var1, double var2) {
      double var4 = var1[0] / 16.0;
      double var6 = -var1[2] / 16.0;
      double var8 = var0.x + var4 * var0.cos - var6 * var0.sin;
      double var10 = var0.z + var4 * var0.sin + var6 * var0.cos;
      double var12 = var0.y + Math.max(0.1, (24.0 - var1[1]) / 16.0);

      for (int var14 = floor(var8 - var2); var14 <= floor(var8 + var2); var14++) {
         for (int var15 = floor(var10 - var2); var15 <= floor(var10 + var2); var15++) {
            int var16 = floor(var12);

            for (int var17 = var16 - 1; var17 <= var16; var17++) {
               BlockPos var18 = new BlockPos(var14, var17, var15);

               for (AABB var20 : var0.level.getBlockState(var18).getCollisionShape(var0.level, var18).toAabbs()) {
                  if (var8 > var14 + var20.minX - var2
                     && var8 < var14 + var20.maxX + var2
                     && var10 > var15 + var20.minZ - var2
                     && var10 < var15 + var20.maxZ + var2
                     && var12 > var17 + var20.minY
                     && var12 < var17 + var20.maxY) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static int floor(double var0) {
      return (int)Math.floor(var0);
   }

   private static float[] point(ModelPart[] var0, float var1, float var2, float var3) {
      float[] var4 = new float[]{var1, var2, var3};

      for (int var5 = var0.length - 1; var5 >= 0; var5--) {
         ModelPart var6 = var0[var5];
         double var7 = var4[0] * var6.xScale;
         double var9 = var4[1] * var6.yScale;
         double var11 = var4[2] * var6.zScale;
         double var13 = Math.sin(var6.xRot);
         double var15 = Math.cos(var6.xRot);
         double var17 = var9 * var15 - var11 * var13;
         double var19 = var9 * var13 + var11 * var15;
         var13 = Math.sin(var6.yRot);
         var15 = Math.cos(var6.yRot);
         double var21 = var7 * var15 + var19 * var13;
         double var23 = -var7 * var13 + var19 * var15;
         var13 = Math.sin(var6.zRot);
         var15 = Math.cos(var6.zRot);
         double var25 = var21 * var15 - var17 * var13;
         double var27 = var21 * var13 + var17 * var15;
         var4[0] = (float)var25 + var6.x;
         var4[1] = (float)var27 + var6.y;
         var4[2] = (float)var23 + var6.z;
      }

      return var4;
   }

   private static void body(NunWalls.Ctx var0, DeadNunModel var1) {
      ModelPart var2 = var1.hips;
      ModelPart var3 = var2.getChild("chest");
      ModelPart var4 = var3.getChild("neck");
      ModelPart var5 = var4.getChild("head");
      ModelPart[] var6 = new ModelPart[]{var2, var3, var4, var5};
      float[][] var7 = new float[][]{{0.0F, -2.0F, -6.0F}, {4.0F, -3.0F, -2.0F}, {-4.0F, -3.0F, -2.0F}, {0.0F, -6.0F, -3.0F}};
      ModelPart[] var8 = new ModelPart[]{var2, var3, var4};
      float[] var9 = new float[]{-1.0F, -0.35F, -0.3F};
      ease(var0, var8, var9, var6, var7);

      for (int var10 = 0; var10 < 2; var10++) {
         String var11 = var10 == 0 ? "left" : "right";
         ModelPart var12 = var3.getChild(var11 + "_arm");
         ModelPart var13 = var12.getChild(var11 + "_forearm");
         ModelPart var14 = var13.getChild(var11 + "_hand");
         ModelPart[] var15 = new ModelPart[]{var12, var13, var14};
         ModelPart[] var16 = new ModelPart[]{var2, var3, var12, var13};
         ModelPart[] var17 = new ModelPart[]{var2, var3, var12, var13, var14};
         float var18 = -(var2.xRot + var3.xRot);
         float[] var19 = new float[]{var12.xRot, var13.xRot, var14.xRot};
         float[] var20 = new float[]{var12.yRot, var13.yRot, var14.yRot};
         float[] var21 = new float[]{var12.zRot, var13.zRot, var14.zRot};
         float[] var22 = new float[]{var18, 0.0F, 0.0F};

         for (int var23 = 1;
            var23 <= 10
               && (
                  solid(var0, point(var16, 0.0F, 0.0F, 0.0F), 0.08)
                     || solid(var0, point(var17, 0.0F, 0.0F, 0.0F), 0.08)
                     || solid(var0, point(var17, 0.0F, 0.0F, -6.0F), 0.05)
               );
            var23++
         ) {
            float var24 = var23 / 10.0F;

            for (int var25 = 0; var25 < 3; var25++) {
               var15[var25].xRot = var19[var25] + (var22[var25] - var19[var25]) * var24;
               var15[var25].yRot = var20[var25] * (1.0F - var24);
               var15[var25].zRot = var21[var25] * (1.0F - var24);
            }
         }
      }
   }

   private static void ease(NunWalls.Ctx var0, ModelPart[] var1, float[] var2, ModelPart[] var3, float[][] var4) {
      float[] var5 = new float[var1.length];

      for (int var6 = 0; var6 < var1.length; var6++) {
         var5[var6] = var1[var6].xRot;
      }

      for (int var12 = 1; var12 <= 10; var12++) {
         boolean var7 = false;

         for (float[] var11 : var4) {
            var7 |= solid(var0, point(var3, var11[0], var11[1], var11[2]), 0.03);
         }

         if (!var7) {
            return;
         }

         float var13 = var12 / 10.0F;

         for (int var14 = 0; var14 < var1.length; var14++) {
            var1[var14].xRot = var5[var14] + (var2[var14] - var5[var14]) * var13;
         }
      }
   }

   private static void tail(NunWalls.Ctx var0, DeadNunModel var1) {
      ModelPart[] var2 = tailParts(var1);
      float[][] var3 = new float[var2.length][];

      for (int var4 = 0; var4 < var2.length; var4++) {
         double var5 = 3.8 * var2[var4].zScale;
         double var7 = Math.cos(var2[var4].xRot) * var5;
         var3[var4] = new float[]{
            (float)(Math.sin(var2[var4].yRot) * var7), (float)(-Math.sin(var2[var4].xRot) * var5), (float)(Math.cos(var2[var4].yRot) * var7)
         };
      }

      float[] var30 = new float[]{var2[0].x, var2[0].y, var2[0].z};
      float var31 = var30[0];
      float var6 = var30[2];

      for (int var32 = 1; var32 <= 8 && solid(var0, var30, 0.1); var32++) {
         var30[0] = var31 * (1.0F - var32 / 8.0F);
         var30[2] = var6 * (1.0F - var32 / 8.0F);
      }

      double[] var33 = new double[]{0.0, 25.0, -25.0, 50.0, -50.0, 75.0, -75.0, 100.0, -100.0, 130.0, -130.0, 160.0, -160.0, 180.0};
      double var8 = 0.0;

      for (int var10 = 0; var10 < var2.length; var10++) {
         float[] var11 = var3[var10];
         float[] var12 = null;
         double var13 = var8;

         label51:
         for (int var15 = 0; var15 < 2; var15++) {
            for (double var19 : var33) {
               double var21 = var8 + Math.toRadians(var19);
               double var23 = Math.sin(var21);
               double var25 = Math.cos(var21);
               float[] var27 = new float[]{
                  (float)(var11[0] * var25 + var11[2] * var23), var15 == 0 ? var11[1] : -3.0F, (float)(-var11[0] * var23 + var11[2] * var25)
               };
               float[] var28 = new float[]{var30[0] + var27[0], var30[1] + var27[1], var30[2] + var27[2]};
               float[] var29 = new float[]{var30[0] + var27[0] / 2.0F, var30[1] + var27[1] / 2.0F, var30[2] + var27[2] / 2.0F};
               if (!solid(var0, var29, 0.1) && !solid(var0, var28, 0.1)) {
                  var12 = var27;
                  var13 = var21;
                  break label51;
               }
            }
         }

         if (var12 == null) {
            var12 = new float[]{0.0F, 0.0F, 0.0F};
         }

         var8 = var13;
         double var34 = Math.hypot(var12[0], var12[2]);
         double var35 = Math.hypot(var34, var12[1]);
         var2[var10].x = var30[0];
         var2[var10].y = var30[1];
         var2[var10].z = var30[2];
         if (var35 > 0.0) {
            var2[var10].xRot = (float)(-Math.atan2(var12[1], var34));
            var2[var10].yRot = (float)Math.atan2(var12[0], var12[2]);
         }

         var2[var10].zScale = (float)(var35 / 3.8);
         var30 = new float[]{var30[0] + var12[0], var30[1] + var12[1], var30[2] + var12[2]};
      }
   }

   private static final class Ctx {
      Level level;
      DeadNunEntity entity;
      double x;
      double y;
      double z;
      double sin;
      double cos;
   }
}
