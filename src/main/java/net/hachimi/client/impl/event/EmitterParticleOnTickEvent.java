package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.particle.ParticleEffect;

@Cancelable
public class EmitterParticleOnTickEvent extends Event {
   private final ParticleEffect particleEffect;
   private int intVal;
   private int intVal1;

   public EmitterParticleOnTickEvent(ParticleEffect var1, int var2, int var3) {
      this.particleEffect = var1;
      this.intVal = var2;
      this.intVal1 = var3;
   }

   public ParticleEffect getParticleEffect420() {
      return this.particleEffect;
   }

   public int method76() {
      return this.intVal;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }

   public int method77() {
      return this.intVal1;
   }

   public void setValue199(int var1) {
      this.intVal1 = var1;
   }
}
