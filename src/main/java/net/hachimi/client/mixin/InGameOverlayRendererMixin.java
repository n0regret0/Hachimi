package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.InGameOverlayRendererRenderFireOverlEvent;
import net.hachimi.client.impl.event.InGameOverlayRendererRenderFireOverlEvent2;
import net.hachimi.client.impl.event.InGameOverlayRendererRenderUnderwateEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {
   @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
   private static void hookRenderFireOverlay(MinecraftClient var0, MatrixStack var1, CallbackInfo var2) {
      InGameOverlayRendererRenderFireOverlEvent2 var3 = new InGameOverlayRendererRenderFireOverlEvent2(null);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Inject(method = "renderUnderwaterOverlay", at = @At("HEAD"), cancellable = true)
   private static void hookRenderUnderwaterOverlay(MinecraftClient var0, MatrixStack var1, CallbackInfo var2) {
      InGameOverlayRendererRenderUnderwateEvent var3 = new InGameOverlayRendererRenderUnderwateEvent(null);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Inject(method = "renderInWallOverlay", at = @At("HEAD"), cancellable = true)
   private static void hookRenderFireOverlay(Sprite var0, MatrixStack var1, CallbackInfo var2) {
      InGameOverlayRendererRenderFireOverlEvent var3 = new InGameOverlayRendererRenderFireOverlEvent(null);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }
}
