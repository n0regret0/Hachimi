package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.BlockEntityRenderDispatcherRenderEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityRenderDispatcher.class)
public class BlockEntityRenderDispatcherMixin {
   @Inject(
      method = "render(Lnet/minecraft/block/entity/BlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V",
      at = @At("HEAD")
   )
   private void hookRender(BlockEntity var1, float var2, MatrixStack var3, VertexConsumerProvider var4, CallbackInfo var5) {
      BlockEntityRenderDispatcherRenderEvent var6 = new BlockEntityRenderDispatcherRenderEvent(var1);
      EventBus.INSTANCE.dispatch(var6);
   }
}
