package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.hachimi.client.impl.module.Glint;
import net.hachimi.client.util.TintedVertexConsumer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.item.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
   @ModifyReturnValue(method = "getItemGlintConsumer", at = @At("RETURN"))
   private static VertexConsumer hookGlintConsumer(VertexConsumer var0) {
      Glint var1 = Glint.getGlintModule1651();
      return var1 != null && var1.isFlag415() ? new TintedVertexConsumer(var0, var1.method76()) : var0;
   }

   @ModifyReturnValue(method = "getArmorGlintConsumer", at = @At("RETURN"))
   private static VertexConsumer hookDirectGlintConsumer(VertexConsumer var0) {
      Glint var1 = Glint.getGlintModule1651();
      return var1 != null && var1.isFlag415() ? new TintedVertexConsumer(var0, var1.method76()) : var0;
   }
}
