package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

public class ConnectScreenOnConnectEvent extends Event {
   private final ServerAddress serverAddress;
   private final ServerInfo serverInfo;

   public ConnectScreenOnConnectEvent(ServerAddress var1, ServerInfo var2) {
      this.serverAddress = var1;
      this.serverInfo = var2;
   }

   public ServerAddress getServerAddress399() {
      return this.serverAddress;
   }

   public ServerInfo getServerInfo400() {
      return this.serverInfo;
   }
}
