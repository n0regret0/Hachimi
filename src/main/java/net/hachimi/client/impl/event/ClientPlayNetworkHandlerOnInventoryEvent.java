package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;

public class ClientPlayNetworkHandlerOnInventoryEvent extends Event {
   private final InventoryS2CPacket inventoryS2CPacket;

   public ClientPlayNetworkHandlerOnInventoryEvent(InventoryS2CPacket var1) {
      this.inventoryS2CPacket = var1;
   }

   public InventoryS2CPacket getInventoryS2CPacket412() {
      return this.inventoryS2CPacket;
   }
}
