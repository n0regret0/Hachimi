package net.hachimi.client.mixin;

import net.hachimi.client.util.Helper86;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public abstract class WorldMixin {
   @Inject(method = "getBlockState", at = @At("HEAD"), cancellable = true)
   public void hookGetBlockState(BlockPos var1, CallbackInfoReturnable<BlockState> var2) {
      BlockPos var3 = Helper86.blockPos;
      if (var3 != null && var3.equals(var1)) {
         var2.setReturnValue(Helper86.blockState);
      }
   }
}
