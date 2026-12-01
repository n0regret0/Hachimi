package net.hachimi.client.mixin;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Optional;
import java.util.function.Consumer;
import net.hachimi.client.impl.module.Settings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.resource.ResourceReload;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public abstract class SplashOverlayMixin {
   @Unique
   private static final int BG_COLOR = new Color(0, 0, 0, 255).getRGB();
   @Unique
   private static final Identifier LOGO = Identifier.of("hachimiclient", "textures/logo.png");
   @Shadow
   @Final
   private boolean reloading;
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   private float progress;
   @Shadow
   private long reloadCompleteTime;
   @Shadow
   private long reloadStartTime;
   @Shadow
   @Final
   private ResourceReload reload;
   @Shadow
   @Final
   private Consumer<Optional<Throwable>> exceptionHandler;

   @Shadow
   private static int withAlpha(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   @Shadow
   protected abstract void renderProgressBar(DrawContext var1, int var2, int var3, int var4, int var5, float var6);

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), cancellable = true)
   public void render(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      var5.cancel();
      this.renderCustom(var1, var2, var3, var4);
   }

   @Unique
   public void renderCustom(DrawContext var1, int var2, int var3, float var4) {
      int var5 = var1.getScaledWindowWidth();
      int var6 = var1.getScaledWindowHeight();
      long var7 = Util.getMeasuringTimeMs();
      if (this.reloading && this.reloadStartTime == -1L) {
         this.reloadStartTime = var7;
      }

      float var9 = this.reloadCompleteTime > -1L ? (float)(var7 - this.reloadCompleteTime) / 1000.0F : -1.0F;
      float var10 = this.reloadStartTime > -1L ? (float)(var7 - this.reloadStartTime) / 500.0F : -1.0F;
      float var11;
      if (var9 >= 1.0F) {
         if (this.client.currentScreen != null) {
            this.client.currentScreen.render(var1, 0, 0, var4);
         }

         int var12 = MathHelper.ceil((1.0F - MathHelper.clamp(var9 - 1.0F, 0.0F, 1.0F)) * 255.0F);
         var1.fill(RenderLayer.getGuiOverlay(), 0, 0, var5, var6, withAlpha(BG_COLOR, var12));
         var11 = 1.0F - MathHelper.clamp(var9 - 1.0F, 0.0F, 1.0F);
      } else if (this.reloading) {
         if (this.client.currentScreen != null && var10 < 1.0F) {
            this.client.currentScreen.render(var1, var2, var3, var4);
         }

         int var22 = MathHelper.ceil(MathHelper.clamp(var10, 0.15, 1.0) * 255.0);
         var1.fill(RenderLayer.getGuiOverlay(), 0, 0, var5, var6, withAlpha(BG_COLOR, var22));
         var11 = MathHelper.clamp(var10, 0.0F, 1.0F);
      } else {
         int var23 = BG_COLOR;
         float var13 = (var23 >> 16 & 0xFF) / 255.0F;
         float var14 = (var23 >> 8 & 0xFF) / 255.0F;
         float var15 = (var23 & 0xFF) / 255.0F;
         GlStateManager._clearColor(var13, var14, var15, 1.0F);
         GlStateManager._clear(16384, MinecraftClient.IS_SYSTEM_MAC);
         var11 = 1.0F;
      }

      int var24 = (int)(var1.getScaledWindowWidth() * 0.5);
      int var25 = (int)(var1.getScaledWindowHeight() * 0.5);
      double var26 = Math.min(var1.getScaledWindowWidth() * 0.75, var1.getScaledWindowHeight()) * 0.25;
      int var16 = (int)(var26 * 0.5);
      int var17 = (int)(var26 * 2.5);
      float var18 = this.reload.getProgress();
      this.progress = MathHelper.clamp(this.progress * 0.95F + var18 * 0.050000012F, 0.0F, 1.0F);
      RenderSystem.disableDepthTest();
      RenderSystem.depthMask(false);
      RenderSystem.enableBlend();
      RenderSystem.defaultBlendFunc();
      var1.setShaderColor(0.4F, 0.4F, 0.4F, var11);
      var1.drawTexture(LOGO, var24 - var17 / 2, var25 - var16, var17, (int)var26, 0.0F, 0.0F, 150, 54, 150, 54);
      Color var19 = Settings.getSettingsModule836() == null ? new Color(181, 156, 255) : Settings.getSettingsModule836().getColor368();
      var1.setShaderColor(var19.getRed() / 255.0F, var19.getGreen() / 255.0F, var19.getBlue() / 255.0F, var11);
      var1.enableScissor(var24 - var17 / 2, var25 - var16, (int)(var24 - var17 / 2.0F + var17 * this.progress), (int)(var25 - var16 + var26));
      var1.drawTexture(LOGO, var24 - var17 / 2, var25 - var16, var17, (int)var26, 0.0F, 0.0F, 150, 54, 150, 54);
      var1.disableScissor();
      var1.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      RenderSystem.defaultBlendFunc();
      RenderSystem.disableBlend();
      RenderSystem.depthMask(true);
      RenderSystem.enableDepthTest();
      if (var9 < 1.0F) {
         int var20 = (int)(var1.getScaledWindowHeight() * 0.8325);
         this.renderProgressBar(var1, var5 / 2 - var17, var20 - 5, var5 / 2 + var17, var20 + 5, 1.0F - MathHelper.clamp(var9, 0.0F, 1.0F));
      }

      if (var9 >= 2.0F) {
         this.client.setOverlay(null);
      }

      if (this.reloadCompleteTime == -1L && this.reload.isComplete() && (!this.reloading || var10 >= 2.0F)) {
         try {
            this.reload.throwException();
            this.exceptionHandler.accept(Optional.empty());
         } catch (Throwable var21) {
            this.exceptionHandler.accept(Optional.of(var21));
         }

         this.reloadCompleteTime = Util.getMeasuringTimeMs();
         if (this.client.currentScreen != null) {
            this.client.currentScreen.init(this.client, var1.getScaledWindowWidth(), var1.getScaledWindowHeight());
         }
      }
   }
}
