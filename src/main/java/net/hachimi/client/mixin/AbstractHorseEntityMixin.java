package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.AbstractHorseEntityIsSaddledEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.passive.AbstractHorseEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractHorseEntity.class)
public class AbstractHorseEntityMixin {
   @Inject(method = "isSaddled", at = @At("HEAD"), cancellable = true)
   private void hookIsSaddled(CallbackInfoReturnable<Boolean> var1) {
      AbstractHorseEntityIsSaddledEvent var2 = new AbstractHorseEntityIsSaddledEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(true);
      }
   }
}
