package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.text.Text;

@Cancelable
public class ChatHudAddMessageEvent2 extends Event {
   private Text text;

   public ChatHudAddMessageEvent2(Text var1) {
      this.text = var1;
   }

   public void setValue390(Text var1) {
      this.text = var1;
   }

   public Text getText391() {
      return this.text;
   }
}
