package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientEvent3;
import net.hachimi.client.impl.event.EntityOnTravelRotationEvent;
import net.hachimi.client.impl.event.LivingEntityAddStatusEffectEvent;
import net.hachimi.client.impl.event.LivingEntityClimbingHookEvent;
import net.hachimi.client.impl.event.LivingEntityConsumeItemEvent;
import net.hachimi.client.impl.event.LivingEntityDamageEvent;
import net.hachimi.client.impl.event.LivingEntityGetHandSwingDurationEvent;
import net.hachimi.client.impl.event.LivingEntityGetStepHeightEvent;
import net.hachimi.client.impl.event.LivingEntityHasStatusEffectEvent;
import net.hachimi.client.impl.event.LivingEntityJumpGetYawEvent;
import net.hachimi.client.impl.event.LivingEntityJumpIsSprintingEvent;
import net.hachimi.client.impl.event.LivingEntityOnElytraVelocityEvent;
import net.hachimi.client.impl.event.LivingEntityPlayerAiStepEvent;
import net.hachimi.client.impl.event.LivingEntityRecastOnLandEvent;
import net.hachimi.client.impl.event.LivingEntityRemoveStatusEffectEvent;
import net.hachimi.client.impl.event.LivingEntitySetSprintingEvent;
import net.hachimi.client.impl.event.LivingEntityTickEvent;
import net.hachimi.client.impl.event.LivingEntityTickMovementEvent;
import net.hachimi.client.impl.event.LivingEntityTravelPreEvent;
import net.hachimi.client.impl.event.LivingEntityUpdateTrackedPositionAndEvent;
import net.hachimi.client.impl.module.ElytraFly;
import net.hachimi.client.impl.module.FakeFly;
import net.hachimi.client.impl.module.Freecam;
import net.hachimi.client.util.Helper115;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends EntityMixin implements Interface30 {
   @Shadow
   protected ItemStack activeItemStack;
   @Shadow
   private int jumpingCooldown;
   @Unique
   private boolean hachimi$inSetSprintingHook = false;

   @Shadow
   public abstract float getYaw(float var1);

   @Shadow
   protected abstract float getJumpVelocity();

   @Shadow
   public abstract boolean hasStatusEffect(RegistryEntry<StatusEffect> var1);

   @Shadow
   public abstract void setSprinting(boolean var1);

   @Inject(method = "setSprinting", at = @At("HEAD"), cancellable = true)
   private void hookSetSprinting(boolean var1, CallbackInfo var2) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         Freecam var3 = Freecam.getFreecamModule1504();
         if (var3 == null || !var3.isFlag84()) {
            if (!this.hachimi$inSetSprintingHook) {
               this.hachimi$inSetSprintingHook = true;

               try {
                  LivingEntitySetSprintingEvent var4 = new LivingEntitySetSprintingEvent();
                  EventBus.INSTANCE.dispatch(var4);
                  if (var4.isCanceled()) {
                     this.setSprinting(true);
                     var2.cancel();
                  }
               } finally {
                  this.hachimi$inSetSprintingHook = false;
               }
            }
         }
      }
   }

   @Inject(method = "isFallFlying()Z", at = @At("RETURN"), cancellable = true)
   public void recastOnLand(CallbackInfoReturnable<Boolean> var1) {
      if (LivingEntity.class.cast(this) == MINECRAFTCLIENT.player) {
         LivingEntityRecastOnLandEvent var2 = new LivingEntityRecastOnLandEvent((Boolean)var1.getReturnValue());
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            var1.setReturnValue(var2.isFlag84());
         }
      }
   }

   @WrapOperation(
      method = "travel(Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V", ordinal = 6)
   )
   public void onElytraVelocity(LivingEntity var1, Vec3d var2, Operation<Void> var3) {
      if (var1 == MINECRAFTCLIENT.player) {
         LivingEntityOnElytraVelocityEvent var4 = new LivingEntityOnElytraVelocityEvent(var2);
         EventBus.INSTANCE.dispatch(var4);
         if (var4.isCanceled()) {
            return;
         }
      }

      var3.call(var1, var2);
   }

   @ModifyExpressionValue(
      method = "travel(Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;")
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

   @ModifyExpressionValue(
      method = "travel(Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getPitch()F")
   )
   @Override
   public float onTravelRotation(float var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EntityOnTravelRotationEvent var2 = new EntityOnTravelRotationEvent(this.getYaw(), this.getPitch());
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            return var2.method363();
         }
      }

      return var1;
   }

   @Inject(method = "getHandSwingDuration()I", at = @At("HEAD"), cancellable = true)
   private void hookGetHandSwingDuration(CallbackInfoReturnable<Integer> var1) {
      LivingEntityGetHandSwingDurationEvent var2 = new LivingEntityGetHandSwingDurationEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         if (var2.isFlag84() && (Object)this != MINECRAFTCLIENT.player) {
            return;
         }

         var1.cancel();
         var1.setReturnValue(var2.method76());
      }
   }

   @ModifyExpressionValue(method = "jump()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isSprinting()Z"))
   private boolean hookJump$isSprinting(boolean var1) {
      if ((Object)this != MINECRAFTCLIENT.player) {
         return var1;
      }

      LivingEntityJumpIsSprintingEvent var2 = new LivingEntityJumpIsSprintingEvent(var1);
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? var2.isFlag84() : var1;
   }

   @WrapOperation(method = "tickFallFlying()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;setFlag(IZ)V"))
   private void tickFallFlying$setFallflying(LivingEntity var1, int var2, boolean var3, Operation<Void> var4) {
      ClientEvent3.method369(var1, var2, var3, var4);
   }

   @ModifyExpressionValue(method = "jump()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getYaw()F"))
   private float hookJump$getYaw(float var1) {
      if ((Object)this != MINECRAFTCLIENT.player) {
         return var1;
      }

      LivingEntityJumpGetYawEvent var2 = new LivingEntityJumpGetYawEvent(var1);
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? var2.method137() : var1;
   }

   @WrapOperation(
      method = "travel(Lnet/minecraft/util/math/Vec3d;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z")
   )
   private boolean hookHasStatusEffect(LivingEntity var1, RegistryEntry<StatusEffect> var2, Operation<Boolean> var3) {
      if (var1.equals(MINECRAFTCLIENT.player) && var2 == StatusEffects.LEVITATION) {
         LivingEntityHasStatusEffectEvent var4 = new LivingEntityHasStatusEffectEvent();
         EventBus.INSTANCE.dispatch(var4);
         return !var4.isCanceled() && (Boolean)var3.call(var1, var2);
      } else {
         return (Boolean)var3.call(var1, var2);
      }
   }

   @Inject(
      method = "consumeItem()V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/item/ItemStack;finishUsing(Lnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;)Lnet/minecraft/item/ItemStack;",
         shift = Shift.AFTER
      )
   )
   private void hookConsumeItem(CallbackInfo var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EventBus.INSTANCE.dispatch(new LivingEntityConsumeItemEvent(this.activeItemStack));
      }
   }

   @Inject(method = "tickMovement()V", at = @At("HEAD"))
   private void hookTickMovement(CallbackInfo var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         LivingEntityTickMovementEvent var2 = new LivingEntityTickMovementEvent();
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            this.jumpingCooldown = 0;
         }
      }
   }

   @Inject(method = "addStatusEffect(Lnet/minecraft/entity/effect/StatusEffectInstance;Lnet/minecraft/entity/Entity;)Z", at = @At("HEAD"))
   private void hookAddStatusEffect(StatusEffectInstance var1, Entity var2, CallbackInfoReturnable<Boolean> var3) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EventBus.INSTANCE.dispatch(new LivingEntityAddStatusEffectEvent(var1));
      }
   }

   @Inject(method = "setStatusEffect(Lnet/minecraft/entity/effect/StatusEffectInstance;Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"))
   private void hookAddStatusEffect$1(StatusEffectInstance var1, Entity var2, CallbackInfo var3) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EventBus.INSTANCE.dispatch(new LivingEntityAddStatusEffectEvent(var1));
      }
   }

   @Inject(
      method = "removeStatusEffectInternal(Lnet/minecraft/registry/entry/RegistryEntry;)Lnet/minecraft/entity/effect/StatusEffectInstance;",
      at = @At("HEAD")
   )
   private void hookRemoveStatusEffect(RegistryEntry<StatusEffect> var1, CallbackInfoReturnable<StatusEffectInstance> var2) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EventBus.INSTANCE.dispatch(new LivingEntityRemoveStatusEffectEvent(var1));
      }
   }

   @Inject(method = "applyDamage", at = @At("HEAD"))
   private void hookDamage(DamageSource var1, float var2, CallbackInfo var3) {
      if (MINECRAFTCLIENT.player != null
         && var1.getAttacker() != null
         && var1.getAttacker().getName().getString().equalsIgnoreCase(MINECRAFTCLIENT.player.getName().getString())) {
         EventBus.INSTANCE.dispatch(new LivingEntityDamageEvent((LivingEntity)(Object)this));
      }
   }

   @Inject(method = "updateTrackedPositionAndAngles(DDDFFI)V", at = @At("HEAD"))
   private void hookUpdateTrackedPositionAndAngles(double var1, double var3, double var5, float var7, float var8, int var9, CallbackInfo var10) {
      EventBus.INSTANCE.dispatch(new LivingEntityUpdateTrackedPositionAndEvent((LivingEntity)(Object)this, var1, var3, var5, var7, var8));
   }

   @Inject(method = "travel(Lnet/minecraft/util/math/Vec3d;)V", at = @At("HEAD"), cancellable = true)
   private void hookTravelPre(Vec3d var1, CallbackInfo var2) {
      LivingEntityTravelPreEvent var3 = new LivingEntityTravelPreEvent((LivingEntity)(Object)this, true);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Inject(method = "travel(Lnet/minecraft/util/math/Vec3d;)V", at = @At("RETURN"))
   private void hookTravelPost(Vec3d var1, CallbackInfo var2) {
      EventBus.INSTANCE.dispatch(new LivingEntityTravelPreEvent((LivingEntity)(Object)this, false));
   }

   @WrapOperation(method = "tick()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isFallFlying()Z"))
   private boolean hookTick(LivingEntity var1, Operation<Boolean> var2) {
      boolean var3 = (Boolean)var2.call(var1);
      if (var1 == MINECRAFTCLIENT.player) {
         LivingEntityTickEvent var4 = new LivingEntityTickEvent(var1, var3);
         EventBus.INSTANCE.dispatch(var4);
         FakeFly var5 = FakeFly.getFakeFlyModule1383();
         if (var5 != null && var5.isFlag84()) {
            var5.setValue416(var3);
         }

         ElytraFly var6 = ElytraFly.getElytraFlyModule1374();
         if (var6 != null && var6.isFlag84()) {
            var6.setValue416(var3);
         }

         if (var4.isCanceled()) {
            return false;
         }
      }

      return var3;
   }

   @Redirect(method = "travel", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isFallFlying()Z"))
   private boolean hookTravel$isFallFlying(LivingEntity var1) {
      boolean var2 = var1.isFallFlying();
      if (var1 == MINECRAFTCLIENT.player) {
         ElytraFly var3 = ElytraFly.getElytraFlyModule1374();
         if (var3 != null && var3.isFlag84() && var3.isFlag415()) {
            return true;
         }

         FakeFly var4 = FakeFly.getFakeFlyModule1383();
         if (var4 != null && var4.isFlag84() && var4.isFlag87()) {
            return true;
         }
      }

      return var2;
   }

   @Inject(method = "tickMovement", at = @At(value = "CONSTANT", args = "stringValue=jump"))
   private void hookPlayerAiStep(CallbackInfo var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         EventBus.INSTANCE.dispatch(new LivingEntityPlayerAiStepEvent());
      }
   }

   @Inject(method = "getStepHeight()F", at = @At("HEAD"), cancellable = true)
   private void hookGetStepHeight(CallbackInfoReturnable<Float> var1) {
      if (Helper115.isFlag1978() && (Object)this == MINECRAFTCLIENT.player) {
         var1.setReturnValue(Helper115.method1979());
      } else {
         LivingEntityGetStepHeightEvent var2 = new LivingEntityGetStepHeightEvent((LivingEntity)(Object)this, var1.getReturnValueF());
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            var1.cancel();
            var1.setReturnValue(var2.method137());
         }
      }
   }

   @ModifyExpressionValue(
      method = "applyMovementInput(Lnet/minecraft/util/math/Vec3d;F)Lnet/minecraft/util/math/Vec3d;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isClimbing()Z")
   )
   public boolean climbingHook(boolean var1) {
      if ((Object)this == MINECRAFTCLIENT.player) {
         LivingEntityClimbingHookEvent var2 = new LivingEntityClimbingHookEvent();
         EventBus.INSTANCE.dispatch(var2);
         if (var2.isCanceled()) {
            return false;
         }
      }

      return var1;
   }
}
