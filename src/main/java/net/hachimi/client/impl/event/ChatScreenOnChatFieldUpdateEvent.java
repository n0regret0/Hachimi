package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;

public class ChatScreenOnChatFieldUpdateEvent extends Event {
   private final String string;

   public ChatScreenOnChatFieldUpdateEvent(String var1) {
      this.string = var1;
   }

   public String getString81() {
      return this.string;
   }
}
