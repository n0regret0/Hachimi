package net.hachimi.client.impl.module;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.MinecraftClient2RunEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;

public class FakeLatency extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;
   private final ConcurrentMap<Packet<?>, Long> concurrentMap;

   public FakeLatency() {
      super("FakeLatency", "Spoofs packet delays to make it appear that you have a higher latency", COMBATMISCEnum.EXPLOITS);
      Float var36 = 10.0F;
      Float var42 = 100.0F;
      Float var44 = 500.0F;
      NumberConfig var21 = new NumberConfig<>("Latency", "Delay in ms to add to the client ping", var36, var42, var44);
      Config var15 = this.register(var21);
      this.config1 = var15;
      Boolean var40 = false;
      BooleanConfig var22 = new BooleanConfig("Transactions", "Handle server transaction packets", var40);
      Config var17 = this.register(var22);
      this.config2 = var17;
      ConcurrentHashMap var18 = new ConcurrentHashMap();
      this.concurrentMap = var18;
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.player != null) {
         if (!this.concurrentMap.isEmpty()) {
            this.concurrentMap.forEach((var0, var1) -> MINECRAFTCLIENT.player.networkHandler.sendPacket((Packet<?>)var0));
            this.concurrentMap.clear();
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         label43: {
            if (!MINECRAFTCLIENT.isInSingleplayer()) {
               if (!(var1.getPacket417() instanceof KeepAliveC2SPacket)) {
                  if (!(var1.getPacket417() instanceof ResourcePackStatusC2SPacket)) {
                     if (!(var1.getPacket417() instanceof CommonPongC2SPacket)) {
                        return;
                     }

                     FakeLatency var18 = this;
                     Config var19 = var18.config2;
                     Object var20 = var19.getValue();
                     Boolean var21 = (Boolean)var20;
                     boolean var22 = var21;
                     if (!var22) {
                        return;
                     }
                  } else {
                     FakeLatency var40 = this;
                     Config var41 = var40.config2;
                     Object var42 = var41.getValue();
                     Boolean var43 = (Boolean)var42;
                     boolean var44 = var43;
                     if (!var44) {
                        return;
                     }
                  }

                  FakeLatency var23 = this;
                  ConcurrentMap var24 = var23.concurrentMap;
                  ClientConnectionSendImmediatelyEvent var3 = var1;
                  Packet var33 = var3.getPacket417();
                  boolean var25 = var24.containsKey(var33);
                  if (var25) {
                     break label43;
                  }
               } else {
                  FakeLatency var45 = this;
                  ConcurrentMap var46 = var45.concurrentMap;
                  ClientConnectionSendImmediatelyEvent var39 = var1;
                  Packet var48 = var39.getPacket417();
                  boolean var47 = var46.containsKey(var48);
                  if (var47) {
                     break label43;
                  }
               }

               ConcurrentMap var30 = this.concurrentMap;
               Packet var37 = var1.getPacket417();
               Long var38 = System.currentTimeMillis();
               Object var31 = var30.put(var37, var38);
               var1.cancel();
            }

            return;
         }

         ConcurrentMap var27 = this.concurrentMap;
         Packet var35 = var1.getPacket417();
         Object var28 = var27.remove(var35);
      }
   }

   @EventListener
   public void onMinecraftClient2RunEvent(MinecraftClient2RunEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         this.concurrentMap.forEach((var1x, var2) -> {
            long var3 = System.currentTimeMillis();
            long var27 = var2;
            float var13 = (float)(var3 - var27);
            float var24 = this.config1.getValue();
            if (var13 > var24) {
               MINECRAFTCLIENT.player.networkHandler.sendPacket((Packet<?>)var1x);
               Object var20 = this.concurrentMap.remove(var1x);
            }
         });
      }
   }
}
