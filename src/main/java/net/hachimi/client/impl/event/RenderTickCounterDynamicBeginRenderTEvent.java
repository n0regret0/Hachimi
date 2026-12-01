package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class RenderTickCounterDynamicBeginRenderTEvent extends Event {
   private float floatVal;

   public float method137() {
      return this.floatVal;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }
}
