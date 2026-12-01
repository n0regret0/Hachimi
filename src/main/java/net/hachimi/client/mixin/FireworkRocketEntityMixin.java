package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.WasShotInterface;
import net.hachimi.client.impl.event.FireworkRocketEntityFireworkAddVelocEvent;
import net.hachimi.client.impl.event.FireworkRocketEntityTickEvent;
import net.hachimi.client.impl.event.FireworkRocketEntityTickPreEvent;
import net.hachimi.client.impl.event.GrimTestEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireworkRocketEntity.class)
public class FireworkRocketEntityMixin implements Interface30, WasShotInterface {
   @Shadow
   @Nullable
   private LivingEntity shooter;
   @Shadow
   private int life;
   @Shadow
   private int lifeTime;

   @Override
   public boolean wasShot() {
      return ((FireworkRocketEntity)(Object)this).wasShotByEntity();
   }

   @Override
   public Entity getOwner() {
      return ((FireworkRocketEntity)(Object)this).getOwner();
   }

   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   private void hookTick(CallbackInfo var1) {
      FireworkRocketEntityTickEvent var2 = new FireworkRocketEntityTickEvent((FireworkRocketEntity)(Object)this);
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
      }
   }

   @WrapOperation(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/Vec3d;add(DDD)Lnet/minecraft/util/math/Vec3d;", ordinal = 0))
   private Vec3d hookFireworkAddVelocity(Vec3d var1, double var2, double var4, double var6, Operation<Vec3d> var8) {
      if (this.shooter != MINECRAFTCLIENT.player) {
         return (Vec3d)var8.call(var1, var2, var4, var6);
      }

      FireworkRocketEntityFireworkAddVelocEvent var9 = new FireworkRocketEntityFireworkAddVelocEvent(var2, var4, var6);
      EventBus.INSTANCE.dispatch(var9);
      return var9.isCanceled() ? var1.add(var9.method138(), var9.method139(), var9.method140()) : (Vec3d)var8.call(var1, var2, var4, var6);
   }

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/projectile/FireworkRocketEntity;updateRotation()V", shift = Shift.AFTER),
      cancellable = true
   )
   private void hookTickPre(CallbackInfo var1) {
      if (this.life > this.lifeTime) {
         FireworkRocketEntity var2 = (FireworkRocketEntity)(Object)this;
         FireworkRocketEntityTickPreEvent var3 = new FireworkRocketEntityTickPreEvent(var2);
         EventBus.INSTANCE.dispatch(var3);
         if (var3.isCanceled()) {
            var1.cancel();
            if (this.life == 0 && !var2.isSilent()) {
               MINECRAFTCLIENT.world
                  .playSound(null, var2.getX(), var2.getY(), var2.getZ(), SoundEvents.ENTITY_FIREWORK_ROCKET_LAUNCH, SoundCategory.AMBIENT, 3.0F, 1.0F);
            }

            this.life++;
            if (MINECRAFTCLIENT.world.isClient && this.life % 2 < 2) {
               MINECRAFTCLIENT.world
                  .addParticle(
                     ParticleTypes.FIREWORK,
                     var2.getX(),
                     var2.getY(),
                     var2.getZ(),
                     MINECRAFTCLIENT.world.random.nextGaussian() * 0.05,
                     -var2.getVelocity().y * 0.5,
                     MINECRAFTCLIENT.world.random.nextGaussian() * 0.05
                  );
            }
         }
      }
   }

   @WrapOperation(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;")
   )
   private Vec3d hookGetRotationVector(LivingEntity var1, Operation<Vec3d> var2) {
      GrimTestEvent var3 = new GrimTestEvent(var1, var1.getYaw(), var1.getPitch());
      EventBus.INSTANCE.dispatch(var3);
      return var3.isCanceled() ? var3.getVec3d349() : (Vec3d)var2.call(var1);
   }
}
