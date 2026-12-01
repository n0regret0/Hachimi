package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.network.packet.Packet;

public class ClientEvent14 extends Event {
   private final Packet<?> packet;

   public ClientEvent14(Packet<?> var1) {
      this.packet = var1;
   }

   public Packet<?> getPacket417() {
      return this.packet;
   }
}
