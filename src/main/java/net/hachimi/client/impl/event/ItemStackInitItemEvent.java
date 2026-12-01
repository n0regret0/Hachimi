package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class ItemStackInitItemEvent extends Event {
   private int intVal;

   public ItemStackInitItemEvent(int var1) {
      this.intVal = var1;
   }

   public int method76() {
      int var4 = this.intVal;
      return Math.max(0, var4);
   }

   public int method77() {
      return this.intVal;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }
}
