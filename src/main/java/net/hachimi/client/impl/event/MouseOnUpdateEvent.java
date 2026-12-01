package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class MouseOnUpdateEvent extends Event {
   private final double doubleVal;
   private final double doubleVal1;

   public MouseOnUpdateEvent(double var1, double var3) {
      this.doubleVal = var1;
      this.doubleVal1 = var3;
   }

   public double method138() {
      return this.doubleVal;
   }

   public double method139() {
      return this.doubleVal1;
   }
}
