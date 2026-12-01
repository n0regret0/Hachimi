package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;

@Cancelable
public class ClientPlayNetworkHandlerSendChatMessEvent extends ClientEvent10 {
   public ClientPlayNetworkHandlerSendChatMessEvent(String var1) {
      super(var1);
   }
}
