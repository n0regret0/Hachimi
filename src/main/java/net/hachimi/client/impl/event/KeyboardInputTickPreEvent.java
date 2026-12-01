package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.input.Input;

@Cancelable
public class KeyboardInputTickPreEvent extends StageEvent {
   private final Input input;

   public KeyboardInputTickPreEvent(Input var1) {
      this.input = var1;
   }

   public Input getInput405() {
      return this.input;
   }
}
