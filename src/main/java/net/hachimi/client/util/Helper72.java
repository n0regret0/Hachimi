package net.hachimi.client.util;

import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;

public class Helper72 extends SpriteBillboardParticle {
   private final SpriteProvider spriteProvider;

   protected Helper72(ClientWorld var1, double var2, double var4, double var6, SpriteProvider var8) {
      super(var1, var2, var4, var6, 0.0, 0.0, 0.0);
      this.spriteProvider = var8;
      this.maxAge = 8;
      this.scale = 1.8F;
      this.gravityStrength = 0.0F;
      this.alpha = 0.85F;
      this.setSprite(var8);
   }

   @Override
   public void tick() {
      super.tick();
      this.setSpriteForAge(this.spriteProvider);
      this.alpha = Math.max(0.0F, 0.85F * (1.0F - (float)this.age / this.maxAge));
      this.scale += 0.08F;
   }

   @Override
   public ParticleTextureSheet getType() {
      return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
   }
}
