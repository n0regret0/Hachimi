package net.hachimi.client.impl.manager;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.module.Phase;
import net.hachimi.client.util.Helper108;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Manager19 implements Interface30 {
   private float[] array;
   private Box box;

   public Manager19() {
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (Phase.getPhaseModule1272().isFlag764()) {
            if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var20 && this.array != null) {
               float[] var61 = this.array;
               BlockHitResult var92 = (BlockHitResult)Helper108.method1949(3.0, var61);
               Vec3d var63 = var92.getPos().subtract(0.4, 0.4, 0.4);
               Vec3d var75 = var92.getPos().add(0.4, 0.4, 0.4);
               Box var3 = new Box(var63, var75);
               this.box = var3;
               ClientWorld var39 = MINECRAFTCLIENT.world;
               BlockPos var54 = var92.getBlockPos();
               if (var39.getBlockState(var54).isAir()) {
                  return;
               }

               Box var43 = this.box;
               double var56 = var20.getX();
               double var65 = var20.getY();
               double var77 = var20.getZ();
               if (!var43.contains(var56, var65, var77)) {
                  var1.cancel();
                  ClientConnection var48 = MINECRAFTCLIENT.getNetworkHandler().getConnection();
                  int var68 = var20.getTeleportId();
                  TeleportConfirmC2SPacket var58 = new TeleportConfirmC2SPacket(var68);
                  var48.send(var58);
                  ClientConnection var51 = MINECRAFTCLIENT.getNetworkHandler().getConnection();
                  double var71 = MINECRAFTCLIENT.player.getX();
                  double var81 = MINECRAFTCLIENT.player.getY();
                  double var85 = MINECRAFTCLIENT.player.getZ();
                  float var89 = MINECRAFTCLIENT.player.getYaw();
                  float var91 = MINECRAFTCLIENT.player.getPitch();
                  Full var59 = new Full(var71, var81, var85, var89, var91, false);
                  var51.send(var59);
               }

               Object var60 = null;
               this.array = (float[])var60;
            }
         }
      }
   }

   public void setValue577(float[] var1) {
      this.array = var1;
   }
}
