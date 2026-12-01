package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.BiomeColorsGetColorEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import net.minecraft.world.biome.ColorResolver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BiomeColors.class)
public class BiomeColorsMixin implements Interface30 {
   @Inject(method = "getColor", at = @At("HEAD"), cancellable = true)
   private static void hookGetColor(BlockRenderView var0, BlockPos var1, ColorResolver var2, CallbackInfoReturnable<Integer> var3) {
      if (MINECRAFTCLIENT.world != null) {
         BiomeColorsGetColorEvent var4 = new BiomeColorsGetColorEvent(var2);
         EventBus.INSTANCE.dispatch(var4);
         if (var4.isCanceled()) {
            var3.cancel();
            var3.setReturnValue(var4.method76());
         }
      }
   }
}
