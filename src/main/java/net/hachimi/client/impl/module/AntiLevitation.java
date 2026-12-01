package net.hachimi.client.impl.module;

import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.LivingEntityHasStatusEffectEvent;
import net.hachimi.eventbus.annotation.EventListener;

public class AntiLevitation extends Toggle {
   public AntiLevitation() {
      super("AntiLevitation", "Prevents the player from being levitated", COMBATMISCEnum.MOVEMENT);
   }

   @EventListener
   public void onLivingEntityHasStatusEffectEvent(LivingEntityHasStatusEffectEvent var1) {
      var1.cancel();
   }
}
