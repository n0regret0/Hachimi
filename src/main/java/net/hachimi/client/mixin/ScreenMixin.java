package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.hachimi.client.impl.gui.screen.CustomTitleScreen;
import net.hachimi.client.impl.module.Settings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.Selectable;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenMixin {
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Shadow
   @Final
   private List<Drawable> drawables;
   @Shadow
   @Final
   protected Text title;
   @Shadow
   @Nullable
   protected MinecraftClient client;

   @Shadow
   protected abstract <T extends Element & Drawable & Selectable> T addDrawableChild(T var1);

   @Shadow
   public void tick() {
   }

   @Unique
   public List<Drawable> getDrawables() {
      return this.drawables;
   }

   @Inject(method = "renderBackground(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"))
   public void hookBackground(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      CustomTitleScreen.method204(var2, var3, this.width, this.height);
   }

   @WrapOperation(
      method = "renderBackground(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;renderPanoramaBackground(Lnet/minecraft/client/gui/DrawContext;F)V")
   )
   public void renderPanoramaBackgroundHook(Screen var1, DrawContext var2, float var3, Operation<Void> var4) {
      Settings var5 = Settings.getSettingsModule836();
      if (var5 != null && !var5.isFlag87()) {
         var4.call(var1, var2, var3);
      } else {
         CustomTitleScreen.method501(var2, this.width, this.height);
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
