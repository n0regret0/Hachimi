package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;

@Cancelable
public class ParticleManagerAddParticleEvent extends Event {
   private final ParticleEffect particleEffect;

   public ParticleManagerAddParticleEvent(ParticleEffect var1) {
      this.particleEffect = var1;
   }

   public ParticleEffect getParticleEffect420() {
      return this.particleEffect;
   }

   public ParticleType<?> getParticleType421() {
      return this.particleEffect.getType();
   }
}
