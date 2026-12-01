package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;

public class Helper104 implements Interface30 {
   public static final int INTVAL = -1;

   public static boolean isFlag84() {
      return method686(1000);
   }

   public static boolean method686(int var0) {
      ItemStack var6 = MINECRAFTCLIENT.player.getMainHandStack();
      RegistryKey var2 = Enchantments.SHARPNESS;
      boolean var8;
      if (Helper103.method1935(var6, var2) >= var0) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public static boolean method1937(Item var0, boolean var1) {
      byte var7;
      if (var1) {
         var7 = 0;
      } else {
         var7 = 9;
      }

      int var5 = var7;

      while (var5 < 36) {
         PlayerInventory var12 = MINECRAFTCLIENT.player.getInventory();
         int var20 = var5;
         ItemStack var6 = var12.getStack(var20);
         if (!var6.isEmpty()) {
            if (var6.getItem() == var0) {
               return true;
            }

            var5++;
         } else {
            var5++;
         }
      }

      return false;
   }

   public static boolean method1195(Item var0) {
      int var3 = 0;

      while (var3 < 9) {
         PlayerInventory var9 = MINECRAFTCLIENT.player.getInventory();
         int var16 = var3;
         ItemStack var4 = var9.getStack(var16);
         if (!var4.isEmpty()) {
            if (var4.getItem() == var0) {
               return true;
            }

            var3++;
         } else {
            var3++;
         }
      }

      return false;
   }

   public static int method906(Item var0) {
      if (MINECRAFTCLIENT.player == null) {
         return 0;
      }

      ItemStack var3 = MINECRAFTCLIENT.player.getOffHandStack();
      int var26;
      if (var3.getItem() == var0) {
         var26 = var3.getCount();
      } else {
         var26 = 0;
      }

      int var4 = (byte)var26;

      for (int var5 = 0; var5 < 36; var5++) {
         PlayerInventory var19 = MINECRAFTCLIENT.player.getInventory();
         int var28 = var5;
         ItemStack var6 = var19.getStack(var28);
         if (var6.getItem() == var0) {
            int var23 = var4;
            int var31 = var6.getCount();
            var4 = var23 + var31;
         }
      }

      return var4;
   }
}
