package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DISABLENORMALEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.HachimiclientHelper2;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;

public class Font extends Toggle {
   private static Font fontModule;
   public final Config<DISABLENORMALEnum> config1;
   public final Config<Boolean> config2;
   public final Config<Boolean> config6;
   public final Config<Integer> config7;
   public final Config<Float> config8;
   public final Config<Float> config9;
   public final Config<Float> config10;

   public Font() {
      super("Font", "Changes the client text to custom font rendering", COMBATMISCEnum.CLIENT);
      DISABLENORMALEnum var79 = DISABLENORMALEnum.NORMAL;
      DISABLENORMALEnum[] var104 = DISABLENORMALEnum.values();
      EnumConfig var35 = new EnumConfig<>("Shadow", "Shadow mode", var79, var104);
      Config var20 = this.register(var35);
      this.config1 = var20;
      Boolean var83 = true;
      BooleanConfig var36 = new BooleanConfig("AntiAlias", "Applies antialiasing to font", var83);
      Config var22 = this.register(var36);
      this.config2 = var22;
      Boolean var87 = false;
      BooleanConfig var37 = new BooleanConfig("FractionalMetrics", "Applies fractional metrics to font", var87);
      Config var24 = this.register(var37);
      this.config6 = var24;
      Integer var91 = 5;
      Integer var109 = 9;
      Integer var119 = 12;
      NumberConfig var38 = new NumberConfig<>("Size", "The font size", var91, var109, var119);
      Config var26 = this.register(var38);
      this.config7 = var26;
      Float var95 = 0.1F;
      Float var112 = 1.0F;
      Float var121 = 1.5F;
      NumberConfig var39 = new NumberConfig<>("VanillaShadow", "The vanilla shadow offset", var95, var112, var121);
      Config var28 = this.register(var39);
      this.config8 = var28;
      Float var99 = 0.1F;
      Float var115 = 0.8F;
      Float var123 = 1.5F;
      NumberConfig var40 = new NumberConfig<>("ShadowOffset", "The font shadow offset", var99, var115, var123);
      Config var30 = this.register(var40);
      this.config9 = var30;
      Float var103 = 0.0F;
      Float var118 = 0.25F;
      Float var125 = 0.7F;
      NumberConfig var41 = new NumberConfig<>("ShadowBrightness", "The font shadow brightness", var103, var118, var125);
      Config var32 = this.register(var41);
      this.config10 = var32;
      fontModule = this;
   }

   public static Font getFontModule796() {
      return fontModule;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         float var5 = HachimiclientHelper2.floatVal;
         float var18 = this.config7.getValue().intValue();
         if (var5 != var18) {
            HachimiclientHelper2.setValue1792(this.config7.getValue().intValue());
         }
      }
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      if (HachimiclientHelper2.isFlag1793()) {
         StageEvent.EventStage var5 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var5 == var3) {
            Config var7 = var1.getConfig97();
            Config var11 = this.config2;
            if (var7 != var11) {
               Config var9 = var1.getConfig97();
               Config var13 = this.config6;
               if (var9 == var13) {
                  HachimiclientHelper2.execute1791();
               }
            } else {
               HachimiclientHelper2.execute1791();
            }
         }
      }
   }

   public DISABLENORMALEnum getDISABLENORMALEnum797() {
      return this.config1.getValue();
   }

   public boolean isFlag87() {
      return this.config2.getValue();
   }

   public boolean isFlag415() {
      return this.config6.getValue();
   }

   public float method137() {
      return this.config8.getValue();
   }

   public float method363() {
      return this.config9.getValue();
   }

   public float method366() {
      return this.config10.getValue();
   }
}
