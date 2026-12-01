package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.KeyboardInputTickPreEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {
   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   private void hookTick$Pre(boolean var1, float var2, CallbackInfo var3) {
      KeyboardInputTickPreEvent var4 = new KeyboardInputTickPreEvent((Input)(Object)this);
      var4.setStage(StageEvent.EventStage.PRE);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(
      method = "tick",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/input/KeyboardInput;sneaking:Z", shift = Shift.AFTER),
      cancellable = true
   )
   private void hookTick$Post(boolean var1, float var2, CallbackInfo var3) {
      KeyboardInputTickPreEvent var4 = new KeyboardInputTickPreEvent((Input)(Object)this);
      var4.setStage(StageEvent.EventStage.POST);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }
}
