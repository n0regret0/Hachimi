package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;

public class XCarry extends Toggle {
   Config<Boolean> config1;

   public XCarry() {
      super("XCarry", "Allow player to carry items in the crafting slots", COMBATMISCEnum.EXPLOITS);
      Boolean var24 = false;
      BooleanConfig var15 = new BooleanConfig("ForceCancel", "Cancels all close window packets", var24);
      Config var12 = this.register(var15);
      this.config1 = var12;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Packet var5 = var1.getPacket417();
         if (var5 instanceof CloseHandledScreenC2SPacket) {
            int var14 = ((CloseHandledScreenC2SPacket)var5).getSyncId();
            int var23 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
            if (var14 != var23) {
               if (this.config1.getValue()) {
                  ClientConnectionSendImmediatelyEvent var20 = var1;
                  var20.cancel();
               }
            } else {
               ClientConnectionSendImmediatelyEvent var24 = var1;
               var24.cancel();
            }
         }
      }
   }
}
