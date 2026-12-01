package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.api.enums.NormalHeadOnlyEnum;
import net.hachimi.client.impl.event.EntityGetPoseHookEvent;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.util.Helper110;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerEntityRenderer.class)
public class PlayerEntityRendererMixin {
   @WrapOperation(
      method = "setupTransforms(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/util/math/MatrixStack;FFFF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;isFallFlying()Z")
   )
   private boolean hookSetupTransforms(AbstractClientPlayerEntity var1, Operation<Boolean> var2) {
      if (MinecraftClient.getInstance().player == var1) {
         EntityGetPoseHookEvent var3 = new EntityGetPoseHookEvent(var1);
         EventBus.INSTANCE.dispatch(var3);
         if (var3.isCanceled()) {
            return false;
         }
      }

      return (Boolean)var2.call(var1);
   }

   @WrapOperation(
      method = "setupTransforms(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/util/math/MatrixStack;FFFF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;getPitch(F)F")
   )
   private float setupTransforms$Pitch(AbstractClientPlayerEntity var1, float var2, Operation<Float> var3) {
      AntiCheat var4 = AntiCheat.getAntiCheatModule756();
      return var1 == MinecraftClient.getInstance().player && var4 != null && var4.getNormalHeadOnlyEnum776() != NormalHeadOnlyEnum.None
         ? Helper110.method129(Helper110.method429(), Helper110.method137(), var2)
         : (Float)var3.call(var1, var2);
   }

   @WrapOperation(
      method = "setupTransforms(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/util/math/MatrixStack;FFFF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;getRotationVec(F)Lnet/minecraft/util/math/Vec3d;")
   )
   private Vec3d setupTransforms$RotationVec(AbstractClientPlayerEntity var1, float var2, Operation<Vec3d> var3) {
      AntiCheat var4 = AntiCheat.getAntiCheatModule756();
      return var1 == MinecraftClient.getInstance().player && var4 != null && var4.getNormalHeadOnlyEnum776() != NormalHeadOnlyEnum.None
         ? Helper110.method1425(
            Helper110.method129(Helper110.method429(), Helper110.method137(), var2), Helper110.method129(Helper110.method687(), Helper110.method363(), var2)
         )
         : (Vec3d)var3.call(var1, var2);
   }
}
