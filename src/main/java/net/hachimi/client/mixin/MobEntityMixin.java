package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.MobEntityIsAiDisabledEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.PigEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEntity.class)
public class MobEntityMixin {
   @Inject(method = "isAiDisabled", at = @At("HEAD"), cancellable = true)
   private void hookIsAiDisabled(CallbackInfoReturnable<Boolean> var1) {
      MobEntity var2 = (MobEntity)(Object)this;
      if (var2 instanceof PigEntity) {
         MobEntityIsAiDisabledEvent var3 = new MobEntityIsAiDisabledEvent((PigEntity)var2);
         EventBus.INSTANCE.dispatch(var3);
         if (var3.isCanceled()) {
            var1.cancel();
            var1.setReturnValue(true);
         }
      }
   }
}
