package net.hachimi.client.mixin;

import net.hachimi.client.util.TextSeeThroughHelper;
import net.minecraft.client.font.TextRenderLayerSet;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TextRenderLayerSet.class)
public class TextRenderLayerSetMixin {
   @Inject(method = "of", at = @At("HEAD"), cancellable = true)
   private static void hookOf(Identifier var0, CallbackInfoReturnable<TextRenderLayerSet> var1) {
      var1.cancel();
      var1.setReturnValue(
         new TextRenderLayerSet(
            TextSeeThroughHelper.FUNCTION8.apply(var0), TextSeeThroughHelper.FUNCTION13.apply(var0), TextSeeThroughHelper.FUNCTION11.apply(var0)
         )
      );
   }

   @Inject(method = "ofIntensity", at = @At("HEAD"), cancellable = true)
   private static void hookOfIntensity(Identifier var0, CallbackInfoReturnable<TextRenderLayerSet> var1) {
      var1.cancel();
      var1.setReturnValue(
         new TextRenderLayerSet(
            TextSeeThroughHelper.FUNCTION10.apply(var0), TextSeeThroughHelper.FUNCTION15.apply(var0), TextSeeThroughHelper.FUNCTION12.apply(var0)
         )
      );
   }
}
