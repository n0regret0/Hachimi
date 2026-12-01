package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.WitherSkullEntityRendererRenderEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.WitherSkullEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.projectile.WitherSkullEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WitherSkullEntityRenderer.class)
public class WitherSkullEntityRendererMixin {
   @Inject(
      method = "render(Lnet/minecraft/entity/projectile/WitherSkullEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hookRender(WitherSkullEntity var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      WitherSkullEntityRendererRenderEvent var8 = new WitherSkullEntityRendererRenderEvent();
      EventBus.INSTANCE.dispatch(var8);
      if (var8.isCanceled()) {
         var7.cancel();
      }
   }
}
