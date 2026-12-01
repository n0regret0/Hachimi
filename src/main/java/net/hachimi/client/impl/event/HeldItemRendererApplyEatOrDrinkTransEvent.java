package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class HeldItemRendererApplyEatOrDrinkTransEvent extends Event {
   private float floatVal;

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public float method137() {
      return this.floatVal;
   }
}
