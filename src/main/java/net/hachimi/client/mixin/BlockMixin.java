package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.BlockGetSlipperinessEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockMixin {
   @Inject(method = "getSlipperiness", at = @At("RETURN"), cancellable = true)
   private void hookGetSlipperiness(CallbackInfoReturnable<Float> var1) {
      BlockGetSlipperinessEvent var2 = new BlockGetSlipperinessEvent((Block)(Object)this, var1.getReturnValueF());
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method137());
      }
   }
}
