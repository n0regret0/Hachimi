package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.CameraClipToSpaceEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class PhantomView extends Toggle {
   private static PhantomView phantomViewModule;
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Float> config6;
   Config<Float> config7;
   private double doubleVal;
   private double doubleVal8;
   private double doubleVal9;
   private double doubleVal10;
   private double doubleVal11;
   private double doubleVal12;

   public PhantomView() {
      super("PhantomView", "Clips your third-person camera through blocks (+ Dynamic smooth camera)", COMBATMISCEnum.RENDER);
      Float var54 = 1.0F;
      Float var68 = 3.5F;
      Float var76 = 20.0F;
      NumberConfig var27 = new NumberConfig<>("Distance", "The third-person camera clip distance", var54, var68, var76);
      Config var18 = this.register(var27);
      this.config1 = var18;
      Boolean var58 = false;
      BooleanConfig var28 = new BooleanConfig("Dynamic", "Make your camera move smoothly", var58);
      Config var20 = this.register(var28);
      this.config2 = var20;
      Float var62 = 0.0F;
      Float var72 = 0.81F;
      Float var78 = 1.0F;
      NumberConfig var29 = new NumberConfig<>("Speed", "Motion speed (first-person)", var62, var72, var78, () -> this.config2.getValue());
      Config var22 = this.register(var29);
      this.config6 = var22;
      Float var66 = 0.0F;
      Float var75 = 0.41F;
      Float var80 = 1.0F;
      NumberConfig var30 = new NumberConfig<>("ThirdSpeed", "Motion speed (third-person)", var66, var75, var80, () -> this.config2.getValue());
      Config var24 = this.register(var30);
      this.config7 = var24;
      phantomViewModule = this;
   }

   public static PhantomView getPhantomViewModule1720() {
      return phantomViewModule;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         double var11 = MINECRAFTCLIENT.player.getX();
         this.doubleVal = var11;
         double var15 = MINECRAFTCLIENT.player.getEyeY();
         this.doubleVal8 = var15;
         double var19 = MINECRAFTCLIENT.player.getZ();
         this.doubleVal9 = var19;
         double var22 = this.doubleVal;
         this.doubleVal10 = var22;
         double var25 = this.doubleVal8;
         this.doubleVal11 = var25;
         double var28 = this.doubleVal9;
         this.doubleVal12 = var28;
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (this.config2.getValue()) {
         if (MINECRAFTCLIENT.player != null) {
            double var31 = this.doubleVal;
            this.doubleVal10 = var31;
            double var34 = this.doubleVal8;
            this.doubleVal11 = var34;
            double var37 = this.doubleVal9;
            this.doubleVal12 = var37;
            Float var30;
            if (MINECRAFTCLIENT.options.getPerspective().isFirstPerson()) {
               var30 = this.config6.getValue();
            } else {
               var30 = this.config7.getValue();
            }

            float var6 = var30;
            double var40 = this.doubleVal;
            double var55 = MINECRAFTCLIENT.player.getX();
            double var65 = var6;
            double var42 = method130(var40, var55, var65);
            this.doubleVal = var42;
            double var45 = this.doubleVal8;
            double var59 = MINECRAFTCLIENT.player.getEyeY();
            double var68 = var6;
            double var47 = method130(var45, var59, var68);
            this.doubleVal8 = var47;
            double var50 = this.doubleVal9;
            double var63 = MINECRAFTCLIENT.player.getZ();
            double var71 = var6;
            double var52 = method130(var50, var63, var71);
            this.doubleVal9 = var52;
         }
      }
   }

   @EventListener
   public void onCameraClipToSpaceEvent(CameraClipToSpaceEvent var1) {
      var1.cancel();
      float var8 = this.config1.getValue();
      var1.setValue358(var8);
   }

   public double method1722(float var1) {
      double var5 = this.doubleVal10;
      double var9 = this.doubleVal;
      double var11 = var1;
      return method130(var5, var9, var11);
   }

   public double method1723(float var1) {
      double var5 = this.doubleVal11;
      double var9 = this.doubleVal8;
      double var11 = var1;
      return method130(var5, var9, var11);
   }

   public double method1724(float var1) {
      double var5 = this.doubleVal12;
      double var9 = this.doubleVal9;
      double var11 = var1;
      return method130(var5, var9, var11);
   }

   public boolean isFlag87() {
      boolean var8;
      if (this.isFlag84() && this.config2.getValue()) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public static double method130(double var0, double var2, double var4) {
      if (var4 >= 1.0) {
         return var2;
      }

      if (var4 == 0.0) {
         return var0;
      }

      double var36 = (var2 - var0) * var4;
      return var0 + var36;
   }
}
