package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.RenderTickCounterDynamicBeginRenderTEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.RenderTickCounter.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Dynamic.class)
public class RenderTickCounter_DynamicMixin {
   @Shadow
   private float lastFrameDuration;
   @Shadow
   private float tickDelta;
   @Shadow
   private long prevTimeMillis;
   @Final
   @Shadow
   private float tickTime;

   @Inject(method = "beginRenderTick(J)I", at = @At("HEAD"), cancellable = true)
   private void hookBeginRenderTick(long var1, CallbackInfoReturnable<Integer> var3) {
      RenderTickCounterDynamicBeginRenderTEvent var4 = new RenderTickCounterDynamicBeginRenderTEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         this.lastFrameDuration = (float)(var1 - this.prevTimeMillis) / this.tickTime * var4.method137();
         this.prevTimeMillis = var1;
         this.tickDelta = this.tickDelta + this.lastFrameDuration;
         int var5 = (int)this.tickDelta;
         this.tickDelta -= var5;
         var3.setReturnValue(var5);
      }
   }
}
