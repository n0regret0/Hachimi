package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class TextVisitFactoryVisitFormattedEvent extends Event {
   private String string;

   public TextVisitFactoryVisitFormattedEvent(String var1) {
      this.string = var1;
   }

   public String getString81() {
      return this.string;
   }

   public void setValue55(String var1) {
      this.string = var1;
   }
}
