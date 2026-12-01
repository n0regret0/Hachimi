package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.effect.StatusEffectInstance;

public class ClientEvent6 extends Event {
   private final StatusEffectInstance statusEffectInstance;

   public ClientEvent6(StatusEffectInstance var1) {
      this.statusEffectInstance = var1;
   }

   public StatusEffectInstance getStatusEffectInstance378() {
      return this.statusEffectInstance;
   }
}
