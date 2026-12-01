package net.hachimi.client.api.model;

import net.minecraft.network.packet.Packet;

public record Data20(Packet<?> packet, long longVal) {
   public long method1322() {
      return this.longVal;
   }
}
