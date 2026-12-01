package net.hachimi.client.impl.event;

import net.hachimi.client.api.module.Toggle;
import net.hachimi.eventbus.event.Event;

public class ClientEvent11 extends Event {
   private final Toggle toggleModule;

   public ClientEvent11(Toggle var1) {
      this.toggleModule = var1;
   }

   public Toggle getToggleModule388() {
      return this.toggleModule;
   }

   public boolean isFlag84() {
      return this.toggleModule.isFlag84();
   }
}
