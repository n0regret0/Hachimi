package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.EntityRenderDispatcherRenderEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {
   @Inject(method = "render", at = @At("RETURN"))
   private void hookRender(
      Entity var1,
      double var2,
      double var4,
      double var6,
      float var8,
      float var9,
      MatrixStack var10,
      VertexConsumerProvider var11,
      int var12,
      CallbackInfo var13
   ) {
      EntityRenderDispatcherRenderEvent var14 = new EntityRenderDispatcherRenderEvent(var1, var2, var4, var6, var8, var9, var10, var11);
      EventBus.INSTANCE.dispatch(var14);
   }
}
