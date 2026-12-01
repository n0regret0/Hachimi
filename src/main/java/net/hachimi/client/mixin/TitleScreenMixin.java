package net.hachimi.client.mixin;

import net.hachimi.client.impl.gui.screen.CustomTitleScreen;
import net.hachimi.client.impl.module.Settings;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
   @Shadow
   private long backgroundFadeStart;
   @Shadow
   private boolean doBackgroundFade;

   protected TitleScreenMixin(Text var1) {
      super(var1);
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("TAIL"))
   public void hookRender(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      float var6 = this.doBackgroundFade ? (float)(Util.getMeasuringTimeMs() - this.backgroundFadeStart) / 1000.0F : 1.0F;
      int var8 = MathHelper.ceil((this.doBackgroundFade ? MathHelper.clamp(var6 - 1.0F, 0.0F, 1.0F) : 1.0F) * 255.0F) << 24;
      if ((var8 & -67108864) != 0) {
         var1.drawTextWithShadow(this.client.textRenderer, String.format("%s %s", "Hachimi", "2.0"), 2, this.height - 18 - 2, 16777215 | var8);
      }
   }

   @Inject(method = "renderBackground(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), cancellable = true)
   public void hookBackground(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      Settings var6 = Settings.getSettingsModule836();
      if (var6 == null || var6.isFlag87()) {
         var5.cancel();
         CustomTitleScreen.method204(var2, var3, this.width, this.height);
      }
   }

   @Inject(method = "renderPanoramaBackground(Lnet/minecraft/client/gui/DrawContext;F)V", at = @At("HEAD"), cancellable = true)
   public void hookPanoramaBackground(DrawContext var1, float var2, CallbackInfo var3) {
      Settings var4 = Settings.getSettingsModule836();
      if (var4 == null || var4.isFlag87()) {
         var3.cancel();
         CustomTitleScreen.method501(var1, this.width, this.height);
      }
   }
}
