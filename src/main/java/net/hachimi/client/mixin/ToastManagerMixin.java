package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ToastManagerDrawEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.ToastManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ToastManager.class)
public class ToastManagerMixin {
   @Inject(method = "draw", at = @At("HEAD"), cancellable = true)
   private void hookDraw(DrawContext var1, CallbackInfo var2) {
      ToastManagerDrawEvent var3 = new ToastManagerDrawEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }
}
