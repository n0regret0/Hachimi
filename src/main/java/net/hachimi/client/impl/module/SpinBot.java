package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.OFFSTATICEnum;
import net.hachimi.client.api.enums.OFFSTATICEnum2;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class SpinBot extends Rotation {
   Config<OFFSTATICEnum2> config1;
   Config<OFFSTATICEnum> config2;
   Config<Float> config6;
   Config<Float> config7;
   Config<Float> config8;
   Config<Integer> config9;
   private float floatVal;
   private float floatVal10;
   private float floatVal11;
   private float floatVal12;

   public SpinBot() {
      super("SpinBot", "Makes it harder to accurately aim at the player", COMBATMISCEnum.MISC, 50);
      OFFSTATICEnum2 var70 = OFFSTATICEnum2.SPIN;
      OFFSTATICEnum2[] var90 = OFFSTATICEnum2.values();
      EnumConfig var31 = new EnumConfig<>("Yaw", "The mode for the rotation yaw spin ", var70, var90);
      Config var18 = this.register(var31);
      this.config1 = var18;
      OFFSTATICEnum var73 = OFFSTATICEnum.DOWN;
      OFFSTATICEnum[] var92 = OFFSTATICEnum.values();
      EnumConfig var32 = new EnumConfig<>("Pitch", "The mode for the rotation pitch spin", var73, var92);
      Config var20 = this.register(var32);
      this.config2 = var20;
      Float var77 = -180.0F;
      Float var95 = 20.0F;
      Float var105 = 180.0F;
      NumberConfig var33 = new NumberConfig<>("YawAdd", "The yaw to add during each rotation", var77, var95, var105);
      Config var22 = this.register(var33);
      this.config6 = var22;
      Float var81 = -90.0F;
      Float var98 = 20.0F;
      Float var107 = 90.0F;
      NumberConfig var34 = new NumberConfig<>("CustomPitch", "The pitch to add during each rotation", var81, var98, var107);
      Config var24 = this.register(var34);
      this.config7 = var24;
      Float var85 = 1.0F;
      Float var101 = 16.0F;
      Float var109 = 40.0F;
      NumberConfig var35 = new NumberConfig<>("SpinSpeed", "The yaw speed to rotate", var85, var101, var109);
      Config var26 = this.register(var35);
      this.config8 = var26;
      Integer var89 = 2;
      Integer var104 = 2;
      Integer var111 = 20;
      NumberConfig var36 = new NumberConfig<>("FlipTicks", "The number of ticks to wait between jitter", var89, var104, var111);
      Config var28 = this.register(var36);
      this.config9 = var28;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         float var7 = MINECRAFTCLIENT.player.getYaw();
         this.floatVal11 = var7;
         float var10 = MINECRAFTCLIENT.player.getPitch();
         this.floatVal12 = var10;
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && !MINECRAFTCLIENT.options.attackKey.isPressed()) {
         if (!MINECRAFTCLIENT.options.useKey.isPressed()) {
            SpinBot var17 = this;

            var17.floatVal = switch ((OFFSTATICEnum2)this.config1.getValue()) {
               case OFF -> MINECRAFTCLIENT.player.getYaw();
               case STATIC -> {
                  float var62 = MINECRAFTCLIENT.player.getYaw();
                  float var92 = this.config6.getValue();
                  yield var62 + var92;
               }
               case ZERO -> this.floatVal11;
               case SPIN -> {
                  float var54 = this.floatVal;
                  float var85 = this.config8.getValue();
                  float var100 = var54 + var85;
                  if (var100 > 360.0F) {
                     yield var100 - 360.0F;
                  } else {
                     yield var100;
                  }
               }
               case JITTER -> {
                  float var51 = MINECRAFTCLIENT.player.getYaw();
                  int var70 = MINECRAFTCLIENT.player.age;
                  int var97 = this.config9.getValue();
                  float var80;
                  if (var70 % var97 == 0) {
                     var80 = this.config6.getValue();
                  } else {
                     var80 = this.config6.getValue();
                  }

                  yield var51 + var80;
               }
               default -> {
                  Object var98 = null;
                  Object var99 = null;
                  MatchException var59 = new MatchException((String)var98, (Throwable)var99);
                  throw var59;
               }
            };
            SpinBot var18 = this;

            var18.floatVal10 = switch ((OFFSTATICEnum)this.config2.getValue()) {
               case OFF -> MINECRAFTCLIENT.player.getPitch();
               case STATIC -> this.config7.getValue();
               case ZERO -> this.floatVal12;
               case UP -> -90.0F;
               case DOWN -> 90.0F;
               case JITTER -> {
                  float var7 = this.floatVal10 + 30.0F;
                  if (var7 > 90.0F) {
                     yield -90.0F;
                  } else if (var7 < -90.0F) {
                     yield 90.0F;
                  } else {
                     yield var7;
                  }
               }
               default -> {
                  Object var5 = null;
                  Object var6 = null;
                  MatchException var36 = new MatchException((String)var5, (Throwable)var6);
                  throw var36;
               }
            };
            float var33 = this.floatVal;
            float var64 = this.floatVal10;
            this.method682(var33, var64);
         }
      }
   }
}
