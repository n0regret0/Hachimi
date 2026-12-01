package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.mixin.PlayerMoveC2SPacketAccessor;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

public class AntiHunger extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;

   public AntiHunger() {
      super("AntiHunger", "Prevents hunger loss", COMBATMISCEnum.EXPLOITS);
      Boolean var33 = true;
      BooleanConfig var18 = new BooleanConfig("Sprint", "Spoofs the sprint state to prevent the server from knowing when the player sprints", var33);
      Config var13 = this.register(var18);
      this.config1 = var13;
      Boolean var37 = true;
      BooleanConfig var19 = new BooleanConfig("Ground", "Spoofs the ground state to prevent the server from knowing when the player jumps", var37);
      Config var15 = this.register(var19);
      this.config2 = var15;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !MINECRAFTCLIENT.player.isFallFlying() && !MINECRAFTCLIENT.player.isRiding()) {
         if (var1.getPacket417() instanceof PlayerMoveC2SPacket var4
            && this.config2.getValue()
            && !var4.isOnGround()
            && MINECRAFTCLIENT.player.fallDistance <= 3.0F) {
            PlayerMoveC2SPacketAccessor var34 = (PlayerMoveC2SPacketAccessor)(Object)var4;
            boolean var54;
            if (!MINECRAFTCLIENT.player.isRiding()) {
               var54 = true;
            } else {
               var54 = false;
            }

            var34.hookSetOnGround(var54);
         } else if (var1.getPacket417() instanceof ClientCommandC2SPacket var5 && this.config1.getValue()) {
            Mode var47 = var5.getMode();
            Mode var55 = Mode.START_SPRINTING;
            if (var47 != var55) {
               Mode var49 = var5.getMode();
               Mode var56 = Mode.STOP_SPRINTING;
               if (var49 == var56) {
                  ClientConnectionSendImmediatelyEvent var50 = var1;
                  var50.cancel();
               }
            } else {
               ClientConnectionSendImmediatelyEvent var58 = var1;
               var58.cancel();
            }
         }
      }
   }
}
