package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class LivingEntityConsumeItemEvent extends Event {
   private final ItemStack itemStack;

   public LivingEntityConsumeItemEvent(ItemStack var1) {
      this.itemStack = var1;
   }

   public ItemStack getItemStack370() {
      return this.itemStack;
   }

   public Item getItem371() {
      return this.itemStack.getItem();
   }
}
