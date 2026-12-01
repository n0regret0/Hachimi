package net.hachimi.client.util;

import net.hachimi.client.impl.module.AutoArmor;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ArmorItem.Type;
import net.minecraft.registry.RegistryKey;

public class CompareToHelper3 implements Comparable<CompareToHelper3> {
   private final int intVal;
   private final int intVal1;
   private final ItemStack itemStack;
   final AutoArmor autoArmorModule;

   public CompareToHelper3(AutoArmor var1, int var2, int var3, ItemStack var4) {
      this.autoArmorModule = var1;
      this.intVal = var2;
      this.intVal1 = var3;
      this.itemStack = var4;
   }

   public int compareTo(CompareToHelper3 var1) {
      int var10 = this.intVal;
      int var58 = var1.intVal;
      if (var10 != var58) {
         return 0;
      }

      ItemStack var5 = var1.getItemStack1472();
      ArmorItem var6 = (ArmorItem)this.itemStack.getItem();
      ArmorItem var7 = (ArmorItem)var5.getItem();
      ArmorMaterial var23 = var6.getMaterial().value();
      Type var60 = var6.getType();
      int var24 = var23.getProtection(var60);
      ArmorMaterial var64 = var7.getMaterial().value();
      Type var73 = var7.getType();
      int var65 = var64.getProtection(var73);
      int var8 = var24 - var65;
      if (var8 != 0) {
         return var8;
      }

      RegistryKey var9;
      label42: {
         var9 = this.autoArmorModule.config1.getValue().getRegistryKey1475();
         if (this.autoArmorModule.config7.getValue()) {
            if (this.intVal == 2) {
               AutoArmor var42 = this.autoArmorModule;
               ItemStack var68 = this.itemStack;
               RegistryKey var74 = Enchantments.BLAST_PROTECTION;
               if (var42.method1471(var68, var74)) {
                  return -1;
               }
            }

            CompareToHelper3 var45 = this;
            AutoArmor var46 = var45.autoArmorModule;
            CompareToHelper3 var69 = this;
            ItemStack var70 = var69.itemStack;
            RegistryKey var75 = var9;
            boolean var47 = var46.method1471(var70, var75);
            if (var47) {
               break label42;
            }
         } else {
            CompareToHelper3 var78 = this;
            AutoArmor var79 = var78.autoArmorModule;
            CompareToHelper3 var81 = this;
            ItemStack var82 = var81.itemStack;
            RegistryKey var83 = var9;
            boolean var80 = var79.method1471(var82, var83);
            if (var80) {
               break label42;
            }
         }

         AutoArmor var53 = this.autoArmorModule;
         ItemStack var72 = var5;
         RegistryKey var77 = var9;
         byte var57;
         if (var53.method1471(var72, var77)) {
            var57 = 1;
         } else {
            var57 = 0;
         }

         return var57;
      }

      AutoArmor var49 = this.autoArmorModule;
      ItemStack var71 = var5;
      RegistryKey var76 = var9;
      byte var51;
      if (var49.method1471(var71, var76)) {
         var51 = 0;
      } else {
         var51 = -1;
      }

      return var51;
   }

   public ItemStack getItemStack1472() {
      return this.itemStack;
   }

   public int method1473() {
      return this.intVal;
   }

   public int method1474() {
      return this.intVal1;
   }
}
