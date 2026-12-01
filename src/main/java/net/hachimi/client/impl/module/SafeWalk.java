package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.PlayerEntityClipAtLedgeEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent2;
import net.hachimi.client.util.Helper138;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Box;

public class SafeWalk extends Toggle {
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Boolean> config6;

   public SafeWalk() {
      super("SafeWalk", "Prevents you from walking off ledges", COMBATMISCEnum.MOVEMENT);
      Boolean var43 = false;
      BooleanConfig var22 = new BooleanConfig("Legit", "Legit safe walk", var43);
      Config var15 = this.register(var22);
      this.config1 = var15;
      Float var47 = 0.0F;
      Float var54 = 0.3F;
      Float var56 = 0.5F;
      NumberConfig var23 = new NumberConfig<>("Offset", "offset for checks", var47, var54, var56);
      Config var17 = this.register(var23);
      this.config2 = var17;
      Boolean var51 = false;
      BooleanConfig var24 = new BooleanConfig("PhasedOnly", "Works only when you are phasing", var51);
      Config var19 = this.register(var24);
      this.config6 = var19;
   }

   @EventListener
   public void onPlayerEntityClipAtLedgeEvent(PlayerEntityClipAtLedgeEvent var1) {
      if (MINECRAFTCLIENT.player != null && !MINECRAFTCLIENT.player.isSneaking() && !this.config1.getValue() && this.isFlag87()) {
         var1.cancel();
         var1.setValue85(true);
      }
   }

   @EventListener(priority = -100)
   public void onPlayerEntityTravelHeadEvent2(PlayerEntityTravelHeadEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.isOnGround() && this.config1.getValue() && this.isFlag87()) {
         float var6 = this.config2.getValue();
         double var38 = var6;
         if (!this.method897(var38, 0.0)) {
            double var55 = var6;
            if (!this.method897(0.0, var55)) {
               double var43 = var6;
               double var58 = var6;
               if (!this.method897(var43, var58)) {
                  double var46 = var6;
                  if (!this.method897(var46, 0.0)) {
                     double var63 = var6;
                     if (!this.method897(0.0, var63)) {
                        double var51 = var6;
                        double var66 = var6;
                        if (this.method897(var51, var66)) {
                           MinecraftClient var68 = MINECRAFTCLIENT;
                           ClientPlayerEntity var69 = var68.player;
                           Input var70 = var69.input;
                           boolean var71 = true;
                           var70.sneaking = var71;
                        }

                        return;
                     }
                  }
               }
            }
         }

         MinecraftClient var35 = MINECRAFTCLIENT;
         ClientPlayerEntity var36 = var35.player;
         Input var37 = var36.input;
         boolean var53 = true;
         var37.sneaking = var53;
      }
   }

   public boolean isFlag87() {
      boolean var7;
      if (this.config6.getValue()) {
         if (Velocity.isFlag415()) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = true;
      }

      return var7;
   }

   public boolean method897(double var1, double var3) {
      Box var13 = MINECRAFTCLIENT.player.getBoundingBox();
      double var24 = var13.minX;
      double var28 = var13.minY;
      double var32 = var13.maxZ;
      double var36 = var13.maxX;
      double var40 = var13.minY + 0.5;
      double var43 = var13.maxZ;
      Box var17 = new Box(var24, var28, var32, var36, var40, var43);
      Box var14 = var17;
      ClientPlayerEntity var19 = MINECRAFTCLIENT.player;
      Box var23 = var14.offset(var1, -1.0, var3);
      boolean var21;
      if (!Helper138.method2146(var19, var23)) {
         var21 = true;
      } else {
         var21 = false;
      }

      return var21;
   }
}
