package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.LivingEntityTickMovementEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class NoJumpDelay extends Toggle {
   public NoJumpDelay() {
      super("NoJumpDelay", "Removes the vanilla jump delay", COMBATMISCEnum.MOVEMENT);
   }

   @EventListener
   public void onLivingEntityTickMovementEvent(LivingEntityTickMovementEvent var1) {
      var1.cancel();
   }
}
