package net.hachimi.client.util;

import java.util.Iterator;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.init.Managers;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.math.BlockPos;

public class Helper114 implements Interface30 {
   public static double method1971(BlockPos var0, boolean var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return 1.7976931348623157E308;
         }

         ItemStack var6 = method1972(var0);
         double var20;
         if (var1) {
            var20 = 1.0;
         } else {
            var20 = Manager16.doubleVal;
         }

         double var7 = var20;
         ItemStack var3 = var6;
         double var4 = var7;
         return method1973(var0, var3, var4);
      } else {
         return 1.7976931348623157E308;
      }
   }

   public static ItemStack method1972(BlockPos var0) {
      PlayerInventory var3 = MINECRAFTCLIENT.player.getInventory();
      int var4 = Managers.manager6.method77();
      PlayerInventory var17 = var3;
      int var2 = var4;
      ItemStack var5 = var17.getStack(var2);
      float var6 = 1.0E-45F;
      BlockState var7 = MINECRAFTCLIENT.world.getBlockState(var0);
      Iterator var8 = MINECRAFTCLIENT.player.currentScreenHandler.slots.iterator();

      while (var8.hasNext()) {
         ItemStack var10 = ((Slot)var8.next()).getStack();
         if (!var10.isEmpty()) {
            ItemStack var38 = var10;
            RegistryKey var53 = Enchantments.EFFICIENCY;
            int var11 = Helper103.method1935(var38, var53);
            ItemStack var40 = var10;
            BlockState var54 = var7;
            float var12 = var40.getMiningSpeedMultiplier(var54);
            float var43 = var11;
            float var55 = var12;
            float var44 = var43 + var55;
            float var56 = var6;
            if (var44 > var56 && var12 > 1.0F) {
               float var49 = var11;
               float var58 = var12;
               var6 = var49 + var58;
               var5 = var10;
            }
         }
      }

      return var5;
   }

   private static double method1973(BlockPos var0, ItemStack var1, double var2) {
      float var8 = method1974(var0, var1);
      if (var8 <= 0.0F) {
         return 1.7976931348623157E308;
      }

      float var23 = var8;
      return 1.0F / var23 / 20.0F * 1000.0F * var2;
   }

   public static float method1974(BlockPos var0, ItemStack var1) {
      BlockState var5 = MINECRAFTCLIENT.world.getBlockState(var0);
      BlockState var10 = var5;
      ClientWorld var25 = MINECRAFTCLIENT.world;
      float var6 = var10.getHardness(var25, var0);
      if (var6 < 0.0F) {
         return 0.0F;
      }

      float var23;
      if (var5.isToolRequired()) {
         BlockState var27 = var5;
         if (!var1.isSuitableFor(var27)) {
            var23 = 100.0F;
         } else {
            var23 = 30.0F;
         }
      } else {
         var23 = 30.0F;
      }

      float var7 = var23;
      float var19 = method1571(var5, var1);
      float var29 = var6;
      float var20 = var19 / var29;
      float var30 = var7;
      return var20 / var30;
   }

   public static float method1571(BlockState var0, ItemStack var1) {
      float var6 = method1975(var0, var1);
      if (var6 > 1.0F) {
         RegistryKey var21 = Enchantments.EFFICIENCY;
         int var7 = Helper103.method1935(var1, var21);
         if (var7 > 0 && !var1.isEmpty()) {
            float var16 = var6;
            float var29 = (float)(StrictMath.pow(var7, 2.0) + 1.0);
            var6 = var16 + var29;
         }
      }

      return Math.max(var6, 0.0F);
   }

   private static float method1975(BlockState var0, ItemStack var1) {
      if (var1 != null) {
         return !var1.isEmpty() ? var1.getMiningSpeedMultiplier(var0) : 1.0F;
      } else {
         return 1.0F;
      }
   }
}
