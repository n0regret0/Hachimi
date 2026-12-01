package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.BiomeEffectsGetSkyColorEvent;
import net.hachimi.client.impl.event.ClientWorldAddEntityEvent;
import net.hachimi.client.impl.event.ClientWorldGetCloudsColorEvent;
import net.hachimi.client.impl.event.ClientWorldPlaySoundEvent;
import net.hachimi.client.impl.event.ClientWorldRemoveEntityEvent;
import net.hachimi.client.impl.event.ClientWorldSetBlockStateEvent;
import net.hachimi.client.impl.event.ClientWorldUnloadBlockEntitiesEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public abstract class ClientWorldMixin {
   @Inject(method = "addEntity", at = @At("HEAD"))
   private void hookAddEntity(Entity var1, CallbackInfo var2) {
      ClientWorldAddEntityEvent var3 = new ClientWorldAddEntityEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
   }

   @Inject(method = "removeEntity", at = @At("HEAD"))
   private void hookRemoveEntity(int var1, RemovalReason var2, CallbackInfo var3) {
      Entity var4 = MinecraftClient.getInstance().world == null ? null : MinecraftClient.getInstance().world.getEntityById(var1);
      if (var4 != null) {
         ClientWorldRemoveEntityEvent var5 = new ClientWorldRemoveEntityEvent(var4, var2);
         EventBus.INSTANCE.dispatch(var5);
      }
   }

   @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
   private void hookGetSkyColor(Vec3d var1, float var2, CallbackInfoReturnable<Vec3d> var3) {
      BiomeEffectsGetSkyColorEvent var4 = new BiomeEffectsGetSkyColorEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
         var3.setReturnValue(var4.getVec3d349());
      }
   }

   @Inject(method = "getCloudsColor", at = @At("HEAD"), cancellable = true)
   private void hookGetCloudsColor(float var1, CallbackInfoReturnable<Vec3d> var2) {
      ClientWorldGetCloudsColorEvent var3 = new ClientWorldGetCloudsColorEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
         var2.setReturnValue(var3.getVec3d349());
      }
   }

   @Inject(method = "playSound(DDDLnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZJ)V", at = @At("HEAD"), cancellable = true)
   private void hookPlaySound(
      double var1, double var3, double var5, SoundEvent var7, SoundCategory var8, float var9, float var10, boolean var11, long var12, CallbackInfo var14
   ) {
      ClientWorldPlaySoundEvent var15 = new ClientWorldPlaySoundEvent(new Vec3d(var1, var3, var5), var7, var8);
      EventBus.INSTANCE.dispatch(var15);
      if (var15.isCanceled()) {
         var14.cancel();
      }
   }

   @Inject(method = "setBlockState", at = @At("HEAD"), cancellable = true)
   private void hookSetBlockState(BlockPos var1, BlockState var2, int var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      ClientWorldSetBlockStateEvent var6 = new ClientWorldSetBlockStateEvent(var3, var1, var2);
      EventBus.INSTANCE.dispatch(var6);
      if (var6.isCanceled()) {
         var5.cancel();
         var5.setReturnValue(false);
      }
   }

   @Inject(method = "unloadBlockEntities", at = @At("HEAD"))
   private void hookUnloadBlockEntities(WorldChunk var1, CallbackInfo var2) {
      ClientWorldUnloadBlockEntitiesEvent var3 = new ClientWorldUnloadBlockEntitiesEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
   }
}
