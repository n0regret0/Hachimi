package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.HeldItemRendererApplyEatOrDrinkTransEvent;
import net.hachimi.client.impl.event.HeldItemRendererEquipProgressMainhanEvent;
import net.hachimi.client.impl.event.HeldItemRendererRenderArmEvent;
import net.hachimi.client.impl.event.HeldItemRendererRenderFirstPersonIteEvent;
import net.hachimi.client.impl.event.HeldItemRendererRenderFirstPersonIteEvent2;
import net.hachimi.client.impl.event.HeldItemRendererUpdateHeldItemsEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin implements Interface30 {
   @Shadow
   @Final
   private EntityRenderDispatcher entityRenderDispatcher;
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   private ItemStack mainHand;
   @Shadow
   private ItemStack offHand;
   @Shadow
   public float equipProgressMainHand;
   @Shadow
   public float equipProgressOffHand;
   @Shadow
   public float prevEquipProgressMainHand;
   @Shadow
   public float prevEquipProgressOffHand;

   @Inject(method = "renderArmHoldingItem", at = @At("HEAD"), cancellable = true)
   private void hookRenderArm(MatrixStack var1, VertexConsumerProvider var2, int var3, float var4, float var5, Arm var6, CallbackInfo var7) {
      PlayerEntityRenderer var8 = (PlayerEntityRenderer)this.entityRenderDispatcher.<AbstractClientPlayerEntity>getRenderer(this.client.player);
      HeldItemRendererRenderArmEvent var9 = new HeldItemRendererRenderArmEvent(var1, var2, var3, var4, var5, var6, var8);
      EventBus.INSTANCE.dispatch(var9);
      if (var9.isCanceled()) {
         var7.cancel();
      }
   }

   @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
   private void hookRenderFirstPersonItem$2(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      VertexConsumerProvider var9,
      int var10,
      CallbackInfo var11
   ) {
      HeldItemRendererRenderFirstPersonIteEvent2 var12 = new HeldItemRendererRenderFirstPersonIteEvent2(var4, var6, var7, var8);
      EventBus.INSTANCE.dispatch(var12);
      if (var12.isCanceled()) {
         var11.cancel();
      }
   }

   @Inject(
      method = "renderFirstPersonItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"
      )
   )
   private void hookRenderFirstPersonItem(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      VertexConsumerProvider var9,
      int var10,
      CallbackInfo var11
   ) {
      HeldItemRendererRenderFirstPersonIteEvent var12 = new HeldItemRendererRenderFirstPersonIteEvent(var4, var6, var7, var8);
      EventBus.INSTANCE.dispatch(var12);
   }

   @Inject(method = "applyEatOrDrinkTransformation", at = @At("HEAD"), cancellable = true)
   private void hookApplyEatOrDrinkTransformation(MatrixStack var1, float var2, Arm var3, ItemStack var4, PlayerEntity var5, CallbackInfo var6) {
      var6.cancel();
      float var8 = this.client.player.getItemUseTimeLeft() - var2 + 1.0F;
      float var9 = var8 / var4.getMaxUseTime(MINECRAFTCLIENT.player);
      if (var9 < 0.8F) {
         float var7 = MathHelper.abs(MathHelper.cos(var8 / 4.0F * 3.1415927F) * 0.1F);
         HeldItemRendererApplyEatOrDrinkTransEvent var10 = new HeldItemRendererApplyEatOrDrinkTransEvent();
         EventBus.INSTANCE.dispatch(var10);
         var1.translate(0.0F, var10.isCanceled() ? var7 * var10.method137() : var7, 0.0F);
      }

      float var11 = 1.0F - (float)Math.pow(var9, 27.0);
      int var12 = var3 == Arm.RIGHT ? 1 : -1;
      var1.translate(var11 * 0.6F * var12, var11 * -0.5F, var11 * 0.0F);
      var1.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var12 * var11 * 90.0F));
      var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var11 * 10.0F));
      var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var12 * var11 * 30.0F));
   }

   @ModifyArg(method = "updateHeldItems", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;clamp(FFF)F", ordinal = 2), index = 0)
   private float hookEquipProgressMainhand(float var1) {
      HeldItemRendererEquipProgressMainhanEvent var2 = new HeldItemRendererEquipProgressMainhanEvent();
      EventBus.INSTANCE.dispatch(var2);
      float var3 = MINECRAFTCLIENT.player.getAttackCooldownProgress(1.0F);
      float var4 = var2.isCanceled() ? 1.0F : var3 * var3 * var3;
      return (ItemStack.areEqual(this.mainHand, MINECRAFTCLIENT.player.getMainHandStack()) ? var4 : 0.0F) - this.equipProgressMainHand;
   }

   @Inject(method = "updateHeldItems", at = @At("HEAD"), cancellable = true)
   private void hookUpdateHeldItems(CallbackInfo var1) {
      ItemStack var2 = MINECRAFTCLIENT.player.getMainHandStack();
      ItemStack var3 = MINECRAFTCLIENT.player.getOffHandStack();
      HeldItemRendererUpdateHeldItemsEvent var4 = new HeldItemRendererUpdateHeldItemsEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var1.cancel();
         this.equipProgressMainHand = 1.0F;
         this.equipProgressOffHand = 1.0F;
         this.prevEquipProgressMainHand = 1.0F;
         this.prevEquipProgressOffHand = 1.0F;
         this.mainHand = var2;
         this.offHand = var3;
      }
   }
}
