package net.hachimi.client.mixin;

import java.awt.Color;
import net.hachimi.client.impl.event.BiomeGetFogColorEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.DimensionEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DimensionEffects.class)
public class DimensionEffectsMixin {
   @Inject(method = "getFogColorOverride", at = @At("HEAD"), cancellable = true)
   private void hookGetFogColorOverride(float var1, float var2, CallbackInfoReturnable<float[]> var3) {
      BiomeGetFogColorEvent var4 = new BiomeGetFogColorEvent(var2);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         Color var5 = var4.getColor368();
         var3.cancel();
         var3.setReturnValue(new float[]{var5.getRed() / 255.0F, var5.getGreen() / 255.0F, var5.getBlue() / 255.0F, 1.0F});
      }
   }
}
