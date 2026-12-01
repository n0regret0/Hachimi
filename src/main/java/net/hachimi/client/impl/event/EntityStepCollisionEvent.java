package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.StageEvent;

public class EntityStepCollisionEvent extends StageEvent {
   private float floatVal;
   private boolean flag;

   public EntityStepCollisionEvent(float var1) {
      this.floatVal = var1;
   }

   public float method137() {
      return this.floatVal;
   }

   public boolean isFlag84() {
      return this.flag;
   }

   public void setValue358(float var1) {
      if (this.floatVal != var1) {
         this.floatVal = var1;
         this.flag = true;
      }
   }
}
