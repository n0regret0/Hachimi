package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.item.ItemStack;

@Cancelable
public class ItemUsageContextGetStackEvent extends Event {
   private ItemStack itemStack;

   public void setValue413(ItemStack var1) {
      this.itemStack = var1;
   }

   public ItemStack getItemStack370() {
      return this.itemStack;
   }
}
