package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ChunkSkyLightProviderRecalculateLeveEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.world.chunk.light.ChunkSkyLightProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkSkyLightProvider.class)
public class ChunkSkyLightProviderMixin {
   @Inject(method = "method_51531", at = @At("HEAD"), cancellable = true)
   private void hookRecalculateLevel(long var1, long var3, int var5, CallbackInfo var6) {
      ChunkSkyLightProviderRecalculateLeveEvent var7 = new ChunkSkyLightProviderRecalculateLeveEvent();
      EventBus.INSTANCE.dispatch(var7);
      if (var7.isCanceled()) {
         var6.cancel();
      }
   }
}
