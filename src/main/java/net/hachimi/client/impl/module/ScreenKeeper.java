package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenEvent;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;

public class ScreenKeeper extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   private boolean flag;

   public ScreenKeeper() {
      super("ScreenKeeper", "Prevents your screen from being closed by portals or the server", COMBATMISCEnum.EXPLOITS);
      Boolean var35 = true;
      BooleanConfig var20 = new BooleanConfig("Portal", "Prevent portal from closing your screen", var35);
      Config var14 = this.register(var20);
      this.config1 = var14;
      Boolean var39 = false;
      BooleanConfig var21 = new BooleanConfig("Server", "Cancel server-side CloseScreen packet", var39);
      Config var16 = this.register(var21);
      this.config2 = var16;
      this.flag = false;
   }

   @EventListener
   public void onMinecraftClient2SetScreenEvent(MinecraftClient2SetScreenEvent var1) {
      if (this.config1.getValue()) {
         if (MINECRAFTCLIENT.currentScreen != null) {
            if (var1.getScreen353() == null) {
               this.setValue416(true);
            } else {
               ScreenKeeper var13 = this;
               boolean var14 = false;
               var13.setValue416(var14);
            }
         } else {
            ScreenKeeper var15 = this;
            boolean var16 = false;
            var15.setValue416(var16);
         }
      }
   }

   public void setValue416(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag87() {
      boolean var10;
      if (this.isFlag84()) {
         if (this.config1.getValue() && this.flag) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (this.config2.getValue()) {
         if (MINECRAFTCLIENT.player != null) {
            int var13 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
            int var20 = MINECRAFTCLIENT.player.playerScreenHandler.syncId;
            if (var13 == var20) {
               if (var1.getPacket417() instanceof CloseScreenS2CPacket) {
                  var1.cancel();
               }
            }
         }
      }
   }
}
