package ru.horror.deadnun.client.model;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import ru.horror.deadnun.client.renderer.NunHooks;
import ru.horror.deadnun.entity.DeadNunEntity;
import ru.horror.deadnun.client.state.DeadNunRenderState;

public final class DeadNunModel extends HierarchicalModel<DeadNunEntity> {
   private final ModelPart root;
   private final DeadNunRenderState state = new DeadNunRenderState();
   private static final float STAND_DY = -3.13F;
   final ModelPart hips;
   final ModelPart chest;
   final ModelPart neck;
   final ModelPart head;
   final ModelPart jaw;
   final ModelPart leftArm;
   final ModelPart leftForearm;
   final ModelPart leftHand;
   private final ModelPart leftFinger0;
   private final ModelPart leftFinger0Tip;
   private final ModelPart leftFinger1;
   private final ModelPart leftFinger1Tip;
   private final ModelPart leftFinger2;
   private final ModelPart leftFinger2Tip;
   private final ModelPart leftFinger3;
   private final ModelPart leftFinger3Tip;
   private final ModelPart leftLeg;
   private final ModelPart leftShin;
   private final ModelPart leftFoot;
   final ModelPart rightArm;
   final ModelPart rightForearm;
   final ModelPart rightHand;
   private final ModelPart rightFinger0;
   private final ModelPart rightFinger0Tip;
   private final ModelPart rightFinger1;
   private final ModelPart rightFinger1Tip;
   private final ModelPart rightFinger2;
   private final ModelPart rightFinger2Tip;
   private final ModelPart rightFinger3;
   private final ModelPart rightFinger3Tip;
   private final ModelPart rightLeg;
   private final ModelPart rightShin;
   private final ModelPart rightFoot;
   final ModelPart tail0;
   final ModelPart tail1;
   final ModelPart tail2;
   final ModelPart tail3;
   final ModelPart tail4;
   final ModelPart tail5;
   final ModelPart tail6;
   final ModelPart tail7;
   final ModelPart tail8;
   final ModelPart tail9;
   final ModelPart tail10;
   final ModelPart tail11;
   final ModelPart tail12;
   final ModelPart tail13;
   final ModelPart tail14;
   final ModelPart tail15;
   final ModelPart tail16;
   final ModelPart tail17;
   final ModelPart tail18;
   final ModelPart tail19;
   final ModelPart tail20;
   final ModelPart tail21;

   public DeadNunModel(ModelPart root) {
      this.root = root;
      this.hips = root.getChild("hips");
      this.chest = this.hips.getChild("chest");
      this.neck = this.chest.getChild("neck");
      this.head = this.neck.getChild("head");
      this.jaw = this.head.getChild("jaw");
      this.leftArm = this.chest.getChild("left_arm");
      this.leftForearm = this.leftArm.getChild("left_forearm");
      this.leftHand = this.leftForearm.getChild("left_hand");
      this.leftFinger0 = this.leftHand.getChild("left_finger0");
      this.leftFinger0Tip = this.leftFinger0.getChild("left_finger0_tip");
      this.leftFinger1 = this.leftHand.getChild("left_finger1");
      this.leftFinger1Tip = this.leftFinger1.getChild("left_finger1_tip");
      this.leftFinger2 = this.leftHand.getChild("left_finger2");
      this.leftFinger2Tip = this.leftFinger2.getChild("left_finger2_tip");
      this.leftFinger3 = this.leftHand.getChild("left_finger3");
      this.leftFinger3Tip = this.leftFinger3.getChild("left_finger3_tip");
      this.leftLeg = this.hips.getChild("left_leg");
      this.leftShin = this.leftLeg.getChild("left_shin");
      this.leftFoot = this.leftShin.getChild("left_foot");
      this.rightArm = this.chest.getChild("right_arm");
      this.rightForearm = this.rightArm.getChild("right_forearm");
      this.rightHand = this.rightForearm.getChild("right_hand");
      this.rightFinger0 = this.rightHand.getChild("right_finger0");
      this.rightFinger0Tip = this.rightFinger0.getChild("right_finger0_tip");
      this.rightFinger1 = this.rightHand.getChild("right_finger1");
      this.rightFinger1Tip = this.rightFinger1.getChild("right_finger1_tip");
      this.rightFinger2 = this.rightHand.getChild("right_finger2");
      this.rightFinger2Tip = this.rightFinger2.getChild("right_finger2_tip");
      this.rightFinger3 = this.rightHand.getChild("right_finger3");
      this.rightFinger3Tip = this.rightFinger3.getChild("right_finger3_tip");
      this.rightLeg = this.hips.getChild("right_leg");
      this.rightShin = this.rightLeg.getChild("right_shin");
      this.rightFoot = this.rightShin.getChild("right_foot");
      this.tail0 = root.getChild("tail0");
      this.tail1 = root.getChild("tail1");
      this.tail2 = root.getChild("tail2");
      this.tail3 = root.getChild("tail3");
      this.tail4 = root.getChild("tail4");
      this.tail5 = root.getChild("tail5");
      this.tail6 = root.getChild("tail6");
      this.tail7 = root.getChild("tail7");
      this.tail8 = root.getChild("tail8");
      this.tail9 = root.getChild("tail9");
      this.tail10 = root.getChild("tail10");
      this.tail11 = root.getChild("tail11");
      this.tail12 = root.getChild("tail12");
      this.tail13 = root.getChild("tail13");
      this.tail14 = root.getChild("tail14");
      this.tail15 = root.getChild("tail15");
      this.tail16 = root.getChild("tail16");
      this.tail17 = root.getChild("tail17");
      this.tail18 = root.getChild("tail18");
      this.tail19 = root.getChild("tail19");
      this.tail20 = root.getChild("tail20");
      this.tail21 = root.getChild("tail21");
   }

   private static PartDefinition bone(PartDefinition parent, String name, float x, float y, float z, float rx, float ry, float rz) {
      return parent.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.offsetAndRotation(x, y, z, rx, ry, rz));
   }

   private static void box(
      PartDefinition parent,
      String name,
      int u,
      int v,
      float x,
      float y,
      float z,
      float w,
      float h,
      float d,
      float px,
      float py,
      float pz,
      float rx,
      float ry,
      float rz
   ) {
      parent.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v).addBox(x, y, z, w, h, d), PartPose.offsetAndRotation(px, py, pz, rx, ry, rz));
   }

   private static void build0(PartDefinition p) {
      box(p, "c0", 121, 65, -2.3F, -0.955F, -1.1F, 4.6F, 1.91F, 2.2F, 0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 172, 65, -2.295F, -0.955F, -1.085F, 4.59F, 1.91F, 2.17F, 0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 202, 65, -2.29F, -0.955F, -1.07F, 4.58F, 1.91F, 2.14F, 0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 217, 65, -2.285F, -0.955F, -1.055F, 4.57F, 1.91F, 2.11F, 0.0F, 0.0F, -2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 76, 53, -2.9F, -1.2F, -1.1F, 5.8F, 2.4F, 2.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 116, 53, -2.895F, -1.2F, -1.085F, 5.79F, 2.4F, 2.17F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c6", 179, 53, -2.89F, -1.2F, -1.07F, 5.78F, 2.4F, 2.14F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c7", 0, 59, -2.885F, -1.2F, -1.055F, 5.77F, 2.4F, 2.11F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c8", 167, 59, -2.5F, -1.035F, -1.1F, 5.0F, 2.07F, 2.2F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 204, 59, -2.495F, -1.035F, -1.085F, 4.99F, 2.07F, 2.17F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c10", 220, 59, -2.49F, -1.035F, -1.07F, 4.98F, 2.07F, 2.14F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c11", 13, 65, -2.485F, -1.035F, -1.055F, 4.97F, 2.07F, 2.11F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c12", 0, 76, -1.6F, -0.665F, -1.1F, 3.2F, 1.33F, 2.2F, 0.0F, 0.0F, 3.4F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 55, 76, -1.595F, -0.665F, -1.085F, 3.19F, 1.33F, 2.17F, 0.0F, 0.0F, 3.4F, 0.0F, 0.0F, 0.785F);
      box(p, "c14", 101, 76, -1.59F, -0.665F, -1.07F, 3.18F, 1.33F, 2.14F, 0.0F, 0.0F, 3.4F, 0.0F, 0.0F, 1.571F);
      box(p, "c15", 155, 76, -1.585F, -0.665F, -1.055F, 3.17F, 1.33F, 2.11F, 0.0F, 0.0F, 3.4F, 0.0F, 0.0F, 2.356F);
   }

   private static void build1(PartDefinition p) {
      box(p, "c0", 59, 71, -2.0F, -0.83F, -1.05F, 4.0F, 1.66F, 2.1F, 0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 104, 71, -1.995F, -0.83F, -1.035F, 3.99F, 1.66F, 2.07F, 0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 135, 71, -1.99F, -0.83F, -1.02F, 3.98F, 1.66F, 2.04F, 0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 166, 71, -1.985F, -0.83F, -1.005F, 3.97F, 1.66F, 2.01F, 0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 49, 65, -2.5F, -1.035F, -1.05F, 5.0F, 2.07F, 2.1F, 0.0F, -0.2F, -2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 85, 65, -2.495F, -1.035F, -1.035F, 4.99F, 2.07F, 2.07F, 0.0F, -0.2F, -2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c6", 136, 65, -2.49F, -1.035F, -1.02F, 4.98F, 2.07F, 2.04F, 0.0F, -0.2F, -2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c7", 187, 65, -2.485F, -1.035F, -1.005F, 4.97F, 2.07F, 2.01F, 0.0F, -0.2F, -2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c8", 199, 39, -3.6F, -1.49F, -1.05F, 7.2F, 2.98F, 2.1F, 0.0F, -0.5F, -3.8F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 0, 46, -3.595F, -1.49F, -1.035F, 7.19F, 2.98F, 2.07F, 0.0F, -0.5F, -3.8F, 0.0F, 0.0F, 0.785F);
      box(p, "c10", 46, 46, -3.59F, -1.49F, -1.02F, 7.18F, 2.98F, 2.04F, 0.0F, -0.5F, -3.8F, 0.0F, 0.0F, 1.571F);
      box(p, "c11", 105, 46, -3.585F, -1.49F, -1.005F, 7.17F, 2.98F, 2.01F, 0.0F, -0.5F, -3.8F, 0.0F, 0.0F, 2.356F);
      box(p, "c12", 209, 11, -4.5F, -1.865F, -1.05F, 9.0F, 3.73F, 2.1F, 0.0F, -0.8F, -5.6F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 58, 18, -4.495F, -1.865F, -1.035F, 8.99F, 3.73F, 2.07F, 0.0F, -0.8F, -5.6F, 0.0F, 0.0F, 0.785F);
      box(p, "c14", 116, 18, -4.49F, -1.865F, -1.02F, 8.98F, 3.73F, 2.04F, 0.0F, -0.8F, -5.6F, 0.0F, 0.0F, 1.571F);
      box(p, "c15", 174, 18, -4.485F, -1.865F, -1.005F, 8.97F, 3.73F, 2.01F, 0.0F, -0.8F, -5.6F, 0.0F, 0.0F, 2.356F);
      box(p, "c16", 6, 0, -5.0F, -2.07F, -1.05F, 10.0F, 4.14F, 2.1F, 0.0F, -1.0F, -7.6F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 32, 0, -4.995F, -2.07F, -1.035F, 9.99F, 4.14F, 2.07F, 0.0F, -1.0F, -7.6F, 0.0F, 0.0F, 0.785F);
      box(p, "c18", 58, 0, -4.99F, -2.07F, -1.02F, 9.98F, 4.14F, 2.04F, 0.0F, -1.0F, -7.6F, 0.0F, 0.0F, 1.571F);
      box(p, "c19", 84, 0, -4.985F, -2.07F, -1.005F, 9.97F, 4.14F, 2.01F, 0.0F, -1.0F, -7.6F, 0.0F, 0.0F, 2.356F);
      box(p, "c20", 35, 11, -4.6F, -1.905F, -1.05F, 9.2F, 3.81F, 2.1F, 0.0F, -1.0F, -9.4F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 93, 11, -4.595F, -1.905F, -1.035F, 9.19F, 3.81F, 2.07F, 0.0F, -1.0F, -9.4F, 0.0F, 0.0F, 0.785F);
      box(p, "c22", 185, 11, -4.59F, -1.905F, -1.02F, 9.18F, 3.81F, 2.04F, 0.0F, -1.0F, -9.4F, 0.0F, 0.0F, 1.571F);
      box(p, "c23", 0, 18, -4.585F, -1.905F, -1.005F, 9.17F, 3.81F, 2.01F, 0.0F, -1.0F, -9.4F, 0.0F, 0.0F, 2.356F);
      box(p, "c24", 190, 46, -3.4F, -1.41F, -1.05F, 6.8F, 2.82F, 2.1F, 0.0F, -0.8F, -10.9F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 235, 46, -3.395F, -1.41F, -1.035F, 6.79F, 2.82F, 2.07F, 0.0F, -0.8F, -10.9F, 0.0F, 0.0F, 0.785F);
      box(p, "c26", 12, 53, -3.39F, -1.41F, -1.02F, 6.78F, 2.82F, 2.04F, 0.0F, -0.8F, -10.9F, 0.0F, 0.0F, 1.571F);
      box(p, "c27", 43, 53, -3.385F, -1.41F, -1.005F, 6.77F, 2.82F, 2.01F, 0.0F, -0.8F, -10.9F, 0.0F, 0.0F, 2.356F);
      box(p, "c28", 0, 71, -2.1F, -0.87F, -1.05F, 4.2F, 1.74F, 2.1F, 0.0F, -0.6F, -12.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 14, 71, -2.095F, -0.87F, -1.035F, 4.19F, 1.74F, 2.07F, 0.0F, -0.6F, -12.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c30", 28, 71, -2.09F, -0.87F, -1.02F, 4.18F, 1.74F, 2.04F, 0.0F, -0.6F, -12.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c31", 73, 71, -2.085F, -0.87F, -1.005F, 4.17F, 1.74F, 2.01F, 0.0F, -0.6F, -12.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c32", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -2.2F, -0.5F, -0.5F, 0.0F, 0.0F);
      box(p, "c33", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -2.6F, -1.8F, -0.5F, 0.0F, 0.0F);
      box(p, "c34", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -3.0F, -3.1F, -0.5F, 0.0F, 0.0F);
      box(p, "c35", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -4.0F, -4.4F, -0.5F, 0.0F, 0.0F);
      box(p, "c36", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -5.0F, -5.7F, -0.5F, 0.0F, 0.0F);
      box(p, "c37", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -5.6F, -7.0F, -0.5F, 0.0F, 0.0F);
      box(p, "c38", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -5.9F, -8.3F, -0.5F, 0.0F, 0.0F);
      box(p, "c39", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -5.7F, -9.6F, -0.5F, 0.0F, 0.0F);
      box(p, "c40", 173, 91, -0.45F, -0.9F, -0.45F, 0.9F, 1.4F, 0.9F, 0.0F, -4.8F, -10.9F, -0.5F, 0.0F, 0.0F);
   }

   private static void build2(PartDefinition p) {
      box(p, "c0", 151, 86, -1.55F, -0.64F, -0.75F, 3.1F, 1.28F, 1.5F, 0.0F, -0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 173, 86, -1.545F, -0.64F, -0.735F, 3.09F, 1.28F, 1.47F, 0.0F, -0.0F, 0.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 194, 86, -1.54F, -0.64F, -0.72F, 3.08F, 1.28F, 1.44F, 0.0F, -0.0F, 0.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 225, 86, -1.535F, -0.64F, -0.705F, 3.07F, 1.28F, 1.41F, 0.0F, -0.0F, 0.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 184, 86, -1.5F, -0.62F, -0.75F, 3.0F, 1.24F, 1.5F, 0.0F, -0.15F, -1.1F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 205, 86, -1.495F, -0.62F, -0.735F, 2.99F, 1.24F, 1.47F, 0.0F, -0.15F, -1.1F, 0.0F, 0.0F, 0.785F);
      box(p, "c6", 235, 86, -1.49F, -0.62F, -0.72F, 2.98F, 1.24F, 1.44F, 0.0F, -0.15F, -1.1F, 0.0F, 0.0F, 1.571F);
      box(p, "c7", 10, 91, -1.485F, -0.62F, -0.705F, 2.97F, 1.24F, 1.41F, 0.0F, -0.15F, -1.1F, 0.0F, 0.0F, 2.356F);
      box(p, "c8", 215, 86, -1.45F, -0.6F, -0.75F, 2.9F, 1.2F, 1.5F, 0.0F, -0.3F, -2.2F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 245, 86, -1.445F, -0.6F, -0.735F, 2.89F, 1.2F, 1.47F, 0.0F, -0.3F, -2.2F, 0.0F, 0.0F, 0.785F);
      box(p, "c10", 20, 91, -1.44F, -0.6F, -0.72F, 2.88F, 1.2F, 1.44F, 0.0F, -0.3F, -2.2F, 0.0F, 0.0F, 1.571F);
      box(p, "c11", 40, 91, -1.435F, -0.6F, -0.705F, 2.87F, 1.2F, 1.41F, 0.0F, -0.3F, -2.2F, 0.0F, 0.0F, 2.356F);
      box(p, "c12", 0, 91, -1.4F, -0.58F, -0.75F, 2.8F, 1.16F, 1.5F, 0.0F, -0.45F, -3.3F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 30, 91, -1.395F, -0.58F, -0.735F, 2.79F, 1.16F, 1.47F, 0.0F, -0.45F, -3.3F, 0.0F, 0.0F, 0.785F);
      box(p, "c14", 50, 91, -1.39F, -0.58F, -0.72F, 2.78F, 1.16F, 1.44F, 0.0F, -0.45F, -3.3F, 0.0F, 0.0F, 1.571F);
      box(p, "c15", 60, 91, -1.385F, -0.58F, -0.705F, 2.77F, 1.16F, 1.41F, 0.0F, -0.45F, -3.3F, 0.0F, 0.0F, 2.356F);
   }

   private static void build3(PartDefinition p) {
      box(p, "c0", 106, 86, -1.7F, -0.725F, -0.705F, 3.4F, 1.45F, 1.41F, 0.0F, -5.6F, -1.6F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 129, 86, -1.695F, -0.71F, -0.705F, 3.39F, 1.42F, 1.41F, 0.0F, -5.6F, -1.6F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 140, 86, -1.69F, -0.695F, -0.705F, 3.38F, 1.39F, 1.41F, 0.0F, -5.6F, -1.6F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 162, 86, -1.685F, -0.68F, -0.705F, 3.37F, 1.36F, 1.41F, 0.0F, -5.6F, -1.6F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 42, 71, -2.8F, -0.725F, -1.16F, 5.6F, 1.45F, 2.32F, 0.0F, -4.8F, -1.9F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 87, 71, -2.795F, -0.71F, -1.16F, 5.59F, 1.42F, 2.32F, 0.0F, -4.8F, -1.9F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 118, 71, -2.79F, -0.695F, -1.16F, 5.58F, 1.39F, 2.32F, 0.0F, -4.8F, -1.9F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 149, 71, -2.785F, -0.68F, -1.16F, 5.57F, 1.36F, 2.32F, 0.0F, -4.8F, -1.9F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 104, 59, -3.5F, -0.725F, -1.45F, 7.0F, 1.45F, 2.9F, 0.0F, -3.7F, -2.1F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 125, 59, -3.495F, -0.71F, -1.45F, 6.99F, 1.42F, 2.9F, 0.0F, -3.7F, -2.1F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 146, 59, -3.49F, -0.695F, -1.45F, 6.98F, 1.39F, 2.9F, 0.0F, -3.7F, -2.1F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 183, 59, -3.485F, -0.68F, -1.45F, 6.97F, 1.36F, 2.9F, 0.0F, -3.7F, -2.1F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 93, 53, -3.8F, -0.725F, -1.575F, 7.6F, 1.45F, 3.15F, 0.0F, -2.4F, -2.2F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 133, 53, -3.795F, -0.71F, -1.575F, 7.59F, 1.42F, 3.15F, 0.0F, -2.4F, -2.2F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 196, 53, -3.79F, -0.695F, -1.575F, 7.58F, 1.39F, 3.15F, 0.0F, -2.4F, -2.2F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 17, 59, -3.785F, -0.68F, -1.575F, 7.57F, 1.36F, 3.15F, 0.0F, -2.4F, -2.2F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 156, 53, -3.75F, -0.725F, -1.555F, 7.5F, 1.45F, 3.11F, 0.0F, -1.0F, -2.3F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 219, 53, -3.745F, -0.71F, -1.555F, 7.49F, 1.42F, 3.11F, 0.0F, -1.0F, -2.3F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 40, 59, -3.74F, -0.695F, -1.555F, 7.48F, 1.39F, 3.11F, 0.0F, -1.0F, -2.3F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 63, 59, -3.735F, -0.68F, -1.555F, 7.47F, 1.36F, 3.11F, 0.0F, -1.0F, -2.3F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 29, 65, -3.3F, -0.725F, -1.365F, 6.6F, 1.45F, 2.73F, 0.0F, 0.3F, -2.4F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 65, 65, -3.295F, -0.71F, -1.365F, 6.59F, 1.42F, 2.73F, 0.0F, 0.3F, -2.4F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 101, 65, -3.29F, -0.695F, -1.365F, 6.58F, 1.39F, 2.73F, 0.0F, 0.3F, -2.4F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 152, 65, -3.285F, -0.68F, -1.365F, 6.57F, 1.36F, 2.73F, 0.0F, 0.3F, -2.4F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 12, 76, -2.5F, -0.725F, -1.035F, 5.0F, 1.45F, 2.07F, 0.0F, 1.4F, -2.6F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 67, 76, -2.495F, -0.71F, -1.035F, 4.99F, 1.42F, 2.07F, 0.0F, 1.4F, -2.6F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 113, 76, -2.49F, -0.695F, -1.035F, 4.98F, 1.39F, 2.07F, 0.0F, 1.4F, -2.6F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 167, 76, -2.485F, -0.68F, -1.035F, 4.97F, 1.36F, 2.07F, 0.0F, 1.4F, -2.6F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 70, 91, -2.9F, -2.6F, -6.35F, 2.5F, 2.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 156, 95, -2.3F, -2.15F, -6.55F, 1.3F, 1.1F, 0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c30", 202, 91, -1.5F, -0.5F, -0.55F, 3.0F, 0.9F, 1.1F, -1.7F, -3.0F, -6.0F, 0.0F, 0.0F, 0.28F);
      box(p, "c31", 172, 95, -0.65F, 0.0F, -6.1F, 0.4F, 0.8F, 0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c32", 70, 91, 0.4F, -2.6F, -6.35F, 2.5F, 2.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c33", 156, 95, 1.0F, -2.15F, -6.55F, 1.3F, 1.1F, 0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c34", 202, 91, -1.5F, -0.5F, -0.55F, 3.0F, 0.9F, 1.1F, 1.7F, -3.0F, -6.0F, 0.0F, 0.0F, -0.28F);
      box(p, "c35", 172, 95, 0.25F, 0.0F, -6.1F, 0.4F, 0.8F, 0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c36", 86, 59, -2.4F, 1.3F, -5.6F, 4.8F, 1.0F, 3.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c37", 161, 95, -2.3F, 1.9F, -5.3F, 0.6F, 0.78F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c38", 169, 95, -2.21F, 2.633F, -5.21F, 0.42F, 0.78F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c39", 185, 95, -2.11F, 3.367F, -5.11F, 0.22F, 0.78F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c40", 178, 95, -1.4F, 1.9F, -5.525F, 0.6F, 0.45F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c41", 195, 95, -1.31F, 2.3F, -5.435F, 0.42F, 0.45F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c42", 206, 95, -1.21F, 2.7F, -5.335F, 0.22F, 0.45F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c43", 187, 95, -0.65F, 1.9F, -5.712F, 0.6F, 0.35F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c44", 200, 95, -0.56F, 2.2F, -5.622F, 0.42F, 0.35F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c45", 208, 95, -0.46F, 2.5F, -5.522F, 0.22F, 0.35F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c46", 187, 95, 0.05F, 1.9F, -5.712F, 0.6F, 0.35F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c47", 200, 95, 0.14F, 2.2F, -5.622F, 0.42F, 0.35F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c48", 208, 95, 0.24F, 2.5F, -5.522F, 0.22F, 0.35F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c49", 178, 95, 0.8F, 1.9F, -5.525F, 0.6F, 0.45F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c50", 195, 95, 0.89F, 2.3F, -5.435F, 0.42F, 0.45F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c51", 206, 95, 0.99F, 2.7F, -5.335F, 0.22F, 0.45F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c52", 161, 95, 1.7F, 1.9F, -5.3F, 0.6F, 0.78F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c53", 169, 95, 1.79F, 2.633F, -5.21F, 0.42F, 0.78F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c54", 185, 95, 1.89F, 3.367F, -5.11F, 0.22F, 0.78F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c55", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -0.74F, -3.13F, 0.57F, 0.37F, 0.0F, 0.12F);
      box(p, "c56", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, -3.36F, -2.23F, -1.76F, 0.16F, 0.0F, 0.28F);
      box(p, "c57", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -3.24F, -2.2F, -1.35F, 0.46F, 0.0F, 0.31F);
      box(p, "c58", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -0.73F, -2.47F, -0.02F, 0.6F, 0.0F, 0.04F);
      box(p, "c59", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -2.87F, -1.95F, -0.97F, 0.3F, 0.0F, 0.35F);
      box(p, "c60", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -3.35F, -4.34F, -1.79F, 0.5F, 0.0F, 0.35F);
      box(p, "c61", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -2.9F, -1.51F, -0.54F, 0.52F, 0.0F, 0.25F);
      box(p, "c62", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -3.22F, -4.13F, -1.76F, 0.34F, 0.0F, 0.5F);
      box(p, "c63", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -1.7F, -1.66F, 0.14F, 0.23F, 0.0F, 0.28F);
      box(p, "c64", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -3.0F, -3.81F, -0.99F, 0.14F, 0.0F, 0.38F);
      box(p, "c65", 3, 0, -0.2F, 0.0F, -0.2F, 0.4F, 7.0F, 0.4F, 3.26F, -4.2F, -1.77F, 0.11F, 0.0F, -0.32F);
      box(p, "c66", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, 3.16F, -4.7F, -1.21F, 0.14F, 0.0F, -0.47F);
      box(p, "c67", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, -3.39F, -3.13F, -1.86F, 0.69F, 0.0F, 0.49F);
      box(p, "c68", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, -1.23F, -3.78F, -0.63F, 0.1F, 0.0F, 0.2F);
      box(p, "c69", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, 2.78F, -3.01F, -0.39F, 0.23F, 0.0F, -0.27F);
      box(p, "c70", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, 3.39F, -2.83F, -1.95F, 0.23F, 0.0F, -0.27F);
      box(p, "c71", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, 3.23F, -3.98F, -1.61F, 0.14F, 0.0F, -0.23F);
      box(p, "c72", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, 2.0F, -5.14F, -0.86F, 0.18F, 0.0F, -0.24F);
      box(p, "c73", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, 3.4F, -4.7F, -1.94F, 0.29F, 0.0F, -0.25F);
      box(p, "c74", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, 1.65F, -2.52F, -1.17F, 0.51F, 0.0F, -0.16F);
      box(p, "c75", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -0.27F, -4.91F, -1.3F, 0.12F, 0.0F, 0.05F);
      box(p, "c76", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -3.17F, -2.59F, -1.58F, 0.28F, 0.0F, 0.21F);
      box(p, "c77", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, 2.89F, -4.95F, -1.42F, 0.27F, 0.0F, -0.48F);
      box(p, "c78", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -3.33F, -5.14F, -1.75F, 0.25F, 0.0F, 0.17F);
      box(p, "c79", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -2.87F, -3.24F, -0.53F, 0.32F, 0.0F, 0.46F);
      box(p, "c80", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, 2.73F, -2.77F, -0.73F, 0.45F, 0.0F, -0.45F);
      box(p, "c81", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -0.39F, -3.88F, -0.72F, 0.11F, 0.0F, 0.05F);
      box(p, "c82", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -0.28F, -2.5F, -0.7F, 0.15F, 0.0F, 0.03F);
      box(p, "c83", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, 3.01F, -1.87F, -0.97F, 0.58F, 0.0F, -0.5F);
      box(p, "c84", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -2.14F, -2.66F, 0.01F, 0.67F, 0.0F, 0.1F);
      box(p, "c85", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -0.0F, -5.15F, 0.06F, 0.45F, 0.0F, 0.0F);
      box(p, "c86", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, -3.18F, -2.83F, -1.02F, 0.54F, 0.0F, 0.3F);
      box(p, "c87", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, 3.0F, -3.05F, -1.26F, 0.41F, 0.0F, -0.34F);
      box(p, "c88", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -2.61F, -4.88F, -1.58F, 0.4F, 0.0F, 0.33F);
      box(p, "c89", 3, 0, -0.2F, 0.0F, -0.2F, 0.4F, 7.0F, 0.4F, 3.18F, -4.25F, -1.78F, 0.19F, 0.0F, -0.4F);
      box(p, "c90", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, 0.29F, -2.41F, -0.65F, 0.4F, 0.0F, -0.02F);
      box(p, "c91", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, -1.44F, -4.27F, -0.19F, 0.63F, 0.0F, 0.14F);
      box(p, "c92", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, 1.27F, -4.03F, -1.17F, 0.31F, 0.0F, -0.21F);
      box(p, "c93", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, -2.91F, -4.96F, -0.58F, 0.17F, 0.0F, 0.31F);
      box(p, "c94", 0, 0, -0.2F, 0.0F, -0.2F, 0.4F, 9.0F, 0.4F, 3.15F, -2.13F, -1.46F, 0.5F, 0.0F, -0.44F);
      box(p, "c95", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, 3.4F, -2.89F, -2.0F, 0.27F, 0.0F, -0.42F);
      box(p, "c96", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, 2.49F, -4.16F, -1.06F, 0.48F, 0.0F, -0.24F);
      box(p, "c97", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, -3.36F, -2.35F, -1.83F, 0.58F, 0.0F, 0.59F);
      box(p, "c98", 3, 0, -0.2F, 0.0F, -0.2F, 0.4F, 7.0F, 0.4F, -3.33F, -4.8F, -1.65F, 0.68F, 0.0F, 0.45F);
      box(p, "c99", 232, 65, -0.2F, 0.0F, -0.2F, 0.4F, 3.5F, 0.4F, -3.34F, -3.44F, -1.81F, 0.55F, 0.0F, 0.38F);
      box(p, "c100", 90, 32, -0.2F, 0.0F, -0.2F, 0.4F, 5.0F, 0.4F, -2.88F, -4.36F, -0.77F, 0.34F, 0.0F, 0.43F);
   }

   private static void build4(PartDefinition p) {
      box(p, "c0", 168, 39, -2.3F, 0.4F, -3.6F, 4.6F, 1.3F, 3.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 178, 91, -1.6F, 0.55F, -4.6F, 3.2F, 1.1F, 1.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 236, 59, -2.0F, 0.2F, -3.8F, 4.0F, 0.4F, 3.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c3", 165, 95, -2.1F, -0.167F, -4.05F, 0.6F, 0.62F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c4", 182, 95, -2.01F, -0.733F, -3.96F, 0.42F, 0.62F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 198, 95, -1.91F, -1.3F, -3.86F, 0.22F, 0.62F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c6", 187, 95, -1.2F, 0.1F, -4.275F, 0.6F, 0.35F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c7", 200, 95, -1.11F, -0.2F, -4.185F, 0.42F, 0.35F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c8", 208, 95, -1.01F, -0.5F, -4.085F, 0.22F, 0.35F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 191, 95, -0.3F, 0.167F, -4.5F, 0.6F, 0.28F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c10", 203, 95, -0.21F, -0.067F, -4.41F, 0.42F, 0.28F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c11", 210, 95, -0.11F, -0.3F, -4.31F, 0.22F, 0.28F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c12", 187, 95, 0.6F, 0.1F, -4.275F, 0.6F, 0.35F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 200, 95, 0.69F, -0.2F, -4.185F, 0.42F, 0.35F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c14", 208, 95, 0.79F, -0.5F, -4.085F, 0.22F, 0.35F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c15", 165, 95, 1.5F, -0.167F, -4.05F, 0.6F, 0.62F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c16", 182, 95, 1.59F, -0.733F, -3.96F, 0.42F, 0.62F, 0.42F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 198, 95, 1.69F, -1.3F, -3.86F, 0.22F, 0.62F, 0.22F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build5(PartDefinition p) {
      box(p, "c0", 179, 71, -1.44F, -1.225F, -0.595F, 2.88F, 2.45F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 198, 71, -1.435F, -1.21F, -0.595F, 2.87F, 2.42F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 208, 71, -1.43F, -1.195F, -0.595F, 2.86F, 2.39F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 227, 71, -1.425F, -1.18F, -0.595F, 2.85F, 2.36F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 246, 71, -1.32F, -1.225F, -0.545F, 2.64F, 2.45F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 46, 76, -1.315F, -1.21F, -0.545F, 2.63F, 2.42F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 83, 76, -1.31F, -1.195F, -0.545F, 2.62F, 2.39F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 129, 76, -1.305F, -1.18F, -0.545F, 2.61F, 2.36F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 147, 76, -1.2F, -1.225F, -0.495F, 2.4F, 2.45F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 200, 76, -1.195F, -1.21F, -0.495F, 2.39F, 2.42F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 223, 76, -1.19F, -1.195F, -0.495F, 2.38F, 2.39F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 246, 76, -1.185F, -1.18F, -0.495F, 2.37F, 2.36F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 0, 81, -1.08F, -1.225F, -0.445F, 2.16F, 2.45F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 38, 81, -1.075F, -1.21F, -0.445F, 2.15F, 2.42F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 75, 81, -1.07F, -1.195F, -0.445F, 2.14F, 2.39F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 97, 81, -1.065F, -1.18F, -0.445F, 2.13F, 2.36F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 105, 81, -0.96F, -1.225F, -0.4F, 1.92F, 2.45F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 139, 81, -0.955F, -1.21F, -0.4F, 1.91F, 2.42F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 166, 81, -0.95F, -1.195F, -0.4F, 1.9F, 2.39F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 199, 81, -0.945F, -1.18F, -0.4F, 1.89F, 2.36F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 221, 91, -1.32F, -0.45F, -0.545F, 2.64F, 0.9F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 239, 91, -1.315F, -0.435F, -0.545F, 2.63F, 0.87F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 18, 95, -1.31F, -0.42F, -0.545F, 2.62F, 0.84F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 45, 95, -1.305F, -0.405F, -0.545F, 2.61F, 0.81F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 77, 91, -1.895F, -0.45F, -0.785F, 3.79F, 0.9F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 89, 91, -1.895F, -0.435F, -0.785F, 3.79F, 0.87F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 113, 91, -1.885F, -0.42F, -0.785F, 3.77F, 0.84F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 137, 91, -1.885F, -0.405F, -0.785F, 3.77F, 0.81F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 221, 91, -1.32F, -0.45F, -0.545F, 2.64F, 0.9F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 239, 91, -1.315F, -0.435F, -0.545F, 2.63F, 0.87F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 18, 95, -1.31F, -0.42F, -0.545F, 2.62F, 0.84F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 45, 95, -1.305F, -0.405F, -0.545F, 2.61F, 0.81F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build6(PartDefinition p) {
      box(p, "c0", 208, 76, -1.01F, -1.275F, -0.42F, 2.02F, 2.55F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 239, 76, -1.005F, -1.26F, -0.42F, 2.01F, 2.52F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 8, 81, -1.0F, -1.245F, -0.42F, 2.0F, 2.49F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 46, 81, -0.995F, -1.23F, -0.42F, 1.99F, 2.46F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 31, 81, -0.93F, -1.275F, -0.385F, 1.86F, 2.55F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 68, 81, -0.925F, -1.26F, -0.385F, 1.85F, 2.52F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 90, 81, -0.92F, -1.245F, -0.385F, 1.84F, 2.49F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 132, 81, -0.915F, -1.23F, -0.385F, 1.83F, 2.46F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 112, 81, -0.85F, -1.275F, -0.35F, 1.7F, 2.55F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 146, 81, -0.845F, -1.26F, -0.35F, 1.69F, 2.52F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 173, 81, -0.84F, -1.245F, -0.35F, 1.68F, 2.49F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 206, 81, -0.835F, -1.23F, -0.35F, 1.67F, 2.46F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 179, 81, -0.77F, -1.275F, -0.32F, 1.54F, 2.55F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 212, 81, -0.765F, -1.26F, -0.32F, 1.53F, 2.52F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 238, 81, -0.76F, -1.245F, -0.32F, 1.52F, 2.49F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 6, 86, -0.755F, -1.23F, -0.32F, 1.51F, 2.46F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 244, 81, -0.69F, -1.275F, -0.285F, 1.38F, 2.55F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 20, 86, -0.685F, -1.26F, -0.285F, 1.37F, 2.52F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 37, 86, -0.68F, -1.245F, -0.285F, 1.36F, 2.49F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 54, 86, -0.675F, -1.23F, -0.285F, 1.35F, 2.46F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 104, 95, -0.925F, -0.45F, -0.385F, 1.85F, 0.9F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 111, 95, -0.92F, -0.435F, -0.385F, 1.84F, 0.87F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 118, 95, -0.915F, -0.42F, -0.385F, 1.83F, 0.84F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 131, 95, -0.91F, -0.405F, -0.385F, 1.82F, 0.81F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 212, 91, -1.33F, -0.45F, -0.55F, 2.66F, 0.9F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 230, 91, -1.325F, -0.435F, -0.55F, 2.65F, 0.87F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 9, 95, -1.32F, -0.42F, -0.55F, 2.64F, 0.84F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 36, 95, -1.315F, -0.405F, -0.55F, 2.63F, 0.81F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 104, 95, -0.925F, -0.45F, -0.385F, 1.85F, 0.9F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 111, 95, -0.92F, -0.435F, -0.385F, 1.84F, 0.87F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 118, 95, -0.915F, -0.42F, -0.385F, 1.83F, 0.84F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 131, 95, -0.91F, -0.405F, -0.385F, 1.82F, 0.81F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build7(PartDefinition p) {
      box(p, "c0", 0, 65, -1.4F, -0.4F, -1.8F, 2.8F, 1.2F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build8(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build9(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build10(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build11(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build12(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build13(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build14(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build15(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build16(PartDefinition p) {
      box(p, "c0", 189, 71, -1.395F, -1.225F, -0.58F, 2.79F, 2.45F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 218, 71, -1.39F, -1.21F, -0.58F, 2.78F, 2.42F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 237, 71, -1.385F, -1.195F, -0.58F, 2.77F, 2.39F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 28, 76, -1.38F, -1.18F, -0.58F, 2.76F, 2.36F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 37, 76, -1.285F, -1.225F, -0.53F, 2.57F, 2.45F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 92, 76, -1.28F, -1.21F, -0.53F, 2.56F, 2.42F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 138, 76, -1.275F, -1.195F, -0.53F, 2.55F, 2.39F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 183, 76, -1.27F, -1.18F, -0.53F, 2.54F, 2.36F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 192, 76, -1.175F, -1.225F, -0.485F, 2.35F, 2.45F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 215, 76, -1.17F, -1.21F, -0.485F, 2.34F, 2.42F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 231, 76, -1.165F, -1.195F, -0.485F, 2.33F, 2.39F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 15, 81, -1.16F, -1.18F, -0.485F, 2.32F, 2.36F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 23, 81, -1.065F, -1.225F, -0.44F, 2.13F, 2.45F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 53, 81, -1.06F, -1.21F, -0.44F, 2.12F, 2.42F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 83, 81, -1.055F, -1.195F, -0.44F, 2.11F, 2.39F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 125, 81, -1.05F, -1.18F, -0.44F, 2.1F, 2.36F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 118, 81, -0.955F, -1.225F, -0.395F, 1.91F, 2.45F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 152, 81, -0.95F, -1.21F, -0.395F, 1.9F, 2.42F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 185, 81, -0.945F, -1.195F, -0.395F, 1.89F, 2.39F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 218, 81, -0.94F, -1.18F, -0.395F, 1.88F, 2.36F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 0, 95, -1.275F, -0.45F, -0.53F, 2.55F, 0.9F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 27, 95, -1.27F, -0.435F, -0.53F, 2.54F, 0.87F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 54, 95, -1.265F, -0.42F, -0.53F, 2.53F, 0.84F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 71, 95, -1.26F, -0.405F, -0.53F, 2.52F, 0.81F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 101, 91, -1.835F, -0.45F, -0.76F, 3.67F, 0.9F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 125, 91, -1.83F, -0.435F, -0.76F, 3.66F, 0.87F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 149, 91, -1.825F, -0.42F, -0.76F, 3.65F, 0.84F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 161, 91, -1.82F, -0.405F, -0.76F, 3.64F, 0.81F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 0, 95, -1.275F, -0.45F, -0.53F, 2.55F, 0.9F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 27, 95, -1.27F, -0.435F, -0.53F, 2.54F, 0.87F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 54, 95, -1.265F, -0.42F, -0.53F, 2.53F, 0.84F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 71, 95, -1.26F, -0.405F, -0.53F, 2.52F, 0.81F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build17(PartDefinition p) {
      box(p, "c0", 159, 81, -0.91F, -1.225F, -0.375F, 1.82F, 2.45F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 192, 81, -0.905F, -1.21F, -0.375F, 1.81F, 2.42F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 225, 81, -0.9F, -1.195F, -0.375F, 1.8F, 2.39F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 249, 81, -0.895F, -1.18F, -0.375F, 1.79F, 2.36F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 232, 81, -0.83F, -1.225F, -0.345F, 1.66F, 2.45F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 0, 86, -0.825F, -1.21F, -0.345F, 1.65F, 2.42F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 25, 86, -0.82F, -1.195F, -0.345F, 1.64F, 2.39F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 42, 86, -0.815F, -1.18F, -0.345F, 1.63F, 2.36F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 31, 86, -0.75F, -1.225F, -0.31F, 1.5F, 2.45F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 48, 86, -0.745F, -1.21F, -0.31F, 1.49F, 2.42F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 59, 86, -0.74F, -1.195F, -0.31F, 1.48F, 2.39F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 70, 86, -0.735F, -1.18F, -0.31F, 1.47F, 2.36F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 65, 86, -0.67F, -1.225F, -0.28F, 1.34F, 2.45F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 76, 86, -0.665F, -1.21F, -0.28F, 1.33F, 2.42F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 81, 86, -0.66F, -1.195F, -0.28F, 1.32F, 2.39F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 91, 86, -0.655F, -1.18F, -0.28F, 1.31F, 2.36F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 86, 86, -0.59F, -1.225F, -0.245F, 1.18F, 2.45F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 96, 86, -0.585F, -1.21F, -0.245F, 1.17F, 2.42F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 101, 86, -0.58F, -1.195F, -0.245F, 1.16F, 2.39F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 117, 86, -0.575F, -1.18F, -0.245F, 1.15F, 2.36F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 125, 95, -0.835F, -0.45F, -0.345F, 1.67F, 0.9F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 138, 95, -0.83F, -0.435F, -0.345F, 1.66F, 0.87F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 144, 95, -0.825F, -0.42F, -0.345F, 1.65F, 0.84F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 150, 95, -0.82F, -0.405F, -0.345F, 1.64F, 0.81F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 63, 95, -1.2F, -0.45F, -0.5F, 2.4F, 0.9F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 80, 95, -1.195F, -0.435F, -0.5F, 2.39F, 0.87F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 88, 95, -1.19F, -0.42F, -0.5F, 2.38F, 0.84F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 96, 95, -1.185F, -0.405F, -0.5F, 2.37F, 0.81F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 125, 95, -0.835F, -0.45F, -0.345F, 1.67F, 0.9F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 138, 95, -0.83F, -0.435F, -0.345F, 1.66F, 0.87F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 144, 95, -0.825F, -0.42F, -0.345F, 1.65F, 0.84F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 150, 95, -0.82F, -0.405F, -0.345F, 1.64F, 0.81F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build18(PartDefinition p) {
      box(p, "c0", 62, 53, -1.3F, -0.3F, -3.2F, 2.6F, 0.9F, 3.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 188, 91, -1.2F, -0.1F, -4.6F, 0.4F, 0.5F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 188, 91, -0.2F, -0.1F, -4.6F, 0.4F, 0.5F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c3", 188, 91, 0.8F, -0.1F, -4.6F, 0.4F, 0.5F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build19(PartDefinition p) {
      box(p, "c0", 179, 71, -1.44F, -1.225F, -0.595F, 2.88F, 2.45F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 198, 71, -1.435F, -1.21F, -0.595F, 2.87F, 2.42F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 208, 71, -1.43F, -1.195F, -0.595F, 2.86F, 2.39F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 227, 71, -1.425F, -1.18F, -0.595F, 2.85F, 2.36F, 1.19F, 0.0F, 1.1F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 246, 71, -1.32F, -1.225F, -0.545F, 2.64F, 2.45F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 46, 76, -1.315F, -1.21F, -0.545F, 2.63F, 2.42F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 83, 76, -1.31F, -1.195F, -0.545F, 2.62F, 2.39F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 129, 76, -1.305F, -1.18F, -0.545F, 2.61F, 2.36F, 1.09F, 0.0F, 3.3F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 147, 76, -1.2F, -1.225F, -0.495F, 2.4F, 2.45F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 200, 76, -1.195F, -1.21F, -0.495F, 2.39F, 2.42F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 223, 76, -1.19F, -1.195F, -0.495F, 2.38F, 2.39F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 246, 76, -1.185F, -1.18F, -0.495F, 2.37F, 2.36F, 0.99F, 0.0F, 5.5F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 0, 81, -1.08F, -1.225F, -0.445F, 2.16F, 2.45F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 38, 81, -1.075F, -1.21F, -0.445F, 2.15F, 2.42F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 75, 81, -1.07F, -1.195F, -0.445F, 2.14F, 2.39F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 97, 81, -1.065F, -1.18F, -0.445F, 2.13F, 2.36F, 0.89F, 0.0F, 7.7F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 105, 81, -0.96F, -1.225F, -0.4F, 1.92F, 2.45F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 139, 81, -0.955F, -1.21F, -0.4F, 1.91F, 2.42F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 166, 81, -0.95F, -1.195F, -0.4F, 1.9F, 2.39F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 199, 81, -0.945F, -1.18F, -0.4F, 1.89F, 2.36F, 0.8F, 0.0F, 9.9F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 221, 91, -1.32F, -0.45F, -0.545F, 2.64F, 0.9F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 239, 91, -1.315F, -0.435F, -0.545F, 2.63F, 0.87F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 18, 95, -1.31F, -0.42F, -0.545F, 2.62F, 0.84F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 45, 95, -1.305F, -0.405F, -0.545F, 2.61F, 0.81F, 1.09F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 77, 91, -1.895F, -0.45F, -0.785F, 3.79F, 0.9F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 89, 91, -1.895F, -0.435F, -0.785F, 3.79F, 0.87F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 113, 91, -1.885F, -0.42F, -0.785F, 3.77F, 0.84F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 137, 91, -1.885F, -0.405F, -0.785F, 3.77F, 0.81F, 1.57F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 221, 91, -1.32F, -0.45F, -0.545F, 2.64F, 0.9F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 239, 91, -1.315F, -0.435F, -0.545F, 2.63F, 0.87F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 18, 95, -1.31F, -0.42F, -0.545F, 2.62F, 0.84F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 45, 95, -1.305F, -0.405F, -0.545F, 2.61F, 0.81F, 1.09F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build20(PartDefinition p) {
      box(p, "c0", 208, 76, -1.01F, -1.275F, -0.42F, 2.02F, 2.55F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 239, 76, -1.005F, -1.26F, -0.42F, 2.01F, 2.52F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 8, 81, -1.0F, -1.245F, -0.42F, 2.0F, 2.49F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 46, 81, -0.995F, -1.23F, -0.42F, 1.99F, 2.46F, 0.84F, 0.0F, 1.15F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 31, 81, -0.93F, -1.275F, -0.385F, 1.86F, 2.55F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 68, 81, -0.925F, -1.26F, -0.385F, 1.85F, 2.52F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 90, 81, -0.92F, -1.245F, -0.385F, 1.84F, 2.49F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 132, 81, -0.915F, -1.23F, -0.385F, 1.83F, 2.46F, 0.77F, 0.0F, 3.45F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 112, 81, -0.85F, -1.275F, -0.35F, 1.7F, 2.55F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 146, 81, -0.845F, -1.26F, -0.35F, 1.69F, 2.52F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 173, 81, -0.84F, -1.245F, -0.35F, 1.68F, 2.49F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 206, 81, -0.835F, -1.23F, -0.35F, 1.67F, 2.46F, 0.7F, 0.0F, 5.75F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 179, 81, -0.77F, -1.275F, -0.32F, 1.54F, 2.55F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 212, 81, -0.765F, -1.26F, -0.32F, 1.53F, 2.52F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 238, 81, -0.76F, -1.245F, -0.32F, 1.52F, 2.49F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 6, 86, -0.755F, -1.23F, -0.32F, 1.51F, 2.46F, 0.64F, 0.0F, 8.05F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 244, 81, -0.69F, -1.275F, -0.285F, 1.38F, 2.55F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 20, 86, -0.685F, -1.26F, -0.285F, 1.37F, 2.52F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 37, 86, -0.68F, -1.245F, -0.285F, 1.36F, 2.49F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 54, 86, -0.675F, -1.23F, -0.285F, 1.35F, 2.46F, 0.57F, 0.0F, 10.35F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 104, 95, -0.925F, -0.45F, -0.385F, 1.85F, 0.9F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 111, 95, -0.92F, -0.435F, -0.385F, 1.84F, 0.87F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 118, 95, -0.915F, -0.42F, -0.385F, 1.83F, 0.84F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 131, 95, -0.91F, -0.405F, -0.385F, 1.82F, 0.81F, 0.77F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 212, 91, -1.33F, -0.45F, -0.55F, 2.66F, 0.9F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 230, 91, -1.325F, -0.435F, -0.55F, 2.65F, 0.87F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 9, 95, -1.32F, -0.42F, -0.55F, 2.64F, 0.84F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 36, 95, -1.315F, -0.405F, -0.55F, 2.63F, 0.81F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 104, 95, -0.925F, -0.45F, -0.385F, 1.85F, 0.9F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 111, 95, -0.92F, -0.435F, -0.385F, 1.84F, 0.87F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 118, 95, -0.915F, -0.42F, -0.385F, 1.83F, 0.84F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 131, 95, -0.91F, -0.405F, -0.385F, 1.82F, 0.81F, 0.77F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build21(PartDefinition p) {
      box(p, "c0", 0, 65, -1.4F, -0.4F, -1.8F, 2.8F, 1.2F, 3.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build22(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build23(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build24(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build25(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build26(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build27(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build28(PartDefinition p) {
      box(p, "c0", 235, 65, -0.33F, -0.33F, -3.0F, 0.66F, 0.66F, 3.2F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build29(PartDefinition p) {
      box(p, "c0", 122, 86, -0.27F, -0.27F, -2.2F, 0.54F, 0.54F, 2.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 197, 91, -0.2F, -0.18F, -3.7F, 0.4F, 0.42F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 175, 95, -0.1F, 0.1F, -4.4F, 0.2F, 0.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build30(PartDefinition p) {
      box(p, "c0", 189, 71, -1.395F, -1.225F, -0.58F, 2.79F, 2.45F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 218, 71, -1.39F, -1.21F, -0.58F, 2.78F, 2.42F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 237, 71, -1.385F, -1.195F, -0.58F, 2.77F, 2.39F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 28, 76, -1.38F, -1.18F, -0.58F, 2.76F, 2.36F, 1.16F, 0.0F, 1.1F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 37, 76, -1.285F, -1.225F, -0.53F, 2.57F, 2.45F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 92, 76, -1.28F, -1.21F, -0.53F, 2.56F, 2.42F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 138, 76, -1.275F, -1.195F, -0.53F, 2.55F, 2.39F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 183, 76, -1.27F, -1.18F, -0.53F, 2.54F, 2.36F, 1.06F, 0.0F, 3.3F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 192, 76, -1.175F, -1.225F, -0.485F, 2.35F, 2.45F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 215, 76, -1.17F, -1.21F, -0.485F, 2.34F, 2.42F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 231, 76, -1.165F, -1.195F, -0.485F, 2.33F, 2.39F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 15, 81, -1.16F, -1.18F, -0.485F, 2.32F, 2.36F, 0.97F, 0.0F, 5.5F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 23, 81, -1.065F, -1.225F, -0.44F, 2.13F, 2.45F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 53, 81, -1.06F, -1.21F, -0.44F, 2.12F, 2.42F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 83, 81, -1.055F, -1.195F, -0.44F, 2.11F, 2.39F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 125, 81, -1.05F, -1.18F, -0.44F, 2.1F, 2.36F, 0.88F, 0.0F, 7.7F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 118, 81, -0.955F, -1.225F, -0.395F, 1.91F, 2.45F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 152, 81, -0.95F, -1.21F, -0.395F, 1.9F, 2.42F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 185, 81, -0.945F, -1.195F, -0.395F, 1.89F, 2.39F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 218, 81, -0.94F, -1.18F, -0.395F, 1.88F, 2.36F, 0.79F, 0.0F, 9.9F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 0, 95, -1.275F, -0.45F, -0.53F, 2.55F, 0.9F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 27, 95, -1.27F, -0.435F, -0.53F, 2.54F, 0.87F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 54, 95, -1.265F, -0.42F, -0.53F, 2.53F, 0.84F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 71, 95, -1.26F, -0.405F, -0.53F, 2.52F, 0.81F, 1.06F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 101, 91, -1.835F, -0.45F, -0.76F, 3.67F, 0.9F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 125, 91, -1.83F, -0.435F, -0.76F, 3.66F, 0.87F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 149, 91, -1.825F, -0.42F, -0.76F, 3.65F, 0.84F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 161, 91, -1.82F, -0.405F, -0.76F, 3.64F, 0.81F, 1.52F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 0, 95, -1.275F, -0.45F, -0.53F, 2.55F, 0.9F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 27, 95, -1.27F, -0.435F, -0.53F, 2.54F, 0.87F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 54, 95, -1.265F, -0.42F, -0.53F, 2.53F, 0.84F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 71, 95, -1.26F, -0.405F, -0.53F, 2.52F, 0.81F, 1.06F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build31(PartDefinition p) {
      box(p, "c0", 159, 81, -0.91F, -1.225F, -0.375F, 1.82F, 2.45F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 192, 81, -0.905F, -1.21F, -0.375F, 1.81F, 2.42F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c2", 225, 81, -0.9F, -1.195F, -0.375F, 1.8F, 2.39F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c3", 249, 81, -0.895F, -1.18F, -0.375F, 1.79F, 2.36F, 0.75F, 0.0F, 1.1F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c4", 232, 81, -0.83F, -1.225F, -0.345F, 1.66F, 2.45F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 0, 86, -0.825F, -1.21F, -0.345F, 1.65F, 2.42F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c6", 25, 86, -0.82F, -1.195F, -0.345F, 1.64F, 2.39F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c7", 42, 86, -0.815F, -1.18F, -0.345F, 1.63F, 2.36F, 0.69F, 0.0F, 3.3F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c8", 31, 86, -0.75F, -1.225F, -0.31F, 1.5F, 2.45F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 48, 86, -0.745F, -1.21F, -0.31F, 1.49F, 2.42F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c10", 59, 86, -0.74F, -1.195F, -0.31F, 1.48F, 2.39F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c11", 70, 86, -0.735F, -1.18F, -0.31F, 1.47F, 2.36F, 0.62F, 0.0F, 5.5F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c12", 65, 86, -0.67F, -1.225F, -0.28F, 1.34F, 2.45F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 76, 86, -0.665F, -1.21F, -0.28F, 1.33F, 2.42F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c14", 81, 86, -0.66F, -1.195F, -0.28F, 1.32F, 2.39F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c15", 91, 86, -0.655F, -1.18F, -0.28F, 1.31F, 2.36F, 0.56F, 0.0F, 7.7F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c16", 86, 86, -0.59F, -1.225F, -0.245F, 1.18F, 2.45F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c17", 96, 86, -0.585F, -1.21F, -0.245F, 1.17F, 2.42F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c18", 101, 86, -0.58F, -1.195F, -0.245F, 1.16F, 2.39F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c19", 117, 86, -0.575F, -1.18F, -0.245F, 1.15F, 2.36F, 0.49F, 0.0F, 9.9F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c20", 125, 95, -0.835F, -0.45F, -0.345F, 1.67F, 0.9F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c21", 138, 95, -0.83F, -0.435F, -0.345F, 1.66F, 0.87F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c22", 144, 95, -0.825F, -0.42F, -0.345F, 1.65F, 0.84F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c23", 150, 95, -0.82F, -0.405F, -0.345F, 1.64F, 0.81F, 0.69F, 0.0F, -0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c24", 63, 95, -1.2F, -0.45F, -0.5F, 2.4F, 0.9F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c25", 80, 95, -1.195F, -0.435F, -0.5F, 2.39F, 0.87F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c26", 88, 95, -1.19F, -0.42F, -0.5F, 2.38F, 0.84F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c27", 96, 95, -1.185F, -0.405F, -0.5F, 2.37F, 0.81F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.356F, 0.0F);
      box(p, "c28", 125, 95, -0.835F, -0.45F, -0.345F, 1.67F, 0.9F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c29", 138, 95, -0.83F, -0.435F, -0.345F, 1.66F, 0.87F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 0.785F, 0.0F);
      box(p, "c30", 144, 95, -0.825F, -0.42F, -0.345F, 1.65F, 0.84F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 1.571F, 0.0F);
      box(p, "c31", 150, 95, -0.82F, -0.405F, -0.345F, 1.64F, 0.81F, 0.69F, 0.0F, 0.6F, 0.0F, 0.0F, 2.356F, 0.0F);
   }

   private static void build32(PartDefinition p) {
      box(p, "c0", 62, 53, -1.3F, -0.3F, -3.2F, 2.6F, 0.9F, 3.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 188, 91, -1.2F, -0.1F, -4.6F, 0.4F, 0.5F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c2", 188, 91, -0.2F, -0.1F, -4.6F, 0.4F, 0.5F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c3", 188, 91, 0.8F, -0.1F, -4.6F, 0.4F, 0.5F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build33(PartDefinition p) {
      box(p, "c0", 109, 0, -1.9F, -0.785F, -2.25F, 3.8F, 1.57F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 127, 0, -1.895F, -0.785F, -2.235F, 3.79F, 1.57F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 163, 0, -1.89F, -0.785F, -2.22F, 3.78F, 1.57F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 199, 0, -1.885F, -0.785F, -2.205F, 3.77F, 1.57F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build34(PartDefinition p) {
      box(p, "c0", 145, 0, -1.835F, -0.76F, -2.25F, 3.67F, 1.52F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 181, 0, -1.83F, -0.76F, -2.235F, 3.66F, 1.52F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 235, 0, -1.825F, -0.76F, -2.22F, 3.65F, 1.52F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 17, 11, -1.82F, -0.76F, -2.205F, 3.64F, 1.52F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 193, 91, -0.3F, -2.935F, 1.0F, 0.6F, 1.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build35(PartDefinition p) {
      box(p, "c0", 217, 0, -1.77F, -0.735F, -2.25F, 3.54F, 1.47F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 0, 11, -1.765F, -0.735F, -2.235F, 3.53F, 1.47F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 59, 11, -1.76F, -0.735F, -2.22F, 3.52F, 1.47F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 117, 11, -1.755F, -0.735F, -2.205F, 3.51F, 1.47F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build36(PartDefinition p) {
      box(p, "c0", 76, 11, -1.705F, -0.705F, -2.25F, 3.41F, 1.41F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 134, 11, -1.7F, -0.705F, -2.235F, 3.4F, 1.41F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 168, 11, -1.695F, -0.705F, -2.22F, 3.39F, 1.41F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 24, 18, -1.69F, -0.705F, -2.205F, 3.38F, 1.41F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build37(PartDefinition p) {
      box(p, "c0", 151, 11, -1.64F, -0.68F, -2.25F, 3.28F, 1.36F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 233, 11, -1.635F, -0.68F, -2.235F, 3.27F, 1.36F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 41, 18, -1.63F, -0.68F, -2.22F, 3.26F, 1.36F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 99, 18, -1.625F, -0.68F, -2.205F, 3.25F, 1.36F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 193, 91, -0.3F, -2.74F, 1.0F, 0.6F, 1.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build38(PartDefinition p) {
      box(p, "c0", 82, 18, -1.575F, -0.65F, -2.25F, 3.15F, 1.3F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 140, 18, -1.57F, -0.65F, -2.235F, 3.14F, 1.3F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 197, 18, -1.565F, -0.65F, -2.22F, 3.13F, 1.3F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 230, 18, -1.56F, -0.65F, -2.205F, 3.12F, 1.3F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build39(PartDefinition p) {
      box(p, "c0", 157, 18, -1.51F, -0.625F, -2.25F, 3.02F, 1.25F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 214, 18, -1.505F, -0.625F, -2.235F, 3.01F, 1.25F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 16, 25, -1.5F, -0.625F, -2.22F, 3.0F, 1.25F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 48, 25, -1.495F, -0.625F, -2.205F, 2.99F, 1.25F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build40(PartDefinition p) {
      box(p, "c0", 0, 25, -1.445F, -0.6F, -2.25F, 2.89F, 1.2F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 32, 25, -1.44F, -0.6F, -2.235F, 2.88F, 1.2F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 64, 25, -1.435F, -0.6F, -2.22F, 2.87F, 1.2F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 96, 25, -1.43F, -0.6F, -2.205F, 2.86F, 1.2F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 193, 91, -0.3F, -2.545F, 1.0F, 0.6F, 1.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build41(PartDefinition p) {
      box(p, "c0", 80, 25, -1.38F, -0.57F, -2.25F, 2.76F, 1.14F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 112, 25, -1.375F, -0.57F, -2.235F, 2.75F, 1.14F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 144, 25, -1.37F, -0.57F, -2.22F, 2.74F, 1.14F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 176, 25, -1.365F, -0.57F, -2.205F, 2.73F, 1.14F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build42(PartDefinition p) {
      box(p, "c0", 128, 25, -1.315F, -0.545F, -2.25F, 2.63F, 1.09F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 160, 25, -1.31F, -0.545F, -2.235F, 2.62F, 1.09F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 207, 25, -1.305F, -0.545F, -2.22F, 2.61F, 1.09F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 238, 25, -1.3F, -0.545F, -2.205F, 2.6F, 1.09F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build43(PartDefinition p) {
      box(p, "c0", 192, 25, -1.25F, -0.52F, -2.25F, 2.5F, 1.04F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 223, 25, -1.245F, -0.52F, -2.235F, 2.49F, 1.04F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 0, 32, -1.24F, -0.52F, -2.22F, 2.48F, 1.04F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 30, 32, -1.235F, -0.52F, -2.205F, 2.47F, 1.04F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 193, 91, -0.3F, -2.35F, 1.0F, 0.6F, 1.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build44(PartDefinition p) {
      box(p, "c0", 15, 32, -1.185F, -0.49F, -2.25F, 2.37F, 0.98F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 45, 32, -1.18F, -0.49F, -2.235F, 2.36F, 0.98F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 75, 32, -1.175F, -0.49F, -2.22F, 2.35F, 0.98F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 108, 32, -1.17F, -0.49F, -2.205F, 2.34F, 0.98F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build45(PartDefinition p) {
      box(p, "c0", 60, 32, -1.12F, -0.465F, -2.25F, 2.24F, 0.93F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 93, 32, -1.115F, -0.465F, -2.235F, 2.23F, 0.93F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 123, 32, -1.11F, -0.465F, -2.22F, 2.22F, 0.93F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 153, 32, -1.105F, -0.465F, -2.205F, 2.21F, 0.93F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build46(PartDefinition p) {
      box(p, "c0", 138, 32, -1.055F, -0.435F, -2.25F, 2.11F, 0.87F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 168, 32, -1.05F, -0.435F, -2.235F, 2.1F, 0.87F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 197, 32, -1.045F, -0.435F, -2.22F, 2.09F, 0.87F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 226, 32, -1.04F, -0.435F, -2.205F, 2.08F, 0.87F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 193, 91, -0.3F, -2.155F, 1.0F, 0.6F, 1.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build47(PartDefinition p) {
      box(p, "c0", 183, 32, -0.99F, -0.41F, -2.25F, 1.98F, 0.82F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 212, 32, -0.985F, -0.41F, -2.235F, 1.97F, 0.82F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 0, 39, -0.98F, -0.41F, -2.22F, 1.96F, 0.82F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 28, 39, -0.975F, -0.41F, -2.205F, 1.95F, 0.82F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build48(PartDefinition p) {
      box(p, "c0", 240, 32, -0.925F, -0.385F, -2.25F, 1.85F, 0.77F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 14, 39, -0.92F, -0.385F, -2.235F, 1.84F, 0.77F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 42, 39, -0.915F, -0.385F, -2.22F, 1.83F, 0.77F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 70, 39, -0.91F, -0.385F, -2.205F, 1.82F, 0.77F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build49(PartDefinition p) {
      box(p, "c0", 56, 39, -0.86F, -0.355F, -2.25F, 1.72F, 0.71F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 84, 39, -0.855F, -0.355F, -2.235F, 1.71F, 0.71F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 112, 39, -0.85F, -0.355F, -2.22F, 1.7F, 0.71F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 140, 39, -0.845F, -0.355F, -2.205F, 1.69F, 0.71F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 193, 91, -0.3F, -1.96F, 1.0F, 0.6F, 1.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build50(PartDefinition p) {
      box(p, "c0", 98, 39, -0.795F, -0.33F, -2.25F, 1.59F, 0.66F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 126, 39, -0.79F, -0.33F, -2.235F, 1.58F, 0.66F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 154, 39, -0.785F, -0.33F, -2.22F, 1.57F, 0.66F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 219, 39, -0.78F, -0.33F, -2.205F, 1.56F, 0.66F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build51(PartDefinition p) {
      box(p, "c0", 186, 39, -0.73F, -0.3F, -2.25F, 1.46F, 0.6F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 232, 39, -0.725F, -0.3F, -2.235F, 1.45F, 0.6F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 33, 46, -0.72F, -0.3F, -2.22F, 1.44F, 0.6F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 79, 46, -0.715F, -0.3F, -2.205F, 1.43F, 0.6F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build52(PartDefinition p) {
      box(p, "c0", 20, 46, -0.665F, -0.275F, -2.25F, 1.33F, 0.55F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 66, 46, -0.66F, -0.275F, -2.235F, 1.32F, 0.55F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 125, 46, -0.655F, -0.275F, -2.22F, 1.31F, 0.55F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 151, 46, -0.65F, -0.275F, -2.205F, 1.3F, 0.55F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 193, 91, -0.3F, -1.765F, 1.0F, 0.6F, 1.3F, 0.8F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void build53(PartDefinition p) {
      box(p, "c0", 92, 46, -0.6F, -0.25F, -2.25F, 1.2F, 0.5F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 138, 46, -0.595F, -0.25F, -2.235F, 1.19F, 0.5F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 164, 46, -0.59F, -0.25F, -2.22F, 1.18F, 0.5F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 209, 46, -0.585F, -0.25F, -2.205F, 1.17F, 0.5F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
   }

   private static void build54(PartDefinition p) {
      box(p, "c0", 177, 46, -0.535F, -0.22F, -2.25F, 1.07F, 0.44F, 4.5F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c1", 222, 46, -0.53F, -0.22F, -2.235F, 1.06F, 0.44F, 4.47F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.785F);
      box(p, "c2", 0, 53, -0.525F, -0.22F, -2.22F, 1.05F, 0.44F, 4.44F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 1.571F);
      box(p, "c3", 31, 53, -0.52F, -0.22F, -2.205F, 1.04F, 0.44F, 4.41F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 2.356F);
      box(p, "c4", 60, 81, 0.85F, -0.35F, 3.5F, 0.7F, 0.7F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c5", 12, 86, 1.65F, -0.35F, 5.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c6", 12, 86, 0.95F, -0.35F, 7.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c7", 60, 81, -1.55F, -0.35F, 3.5F, 0.7F, 0.7F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c8", 12, 86, -2.35F, -0.35F, 5.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c9", 12, 86, -1.65F, -0.35F, 7.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c10", 60, 81, -0.35F, 0.85F, 3.5F, 0.7F, 0.7F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c11", 12, 86, -0.35F, 1.65F, 5.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c12", 12, 86, -0.35F, 0.95F, 7.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c13", 60, 81, -0.35F, -1.55F, 3.5F, 0.7F, 0.7F, 2.6F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c14", 12, 86, -0.35F, -2.35F, 5.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      box(p, "c15", 12, 86, -0.35F, -1.65F, 7.5F, 0.7F, 0.7F, 2.4F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public static LayerDefinition createBodyLayer() {
      MeshDefinition mesh = new MeshDefinition();
      PartDefinition root = mesh.getRoot();
      PartDefinition hips = bone(root, "hips", 0.0F, 5.0F, 6.0F, -0.15F, 0.0F, 0.0F);
      build0(hips);
      PartDefinition chest = bone(hips, "chest", 0.0F, -0.5F, -2.0F, 0.38F, 0.0F, 0.0F);
      build1(chest);
      PartDefinition neck = bone(chest, "neck", 0.0F, -0.8F, -12.0F, -0.25F, 0.0F, 0.0F);
      build2(neck);
      PartDefinition head = bone(neck, "head", 0.0F, -0.6F, -4.0F, -0.35F, 0.0F, 0.0F);
      build3(head);
      PartDefinition jaw = bone(head, "jaw", 0.0F, 2.0F, -1.8F, 0.42F, 0.0F, 0.0F);
      build4(jaw);
      PartDefinition leftArm = bone(chest, "left_arm", 4.6F, -1.0F, -9.0F, -0.45F, 0.0F, -1.05F);
      build5(leftArm);
      PartDefinition leftForearm = bone(leftArm, "left_forearm", 0.0F, 11.0F, 0.0F, -0.35F, 0.0F, 0.95F);
      build6(leftForearm);
      PartDefinition leftHand = bone(leftForearm, "left_hand", 0.0F, 11.5F, 0.0F, 0.3F, 0.0F, 0.1F);
      build7(leftHand);
      PartDefinition leftFinger0 = bone(leftHand, "left_finger0", -1.2F, 0.1F, -1.5F, 0.1F, 0.264F, 0.0F);
      build8(leftFinger0);
      PartDefinition leftFinger0Tip = bone(leftFinger0, "left_finger0_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build9(leftFinger0Tip);
      PartDefinition leftFinger1 = bone(leftHand, "left_finger1", -0.4F, 0.1F, -1.5F, 0.1F, 0.088F, 0.0F);
      build10(leftFinger1);
      PartDefinition leftFinger1Tip = bone(leftFinger1, "left_finger1_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build11(leftFinger1Tip);
      PartDefinition leftFinger2 = bone(leftHand, "left_finger2", 0.4F, 0.1F, -1.5F, 0.1F, -0.088F, 0.0F);
      build12(leftFinger2);
      PartDefinition leftFinger2Tip = bone(leftFinger2, "left_finger2_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build13(leftFinger2Tip);
      PartDefinition leftFinger3 = bone(leftHand, "left_finger3", 1.2F, 0.1F, -1.5F, 0.1F, -0.264F, 0.0F);
      build14(leftFinger3);
      PartDefinition leftFinger3Tip = bone(leftFinger3, "left_finger3_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build15(leftFinger3Tip);
      PartDefinition leftLeg = bone(hips, "left_leg", 2.5F, 0.5F, 1.5F, -0.55F, 0.0F, -0.3F);
      build16(leftLeg);
      PartDefinition leftShin = bone(leftLeg, "left_shin", 0.0F, 11.0F, 0.0F, 1.15F, 0.0F, 0.18F);
      build17(leftShin);
      PartDefinition leftFoot = bone(leftShin, "left_foot", 0.0F, 11.0F, 0.0F, -0.7F, 0.0F, 0.15F);
      build18(leftFoot);
      PartDefinition rightArm = bone(chest, "right_arm", -4.6F, -1.0F, -9.0F, -0.45F, 0.0F, 1.05F);
      build19(rightArm);
      PartDefinition rightForearm = bone(rightArm, "right_forearm", 0.0F, 11.0F, 0.0F, -0.35F, 0.0F, -0.95F);
      build20(rightForearm);
      PartDefinition rightHand = bone(rightForearm, "right_hand", 0.0F, 11.5F, 0.0F, 0.3F, 0.0F, -0.1F);
      build21(rightHand);
      PartDefinition rightFinger0 = bone(rightHand, "right_finger0", -1.2F, 0.1F, -1.5F, 0.1F, 0.264F, 0.0F);
      build22(rightFinger0);
      PartDefinition rightFinger0Tip = bone(rightFinger0, "right_finger0_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build23(rightFinger0Tip);
      PartDefinition rightFinger1 = bone(rightHand, "right_finger1", -0.4F, 0.1F, -1.5F, 0.1F, 0.088F, 0.0F);
      build24(rightFinger1);
      PartDefinition rightFinger1Tip = bone(rightFinger1, "right_finger1_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build25(rightFinger1Tip);
      PartDefinition rightFinger2 = bone(rightHand, "right_finger2", 0.4F, 0.1F, -1.5F, 0.1F, -0.088F, 0.0F);
      build26(rightFinger2);
      PartDefinition rightFinger2Tip = bone(rightFinger2, "right_finger2_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build27(rightFinger2Tip);
      PartDefinition rightFinger3 = bone(rightHand, "right_finger3", 1.2F, 0.1F, -1.5F, 0.1F, -0.264F, 0.0F);
      build28(rightFinger3);
      PartDefinition rightFinger3Tip = bone(rightFinger3, "right_finger3_tip", 0.0F, 0.0F, -2.9F, 0.28F, 0.0F, 0.0F);
      build29(rightFinger3Tip);
      PartDefinition rightLeg = bone(hips, "right_leg", -2.5F, 0.5F, 1.5F, -0.55F, 0.0F, 0.3F);
      build30(rightLeg);
      PartDefinition rightShin = bone(rightLeg, "right_shin", 0.0F, 11.0F, 0.0F, 1.15F, 0.0F, -0.18F);
      build31(rightShin);
      PartDefinition rightFoot = bone(rightShin, "right_foot", 0.0F, 11.0F, 0.0F, -0.7F, 0.0F, -0.15F);
      build32(rightFoot);
      PartDefinition tail0 = bone(root, "tail0", 0.0F, 5.0F, 10.0F, 0.0F, 0.0F, 0.0F);
      build33(tail0);
      PartDefinition tail1 = bone(root, "tail1", 0.0F, 5.0F, 13.0F, 0.0F, 0.0F, 0.0F);
      build34(tail1);
      PartDefinition tail2 = bone(root, "tail2", 0.0F, 5.0F, 16.0F, 0.0F, 0.0F, 0.0F);
      build35(tail2);
      PartDefinition tail3 = bone(root, "tail3", 0.0F, 5.0F, 19.0F, 0.0F, 0.0F, 0.0F);
      build36(tail3);
      PartDefinition tail4 = bone(root, "tail4", 0.0F, 5.0F, 22.0F, 0.0F, 0.0F, 0.0F);
      build37(tail4);
      PartDefinition tail5 = bone(root, "tail5", 0.0F, 5.0F, 25.0F, 0.0F, 0.0F, 0.0F);
      build38(tail5);
      PartDefinition tail6 = bone(root, "tail6", 0.0F, 5.0F, 28.0F, 0.0F, 0.0F, 0.0F);
      build39(tail6);
      PartDefinition tail7 = bone(root, "tail7", 0.0F, 5.0F, 31.0F, 0.0F, 0.0F, 0.0F);
      build40(tail7);
      PartDefinition tail8 = bone(root, "tail8", 0.0F, 5.0F, 34.0F, 0.0F, 0.0F, 0.0F);
      build41(tail8);
      PartDefinition tail9 = bone(root, "tail9", 0.0F, 5.0F, 37.0F, 0.0F, 0.0F, 0.0F);
      build42(tail9);
      PartDefinition tail10 = bone(root, "tail10", 0.0F, 5.0F, 40.0F, 0.0F, 0.0F, 0.0F);
      build43(tail10);
      PartDefinition tail11 = bone(root, "tail11", 0.0F, 5.0F, 43.0F, 0.0F, 0.0F, 0.0F);
      build44(tail11);
      PartDefinition tail12 = bone(root, "tail12", 0.0F, 5.0F, 46.0F, 0.0F, 0.0F, 0.0F);
      build45(tail12);
      PartDefinition tail13 = bone(root, "tail13", 0.0F, 5.0F, 49.0F, 0.0F, 0.0F, 0.0F);
      build46(tail13);
      PartDefinition tail14 = bone(root, "tail14", 0.0F, 5.0F, 52.0F, 0.0F, 0.0F, 0.0F);
      build47(tail14);
      PartDefinition tail15 = bone(root, "tail15", 0.0F, 5.0F, 55.0F, 0.0F, 0.0F, 0.0F);
      build48(tail15);
      PartDefinition tail16 = bone(root, "tail16", 0.0F, 5.0F, 58.0F, 0.0F, 0.0F, 0.0F);
      build49(tail16);
      PartDefinition tail17 = bone(root, "tail17", 0.0F, 5.0F, 61.0F, 0.0F, 0.0F, 0.0F);
      build50(tail17);
      PartDefinition tail18 = bone(root, "tail18", 0.0F, 5.0F, 64.0F, 0.0F, 0.0F, 0.0F);
      build51(tail18);
      PartDefinition tail19 = bone(root, "tail19", 0.0F, 5.0F, 67.0F, 0.0F, 0.0F, 0.0F);
      build52(tail19);
      PartDefinition tail20 = bone(root, "tail20", 0.0F, 5.0F, 70.0F, 0.0F, 0.0F, 0.0F);
      build53(tail20);
      PartDefinition tail21 = bone(root, "tail21", 0.0F, 5.0F, 73.0F, 0.0F, 0.0F, 0.0F);
      build54(tail21);
      return NunExtras.create(mesh, 256, 256);
   }

   @Override
   public ModelPart root() {
      return this.root;
   }

   @Override
   public void setupAnim(DeadNunEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
      this.root.getAllParts().forEach(part -> {
         part.resetPose();
         part.xScale = part.yScale = part.zScale = 1.0F;
      });
      float partialTick = ageInTicks - entity.tickCount;
      DeadNunRenderState s = this.state;
      s.ageInTicks = ageInTicks;
      s.walkAnimationPos = limbSwing;
      s.walkAnimationSpeed = limbSwingAmount;
      s.bodyRot = Mth.rotLerp(partialTick, entity.yBodyRotO, entity.yBodyRot);
      s.xRot = headPitch;
      s.yRot = netHeadYaw;
      s.deathTime = entity.deathTime > 0 ? entity.deathTime + partialTick : 0.0F;
      s.mood = NunHooks.mood(entity);
      s.stand = Mth.lerp(partialTick, entity.standOld, entity.stand);
      s.knock = entity.knockTicks > 0 ? Mth.sin((float)Math.PI * Math.min(1.0F, (8 - entity.knockTicks + partialTick) / 8.0F)) : 0.0F;
      s.kind = entity.getScareKind();
      s.scare = Math.min(1.0F, (entity.screamTicks + partialTick) / 24.0F);
      s.grab = 0.0F;
      s.preyX = 0.0F;
      s.preyY = 10.0F;
      s.preyZ = -40.0F;
      Entity prey = entity.getPreyId() < 0 ? null : entity.level().getEntity(entity.getPreyId());
      if (prey != null) {
         Vec3 delta = prey.getPosition(partialTick).add(0.0, prey.getBbHeight() * 0.5, 0.0).subtract(entity.getPosition(partialTick));
         float yaw = s.bodyRot * (float) (Math.PI / 180.0);
         double sin = Math.sin(yaw);
         double cos = Math.cos(yaw);
         s.preyX = (float)(16.0 * (delta.x * cos + delta.z * sin));
         s.preyY = (float)(24.0 - 16.0 * delta.y);
         s.preyZ = (float)(-16.0 * (-delta.x * sin + delta.z * cos));
         s.grab = Math.min(1.0F, (entity.grabTicks + partialTick) / 10.0F);
      }
      Vec3 hold = entity.anchorPoint();
      if (hold != null) {
         Vec3 delta = hold.subtract(entity.getPosition(partialTick));
         float yaw = s.bodyRot * (float) (Math.PI / 180.0);
         s.preyX = (float)(16.0 * (delta.x * Math.cos(yaw) + delta.z * Math.sin(yaw)));
         s.preyY = (float)(24.0 - 16.0 * delta.y);
         s.preyZ = (float)(-16.0 * (-delta.x * Math.sin(yaw) + delta.z * Math.cos(yaw)));
         s.grab = 1.0F;
      }
      NunWalls.capture(s, entity, partialTick);
      this.animate(s);
   }

   private void animate(DeadNunRenderState state) {
      float pos = state.walkAnimationPos;
      float speed = state.walkAnimationSpeed;
      float age = state.ageInTicks;
      float move = Math.min(speed * 1.6F, 1.0F);
      float idle = 1.0F - move;
      float step = pos * 0.85F;
      float breath = Mth.sin(age * 0.09F);
      float twitch = Mth.sin(age * 2.3F) * Math.max(0.0F, Mth.sin(age * 0.11F) - 0.75F) * 4.0F;
      float scream = Math.max(0.0F, Mth.sin(age * 0.045F) - 0.8F) * 5.0F;
      this.head.xRot = this.head.xRot + state.xRot * (float) (Math.PI / 180.0) * 0.6F;
      this.head.yRot = this.head.yRot + state.yRot * (float) (Math.PI / 180.0);
      this.hips.y = this.hips.y + (breath * 0.25F * idle + Math.abs(Mth.sin(step)) * 1.2F * move);
      this.chest.xRot += breath * 0.05F + move * 0.06F - scream * 0.15F;
      this.chest.zRot = this.chest.zRot + Mth.sin(step) * 0.14F * move;
      this.neck.xRot += -scream * 0.2F;
      this.head.zRot = this.head.zRot + (Mth.sin(age * 0.031F) * 0.3F * idle + twitch * 0.5F);
      this.head.yRot += twitch * 0.3F;
      this.head.xRot += -scream * 0.3F;
      this.jaw.xRot = this.jaw.xRot + (breath * 0.07F + Math.abs(Mth.sin(age * 1.4F)) * 0.22F * move + scream * 0.75F);
      this.leftArm.xRot = this.leftArm.xRot + (-Mth.sin(step + 0.0F) * 0.6F * move - Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.25F * move);
      this.leftArm.zRot += -scream * 0.2F * 1.0F;
      this.leftForearm.xRot = this.leftForearm.xRot + -Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.7F * move;
      this.leftHand.xRot = this.leftHand.xRot + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.9F * move;
      this.leftLeg.xRot = this.leftLeg.xRot + Mth.sin(step + 0.0F) * 0.55F * move;
      this.leftShin.xRot = this.leftShin.xRot + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.6F * move;
      this.leftFoot.xRot = this.leftFoot.xRot + -Mth.sin(step + 0.0F) * 0.35F * move;
      this.leftFinger0.xRot = this.leftFinger0.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.0F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.5F * move);
      this.leftFinger0Tip.xRot = this.leftFinger0Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.0F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.6F * move);
      this.leftFinger1.xRot = this.leftFinger1.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.8F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.5F * move);
      this.leftFinger1Tip.xRot = this.leftFinger1Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.8F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.6F * move);
      this.leftFinger2.xRot = this.leftFinger2.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 1.6F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.5F * move);
      this.leftFinger2Tip.xRot = this.leftFinger2Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 1.6F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.6F * move);
      this.leftFinger3.xRot = this.leftFinger3.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 2.4F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.5F * move);
      this.leftFinger3Tip.xRot = this.leftFinger3Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 2.4F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + 0.0F)) * 0.6F * move);
      this.rightArm.xRot = this.rightArm.xRot
         + (-Mth.sin(step + (float) Math.PI) * 0.6F * move - Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.25F * move);
      this.rightArm.zRot += -scream * 0.2F * -1.0F;
      this.rightForearm.xRot = this.rightForearm.xRot + -Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.7F * move;
      this.rightHand.xRot = this.rightHand.xRot + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.9F * move;
      this.rightLeg.xRot = this.rightLeg.xRot + Mth.sin(step + (float) Math.PI) * 0.55F * move;
      this.rightShin.xRot = this.rightShin.xRot + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.6F * move;
      this.rightFoot.xRot = this.rightFoot.xRot + -Mth.sin(step + (float) Math.PI) * 0.35F * move;
      this.rightFinger0.xRot = this.rightFinger0.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.0F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.5F * move);
      this.rightFinger0Tip.xRot = this.rightFinger0Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.0F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.6F * move);
      this.rightFinger1.xRot = this.rightFinger1.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.8F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.5F * move);
      this.rightFinger1Tip.xRot = this.rightFinger1Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 0.8F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.6F * move);
      this.rightFinger2.xRot = this.rightFinger2.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 1.6F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.5F * move);
      this.rightFinger2Tip.xRot = this.rightFinger2Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 1.6F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.6F * move);
      this.rightFinger3.xRot = this.rightFinger3.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 2.4F)) * 0.18F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.5F * move);
      this.rightFinger3Tip.xRot = this.rightFinger3Tip.xRot
         + (-Math.max(0.0F, Mth.sin(age * 0.12F + 2.4F)) * 0.45F * idle + Math.max(0.0F, Mth.cos(step + (float) Math.PI)) * 0.6F * move);
      float stand = state.stand;
      this.hips.xRot += -1.05F * stand;
      this.leftLeg.xRot += 1.1F * stand;
      this.rightLeg.xRot += 1.1F * stand;
      this.leftShin.xRot += -0.45F * stand;
      this.rightShin.xRot += -0.45F * stand;
      this.leftFoot.xRot += 0.4F * stand;
      this.rightFoot.xRot += 0.4F * stand;
      this.chest.xRot += -0.1F * stand;
      this.neck.xRot += 0.45F * stand;
      this.head.xRot += 0.55F * stand;
      this.leftArm.xRot += 0.9F * stand;
      this.rightArm.xRot += 0.9F * stand;
      this.leftArm.zRot += 0.55F * stand;
      this.rightArm.zRot += -0.55F * stand;
      this.leftForearm.zRot += -0.6F * stand;
      this.rightForearm.zRot += 0.6F * stand;
      this.hips.y += -3.13F * stand;
      if (state.mood == 2) {
         this.rightArm.xRot = this.rightArm.xRot + (-0.55F + Mth.sin(age * 0.35F) * 0.25F);
         this.rightForearm.xRot = this.rightForearm.xRot + Mth.sin(age * 0.35F + 1.0F) * 0.3F;
         this.rightHand.xRot += -0.5F;
         this.jaw.xRot = this.jaw.xRot + (0.25F + Math.abs(Mth.sin(age * 1.3F)) * 0.45F);
         this.chest.xRot = this.chest.xRot + Math.abs(Mth.sin(age * 1.3F)) * 0.09F;
         this.head.zRot = this.head.zRot + (0.45F + Mth.sin(age * 1.3F) * 0.12F);
      }

      if (state.mood == 3) {
         this.jaw.xRot++;
         this.leftArm.xRot += -1.4F;
         this.rightArm.xRot += -1.4F;
         this.leftArm.zRot += -0.3F;
         this.rightArm.zRot += 0.3F;
         this.head.zRot = this.head.zRot + Mth.sin(age * 3.1F) * 0.35F;
         this.neck.xRot += -0.25F;
      }

      if (state.mood == 5 || state.mood == 8) {
         this.head.zRot += 0.55F;
         this.jaw.xRot += 0.3F;
      }

      if (state.mood == 6) {
         this.jaw.xRot = this.jaw.xRot + (0.7F + Mth.sin(age * 0.9F) * 0.2F);
         this.leftArm.xRot = this.leftArm.xRot + (-1.0F + Mth.sin(age * 0.9F) * 0.6F);
         this.rightArm.xRot = this.rightArm.xRot + (-1.0F - Mth.sin(age * 0.9F) * 0.6F);
         this.head.zRot = this.head.zRot + Mth.sin(age * 0.7F) * 0.25F;
      }

      if (state.mood == 7) {
         this.rightArm.xRot = this.rightArm.xRot + (-1.5F - Math.max(0.0F, Mth.sin(age * 0.63F)) * 0.35F);
         this.rightForearm.xRot = this.rightForearm.xRot + (-0.4F + Math.max(0.0F, Mth.sin(age * 0.63F)) * 0.75F);
         this.rightArm.zRot += -0.35F;
         this.leftArm.xRot += -1.35F;
         this.leftArm.zRot += 0.25F;
         this.head.zRot += 0.5F;
         this.jaw.xRot += 0.3F;
      }

      if (state.mood == 11) { // прыжок
         this.leftArm.xRot -= 1.5F;
         this.rightArm.xRot -= 1.5F;
         this.leftLeg.xRot -= 0.8F;
         this.rightLeg.xRot -= 0.8F;
         this.leftShin.xRot += 1.4F;
         this.rightShin.xRot += 1.4F;
         this.chest.xRot += 0.35F;
      }

      if (state.mood == 12) { // вниз головой, раскачивается
         float swing = Mth.sin(age * 0.1F);
         this.hips.xRot += 2.6F;
         this.hips.zRot += swing * 0.25F;
         this.leftArm.xRot += 2.2F + swing * 0.2F;
         this.rightArm.xRot += 2.2F - swing * 0.2F;
         this.head.xRot -= 1.6F;
         this.head.zRot += swing * 0.6F;
         this.jaw.xRot += 0.5F;
      }

      if (state.mood == 4) { // стук
         this.rightArm.xRot += -1.6F - state.knock * 0.3F;
         this.rightArm.zRot += -0.3F;
         this.rightForearm.xRot += -0.9F + state.knock * 1.2F;
         this.chest.xRot += state.knock * 0.12F;
         this.head.zRot += 0.4F;
      }

      if (state.mood == 10) { // машет и смеётся
         float laugh = Math.abs(Mth.sin(age * 1.2F));
         this.rightArm.zRot += 2.0F;
         this.rightForearm.zRot += 0.4F + Mth.sin(age * 0.6F) * 0.7F;
         this.head.zRot += 0.4F;
         this.head.xRot += -laugh * 0.2F;
         this.jaw.xRot += 0.4F + laugh * 0.5F;
         this.chest.xRot += laugh * 0.08F;
      }

      TailCoil.animate(this, state);
      if (state.mood % 100 == 3) {
         scare(state.kind, state.scare, age);
      }
   }

   /** Пять разных скримеров: двигается настоящая голова модели. */
   private void scare(int kind, float p, float age) {
      float in = Math.min(1.0F, p * 4.0F);
      float size = 1.15F;
      if (kind == 0) { // бросок в лицо
         this.head.z -= 4.0F * p * p;
         size = 1.0F + 0.5F * p;
         this.jaw.xRot += 0.5F * in;
      } else if (kind == 1) { // голова прокручивается
         this.head.zRot += 6.2832F * p;
      } else if (kind == 2) { // выныривает снизу
         this.hips.y += 22.0F * (1.0F - in);
         this.head.xRot -= 0.5F * (1.0F - p);
      } else if (kind == 3) { // дёргается и клацает
         this.head.x += Mth.sin(age * 4.3F) * 1.2F;
         this.head.yRot += Mth.sin(age * 3.1F) * 0.7F;
         this.jaw.xRot += Mth.sin(age * 2.7F) * 0.8F;
      } else { // заваливает голову набок и тянется
         this.head.yRot += 0.9F * in;
         this.head.z -= 3.0F * p;
         this.jaw.xRot += 0.6F * p;
      }
      this.head.xScale = this.head.yScale = this.head.zScale = size;
   }

   private static float bez(float a, float b, float c, float d, float t) {
      float s = 1.0F - t;
      return s * s * s * a + 3.0F * s * s * t * b + 3.0F * s * t * t * c + t * t * t * d;
   }

   void animateTail(DeadNunRenderState state) {
      float age = state.ageInTicks;
      float g = state.grab;
      this.jaw.xRot += g * 0.6F;
      float sway = Mth.sin(age * 0.09F);
      float sway2 = Mth.sin(age * 0.09F - 1.4F);
      float x1 = Mth.lerp(g, sway * 8.0F, 0.0F);
      float y1 = Mth.lerp(g, -6.0F, -34.0F);
      float z1 = Mth.lerp(g, 28.0F, 26.0F);
      float x2 = Mth.lerp(g, sway2 * 18.0F, state.preyX);
      float y2 = Mth.lerp(g, 14.0F, state.preyY - 34.0F);
      float z2 = Mth.lerp(g, 44.0F, state.preyZ + 6.0F);
      float x3 = Mth.lerp(g, -sway * 16.0F, state.preyX);
      float y3 = Mth.lerp(g, 4.0F + sway2 * 7.0F, state.preyY);
      float z3 = Mth.lerp(g, 58.0F, state.preyZ);
      ModelPart[] tail = new ModelPart[]{
         this.tail0,
         this.tail1,
         this.tail2,
         this.tail3,
         this.tail4,
         this.tail5,
         this.tail6,
         this.tail7,
         this.tail8,
         this.tail9,
         this.tail10,
         this.tail11,
         this.tail12,
         this.tail13,
         this.tail14,
         this.tail15,
         this.tail16,
         this.tail17,
         this.tail18,
         this.tail19,
         this.tail20,
         this.tail21
      };
      float py = 5.0F + -3.13F * state.stand + Mth.sin(state.stand * 1.05F) * 4.0F;
      float pz = 6.0F + Mth.cos(state.stand * 1.05F) * 4.0F;
      float px = 0.0F;
      float baseY = py;
      float baseZ = pz;

      for (int i = 0; i < tail.length; i++) {
         float t = (float)(i + 1) / tail.length;
         float nx = bez(0.0F, x1, x2, x3, t);
         float ny = bez(baseY, y1 + baseY - 5.0F, y2, y3, t);
         float nz = bez(baseZ, z1, z2, z3, t);
         float dx = nx - px;
         float dy = ny - py;
         float dz = nz - pz;
         float flat = (float)Math.sqrt(dx * dx + dz * dz);
         float len = (float)Math.sqrt(flat * flat + dy * dy);
         tail[i].x = px;
         tail[i].y = py;
         tail[i].z = pz;
         tail[i].xRot = (float)(-Math.atan2(dy, flat));
         tail[i].yRot = (float)Math.atan2(dx, dz);
         tail[i].zScale = Math.max(0.3F, len / 3.8F);
         px = nx;
         py = ny;
         pz = nz;
      }
   }
}
