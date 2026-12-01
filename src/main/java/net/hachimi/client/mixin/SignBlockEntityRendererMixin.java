package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.SignBlockEntityRendererRenderTextEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.entity.SignText;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.SignBlockEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SignBlockEntityRenderer.class)
public class SignBlockEntityRendererMixin {
   @Inject(method = "renderText", at = @At("HEAD"), cancellable = true)
   private void hookRenderText(
      BlockPos var1, SignText var2, MatrixStack var3, VertexConsumerProvider var4, int var5, int var6, int var7, boolean var8, CallbackInfo var9
   ) {
      SignBlockEntityRendererRenderTextEvent var10 = new SignBlockEntityRendererRenderTextEvent();
      EventBus.INSTANCE.dispatch(var10);
      if (var10.isCanceled()) {
         var9.cancel();
      }
   }
}
