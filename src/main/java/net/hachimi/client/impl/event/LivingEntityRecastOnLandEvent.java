package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class LivingEntityRecastOnLandEvent extends Event {
   private boolean flag;

   public LivingEntityRecastOnLandEvent(boolean var1) {
      this.flag = var1;
   }

   public void setValue85(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag84() {
      return this.flag;
   }
}
