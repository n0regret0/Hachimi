package net.hachimi.client.util;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;

public class Helper73 implements ParticleFactory<SimpleParticleType> {
   private final SpriteProvider spriteProvider;

   public Helper73(SpriteProvider var1) {
      this.spriteProvider = var1;
   }

   public Particle createParticle(SimpleParticleType var1, ClientWorld var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      return new Helper72(var2, var3, var5, var7, this.spriteProvider);
   }
}
