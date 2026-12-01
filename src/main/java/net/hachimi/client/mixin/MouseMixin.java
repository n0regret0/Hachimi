package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.MouseOnMouseButtonEvent;
import net.hachimi.client.impl.event.MouseOnUpdateEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.Mouse;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {
   @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
   private void onMouseButton(long var1, int var3, int var4, int var5, CallbackInfo var6) {
      MouseOnMouseButtonEvent var7 = new MouseOnMouseButtonEvent(var3, var4);
      EventBus.INSTANCE.dispatch(var7);
      if (var7.isCanceled()) {
         var6.cancel();
      }
   }

   @Redirect(method = "updateMouse", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"))
   public void onUpdate(ClientPlayerEntity var1, double var2, double var4) {
      MouseOnUpdateEvent var6 = new MouseOnUpdateEvent(var2, var4);
      EventBus.INSTANCE.dispatch(var6);
      if (!var6.isCanceled()) {
         var1.changeLookDirection(var2, var4);
      }
   }
}
