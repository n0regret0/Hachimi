package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.GameMenuScreenDisconnectEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.gui.screen.GameMenuScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public class GameMenuScreenMixin {
   @Inject(method = "disconnect", at = @At("HEAD"), cancellable = true)
   private void hookDisconnect(CallbackInfo var1) {
      GameMenuScreenDisconnectEvent var2 = new GameMenuScreenDisconnectEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
      }
   }
}
