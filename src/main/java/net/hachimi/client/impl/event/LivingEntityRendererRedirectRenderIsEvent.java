package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

@Cancelable
public class LivingEntityRendererRedirectRenderIsEvent extends Event {
   private final LivingEntity livingEntity;

   public LivingEntityRendererRedirectRenderIsEvent(LivingEntity var1) {
      this.livingEntity = var1;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
   }
}
