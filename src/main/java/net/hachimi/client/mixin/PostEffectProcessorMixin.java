package net.hachimi.client.mixin;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.OverwriteBufferInterface;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.PostEffectProcessor;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PostEffectProcessor.class)
public class PostEffectProcessorMixin implements OverwriteBufferInterface {
   @Shadow
   @Final
   private List<PostEffectPass> passes;
   @Shadow
   @Final
   private Map<String, Framebuffer> targetsByName;
   @Unique
   private static final List<String> bufferTargets = new CopyOnWriteArrayList<>();

   @Override
   public void overwriteBuffer(String var1, Framebuffer var2) {
      Framebuffer var3 = this.targetsByName.get(var1);
      if (var3 != var2) {
         if (var3 != null) {
            for (PostEffectPass var5 : this.passes) {
               if (var5.input == var3) {
                  ((PostEffectPassAccessor)(Object)var5).hookSetInput(var2);
               }

               if (var5.output == var3) {
                  ((PostEffectPassAccessor)(Object)var5).hookSetOutput(var2);
               }
            }

            this.targetsByName.remove(var1);
            bufferTargets.remove(var1);
         }

         this.targetsByName.put(var1, var2);
         bufferTargets.add(var1);
      }
   }

   @Inject(method = "close", at = @At("HEAD"))
   private void hookClose(CallbackInfo var1) {
      for (String var3 : bufferTargets) {
         this.targetsByName.remove(var3);
      }
   }
}
