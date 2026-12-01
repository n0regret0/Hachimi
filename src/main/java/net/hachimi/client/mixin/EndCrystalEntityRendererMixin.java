package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.EndCrystalEntityRendererRenderEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.render.entity.EnderDragonEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EndCrystalEntityRenderer.class)
public class EndCrystalEntityRendererMixin {
   @Shadow
   @Final
   private ModelPart core;
   @Shadow
   @Final
   private ModelPart frame;
   @Shadow
   @Final
   private static RenderLayer END_CRYSTAL;
   @Shadow
   @Final
   private ModelPart bottom;
   @Shadow
   @Final
   private static float SINE_45_DEGREES;

   @Inject(
      method = "render(Lnet/minecraft/entity/decoration/EndCrystalEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hookRender(EndCrystalEntity var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      EndCrystalEntityRendererRenderEvent var8 = new EndCrystalEntityRendererRenderEvent(var1, var2, var3, var4, var6, this.core, this.frame);
      EventBus.INSTANCE.dispatch(var8);
      var7.cancel();
      if (!var8.isCanceled()) {
         var4.push();
         float var9 = (!var8.isFlag84() ? -1.2F : EndCrystalEntityRenderer.getYOffset(var1, var3)) + var8.method366();
         float var10 = (var1.endCrystalAge + var3) * var8.method137() * 3.0F;
         VertexConsumer var11 = var5.getBuffer(END_CRYSTAL);
         var4.push();
         var4.scale(var8.method363(), var8.method363(), var8.method363());
         var4.scale(2.0F, 2.0F, 2.0F);
         var4.translate(0.0F, -0.5F, 0.0F);
         int var12 = OverlayTexture.DEFAULT_UV;
         if (var1.shouldShowBottom()) {
            this.bottom.render(var4, var11, var6, var12);
         }

         var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var10));
         var4.translate(0.0F, 1.5F + var9 / 2.0F, 0.0F);
         var4.multiply(new Quaternionf().setAngleAxis(1.0471976F, SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
         this.frame.render(var4, var11, var6, var12);
         float var13 = 0.875F;
         var4.scale(0.875F, 0.875F, 0.875F);
         var4.multiply(new Quaternionf().setAngleAxis(1.0471976F, SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
         var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var10));
         this.frame.render(var4, var11, var6, var12);
         var4.scale(0.875F, 0.875F, 0.875F);
         var4.multiply(new Quaternionf().setAngleAxis(1.0471976F, SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
         var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var10));
         this.core.render(var4, var11, var6, var12);
         var4.scale(1.0F / var8.method363(), 1.0F / var8.method363(), 1.0F / var8.method363());
         var4.pop();
         var4.pop();
         BlockPos var14 = var1.getBeamTarget();
         if (var14 != null) {
            float var15 = var14.getX() + 0.5F;
            float var16 = var14.getY() + 0.5F;
            float var17 = var14.getZ() + 0.5F;
            float var18 = (float)(var15 - var1.getX());
            float var19 = (float)(var16 - var1.getY());
            float var20 = (float)(var17 - var1.getZ());
            var4.translate(var18, var19, var20);
            EnderDragonEntityRenderer.renderCrystalBeam(-var18, -var19 + var9, -var20, var3, var1.endCrystalAge, var4, var5, var6);
         }
      }
   }
}
