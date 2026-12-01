package net.hachimi.client.mixin;

import com.mojang.blaze3d.platform.GlStateManager;
import java.util.List;
import net.hachimi.client.util.SHA256Helper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GlStateManager.class)
public class GlStateManagerMixin {
   @Inject(method = "glShaderSource", at = @At("HEAD"), cancellable = true)
   private static void onGlShaderSource(int var0, List<String> var1, CallbackInfo var2) {
      SHA256Helper.method2022(var0, var1, var2);
   }
}
