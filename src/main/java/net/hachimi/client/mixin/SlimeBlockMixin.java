package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.SlimeBlockOnSteppedOnEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.block.BlockState;
import net.minecraft.block.SlimeBlock;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SlimeBlock.class)
public class SlimeBlockMixin implements Interface30 {
   @Inject(method = "onSteppedOn", at = @At("HEAD"), cancellable = true)
   private void hookOnSteppedOn(World var1, BlockPos var2, BlockState var3, Entity var4, CallbackInfo var5) {
      SlimeBlockOnSteppedOnEvent var6 = new SlimeBlockOnSteppedOnEvent();
      EventBus.INSTANCE.dispatch(var6);
      if (var6.isCanceled() && var4 == MINECRAFTCLIENT.player) {
         var5.cancel();
      }
   }
}
