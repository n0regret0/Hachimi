package net.hachimi.client.mixin;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import java.util.SequencedMap;
import net.hachimi.client.util.TextSeeThroughHelper;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.chunk.BlockBufferAllocatorStorage;
import net.minecraft.client.render.model.ModelLoader;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BufferBuilderStorage.class)
public class BufferBuilderStorageMixin {
   @Shadow
   @Final
   private BlockBufferAllocatorStorage blockBufferBuilders;
   @Final
   @Shadow
   @Mutable
   private Immediate entityVertexConsumers;
   @Final
   @Shadow
   @Mutable
   private OutlineVertexConsumerProvider outlineVertexConsumers;
   @Mutable
   @Shadow
   @Final
   private Immediate effectVertexConsumers;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void hookInit(int var1, CallbackInfo var2) {
      SequencedMap var3 = Util.make(new Object2ObjectLinkedOpenHashMap(), var1x -> {
         var1x.put(TexturedRenderLayers.getEntitySolid(), this.blockBufferBuilders.get(RenderLayer.getSolid()));
         var1x.put(TexturedRenderLayers.getEntityCutout(), this.blockBufferBuilders.get(RenderLayer.getCutout()));
         var1x.put(TexturedRenderLayers.getBannerPatterns(), this.blockBufferBuilders.get(RenderLayer.getCutoutMipped()));
         var1x.put(TexturedRenderLayers.getEntityTranslucentCull(), this.blockBufferBuilders.get(RenderLayer.getTranslucent()));
         var1x.put(TexturedRenderLayers.getShieldPatterns(), new BufferAllocator(TexturedRenderLayers.getBeds().getExpectedBufferSize()));
         var1x.put(TexturedRenderLayers.getBeds(), new BufferAllocator(TexturedRenderLayers.getBeds().getExpectedBufferSize()));
         var1x.put(TexturedRenderLayers.getShulkerBoxes(), new BufferAllocator(TexturedRenderLayers.getShulkerBoxes().getExpectedBufferSize()));
         var1x.put(TexturedRenderLayers.getSign(), new BufferAllocator(TexturedRenderLayers.getHangingSign().getExpectedBufferSize()));
         var1x.put(TexturedRenderLayers.getHangingSign(), new BufferAllocator(TexturedRenderLayers.getHangingSign().getExpectedBufferSize()));
         var1x.put(TexturedRenderLayers.getChest(), new BufferAllocator(786432));
         var1x.put(RenderLayer.getArmorEntityGlint(), new BufferAllocator(RenderLayer.getArmorEntityGlint().getExpectedBufferSize()));
         var1x.put(RenderLayer.getGlint(), new BufferAllocator(RenderLayer.getArmorEntityGlint().getExpectedBufferSize()));
         var1x.put(RenderLayer.getGlintTranslucent(), new BufferAllocator(RenderLayer.getGlintTranslucent().getExpectedBufferSize()));
         var1x.put(RenderLayer.getEntityGlint(), new BufferAllocator(RenderLayer.getEntityGlint().getExpectedBufferSize()));
         var1x.put(RenderLayer.getDirectEntityGlint(), new BufferAllocator(RenderLayer.getDirectEntityGlint().getExpectedBufferSize()));
         var1x.put(RenderLayer.getWaterMask(), new BufferAllocator(RenderLayer.getWaterMask().getExpectedBufferSize()));
         ModelLoader.BLOCK_DESTRUCTION_RENDER_LAYERS.forEach(var1xx -> var1x.put(var1xx, new BufferAllocator(var1xx.getExpectedBufferSize())));
         var1x.put(TextSeeThroughHelper.RENDERLAYER, new BufferAllocator(TextSeeThroughHelper.RENDERLAYER.getExpectedBufferSize()));
      });
      this.effectVertexConsumers = VertexConsumerProvider.immediate(new BufferAllocator(1536));
      this.entityVertexConsumers = VertexConsumerProvider.immediate(var3, new BufferAllocator(786432));
      this.outlineVertexConsumers = new OutlineVertexConsumerProvider(this.entityVertexConsumers);
   }
}
