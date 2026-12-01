package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;

public class AutoLogin extends Toggle {
   private static AutoLogin autoLoginModule;
   private final Helper98 helper98;
   private boolean flag;
   Config<String> config1;
   Config<String> config2;
   Config<Float> config6;
   Config<Boolean> config7;

   public AutoLogin() {
      super("AutoLogin", "", COMBATMISCEnum.MISC);
      Helper98 var18 = new Helper98();
      this.helper98 = var18;
      this.flag = false;
      StringConfig var29 = new StringConfig("Password", "login password", "");
      Config var21 = this.register(var29);
      this.config1 = var21;
      StringConfig var30 = new StringConfig("Command", "login command", "/l");
      Config var23 = this.register(var30);
      this.config2 = var23;
      Float var61 = 0.0F;
      Float var70 = 0.5F;
      Float var73 = 5.0F;
      NumberConfig var31 = new NumberConfig<>("Delay", "login delay", var61, var70, var73);
      Config var25 = this.register(var31);
      this.config6 = var25;
      Boolean var65 = true;
      BooleanConfig var32 = new BooleanConfig("Notify", "login success send message", var65);
      Config var27 = this.register(var32);
      this.config7 = var27;
      autoLoginModule = this;
   }

   public static AutoLogin getAutoLoginModule1291() {
      return autoLoginModule;
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      if (this.isFlag84()) {
         String var5 = this.config1.getValue();
         if (var5 != null) {
            if (!var5.isEmpty()) {
               this.flag = true;
               this.helper98.execute1919();
               return;
            }

            AutoLogin var17 = this;
            Config var18 = var17.config7;
            Object var19 = var18.getValue();
            Boolean var20 = (Boolean)var19;
            boolean var21 = var20;
            if (!var21) {
               return;
            }
         } else {
            AutoLogin var22 = this;
            Config var23 = var22.config7;
            Object var24 = var23.getValue();
            Boolean var25 = (Boolean)var24;
            boolean var26 = var25;
            if (!var26) {
               return;
            }
         }

         HachimiHelper2.setValue55("No password provided");
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var7 == var3 && this.flag) {
         Helper98 var11 = this.helper98;
         Long var44 = (long)(this.config6.getValue() * 1000.0F);
         if (var11.method1912(var44)) {
            String var5 = this.config2.getValue();
            String var6 = this.config1.getValue();
            if (var5 != null) {
               if (var5.isEmpty()) {
                  String var25 = "/l";
                  var5 = var25;
               }
            } else {
               String var47 = "/l";
               var5 = var47;
            }

            String var26 = var5;
            String var46 = var6;
            HachimiHelper2.setValue913(var26 + " " + var46);
            if (this.config7.getValue()) {
               HachimiHelper2.setValue55("Login command sent");
            }

            this.flag = false;
         }
      }
   }
}
