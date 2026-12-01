package net.hachimi.client.impl.manager;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;

public class Manager12 implements Interface30 {
   private volatile long longVal;
   private volatile long longVal1;

   public Manager12() {
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket) {
         long var8 = System.currentTimeMillis();
         long var14 = this.longVal1;
         if (var8 - var14 >= 50L) {
            long var3 = System.currentTimeMillis();
            this.longVal = var3;
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof TeleportConfirmC2SPacket) {
         long var3 = System.currentTimeMillis();
         this.longVal1 = var3;
      }
   }

   public boolean method348(long var1) {
      long var3 = System.currentTimeMillis();
      long var10 = this.longVal;
      boolean var9;
      if (var3 - var10 >= var1) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public boolean method619(long var1) {
      long var3 = System.currentTimeMillis();
      long var10 = this.longVal1;
      boolean var9;
      if (var3 - var10 >= var1) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public void execute51() {
      long var2 = System.currentTimeMillis();
      this.longVal1 = var2;
   }
}
