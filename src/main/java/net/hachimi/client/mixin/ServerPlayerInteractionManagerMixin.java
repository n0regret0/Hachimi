package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ServerPlayerInteractionManagerFinishEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerInteractionManager.class)
public class ServerPlayerInteractionManagerMixin {
   @Inject(method = "finishMining", at = @At("HEAD"), cancellable = true)
   private void hookFinishMining(BlockPos var1, int var2, String var3, CallbackInfo var4) {
      ServerPlayerInteractionManagerFinishEvent var5 = new ServerPlayerInteractionManagerFinishEvent();
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
      }
   }
}
