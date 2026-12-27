package ru.horror.deadnun.client.model;

import java.util.Random;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import ru.horror.deadnun.client.state.DeadNunRenderState;

final class NunExtras {
   static final int HAIR = 150;
   static final float[][] FLAT = new float[][]{
      {0.0F, 0.0F, 0.0F},
      {0.05F, 0.0F, 0.0F},
      {-0.1F, 0.0F, 0.0F},
      {0.0F, 0.0F, 0.0F},
      {0.3F, 0.0F, 0.0F},
      {-1.38F, -0.3F, -0.8F},
      {0.24F, -0.12F, 0.85F},
      {0.66F, 0.81F, -1.47F},
      {-0.36F, -0.31F, -1.63F},
      {1.32F, -0.83F, 1.62F},
      {0.02F, 0.5F, -0.28F},
      {-1.36F, 0.28F, 0.86F},
      {0.2F, 0.02F, -0.88F},
      {-0.35F, 0.99F, -1.07F},
      {-0.35F, 0.27F, 1.64F},
      {2.0F, 0.78F, -0.68F},
      {0.58F, -1.11F, -0.43F}
   };
   static final float[][] CROUCH = new float[][]{
      {-0.15F, 0.0F, 0.0F},
      {0.38F, 0.0F, 0.0F},
      {-0.25F, 0.0F, 0.0F},
      {-0.35F, 0.0F, 0.0F},
      {0.42F, 0.0F, 0.0F},
      {-0.45F, 0.0F, -1.05F},
      {-0.35F, 0.0F, 0.95F},
      {0.3F, 0.0F, 0.1F},
      {-0.55F, 0.0F, -0.3F},
      {1.15F, 0.0F, 0.18F},
      {-0.7F, 0.0F, 0.15F},
      {-0.45F, 0.0F, 1.05F},
      {-0.35F, 0.0F, -0.95F},
      {0.3F, 0.0F, -0.1F},
      {-0.55F, 0.0F, 0.3F},
      {1.15F, 0.0F, -0.18F},
      {-0.7F, 0.0F, -0.15F}
   };
   static final String[] NAMES = new String[]{
      "hips",
      "chest",
      "neck",
      "head",
      "jaw",
      "leftArm",
      "leftForearm",
      "leftHand",
      "leftLeg",
      "leftShin",
      "leftFoot",
      "rightArm",
      "rightForearm",
      "rightHand",
      "rightLeg",
      "rightShin",
      "rightFoot"
   };

   static String names(int var0) {
      return NAMES[var0];
   }

   static LayerDefinition create(MeshDefinition var0, int var1, int var2) {
      PartDefinition var3 = var0.getRoot().getChild("hips").getChild("chest").getChild("neck").getChild("head");

      for (int var4 = 55; var4 <= 100; var4++) {
         var3.addOrReplaceChild("c" + var4, CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
      }

      Random var15 = new Random(7L);
      int var5 = 0;

      while (var5 < 400) {
         float var6 = var15.nextFloat() * 2.0F - 1.0F;
         float var7 = 0.15F - var15.nextFloat() * 1.15F;
         float var8 = var15.nextFloat() * 2.0F - 1.0F;
         float var9 = (float)Math.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
         var6 /= var9;
         var7 /= var9;
         var8 /= var9;
         if (!(var8 < -0.35F) || !(var7 > -0.75F)) {
            float var10 = 3.5F + var15.nextFloat() * 2.5F;
            float var11 = 0.2F + var15.nextFloat() * 0.22F;
            PartDefinition var12 = var3;

            for (int var13 = 0; var13 < 3; var13++) {
               PartPose var14 = var13 == 0
                  ? PartPose.offsetAndRotation(var6 * 3.9F, var7 * 3.5F - 2.3F, var8 * 3.0F - 2.2F, 0.0F, 0.0F, 0.0F)
                  : PartPose.offsetAndRotation(0.0F, var10, 0.0F, 0.0F, 0.0F, 0.0F);
               var12 = var12.addOrReplaceChild(
                  "h" + var5 + "_" + var13,
                  CubeListBuilder.create().texOffs(0, 0).addBox(-var11 / 2.0F, 0.0F, -var11 / 2.0F, var11, var10 + 0.15F, var11),
                  var14
               );
               var11 *= 0.75F;
            }

            var5++;
         }
      }

      return LayerDefinition.create(var0, var1, var2);
   }

   static void animate(DeadNunModel var0, DeadNunRenderState var1) {
      int var2 = var1.mood / 100;
      var1.mood %= 100;
      if (var2 > 0) {
         var1.mood += 100;
      }

      float var3 = var1.ageInTicks;
      float var4 = var3 % 90.0F / 40.0F;
      int var5 = -1;
      float var6 = 0.0F;
      if ((var1.mood == 0 || var1.mood == 8) && var1.grab < 0.01F && var1.deathTime <= 0.0F && var4 < 1.0F) {
         var5 = new Random((long)(var3 / 90.0F) * 7919L).nextInt(9);
         var6 = Math.min(1.0F, (float)Math.sin(Math.PI * var4) * 1.8F);
      }

      if (var5 == 4) {
         var1.grab = var6;
         var1.preyX = 0.0F;
         var1.preyY = 8.0F;
         var1.preyZ = -58.0F;
      }

      var0.animateTail(var1);
      if (var5 == 0) {
         var0.head.zRot += 6.2832F * var4 * var4 * (3.0F - 2.0F * var4);
      }

      if (var5 == 1) {
         var0.chest.zRot = var0.chest.zRot + (float)Math.sin(var3 * 2.9F) * 0.5F * var6;
         var0.head.yRot = var0.head.yRot + (float)Math.sin(var3 * 4.1F) * 0.9F * var6;
         var0.jaw.xRot = var0.jaw.xRot + (float)Math.abs(Math.sin(var3 * 3.3F)) * var6;
         var0.hips.y = var0.hips.y + (float)Math.sin(var3 * 3.7F) * 1.5F * var6;
      }

      if (var5 == 2) {
         var0.chest.xRot -= 0.9F * var6;
         var0.neck.xRot -= 0.6F * var6;
         var0.head.xRot -= 0.7F * var6;
         var0.jaw.xRot += 1.2F * var6;
      }

      if (var5 == 3) {
         var0.head.yRot += 1.6F * var6 * var6 * var6;
         var0.head.zRot += 0.9F * var6 * var6 * var6;
      }

      if (var1.mood == 7 && var3 % 80.0F >= 40.0F) {
         float var7 = 0.5F + 0.5F * (float)Math.sin(var3 * 0.7F);
         var0.rightArm.xRot = -0.46F + -0.14F * var7;
         var0.leftArm.xRot = -0.59F;
         var0.rightArm.yRot = 0.86F + 0.14F * var7;
         var0.leftArm.yRot = -0.63F;
         var0.rightArm.zRot = 0.54F + -0.14F * var7;
         var0.leftArm.zRot = 0.05F;
         var0.rightForearm.xRot = -1.07F + 0.51F * var7;
         var0.leftForearm.xRot = -0.12F;
         var0.rightForearm.yRot = -0.33F + -0.06F * var7;
         var0.leftForearm.yRot = 0.26F;
         var0.rightForearm.zRot = -0.38F + -1.06F * var7;
         var0.leftForearm.zRot = 0.26F;
         var0.rightHand.xRot = 0.64F + 0.53F * var7;
         var0.leftHand.xRot = 1.03F;
         var0.rightHand.yRot = 1.2F + -0.66F * var7;
         var0.leftHand.yRot = 0.04F;
         var0.rightHand.zRot = -0.56F + 0.1F * var7;
         var0.leftHand.zRot = 0.02F;
      }

      float var22 = Math.min(1.0F, var1.deathTime / 20.0F);
      float var8 = var5 == 5 ? var6 : var22;
      var0.hips.y += 6.0F * var8;
      var0.head.zRot += 1.3F * var8;
      var0.jaw.xRot += 1.1F * var8;
      var0.chest.zRot += 0.5F * var8;
      float var9 = Math.min(var1.walkAnimationSpeed * 1.6F, 1.0F);
      float var10 = var1.walkAnimationPos * 0.85F;
      ModelPart[] var11 = new ModelPart[]{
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

      for (int var12 = 0; var12 < var11.length; var12++) {
         float var13 = (var12 + 1.0F) / var11.length;
         float var14 = var9 * (1.0F - var1.grab) * var13;
         var11[var12].x = var11[var12].x + (float)Math.sin(var10 - var13 * 5.0F) * 9.0F * var14;
         var11[var12].y = var11[var12].y + (float)Math.sin(var10 * 2.0F - var13 * 7.0F) * 3.5F * var14;
      }

      float var23 = 1.0F + 0.08F * var1.stand;
      var0.hips.xScale = var0.hips.yScale = var0.hips.zScale = var2 > 0 ? 1.0F : var23;
      if (var2 == 0) {
         var0.hips.y = 24.0F - var23 * (24.0F - var0.hips.y);
      } else {
         ModelPart[] var24 = new ModelPart[]{
            var0.hips,
            var0.hips.getChild("chest"),
            var0.hips.getChild("chest").getChild("neck"),
            var0.hips.getChild("chest").getChild("neck").getChild("head"),
            var0.hips.getChild("chest").getChild("neck").getChild("head").getChild("jaw"),
            var0.hips.getChild("chest").getChild("left_arm"),
            var0.hips.getChild("chest").getChild("left_arm").getChild("left_forearm"),
            var0.hips.getChild("chest").getChild("left_arm").getChild("left_forearm").getChild("left_hand"),
            var0.hips.getChild("left_leg"),
            var0.hips.getChild("left_leg").getChild("left_shin"),
            var0.hips.getChild("left_leg").getChild("left_shin").getChild("left_foot"),
            var0.hips.getChild("chest").getChild("right_arm"),
            var0.hips.getChild("chest").getChild("right_arm").getChild("right_forearm"),
            var0.hips.getChild("chest").getChild("right_arm").getChild("right_forearm").getChild("right_hand"),
            var0.hips.getChild("right_leg"),
            var0.hips.getChild("right_leg").getChild("right_shin"),
            var0.hips.getChild("right_leg").getChild("right_shin").getChild("right_foot")
         };
         float[][] var26 = var2 == 2 ? FLAT : CROUCH;

         for (int var15 = 0; var15 < var24.length; var15++) {
            var24[var15].xRot = var26[var15][0];
            var24[var15].yRot = var26[var15][1];
            var24[var15].zRot = var26[var15][2];
            if (names(var15).endsWith("Arm") || names(var15).endsWith("Leg")) {
               float var16 = (float)Math.sin(var10 + (!names(var15).equals("leftArm") && !names(var15).equals("rightLeg") ? 3.1416F : 0.0F)) * var9;
               if (var2 == 2) {
                  var24[var15].yRot += 0.3F * var16;
               } else {
                  var24[var15].xRot += 0.4F * var16;
               }
            }
         }

         var0.hips.y = var2 == 2 ? 17.5F : 5.0F;
         if (var2 == 2) {
            for (int var28 = 0; var28 < 22; var28++) {
               ModelPart var30 = var11[var28];
               var30.y = var30.y + (24.0F - var30.y) * 0.6F;
            }
         }
      }

      float var25 = var0.hips.xRot + var0.chest.xRot + var0.neck.xRot + var0.head.xRot;
      float var27 = var0.chest.zRot + var0.head.zRot;

      for (int var29 = 0; var29 < 400; var29++) {
         ModelPart var31 = var0.head.getChild("h" + var29 + "_0");
         ModelPart var17 = var31.getChild("h" + var29 + "_1");
         ModelPart var18 = var17.getChild("h" + var29 + "_2");
         float var19 = Math.signum(var31.x);
         float var20 = (float)Math.sin(var1.ageInTicks * 0.12F + var29);
         float var21 = var9 * (0.8F + (float)Math.sin(var10 * 2.0F + var29) * 0.2F);
         var31.xRot = -var25 + var21 * 0.7F + var20 * 0.05F;
         var31.zRot = -var27 - var19 * (0.12F + var29 % 5 * 0.04F);
         var17.xRot = var21 * 0.35F + var20 * 0.07F;
         var17.zRot = var19 * 0.1F;
         var18.xRot = var21 * 0.3F + (float)Math.sin(var1.ageInTicks * 0.12F + var29 - 1.0F) * 0.1F;
      }
   }
}
