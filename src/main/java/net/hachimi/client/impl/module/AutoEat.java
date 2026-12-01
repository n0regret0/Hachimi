package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoEat extends Toggle {
   Config<Float> config1;

   public AutoEat() {
      super("AutoEat", "Automatically eats when losing hunger", COMBATMISCEnum.PLAYER);
      Float var25 = 1.0F;
      Float var27 = 19.0F;
      Float var28 = 20.0F;
      NumberConfig var16 = new NumberConfig<>("Hunger", "The minimum hunger level before eating", var25, var27, var28);
      Config var13 = this.register(var16);
      this.config1 = var13;
   }

   @Override
   public void onDisable() {
      MINECRAFTCLIENT.options.useKey.setPressed(false);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      float var10 = MINECRAFTCLIENT.player.getHungerManager().getFoodLevel();
      float var28 = this.config1.getValue();
      if (var10 <= var28) {
         int var5 = this.method76();
         if (var5 == -1) {
            return;
         }

         if (var5 == 45) {
            ClientPlayerEntity var17 = MINECRAFTCLIENT.player;
            Hand var31 = Hand.OFF_HAND;
            var17.setCurrentHand(var31);
         } else {
            Manager6 var21 = Managers.manager6;
            int var33 = var5;
            var21.setValue624(var33);
         }

         MINECRAFTCLIENT.options.useKey.setPressed(true);
      } else {
         MINECRAFTCLIENT.options.useKey.setPressed(false);
      }
   }

   public int method76() {
      int var3 = -1;
      int var4 = -1;

      for (int var5 = 0; var5 < 9; var5++) {
         PlayerInventory var13 = MINECRAFTCLIENT.player.getInventory();
         int var53 = var5;
         ItemStack var6 = var13.getStack(var53);
         ComponentMap var17 = var6.getItem().getComponents();
         ComponentType var54 = DataComponentTypes.FOOD;
         if (var17.contains(var54)) {
            Item var20 = var6.getItem();
            Item var55 = Items.PUFFERFISH;
            if (var20 != var55) {
               Item var22 = var6.getItem();
               Item var56 = Items.CHORUS_FRUIT;
               if (var22 != var56) {
                  ComponentMap var25 = var6.getItem().getComponents();
                  ComponentType var57 = DataComponentTypes.FOOD;
                  int var7 = var25.<FoodComponent>get(var57).nutrition();
                  int var29 = var7;
                  int var58 = var3;
                  if (var29 > var58) {
                     var4 = var5;
                     var3 = var7;
                  }
               }
            }
         }
      }

      ItemStack var64 = MINECRAFTCLIENT.player.getOffHandStack();
      ComponentMap var37 = var64.getItem().getComponents();
      ComponentType var59 = DataComponentTypes.FOOD;
      if (var37.contains(var59)) {
         Item var40 = var64.getItem();
         Item var60 = Items.PUFFERFISH;
         if (var40 == var60) {
            return var4;
         }

         Item var42 = var64.getItem();
         Item var61 = Items.CHORUS_FRUIT;
         if (var42 == var61) {
            return var4;
         }

         ComponentMap var45 = var64.getItem().getComponents();
         ComponentType var62 = DataComponentTypes.FOOD;
         int var49 = var45.<FoodComponent>get(var62).nutrition();
         int var63 = var3;
         if (var49 > var63) {
            var4 = 45;
         }
      }

      return var4;
   }
}
