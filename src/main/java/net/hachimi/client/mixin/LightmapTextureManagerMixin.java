package net.hachimi.client.mixin;

import java.awt.Color;
import net.hachimi.client.impl.event.LightmapTextureManagerUpdateEvent;
import net.hachimi.client.impl.event.LightmapTextureManagerUpdateEvent2;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.texture.NativeImage;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
   @Shadow
   @Final
   private NativeImage image;

   @ModifyArgs(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/texture/NativeImage;setColor(III)V"))
   private void hookUpdate(Args var1) {
      LightmapTextureManagerUpdateEvent2 var2 = new LightmapTextureManagerUpdateEvent2(var1.<Integer>get(2));
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.set(2, var2.method76());
      }
   }

   @Inject(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/texture/NativeImageBackedTexture;upload()V", shift = Shift.BEFORE))
   private void hookUpdate(float var1, CallbackInfo var2) {
      LightmapTextureManagerUpdateEvent var3 = new LightmapTextureManagerUpdateEvent();
      EventBus.INSTANCE.dispatch(var3);
      Color var4 = var3.getColor368();
      if (var3.isCanceled()) {
         for (int var5 = 0; var5 < 16; var5++) {
            for (int var6 = 0; var6 < 16; var6++) {
               int var7 = var4.getRed();
               int var8 = var4.getGreen();
               int var9 = var4.getBlue();
               this.image.setColor(var5, var6, 0xFF000000 | var9 << 16 | var8 << 8 | var7);
            }
         }
      }
   }
}
