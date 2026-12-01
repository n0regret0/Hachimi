package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.BiomeGetFogColorEvent;
import net.hachimi.client.impl.event.BiomeGetFoliageColorEvent;
import net.hachimi.client.impl.event.BiomeGetGrassColorAtEvent;
import net.hachimi.client.impl.event.BiomeGetWaterColorEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeEffects;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public class BiomeMixin {
   @Shadow
   @Final
   private BiomeEffects effects;

   @Inject(method = "getFogColor", at = @At("HEAD"), cancellable = true)
   private void hookGetFogColor(CallbackInfoReturnable<Integer> var1) {
      BiomeGetFogColorEvent var2 = new BiomeGetFogColorEvent(0.0F);
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method76());
      }
   }

   @Inject(method = "getWaterColor", at = @At("HEAD"), cancellable = true)
   private void hookGetWaterColor(CallbackInfoReturnable<Integer> var1) {
      BiomeGetWaterColorEvent var2 = new BiomeGetWaterColorEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method76());
      }
   }

   @Inject(method = "getWaterFogColor", at = @At("HEAD"), cancellable = true)
   private void hookGetWaterFogColor(CallbackInfoReturnable<Integer> var1) {
      BiomeGetWaterColorEvent var2 = new BiomeGetWaterColorEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method76());
      }
   }

   @Inject(method = "getGrassColorAt", at = @At("HEAD"), cancellable = true)
   private void hookGetGrassColorAt(double var1, double var3, CallbackInfoReturnable<Integer> var5) {
      BiomeGetGrassColorAtEvent var6 = new BiomeGetGrassColorAtEvent();
      EventBus.INSTANCE.dispatch(var6);
      if (var6.isCanceled()) {
         var5.cancel();
         int var7 = this.effects.getGrassColorModifier().getModifiedGrassColor(var1, var3, var6.method76());
         var5.setReturnValue(var7);
      }
   }

   @Inject(method = "getDefaultGrassColor", at = @At("HEAD"), cancellable = true)
   private void hookGetDefaultGrassColor(CallbackInfoReturnable<Integer> var1) {
      BiomeGetGrassColorAtEvent var2 = new BiomeGetGrassColorAtEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method76());
      }
   }

   @Inject(method = "getFoliageColor", at = @At("HEAD"), cancellable = true)
   private void hookGetFoliageColor(CallbackInfoReturnable<Integer> var1) {
      BiomeGetFoliageColorEvent var2 = new BiomeGetFoliageColorEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method76());
      }
   }
}
