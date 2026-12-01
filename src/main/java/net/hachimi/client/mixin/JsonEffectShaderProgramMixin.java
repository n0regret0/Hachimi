package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gl.JsonEffectShaderProgram;
import net.minecraft.client.gl.ShaderStage.Type;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(JsonEffectShaderProgram.class)
public class JsonEffectShaderProgramMixin {
   @WrapOperation(
      method = "<init>",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Identifier;ofVanilla(Ljava/lang/String;)Lnet/minecraft/util/Identifier;")
   )
   private Identifier ofVanilla0(String var1, Operation<Identifier> var2, ResourceFactory var3, String var4) {
      if (!var4.contains(":")) {
         return (Identifier)var2.call(var1);
      }

      Identifier var5 = Identifier.of(var4);
      return Identifier.of(var5.getNamespace(), "shaders/program/" + var5.getPath() + ".json");
   }

   @WrapOperation(
      method = "loadEffect",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Identifier;ofVanilla(Ljava/lang/String;)Lnet/minecraft/util/Identifier;")
   )
   private static Identifier ofVanilla1(String var0, Operation<Identifier> var1, ResourceFactory var2, Type var3, String var4) {
      if (!var4.contains(":")) {
         return (Identifier)var1.call(var0);
      }

      Identifier var5 = Identifier.of(var4);
      return Identifier.of(var5.getNamespace(), "shaders/program/" + var5.getPath() + var3.getFileExtension());
   }
}
