package net.hachimi.client.util;

import java.util.Map;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EntityModels;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.model.BipedEntityModel.ArmPose;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;

public class Helper17<T extends AbstractClientPlayerEntity> extends PlayerEntityModel<T> {
   private final T abstractClientPlayerEnti;
   private float floatVal;
   private float floatVal1;
   private float floatVal2;
   private float floatVal3;
   private float floatVal4;
   private float floatVal5;
   private double doubleVal;
   private double doubleVal6;
   private double doubleVal7;

   public Helper17(T var1, boolean var2, float var3) {
      super(((TexturedModelData)EntityModels.getModels().get(var2 ? EntityModelLayers.PLAYER_SLIM : EntityModelLayers.PLAYER)).createModel(), var2);
      this.abstractClientPlayerEnti = (T)var1;
      float var33 = var1.limbAnimator.getPos(var3);
      this.floatVal = var33;
      float var36 = var1.limbAnimator.getSpeed(var3);
      this.floatVal1 = var36;
      float var38 = var1.getYaw();
      this.floatVal2 = var38;
      float var40 = var1.getBodyYaw();
      this.floatVal3 = var40;
      float var42 = var1.getHeadYaw();
      this.floatVal4 = var42;
      float var44 = var1.getPitch();
      this.floatVal5 = var44;
      boolean var46 = var1.isSneaking();
      this.sneaking = var46;
      Helper17 var19 = this;
      AbstractClientPlayerEntity var47 = var1;
      Arm var69 = var1.getMainArm();
      Arm var7 = Arm.RIGHT;
      Hand var77;
      if (var69 == var7) {
         var77 = Hand.MAIN_HAND;
      } else {
         var77 = Hand.OFF_HAND;
      }

      ArmPose var48 = PlayerEntityRenderer.getArmPose(var47, var77);
      var19.rightArmPose = var48;
      Helper17 var20 = this;
      AbstractClientPlayerEntity var49 = var1;
      Arm var71 = var1.getMainArm();
      Arm var78 = Arm.RIGHT;
      Hand var72;
      if (var71 == var78) {
         var72 = Hand.OFF_HAND;
      } else {
         var72 = Hand.MAIN_HAND;
      }

      ArmPose var50 = PlayerEntityRenderer.getArmPose(var49, var72);
      var20.leftArmPose = var50;
      float var52 = var1.handSwingProgress;
      this.handSwingProgress = var52;
      double var54 = var1.getX();
      this.doubleVal = var54;
      double var57 = var1.getY();
      this.doubleVal6 = var57;
      double var60 = var1.getZ();
      this.doubleVal7 = var60;
      float var74 = this.floatVal;
      float var80 = this.floatVal1;
      this.animateModel((T)var1, var74, var80, var3);
      float var76 = this.floatVal;
      float var82 = this.floatVal1;
      float var86 = var1.age + var3;
      float var88 = this.floatVal2;
      float var89 = this.floatVal5;
      this.setAngles((T)var1, var76, var82, var86, var88, var89);
   }

   public AbstractClientPlayerEntity method228() {
      return this.abstractClientPlayerEnti;
   }

   public float method229() {
      return this.floatVal;
   }

   public float method230() {
      return this.floatVal1;
   }

   public float method231() {
      return this.floatVal2;
   }

   public void setValue232(float var1) {
      this.floatVal2 = var1;
   }

   public float method233() {
      return this.floatVal3;
   }

   public float method234() {
      return this.floatVal5;
   }

   public void setValue235(float var1) {
      this.floatVal5 = var1;
   }

   public double method236() {
      return this.doubleVal;
   }

   public double method237() {
      return this.doubleVal6;
   }

   public double method238() {
      return this.doubleVal7;
   }
}
