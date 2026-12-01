package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.EntityCameraPositionVecEvent;
import net.hachimi.client.impl.event.EntityChangeLookDirectionEvent;
import net.hachimi.client.impl.event.EntityDoesRenderOnFireEvent;
import net.hachimi.client.impl.event.EntityGetCameraPosVecEvent;
import net.hachimi.client.impl.event.EntityGetPoseHookEvent;
import net.hachimi.client.impl.event.EntityGetTeamColorValueEvent;
import net.hachimi.client.impl.event.EntityGetVelocityMultiplierEvent;
import net.hachimi.client.impl.event.EntityOnTravelRotationEvent;
import net.hachimi.client.impl.event.EntityPushAwayFromEvent;
import net.hachimi.client.impl.event.EntitySetBoundingBoxEvent;
import net.hachimi.client.impl.event.EntitySetVelocityEvent;
import net.hachimi.client.impl.event.EntitySlowMovementEvent;
import net.hachimi.client.impl.event.EntityStepCollisionEvent;
import net.hachimi.client.util.Helper115;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin implements Interface30 {
   @Shadow
   public boolean velocityDirty;
   @Shadow
   private Vec3d velocity;
   @Shadow
   protected Vec3d movementMultiplier;
   @Shadow
   public float fallDistance;

   @Shadow
   private static Vec3d movementInputToVelocity(Vec3d var0, float var1, float var2) {
      return null;
   }

   @Shadow
   public abstract float getYaw();

   @Shadow
   public abstract float getPitch();

   @Shadow
   public abstract Box getBoundingBox();

   @Shadow
   public abstract Vec3d getVelocity();

   @Shadow
   public abstract void setVelocity(Vec3d var1);

   @Shadow
   public abstract boolean isSprinting();

   @Inject(method = "getPose()Lnet/minecraft/entity/EntityPose;", at = @At("RETURN"), cancellable = true)
   private void getPoseHook(CallbackInfoReturnable<EntityPose> var1) {
      if ((Object)this == MINECRAFTCLIENT.player && var1.getReturnValue() == EntityPose.FALL_FLYING) {
         EntityGetPoseHookEvent var2 = new EntityGetPoseHookEvent((Entity)(Object)this);
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            var1.setReturnValue(EntityPose.STANDING);
         }
      }
   }

   @ModifyExpressionValue(
      method = "updateVelocity(FLnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw()F")
   )
   public float onTravelRotation(float var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EntityOnTravelRotationEvent var2 = new EntityOnTravelRotationEvent(this.getYaw(), this.getPitch());
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            return var2.method137();
         }
      }

      return var1;
   }

   @Inject(method = "getRotationVec", at = @At("RETURN"), cancellable = true)
   public void hookGetCameraPosVec(float var1, CallbackInfoReturnable<Vec3d> var2) {
      EntityGetCameraPosVecEvent var3 = new EntityGetCameraPosVecEvent(var1, (Entity)(Object)this, (Vec3d)var2.getReturnValue());
      EventBus.INSTANCE.dispatch(var3);
      var2.setReturnValue(var3.getVec3d349());
   }

   @WrapOperation(
      method = "move",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/Entity;adjustMovementForCollisions(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;"
      )
   )
   private Vec3d hookStepCollision(Entity var1, Vec3d var2, Operation<Vec3d> var3) {
      if ((Object)this != MINECRAFTCLIENT.player) {
         return (Vec3d)var3.call(var1, var2);
      }

      EntityStepCollisionEvent var4 = new EntityStepCollisionEvent(((LivingEntity)(Object)this).getStepHeight());
      var4.setStage(StageEvent.EventStage.PRE);
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isFlag84()) {
         Helper115.setValue1976(var4.method137());
      }

      Vec3d var5;
      try {
         var5 = (Vec3d)var3.call(var1, var2);
      } finally {
         Helper115.execute1977();
      }

      if (var5 != null) {
         EntityStepCollisionEvent var6 = new EntityStepCollisionEvent((float)var5.y);
         var6.setStage(StageEvent.EventStage.POST);
         EventBus.INSTANCE.dispatch(var6);
      }

      return var5;
   }

   @Inject(method = "slowMovement", at = @At("HEAD"), cancellable = true)
   private void hookSlowMovement(BlockState var1, Vec3d var2, CallbackInfo var3) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EntitySlowMovementEvent var4 = new EntitySlowMovementEvent(var1);
         EventBus.INSTANCE.dispatch(var4);
         if (var4.isCanceled()) {
            var3.cancel();
            this.fallDistance = 0.0F;
            this.movementMultiplier = var2.multiply(var4.method137());
         }
      }
   }

   @WrapOperation(
      method = "getVelocityMultiplier",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/block/BlockState;getBlock()Lnet/minecraft/block/Block;")
   )
   private Block hookGetVelocityMultiplier(BlockState var1, Operation<Block> var2) {
      if ((Object)this != MINECRAFTCLIENT.player) {
         return (Block)var2.call(var1);
      }

      EntityGetVelocityMultiplierEvent var3 = new EntityGetVelocityMultiplierEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      return var3.isCanceled() ? Blocks.DIRT : (Block)var2.call(var1);
   }

   @Inject(method = "pushAwayFrom", at = @At("HEAD"), cancellable = true)
   private void hookPushAwayFrom(Entity var1, CallbackInfo var2) {
      EntityPushAwayFromEvent var3 = new EntityPushAwayFromEvent((Entity)(Object)this, var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
   private void hookGetTeamColorValue(CallbackInfoReturnable<Integer> var1) {
      EntityGetTeamColorValueEvent var2 = new EntityGetTeamColorValueEvent((Entity)(Object)this);
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.setReturnValue(var2.method76());
         var1.cancel();
      }
   }

   @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
   private void hookChangeLookDirection(double var1, double var3, CallbackInfo var5) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EntityChangeLookDirectionEvent var6 = new EntityChangeLookDirectionEvent((Entity)(Object)this, var1, var3);
         EventBus.INSTANCE.dispatch(var6);
         if (var6.isCanceled()) {
            var5.cancel();
         }
      }
   }

   @Inject(method = "getCameraPosVec", at = @At("RETURN"), cancellable = true)
   public void hookCameraPositionVec(float var1, CallbackInfoReturnable<Vec3d> var2) {
      EntityCameraPositionVecEvent var3 = new EntityCameraPositionVecEvent((Vec3d)var2.getReturnValue(), (Entity)(Object)this, var1);
      EventBus.INSTANCE.dispatch(var3);
      var2.setReturnValue(var3.getVec3d349());
   }

   @Inject(method = "setBoundingBox", at = @At("HEAD"))
   private void hookSetBoundingBox(Box var1, CallbackInfo var2) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EntitySetBoundingBoxEvent var3 = new EntitySetBoundingBoxEvent(var1);
         EventBus.INSTANCE.dispatch(var3);
      }
   }

   @Inject(method = "doesRenderOnFire", at = @At("HEAD"), cancellable = true)
   private void hookDoesRenderOnFire(CallbackInfoReturnable<Boolean> var1) {
      EntityDoesRenderOnFireEvent var2 = new EntityDoesRenderOnFireEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "setVelocity(Lnet/minecraft/util/math/Vec3d;)V", at = @At("HEAD"), cancellable = true)
   private void hookSetVelocity(Vec3d var1, CallbackInfo var2) {
      EntitySetVelocityEvent var3 = new EntitySetVelocityEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
         this.velocity = var3.getVec3d349();
      }
   }
}
