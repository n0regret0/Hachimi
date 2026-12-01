package net.hachimi.client.mixin;

import net.hachimi.client.impl.module.AntiAliasing;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin2 {
   @Inject(method = "render", at = @At("HEAD"))
   private void onRenderHead(RenderTickCounter var1, boolean var2, CallbackInfo var3) {
      AntiAliasing var4 = AntiAliasing.getAntiAliasingModule1624();
      if (var4 != null) {
         var4.execute59();
      }
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void onRenderReturn(RenderTickCounter var1, boolean var2, CallbackInfo var3) {
      AntiAliasing var4 = AntiAliasing.getAntiAliasingModule1624();
      if (var4 != null) {
         var4.execute60();
      }
   }
}
