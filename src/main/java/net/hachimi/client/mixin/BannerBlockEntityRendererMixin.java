package net.hachimi.client.mixin;

import java.util.function.Function;
import net.hachimi.client.util.TextSeeThroughHelper;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BannerBlockEntityRenderer.class)
public class BannerBlockEntityRendererMixin {
   @Redirect(
      method = "renderCanvas(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;IILnet/minecraft/client/model/ModelPart;Lnet/minecraft/client/util/SpriteIdentifier;ZLnet/minecraft/util/DyeColor;Lnet/minecraft/component/type/BannerPatternsComponent;Z)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/SpriteIdentifier;getVertexConsumer(Lnet/minecraft/client/render/VertexConsumerProvider;Ljava/util/function/Function;Z)Lnet/minecraft/client/render/VertexConsumer;"
      )
   )
   private static VertexConsumer hookRenderCanvas(SpriteIdentifier var0, VertexConsumerProvider var1, Function<Identifier, RenderLayer> var2, boolean var3) {
      return var0.getVertexConsumer(var1, TextSeeThroughHelper.FUNCTION2);
   }
}
