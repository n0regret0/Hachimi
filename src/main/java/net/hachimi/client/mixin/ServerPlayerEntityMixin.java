package net.hachimi.client.mixin;

import net.hachimi.client.impl.event.ServerPlayerEntityMoveToWorldEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public class ServerPlayerEntityMixin {
   @Inject(method = "worldChanged", at = @At("HEAD"))
   private void hookMoveToWorld(ServerWorld var1, CallbackInfo var2) {
      ServerPlayerEntityMoveToWorldEvent var3 = new ServerPlayerEntityMoveToWorldEvent();
      EventBus.INSTANCE.dispatch(var3);
   }
}
