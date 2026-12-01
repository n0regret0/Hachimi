package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.FireworkRocketItemUseEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.FireworkRocketItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FireworkRocketItem.class)
public class FireworkRocketItemMixin {
   @Inject(method = "use", at = @At("HEAD"))
   private void hookUse(World var1, PlayerEntity var2, Hand var3, CallbackInfoReturnable<TypedActionResult<ItemStack>> var4) {
      FireworkRocketItemUseEvent var5 = new FireworkRocketItemUseEvent();
      EventBus.INSTANCE.dispatch(var5);
   }
}
