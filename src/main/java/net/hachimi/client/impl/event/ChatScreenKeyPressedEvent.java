package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class ChatScreenKeyPressedEvent extends Event {
   private final int intVal;
   private String string;

   public ChatScreenKeyPressedEvent(int var1, String var2) {
      this.intVal = var1;
      this.string = var2;
   }

   public int method76() {
      return this.intVal;
   }

   public String getString81() {
      return this.string;
   }

   public void setValue55(String var1) {
      this.string = var1;
   }
}
