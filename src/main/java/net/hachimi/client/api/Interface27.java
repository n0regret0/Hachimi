package net.hachimi.client.api;

import net.hachimi.client.util.HudXHelper;

public interface Interface27 {
   HudXHelper getHudXHelper896();

   default int method76() {
      return this.getHudXHelper896().method76();
   }

   default int method77() {
      return this.getHudXHelper896().method77();
   }

   default void method203(int var1, int var2) {
      this.getHudXHelper896().method203(var1, var2);
   }

   int method396();

   int method397();
}
