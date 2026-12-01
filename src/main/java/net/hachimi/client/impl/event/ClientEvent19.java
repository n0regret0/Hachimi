package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;

@Cancelable
public class ClientEvent19 extends Event {
   private final LivingEntity livingEntity;
   private final EntityModel<?> entityModel;
   private final MatrixStack matrixStack;
   private final VertexConsumer vertexConsumer;
   private final int intVal;
   private final int intVal1;
   private final float floatVal;
   private final float floatVal2;
   private final float floatVal3;
   private final float floatVal4;

   public ClientEvent19(
      LivingEntity var1, EntityModel<?> var2, MatrixStack var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9, float var10
   ) {
      this.livingEntity = var1;
      this.entityModel = var2;
      this.matrixStack = var3;
      this.vertexConsumer = var4;
      this.intVal = var5;
      this.intVal1 = var6;
      this.floatVal = var7;
      this.floatVal2 = var8;
      this.floatVal3 = var9;
      this.floatVal4 = var10;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
   }

   public EntityModel<?> getEntityModel427() {
      return this.entityModel;
   }

   public MatrixStack getMatrixStack135() {
      return this.matrixStack;
   }

   public VertexConsumer getVertexConsumer428() {
      return this.vertexConsumer;
   }

   public int method76() {
      return this.intVal;
   }

   public int method77() {
      return this.intVal1;
   }

   public float method137() {
      return this.floatVal;
   }

   public float method363() {
      return this.floatVal2;
   }

   public float method366() {
      return this.floatVal3;
   }

   public float method429() {
      return this.floatVal4;
   }
}
