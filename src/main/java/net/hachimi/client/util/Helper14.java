package net.hachimi.client.util;

import com.google.common.base.MoreObjects;
import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.RENDERBOTHHANDSRENDERMAINHANDONLYEnum;
import net.hachimi.client.impl.module.CrystalModel;
import net.hachimi.client.impl.module.Freecam;
import net.hachimi.client.impl.module.Swing;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.AnimalModelAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPart.Cuboid;
import net.minecraft.client.model.ModelPart.Quad;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.AnimalModel;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.CompositeEntityModel;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.LlamaEntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.model.RabbitEntityModel;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.render.entity.model.BipedEntityModel.ArmPose;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;

public class Helper14 implements Interface30 {
   private static final float FLOATVAL = (float)Math.sin(0.7853981633974483);
   private static final MatrixStack MATRIXSTACK;
   private static final Vector4f VECTOR4F;
   private static final Vector4f VECTOR4F1;
   private static final Vector4f VECTOR4F2;
   private static final Vector4f VECTOR4F3;

   public static void method206(
      MatrixStack var0,
      AbstractClientPlayerEntity var1,
      Helper17 var2,
      float var3,
      int var4,
      int var5,
      float var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10
   ) {
      double var26 = var2.method236();
      double var28 = var2.method237();
      double var30 = var2.method238();
      MATRIXSTACK.push();
      if (MINECRAFTCLIENT.getEntityRenderDispatcher().getRenderer(var1) instanceof PlayerEntityRenderer var34) {
         float var32 = var34.getAnimationProgress(var1, var3);
         MatrixStack var65 = MATRIXSTACK;
         float var82 = var32;
         float var97 = var1.getBodyYaw();
         method207(var1, var65, var82, var97, var3);
         MATRIXSTACK.scale(-1.0F, -1.0F, 1.0F);
         PlayerEntityRenderer var55 = var34;
         MatrixStack var84 = MATRIXSTACK;
         var55.scale(var1, var84, var3);
         MATRIXSTACK.translate(0.0, -1.5010000467300415, 0.0);
         ModelPart var71 = var2.head;
         double var85 = var26;
         double var102 = var28;
         double var18 = var30;
         method216(var0, var71, var85, var102, var18, var4, var5, var6, var7, var8, var9);
         ModelPart var73 = var2.body;
         double var87 = var26;
         double var104 = var28;
         double var114 = var30;
         method216(var0, var73, var87, var104, var114, var4, var5, var6, var7, var8, var9);
         ModelPart var75 = var2.leftArm;
         double var89 = var26;
         double var106 = var28;
         double var116 = var30;
         method216(var0, var75, var89, var106, var116, var4, var5, var6, var7, var8, var9);
         ModelPart var77 = var2.rightArm;
         double var91 = var26;
         double var108 = var28;
         double var118 = var30;
         method216(var0, var77, var91, var108, var118, var4, var5, var6, var7, var8, var9);
         ModelPart var79 = var2.leftLeg;
         double var93 = var26;
         double var110 = var28;
         double var120 = var30;
         method216(var0, var79, var93, var110, var120, var4, var5, var6, var7, var8, var9);
         ModelPart var81 = var2.rightLeg;
         double var95 = var26;
         double var112 = var28;
         double var122 = var30;
         method216(var0, var81, var95, var112, var122, var4, var5, var6, var7, var8, var9);
      }

      MATRIXSTACK.pop();
   }

   public static void method207(AbstractClientPlayerEntity var0, MatrixStack var1, float var2, float var3, float var4) {
      float var10 = var0.getLeaningPitch(var4);
      float var11 = var0.getPitch(var4);
      if (var0.isFallFlying()) {
         method208(var0, var1, var2, var3, var4);
         float var169 = var0.getFallFlyingTicks() + var4;
         float var48 = var169;
         float var99 = var169;
         float var170 = MathHelper.clamp(var48 * var99 / 100.0F, 0.0F, 1.0F);
         if (!var0.isUsingRiptide()) {
            RotationAxis var102 = RotationAxis.POSITIVE_X;
            float var114 = var170;
            float var156 = var11;
            float var153 = -90.0F - var156;
            float var115 = var114 * var153;
            Quaternionf var103 = var102.rotationDegrees(var115);
            var1.multiply(var103);
         }

         Vec3d var14 = var0.getRotationVec(var4);
         Vec3d var15 = var0.lerpVelocity(var4);
         double var16 = var15.horizontalLengthSquared();
         double var18 = var14.horizontalLengthSquared();
         if (var16 > 0.0 && var18 > 0.0) {
            double var72 = var15.x;
            double var121 = var14.x;
            double var74 = var72 * var121;
            double var124 = var15.z;
            double var158 = var14.z;
            double var126 = var124 * var158;
            double var76 = var74 + var126;
            double var128 = var16;
            double var160 = var18;
            double var132 = Math.sqrt(var128 * var160);
            double var20 = var76 / var132;
            double var81 = var15.x;
            double var135 = var14.z;
            double var83 = var81 * var135;
            double var138 = var15.z;
            double var163 = var14.x;
            double var140 = var138 * var163;
            double var22 = var83 - var140;
            RotationAxis var106 = RotationAxis.POSITIVE_Y;
            double var144 = Math.signum(var22);
            double var167 = Math.acos(var20);
            float var148 = (float)(var144 * var167);
            Quaternionf var107 = var106.rotation(var148);
            var1.multiply(var107);
         }
      } else if (var10 > 0.0F) {
         method208(var0, var1, var2, var3, var4);
         float var35;
         if (var0.isTouchingWater()) {
            float var96 = var11;
            var35 = -90.0F - var96;
         } else {
            var35 = -90.0F;
         }

         float var12 = var35;
         float var36 = var10;
         float var109 = var12;
         float var13 = MathHelper.lerp(var36, 0.0F, var109);
         RotationAxis var93 = RotationAxis.POSITIVE_X;
         float var110 = var13;
         Quaternionf var94 = var93.rotationDegrees(var110);
         var1.multiply(var94);
         if (var0.isInSwimmingPose()) {
            var1.translate(0.0F, -1.0F, 0.3F);
         }
      } else {
         method208(var0, var1, var2, var3, var4);
      }
   }

   public static void method208(LivingEntity var0, MatrixStack var1, float var2, float var3, float var4) {
      if (var0.isFrozen()) {
         float var13 = var3;
         float var61 = (float)(Math.cos(var0.age * 3.25) * 3.141592653589793 * 0.4000000059604645);
         var3 = var13 + var61;
      }

      EntityPose var62 = EntityPose.SLEEPING;
      if (!var0.isInPose(var62)) {
         RotationAxis var63 = RotationAxis.POSITIVE_Y;
         float var107 = var3;
         float var86 = 180.0F - var107;
         Quaternionf var64 = var63.rotationDegrees(var86);
         var1.multiply(var64);
      }

      if (var0.deathTime > 0) {
         float var28 = MathHelper.sqrt((var0.deathTime + var4 - 1.0F) / 20.0F * 1.6F);
         float var115 = var28;
         if (var28 > 1.0F) {
            var115 = 1.0F;
         }

         RotationAxis var70 = RotationAxis.POSITIVE_Z;
         float var88 = var115 * 90.0F;
         Quaternionf var71 = var70.rotationDegrees(var88);
         var1.multiply(var71);
      } else if (var0.isUsingRiptide()) {
         RotationAxis var82 = RotationAxis.POSITIVE_X;
         float var112 = var0.getPitch();
         float var97 = -90.0F - var112;
         Quaternionf var83 = var82.rotationDegrees(var97);
         var1.multiply(var83);
         RotationAxis var84 = RotationAxis.POSITIVE_Y;
         float var102 = (var0.age + var4) * -75.0F;
         Quaternionf var85 = var84.rotationDegrees(var102);
         var1.multiply(var85);
      } else {
         EntityPose var72 = EntityPose.SLEEPING;
         if (var0.isInPose(var72)) {
            Direction var116 = var0.getSleepingDirection();
            float var39;
            if (var116 != null) {
               var39 = method209(var116);
            } else {
               var39 = var3;
            }

            float var11 = var39;
            RotationAxis var73 = RotationAxis.POSITIVE_Y;
            float var89 = var11;
            Quaternionf var74 = var73.rotationDegrees(var89);
            var1.multiply(var74);
            Quaternionf var76 = RotationAxis.POSITIVE_Z.rotationDegrees(90.0F);
            var1.multiply(var76);
            Quaternionf var78 = RotationAxis.POSITIVE_Y.rotationDegrees(270.0F);
            var1.multiply(var78);
         } else if (LivingEntityRenderer.shouldFlipUpsideDown(var0)) {
            float var94 = var0.getHeight() + 0.1F;
            var1.translate(0.0F, var94, 0.0F);
            Quaternionf var81 = RotationAxis.POSITIVE_Z.rotationDegrees(180.0F);
            var1.multiply(var81);
         }
      }
   }

   private static float method209(Direction var0) {
      int[] var1 = Helper15.ARRAY;
      int var5 = var0.ordinal();

      return switch (var1[var5]) {
         case 1 -> 90.0F;
         case 2 -> 0.0F;
         case 3 -> 270.0F;
         case 4 -> 180.0F;
         default -> 0.0F;
      };
   }

   public static void method210(MatrixStack var0, Entity var1, float var2, int var3, int var4, float var5, boolean var6, boolean var7, boolean var8) {
      double var40 = var2;
      double var291 = var1.lastRenderX;
      double var354 = var1.getX();
      double var22 = MathHelper.lerp(var40, var291, var354);
      double var45 = var2;
      double var294 = var1.lastRenderY;
      double var357 = var1.getY();
      double var24 = MathHelper.lerp(var45, var294, var357);
      double var50 = var2;
      double var297 = var1.lastRenderZ;
      double var360 = var1.getZ();
      double var26 = MathHelper.lerp(var50, var297, var360);
      MATRIXSTACK.push();
      EntityRenderer var28 = MINECRAFTCLIENT.getEntityRenderDispatcher().getRenderer(var1);
      if (var28 instanceof LivingEntityRenderer var29) {
         LivingEntity var30 = (LivingEntity)var1;
         EntityModel var31 = var29.getModel();
         if (var28 instanceof PlayerEntityRenderer) {
            PlayerEntityModel var33 = ((PlayerEntityRenderer)var28).getModel();
            PlayerEntityModel var73 = var33;
            boolean var216 = var1.isInSneakingPose();
            var73.sneaking = var216;
            AbstractClientPlayerEntity var75 = (AbstractClientPlayerEntity)var1;
            Hand var217 = Hand.MAIN_HAND;
            ArmPose var34 = PlayerEntityRenderer.getArmPose(var75, var217);
            AbstractClientPlayerEntity var78 = (AbstractClientPlayerEntity)var1;
            Hand var218 = Hand.OFF_HAND;
            ArmPose var35 = PlayerEntityRenderer.getArmPose(var78, var218);
            if (var34.isTwoHanded()) {
               ArmPose var85;
               if (var30.getOffHandStack().isEmpty()) {
                  var85 = ArmPose.EMPTY;
               } else {
                  var85 = ArmPose.ITEM;
               }

               var35 = var85;
            }

            Arm var87 = var30.getMainArm();
            Arm var219 = Arm.RIGHT;
            if (var87 == var219) {
               PlayerEntityModel var88 = var33;
               ArmPose var220 = var34;
               var88.rightArmPose = var220;
               PlayerEntityModel var89 = var33;
               ArmPose var221 = var35;
               var89.leftArmPose = var221;
            } else {
               PlayerEntityModel var210 = var33;
               ArmPose var289 = var35;
               var210.rightArmPose = var289;
               PlayerEntityModel var211 = var33;
               ArmPose var290 = var34;
               var211.leftArmPose = var290;
            }
         }

         EntityModel var90 = var31;
         float var223 = var30.getHandSwingProgress(var2);
         var90.handSwingProgress = var223;
         EntityModel var91 = var31;
         boolean var225 = var30.hasVehicle();
         var91.riding = var225;
         EntityModel var92 = var31;
         boolean var227 = var30.isBaby();
         var92.child = var227;
         ClientPlayerEntity var229 = MINECRAFTCLIENT.player;
         boolean var96;
         if (var1 == var229) {
            if (Managers.manager8.isFlag87()) {
               var96 = true;
            } else {
               var96 = false;
            }
         } else {
            var96 = false;
         }

         boolean var409 = var96;
         float var214;
         if (var409) {
            var214 = Managers.manager8.method137();
         } else {
            float var288 = var30.prevBodyYaw;
            float var335 = var30.bodyYaw;
            var214 = MathHelper.lerpAngleDegrees(var2, var288, var335);
         }

         float var411 = var214;
         float var101;
         if (var409) {
            var101 = Managers.manager8.method137();
         } else {
            float var286 = var30.prevHeadYaw;
            float var333 = var30.headYaw;
            var101 = MathHelper.lerpAngleDegrees(var2, var286, var333);
         }

         float var414 = var101;
         float var102 = var414;
         float var230 = var411;
         float var415 = var102 - var230;
         if (var30.hasVehicle() && var30.getVehicle() instanceof LivingEntity var37) {
            float var232 = var37.prevBodyYaw;
            float var301 = var37.bodyYaw;
            float var412 = MathHelper.lerpAngleDegrees(var2, var232, var301);
            float var114 = var414;
            float var233 = var412;
            float var36 = MathHelper.wrapDegrees(var114 - var233);
            if (var36 < -85.0F) {
               var36 = -85.0F;
            }

            if (var36 >= 85.0F) {
               var36 = 85.0F;
            }

            float var124 = var414;
            float var236 = var36;
            var411 = var124 - var236;
            float var126 = var36;
            float var237 = var36;
            if (var126 * var237 > 2500.0F) {
               double var130 = var411;
               double var305 = var36 * 0.2;
               var411 = (float)(var130 + var305);
            }

            float var135 = var414;
            float var239 = var411;
            var415 = var135 - var239;
         }

         float var212;
         if (var409) {
            var212 = Managers.manager8.method363();
         } else {
            float var241 = var30.prevPitch;
            float var308 = var30.getPitch();
            var212 = MathHelper.lerp(var2, var241, var308);
         }

         float var418 = var212;
         LivingEntityRenderer var139 = var29;
         LivingEntity var242 = var30;
         float var417 = var139.getAnimationProgress(var242, var2);
         float var419 = 0.0F;
         float var39 = 0.0F;
         if (!var30.hasVehicle() && var30.isAlive()) {
            var419 = var30.limbAnimator.getSpeed(var2);
            var39 = var30.limbAnimator.getPos(var2);
            if (var30.isBaby()) {
               var39 *= 3.0F;
            }

            if (var419 > 1.0F) {
               var419 = 1.0F;
            }
         }

         EntityModel var160 = var31;
         LivingEntity var247 = var30;
         float var310 = var39;
         float var12 = var419;
         var160.animateModel(var247, var310, var12, var2);
         EntityModel var161 = var31;
         LivingEntity var248 = var30;
         float var311 = var39;
         float var336 = var419;
         float var365 = var417;
         float var14 = var415;
         float var15 = var418;
         var161.setAngles(var248, var311, var336, var365, var14, var15);
         LivingEntityRenderer var162 = var29;
         LivingEntity var249 = var30;
         MatrixStack var312 = MATRIXSTACK;
         float var337 = var417;
         float var366 = var411;
         var162.setupTransforms(var249, var312, var337, var366, var2, 1.0F);
         MATRIXSTACK.scale(-1.0F, -1.0F, 1.0F);
         LivingEntityRenderer var164 = var29;
         LivingEntity var251 = var30;
         MatrixStack var314 = MATRIXSTACK;
         var164.scale(var251, var314, var2);
         MATRIXSTACK.translate(0.0, -1.5010000467300415, 0.0);
         EntityModel var254 = var31;
         double var315 = var22;
         double var367 = var24;
         double var388 = var26;
         method211(var0, var254, var315, var367, var388, var3, var4, var5, var6, var7, var8);
      }

      if (var28 instanceof EndCrystalEntityRenderer var406) {
         EndCrystalEntity var407 = (EndCrystalEntity)var1;
         MATRIXSTACK.push();
         float var213;
         if (CrystalModel.getCrystalModelModule1643().isFlag84()) {
            if (!CrystalModel.getCrystalModelModule1643().isFlag87()) {
               var213 = -1.0F;
            } else {
               EndCrystalEntity var206 = var407;
               float var284 = var2;
               var213 = EndCrystalEntityRenderer.getYOffset(var206, var284);
            }
         } else {
            EndCrystalEntity var420 = var407;
            float var421 = var2;
            var213 = EndCrystalEntityRenderer.getYOffset(var420, var421);
         }

         float var408 = var213;
         float var181 = var407.endCrystalAge + var2;
         float var258;
         if (CrystalModel.getCrystalModelModule1643().isFlag84()) {
            var258 = CrystalModel.getCrystalModelModule1643().method137();
         } else {
            var258 = 1.0F;
         }

         float var410 = var181 * var258 * 3.0F;
         MATRIXSTACK.push();
         if (CrystalModel.getCrystalModelModule1643().isFlag84()) {
            float var413 = CrystalModel.getCrystalModelModule1643().method363();
            MatrixStack var189 = MATRIXSTACK;
            float var260 = var413;
            float var317 = var413;
            float var342 = var413;
            var189.scale(var260, var317, var342);
         }

         MATRIXSTACK.scale(2.0F, 2.0F, 2.0F);
         MATRIXSTACK.translate(0.0F, -0.5F, 0.0F);
         MatrixStack var192 = MATRIXSTACK;
         RotationAxis var263 = RotationAxis.POSITIVE_Y;
         float var320 = var410;
         Quaternionf var264 = var263.rotationDegrees(var320);
         var192.multiply(var264);
         MatrixStack var193 = MATRIXSTACK;
         float var370 = var408 / 2.0F;
         double var347 = 1.5F + var370;
         var193.translate(0.0, var347, 0.0);
         MatrixStack var194 = MATRIXSTACK;
         Quaternionf var267 = new Quaternionf();
         float var349 = FLOATVAL;
         float var384 = FLOATVAL;
         Quaternionf var268 = var267.setAngleAxis(1.0471976F, var349, 0.0F, var384);
         var194.multiply(var268);
         ModelPart var270 = var406.frame;
         double var322 = var22;
         double var372 = var24;
         double var390 = var26;
         method216(var0, var270, var322, var372, var390, var3, var4, var5, var6, var7, var8);
         MATRIXSTACK.scale(0.875F, 0.875F, 0.875F);
         MatrixStack var197 = MATRIXSTACK;
         Quaternionf var272 = new Quaternionf();
         float var351 = FLOATVAL;
         float var385 = FLOATVAL;
         Quaternionf var273 = var272.setAngleAxis(1.0471976F, var351, 0.0F, var385);
         var197.multiply(var273);
         MatrixStack var198 = MATRIXSTACK;
         RotationAxis var274 = RotationAxis.POSITIVE_Y;
         float var326 = var410;
         Quaternionf var275 = var274.rotationDegrees(var326);
         var198.multiply(var275);
         ModelPart var277 = var406.frame;
         double var327 = var22;
         double var375 = var24;
         double var392 = var26;
         method216(var0, var277, var327, var375, var392, var3, var4, var5, var6, var7, var8);
         MATRIXSTACK.scale(0.875F, 0.875F, 0.875F);
         MatrixStack var201 = MATRIXSTACK;
         Quaternionf var279 = new Quaternionf();
         float var353 = FLOATVAL;
         float var386 = FLOATVAL;
         Quaternionf var280 = var279.setAngleAxis(1.0471976F, var353, 0.0F, var386);
         var201.multiply(var280);
         MatrixStack var202 = MATRIXSTACK;
         RotationAxis var281 = RotationAxis.POSITIVE_Y;
         float var331 = var410;
         Quaternionf var282 = var281.rotationDegrees(var331);
         var202.multiply(var282);
         MATRIXSTACK.pop();
         MATRIXSTACK.pop();
      }

      MATRIXSTACK.pop();
   }

   private static void method211(
      MatrixStack var0,
      EntityModel<LivingEntity> var1,
      double var2,
      double var4,
      double var6,
      int var8,
      int var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13
   ) {
      if (var1 instanceof AnimalModel var27) {
         if (var27.child) {
            MATRIXSTACK.push();
            if (((AnimalModelAccessor)(Object)var27).hookGetHeadScaled()) {
               float var112 = ((AnimalModelAccessor)(Object)var27).hookGetInvertedChildHeadScale();
               float var32 = 1.5F / var112;
               MatrixStack var45 = MATRIXSTACK;
               float var113 = var32;
               float var16 = var32;
               float var17 = var32;
               var45.scale(var113, var16, var17);
            }

            MatrixStack var46 = MATRIXSTACK;
            double var205 = ((AnimalModelAccessor)(Object)var27).hookGetChildHeadYOffset() / 16.0F;
            double var258 = ((AnimalModelAccessor)(Object)var27).hookGetChildHeadZOffset() / 16.0F;
            var46.translate(0.0, var205, var258);
            if (var1 instanceof BipedEntityModel) {
               ModelPart var137 = ((BipedEntityModel)var1).head;
               method216(var0, var137, var2, var4, var6, var8, var9, var10, var11, var12, var13);
            } else {
               ((AnimalModelAccessor)(Object)var27)
                  .hookGetHeadParts()
                  .forEach(var13x -> method216(var0, var13x, var2, var4, var6, var8, var9, var10, var11, var12, var13));
            }

            MATRIXSTACK.pop();
            MATRIXSTACK.push();
            float var120 = ((AnimalModelAccessor)(Object)var27).hookGetInvertedChildBodyScale();
            float var416 = 1.0F / var120;
            MatrixStack var56 = MATRIXSTACK;
            float var121 = var416;
            float var162 = var416;
            float var207 = var416;
            var56.scale(var121, var162, var207);
            MatrixStack var57 = MATRIXSTACK;
            double var212 = ((AnimalModelAccessor)(Object)var27).hookGetChildBodyYOffset() / 16.0F;
            var57.translate(0.0, var212, 0.0);
            if (var1 instanceof BipedEntityModel var33) {
               ModelPart var127 = var33.body;
               method216(var0, var127, var2, var4, var6, var8, var9, var10, var11, var12, var13);
               ModelPart var129 = var33.leftArm;
               method216(var0, var129, var2, var4, var6, var8, var9, var10, var11, var12, var13);
               ModelPart var131 = var33.rightArm;
               method216(var0, var131, var2, var4, var6, var8, var9, var10, var11, var12, var13);
               ModelPart var133 = var33.leftLeg;
               method216(var0, var133, var2, var4, var6, var8, var9, var10, var11, var12, var13);
               ModelPart var135 = var33.rightLeg;
               method216(var0, var135, var2, var4, var6, var8, var9, var10, var11, var12, var13);
            } else {
               ((AnimalModelAccessor)(Object)var27)
                  .hookGetBodyParts()
                  .forEach(var13x -> method216(var0, var13x, var2, var4, var6, var8, var9, var10, var11, var12, var13));
            }

            MATRIXSTACK.pop();
         } else if (var1 instanceof BipedEntityModel var417) {
            ModelPart var143 = var417.head;
            method216(var0, var143, var2, var4, var6, var8, var9, var10, var11, var12, var13);
            ModelPart var145 = var417.body;
            method216(var0, var145, var2, var4, var6, var8, var9, var10, var11, var12, var13);
            ModelPart var147 = var417.leftArm;
            method216(var0, var147, var2, var4, var6, var8, var9, var10, var11, var12, var13);
            ModelPart var149 = var417.rightArm;
            method216(var0, var149, var2, var4, var6, var8, var9, var10, var11, var12, var13);
            ModelPart var151 = var417.leftLeg;
            method216(var0, var151, var2, var4, var6, var8, var9, var10, var11, var12, var13);
            ModelPart var153 = var417.rightLeg;
            method216(var0, var153, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         } else {
            ((AnimalModelAccessor)(Object)var27)
               .hookGetHeadParts()
               .forEach(var13x -> method216(var0, var13x, var2, var4, var6, var8, var9, var10, var11, var12, var13));
            ((AnimalModelAccessor)(Object)var27)
               .hookGetBodyParts()
               .forEach(var13x -> method216(var0, var13x, var2, var4, var6, var8, var9, var10, var11, var12, var13));
         }
      } else if (var1 instanceof SinglePartEntityModel) {
         ModelPart var159 = ((SinglePartEntityModel)var1).getPart();
         method216(var0, var159, var2, var4, var6, var8, var9, var10, var11, var12, var13);
      } else if (var1 instanceof CompositeEntityModel) {
         ((CompositeEntityModel<?>)var1).getParts().forEach(var13x -> {
            ModelPart var28 = var13x;
            method216(var0, var28, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         });
      } else if (var1 instanceof LlamaEntityModel var155) {
         method212(var0, var155, var2, var4, var6, var8, var9, var10, var11, var12, var13);
      } else if (var1 instanceof RabbitEntityModel var154) {
         method213(var0, var154, var2, var4, var6, var8, var9, var10, var11, var12, var13);
      }
   }

   private static void method212(
      MatrixStack var0,
      LlamaEntityModel var1,
      double var2,
      double var4,
      double var6,
      int var8,
      int var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13
   ) {
      if (var1.child) {
         MATRIXSTACK.push();
         MATRIXSTACK.scale(0.71428573F, 0.64935064F, 0.7936508F);
         MATRIXSTACK.translate(0.0, 1.3125, 0.22);
         ModelPart var62 = var1.head;
         method216(var0, var62, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         MATRIXSTACK.pop();
         MATRIXSTACK.push();
         MATRIXSTACK.scale(0.625F, 0.45454544F, 0.45454544F);
         MATRIXSTACK.translate(0.0, 2.0625, 0.0);
         ModelPart var67 = var1.body;
         method216(var0, var67, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         MATRIXSTACK.pop();
         MATRIXSTACK.push();
         MATRIXSTACK.scale(0.45454544F, 0.41322312F, 0.45454544F);
         MATRIXSTACK.translate(0.0, 2.0625, 0.0);
         ModelPart var72 = var1.rightHindLeg;
         method216(var0, var72, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var74 = var1.leftHindLeg;
         method216(var0, var74, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var76 = var1.rightFrontLeg;
         method216(var0, var76, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var78 = var1.leftFrontLeg;
         method216(var0, var78, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var80 = var1.rightChest;
         method216(var0, var80, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var82 = var1.leftChest;
         method216(var0, var82, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         MATRIXSTACK.pop();
      } else {
         ModelPart var84 = var1.head;
         method216(var0, var84, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var86 = var1.body;
         method216(var0, var86, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var88 = var1.rightHindLeg;
         method216(var0, var88, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var90 = var1.leftHindLeg;
         method216(var0, var90, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var92 = var1.rightFrontLeg;
         method216(var0, var92, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var94 = var1.leftFrontLeg;
         method216(var0, var94, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var96 = var1.rightChest;
         method216(var0, var96, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var98 = var1.leftChest;
         method216(var0, var98, var2, var4, var6, var8, var9, var10, var11, var12, var13);
      }
   }

   private static void method213(
      MatrixStack var0,
      RabbitEntityModel var1,
      double var2,
      double var4,
      double var6,
      int var8,
      int var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13
   ) {
      if (var1.child) {
         MATRIXSTACK.push();
         MATRIXSTACK.scale(0.56666666F, 0.56666666F, 0.56666666F);
         MATRIXSTACK.translate(0.0, 1.375, 0.125);
         ModelPart var97 = var1.head;
         method216(var0, var97, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var99 = var1.leftEar;
         method216(var0, var99, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var101 = var1.rightEar;
         method216(var0, var101, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var103 = var1.nose;
         method216(var0, var103, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         MATRIXSTACK.pop();
         MATRIXSTACK.push();
         MATRIXSTACK.scale(0.4F, 0.4F, 0.4F);
         MATRIXSTACK.translate(0.0, 2.25, 0.0);
         ModelPart var108 = var1.leftHindLeg;
         method216(var0, var108, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var110 = var1.rightHindLeg;
         method216(var0, var110, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var112 = var1.leftHaunch;
         method216(var0, var112, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var114 = var1.rightHaunch;
         method216(var0, var114, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var116 = var1.body;
         method216(var0, var116, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var118 = var1.leftFrontLeg;
         method216(var0, var118, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var120 = var1.rightFrontLeg;
         method216(var0, var120, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var122 = var1.tail;
         method216(var0, var122, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         MATRIXSTACK.pop();
      } else {
         MATRIXSTACK.push();
         MATRIXSTACK.scale(0.6F, 0.6F, 0.6F);
         MATRIXSTACK.translate(0.0, 1.0, 0.0);
         ModelPart var70 = var1.leftHindLeg;
         method216(var0, var70, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var72 = var1.rightHindLeg;
         method216(var0, var72, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var74 = var1.leftHaunch;
         method216(var0, var74, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var76 = var1.rightHaunch;
         method216(var0, var76, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var78 = var1.body;
         method216(var0, var78, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var80 = var1.leftFrontLeg;
         method216(var0, var80, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var82 = var1.rightFrontLeg;
         method216(var0, var82, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var84 = var1.head;
         method216(var0, var84, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var86 = var1.rightEar;
         method216(var0, var86, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var88 = var1.leftEar;
         method216(var0, var88, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var90 = var1.tail;
         method216(var0, var90, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         ModelPart var92 = var1.nose;
         method216(var0, var92, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         MATRIXSTACK.pop();
      }
   }

   public static void method214(MatrixStack var0, float var1, int var2, int var3, float var4, boolean var5, boolean var6, boolean var7) {
      if (MINECRAFTCLIENT.options.getPerspective().isFirstPerson()) {
         if (!Freecam.getFreecamModule1504().isFlag84()) {
            double var21 = MINECRAFTCLIENT.options.getFov().getValue().intValue();
            GameRenderer var195 = MINECRAFTCLIENT.gameRenderer;
            double var10 = var21;
            Matrix4f var196 = var195.getBasicProjectionMatrix(var10);
            var0.multiplyPositionMatrix(var196);
            var0.loadIdentity();
            if (MINECRAFTCLIENT.options.getBobView().getValue()) {
               PlayerEntity var23 = (PlayerEntity)MINECRAFTCLIENT.getCameraEntity();
               float var63 = var23.horizontalSpeed;
               float var198 = var23.prevHorizontalSpeed;
               float var24 = var63 - var198;
               float var66 = var23.horizontalSpeed;
               float var200 = var24 * var1;
               float var25 = var66 + var200;
               float var202 = var23.prevStrideDistance;
               float var247 = var23.strideDistance;
               float var26 = MathHelper.lerp(var1, var202, var247);
               float var205 = MathHelper.sin(var25 * 3.1415927F);
               float var249 = var26;
               float var207 = var205 * var249 * 0.5F;
               float var253 = MathHelper.cos(var25 * 3.1415927F);
               float var294 = var26;
               float var255 = Math.abs(var253 * var294);
               var0.translate(var207, var255, 0.0F);
               RotationAxis var208 = RotationAxis.POSITIVE_Z;
               float var258 = MathHelper.sin(var25 * 3.1415927F);
               float var297 = var26;
               float var260 = var258 * var297 * 3.0F;
               Quaternionf var209 = var208.rotationDegrees(var260);
               var0.multiply(var209);
               RotationAxis var210 = RotationAxis.POSITIVE_X;
               float var264 = MathHelper.cos(var25 * 3.1415927F - 0.2F);
               float var301 = var26;
               float var267 = Math.abs(var264 * var301) * 5.0F;
               Quaternionf var211 = var210.rotationDegrees(var267);
               var0.multiply(var211);
            }

            float var214 = MINECRAFTCLIENT.player.lastRenderPitch;
            float var270 = MINECRAFTCLIENT.player.renderPitch;
            float var327 = MathHelper.lerp(var1, var214, var270);
            float var217 = MINECRAFTCLIENT.player.lastRenderYaw;
            float var273 = MINECRAFTCLIENT.player.renderYaw;
            float var328 = MathHelper.lerp(var1, var217, var273);
            RotationAxis var218 = RotationAxis.POSITIVE_X;
            float var276 = MINECRAFTCLIENT.player.getPitch(var1);
            float var304 = var327;
            float var278 = (var276 - var304) * 0.1F;
            Quaternionf var219 = var218.rotationDegrees(var278);
            var0.multiply(var219);
            RotationAxis var220 = RotationAxis.POSITIVE_Y;
            float var281 = MINECRAFTCLIENT.player.getYaw(var1);
            float var307 = var328;
            float var283 = (var281 - var307) * 0.1F;
            Quaternionf var221 = var220.rotationDegrees(var283);
            var0.multiply(var221);
            float var329 = MINECRAFTCLIENT.player.getHandSwingProgress(var1);
            Hand var190;
            if (Swing.getSwingModule1608().isFlag84()) {
               var190 = Swing.getSwingModule1608().getHand1611();
            } else {
               Hand var188 = MINECRAFTCLIENT.player.preferredHand;
               Hand var244 = Hand.MAIN_HAND;
               var190 = MoreObjects.firstNonNull(var188, var244);
            }

            Hand var330 = var190;
            ItemStack var27 = MINECRAFTCLIENT.player.getMainHandStack();
            ItemStack var28 = MINECRAFTCLIENT.player.getOffHandStack();
            ItemStack var91 = var27;
            Item var223 = Items.BOW;
            boolean var185;
            if (!var91.isOf(var223)) {
               ItemStack var93 = var28;
               Item var224 = Items.BOW;
               if (var93.isOf(var224)) {
                  var185 = true;
               } else {
                  var185 = false;
               }
            } else {
               var185 = true;
            }

            boolean var29 = var185;
            ItemStack var95 = var27;
            Item var225 = Items.CROSSBOW;
            boolean var192;
            if (!var95.isOf(var225)) {
               ItemStack var97 = var28;
               Item var226 = Items.CROSSBOW;
               if (var97.isOf(var226)) {
                  var192 = true;
               } else {
                  var192 = false;
               }
            } else {
               var192 = true;
            }

            RENDERBOTHHANDSRENDERMAINHANDONLYEnum var31;
            label142: {
               label141: {
                  boolean var30 = var192;
                  var31 = RENDERBOTHHANDSRENDERMAINHANDONLYEnum.RENDER_BOTH_HANDS;
                  if (!var29) {
                     if (!var30) {
                        break label142;
                     }

                     MinecraftClient var102 = MINECRAFTCLIENT;
                     ClientPlayerEntity var103 = var102.player;
                     boolean var104 = var103.isUsingItem();
                     if (!var104) {
                        break label141;
                     }
                  } else {
                     MinecraftClient var338 = MINECRAFTCLIENT;
                     ClientPlayerEntity var339 = var338.player;
                     boolean var340 = var339.isUsingItem();
                     if (!var340) {
                        break label141;
                     }
                  }

                  ItemStack var331 = MINECRAFTCLIENT.player.getActiveItem();
                  Hand var333 = MINECRAFTCLIENT.player.getActiveHand();
                  ItemStack var169 = var331;
                  Item var240 = Items.BOW;
                  if (!var169.isOf(var240)) {
                     ItemStack var171 = var331;
                     Item var241 = Items.CROSSBOW;
                     if (var171.isOf(var241)) {
                        Hand var183 = var333;
                        RENDERBOTHHANDSRENDERMAINHANDONLYEnum var184 = RENDERBOTHHANDSRENDERMAINHANDONLYEnum.method218(var183);
                        var31 = var184;
                     } else {
                        RENDERBOTHHANDSRENDERMAINHANDONLYEnum var182;
                        label130: {
                           Hand var173 = var330;
                           Hand var242 = Hand.MAIN_HAND;
                           if (var173 == var242) {
                              ItemStack var176 = MINECRAFTCLIENT.player.getOffHandStack();
                              Item var243 = Items.CROSSBOW;
                              if (var176.isOf(var243)) {
                                 if (CrossbowItem.isCharged(MINECRAFTCLIENT.player.getOffHandStack())) {
                                    var182 = RENDERBOTHHANDSRENDERMAINHANDONLYEnum.RENDER_MAIN_HAND_ONLY;
                                 } else {
                                    var182 = RENDERBOTHHANDSRENDERMAINHANDONLYEnum.RENDER_BOTH_HANDS;
                                 }
                                 break label130;
                              }
                           }

                           var182 = RENDERBOTHHANDSRENDERMAINHANDONLYEnum.RENDER_BOTH_HANDS;
                        }

                        var31 = var182;
                     }
                  } else {
                     Hand var341 = var333;
                     RENDERBOTHHANDSRENDERMAINHANDONLYEnum var342 = RENDERBOTHHANDSRENDERMAINHANDONLYEnum.method218(var341);
                     var31 = var342;
                  }
                  break label142;
               }

               ItemStack var105 = var27;
               Item var227 = Items.CROSSBOW;
               if (var105.isOf(var227) && CrossbowItem.isCharged(var27)) {
                  var31 = RENDERBOTHHANDSRENDERMAINHANDONLYEnum.RENDER_MAIN_HAND_ONLY;
               }
            }

            EntityRenderDispatcher var111 = MINECRAFTCLIENT.getEntityRenderDispatcher();
            ClientPlayerEntity var229 = MINECRAFTCLIENT.player;
            PlayerEntityRenderer var32 = (PlayerEntityRenderer)var111.<AbstractClientPlayerEntity>getRenderer(var229);
            if (var31.flag) {
               Hand var116 = var330;
               Hand var230 = Hand.MAIN_HAND;
               boolean var193;
               if (var116 == var230) {
                  var193 = true;
               } else {
                  var193 = false;
               }

               boolean var35 = var193;
               Hand var119 = MINECRAFTCLIENT.player.preferredHand;
               Hand var231 = Hand.MAIN_HAND;
               boolean var120;
               if (var119 == var231) {
                  var120 = true;
               } else {
                  var120 = false;
               }

               float var122;
               if (var120) {
                  var122 = var329;
               } else {
                  var122 = 0.0F;
               }

               float var34 = var122;
               float var287 = MINECRAFTCLIENT.gameRenderer.firstPersonRenderer.prevEquipProgressMainHand;
               float var312 = MINECRAFTCLIENT.gameRenderer.firstPersonRenderer.equipProgressMainHand;
               float var233 = MathHelper.lerp(var1, var287, var312);
               float var33 = 1.0F - var233;
               Arm var191;
               if (var35) {
                  var191 = MINECRAFTCLIENT.player.getMainArm();
               } else {
                  var191 = MINECRAFTCLIENT.player.getMainArm().getOpposite();
               }

               Arm var37 = var191;
               if (var27.isEmpty() && var35 && !MINECRAFTCLIENT.player.isInvisible()) {
                  PlayerEntityRenderer var288 = var32;
                  Arm var313 = var37;
                  float var13 = var34;
                  float var14 = var33;
                  method215(var0, var1, var288, var313, var13, var14, var2, var3, var4, var5, var6, var7);
               }
            }

            if (var31.flag1) {
               Hand var137 = var330;
               Hand var235 = Hand.OFF_HAND;
               boolean var138;
               if (var137 == var235) {
                  var138 = true;
               } else {
                  var138 = false;
               }

               boolean var335 = var138;
               Hand var141 = MINECRAFTCLIENT.player.preferredHand;
               Hand var236 = Hand.MAIN_HAND;
               boolean var194;
               if (var141 == var236) {
                  var194 = true;
               } else {
                  var194 = false;
               }

               float var159;
               if (var194) {
                  var159 = var329;
               } else {
                  var159 = 0.0F;
               }

               float var334 = var159;
               float var292 = MINECRAFTCLIENT.gameRenderer.firstPersonRenderer.prevEquipProgressOffHand;
               float var317 = MINECRAFTCLIENT.gameRenderer.firstPersonRenderer.equipProgressOffHand;
               float var238 = MathHelper.lerp(var1, var292, var317);
               float var332 = 1.0F - var238;
               Arm var158;
               if (var335) {
                  var158 = MINECRAFTCLIENT.player.getMainArm().getOpposite();
               } else {
                  var158 = MINECRAFTCLIENT.player.getMainArm();
               }

               Arm var337 = var158;
               if (var27.isEmpty() && var335 && !MINECRAFTCLIENT.player.isInvisible()) {
                  PlayerEntityRenderer var293 = var32;
                  Arm var318 = var337;
                  float var319 = var334;
                  float var320 = var332;
                  method215(var0, var1, var293, var318, var319, var320, var2, var3, var4, var5, var6, var7);
               }
            }
         }
      }
   }

   public static void method215(
      MatrixStack var0,
      float var1,
      PlayerEntityRenderer var2,
      Arm var3,
      float var4,
      float var5,
      int var6,
      int var7,
      float var8,
      boolean var9,
      boolean var10,
      boolean var11
   ) {
      RenderSystem.disableDepthTest();
      double var25 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos().x;
      double var27 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos().y;
      double var29 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos().z;
      MATRIXSTACK.push();
      Arm var13 = Arm.LEFT;
      boolean var100;
      if (var3 != var13) {
         var100 = true;
      } else {
         var100 = false;
      }

      float var101;
      if (var100) {
         var101 = 1.0F;
      } else {
         var101 = -1.0F;
      }

      float var32 = var101;
      float var33 = MathHelper.sqrt(var4);
      float var104 = MathHelper.sin(var33 * 3.1415927F);
      float var34 = -0.3F * var104;
      float var107 = MathHelper.sin(var33 * 6.2831855F);
      float var35 = 0.4F * var107;
      float var110 = MathHelper.sin(var4 * 3.1415927F);
      float var36 = -0.4F * var110;
      MatrixStack var68 = MATRIXSTACK;
      float var111 = var32;
      float var149 = var34 + 0.64000005F;
      float var112 = var111 * var149;
      float var151 = var35 + -0.6F;
      float var177 = var5 * -0.6F;
      float var152 = var151 + var177;
      float var179 = var36 + -0.71999997F;
      var68.translate(var112, var152, var179);
      MatrixStack var69 = MATRIXSTACK;
      RotationAxis var113 = RotationAxis.POSITIVE_Y;
      float var154 = var32 * 45.0F;
      Quaternionf var114 = var113.rotationDegrees(var154);
      var69.multiply(var114);
      float var37 = MathHelper.sin(var4 * var4 * 3.1415927F);
      float var38 = MathHelper.sin(var33 * 3.1415927F);
      MatrixStack var77 = MATRIXSTACK;
      RotationAxis var118 = RotationAxis.POSITIVE_Y;
      float var155 = var32;
      float var181 = var38;
      float var157 = var155 * var181 * 70.0F;
      Quaternionf var119 = var118.rotationDegrees(var157);
      var77.multiply(var119);
      MatrixStack var78 = MATRIXSTACK;
      RotationAxis var120 = RotationAxis.POSITIVE_Z;
      float var158 = var32;
      float var183 = var37;
      float var160 = var158 * var183 * -20.0F;
      Quaternionf var121 = var120.rotationDegrees(var160);
      var78.multiply(var121);
      MatrixStack var79 = MATRIXSTACK;
      float var123 = var32 * -1.0F;
      var79.translate(var123, 3.6F, 3.5F);
      MatrixStack var80 = MATRIXSTACK;
      RotationAxis var124 = RotationAxis.POSITIVE_Z;
      float var164 = var32 * 120.0F;
      Quaternionf var125 = var124.rotationDegrees(var164);
      var80.multiply(var125);
      MatrixStack var81 = MATRIXSTACK;
      Quaternionf var127 = RotationAxis.POSITIVE_X.rotationDegrees(200.0F);
      var81.multiply(var127);
      MatrixStack var82 = MATRIXSTACK;
      RotationAxis var128 = RotationAxis.POSITIVE_Y;
      float var167 = var32 * -135.0F;
      Quaternionf var129 = var128.rotationDegrees(var167);
      var82.multiply(var129);
      MatrixStack var83 = MATRIXSTACK;
      float var131 = var32 * 5.6F;
      var83.translate(var131, 0.0F, 0.0F);
      ClientPlayerEntity var133 = MINECRAFTCLIENT.player;
      var2.setModelPose(var133);
      PlayerEntityModel var39 = var2.getModel();
      var39.handSwingProgress = 0.0F;
      var39.sneaking = false;
      var39.leaningPitch = 0.0F;
      PlayerEntityModel var91 = var39;
      ClientPlayerEntity var138 = MINECRAFTCLIENT.player;
      var91.setAngles(var138, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      Arm var139 = Arm.RIGHT;
      if (var3 == var139) {
         var39.rightArm.pitch = 0.0F;
         ModelPart var142 = var39.rightArm;
         double var171 = var25;
         double var192 = var27;
         double var196 = var29;
         method216(var0, var142, var171, var192, var196, var7, var6, var8, var9, var10, var11);
      } else {
         var39.leftArm.pitch = 0.0F;
         ModelPart var145 = var39.leftArm;
         double var173 = var25;
         double var194 = var27;
         double var198 = var29;
         method216(var0, var145, var173, var194, var198, var7, var6, var8, var9, var10, var11);
      }

      MATRIXSTACK.pop();
   }

   public static void method216(
      MatrixStack var0, ModelPart var1, double var2, double var4, double var6, int var8, int var9, float var10, boolean var11, boolean var12, boolean var13
   ) {
      if (var1.visible) {
         Iterator var28;
         if (var1.cuboids.isEmpty()) {
            if (var1.children.isEmpty()) {
               return;
            }

            MatrixStack var37 = MATRIXSTACK;
            var37.push();
            ModelPart var38 = var1;
            MatrixStack var15 = MATRIXSTACK;
            var38.rotate(var15);
            ModelPart var39 = var1;
            List var40 = var39.cuboids;
            Iterator var41 = var40.iterator();
            var28 = var41;
         } else {
            MatrixStack var75 = MATRIXSTACK;
            var75.push();
            ModelPart var76 = var1;
            MatrixStack var74 = MATRIXSTACK;
            var76.rotate(var74);
            ModelPart var77 = var1;
            List var78 = var77.cuboids;
            Iterator var79 = var78.iterator();
            var28 = var79;
         }

         while (var28.hasNext()) {
            Cuboid var59 = (Cuboid)var28.next();
            method217(var0, var59, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         }

         for (ModelPart var60 : var1.children.values()) {
            method216(var0, var60, var2, var4, var6, var8, var9, var10, var11, var12, var13);
         }

         MATRIXSTACK.pop();
      }
   }

   private static void method217(
      MatrixStack var0, Cuboid var1, double var2, double var4, double var6, int var8, int var9, float var10, boolean var11, boolean var12, boolean var13
   ) {
      Matrix4f var24 = MATRIXSTACK.peek().getPositionMatrix();
      Quad[] var25 = var1.sides;
      int var26 = var25.length;
      int var27 = 0;

      while (true) {
         int var36 = var27;
         int var15 = var26;
         if (var36 >= var15) {
            return;
         }

         Quad[] var37 = var25;
         int var87 = var27;
         Quad var28 = var37[var87];
         Vector4f var39 = VECTOR4F;
         float var93 = var28.vertices[0].pos.x / 16.0F;
         float var177 = var28.vertices[0].pos.y / 16.0F;
         float var208 = var28.vertices[0].pos.z / 16.0F;
         Vector4f var40 = var39.set(var93, var177, var208, 1.0F);
         Vector4f var41 = VECTOR4F;
         Matrix4f var94 = var24;
         Vector4f var42 = var41.mul(var94);
         Vector4f var43 = VECTOR4F1;
         float var100 = var28.vertices[1].pos.x / 16.0F;
         float var185 = var28.vertices[1].pos.y / 16.0F;
         float var216 = var28.vertices[1].pos.z / 16.0F;
         Vector4f var44 = var43.set(var100, var185, var216, 1.0F);
         Vector4f var45 = VECTOR4F1;
         Matrix4f var101 = var24;
         Vector4f var46 = var45.mul(var101);
         Vector4f var47 = VECTOR4F2;
         float var107 = var28.vertices[2].pos.x / 16.0F;
         float var193 = var28.vertices[2].pos.y / 16.0F;
         float var224 = var28.vertices[2].pos.z / 16.0F;
         Vector4f var48 = var47.set(var107, var193, var224, 1.0F);
         Vector4f var49 = VECTOR4F2;
         Matrix4f var108 = var24;
         Vector4f var50 = var49.mul(var108);
         Vector4f var51 = VECTOR4F3;
         float var114 = var28.vertices[3].pos.x / 16.0F;
         float var201 = var28.vertices[3].pos.y / 16.0F;
         float var232 = var28.vertices[3].pos.z / 16.0F;
         Vector4f var52 = var51.set(var114, var201, var232, 1.0F);
         Vector4f var53 = VECTOR4F3;
         Matrix4f var115 = var24;
         Vector4f var54 = var53.mul(var115);
         if (var12) {
            if (var13) {
               SrcFactor var57 = SrcFactor.SRC_ALPHA;
               DstFactor var116 = DstFactor.ONE;
               RenderSystem.blendFunc(var57, var116);
               Helper10.HELPER11.setValue146(var0);
               Helper10.HELPER11.setValue152(var8);
               Helper11 var60 = Helper10.HELPER11;
               double var235 = VECTOR4F.x;
               double var121 = var2 + var235;
               double var341 = VECTOR4F.y;
               double var239 = var4 + var341;
               double var436 = VECTOR4F.z;
               double var345 = var6 + var436;
               Helper11 var61 = var60.method149(var121, var239, var345);
               double var243 = VECTOR4F1.x;
               double var125 = var2 + var243;
               double var349 = VECTOR4F1.y;
               double var247 = var4 + var349;
               double var440 = VECTOR4F1.z;
               double var353 = var6 + var440;
               Helper11 var62 = var61.method149(var125, var247, var353);
               double var251 = VECTOR4F2.x;
               double var129 = var2 + var251;
               double var357 = VECTOR4F2.y;
               double var255 = var4 + var357;
               double var444 = VECTOR4F2.z;
               double var361 = var6 + var444;
               Helper11 var63 = var62.method149(var129, var255, var361);
               double var259 = VECTOR4F3.x;
               double var133 = var2 + var259;
               double var365 = VECTOR4F3.y;
               double var263 = var4 + var365;
               double var448 = VECTOR4F3.z;
               double var369 = var6 + var448;
               Helper11 var64 = var63.method149(var133, var263, var369);
               Helper10.HELPER11.execute148();
               RenderSystem.defaultBlendFunc();
            } else {
               Helper10.HELPER11.setValue146(var0);
               Helper10.HELPER11.setValue152(var8);
               Helper11 var81 = Helper10.HELPER11;
               double var299 = VECTOR4F.x;
               double var157 = var2 + var299;
               double var405 = VECTOR4F.y;
               double var303 = var4 + var405;
               double var484 = VECTOR4F.z;
               double var409 = var6 + var484;
               Helper11 var82 = var81.method149(var157, var303, var409);
               double var307 = VECTOR4F1.x;
               double var161 = var2 + var307;
               double var413 = VECTOR4F1.y;
               double var311 = var4 + var413;
               double var488 = VECTOR4F1.z;
               double var417 = var6 + var488;
               Helper11 var83 = var82.method149(var161, var311, var417);
               double var315 = VECTOR4F2.x;
               double var165 = var2 + var315;
               double var421 = VECTOR4F2.y;
               double var319 = var4 + var421;
               double var492 = VECTOR4F2.z;
               double var425 = var6 + var492;
               Helper11 var84 = var83.method149(var165, var319, var425);
               double var323 = VECTOR4F3.x;
               double var169 = var2 + var323;
               double var429 = VECTOR4F3.y;
               double var327 = var4 + var429;
               double var496 = VECTOR4F3.z;
               double var433 = var6 + var496;
               Helper11 var85 = var84.method149(var169, var327, var433);
               Helper10.HELPER11.execute148();
            }
         }

         if (var11) {
            Helper10.HELPER112.setValue146(var0);
            RenderSystem.lineWidth(var10);
            Helper10.HELPER112.setValue152(var9);
            Helper11 var70 = Helper10.HELPER112;
            double var267 = VECTOR4F.x;
            double var139 = var2 + var267;
            double var373 = VECTOR4F.y;
            double var271 = var4 + var373;
            double var452 = VECTOR4F.z;
            double var377 = var6 + var452;
            double var499 = VECTOR4F1.x;
            double var456 = var2 + var499;
            double var530 = VECTOR4F1.y;
            double var503 = var4 + var530;
            double var561 = VECTOR4F1.z;
            double var534 = var6 + var561;
            Helper11 var71 = var70.method151(var139, var271, var377, var456, var503, var534);
            Helper11 var72 = Helper10.HELPER112;
            double var275 = VECTOR4F1.x;
            double var143 = var2 + var275;
            double var381 = VECTOR4F1.y;
            double var279 = var4 + var381;
            double var460 = VECTOR4F1.z;
            double var385 = var6 + var460;
            double var507 = VECTOR4F2.x;
            double var464 = var2 + var507;
            double var538 = VECTOR4F2.y;
            double var511 = var4 + var538;
            double var565 = VECTOR4F2.z;
            double var542 = var6 + var565;
            Helper11 var73 = var72.method151(var143, var279, var385, var464, var511, var542);
            Helper11 var74 = Helper10.HELPER112;
            double var283 = VECTOR4F2.x;
            double var147 = var2 + var283;
            double var389 = VECTOR4F2.y;
            double var287 = var4 + var389;
            double var468 = VECTOR4F2.z;
            double var393 = var6 + var468;
            double var515 = VECTOR4F3.x;
            double var472 = var2 + var515;
            double var546 = VECTOR4F3.y;
            double var519 = var4 + var546;
            double var569 = VECTOR4F3.z;
            double var550 = var6 + var569;
            Helper11 var75 = var74.method151(var147, var287, var393, var472, var519, var550);
            Helper11 var76 = Helper10.HELPER112;
            double var291 = VECTOR4F.x;
            double var151 = var2 + var291;
            double var397 = VECTOR4F.y;
            double var295 = var4 + var397;
            double var476 = VECTOR4F.z;
            double var401 = var6 + var476;
            double var523 = VECTOR4F.x;
            double var480 = var2 + var523;
            double var554 = VECTOR4F.y;
            double var527 = var4 + var554;
            double var573 = VECTOR4F.z;
            double var558 = var6 + var573;
            Helper11 var77 = var76.method151(var151, var295, var401, var480, var527, var558);
            Helper10.HELPER112.execute148();
         }

         var27++;
      }
   }

   static {
      MatrixStack var5 = new MatrixStack();
      MATRIXSTACK = var5;
      Vector4f var6 = new Vector4f();
      VECTOR4F = var6;
      Vector4f var7 = new Vector4f();
      VECTOR4F1 = var7;
      Vector4f var8 = new Vector4f();
      VECTOR4F2 = var8;
      Vector4f var9 = new Vector4f();
      VECTOR4F3 = var9;
   }
}
