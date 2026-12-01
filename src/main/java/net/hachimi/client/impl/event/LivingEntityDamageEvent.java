package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

public class LivingEntityDamageEvent extends Event {
   private final LivingEntity livingEntity;

   public LivingEntityDamageEvent(LivingEntity var1) {
      this.livingEntity = var1;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
   }
}
