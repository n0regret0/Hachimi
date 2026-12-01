package net.hachimi.client.mixin;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import net.hachimi.client.impl.event.ClientConnectionExceptionCaughtEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.network.handler.DecoderHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DecoderHandler.class)
public class DecoderHandlerMixin {
   @Inject(
      method = "decode",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/network/NetworkPhase;getId()Ljava/lang/String;", shift = Shift.AFTER),
      cancellable = true
   )
   private void hookDecode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3, CallbackInfo var4) {
      ClientConnectionExceptionCaughtEvent var5 = new ClientConnectionExceptionCaughtEvent();
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
      }
   }
}
