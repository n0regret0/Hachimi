package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class LivingEntityGetHandSwingDurationEvent extends Event {
   int intVal;
   boolean flag;

   public void setValue83(int var1) {
      this.intVal = var1;
   }

   public int method76() {
      return this.intVal;
   }

   public void setValue85(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag84() {
      return this.flag;
   }
}
