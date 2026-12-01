package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ItemEntityTickEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public class ItemEntityMixin {
   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   private void hookTick(CallbackInfo var1) {
      ItemEntityTickEvent var2 = new ItemEntityTickEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
      }
   }
}
