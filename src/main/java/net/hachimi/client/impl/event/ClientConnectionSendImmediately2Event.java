package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.network.packet.Packet;

@Cancelable
public class ClientConnectionSendImmediately2Event extends ClientConnectionSendImmediatelyEvent {
   public ClientConnectionSendImmediately2Event(Packet<?> var1) {
      super(var1);
   }
}
