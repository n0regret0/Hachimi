package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2DoAttackEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class NoHitDelay extends Toggle {
   public NoHitDelay() {
      super("NoHitDelay", "Removes vanilla attack delay", COMBATMISCEnum.COMBAT);
   }

   @EventListener
   public void onMinecraftClient2DoAttackEvent(MinecraftClient2DoAttackEvent var1) {
      var1.cancel();
   }
}
