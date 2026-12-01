package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ShulkerBoxSlotCanInsertEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.ShulkerBoxSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ShulkerBoxSlot.class)
public class ShulkerBoxSlotMixin {
   @Inject(method = "canInsert", at = @At("HEAD"), cancellable = true)
   private void hookCanInsert(ItemStack var1, CallbackInfoReturnable<Boolean> var2) {
      ShulkerBoxSlotCanInsertEvent var3 = new ShulkerBoxSlotCanInsertEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
         var2.setReturnValue(true);
      }
   }
}
