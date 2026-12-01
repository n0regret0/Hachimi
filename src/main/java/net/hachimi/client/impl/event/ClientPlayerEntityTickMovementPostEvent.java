package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.input.Input;

public class ClientPlayerEntityTickMovementPostEvent extends Event {
   public final Input input;

   public ClientPlayerEntityTickMovementPostEvent(Input var1) {
      this.input = var1;
   }

   public Input getInput405() {
      return this.input;
   }
}
