package net.hachimi.client.mixin;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.hachimi.client.impl.event.ParticleManagerAddEmitterEvent;
import net.hachimi.client.impl.event.ParticleManagerAddParticleEvent;
import net.hachimi.client.impl.event.ParticleManagerOnAddBlockBreakParticEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleManager.class)
public class ParticleManagerMixin {
   @Shadow
   @Final
   private Object2IntOpenHashMap<ParticleGroup> groupCounts;

   @Inject(method = "addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;", at = @At("HEAD"), cancellable = true)
   private void hookAddParticle(
      ParticleEffect var1, double var2, double var4, double var6, double var8, double var10, double var12, CallbackInfoReturnable<Particle> var14
   ) {
      ParticleManagerAddParticleEvent var15 = new ParticleManagerAddParticleEvent(var1);
      EventBus.INSTANCE.dispatch(var15);
      if (var15.isCanceled()) {
         var14.setReturnValue(null);
         var14.cancel();
      }
   }

   @Inject(method = "addEmitter(Lnet/minecraft/entity/Entity;Lnet/minecraft/particle/ParticleEffect;I)V", at = @At("HEAD"), cancellable = true)
   private void hookAddEmitter(Entity var1, ParticleEffect var2, int var3, CallbackInfo var4) {
      ParticleManagerAddEmitterEvent var5 = new ParticleManagerAddEmitterEvent(var2);
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
      }
   }

   @Inject(method = "addBlockBreakParticles", at = @At("HEAD"), cancellable = true)
   private void onAddBlockBreakParticles(BlockPos var1, BlockState var2, CallbackInfo var3) {
      ParticleManagerOnAddBlockBreakParticEvent var4 = new ParticleManagerOnAddBlockBreakParticEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }

   @Inject(method = "addBlockBreakingParticles", at = @At("HEAD"), cancellable = true)
   private void onAddBlockBreakingParticles(BlockPos var1, Direction var2, CallbackInfo var3) {
      ParticleManagerOnAddBlockBreakParticEvent var4 = new ParticleManagerOnAddBlockBreakParticEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
      }
   }
}
