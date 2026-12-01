package net.hachimi.client.api;

import java.util.Collection;
import net.minecraft.network.packet.Packet;

@Interface24
public interface PacketsInterface {
   Collection<Packet<?>> getPackets();

   void setPackets(Collection<Packet<?>> var1);
}
