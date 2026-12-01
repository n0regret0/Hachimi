package net.hachimi.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hachimi.client.impl.event.BackgroundRendererApplyFogEvent;
import net.hachimi.client.impl.event.BackgroundRendererOnGetFogModifierEvent;
import net.hachimi.client.impl.event.BiomeGetFogColorEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.BackgroundRenderer.FogType;
import net.minecraft.client.render.BackgroundRenderer.StatusEffectFogModifier;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BackgroundRenderer.class)
public class BackgroundRendererMixin {
   @Shadow
   private static float red;
   @Shadow
   private static float green;
   @Shadow
   private static float blue;

   @Inject(method = "applyFog", at = @At("TAIL"))
   private static void hookApplyFog(Camera var0, FogType var1, float var2, boolean var3, float var4, CallbackInfo var5) {
      if (var1 == FogType.FOG_TERRAIN) {
         BackgroundRendererApplyFogEvent var6 = new BackgroundRendererApplyFogEvent(var2);
         EventBus.INSTANCE.dispatch(var6);
         if (var6.isCanceled()) {
            RenderSystem.setShaderFogStart(var6.method363());
            RenderSystem.setShaderFogEnd(var6.method366());
         }
      }
   }

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private static void hookRender(Camera var0, float var1, ClientWorld var2, int var3, float var4, CallbackInfo var5) {
      BiomeGetFogColorEvent var6 = new BiomeGetFogColorEvent(var1);
      EventBus.INSTANCE.dispatch(var6);
      if (var6.isCanceled()) {
         var5.cancel();
         Vec3d var7 = var6.getVec3d349();
         red = (float)var7.x;
         green = (float)var7.y;
         blue = (float)var7.z;
         RenderSystem.clearColor(red, green, blue, 0.0F);
      }
   }

   @Inject(
      method = "getFogModifier(Lnet/minecraft/entity/Entity;F)Lnet/minecraft/client/render/BackgroundRenderer$StatusEffectFogModifier;",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void onGetFogModifier(Entity var0, float var1, CallbackInfoReturnable<StatusEffectFogModifier> var2) {
      BackgroundRendererOnGetFogModifierEvent var3 = new BackgroundRendererOnGetFogModifierEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
         var2.setReturnValue(null);
      }
   }
}
