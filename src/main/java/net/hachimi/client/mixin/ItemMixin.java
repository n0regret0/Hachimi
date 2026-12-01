package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ItemFinishUsingEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class ItemMixin {
   @Inject(method = "finishUsing", at = @At("HEAD"))
   private void hookFinishUsing(ItemStack var1, World var2, LivingEntity var3, CallbackInfoReturnable<ItemStack> var4) {
      ItemFinishUsingEvent var5 = new ItemFinishUsingEvent(var1);
      EventBus.INSTANCE.dispatch(var5);
   }
}
