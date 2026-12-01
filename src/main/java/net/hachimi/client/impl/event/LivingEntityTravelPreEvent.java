package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

@Cancelable
public class LivingEntityTravelPreEvent extends Event {
   private final LivingEntity livingEntity;
   private final boolean flag;

   public LivingEntityTravelPreEvent(LivingEntity var1, boolean var2) {
      this.livingEntity = var1;
      this.flag = var2;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
   }

   public boolean isFlag84() {
      return this.flag;
   }
}
