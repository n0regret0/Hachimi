package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.PlayerInventorySetStackEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerInventory.class)
public class PlayerInventoryMixin {
   @Inject(method = "setStack", at = @At("HEAD"))
   private void hookSetStack(int var1, ItemStack var2, CallbackInfo var3) {
      PlayerInventorySetStackEvent var4 = new PlayerInventorySetStackEvent(var1, var2);
      EventBus.INSTANCE.dispatch(var4);
   }
}
