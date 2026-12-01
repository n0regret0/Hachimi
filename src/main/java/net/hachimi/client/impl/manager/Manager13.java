package net.hachimi.client.impl.manager;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.util.Helper35;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;

public class Manager13 implements Interface30 {
   private final ConcurrentMap<UUID, Helper35> concurrentMap;

   public Manager13() {
      ConcurrentHashMap var2 = new ConcurrentHashMap();
      this.concurrentMap = var2;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1.getPacket417() instanceof EntityStatusS2CPacket var9 && var9.getStatus() == 35) {
            EntityStatusS2CPacket var20 = var9;
            ClientWorld var35 = MINECRAFTCLIENT.world;
            Entity var53 = var20.getEntity(var35);
            if (var53 != null && var53.isAlive()) {
               ConcurrentMap var26 = this.concurrentMap;
               UUID var37 = var53.getUuid();
               if (var26.containsKey(var37)) {
                  ConcurrentMap var32 = this.concurrentMap;
                  UUID var41 = var53.getUuid();
                  long var43 = System.currentTimeMillis();
                  ConcurrentMap var46 = this.concurrentMap;
                  UUID var51 = var53.getUuid();
                  int var50 = ((Helper35)var46.get(var51)).method584() + 1;
                  Helper35 var42 = new Helper35(var43, var50);
                  Object var33 = var32.replace(var41, var42);
               } else {
                  ConcurrentMap var29 = this.concurrentMap;
                  UUID var39 = var53.getUuid();
                  long var5 = System.currentTimeMillis();
                  Helper35 var4 = new Helper35(var5, 1);
                  Object var30 = var29.put(var39, var4);
               }
            }
         }
      }
   }

   @EventListener(priority = -2147483648)
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      ConcurrentMap var4 = this.concurrentMap;
      UUID var7 = var1.getLivingEntity372().getUuid();
      Object var5 = var4.remove(var7);
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.concurrentMap.clear();
   }

   public int method582(Entity var1) {
      ConcurrentMap<UUID, Helper35> var8 = this.concurrentMap;
      UUID var12 = var1.getUuid();
      Helper35 var4 = new Helper35(0L, 0);
      return var8.getOrDefault(var12, var4).method584();
   }

   public long method583(Entity var1) {
      ConcurrentMap<UUID, Helper35> var8 = this.concurrentMap;
      UUID var13 = var1.getUuid();
      Helper35 var4 = new Helper35(-1L, 0);
      return var8.getOrDefault(var13, var4).method585();
   }
}
