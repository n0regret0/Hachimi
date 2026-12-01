package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ItemFrameEntityRendererRedirectIsEmpEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.entity.ItemFrameEntityRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemFrameEntityRenderer.class)
public class ItemFrameEntityRendererMixin {
   @Redirect(
      method = "render(Lnet/minecraft/entity/decoration/ItemFrameEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isEmpty()Z")
   )
   private boolean redirectIsEmpty(ItemStack var1) {
      ItemFrameEntityRendererRedirectIsEmpEvent var2 = new ItemFrameEntityRendererRedirectIsEmpEvent();
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? true : var1.isEmpty();
   }
}
