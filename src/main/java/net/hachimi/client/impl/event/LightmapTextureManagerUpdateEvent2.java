package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class LightmapTextureManagerUpdateEvent2 extends Event {
   private int intVal;

   public LightmapTextureManagerUpdateEvent2(int var1) {
      this.intVal = var1;
   }

   public int method76() {
      return this.intVal;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }
}
