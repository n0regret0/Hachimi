package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.EmitterParticleOnTickEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.particle.EmitterParticle;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EmitterParticle.class)
public abstract class EmitterParticleMixin extends ParticleMixin implements Interface30 {
   @Shadow
   @Final
   private ParticleEffect parameters;
   @Shadow
   @Final
   private Entity entity;
   @Shadow
   private int emitterAge;
   @Mutable
   @Shadow
   @Final
   private int maxEmitterAge;

   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   private void onTick(CallbackInfo var1) {
      EmitterParticleOnTickEvent var2 = new EmitterParticleOnTickEvent(this.parameters, 16, 30);
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
         this.maxEmitterAge = var2.method77();

         for (int var3 = 0; var3 < var2.method76(); var3++) {
            double var8 = RANDOM.nextFloat() * 2.0F - 1.0F;
            double var4;
            double var6;
            if (!(var8 * var8 + (var6 = RANDOM.nextFloat() * 2.0F - 1.0F) * var6 + (var4 = RANDOM.nextFloat() * 2.0F - 1.0F) * var4 > 1.0)) {
               double var10 = this.entity.offsetX(var8 / 4.0);
               double var12 = this.entity.getBodyY(0.5 + var6 / 4.0);
               double var14 = this.entity.offsetZ(var4 / 4.0);
               MINECRAFTCLIENT.world.addParticle(this.parameters, false, var10, var12, var14, var8, var6 + 0.2, var4);
            }
         }

         this.emitterAge++;
         if (this.emitterAge >= this.maxEmitterAge) {
            this.markDead();
         }
      }
   }
}
