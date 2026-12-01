package net.hachimi.client.impl.module.hud;

import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.module.InfoHud;
import net.hachimi.client.impl.gui.screen.HUDScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;

public class EffectIndicator extends InfoHud {
   Config<Boolean> x;
   Config<Boolean> w;
   int v;

   public EffectIndicator() {
      super("EffectIndicator", "");
      Boolean var28 = true;
      BooleanConfig var19 = new BooleanConfig("PotionCount", "", var28);
      Config var14 = this.register(var19);
      this.x = var14;
      Boolean var31 = true;
      BooleanConfig var20 = new BooleanConfig("LevelCheck", "", var31, () -> this.x.getValue());
      Config var16 = this.register(var20);
      this.w = var16;
      this.v = 0;
   }

   @Override
   public void execute59() {
      StringBuilder var1 = new StringBuilder();
      StringBuilder var4 = var1;
      if (this.x.getValue()) {
         RegistryEntry var2 = StatusEffects.RESISTANCE;
         int var56 = this.method872(var2);
         this.v = var56;
         if (this.v > 0) {
            StringBuilder var14 = var4.append("Pots: ");
            StringBuilder var15 = var4;
            int var60 = this.v;
            StringBuilder var16 = var15.append(var60);
         }
      }

      ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
      RegistryEntry var61 = StatusEffects.RESISTANCE;
      if (var18.hasStatusEffect(var61)) {
         if (this.w.getValue()) {
            ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
            RegistryEntry var62 = StatusEffects.RESISTANCE;
            if (var26.getStatusEffect(var62).getAmplifier() > 0) {
               StringBuilder var29 = var4;
               String var64 = " ";
               StringBuilder var30 = var29.append(var64);
               StringBuilder var31 = var4;
               String var66 = "Resistance: ";
               StringBuilder var32 = var31.append(var66);
               StringBuilder var33 = var4;
               MinecraftClient var67 = MINECRAFTCLIENT;
               ClientPlayerEntity var68 = var67.player;
               RegistryEntry var101 = StatusEffects.RESISTANCE;
               StatusEffectInstance var69 = var68.getStatusEffect(var101);
               int var70 = var69.getDuration();
               byte var102 = 20;
               int var71 = var70 / var102;
               byte var103 = 1;
               int var72 = var71 + var103;
               StringBuilder var34 = var33.append(var72);
            }
         } else {
            StringBuilder var112 = var4;
            String var118 = " ";
            StringBuilder var113 = var112.append(var118);
            StringBuilder var114 = var4;
            String var119 = "Resistance: ";
            StringBuilder var115 = var114.append(var119);
            StringBuilder var116 = var4;
            MinecraftClient var120 = MINECRAFTCLIENT;
            ClientPlayerEntity var121 = var120.player;
            RegistryEntry var126 = StatusEffects.RESISTANCE;
            StatusEffectInstance var122 = var121.getStatusEffect(var126);
            int var123 = var122.getDuration();
            byte var127 = 20;
            int var124 = var123 / var127;
            byte var128 = 1;
            int var125 = var124 + var128;
            StringBuilder var117 = var116.append(var125);
         }
      }

      ClientPlayerEntity var36 = MINECRAFTCLIENT.player;
      RegistryEntry var73 = StatusEffects.STRENGTH;
      if (var36.hasStatusEffect(var73)) {
         StringBuilder var39 = var4.append(" ");
         StringBuilder var41 = var4.append("Strength: ");
         StringBuilder var42 = var4;
         ClientPlayerEntity var79 = MINECRAFTCLIENT.player;
         RegistryEntry var106 = StatusEffects.STRENGTH;
         int var83 = var79.getStatusEffect(var106).getDuration() / 20 + 1;
         StringBuilder var43 = var42.append(var83);
      }

      ClientPlayerEntity var45 = MINECRAFTCLIENT.player;
      RegistryEntry var84 = StatusEffects.SPEED;
      if (var45.hasStatusEffect(var84)) {
         StringBuilder var48 = var4.append(" ");
         StringBuilder var50 = var4.append("Speed: ");
         StringBuilder var51 = var4;
         ClientPlayerEntity var90 = MINECRAFTCLIENT.player;
         RegistryEntry var111 = StatusEffects.SPEED;
         int var94 = var90.getStatusEffect(var111).getDuration() / 20 + 1;
         StringBuilder var52 = var51.append(var94);
      }

      String var97 = var4.toString().trim();
      this.string14 = var97;
      super.execute59();
   }

   @Override
   public void setValue871(DrawContext var1) {
      if (!(this.method366() < 6.0F)) {
         super.setValue871(var1);
      }
   }

   @Override
   public float method366() {
      float var3 = super.method366();
      float var10;
      if (var3 < 10.0F) {
         if (MINECRAFTCLIENT.currentScreen instanceof HUDScreen) {
            var10 = 10.0F;
         } else {
            var10 = var3;
         }
      } else {
         var10 = var3;
      }

      return var10;
   }

   @Override
   public float method429() {
      float var3 = super.method429();
      float var10;
      if (var3 < 10.0F && MINECRAFTCLIENT.currentScreen instanceof HUDScreen) {
         var10 = 10.0F;
      } else {
         var10 = var3;
      }

      return var10;
   }

   public int method872(RegistryEntry<StatusEffect> var1) {
      int var5 = 0;
      PlayerInventory var6 = MINECRAFTCLIENT.player.getInventory();
      int var7 = 0;

      while (var7 < 45) {
         PlayerInventory var18 = var6;
         int var35 = var7;
         ItemStack var8 = var18.getStack(var35);
         Item var21 = var8.getItem();
         Item var36 = Items.SPLASH_POTION;
         if (var21 == var36) {
            ItemStack var22 = var8;
            ComponentType var37 = DataComponentTypes.POTION_CONTENTS;
            PotionContentsComponent var4 = PotionContentsComponent.DEFAULT;
            Iterator var10 = var22.getOrDefault(var37, var4).getEffects().iterator();

            while (var10.hasNext()) {
               if (((StatusEffectInstance)var10.next()).getEffectType() == var1) {
                  var5++;
                  break;
               }
            }

            var7++;
         } else {
            var7++;
         }
      }

      return var5;
   }
}
