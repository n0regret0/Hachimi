package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class MouseOnMouseButtonEvent extends Event {
   private final int intVal;
   private final int intVal1;

   public MouseOnMouseButtonEvent(int var1, int var2) {
      this.intVal = var1;
      this.intVal1 = var2;
   }

   public int method76() {
      return this.intVal;
   }

   public int method77() {
      return this.intVal1;
   }
}
