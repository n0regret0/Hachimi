package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ArmorFeatureRendererRenderArmorEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
public class ArmorFeatureRendererMixin {
   @Inject(method = "renderArmor", at = @At("HEAD"), cancellable = true)
   private void hookRenderArmor(
      MatrixStack var1, VertexConsumerProvider var2, LivingEntity var3, EquipmentSlot var4, int var5, BipedEntityModel<?> var6, CallbackInfo var7
   ) {
      ArmorFeatureRendererRenderArmorEvent var8 = new ArmorFeatureRendererRenderArmorEvent(var3);
      EventBus.INSTANCE.dispatch(var8);
      if (var8.isCanceled()) {
         var7.cancel();
      }
   }
}
