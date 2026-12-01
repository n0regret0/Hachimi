package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.CameraClipToSpaceEvent;
import net.hachimi.client.impl.event.CameraUpdatePositionEvent;
import net.hachimi.client.impl.event.CameraUpdateRotationEvent;
import net.hachimi.client.impl.event.InGameOverlayRendererRenderUnderwateEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @Shadow
   private float lastTickDelta;

   @Shadow
   protected abstract void setPos(double var1, double var3, double var5);

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Inject(method = "getSubmersionType", at = @At("HEAD"), cancellable = true)
   private void hookGetSubmersionType(CallbackInfoReturnable<CameraSubmersionType> var1) {
      InGameOverlayRendererRenderUnderwateEvent var2 = new InGameOverlayRendererRenderUnderwateEvent(null);
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.setReturnValue(CameraSubmersionType.NONE);
         var1.cancel();
      }
   }

   @Inject(method = "clipToSpace", at = @At("HEAD"), cancellable = true)
   private void hookClipToSpace(float var1, CallbackInfoReturnable<Float> var2) {
      CameraClipToSpaceEvent var3 = new CameraClipToSpaceEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.setReturnValue(var3.method137());
         var2.cancel();
      }
   }

   @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V"))
   private void hookUpdatePosition(Camera var1, double var2, double var4, double var6) {
      CameraUpdatePositionEvent var8 = new CameraUpdatePositionEvent(var2, var4, var6, this.lastTickDelta);
      EventBus.INSTANCE.dispatch(var8);
      this.setPos(var8.method138(), var8.method139(), var8.method140());
   }

   @Redirect(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
   private void hookUpdateRotation(Camera var1, float var2, float var3) {
      CameraUpdateRotationEvent var4 = new CameraUpdateRotationEvent(var2, var3, this.lastTickDelta);
      EventBus.INSTANCE.dispatch(var4);
      this.setRotation(var4.method137(), var4.method363());
   }
}
