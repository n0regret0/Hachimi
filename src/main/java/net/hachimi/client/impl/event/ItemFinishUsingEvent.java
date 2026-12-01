package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.item.ItemStack;

public class ItemFinishUsingEvent extends Event {
   private final ItemStack itemStack;

   public ItemFinishUsingEvent(ItemStack var1) {
      this.itemStack = var1;
   }

   public ItemStack getItemStack370() {
      return this.itemStack;
   }
}
