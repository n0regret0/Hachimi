package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

@Cancelable
public class GameRendererShowFloatingItemEvent extends Event {
   private final ItemStack itemStack;

   public GameRendererShowFloatingItemEvent(ItemStack var1) {
      this.itemStack = var1;
   }

   public Item getItem371() {
      return this.itemStack.getItem();
   }

   public ItemStack getItemStack370() {
      return this.itemStack;
   }
}
