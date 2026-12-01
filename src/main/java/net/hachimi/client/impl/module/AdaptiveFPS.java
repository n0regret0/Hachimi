package net.hachimi.client.impl.module;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.KeyboardOnKeyEvent;
import net.hachimi.client.impl.event.MinecraftClient2GetFramerateLimitEvent;
import net.hachimi.client.impl.event.MouseOnUpdateEvent;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;

public class AdaptiveFPS extends Toggle {
   private static AdaptiveFPS adaptiveFPSModule;
   Config<Integer> config1;
   Config<Integer> config2;
   Config<Integer> config6;
   Config<Integer> config7;
   private static final Helper98 HELPER98;

   public static AdaptiveFPS getAdaptiveFPSModule1281() {
      return adaptiveFPSModule;
   }

   public AdaptiveFPS() {
      super("AdaptiveFPS", "Reduces FPS when game is in the background", COMBATMISCEnum.MISC);
      Integer var53 = 5;
      Integer var67 = 30;
      Integer var77 = 120;
      NumberConfig var26 = new NumberConfig<>("Unfocused", "The FPS limit when game is in the background", var53, var67, var77);
      Config var17 = this.register(var26);
      this.config1 = var17;
      Integer var57 = 5;
      Integer var70 = 30;
      Integer var79 = 120;
      NumberConfig var27 = new NumberConfig<>("Idle", "The FPS limit when game is idle (0 is unlimited)", var57, var70, var79);
      Config var19 = this.register(var27);
      this.config2 = var19;
      Integer var61 = 0;
      Integer var73 = 1;
      Integer var81 = 10;
      NumberConfig var28 = new NumberConfig<>("IdleTime", "Idle time (0 is disabled)", var61, var73, var81);
      Config var21 = this.register(var28);
      this.config6 = var21;
      Integer var65 = 0;
      Integer var76 = 274;
      Integer var83 = 1000;
      NumberConfig var29 = new NumberConfig<>("FPS", "The max FPS for game (0 is unlimited)", var65, var76, var83);
      Config var23 = this.register(var29);
      this.config7 = var23;
      adaptiveFPSModule = this;
   }

   @EventListener(priority = 1)
   public void onMouseOnUpdateEvent(MouseOnUpdateEvent var1) {
      if (var1.method138() == 0.0) {
         if (var1.method139() != 0.0) {
            Helper98 var12 = HELPER98;
            var12.execute1919();
         }
      } else {
         Helper98 var13 = HELPER98;
         var13.execute1919();
      }
   }

   @EventListener(priority = 1)
   public void onKeyboardOnKeyEvent(KeyboardOnKeyEvent var1) {
      HELPER98.execute1919();
   }

   @EventListener
   public void onMinecraftClient2GetFramerateLimitEvent(MinecraftClient2GetFramerateLimitEvent var1) {
      if (!MINECRAFTCLIENT.isWindowFocused()) {
         var1.cancel();
         int var49 = this.config1.getValue();
         var1.setValue83(var49);
      } else {
         if (this.config6.getValue() > 0) {
            Helper98 var12 = HELPER98;
            Long var38 = this.config6.getValue().intValue() * 60000L;
            if (var12.method1912(var38)) {
               var1.cancel();
               int var44 = this.config2.getValue();
               var1.setValue83(var44);
               return;
            }

            MinecraftClient2GetFramerateLimitEvent var14 = var1;
            var14.cancel();
            MinecraftClient2GetFramerateLimitEvent var15 = var1;
            short var39 = 260;
            var15.setValue83(var39);
            AdaptiveFPS var16 = this;
            Config var17 = var16.config7;
            Object var18 = var17.getValue();
            Integer var19 = (Integer)var18;
            int var20 = var19;
            if (var20 <= 0) {
               return;
            }
         } else {
            MinecraftClient2GetFramerateLimitEvent var50 = var1;
            var50.cancel();
            MinecraftClient2GetFramerateLimitEvent var51 = var1;
            short var57 = 260;
            var51.setValue83(var57);
            AdaptiveFPS var52 = this;
            Config var53 = var52.config7;
            Object var54 = var53.getValue();
            Integer var55 = (Integer)var54;
            int var56 = var55;
            if (var56 <= 0) {
               return;
            }
         }

         RenderSystem.limitDisplayFPS(this.config7.getValue());
      }
   }

   public int method76() {
      if (!this.isFlag84()) {
         return -1;
      }

      if (!MINECRAFTCLIENT.isWindowFocused()) {
         return this.config1.getValue();
      }

      label36: {
         if (this.config6.getValue() > 0) {
            Helper98 var14 = HELPER98;
            Long var48 = this.config6.getValue().intValue() * 60000L;
            if (var14.method1912(var48)) {
               return this.config2.getValue();
            }

            AdaptiveFPS var21 = this;
            Config var22 = var21.config7;
            Object var23 = var22.getValue();
            Integer var24 = (Integer)var23;
            int var25 = var24;
            if (var25 <= 0) {
               break label36;
            }
         } else {
            AdaptiveFPS var49 = this;
            Config var50 = var49.config7;
            Object var51 = var50.getValue();
            Integer var52 = (Integer)var51;
            int var53 = var52;
            if (var53 <= 0) {
               break label36;
            }
         }

         Integer var34 = this.config7.getValue();
         return var34;
      }

      Integer var54 = MINECRAFTCLIENT.options.getMaxFps().getValue();
      return var54;
   }

   static {
      Helper98 var0 = new Helper98();
      HELPER98 = var0;
   }
}
