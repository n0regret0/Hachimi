package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ClearRainEnum;
import net.hachimi.client.api.enums.SolidColorGradientFadeEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.init.Managers;

public class Skybox extends Toggle {
   private static Skybox skyboxModule;
   public Config<ClearRainEnum> config1;
   public Config<Boolean> config2;
   public Config<Integer> config6;
   public Config<Boolean> config7;
   public Config<Color> config8;
   public Config<Boolean> config9;
   public Config<Color> config10;
   public Config<Boolean> config11;
   public Config<Float> config12;
   public Config<Float> config13;
   public Config<Color> config14;
   public Config<SolidColorGradientFadeEnum> config15;
   public Config<Float> config16;
   public Config<Color> config17;
   public Config<Color> config18;
   public Config<Float> config19;
   public Config<Float> config20;
   public Config<Float> z;
   public Config<Float> y;
   public Config<Boolean> x;
   public Config<Boolean> w;

   public Skybox() {
      super("Skybox", "Render custom post-process shader skybox", COMBATMISCEnum.RENDER);
      ClearRainEnum var208 = ClearRainEnum.Clear;
      ClearRainEnum[] var283 = ClearRainEnum.values();
      EnumConfig var80 = new EnumConfig<>("Weather", "The world weather", var208, var283);
      Config var37 = this.register(var80);
      this.config1 = var37;
      Boolean var212 = false;
      BooleanConfig var81 = new BooleanConfig("WorldTime", "Custom the world time", var212);
      Config var39 = this.register(var81);
      this.config2 = var39;
      Integer var216 = 0;
      Integer var287 = 6000;
      Integer var328 = 24000;
      NumberConfig var82 = new NumberConfig<>("Time", "The world time of day", var216, var287, var328, () -> this.config2.getValue());
      Config var41 = this.register(var82);
      this.config6 = var41;
      Boolean var220 = true;
      BooleanConfig var83 = new BooleanConfig("Sky", "Changes the world skybox color", var220);
      Config var43 = this.register(var83);
      this.config7 = var43;
      Color var223 = new Color(255, 0, 0);
      ColorConfig var84 = new ColorConfig("SkyColor", "The color for the world skybox", var223, false, true, () -> this.config7.getValue());
      Config var45 = this.register(var84);
      this.config8 = var45;
      Boolean var227 = false;
      BooleanConfig var85 = new BooleanConfig("Cloud", "Changes the world cloud color", var227);
      Config var47 = this.register(var85);
      this.config9 = var47;
      Color var230 = new Color(255, 0, 0);
      ColorConfig var86 = new ColorConfig("CloudColor", "The color for the world clouds", var230, false, true, () -> this.config9.getValue());
      Config var49 = this.register(var86);
      this.config10 = var49;
      Boolean var234 = false;
      BooleanConfig var87 = new BooleanConfig("Fog", "Changes the world fog color", var234);
      Config var51 = this.register(var87);
      this.config11 = var51;
      Float var238 = 0.0F;
      Float var297 = 0.0F;
      Float var334 = 256.0F;
      NumberConfig var88 = new NumberConfig<>("FogStart", "The fog start distance", var238, var297, var334, () -> this.config11.getValue());
      Config var53 = this.register(var88);
      this.config12 = var53;
      Float var242 = 10.0F;
      Float var300 = 64.0F;
      Float var336 = 256.0F;
      NumberConfig var89 = new NumberConfig<>("FogEnd", "The fog end distance", var242, var300, var336, () -> this.config11.getValue());
      Config var55 = this.register(var89);
      this.config13 = var55;
      Color var245 = new Color(255, 0, 0);
      ColorConfig var90 = new ColorConfig("FogColor", "The color for the world fog", var245, true, true, () -> this.config11.getValue());
      Config var57 = this.register(var90);
      this.config14 = var57;
      SolidColorGradientFadeEnum var248 = SolidColorGradientFadeEnum.CosmicHorizon;
      SolidColorGradientFadeEnum[] var304 = SolidColorGradientFadeEnum.values();
      EnumConfig var91 = new EnumConfig<>("Mode", "The shader style to use for the skybox", var248, var304);
      Config var59 = this.register(var91);
      this.config15 = var59;
      Float var252 = 0.0F;
      Float var307 = 4.0F;
      Float var340 = 20.0F;
      NumberConfig var92 = new NumberConfig<>("Speed", "Animation speed for the skybox shader", var252, var307, var340, () -> {
         Object var4 = this.config15.getValue();
         SolidColorGradientFadeEnum var2 = SolidColorGradientFadeEnum.SolidColor;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var61 = this.register(var92);
      this.config16 = var61;
      Color var255 = new Color(255, 255, 255, 255);
      ColorConfig var93 = new ColorConfig("Color", "Primary color for the skybox shader", var255, true, false);
      Config var63 = this.register(var93);
      this.config17 = var63;
      Color var258 = new Color(255, 255, 255, 255);
      ColorConfig var94 = new ColorConfig("SecondColor", "Secondary color for GradientFade and MonolithFlow modes", var258, true, false, () -> {
         Object var4 = this.config15.getValue();
         SolidColorGradientFadeEnum var2 = SolidColorGradientFadeEnum.GradientFade;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config15.getValue();
            SolidColorGradientFadeEnum var10 = SolidColorGradientFadeEnum.MonolithFlow;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var65 = this.register(var94);
      this.config18 = var65;
      Float var262 = 0.0F;
      Float var314 = 0.5F;
      Float var346 = 4.0F;
      NumberConfig var95 = new NumberConfig<>("Step", "Gradient step factor", var262, var314, var346, () -> {
         Object var4 = this.config15.getValue();
         SolidColorGradientFadeEnum var2 = SolidColorGradientFadeEnum.GradientFade;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var67 = this.register(var95);
      this.config19 = var67;
      Float var266 = 0.25F;
      Float var317 = 0.75F;
      Float var348 = 1.0F;
      NumberConfig var96 = new NumberConfig<>("ResolutionScale", "Downscale factor for the sky framebuffer to boost FPS", var266, var317, var348, () -> {
         Object var4 = this.config15.getValue();
         SolidColorGradientFadeEnum var2 = SolidColorGradientFadeEnum.SolidColor;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var69 = this.register(var96);
      this.config20 = var69;
      Float var270 = 0.1F;
      Float var320 = 1.0F;
      Float var350 = 3.0F;
      NumberConfig var97 = new NumberConfig<>("ShaderScale", "Pattern scale for MonolithFlow and SwirlBloom", var270, var320, var350, () -> {
         Object var4 = this.config15.getValue();
         SolidColorGradientFadeEnum var2 = SolidColorGradientFadeEnum.MonolithFlow;
         boolean var8;
         if (var4 != var2) {
            Object var7 = this.config15.getValue();
            SolidColorGradientFadeEnum var10 = SolidColorGradientFadeEnum.SwirlBloom;
            if (var7 == var10) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = true;
         }

         return var8;
      });
      Config var71 = this.register(var97);
      this.z = var71;
      Float var274 = 0.001F;
      Float var323 = 0.005F;
      Float var352 = 0.03F;
      NumberConfig var98 = new NumberConfig<>("ShaderIntensity", "Intensity for MonolithFlow", var274, var323, var352, () -> {
         Object var4 = this.config15.getValue();
         SolidColorGradientFadeEnum var2 = SolidColorGradientFadeEnum.MonolithFlow;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var73 = this.register(var98);
      this.y = var73;
      Boolean var278 = false;
      BooleanConfig var99 = new BooleanConfig("DeferredSky", "Render CustomSky star/shader after terrain", var278);
      Config var75 = this.register(var99);
      this.x = var75;
      Boolean var282 = false;
      BooleanConfig var100 = new BooleanConfig("MouseFollow", "Follow mouse cursor in MonolithFlow mode", var282, () -> {
         Object var4 = this.config15.getValue();
         SolidColorGradientFadeEnum var2 = SolidColorGradientFadeEnum.MonolithFlow;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var77 = this.register(var100);
      this.w = var77;
      skyboxModule = this;
   }

   public static Skybox getSkyboxModule1775() {
      return skyboxModule;
   }

   @Override
   public String getModuleData() {
      return this.config15.getValue().name();
   }

   @Override
   public void execute54() {
      if (Managers.shaderTargetManager != null) {
         Managers.shaderTargetManager.execute52();
      }
   }

   @Override
   public void onDisable() {
      if (Managers.shaderTargetManager != null) {
         Managers.shaderTargetManager.execute52();
      }
   }

   public SolidColorGradientFadeEnum method1776() {
      return this.config15.getValue();
   }

   public float method137() {
      return this.config16.getValue();
   }

   public Color getColor368() {
      return this.config17.getValue();
   }

   public Color getColor838() {
      return this.config18.getValue();
   }

   public float method363() {
      return this.config19.getValue();
   }

   public float method366() {
      return this.config20.getValue();
   }

   public float method429() {
      return this.z.getValue();
   }

   public float method687() {
      return this.y.getValue();
   }

   public boolean isFlag87() {
      return this.w.getValue();
   }
}
