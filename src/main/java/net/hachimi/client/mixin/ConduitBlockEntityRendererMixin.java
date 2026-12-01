package net.hachimi.client.mixin;

import java.util.function.Function;
import net.hachimi.client.util.TextSeeThroughHelper;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.ConduitBlockEntityRenderer;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ConduitBlockEntityRenderer.class)
public class ConduitBlockEntityRendererMixin {
   @Redirect(
      method = "render(Lnet/minecraft/block/entity/ConduitBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/SpriteIdentifier;getVertexConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Ljava/util/function/Function;)Lnet/minecraft/client/render/VertexConsumer;",
         ordinal = 0
      )
   )
   private VertexConsumer hookRender(SpriteIdentifier var1, VertexConsumerProvider var2, Function<Identifier, RenderLayer> var3) {
      return var1.getVertexConsumer(var2, TextSeeThroughHelper.FUNCTION2);
   }

   @Redirect(
      method = "render(Lnet/minecraft/block/entity/ConduitBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/SpriteIdentifier;getVertexConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Ljava/util/function/Function;)Lnet/minecraft/client/render/VertexConsumer;",
         ordinal = 1
      )
   )
   private VertexConsumer hookRender$1(SpriteIdentifier var1, VertexConsumerProvider var2, Function<Identifier, RenderLayer> var3) {
      return var1.getVertexConsumer(var2, TextSeeThroughHelper.FUNCTION6);
   }

   @Redirect(
      method = "render(Lnet/minecraft/block/entity/ConduitBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/SpriteIdentifier;getVertexConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Ljava/util/function/Function;)Lnet/minecraft/client/render/VertexConsumer;",
         ordinal = 2
      )
   )
   private VertexConsumer hookRender$2(SpriteIdentifier var1, VertexConsumerProvider var2, Function<Identifier, RenderLayer> var3) {
      return var1.getVertexConsumer(var2, TextSeeThroughHelper.FUNCTION6);
   }

   @Redirect(
      method = "render(Lnet/minecraft/block/entity/ConduitBlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/SpriteIdentifier;getVertexConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Ljava/util/function/Function;)Lnet/minecraft/client/render/VertexConsumer;",
         ordinal = 3
      )
   )
   private VertexConsumer hookRender$3(SpriteIdentifier var1, VertexConsumerProvider var2, Function<Identifier, RenderLayer> var3) {
      return var1.getVertexConsumer(var2, TextSeeThroughHelper.FUNCTION6);
   }
}
