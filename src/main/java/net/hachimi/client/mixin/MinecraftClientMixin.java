package net.hachimi.client.mixin;

import net.hachimi.client.impl.module.AdaptiveFPS;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
   @Inject(method = "getFramerateLimit", at = @At("RETURN"), cancellable = true)
   private void onGetFramerateLimit(CallbackInfoReturnable<Integer> var1) {
      AdaptiveFPS var2 = AdaptiveFPS.getAdaptiveFPSModule1281();
      if (var2 != null) {
         int var3 = var2.method76();
         if (var3 >= 0) {
            var1.setReturnValue(var3);
         }
      }
   }
}
