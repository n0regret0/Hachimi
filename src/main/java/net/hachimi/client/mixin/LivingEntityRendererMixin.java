package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.hachimi.client.api.enums.NormalHeadOnlyEnum;
import net.hachimi.client.impl.event.LivingEntityRendererRedirectRenderIsEvent;
import net.hachimi.client.impl.event.LivingEntityRendererRender1Event;
import net.hachimi.client.impl.event.LivingEntityRendererRenderEvent;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.util.Helper110;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin<T extends LivingEntity, M extends EntityModel<T>> {
   @Shadow
   protected M model;
   @Shadow
   @Final
   protected List<FeatureRenderer<T, M>> features;
   @Unique
   private LivingEntity renderingEntity;

   @Shadow
   protected abstract RenderLayer getRenderLayer(T var1, boolean var2, boolean var3, boolean var4);

   @Inject(method = "render*", at = @At("HEAD"), cancellable = true)
   private void hookRender(LivingEntity var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      this.renderingEntity = var1;
      LivingEntityRendererRenderEvent var8 = new LivingEntityRendererRenderEvent(
         (LivingEntityRenderer<T, EntityModel<T>>)(Object)this,
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         this.model,
         this.getRenderLayer((T)var1, false, false, false),
         this.features
      );
      EventBus.INSTANCE.dispatch(var8);
      if (var8.isCanceled()) {
         var7.cancel();
      }
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerpAngleDegrees(FFF)F", ordinal = 0)
   )
   private float render$bodyYaw(float var1, float var2, float var3, Operation<Float> var4) {
      if (this.renderingEntity == MinecraftClient.getInstance().player) {
         AntiCheat var5 = AntiCheat.getAntiCheatModule756();
         if (var5 != null) {
            if (var5.getNormalHeadOnlyEnum776() == NormalHeadOnlyEnum.BodyFixed) {
               return Helper110.method225(var1);
            }

            if (var5.getNormalHeadOnlyEnum776() == NormalHeadOnlyEnum.Normal) {
               return Helper110.method222(var1);
            }
         }
      }

      return (Float)var4.call(var1, var2, var3);
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerpAngleDegrees(FFF)F", ordinal = 1)
   )
   private float render$headYaw(float var1, float var2, float var3, Operation<Float> var4) {
      AntiCheat var5 = AntiCheat.getAntiCheatModule756();
      return this.renderingEntity == MinecraftClient.getInstance().player && var5 != null && var5.getNormalHeadOnlyEnum776() != NormalHeadOnlyEnum.None
         ? Helper110.method225(var1)
         : (Float)var4.call(var1, var2, var3);
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerp(FFF)F", ordinal = 0)
   )
   private float render$pitch(float var1, float var2, float var3, Operation<Float> var4) {
      AntiCheat var5 = AntiCheat.getAntiCheatModule756();
      return this.renderingEntity == MinecraftClient.getInstance().player && var5 != null && var5.getNormalHeadOnlyEnum776() != NormalHeadOnlyEnum.None
         ? Helper110.method1960(var1)
         : (Float)var4.call(var1, var2, var3);
   }

   @Redirect(
      method = "render*",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isInvisibleTo(Lnet/minecraft/entity/player/PlayerEntity;)Z")
   )
   private boolean redirectRender$isInvisibleTo(LivingEntity var1, PlayerEntity var2) {
      LivingEntityRendererRedirectRenderIsEvent var3 = new LivingEntityRendererRedirectRenderIsEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      return var3.isCanceled() ? false : var1.isInvisibleTo(var2);
   }

   @Inject(
      method = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hookRender$1(T var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      LivingEntityRendererRender1Event var8 = new LivingEntityRendererRender1Event(var1);
      EventBus.INSTANCE.dispatch(var8);
      if (var8.isCanceled()) {
         RenderSystem.disableDepthTest();
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At("TAIL")
   )
   private void hookRender$2(T var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      LivingEntityRendererRender1Event var8 = new LivingEntityRendererRender1Event(var1);
      EventBus.INSTANCE.dispatch(var8);
      if (var8.isCanceled()) {
         RenderSystem.enableDepthTest();
      }
   }
}
