package net.hachimi.client.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;

public class Helper64 {
   private final ScreenHandler screenHandler;
   private final int intVal;
   private final Map<Integer, Integer> map;

   public Helper64(ScreenHandler var1, int var2) {
      HashMap var4 = new HashMap();
      this.map = var4;
      this.screenHandler = var1;
      this.intVal = var2;
   }

   public int method1498(int var1) {
      Map<Integer, Integer> var5 = this.map;
      Integer var9 = var1;
      return var5.computeIfAbsent(var9, var1x -> {
         ScreenHandler var4 = this.screenHandler;
         int var9x = var1x;
         return var4.getSlot(var9x).getStack().getCount();
      });
   }

   public int method1499(Item var1) {
      int var4 = -1;
      int var5 = 0;
      int var6 = 0;

      while (true) {
         int var11 = var6;
         int var26 = this.intVal;
         if (var11 >= var26) {
            return var4;
         }

         ScreenHandler var13 = this.screenHandler;
         int var27 = var6;
         ItemStack var7 = var13.getSlot(var27).getStack();
         if (!var7.isEmpty() && var7.getItem() == var1) {
            int var29 = var6;
            int var8 = this.method1498(var29);
            int var22 = var8;
            int var30 = var5;
            if (var22 > var30) {
               var5 = var8;
               var4 = var6;
            }
         }

         var6++;
      }
   }

   public void method1500(int var1, int var2) {
      Map var8 = this.map;
      Integer var10 = var1;
      int var14 = this.method1498(var1) - var2;
      Integer var12 = Math.max(0, var14);
      Object var9 = var8.put(var10, var12);
   }

   public void setValue1501(int var1) {
      Map<Integer, Integer> var5 = this.map;
      Integer var7 = var1;
      Integer var8 = 0;
      Object var6 = var5.put(var7, var8);
   }
}
