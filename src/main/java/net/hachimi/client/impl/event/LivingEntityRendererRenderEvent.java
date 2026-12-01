package net.hachimi.client.impl.event;

import java.util.List;
import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;

@Cancelable
public class LivingEntityRendererRenderEvent<T extends LivingEntity> extends Event {
   public final LivingEntityRenderer<T, EntityModel<T>> livingEntityRenderer;
   public final LivingEntity livingEntity;
   public final float floatVal;
   public final float floatVal1;
   public final MatrixStack matrixStack;
   public final VertexConsumerProvider vertexConsumerProvider;
   public final int intVal;
   public final RenderLayer renderLayer;
   public final EntityModel entityModel;
   public final List<FeatureRenderer<T, EntityModel<T>>> list;

   public LivingEntityRendererRenderEvent(
      LivingEntityRenderer<T, EntityModel<T>> var1,
      LivingEntity var2,
      float var3,
      float var4,
      MatrixStack var5,
      VertexConsumerProvider var6,
      int var7,
      EntityModel var8,
      RenderLayer var9,
      List<FeatureRenderer<T, EntityModel<T>>> var10
   ) {
      this.livingEntityRenderer = var1;
      this.livingEntity = var2;
      this.floatVal = var3;
      this.floatVal1 = var4;
      this.matrixStack = var5;
      this.vertexConsumerProvider = var6;
      this.intVal = var7;
      this.entityModel = var8;
      this.renderLayer = var9;
      this.list = var10;
   }
}
