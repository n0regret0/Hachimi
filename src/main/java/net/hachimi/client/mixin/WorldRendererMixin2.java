package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.WorldRenderer2IsThirdPersonEvent;
import net.hachimi.client.impl.event.WorldRenderer2RenderEntityEvent;
import net.hachimi.client.impl.event.WorldRenderer2RenderWorldBorderEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin2 implements Interface30 {
   @Inject(method = "renderWorldBorder", at = @At("HEAD"), cancellable = true)
   private void hookRenderWorldBorder(Camera var1, CallbackInfo var2) {
      WorldRenderer2RenderWorldBorderEvent var3 = new WorldRenderer2RenderWorldBorderEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;isThirdPerson()Z"))
   private boolean hookIsThirdPerson(boolean var1, RenderTickCounter var2, boolean var3, Camera var4) {
      WorldRenderer2IsThirdPersonEvent var5 = new WorldRenderer2IsThirdPersonEvent(var4);
      EventBus.INSTANCE.dispatch(var5);
      return var5.isCanceled() ? true : var1;
   }

   @Inject(method = "renderEntity", at = @At("HEAD"), cancellable = true)
   private void hookRenderEntity(
      Entity var1, double var2, double var4, double var6, float var8, MatrixStack var9, VertexConsumerProvider var10, CallbackInfo var11
   ) {
      WorldRenderer2RenderEntityEvent var12 = new WorldRenderer2RenderEntityEvent(var1);
      EventBus.INSTANCE.dispatch(var12);
      if (var12.isCanceled()) {
         var11.cancel();
      }
   }
}
