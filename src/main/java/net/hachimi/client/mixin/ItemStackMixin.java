package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ItemStackInitItemEvent;
import net.hachimi.client.impl.module.Glint;
import net.hachimi.eventbus.EventBus;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
   @Shadow
   public abstract int getDamage();

   @Shadow
   public abstract void setDamage(int var1);

   @Inject(method = "<init>(Lnet/minecraft/item/ItemConvertible;I)V", at = @At("RETURN"))
   private void hookInitItem(ItemConvertible var1, int var2, CallbackInfo var3) {
      if (EventBus.INSTANCE != null) {
         ItemStackInitItemEvent var4 = new ItemStackInitItemEvent(this.getDamage());
         EventBus.INSTANCE.dispatch(var4);
         if (var4.isCanceled()) {
            this.setDamage(var4.method77());
         }
      }
   }

   @Inject(method = "hasGlint", at = @At("HEAD"), cancellable = true)
   private void hookForceGlint(CallbackInfoReturnable<Boolean> var1) {
      Glint var2 = Glint.getGlintModule1651();
      if (var2 != null && var2.isFlag764()) {
         var1.setReturnValue(true);
      }
   }
}
