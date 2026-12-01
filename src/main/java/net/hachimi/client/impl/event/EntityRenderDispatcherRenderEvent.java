package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;

public class EntityRenderDispatcherRenderEvent extends Event {
   public final Entity entity;
   public final double doubleVal;
   public final double doubleVal1;
   public final double doubleVal2;
   public final float floatVal;
   public final float floatVal3;
   public final MatrixStack matrixStack;
   public final VertexConsumerProvider vertexConsumerProvider;

   public EntityRenderDispatcherRenderEvent(
      Entity var1, double var2, double var4, double var6, float var8, float var9, MatrixStack var10, VertexConsumerProvider var11
   ) {
      this.entity = var1;
      this.doubleVal = var2;
      this.doubleVal1 = var4;
      this.doubleVal2 = var6;
      this.floatVal = var8;
      this.floatVal3 = var9;
      this.matrixStack = var10;
      this.vertexConsumerProvider = var11;
   }
}
