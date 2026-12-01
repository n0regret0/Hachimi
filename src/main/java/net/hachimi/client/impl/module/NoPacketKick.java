package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionExceptionCaughtEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class NoPacketKick extends Toggle {
   public NoPacketKick() {
      super("NoPacketKick", "Prevents getting kicked by packets", COMBATMISCEnum.MISC);
   }

   @EventListener
   public void onClientConnectionExceptionCaughtEvent(ClientConnectionExceptionCaughtEvent var1) {
      var1.cancel();
   }
}
