package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.world.biome.BiomeParticleConfig;

@Cancelable
public class BiomeEffectsGetParticleConfigEvent extends Event {
   private BiomeParticleConfig biomeParticleConfig;

   public BiomeParticleConfig getBiomeParticleConfig355() {
      return this.biomeParticleConfig;
   }

   public void setValue356(BiomeParticleConfig var1) {
      this.biomeParticleConfig = var1;
   }
}
