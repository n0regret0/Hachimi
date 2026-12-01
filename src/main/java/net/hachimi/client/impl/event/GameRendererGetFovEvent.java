package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class GameRendererGetFovEvent extends Event {
   private double doubleVal;

   public double method138() {
      return this.doubleVal;
   }

   public void setValue359(double var1) {
      this.doubleVal = var1;
   }
}
