package net.hachimi.client.impl.event;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.entry.RegistryEntry;

public class LivingEntityRemoveStatusEffectEvent extends ClientEvent6 {
   private final RegistryEntry<StatusEffect> registryEntry;

   public LivingEntityRemoveStatusEffectEvent(RegistryEntry<StatusEffect> var1) {
      super(null);
      this.registryEntry = var1;
   }

   public RegistryEntry<StatusEffect> getRegistryEntry379() {
      return this.registryEntry;
   }
}
