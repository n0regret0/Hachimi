package net.hachimi.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hachimi.client.api.enums.SolidColorGradientFadeEnum;
import net.hachimi.client.impl.module.Skybox;
import net.hachimi.client.init.Managers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
   @Unique
   private boolean hachimi$deferredSky;

   @Inject(method = "render", at = @At("HEAD"))
   private void hachimi$beginSkyFrame(CallbackInfo var1) {
      this.hachimi$deferredSky = false;
   }

   @Inject(
      method = "renderSky(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/render/Camera;ZLjava/lang/Runnable;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hachimi$replaceSky(Matrix4f var1, Matrix4f var2, float var3, Camera var4, boolean var5, Runnable var6, CallbackInfo var7) {
      Skybox var8 = Skybox.getSkyboxModule1775();
      if (var8 != null && var8.isFlag84() && Managers.shaderTargetManager != null) {
         if (var8.x.getValue() || var8.method1776() == SolidColorGradientFadeEnum.Star) {
            var6.run();
            this.hachimi$deferredSky = true;
            var7.cancel();
            return;
         }

         Managers.shaderTargetManager.setValue154(() -> {});
         RenderSystem.disableDepthTest();
         RenderSystem.clear(256, MinecraftClient.IS_SYSTEM_MAC);
         RenderSystem.enableDepthTest();
         var7.cancel();
      }
   }

   @Inject(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;renderLayer(Lnet/minecraft/client/render/RenderLayer;DDDLorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V",
         ordinal = 2,
         shift = Shift.AFTER
      )
   )
   private void hachimi$renderSkyAfterTerrain(CallbackInfo var1) {
      if (this.hachimi$deferredSky) {
         this.hachimi$deferredSky = false;
         Skybox var2 = Skybox.getSkyboxModule1775();
         if (var2 != null && var2.isFlag84() && Managers.shaderTargetManager != null) {
            Managers.shaderTargetManager.setValue154(() -> {});
         }
      }
   }

   @Inject(
      method = "renderClouds(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FDDD)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hachimi$skyBoxCloudsHook(MatrixStack var1, Matrix4f var2, Matrix4f var3, float var4, double var5, double var7, double var9, CallbackInfo var11) {
      Skybox var12 = Skybox.getSkyboxModule1775();
      if (var12 != null && var12.isFlag84()) {
         var11.cancel();
      }
   }

   @Inject(method = "renderWeather", at = @At("HEAD"), cancellable = true)
   private void hachimi$skyBoxWeatherHook(LightmapTextureManager var1, float var2, double var3, double var5, double var7, CallbackInfo var9) {
      Skybox var10 = Skybox.getSkyboxModule1775();
      if (var10 != null && var10.isFlag84()) {
         var9.cancel();
      }
   }
}
