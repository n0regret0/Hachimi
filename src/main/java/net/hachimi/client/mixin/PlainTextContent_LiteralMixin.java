package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.minecraft.text.PlainTextContent.Literal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Literal.class)
public abstract class PlainTextContent_LiteralMixin implements Interface30 {
   @Inject(method = "string", at = @At("HEAD"), cancellable = true)
   private void onGetString(CallbackInfoReturnable<String> var1) {
      if (MINECRAFTCLIENT == null || MINECRAFTCLIENT.player == null) {
         var1.setReturnValue("");
      }
   }
}
