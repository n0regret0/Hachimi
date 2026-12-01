package net.hachimi.client.mixin;

import java.util.Optional;
import net.hachimi.client.impl.event.BiomeEffectsGetParticleConfigEvent;
import net.hachimi.client.impl.event.BiomeEffectsGetSkyColorEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.world.biome.BiomeEffects;
import net.minecraft.world.biome.BiomeParticleConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BiomeEffects.class)
public class BiomeEffectsMixin {
   @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
   private void hookGetSkyColor(CallbackInfoReturnable<Integer> var1) {
      BiomeEffectsGetSkyColorEvent var2 = new BiomeEffectsGetSkyColorEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method76());
      }
   }

   @Inject(method = "getParticleConfig", at = @At("HEAD"), cancellable = true)
   private void hookGetParticleConfig(CallbackInfoReturnable<Optional<BiomeParticleConfig>> var1) {
      BiomeEffectsGetParticleConfigEvent var2 = new BiomeEffectsGetParticleConfigEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(Optional.ofNullable(var2.getBiomeParticleConfig355()));
      }
   }
}
