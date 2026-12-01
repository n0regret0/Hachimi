package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ItemUsageContextGetStackEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemUsageContext.class)
public class ItemUsageContextMixin implements Interface30 {
   @Inject(method = "getStack", at = @At("RETURN"), cancellable = true)
   public void hookGetStack(CallbackInfoReturnable<ItemStack> var1) {
      ItemUsageContextGetStackEvent var2 = new ItemUsageContextGetStackEvent();
      EventBus.INSTANCE.dispatch(var2);
      if (MINECRAFTCLIENT.player != null && ((ItemStack)var1.getReturnValue()).equals(MINECRAFTCLIENT.player.getMainHandStack()) && var2.isCanceled()) {
         var1.setReturnValue(var2.getItemStack370());
      }
   }
}
