package net.hachimi.client.util;

import net.hachimi.client.api.Interface31;
import net.minecraft.item.ItemStack;

public class Helper38 {
   private final ItemStack[] array;
   private final int intVal;
   private final int intVal1;
   private final Interface31 interface31;

   public Helper38(ItemStack[] var1, int var2, int var3) {
      Helper98 var5 = new Helper98();
      this.interface31 = var5;
      this.array = var1;
      this.intVal = var2;
      this.intVal1 = var3;
      this.interface31.execute1919();
   }

   public void execute635() {
      this.interface31.execute1919();
   }

   public boolean isFlag636() {
      Interface31 var3 = this.interface31;
      Integer var5 = 300;
      return var3.method1912(var5);
   }

   public ItemStack method637(int var1) {
      if (var1 >= 0) {
         int var10 = this.array.length;
         return var1 >= var10 ? ItemStack.EMPTY : this.array[var1];
      } else {
         return ItemStack.EMPTY;
      }
   }

   public int method638() {
      return this.intVal;
   }

   public int method639() {
      return this.intVal1;
   }
}
