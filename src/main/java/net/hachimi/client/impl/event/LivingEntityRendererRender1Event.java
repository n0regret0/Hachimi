package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

@Cancelable
public class LivingEntityRendererRender1Event extends Event {
   private LivingEntity livingEntity;

   public LivingEntityRendererRender1Event(LivingEntity var1) {
      this.livingEntity = var1;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
   }
}
