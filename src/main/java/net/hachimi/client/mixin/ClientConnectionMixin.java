package net.hachimi.client.mixin;

import io.netty.channel.ChannelHandlerContext;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionExceptionCaughtEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediately2Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.PacketCallbacks;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public class ClientConnectionMixin {
   @Shadow
   @Nullable
   private volatile PacketListener packetListener;
   @Shadow
   @Final
   private static Logger LOGGER;

   @Inject(method = "exceptionCaught", at = @At("HEAD"), cancellable = true)
   private void hookExceptionCaught(ChannelHandlerContext var1, Throwable var2, CallbackInfo var3) {
      ClientConnectionExceptionCaughtEvent var4 = new ClientConnectionExceptionCaughtEvent();
      EventBus.INSTANCE.dispatch(var4);
      if (var4.isCanceled()) {
         LOGGER.error("Exception caught on network thread:", var2);
         var3.cancel();
      }
   }

   @Inject(method = "sendImmediately", at = @At("HEAD"), cancellable = true)
   private void hookSendImmediately(Packet<?> var1, @Nullable PacketCallbacks var2, boolean var3, CallbackInfo var4) {
      ClientConnectionSendImmediatelyEvent var5 = new ClientConnectionSendImmediatelyEvent(var1);
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
      }
   }

   @Inject(method = "sendImmediately", at = @At("TAIL"), cancellable = true)
   private void hookSendImmediately$2(Packet<?> var1, @Nullable PacketCallbacks var2, boolean var3, CallbackInfo var4) {
      ClientConnectionSendImmediately2Event var5 = new ClientConnectionSendImmediately2Event(var1);
      EventBus.INSTANCE.dispatch(var5);
      if (var5.isCanceled()) {
         var4.cancel();
      }
   }

   @Inject(method = "channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/packet/Packet;)V", at = @At("HEAD"), cancellable = true)
   private void hookChannelRead0(ChannelHandlerContext var1, Packet<?> var2, CallbackInfo var3) {
      PacketListener var4 = this.packetListener;
      if (var2 != null && var4 != null && var4.accepts(var2)) {
         ClientConnectionChannelRead0Event var5 = new ClientConnectionChannelRead0Event(this.packetListener, var2);
         EventBus.INSTANCE.dispatch(var5);
         if (var5.isCanceled()) {
            var3.cancel();
         }
      }
   }

   @Inject(method = "disconnect", at = @At("HEAD"))
   private void hookDisconnect(Text var1, CallbackInfo var2) {
      ClientConnectionDisconnectEvent var3 = new ClientConnectionDisconnectEvent();
      EventBus.INSTANCE.dispatch(var3);
   }
}
