package net.hachimi.client.util;

import java.util.concurrent.ConcurrentLinkedDeque;
import org.jetbrains.annotations.NotNull;

public class AddFirstHelper<E> extends ConcurrentLinkedDeque<E> {
   private final int intVal;

   public AddFirstHelper(int var1) {
      this.intVal = var1;
   }

   @Override
   public boolean add(@NotNull E var1) {
      boolean var4 = super.add((E)var1);

      while (var4) {
         int var8 = this.size();
         int var13 = this.intVal;
         if (var8 <= var13) {
            return var4;
         }

         Object var10 = super.remove();
      }

      return var4;
   }

   @Override
   public void addFirst(@NotNull E var1) {
      super.addFirst((E)var1);

      while (true) {
         int var5 = this.size();
         int var9 = this.intVal;
         if (var5 <= var9) {
            return;
         }

         Object var7 = super.removeLast();
      }
   }

   public int method1849() {
      return this.intVal;
   }
}
