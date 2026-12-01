package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.EntityRendererRenderLabelIfPresentEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
   @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
   public void hookRenderLabelIfPresent(Entity var1, Text var2, MatrixStack var3, VertexConsumerProvider var4, int var5, float var6, CallbackInfo var7) {
      EntityRendererRenderLabelIfPresentEvent var8 = new EntityRendererRenderLabelIfPresentEvent(var1);
      EventBus.INSTANCE.dispatch(var8);
      if (var8.isCanceled()) {
         var7.cancel();
      }
   }
}
