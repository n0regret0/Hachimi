package net.hachimi.client.impl.module;

import java.util.Set;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.mixin.GameOptionsAccessor;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.option.GameOptions;
import net.minecraft.entity.player.PlayerModelPart;

public class SkinBlink extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;
   private final Interface31 interface31;
   private Set<PlayerModelPart> set;

   public SkinBlink() {
      super("SkinBlink", "Toggles the skin model rendering", COMBATMISCEnum.MISC);
      Float var36 = 0.0F;
      Float var42 = 0.1F;
      Float var44 = 20.0F;
      NumberConfig var21 = new NumberConfig<>("Speed", "The speed to toggle the player model parts", var36, var42, var44);
      Config var15 = this.register(var21);
      this.config1 = var15;
      Boolean var40 = false;
      BooleanConfig var22 = new BooleanConfig("Random", "Randomizes the toggling of each skin model part", var40);
      Config var17 = this.register(var22);
      this.config2 = var17;
      Helper98 var18 = new Helper98();
      this.interface31 = var18;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.options != null) {
         Set var7 = ((GameOptionsAccessor)(Object)MINECRAFTCLIENT.options).getPlayerModelParts();
         this.set = var7;
      }
   }

   @Override
   public void onDisable() {
      if (this.set != null) {
         if (MINECRAFTCLIENT.options != null) {
            PlayerModelPart[] var5 = PlayerModelPart.values();
            int var6 = var5.length;
            int var7 = 0;

            while (true) {
               int var16 = var7;
               int var2 = var6;
               if (var16 >= var2) {
                  return;
               }

               PlayerModelPart[] var17 = var5;
               int var21 = var7;
               PlayerModelPart var8 = var17[var21];
               GameOptions var20 = MINECRAFTCLIENT.options;
               PlayerModelPart var22 = var8;
               Set var23 = this.set;
               PlayerModelPart var4 = var8;
               boolean var24 = var23.contains(var4);
               var20.togglePlayerModelPart(var22, var24);
               var7++;
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var13 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.POST;
      if (var13 == var3) {
         Interface31 var15 = this.interface31;
         Float var38 = this.config1.getValue() * 1000.0F;
         if (var15.method1912(var38)) {
            Set var8 = ((GameOptionsAccessor)(Object)MINECRAFTCLIENT.options).getPlayerModelParts();
            PlayerModelPart[] var9 = PlayerModelPart.values();
            int var10 = var9.length;
            int var11 = 0;

            while (true) {
               int var25 = var11;
               int var39 = var10;
               if (var25 >= var39) {
                  this.interface31.execute1919();
                  break;
               }

               PlayerModelPart[] var26 = var9;
               int var40 = var11;
               PlayerModelPart var12 = var26[var40];
               GameOptions var29 = MINECRAFTCLIENT.options;
               PlayerModelPart var41 = var12;
               boolean var52;
               if (this.config2.getValue()) {
                  if (Math.random() < 0.5) {
                     var52 = true;
                  } else {
                     var52 = false;
                  }
               } else {
                  Set var47 = var8;
                  PlayerModelPart var5 = var12;
                  if (!var47.contains(var5)) {
                     var52 = true;
                  } else {
                     var52 = false;
                  }
               }

               var29.togglePlayerModelPart(var41, var52);
               var11++;
            }
         }
      }
   }
}
