package net.hachimi.client.mixin;

import net.minecraft.client.gui.screen.SplashTextRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashTextRenderer.class)
public class SplashTextRendererMixin {
   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void hachimi$hideSplashText(CallbackInfo var1) {
      var1.cancel();
   }
}
