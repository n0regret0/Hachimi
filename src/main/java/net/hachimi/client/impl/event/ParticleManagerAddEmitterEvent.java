package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.particle.ParticleEffect;

@Cancelable
public class ParticleManagerAddEmitterEvent extends ParticleManagerAddParticleEvent {
   public ParticleManagerAddEmitterEvent(ParticleEffect var1) {
      super(var1);
   }
}
