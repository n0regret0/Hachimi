package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

public class MinecraftClient2TickPostEvent extends Event {
   private final LivingEntity livingEntity;

   public MinecraftClient2TickPostEvent(LivingEntity var1) {
      this.livingEntity = var1;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
   }
}
