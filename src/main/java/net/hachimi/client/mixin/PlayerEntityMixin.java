package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.EntityGetPoseHookEvent;
import net.hachimi.client.impl.event.EntityOnTravelRotationEvent;
import net.hachimi.client.impl.event.PlayerEntityAttackEvent;
import net.hachimi.client.impl.event.PlayerEntityClipAtLedgeEvent;
import net.hachimi.client.impl.event.PlayerEntityGetBlockInteractionRangeEvent;
import net.hachimi.client.impl.event.PlayerEntityGetEntityInteractionRangEvent;
import net.hachimi.client.impl.event.PlayerEntityIsPushedByFluidsEvent;
import net.hachimi.client.impl.event.PlayerEntityJumpPreEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent2;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin extends LivingEntity implements Interface30 {
   protected PlayerEntityMixin(EntityType<? extends LivingEntity> var1, World var2) {
      super(var1, var2);
   }

   @Shadow
   @Override
   public abstract void travel(Vec3d var1);

   @ModifyExpressionValue(
      method = "travel(Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;")
   )
   public Vec3d onTravelRotation(Vec3d var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EntityOnTravelRotationEvent var2 = new EntityOnTravelRotationEvent(this.getYaw(), this.getPitch());
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            return var2.getVec3d349();
         }
      }

      return var1;
   }

   @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
   private void hookTravelHead(Vec3d var1, CallbackInfo var2) {
      PlayerEntityTravelHeadEvent var3 = new PlayerEntityTravelHeadEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      } else {
         PlayerEntityTravelHeadEvent2 var4 = new PlayerEntityTravelHeadEvent2(var1);
         var4.setStage(StageEvent.EventStage.PRE);
         EventBus.INSTANCE.dispatch(var4);
         if (var4.isCanceled()) {
            this.move(MovementType.SELF, this.getVelocity());
            var2.cancel();
         }
      }
   }

   @Inject(method = "travel", at = @At("RETURN"))
   private void hookTravelPost(Vec3d var1, CallbackInfo var2) {
      PlayerEntityTravelHeadEvent2 var3 = new PlayerEntityTravelHeadEvent2(var1);
      var3.setStage(StageEvent.EventStage.POST);
      EventBus.INSTANCE.dispatch(var3);
   }

   @Inject(method = "isPushedByFluids", at = @At("HEAD"), cancellable = true)
   private void hookIsPushedByFluids(CallbackInfoReturnable<Boolean> var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         PlayerEntityIsPushedByFluidsEvent var2 = new PlayerEntityIsPushedByFluidsEvent();
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            var1.setReturnValue(false);
            var1.cancel();
         }
      }
   }

   @Inject(method = "jump", at = @At("HEAD"), cancellable = true)
   private void hookJumpPre(CallbackInfo var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         PlayerEntityJumpPreEvent var2 = new PlayerEntityJumpPreEvent();
         var2.setStage(StageEvent.EventStage.PRE);
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            var1.cancel();
         }
      }
   }

   @Inject(method = "jump", at = @At("RETURN"), cancellable = true)
   private void hookJumpPost(CallbackInfo var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         PlayerEntityJumpPreEvent var2 = new PlayerEntityJumpPreEvent();
         var2.setStage(StageEvent.EventStage.POST);
         EventBus.INSTANCE.dispatch(var2);
      }
   }

   @WrapOperation(
      method = "attack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V")
   )
   private void hookAttack(PlayerEntity var1, Vec3d var2, Operation<Void> var3) {
      if (var1 instanceof ClientPlayerEntity) {
         PlayerEntityAttackEvent var4 = new PlayerEntityAttackEvent();
         EventBus.INSTANCE.dispatch(var4);
         if (!var4.isCanceled()) {
            var3.call(var1, MINECRAFTCLIENT.player.getVelocity().multiply(0.6, 1.0, 0.6));
         }
      } else {
         var3.call(var1, var2);
      }
   }

   @WrapOperation(method = "attack", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;setSprinting(Z)V"))
   private void hookAttack$1(PlayerEntity var1, boolean var2, Operation<Void> var3) {
      if (var1 instanceof ClientPlayerEntity) {
         PlayerEntityAttackEvent var4 = new PlayerEntityAttackEvent();
         EventBus.INSTANCE.dispatch(var4);
         if (!var4.isCanceled()) {
            var3.call(var1, false);
         }
      } else {
         var3.call(var1, var2);
      }
   }

   @Inject(method = "clipAtLedge", at = @At("HEAD"), cancellable = true)
   private void hookClipAtLedge(CallbackInfoReturnable<Boolean> var1) {
      PlayerEntityClipAtLedgeEvent var2 = new PlayerEntityClipAtLedgeEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.setReturnValue(var2.isFlag84());
      }
   }

   @Redirect(method = "updatePose", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerEntity;isFallFlying()Z"))
   private boolean hookUpdatePose(PlayerEntity var1) {
      EntityGetPoseHookEvent var2 = new EntityGetPoseHookEvent(var1);
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? false : var1.isFallFlying();
   }

   @Inject(method = "getBlockInteractionRange", at = @At("HEAD"), cancellable = true)
   private void hookGetBlockInteractionRange(CallbackInfoReturnable<Double> var1) {
      PlayerEntityGetBlockInteractionRangeEvent var2 = new PlayerEntityGetBlockInteractionRangeEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method138());
      }
   }

   @Inject(method = "getEntityInteractionRange", at = @At("HEAD"), cancellable = true)
   private void hookGetEntityInteractionRange(CallbackInfoReturnable<Double> var1) {
      PlayerEntityGetEntityInteractionRangEvent var2 = new PlayerEntityGetEntityInteractionRangEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(var2.method138());
      }
   }
}
