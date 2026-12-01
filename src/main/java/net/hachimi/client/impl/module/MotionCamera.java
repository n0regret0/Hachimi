package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.CameraUpdatePositionEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.EntityPose;

public class MotionCamera extends Toggle {
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Float> config6;
   private double doubleVal;
   private double doubleVal7;
   private double doubleVal8;
   private double doubleVal9;
   private double doubleVal10;
   private double doubleVal11;
   private boolean flag;

   public MotionCamera() {
      super("MotionCamera", "Camera smoothly lags behind player movement", COMBATMISCEnum.RENDER);
      Boolean var46 = true;
      BooleanConfig var25 = new BooleanConfig("NoFirstPerson", "Disables the effect in first person view", var46);
      Config var17 = this.register(var25);
      this.config1 = var17;
      Float var50 = 0.0F;
      Float var57 = 0.3F;
      Float var61 = 1.0F;
      NumberConfig var26 = new NumberConfig<>("Speed", "How fast the camera follows the player (0 = no lag, 1 = instant)", var50, var57, var61);
      Config var19 = this.register(var26);
      this.config2 = var19;
      Float var54 = 0.0F;
      Float var60 = 0.6F;
      Float var63 = 1.0F;
      NumberConfig var27 = new NumberConfig<>("FirstPersonSpeed", "Speed when in first person", var54, var60, var63, () -> {
         boolean var6;
         if (!this.config1.getValue()) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var21 = this.register(var27);
      this.config6 = var21;
      this.flag = false;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         double var14 = MINECRAFTCLIENT.player.getX();
         this.doubleVal = var14;
         double var18 = MINECRAFTCLIENT.player.getY();
         ClientPlayerEntity var36 = MINECRAFTCLIENT.player;
         EntityPose var41 = MINECRAFTCLIENT.player.getPose();
         double var38 = var36.getEyeHeight(var41);
         double var20 = var18 + var38;
         this.doubleVal7 = var20;
         double var24 = MINECRAFTCLIENT.player.getZ();
         this.doubleVal8 = var24;
         double var27 = this.doubleVal;
         this.doubleVal9 = var27;
         double var30 = this.doubleVal7;
         this.doubleVal10 = var30;
         double var33 = this.doubleVal8;
         this.doubleVal11 = var33;
         this.flag = true;
      }
   }

   @Override
   public void onDisable() {
      this.flag = false;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         double var56 = this.doubleVal;
         this.doubleVal9 = var56;
         double var59 = this.doubleVal7;
         this.doubleVal10 = var59;
         double var62 = this.doubleVal8;
         this.doubleVal11 = var62;
         Perspective var23 = MINECRAFTCLIENT.options.getPerspective();
         Perspective var64 = Perspective.FIRST_PERSON;
         boolean var55;
         if (var23 == var64) {
            var55 = true;
         } else {
            var55 = false;
         }

         Float var54;
         if (var55) {
            if (!this.config1.getValue()) {
               var54 = this.config6.getValue();
            } else {
               MotionCamera var51 = this;
               Config var52 = var51.config2;
               Object var53 = var52.getValue();
               var54 = (Float)var53;
            }
         } else {
            MotionCamera var101 = this;
            Config var102 = var101.config2;
            Object var103 = var102.getValue();
            var54 = (Float)var103;
         }

         float var10 = var54;
         double var11 = MINECRAFTCLIENT.player.getX();
         double var40 = MINECRAFTCLIENT.player.getY();
         ClientPlayerEntity var74 = MINECRAFTCLIENT.player;
         EntityPose var88 = MINECRAFTCLIENT.player.getPose();
         double var76 = var74.getEyeHeight(var88);
         double var13 = var40 + var76;
         double var15 = MINECRAFTCLIENT.player.getZ();
         double var79 = this.doubleVal;
         double var6 = var11;
         double var93 = var10;
         double var66 = this.method130(var79, var6, var93);
         this.doubleVal = var66;
         double var82 = this.doubleVal7;
         double var89 = var13;
         double var96 = var10;
         double var69 = this.method130(var82, var89, var96);
         this.doubleVal7 = var69;
         double var85 = this.doubleVal8;
         double var91 = var15;
         double var99 = var10;
         double var72 = this.method130(var85, var91, var99);
         this.doubleVal8 = var72;
      }
   }

   @EventListener
   public void onCameraUpdatePositionEvent(CameraUpdatePositionEvent var1) {
      if (this.flag) {
         if (this.config1.getValue()) {
            Perspective var16 = MINECRAFTCLIENT.options.getPerspective();
            Perspective var3 = Perspective.FIRST_PERSON;
            if (var16 != var3) {
               CameraUpdatePositionEvent var53 = var1;
               float var54 = var53.method137();
               float var52 = var54;
               CameraUpdatePositionEvent var55 = var1;
               MotionCamera var58 = this;
               MotionCamera var49 = this;
               double var64 = var49.doubleVal9;
               MotionCamera var50 = this;
               double var69 = var50.doubleVal;
               float var51 = var52;
               double var59 = var58.method1669(var64, var69, var51);
               var55.setValue359(var59);
               CameraUpdatePositionEvent var56 = var1;
               MotionCamera var60 = this;
               MotionCamera var65 = this;
               double var66 = var65.doubleVal10;
               MotionCamera var70 = this;
               double var71 = var70.doubleVal7;
               float var74 = var52;
               double var61 = var60.method1669(var66, var71, var74);
               var56.setValue360(var61);
               CameraUpdatePositionEvent var57 = var1;
               MotionCamera var62 = this;
               MotionCamera var67 = this;
               double var68 = var67.doubleVal11;
               MotionCamera var72 = this;
               double var73 = var72.doubleVal8;
               float var75 = var52;
               double var63 = var62.method1669(var68, var73, var75);
               var57.setValue361(var63);
            }
         } else {
            CameraUpdatePositionEvent var17 = var1;
            float var18 = var17.method137();
            float var7 = var18;
            CameraUpdatePositionEvent var19 = var1;
            MotionCamera var22 = this;
            MotionCamera var4 = this;
            double var31 = var4.doubleVal9;
            MotionCamera var5 = this;
            double var39 = var5.doubleVal;
            float var6 = var7;
            double var23 = var22.method1669(var31, var39, var6);
            var19.setValue359(var23);
            CameraUpdatePositionEvent var20 = var1;
            MotionCamera var25 = this;
            MotionCamera var33 = this;
            double var34 = var33.doubleVal10;
            MotionCamera var41 = this;
            double var42 = var41.doubleVal7;
            float var47 = var7;
            double var26 = var25.method1669(var34, var42, var47);
            var20.setValue360(var26);
            CameraUpdatePositionEvent var21 = var1;
            MotionCamera var28 = this;
            MotionCamera var36 = this;
            double var37 = var36.doubleVal11;
            MotionCamera var44 = this;
            double var45 = var44.doubleVal8;
            float var48 = var7;
            double var29 = var28.method1669(var37, var45, var48);
            var21.setValue361(var29);
         }
      }
   }

   private double method130(double var1, double var3, double var5) {
      if (var5 >= 1.0) {
         return var3;
      }

      if (var5 <= 0.0) {
         return var1;
      }

      double var13 = var3 - var1;
      if (Math.abs(var13) <= 0.001) {
         return var3;
      }

      double var46 = var13 * var5;
      return var1 + var46;
   }

   private double method1669(double var1, double var3, float var5) {
      double var14 = var3 - var1;
      double var19 = var5;
      double var16 = var14 * var19;
      return var1 + var16;
   }
}
