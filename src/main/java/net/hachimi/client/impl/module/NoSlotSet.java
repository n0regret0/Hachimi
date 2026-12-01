package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;

public class NoSlotSet extends Toggle {
   private final Helper98 helper98;

   public NoSlotSet() {
      super("NoSlotSet", "Prevents server from forcing slot set", COMBATMISCEnum.PLAYER);
      Helper98 var8 = new Helper98();
      this.helper98 = var8;
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      this.helper98.execute1919();
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      Helper98 var7 = this.helper98;
      Integer var26 = 500;
      if (var7.method1912(var26) && MINECRAFTCLIENT.player != null && var1.getPacket417() instanceof UpdateSelectedSlotS2CPacket var5) {
         var1.cancel();
         Managers.manager6.execute51();
         ClientPlayNetworkHandler var21 = MINECRAFTCLIENT.player.networkHandler;
         int var29 = var5.getSlot();
         UpdateSelectedSlotC2SPacket var27 = new UpdateSelectedSlotC2SPacket(var29);
         var21.sendPacket(var27);
         Managers.manager6.execute51();
         ClientPlayNetworkHandler var25 = MINECRAFTCLIENT.player.networkHandler;
         int var33 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         UpdateSelectedSlotC2SPacket var28 = new UpdateSelectedSlotC2SPacket(var33);
         var25.sendPacket(var28);
      }
   }
}
