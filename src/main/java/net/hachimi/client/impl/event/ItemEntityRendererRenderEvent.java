package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.ItemEntity;

@Cancelable
public class ItemEntityRendererRenderEvent extends Event {
   private final ItemEntity itemEntity;

   public ItemEntityRendererRenderEvent(ItemEntity var1) {
      this.itemEntity = var1;
   }

   public ItemEntity getItemEntity426() {
      return this.itemEntity;
   }
}
