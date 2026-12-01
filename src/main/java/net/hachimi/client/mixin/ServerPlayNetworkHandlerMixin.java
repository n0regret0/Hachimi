package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ServerPlayNetworkHandlerTickEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayNetworkHandler.class)
public class ServerPlayNetworkHandlerMixin {
   @Inject(method = "tick", at = @At("HEAD"))
   private void hookTick(CallbackInfo var1) {
      ServerPlayNetworkHandlerTickEvent var2 = new ServerPlayNetworkHandlerTickEvent();
      EventBus.INSTANCE.dispatch(var2);
   }
}
