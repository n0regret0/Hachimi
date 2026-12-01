package net.hachimi.client.util;

import java.util.LinkedList;

public class ErrorInHashHelper2 {
   private final LinkedList<Long> linkedList;
   private static final String a = "Error in hash";

   public ErrorInHashHelper2() {
      LinkedList var2 = new LinkedList();
      this.linkedList = var2;
   }

   public void execute1903() {
      LinkedList var6 = this.linkedList;
      Long var10 = System.currentTimeMillis() + 1000L;
      boolean var7 = var6.add(var10);
   }

   public int method1904() {
      long var5 = System.currentTimeMillis();

      while (true) {
         try {
            if (this.linkedList.isEmpty() || this.linkedList.peek() == null) {
               break;
            }

            long var18 = this.linkedList.peek();
            long var3 = var5;
            if (var18 >= var3) {
               break;
            }

            Object var23 = this.linkedList.remove();
         } catch (Exception var24) {
            this.linkedList.clear();
            var24.printStackTrace();
            break;
         }
      }

      return this.linkedList.size();
   }
}
