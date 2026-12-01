package net.hachimi.client.util;

import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class Helper76 extends SpriteBillboardParticle {
   private static final Quaternionf QUATERNIONF = new Quaternionf(0.0F, -0.7F, 0.7F, 0.0F);
   private float floatVal;
   private final float floatVal1;
   private float floatVal2;

   protected Helper76(ClientWorld var1, double var2, double var4, double var6, SpriteProvider var8, double var9, double var11, double var13) {
      super(var1, var2, var4, var6, var9, var11, var13);
      this.floatVal = (float)var9;
      this.floatVal2 = (float)var11;
      this.floatVal1 = (float)var13;
      this.alpha = MathHelper.clamp(this.floatVal2, 0.0F, 1.0F);
      this.scale = 0.5F;
      this.maxAge = 40;
      this.gravityStrength = 0.0F;
      this.setSprite(var8);
   }

   @Override
   public void buildGeometry(VertexConsumer var1, Camera var2, float var3) {
      Vec3d var4 = var2.getPos();
      float var5 = (float)(MathHelper.lerp(var3, this.prevPosX, this.x) - var4.getX());
      float var6 = (float)(MathHelper.lerp(var3, this.prevPosY, this.y) - var4.getY());
      float var7 = (float)(MathHelper.lerp(var3, this.prevPosZ, this.z) - var4.getZ());
      float var8 = this.getSize(var3);
      Vector3f[] var9 = new Vector3f[]{
         new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, 1.0F, 0.0F), new Vector3f(1.0F, 1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F)
      };
      Vector3f[] var10 = new Vector3f[]{
         new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, -1.0F, 0.0F)
      };

      for (int var11 = 0; var11 < 4; var11++) {
         var9[var11].rotate(QUATERNIONF).mul(var8).add(var5, var6, var7);
         var10[var11].rotate(QUATERNIONF).mul(var8).add(var5, var6 - 0.1F, var7);
      }

      float var16 = this.getMinU();
      float var12 = this.getMaxU();
      float var13 = this.getMinV();
      float var14 = this.getMaxV();
      int var15 = this.getBrightness(var3);
      this.method1668(var1, var9[0], var12, var14, var15);
      this.method1668(var1, var9[1], var12, var13, var15);
      this.method1668(var1, var9[2], var16, var13, var15);
      this.method1668(var1, var9[3], var16, var14, var15);
      this.method1668(var1, var10[3], var16, var14, var15);
      this.method1668(var1, var10[2], var16, var13, var15);
      this.method1668(var1, var10[1], var12, var13, var15);
      this.method1668(var1, var10[0], var12, var14, var15);
   }

   private void method1668(VertexConsumer var1, Vector3f var2, float var3, float var4, int var5) {
      var1.vertex(var2.x(), var2.y(), var2.z()).texture(var3, var4).color(this.red, this.green, this.blue, this.alpha).light(var5);
   }

   @Override
   public void tick() {
      super.tick();
      this.scale = this.scale + this.floatVal * this.floatVal1;
      this.floatVal = MathHelper.clamp(this.floatVal - 1.0F / this.maxAge, 0.0F, 1.0F);
      this.floatVal2 = this.floatVal2 - 1.0F / this.maxAge;
      this.alpha = MathHelper.clamp(this.floatVal2, 0.0F, 1.0F);
   }

   @Override
   public ParticleTextureSheet getType() {
      return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
   }
}
