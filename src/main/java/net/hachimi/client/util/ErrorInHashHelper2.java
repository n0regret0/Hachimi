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
      synchronized (this.linkedList) {
         this.linkedList.add(System.currentTimeMillis() + 1000L);
      }
   }

   public int method1904() {
      long var5 = System.currentTimeMillis();
      synchronized (this.linkedList) {
         while (!this.linkedList.isEmpty()) {
            Long head = this.linkedList.peek();
            if (head == null || head >= var5) {
               break;
            }
            this.linkedList.poll();
         }

         return this.linkedList.size();
      }
   }
}
