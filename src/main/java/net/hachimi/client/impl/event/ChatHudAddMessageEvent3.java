package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.text.OrderedText;

@Cancelable
public class ChatHudAddMessageEvent3 extends Event {
   private OrderedText orderedText;

   public ChatHudAddMessageEvent3(OrderedText var1) {
      this.orderedText = var1;
   }

   public void setValue392(OrderedText var1) {
      this.orderedText = var1;
   }

   public OrderedText getOrderedText393() {
      return this.orderedText;
   }
}
