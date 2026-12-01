package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.collection.DefaultedList;

public class Armor extends Hud {
   Config<Boolean> config13;
   Config<Boolean> config14;

   public Armor() {
      super("Armor", "");
      Boolean var29 = false;
      BooleanConfig var17 = new BooleanConfig("Durability", "Displays player equipped armor durability", var29);
      Config var13 = this.register(var17);
      this.config13 = var13;
      Boolean var33 = true;
      BooleanConfig var18 = new BooleanConfig("AutoPositioning", "Yes.", var33);
      Config var15 = this.register(var18);
      this.config14 = var15;
   }

   @Override
   public void execute59() {
   }

   @Override
   public void setValue869(DrawContext var1) {
      Entity var11 = MINECRAFTCLIENT.player.getVehicle();
      int var148;
      int var150;
      if (this.config14.getValue()) {
         var148 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2 + 11;
         int var149 = MINECRAFTCLIENT.getWindow().getScaledHeight();
         int var151 = MINECRAFTCLIENT.player.getMaxAir();
         int var78 = MINECRAFTCLIENT.player.getAir();
         int var103 = var151;
         int var152 = Math.min(var78, var103);
         ClientPlayerEntity var81 = MINECRAFTCLIENT.player;
         TagKey var104 = FluidTags.WATER;
         if (!var81.isSubmergedIn(var104)) {
            int var83 = var152;
            int var105 = var151;
            if (var83 < var105) {
               var150 = var149 + -65;
            } else if (var11 instanceof LivingEntity var153) {
               int var88 = var149;
               int var119 = (int)Math.ceil((var153.getMaxHealth() - 1.0F) / 20.0F) * 10;
               int var107 = 45 + var119;
               var150 = var88 - var107;
            } else if (MINECRAFTCLIENT.player.isCreative()) {
               var150 = var149 + -45;
            } else {
               var150 = var149 + -55;
            }
         } else {
            var150 = var149 + -65;
         }
      } else {
         var148 = (int)this.method137();
         var150 = (int)this.method363();
      }

      for (byte var12 = 3; var12 >= 0; var12 += -1) {
         DefaultedList var35 = MINECRAFTCLIENT.player.getInventory().armor;
         byte var3 = var12;
         ItemStack var13 = (ItemStack)var35.get(var3);
         int var14 = var13.getMaxDamage();
         int var15 = var13.getDamage();
         ItemStack var93 = var13;
         int var4 = var148;
         int var5 = var150;
         var1.drawItem(var93, var4, var5);
         TextRenderer var95 = MINECRAFTCLIENT.textRenderer;
         ItemStack var108 = var13;
         int var120 = var148;
         int var6 = var150;
         var1.drawItemInSlot(var95, var108, var120, var6);
         if (this.config13.getValue() && !var13.isEmpty() && var13.isDamageable()) {
            int var53 = var14;
            int var96 = var15;
            float var55 = var53 - var96;
            float var98 = var14;
            String var16 = String.valueOf((int)Math.floor(var55 / var98 * 100.0F));
            String var109 = var16;
            float var123 = var148 + 8.0F;
            float var132 = Helper12.method71(var16) / 2.0F;
            float var124 = var123 - var132;
            float var135 = var150 - 8.0F;
            int var137 = var14;
            int var8 = var15;
            float var139 = var137 - var8;
            float var145 = var14;
            int var143 = Helper116.method1980(var139 / var145 * 120.0F, 100.0F, 50.0F, 1.0F).getRGB();
            this.method195(var1, var109, var124, var135, var143);
         }

         var148 += 20;
      }
   }

   @Override
   public void setValue523(DrawContext var1) {
      if (!this.config14.getValue()) {
         super.setValue523(var1);
      }
   }

   @Override
   public float method366() {
      float var4 = super.method366();
      return 78.0F + var4;
   }

   @Override
   public float method429() {
      float var4 = super.method429();
      return 16.0F + var4;
   }
}
