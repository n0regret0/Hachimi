package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;

@Cancelable
public class HeldItemRendererRenderArmEvent extends Event {
   public final MatrixStack matrixStack;
   public final VertexConsumerProvider vertexConsumerProvider;
   public final int intVal;
   public final Arm arm;
   public final float floatVal;
   public final float floatVal1;
   public final PlayerEntityRenderer playerEntityRenderer;

   public HeldItemRendererRenderArmEvent(MatrixStack var1, VertexConsumerProvider var2, int var3, float var4, float var5, Arm var6, PlayerEntityRenderer var7) {
      this.matrixStack = var1;
      this.vertexConsumerProvider = var2;
      this.intVal = var3;
      this.floatVal = var4;
      this.floatVal1 = var5;
      this.arm = var6;
      this.playerEntityRenderer = var7;
   }
}
