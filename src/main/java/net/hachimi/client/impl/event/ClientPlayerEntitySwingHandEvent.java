package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.Hand;

@Cancelable
public class ClientPlayerEntitySwingHandEvent extends Event {
   private final Hand hand;

   public ClientPlayerEntitySwingHandEvent(Hand var1) {
      this.hand = var1;
   }

   public Hand getHand380() {
      return this.hand;
   }
}
