package net.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerAttackEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerBreakBEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerInteraEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerInteraEvent2;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerInteraEvent3;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerRedireEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerSyncSeEvent;
import net.hachimi.client.impl.event.ItemUsageContextGetStackEvent;
import net.hachimi.client.impl.module.SpeedMine;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.GameMode;
import net.minecraft.world.border.WorldBorder;
import org.apache.commons.lang3.mutable.MutableObject;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin implements Interface30 {
   @Shadow
   private GameMode gameMode;
   @Shadow
   private int blockBreakingCooldown;

   @Shadow
   protected abstract void syncSelectedSlot();

   @Shadow
   protected abstract void sendSequencedPacket(ClientWorld var1, SequencedPacketCreator var2);

   @WrapOperation(
      method = "isCurrentlyBreaking(Lnet/minecraft/util/math/BlockPos;)Z",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/item/ItemStack;areItemsAndComponentsEqual(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z"
      )
   )
   private boolean hookIsCurrentlyBreakingStack(ItemStack var1, ItemStack var2, Operation<Boolean> var3) {
      SpeedMine var4 = SpeedMine.getSpeedMineModule1560();
      return var4 != null && var4.isFlag767() ? true : (Boolean)var3.call(var1, var2);
   }

   @Inject(method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"))
   private void hookUpdateBlockBreakingProgressCooldown(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      SpeedMine var4 = SpeedMine.getSpeedMineModule1560();
      if (var4 != null && var4.isFlag768()) {
         this.blockBreakingCooldown = 0;
      }
   }

   @Inject(method = "cancelBlockBreaking()V", at = @At("HEAD"), cancellable = true)
   private void hookCancelBlockBreaking(CallbackInfo var1) {
      SpeedMine var2 = SpeedMine.getSpeedMineModule1560();
      if (var2 != null && var2.isFlag769()) {
         var1.cancel();
      }
   }

   @Inject(method = "attackBlock", at = @At("HEAD"), cancellable = true)
   private void hookAttackBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      BlockState var4 = MINECRAFTCLIENT.world.getBlockState(var1);
      ClientPlayerInteractionManagerAttackEvent var5 = new ClientPlayerInteractionManagerAttackEvent(var1, var4, var2);
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var3.cancel();
         var3.setReturnValue(false);
      }
   }

   @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
   private void hookInteractBlock(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      ClientPlayerInteractionManagerInteraEvent var5 = new ClientPlayerInteractionManagerInteraEvent(var1, var2, var3);
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.setReturnValue(ActionResult.SUCCESS);
         var4.cancel();
      }
   }

   @Redirect(
      method = "interactBlock",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/world/border/WorldBorder;contains(Lnet/minecraft/util/math/BlockPos;)Z")
   )
   private boolean hookInteractBlock$2(WorldBorder var1, BlockPos var2) {
      ClientPlayerInteractionManagerInteraEvent2 var3 = new ClientPlayerInteractionManagerInteraEvent2();
      EventBus.INSTANCE.dispatch(var3);
      return var3.isCanceled() ? true : var1.contains(var2);
   }

   @Inject(method = "breakBlock", at = @At("HEAD"), cancellable = true)
   private void hookBreakBlock(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      ClientPlayerInteractionManagerBreakBEvent var3 = new ClientPlayerInteractionManagerBreakBEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.setReturnValue(false);
         var2.cancel();
      }
   }

   @Inject(method = "interactItem", at = @At("HEAD"), cancellable = true)
   public void hookInteractItem(PlayerEntity var1, Hand var2, CallbackInfoReturnable<ActionResult> var3) {
      ClientPlayerInteractionManagerInteraEvent3 var4 = new ClientPlayerInteractionManagerInteraEvent3();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         var3.cancel();
         if (this.gameMode == GameMode.SPECTATOR) {
            var3.setReturnValue(ActionResult.PASS);
            return;
         }

         this.syncSelectedSlot();
         MutableObject var5 = new MutableObject();
         this.sendSequencedPacket(
            MINECRAFTCLIENT.world,
            var3x -> {
               PlayerInteractItemC2SPacket var4x = new PlayerInteractItemC2SPacket(
                  var2,
                  var3x,
                  Managers.manager8.isFlag87() ? Managers.manager8.method137() : var1.getYaw(),
                  Managers.manager8.isFlag87() ? Managers.manager8.method363() : var1.getPitch()
               );
               ItemStack var5x = var1.getStackInHand(var2);
               if (var1.getItemCooldownManager().isCoolingDown(var5x.getItem())) {
                  var5.setValue(ActionResult.PASS);
                  return var4x;
               }

               TypedActionResult var6 = var5x.use(MINECRAFTCLIENT.world, var1, var2);
               ItemStack var7 = (ItemStack)var6.getValue();
               if (var7 != var5x) {
                  var1.setStackInHand(var2, var7);
               }

               var5.setValue(var6.getResult());
               return var4x;
            }
         );
         var3.setReturnValue((ActionResult)var5.getValue());
      }
   }

   @Redirect(
      method = "interactBlockInternal",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;shouldCancelInteraction()Z")
   )
   private boolean hookRedirectInteractBlockInternal$shouldCancelInteraction(ClientPlayerEntity var1) {
      ClientPlayerInteractionManagerRedireEvent var2 = new ClientPlayerInteractionManagerRedireEvent();
      EventBus.INSTANCE.dispatch(var2);
      return var1.isSneaking() || var2.isCanceled();
   }

   @Redirect(
      method = "interactBlockInternal",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;getStackInHand(Lnet/minecraft/util/Hand;)Lnet/minecraft/item/ItemStack;"
      )
   )
   private ItemStack hookRedirectInteractBlockInternal$getStackInHand(ClientPlayerEntity var1, Hand var2) {
      if (var2.equals(Hand.OFF_HAND)) {
         return var1.getStackInHand(var2);
      }

      ItemUsageContextGetStackEvent var3 = new ItemUsageContextGetStackEvent();
      EventBus.INSTANCE.dispatch(var3);
      return var3.isCanceled() ? var3.getItemStack370() : var1.getStackInHand(Hand.MAIN_HAND);
   }

   @Redirect(method = "interactBlockInternal", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;isEmpty()Z", ordinal = 0))
   private boolean hookRedirectInteractBlockInternal$getMainHandStack(ItemStack var1) {
      ItemUsageContextGetStackEvent var2 = new ItemUsageContextGetStackEvent();
      EventBus.INSTANCE.dispatch(var2);
      return var2.isCanceled() ? var2.getItemStack370().isEmpty() : var1.isEmpty();
   }

   @Inject(method = "syncSelectedSlot", at = @At("HEAD"), cancellable = true)
   private void hookSyncSelectedSlot(CallbackInfo var1) {
      ClientPlayerInteractionManagerSyncSeEvent var2 = new ClientPlayerInteractionManagerSyncSeEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (var2.isCanceled()) {
         var1.cancel();
      }
   }
}
