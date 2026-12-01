package net.hachimi.client.impl.event;

import net.minecraft.entity.effect.StatusEffectInstance;

public class LivingEntityAddStatusEffectEvent extends ClientEvent6 {
   public LivingEntityAddStatusEffectEvent(StatusEffectInstance var1) {
      super(var1);
   }
}
