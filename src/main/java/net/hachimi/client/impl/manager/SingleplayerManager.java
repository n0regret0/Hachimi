package net.hachimi.client.impl.manager;

import java.time.Duration;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.SendQuietPacketInterface;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ConnectScreenOnConnectEvent;
import net.hachimi.client.mixin.ClientWorldAccessor;
import net.hachimi.client.util.ErrorInHashHelper2;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientLoginNetworkHandler;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.CookieStorage;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.text.Text;

public class SingleplayerManager implements Interface30 {
   private static final Set<Packet<?>> SET;
   private ServerAddress serverAddress;
   private ServerInfo serverInfo;
   private final ErrorInHashHelper2 errorInHashHelper2;
   private final ErrorInHashHelper2 errorInHashHelper21;

   public SingleplayerManager() {
      ErrorInHashHelper2 var2 = new ErrorInHashHelper2();
      this.errorInHashHelper2 = var2;
      ErrorInHashHelper2 var6 = new ErrorInHashHelper2();
      this.errorInHashHelper21 = var6;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onConnectScreenOnConnectEvent(ConnectScreenOnConnectEvent var1) {
      ServerAddress var5 = var1.getServerAddress399();
      this.serverAddress = var5;
      ServerInfo var7 = var1.getServerInfo400();
      this.serverInfo = var7;
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      SET.clear();
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      this.errorInHashHelper2.execute1903();
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      this.errorInHashHelper21.execute1903();
   }

   public void method611(ServerAddress var1, ServerInfo var2) {
      if (MINECRAFTCLIENT.getNetworkHandler() != null) {
         ClientConnection var18 = MINECRAFTCLIENT.getNetworkHandler().getConnection();
         String var19 = var1.getAddress();
         int var20 = var1.getPort();
         ClientConnection var22 = MINECRAFTCLIENT.getNetworkHandler().getConnection();
         MinecraftClient var8 = MINECRAFTCLIENT;
         Object var10 = null;
         Object var12 = null;
         Object var13 = null;
         Object var14 = null;
         ClientLoginNetworkHandler var6 = new ClientLoginNetworkHandler(
            var22, var8, var2, (Screen)var10, false, (Duration)var12, (Consumer<Text>)var13, (CookieStorage)var14
         );
         var18.connect(var19, var20, var6);
      }
   }

   public void setValue612(Packet<?> var1) {
      if (MINECRAFTCLIENT.getNetworkHandler() != null) {
         boolean var6 = SET.add(var1);
         MINECRAFTCLIENT.getNetworkHandler().sendPacket(var1);
      }
   }

   public void setValue613(Packet<?> var1) {
      if (MINECRAFTCLIENT.getNetworkHandler() != null) {
         boolean var6 = SET.add(var1);
         ((SendQuietPacketInterface)MINECRAFTCLIENT.getNetworkHandler()).sendQuietPacket(var1);
      }
   }

   public void setValue614(SequencedPacketCreator var1) {
      if (MINECRAFTCLIENT.world != null) {
         try (PendingUpdateManager var4 = ((ClientWorldAccessor)(Object)MINECRAFTCLIENT.world).hookGetPendingUpdateManager().incrementSequence()) {
            int var3 = var4.getSequence();
            Packet var28 = var1.predict(var3);
            this.setValue612(var28);
         }
      }
   }

   public void setValue615(SequencedPacketCreator var1) {
      if (MINECRAFTCLIENT.world != null) {
         try (PendingUpdateManager var4 = ((ClientWorldAccessor)(Object)MINECRAFTCLIENT.world).hookGetPendingUpdateManager().incrementSequence()) {
            int var3 = var4.getSequence();
            Packet var28 = var1.predict(var3);
            this.setValue613(var28);
         }
      }
   }

   public boolean isFlag84() {
      return this.getString81().contains("9b9t.com");
   }

   public int method76() {
      if (MINECRAFTCLIENT.getNetworkHandler() != null && MINECRAFTCLIENT.player != null) {
         ClientPlayNetworkHandler var6 = MINECRAFTCLIENT.getNetworkHandler();
         UUID var14 = MINECRAFTCLIENT.player.getGameProfile().getId();
         PlayerListEntry var3 = var6.getPlayerListEntry(var14);
         return var3 != null ? var3.getLatency() : 0;
      } else {
         return 0;
      }
   }

   public ServerAddress getServerAddress399() {
      return this.serverAddress;
   }

   public void setValue616(ServerAddress var1) {
      this.serverAddress = var1;
   }

   public ServerInfo getServerInfo400() {
      return this.serverInfo;
   }

   public void setValue617(ServerInfo var1) {
      this.serverInfo = var1;
   }

   public boolean isFlag86() {
      return this.getString81().contains("crystalpvp.cc");
   }

   public boolean isFlag87() {
      return this.getString81().contains("2b2t.org");
   }

   public int method77() {
      return this.errorInHashHelper2.method1904();
   }

   public int method396() {
      return this.errorInHashHelper21.method1904();
   }

   public String getString81() {
      return this.serverInfo != null ? this.serverInfo.address : "Singleplayer";
   }

   public boolean method618(Packet<?> var1) {
      return SET.contains(var1);
   }

   static {
      SET = ConcurrentHashMap.newKeySet();
   }
}
