package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;

public class GameRendererRenderWorld3Event extends Event {
   private final float floatVal;

   public GameRendererRenderWorld3Event(float var1) {
      this.floatVal = var1;
   }

   public float method137() {
      return this.floatVal;
   }
}
