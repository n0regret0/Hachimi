package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.KeyboardOnKeyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;

public class Zoom extends Toggle {
   Config<Integer> config1;
   Config<Boolean> config2;
   Config<ToJsonHelper> config6;
   private boolean flag;
   private boolean flag7;
   private boolean flag8;
   private int intVal;
   private static final String a = "-zoomkey";

   public Zoom() {
      super("Zoom", "Zooms in the camera perspective", COMBATMISCEnum.RENDER);
      Integer var49 = 10;
      Integer var58 = 30;
      Integer var61 = 50;
      NumberConfig var28 = new NumberConfig<>("Zoom", "The zoom value", var49, var58, var61);
      Config var19 = this.register(var28);
      this.config1 = var19;
      Boolean var53 = true;
      BooleanConfig var29 = new BooleanConfig("SmoothCamera", "Adds motion reduction to the camera", var53);
      Config var21 = this.register(var29);
      this.config2 = var21;
      String var64 = this.getId() + a;
      ToJsonHelper var56 = new ToJsonHelper(var64, 67, () -> {});
      MacroConfig var30 = new MacroConfig("ZoomKey", "The zoom key bind", var56);
      Config var23 = this.register(var30);
      this.config6 = var23;
      this.flag7 = true;
      this.intVal = 100;
   }

   @EventListener
   public void onKeyboardOnKeyEvent(KeyboardOnKeyEvent var1) {
      if (var1.method77() != 2) {
         int var7 = var1.method76();
         int var13 = this.config6.getValue().method76();
         if (var7 == var13) {
            Zoom var8 = this;
            boolean var16;
            if (var1.method77() == 1) {
               var16 = true;
            } else {
               var16 = false;
            }

            var8.flag8 = var16;
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3 && MINECRAFTCLIENT.currentScreen == null) {
         if (this.flag8) {
            if (this.flag7) {
               int var44 = MINECRAFTCLIENT.options.getFov().getValue();
               this.intVal = var44;
               this.flag7 = false;
            }

            GameOptions var25 = MINECRAFTCLIENT.options;
            boolean var50 = this.config2.getValue();
            var25.smoothCameraEnabled = var50;
            MINECRAFTCLIENT.options.hudHidden = true;
            SimpleOption var30 = MINECRAFTCLIENT.options.getFov();
            Integer var55 = this.config1.getValue();
            var30.setValue(var55);
            this.flag = true;
         } else if (this.flag) {
            MINECRAFTCLIENT.options.smoothCameraEnabled = false;
            MINECRAFTCLIENT.options.hudHidden = false;
            SimpleOption var17 = MINECRAFTCLIENT.options.getFov();
            Integer var36 = this.intVal;
            var17.setValue(var36);
            this.flag = false;
            this.flag7 = true;
         }
      }
   }
}
