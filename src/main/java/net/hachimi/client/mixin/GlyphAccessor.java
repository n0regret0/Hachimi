package net.hachimi.client.mixin;

import net.hachimi.client.impl.module.Font;
import net.minecraft.client.font.Glyph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Glyph.class)
public interface GlyphAccessor {
   @Inject(method = "getShadowOffset", at = @At("HEAD"), cancellable = true)
   private void hookGetShadowOffset(CallbackInfoReturnable<Float> var1) {
      var1.cancel();
      var1.setReturnValue(Font.getFontModule796().method137());
   }
}
