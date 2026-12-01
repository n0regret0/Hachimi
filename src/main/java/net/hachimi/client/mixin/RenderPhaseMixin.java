package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.impl.module.Glint;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.RenderPhase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderPhase.class)
public class RenderPhaseMixin {
   @Unique
   private boolean isItemGlint;
   @Unique
   private boolean isEntityGlint;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void onInit(String var1, Runnable var2, Runnable var3, CallbackInfo var4) {
      this.isItemGlint = var1.equals("glint_texturing");
      this.isEntityGlint = var1.equals("entity_glint_texturing");
   }

   @WrapOperation(
      method = "setupGlintTexturing(F)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;")
   )
   private static Object modifyGlintSpeed(SimpleOption<?> var0, Operation<Object> var1) {
      return Glint.isFlag87() ? Glint.method138() : var1.call(var0);
   }

   @Inject(method = "startDrawing()V", at = @At("TAIL"))
   private void onStartDrawing(CallbackInfo var1) {
      if (Glint.isFlag87()) {
         if (this.isItemGlint || this.isEntityGlint) {
            Glint.setValue416(this.isEntityGlint);
         }
      }
   }

   @Inject(method = "endDrawing()V", at = @At("TAIL"))
   private void onEndDrawing(CallbackInfo var1) {
      if (Glint.isFlag87()) {
         if (this.isItemGlint || this.isEntityGlint) {
            Glint.execute59();
         }
      }
   }
}
