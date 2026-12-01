package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.item.ItemStack;

public class PlayerInventorySetStackEvent extends Event {
   private final int intVal;
   private final ItemStack itemStack;

   public PlayerInventorySetStackEvent(int var1, ItemStack var2) {
      this.intVal = var1;
      this.itemStack = var2;
   }

   public ItemStack getItemStack370() {
      return this.itemStack;
   }

   public int method76() {
      return this.intVal;
   }
}
