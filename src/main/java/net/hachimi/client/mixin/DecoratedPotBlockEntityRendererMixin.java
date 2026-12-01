package net.hachimi.client.mixin;

import java.util.function.Function;
import net.hachimi.client.util.TextSeeThroughHelper;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.DecoratedPotBlockEntityRenderer;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DecoratedPotBlockEntityRenderer.class)
public class DecoratedPotBlockEntityRendererMixin {
   @Redirect(
      method = "render(Lnet/minecraft/block/entity/DecoratedPotBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/SpriteIdentifier;getVertexConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Ljava/util/function/Function;)Lnet/minecraft/client/render/VertexConsumer;"
      )
   )
   private VertexConsumer hookRender(SpriteIdentifier var1, VertexConsumerProvider var2, Function<Identifier, RenderLayer> var3) {
      return var1.getVertexConsumer(var2, TextSeeThroughHelper.FUNCTION2);
   }

   @Redirect(
      method = "renderDecoratedSide",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/SpriteIdentifier;getVertexConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Ljava/util/function/Function;)Lnet/minecraft/client/render/VertexConsumer;"
      )
   )
   private VertexConsumer hookRenderDecoratedSide(SpriteIdentifier var1, VertexConsumerProvider var2, Function<Identifier, RenderLayer> var3) {
      return var1.getVertexConsumer(var2, TextSeeThroughHelper.FUNCTION2);
   }
}
