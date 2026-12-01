package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;

public class Glint extends Toggle {
   private static Glint glintModule;
   public final Config<Color> config1;
   public final Config<Float> config2;
   public final Config<Float> config6;
   public final Config<Double> config7;
   public final Config<Boolean> config8;
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/enchanted_glint_entity.png");
   private static final Identifier IDENTIFIER9 = Identifier.of("hachimiclient", "textures/enchanted_glint_item.png");

   public Glint() {
      super("Glint", "Customise the enchantment glint color, texture, strength and speed", COMBATMISCEnum.RENDER);
      Color var64 = new Color(0, 0, 0, 255);
      ColorConfig var32 = new ColorConfig("Color", "Enchantment glint color", var64, true, true);
      Config var21 = this.register(var32);
      this.config1 = var21;
      Float var68 = 0.0F;
      Float var85 = 0.75F;
      Float var96 = 5.0F;
      NumberConfig var33 = new NumberConfig<>("Strength", "Glint strength for items", var68, var85, var96);
      Config var23 = this.register(var33);
      this.config2 = var23;
      Float var72 = 0.0F;
      Float var88 = 0.75F;
      Float var98 = 5.0F;
      NumberConfig var34 = new NumberConfig<>("EntityStrength", "Glint strength for entities", var72, var88, var98);
      Config var25 = this.register(var34);
      this.config6 = var25;
      Double var77 = 0.0;
      Double var92 = 0.75;
      Double var101 = 5.0;
      NumberConfig var35 = new NumberConfig<>("Speed", "Glint animation speed multiplier", var77, var92, var101);
      Config var27 = this.register(var35);
      this.config7 = var27;
      Boolean var81 = true;
      BooleanConfig var36 = new BooleanConfig("Override", "Use custom glint texture instead of vanilla", var81);
      Config var29 = this.register(var36);
      this.config8 = var29;
      glintModule = this;
   }

   public static Glint getGlintModule1651() {
      return glintModule;
   }

   public static void setValue416(boolean var0) {
      if (glintModule != null) {
         if (glintModule.isFlag84()) {
            MinecraftClient var6 = MinecraftClient.getInstance();
            if (var6 != null) {
               if (var6.getTextureManager() != null) {
                  if (glintModule.config8.getValue()) {
                     Identifier var21;
                     if (var0) {
                        var21 = IDENTIFIER;
                     } else {
                        var21 = IDENTIFIER9;
                     }

                     Identifier var7 = var21;
                     TextureManager var23 = var6.getTextureManager();
                     Identifier var2 = var7;
                     AbstractTexture var8 = var23.getTexture(var2);
                     if (var8 != null) {
                        var8.setFilter(true, false);
                     }

                     Identifier var47 = var7;
                     RenderSystem.setShaderTexture(0, var47);
                  }

                  Color var62 = glintModule.config1.getValue();
                  float var35 = var62.getRed() / 255.0F;
                  float var52 = var62.getGreen() / 255.0F;
                  float var57 = var62.getBlue() / 255.0F;
                  float var61 = var62.getAlpha() / 255.0F;
                  RenderSystem.setShaderColor(var35, var52, var57, var61);
                  Float var45;
                  if (var0) {
                     var45 = glintModule.config6.getValue();
                  } else {
                     var45 = glintModule.config2.getValue();
                  }

                  RenderSystem.setShaderGlintAlpha(var45);
               }
            }
         }
      }
   }

   public static void execute59() {
      if (glintModule != null) {
         if (glintModule.isFlag84()) {
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.setShaderGlintAlpha(1.0F);
         }
      }
   }

   public static double method138() {
      if (glintModule != null) {
         return !glintModule.isFlag84() ? 1.0 : glintModule.config7.getValue();
      } else {
         return 1.0;
      }
   }

   public static boolean isFlag87() {
      boolean var3;
      if (glintModule != null) {
         if (glintModule.isFlag84()) {
            var3 = true;
         } else {
            var3 = false;
         }
      } else {
         var3 = false;
      }

      return var3;
   }

   public int method76() {
      return this.config1.getValue().getRGB();
   }

   public boolean isFlag415() {
      return this.isFlag84();
   }

   public boolean isFlag764() {
      return false;
   }
}
