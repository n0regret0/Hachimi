package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.LimbAnimatorGetSpeedEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.LimbAnimator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LimbAnimator.class)
public class LimbAnimatorMixin {
   @Inject(method = "getSpeed()F", at = @At("HEAD"), cancellable = true)
   private void hookGetSpeed(CallbackInfoReturnable<Float> var1) {
      LimbAnimatorGetSpeedEvent var2 = new LimbAnimatorGetSpeedEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method137());
      }
   }

   @Inject(method = "getSpeed(F)F", at = @At("HEAD"), cancellable = true)
   private void hookGetSpeed(float var1, CallbackInfoReturnable<Float> var2) {
      LimbAnimatorGetSpeedEvent var3 = new LimbAnimatorGetSpeedEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
         var2.setReturnValue(var3.method137());
      }
   }
}
