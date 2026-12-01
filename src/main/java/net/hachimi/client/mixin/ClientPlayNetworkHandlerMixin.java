package net.hachimi.client.mixin;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.SendQuietPacketInterface;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnChunkDataEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnInventoryEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnPlayerPosiEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerSendChatMessEvent;
import net.hachimi.eventbus.EventBus;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin implements SendQuietPacketInterface, Interface30 {
   @Shadow
   private ClientWorld world;

   @Shadow
   public abstract ClientConnection getConnection();

   @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true)
   private void hookSendChatMessage(String var1, CallbackInfo var2) {
      ClientPlayNetworkHandlerSendChatMessEvent var3 = new ClientPlayNetworkHandlerSendChatMessEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
      }
   }

   @Inject(method = "onGameJoin", at = @At("TAIL"))
   private void hookOnGameJoin(GameJoinS2CPacket var1, CallbackInfo var2) {
      ClientPlayNetworkHandlerOnGameJoinEvent var3 = new ClientPlayNetworkHandlerOnGameJoinEvent();
      EventBus.INSTANCE.dispatch(var3);
   }

   @Inject(method = "onInventory", at = @At("TAIL"))
   private void hookOnInventory(InventoryS2CPacket var1, CallbackInfo var2) {
      ClientPlayNetworkHandlerOnInventoryEvent var3 = new ClientPlayNetworkHandlerOnInventoryEvent(var1);
      EventBus.INSTANCE.dispatch(var3);
   }

   @Inject(method = "onChunkData", at = @At("RETURN"))
   private void hookOnChunkData(ChunkDataS2CPacket var1, CallbackInfo var2) {
      if (this.world != null) {
         WorldChunk var3 = this.world.getChunkManager().getWorldChunk(var1.getChunkX(), var1.getChunkZ(), false);
         if (var3 != null) {
            EventBus.INSTANCE.dispatch(new ClientPlayNetworkHandlerOnChunkDataEvent(var3));
         }
      }
   }

   @Inject(method = "onPlayerPositionLook", at = @At("HEAD"), cancellable = true)
   private void onPlayerPositionLook(PlayerPositionLookS2CPacket var1, CallbackInfo var2) {
      ClientPlayNetworkHandlerOnPlayerPosiEvent var3 = new ClientPlayNetworkHandlerOnPlayerPosiEvent();
      EventBus.INSTANCE.dispatch(var3);
      if (var3.isCanceled()) {
         var2.cancel();
         NetworkThreadUtils.forceMainThread(var1, (ClientPlayNetworkHandler)(Object)this, MINECRAFTCLIENT);
         ClientPlayerEntity var4 = MINECRAFTCLIENT.player;
         if (var4 == null) {
            return;
         }

         Vec3d var17 = var4.getVelocity();
         boolean var18 = var1.getFlags().contains(PositionFlag.X);
         boolean var19 = var1.getFlags().contains(PositionFlag.Y);
         boolean var20 = var1.getFlags().contains(PositionFlag.Z);
         double var13;
         double var15;
         if (var18) {
            var15 = var17.getX();
            var13 = var4.getX() + var1.getX();
            var4.lastRenderX = var4.lastRenderX + var1.getX();
            var4.prevX = var4.prevX + var1.getX();
         } else {
            var15 = 0.0;
            var4.lastRenderX = var13 = var1.getX();
            var4.prevX = var13;
         }

         double var9;
         double var11;
         if (var19) {
            var11 = var17.getY();
            var9 = var4.getY() + var1.getY();
            var4.lastRenderY = var4.lastRenderY + var1.getY();
            var4.prevY = var4.prevY + var1.getY();
         } else {
            var11 = 0.0;
            var4.lastRenderY = var9 = var1.getY();
            var4.prevY = var9;
         }

         double var5;
         double var7;
         if (var20) {
            var7 = var17.getZ();
            var5 = var4.getZ() + var1.getZ();
            var4.lastRenderZ = var4.lastRenderZ + var1.getZ();
            var4.prevZ = var4.prevZ + var1.getZ();
         } else {
            var7 = 0.0;
            var4.lastRenderZ = var5 = var1.getZ();
            var4.prevZ = var5;
         }

         float var21 = var3.method137();
         float var22 = var3.method363();
         var4.setPosition(var13, var9, var5);
         var4.setVelocity(var15, var11, var7);
         this.getConnection().send(new TeleportConfirmC2SPacket(var1.getTeleportId()));
         this.getConnection()
            .send(
               new Full(var4.getX(), var4.getY(), var4.getZ(), Float.isNaN(var21) ? var4.getYaw() : var21, Float.isNaN(var22) ? var4.getPitch() : var22, false)
            );
      }
   }

   @Override
   public void sendQuietPacket(Packet<?> var1) {
      ((ClientConnectionAccessor)(Object)this.getConnection()).hookSendInternal(var1, null, true);
   }
}
