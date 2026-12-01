package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.AbstractBlockAbstractBlockStateOnGetEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlockState.class)
public class AbstractBlock_AbstractBlockStateMixin {
   @Inject(
      method = "getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/shape/VoxelShape;",
      at = @At("RETURN"),
      cancellable = true
   )
   private void onGetCollisionShape(BlockView var1, BlockPos var2, CallbackInfoReturnable<VoxelShape> var3) {
      if (Managers.isFlag1796() && EventBus.INSTANCE != null) {
         MinecraftClient var4 = MinecraftClient.getInstance();
         if (var4 != null && var4.world != null && var1 == var4.world) {
            AbstractBlockAbstractBlockStateOnGetEvent var5 = new AbstractBlockAbstractBlockStateOnGetEvent(var2, (VoxelShape)var3.getReturnValue());
            EventBus.INSTANCE.dispatch(var5);
            if (var5.isCancelled()) {
               var3.setReturnValue(var5.getVoxelShape431());
            }
         }
      }
   }
}
