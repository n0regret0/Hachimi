package net.hachimi.client.api;

import net.minecraft.network.packet.Packet;

@Interface24
public interface SendQuietPacketInterface {
   void sendQuietPacket(Packet<?> var1);
}
