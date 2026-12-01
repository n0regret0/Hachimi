package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ImageShaderEnum;
import net.hachimi.client.api.module.Concurrent;
import net.hachimi.client.impl.event.TextVisitFactoryVisitFormatted1Event;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.util.math.MathHelper;

public class Settings extends Concurrent {
   private static Settings settingsModule;
   public final Config<Color> config;
   public final Config<Color> config1;
   public final Config<Boolean> config2;
   public final Config<ImageShaderEnum> config3;

   public Settings() {
      super("Settings", "Client settings", COMBATMISCEnum.CLIENT);
      Color var54 = new Color(181, 156, 255);
      ColorConfig var28 = new ColorConfig("Theme", "The primary client color", var54, false, false);
      Config var19 = this.register(var28);
      this.config = var19;
      Color var57 = Color.WHITE;
      ColorConfig var29 = new ColorConfig("Gradient", "The color of the rainbow gradient", var57, false, false);
      Config var21 = this.register(var29);
      this.config1 = var21;
      Boolean var61 = true;
      BooleanConfig var30 = new BooleanConfig("ToggleSound", "Play audio when toggle module", var61);
      Config var23 = this.register(var30);
      this.config2 = var23;
      ImageShaderEnum var64 = ImageShaderEnum.Shader;
      ImageShaderEnum[] var70 = ImageShaderEnum.values();
      EnumConfig var31 = new EnumConfig<>("GameContext", "Replace game menu background", var64, var70);
      Config var25 = this.register(var31);
      this.config3 = var25;
      settingsModule = this;
   }

   public static Settings getSettingsModule836() {
      return settingsModule;
   }

   public boolean isFlag86() {
      Object var4 = this.config3.getValue();
      ImageShaderEnum var2 = ImageShaderEnum.Shader;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag87() {
      Object var4 = this.config3.getValue();
      ImageShaderEnum var2 = ImageShaderEnum.VANILLA;
      boolean var5;
      if (var4 != var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   @EventListener
   public void onTextVisitFactoryVisitFormatted1Event(TextVisitFactoryVisitFormatted1Event var1) {
      int var5 = this.getInteger841();
      var1.setValue83(var5);
   }

   public boolean isFlag415() {
      return this.config2.getValue();
   }

   public Color getColor368() {
      return this.config.getValue();
   }

   public Color getColor838() {
      return this.config1.getValue();
   }

   public Color method839(float var1) {
      ColorConfig var9 = (ColorConfig)this.config;
      float var15 = var9.getRed() / 255.0F;
      float var19 = var9.getGreen() / 255.0F;
      float var23 = var9.getBlue() / 255.0F;
      float var25 = MathHelper.clamp(var1, 0.0F, 1.0F);
      return new Color(var15, var19, var23, var25);
   }

   public Color method840(int var1) {
      ColorConfig var9 = (ColorConfig)this.config;
      int var13 = var9.getRed();
      int var14 = var9.getGreen();
      int var15 = var9.getBlue();
      int var16 = MathHelper.clamp(var1, 0, 255);
      return new Color(var13, var14, var15, var16);
   }

   public Integer getInteger841() {
      return this.getColor368().getRGB();
   }

   public int method626(int var1) {
      return this.method840(var1).getRGB();
   }

   public Integer getInteger842() {
      return this.getColor838().getRGB();
   }
}
