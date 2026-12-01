package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class NoMineAnimation extends Toggle {
   public NoMineAnimation() {
      super("NoMineAnimation", "Prevents the serverside mine animation", COMBATMISCEnum.EXPLOITS);
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof PlayerActionC2SPacket var7) {
         Action var15 = var7.getAction();
         Action var3 = Action.START_DESTROY_BLOCK;
         if (var15 == var3) {
            SingleplayerManager var16 = Managers.singleplayerManager;
            Action var4 = Action.ABORT_DESTROY_BLOCK;
            BlockPos var18 = var7.getPos();
            Direction var19 = var7.getDirection();
            PlayerActionC2SPacket var17 = new PlayerActionC2SPacket(var4, var18, var19);
            var16.setValue612(var17);
         }
      }
   }
}
