package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;

@Cancelable
public class ChatScreenSendMessageEvent extends ClientEvent10 {
   public ChatScreenSendMessageEvent(String var1) {
      super(var1);
   }
}
