package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.InGameHudRenderCrosshairEvent;
import net.hachimi.client.impl.event.InGameHudRenderEvent;
import net.hachimi.client.impl.event.InGameHudRenderHeldItemTooltipEvent;
import net.hachimi.client.impl.event.InGameHudRenderHotbarEvent;
import net.hachimi.client.impl.event.InGameHudRenderOverlayEvent;
import net.hachimi.client.impl.event.InGameHudRenderOverlayEvent2;
import net.hachimi.client.impl.event.InGameHudRenderPortalOverlayEvent;
import net.hachimi.client.impl.event.InGameHudRenderSpyglassOverlayEvent;
import net.hachimi.client.impl.event.InGameHudRenderStatusEffectOverlayEvent;
import net.hachimi.client.impl.event.InGameHudSelectedSlotXEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin implements Interface30 {
   @Shadow
   @Final
   private static Identifier PUMPKIN_BLUR;
   @Shadow
   @Final
   private static Identifier POWDER_SNOW_OUTLINE;

   @Inject(method = "render", at = @At("TAIL"))
   private void hookRender(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      InGameHudRenderEvent var4 = new InGameHudRenderEvent(var1, var2.getTickDelta(true));
      EventBus.INSTANCE.dispatch(var4);
   }

   @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
   private void hookRenderStatusEffectOverlay(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      InGameHudRenderStatusEffectOverlayEvent var4 = new InGameHudRenderStatusEffectOverlayEvent(var1);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true)
   private void hookRenderPortalOverlay(DrawContext var1, float var2, CallbackInfo var3) {
      InGameHudRenderPortalOverlayEvent var4 = new InGameHudRenderPortalOverlayEvent(var1);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(method = "renderSpyglassOverlay", at = @At("HEAD"), cancellable = true)
   private void hookRenderSpyglassOverlay(DrawContext var1, float var2, CallbackInfo var3) {
      InGameHudRenderSpyglassOverlayEvent var4 = new InGameHudRenderSpyglassOverlayEvent(var1);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(method = "renderOverlay", at = @At("HEAD"), cancellable = true)
   private void hookRenderOverlay(DrawContext var1, Identifier var2, float var3, CallbackInfo var4) {
      if (var2.getPath().equals(PUMPKIN_BLUR.getPath())) {
         InGameHudRenderOverlayEvent2 var5 = new InGameHudRenderOverlayEvent2(var1);
         EventBus.INSTANCE.dispatch(var5);
         if (var5.isCanceled()) {
            var4.cancel();
         }
      } else if (var2.getPath().equals(POWDER_SNOW_OUTLINE.getPath())) {
         InGameHudRenderOverlayEvent var6 = new InGameHudRenderOverlayEvent(var1);
         EventBus.INSTANCE.dispatch(var6);
         if (var6.isCanceled()) {
            var4.cancel();
         }
      }
   }

   @Redirect(
      method = "renderHeldItemTooltip",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithBackground(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIII)I"
      )
   )
   private int hookRenderHeldItemTooltip(DrawContext var1, TextRenderer var2, Text var3, int var4, int var5, int var6, int var7) {
      InGameHudRenderHeldItemTooltipEvent var8 = new InGameHudRenderHeldItemTooltipEvent(var1, var3);
      EventBus.INSTANCE.dispatch(var8);
      if (var8.isCanceled()) {
         return var8.isFlag84() ? var1.drawText(MINECRAFTCLIENT.textRenderer, var3, var8.method76(), var8.method77(), var7, true) : 0;
      } else {
         return var1.drawText(MINECRAFTCLIENT.textRenderer, var3, var4, var5, var7, true);
      }
   }

   @WrapOperation(
      method = "renderHotbar",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lnet/minecraft/util/Identifier;IIII)V", ordinal = 1)
   )
   private void hookSelectedSlotX(DrawContext var1, Identifier var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      InGameHudSelectedSlotXEvent var8 = new InGameHudSelectedSlotXEvent(var1, var2, var3, var4, var5, var6, var3);
      EventBus.INSTANCE.dispatch(var8);
      if (!var8.isCanceled()) {
         var7.call(var1, var2, var8.method76(), var4, var5, var6);
      }
   }

   @Inject(method = "renderMainHud", at = @At("TAIL"))
   private void hookRenderHotbar(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      InGameHudRenderHotbarEvent var4 = new InGameHudRenderHotbarEvent(var1);
      EventBus.INSTANCE.dispatch(var4);
   }

   @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
   private void hookRenderCrosshair(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      InGameHudRenderCrosshairEvent var4 = new InGameHudRenderCrosshairEvent(var1);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }
}
