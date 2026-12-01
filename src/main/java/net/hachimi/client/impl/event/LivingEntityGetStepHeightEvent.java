package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

@Cancelable
public class LivingEntityGetStepHeightEvent extends Event {
   private final LivingEntity livingEntity;
   private float floatVal;

   public LivingEntityGetStepHeightEvent(LivingEntity var1, float var2) {
      this.livingEntity = var1;
      this.floatVal = var2;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public float method137() {
      return this.floatVal;
   }
}
