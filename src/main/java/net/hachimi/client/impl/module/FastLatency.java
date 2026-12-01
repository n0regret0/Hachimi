package net.hachimi.client.impl.module;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;

public class FastLatency extends Toggle {
   private static FastLatency fastLatencyModule;
   private long longVal;
   private long longVal1;
   private final Interface31 interface31;
   private final Interface31 interface312;

   public FastLatency() {
      super("FastLatency", "Calculates server ping", COMBATMISCEnum.EXPLOITS);
      Helper98 var10 = new Helper98();
      this.interface31 = var10;
      Helper98 var11 = new Helper98();
      this.interface312 = var11;
      fastLatencyModule = this;
   }

   public static FastLatency getFastLatencyModule1265() {
      return fastLatencyModule;
   }

   @Override
   public String getModuleData() {
      Object[] var9 = new Object[1];
      Long var12 = this.longVal1;
      var9[0] = var12;
      return String.format("%dms", var9);
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.longVal1 = 0L;
      this.longVal = 0L;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      Interface31 var9 = this.interface31;
      Integer var24 = 5000;
      if (var9.method1912(var24)) {
         Interface31 var12 = this.interface312;
         Integer var26 = 500;
         if (var12.method1912(var26)) {
            AntiCheat var8 = AntiCheat.getAntiCheatModule756();
            if (var8 != null) {
               if (var8.isFlag790()) {
                  return;
               }

               SingleplayerManager var18 = Managers.singleplayerManager;
               short var4 = 1000;
               String var30 = "w ";
               RequestCommandCompletionsC2SPacket var27 = new RequestCommandCompletionsC2SPacket(var4, var30);
               var18.setValue612(var27);
               FastLatency var19 = this;
               Interface31 var20 = var19.interface312;
               var20.execute1919();
               FastLatency var21 = this;
               Interface31 var22 = var21.interface31;
               var22.execute1919();
               FastLatency var23 = this;
               long var28 = System.currentTimeMillis();
               var23.longVal = var28;
            } else {
               SingleplayerManager var32 = Managers.singleplayerManager;
               short var31 = 1000;
               String var40 = "w ";
               RequestCommandCompletionsC2SPacket var38 = new RequestCommandCompletionsC2SPacket(var31, var40);
               var32.setValue612(var38);
               FastLatency var33 = this;
               Interface31 var34 = var33.interface312;
               var34.execute1919();
               FastLatency var35 = this;
               Interface31 var36 = var35.interface31;
               var36.execute1919();
               FastLatency var37 = this;
               long var39 = System.currentTimeMillis();
               var37.longVal = var39;
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      Packet var6 = var1.getPacket417();
      if (var6 instanceof CommandSuggestionsS2CPacket && ((CommandSuggestionsS2CPacket)var6).id() == 1000) {
         long var17 = System.currentTimeMillis();
         long var24 = this.longVal;
         long var19 = var17 - var24;
         this.longVal1 = var19;
         Interface31 var16 = this.interface31;
         Long var23 = -255L;
         var16.setValue1915(var23);
      }
   }

   public long method808() {
      return this.longVal1;
   }
}
