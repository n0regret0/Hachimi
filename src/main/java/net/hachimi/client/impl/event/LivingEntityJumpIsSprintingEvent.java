package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class LivingEntityJumpIsSprintingEvent extends Event {
   private boolean flag;

   public LivingEntityJumpIsSprintingEvent(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag84() {
      return this.flag;
   }

   public void setValue85(boolean var1) {
      this.flag = var1;
   }
}
