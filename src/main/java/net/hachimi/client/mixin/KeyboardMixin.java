package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.KeyboardOnKeyEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class KeyboardMixin {
   @Shadow
   @Final
   private MinecraftClient client;

   @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
   private void hookOnKey(long var1, int var3, int var4, int var5, int var6, CallbackInfo var7) {
      if (this.client.getWindow().getHandle() == var1) {
         KeyboardOnKeyEvent var8 = new KeyboardOnKeyEvent(var3, var5);
         EventBus.INSTANCE.dispatch(var8);
         if (var8.isCanceled()) {
            var7.cancel();
         }
      }
   }
}
