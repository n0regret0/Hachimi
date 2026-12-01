package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.BlockRenderManagerRenderBlockEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockRenderManager.class)
public class BlockRenderManagerMixin {
   @Inject(method = "renderBlock", at = @At("HEAD"), cancellable = true)
   private void hookRenderBlock(
      BlockState var1, BlockPos var2, BlockRenderView var3, MatrixStack var4, VertexConsumer var5, boolean var6, Random var7, CallbackInfo var8
   ) {
      BlockRenderManagerRenderBlockEvent var9 = new BlockRenderManagerRenderBlockEvent(var1, var2);
      EventBus.INSTANCE.dispatch(var9);
      if (var9.isCanceled()) {
         var8.cancel();
      }
   }
}
