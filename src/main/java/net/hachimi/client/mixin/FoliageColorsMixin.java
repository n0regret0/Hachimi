package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.BiomeGetFoliageColorEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.world.biome.FoliageColors;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FoliageColors.class)
public class FoliageColorsMixin {
   @Inject(method = "getDefaultColor", at = @At("HEAD"), cancellable = true)
   private static void hookGetDefaultColor(CallbackInfoReturnable<Integer> var0) {
      BiomeGetFoliageColorEvent var1 = new BiomeGetFoliageColorEvent();
      EventBus.INSTANCE.dispatch(var1);
      if (var1.isCanceled()) {
         var0.cancel();
         var0.setReturnValue(var1.method76());
      }
   }
}
