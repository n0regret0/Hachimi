package net.hachimi.client.mixin;

import net.hachimi.client.util.TextSeeThroughHelper;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderLayers.class)
public abstract class RenderLayersMixin {
   @Shadow
   public static RenderLayer getBlockLayer(BlockState var0) {
      return null;
   }

   @Inject(method = "getEntityBlockLayer", at = @At("HEAD"), cancellable = true)
   private static void hookGetEntityBlockLayer(BlockState var0, boolean var1, CallbackInfoReturnable<RenderLayer> var2) {
   }

   @Inject(method = "getItemLayer", at = @At("HEAD"), cancellable = true)
   private static void hookGetItemLayer(ItemStack var0, boolean var1, CallbackInfoReturnable<RenderLayer> var2) {
      var2.cancel();
      Item var3 = var0.getItem();
      if (var3 instanceof BlockItem) {
         if (getBlockLayer(((BlockItem)var3).getBlock().getDefaultState()) == RenderLayer.getTranslucent()) {
            if (!MinecraftClient.isFabulousGraphicsOrBetter()) {
               var2.setReturnValue(TextSeeThroughHelper.FUNCTION4.apply(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE));
            } else {
               var2.setReturnValue(
                  var1
                     ? TextSeeThroughHelper.FUNCTION4.apply(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE)
                     : TextSeeThroughHelper.FUNCTION3.apply(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE)
               );
            }
         } else {
            var2.setReturnValue(TextSeeThroughHelper.FUNCTION5.apply(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE));
         }
      } else {
         var2.setReturnValue(
            var1
               ? TextSeeThroughHelper.FUNCTION4.apply(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE)
               : TextSeeThroughHelper.FUNCTION3.apply(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE)
         );
      }
   }
}
