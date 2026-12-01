package net.hachimi.client.util;

import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;

public class Helper74 extends SpriteBillboardParticle {
   private float floatVal;
   private final float floatVal1;

   protected Helper74(ClientWorld var1, double var2, double var4, double var6, SpriteProvider var8, double var9, double var11, double var13) {
      super(var1, var2, var4, var6, 0.0, var11, var13);
      this.alpha = 1.0F;
      this.floatVal1 = (float)var9;
      this.maxAge = 20;
      this.floatVal = 0.0F;
      this.gravityStrength = 0.0F;
      this.setSprite(var8);
   }

   @Override
   public void tick() {
      super.tick();
      this.alpha = MathHelper.clamp((1.0F - this.floatVal) * 1.5F, 0.2F, 1.0F) - 0.2F;
      this.floatVal = this.floatVal + 1.0F / this.maxAge;
      this.scale = this.alpha * this.floatVal1;
   }

   @Override
   public ParticleTextureSheet getType() {
      return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
   }
}
