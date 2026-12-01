package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.InGameHudSelectedSlotXEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public class BetterHotbar extends Toggle {
   private static BetterHotbar betterHotbarModule;
   Config<Boolean> config1;
   Config<Integer> config2;
   Config<LINEARSINEINEnum> config6;
   private double doubleVal;
   private double doubleVal7;
   private long longVal;
   private long longVal8;

   public BetterHotbar() {
      super("BetterHotbar", "Smooth animation when switching hotbar slots (OpenHachimi port)", COMBATMISCEnum.RENDER);
      Boolean var57 = true;
      BooleanConfig var36 = new BooleanConfig("Animation", "Animate the hotbar slot highlight", var57);
      Config var21 = this.register(var36);
      this.config1 = var21;
      Integer var61 = 0;
      Integer var67 = 300;
      Integer var70 = 600;
      NumberConfig var37 = new NumberConfig<>("Length", "Duration of the slide animation in ms", var61, var67, var70, () -> this.config1.getValue());
      Config var23 = this.register(var37);
      this.config2 = var23;
      LINEARSINEINEnum var64 = LINEARSINEINEnum.CUBIC_OUT;
      LINEARSINEINEnum[] var69 = LINEARSINEINEnum.values();
      EnumConfig var38 = new EnumConfig<>("Easing", "Animation easing function", var64, var69, () -> this.config1.getValue());
      Config var25 = this.register(var38);
      this.config6 = var25;
      this.doubleVal = 5.0E-324;
      this.doubleVal7 = 5.0E-324;
      this.longVal = 0L;
      this.longVal8 = 0L;
      betterHotbarModule = this;
   }

   public static BetterHotbar getBetterHotbarModule1626() {
      return betterHotbarModule;
   }

   @Override
   public void execute54() {
      this.doubleVal = 5.0E-324;
      this.doubleVal7 = 5.0E-324;
   }

   @EventListener
   public void onInGameHudSelectedSlotXEvent(InGameHudSelectedSlotXEvent var1) {
      if (this.config1.getValue()) {
         int var9 = var1.method398();
         if (this.doubleVal == 5.0E-324) {
            double var39 = var9;
            this.doubleVal = var39;
            double var42 = var9;
            this.doubleVal7 = var42;
         }

         double var25 = var9;
         double var65 = this.doubleVal7;
         if (var25 != var65) {
            double var45 = this.method138();
            this.doubleVal = var45;
            double var48 = var9;
            this.doubleVal7 = var48;
            long var50 = System.currentTimeMillis();
            this.longVal = var50;
            long var57 = this.config2.getValue().intValue();
            this.longVal8 = var57;
         }

         double var10 = this.method138();
         var1.cancel();
         int var61 = (int)var10;
         var1.setValue83(var61);
         DrawContext var38 = var1.getDrawContext386();
         Identifier var63 = var1.getIdentifier75();
         int var69 = (int)var10;
         int var70 = var1.method77();
         int var71 = var1.method396();
         int var72 = var1.method397();
         var38.drawGuiTexture(var63, var69, var70, var71, var72);
      }
   }

   private double method138() {
      if (this.doubleVal == 5.0E-324) {
         return this.doubleVal7;
      }

      if (this.longVal8 <= 0L) {
         return this.doubleVal7;
      }

      long var26 = System.currentTimeMillis();
      long var48 = this.longVal;
      double var52 = var26 - var48;
      double var65 = this.longVal8;
      double var54 = var52 / var65;
      double var9 = Math.min(1.0, var54);
      LINEARSINEINEnum var37 = this.config6.getValue();
      double var2 = var9;
      double var11 = var37.ease(var2);
      double var41 = this.doubleVal;
      double var57 = this.doubleVal7;
      double var68 = this.doubleVal;
      double var59 = var57 - var68;
      double var70 = var11;
      double var61 = var59 * var70;
      return var41 + var61;
   }
}
