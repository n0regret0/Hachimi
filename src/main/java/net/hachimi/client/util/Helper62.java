package net.hachimi.client.util;

import java.util.LinkedList;
import java.util.Queue;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.HOLDINSTANTEnum;
import net.hachimi.client.api.enums.PLAINALTERNATIVEEnum;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.module.Warp;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public class Helper62 implements Interface30 {
   public final Queue<Packet<?>> queue;
   private final Warp warpModule;

   public Helper62(Warp var1) {
      LinkedList var3 = new LinkedList();
      this.queue = var3;
      this.warpModule = var1;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var7 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            if (!this.warpModule.isFlag87()) {
               PLAINALTERNATIVEEnum var15 = this.warpModule.getPLAINALTERNATIVEEnum1461();
               PLAINALTERNATIVEEnum var25 = PLAINALTERNATIVEEnum.PLAIN;
               if (var15 == var25) {
                  int var5 = this.warpModule.method77();
                  int var21 = this.warpModule.intVal;
                  int var28 = this.warpModule.method397();
                  int var6 = var21 + var28;
                  Warp var24 = this.warpModule;
                  int var29 = var5;
                  int var4 = var6;
                  int var30 = Math.min(var29, var4);
                  var24.intVal = var30;
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.warpModule.isFlag84()) {
               PLAINALTERNATIVEEnum var16 = this.warpModule.getPLAINALTERNATIVEEnum1461();
               PLAINALTERNATIVEEnum var3 = PLAINALTERNATIVEEnum.ALTERNATIVE;
               if (var16 == var3 && var1.getPacket417() instanceof CommonPongC2SPacket var6) {
                  if (!this.warpModule.isFlag415()) {
                     int var28 = this.queue.size();
                     int var59 = this.warpModule.method77();
                     if (var28 < var59) {
                        var1.cancel();
                        Queue var31 = this.queue;
                        CommonPongC2SPacket var60 = var6;
                        boolean var32 = var31.add(var60);
                     }
                  }

                  if (!this.queue.isEmpty()) {
                     var1.cancel();
                  }
               }
            }

            PLAINALTERNATIVEEnum var39 = this.warpModule.getPLAINALTERNATIVEEnum1461();
            PLAINALTERNATIVEEnum var61 = PLAINALTERNATIVEEnum.PLAIN;
            if (var39 == var61) {
               if (var1.getPacket417() instanceof PlayerMoveC2SPacket) {
                  if (this.warpModule.isFlag87()) {
                     if (this.warpModule.intVal != 0) {
                        if (!this.warpModule.isFlag84()) {
                           HOLDINSTANTEnum var54 = this.warpModule.getHOLDINSTANTEnum1462();
                           HOLDINSTANTEnum var62 = HOLDINSTANTEnum.HOLD;
                           if (var54 != var62) {
                              Helper62 var70 = this;
                              Warp var71 = var70.warpModule;
                              byte var72 = 0;
                              Helper62 var68 = this;
                              Warp var74 = var68.warpModule;
                              int var75 = var74.intVal;
                              byte var69 = 1;
                              int var76 = var75 - var69;
                              int var73 = Math.max(var72, var76);
                              var71.intVal = var73;
                           }
                        } else {
                           Helper62 var55 = this;
                           Warp var56 = var55.warpModule;
                           byte var63 = 0;
                           Helper62 var4 = this;
                           Warp var65 = var4.warpModule;
                           int var66 = var65.intVal;
                           byte var5 = 1;
                           int var67 = var66 - var5;
                           int var64 = Math.max(var63, var67);
                           var56.intVal = var64;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
