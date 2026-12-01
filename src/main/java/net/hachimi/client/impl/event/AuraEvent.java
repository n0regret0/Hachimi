package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.StageEvent;

@Cancelable
public class AuraEvent extends StageEvent {
   private final int intVal;

   public AuraEvent(StageEvent.EventStage var1, int var2) {
      this.setStage(var1);
      this.intVal = var2;
   }

   public int method76() {
      return this.intVal;
   }
}
