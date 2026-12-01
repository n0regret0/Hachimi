package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;

@Cancelable
public class ClientConnectionChannelRead0Event extends ClientEvent14 {
   private final PacketListener packetListener;

   public ClientConnectionChannelRead0Event(PacketListener var1, Packet<?> var2) {
      super(var2);
      this.packetListener = var1;
   }

   public PacketListener getPacketListener418() {
      return this.packetListener;
   }
}
