package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ClientEvent26;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public class BlockItemMixin {
   @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;Lnet/minecraft/block/BlockState;)Z", at = @At("RETURN"))
   private void onPlace(@NotNull ItemPlacementContext var1, BlockState var2, CallbackInfoReturnable<Boolean> var3) {
      if (var1.getWorld().isClient) {
         EventBus.INSTANCE.dispatch(ClientEvent26.method2080(var1.getBlockPos(), var2.getBlock()));
      }
   }
}
