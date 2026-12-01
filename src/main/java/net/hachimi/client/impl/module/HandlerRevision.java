package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.mixin.ScreenHandlerAccessor;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.screen.ScreenHandler;

public class HandlerRevision extends Toggle {
   Config<Boolean> config1;

   public HandlerRevision() {
      super("HandlerRevision", "Automatically re-syncs your screen handler", COMBATMISCEnum.EXPLOIT);
      Boolean var24 = false;
      BooleanConfig var15 = new BooleanConfig("Debug", "Send a chat message when the container is desynced", var24);
      Config var12 = this.register(var15);
      this.config1 = var12;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof InventoryS2CPacket var9) {
            ScreenHandler var59 = MINECRAFTCLIENT.player.currentScreenHandler;
            int var23 = var59.syncId;
            int var36 = var9.getSyncId();
            if (var23 == var36) {
               int var11 = var9.getRevision();
               if (var11 > 0) {
                  int var27 = var11;
                  int var38 = var59.getRevision();
                  if (var27 < var38) {
                     if (this.config1.getValue()) {
                        Object[] var45 = new Object[4];
                        Integer var49 = var11;
                        var45[0] = var49;
                        Integer var52 = var59.getRevision();
                        var45[1] = var52;
                        Integer var55 = var59.syncId;
                        var45[2] = var55;
                        Integer var58 = var11 + 1;
                        var45[3] = var58;
                        String var41 = String.format("%s != %s, (cont: %s) new rev -> %s", var45);
                        this.setValue55(var41);
                     }

                     ScreenHandlerAccessor var35 = (ScreenHandlerAccessor)(Object)var59;
                     int var43 = var59.nextRevision();
                     var35.hookSetRevision(var43);
                  }
               }
            }
         }
      }
   }
}
