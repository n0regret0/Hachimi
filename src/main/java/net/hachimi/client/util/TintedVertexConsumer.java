package net.hachimi.client.util;

import net.minecraft.client.render.VertexConsumer;

public class TintedVertexConsumer implements VertexConsumer {
   private final VertexConsumer delegate;
   private final float tr;
   private final float tg;
   private final float tb;
   private final float ta;

   public TintedVertexConsumer(VertexConsumer var1, int var2) {
      this.delegate = var1;
      this.ta = (var2 >> 24 & 0xFF) / 255.0F;
      this.tr = (var2 >> 16 & 0xFF) / 255.0F;
      this.tg = (var2 >> 8 & 0xFF) / 255.0F;
      this.tb = (var2 & 0xFF) / 255.0F;
   }

   @Override
   public VertexConsumer vertex(float var1, float var2, float var3) {
      this.delegate.vertex(var1, var2, var3);
      return this;
   }

   @Override
   public VertexConsumer color(int var1, int var2, int var3, int var4) {
      this.delegate.color(Math.round(var1 * this.tr), Math.round(var2 * this.tg), Math.round(var3 * this.tb), Math.round(var4 * this.ta));
      return this;
   }

   @Override
   public VertexConsumer texture(float var1, float var2) {
      this.delegate.texture(var1, var2);
      return this;
   }

   @Override
   public VertexConsumer overlay(int var1, int var2) {
      this.delegate.overlay(var1, var2);
      return this;
   }

   @Override
   public VertexConsumer light(int var1, int var2) {
      this.delegate.light(var1, var2);
      return this;
   }

   @Override
   public VertexConsumer normal(float var1, float var2, float var3) {
      this.delegate.normal(var1, var2, var3);
      return this;
   }
}
