package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.SetPositionVanillaEnum;
import net.hachimi.client.mixin.ClientPlayerEntityAccessor;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.Vec3d;

public class Helper60 implements Interface30 {
   public static void method1444(Vec3d var0, SetPositionVanillaEnum var1) {
      switch (var1) {
         case SetPosition:
            ClientPlayNetworkHandler var21 = MINECRAFTCLIENT.player.networkHandler;
            double var57 = var0.getX();
            double var59 = var0.getY();
            double var61 = var0.getZ();
            PositionAndOnGround var44 = new PositionAndOnGround(var57, var59, var61, true);
            var21.sendPacket(var44);
            MINECRAFTCLIENT.player.setPosition(var0);
            ClientPlayerEntityAccessor var63 = (ClientPlayerEntityAccessor)(Object)MINECRAFTCLIENT.player;
            ClientPlayerEntityAccessor var27 = var63;
            double var47 = var0.getX();
            var27.setLastX(var47);
            ClientPlayerEntityAccessor var28 = var63;
            double var50 = var0.getY();
            var28.setLastBaseY(var50);
            ClientPlayerEntityAccessor var29 = var63;
            double var53 = var0.getZ();
            var29.setLastZ(var53);
            break;
         case Vanilla:
            setValue362(var0);
            MINECRAFTCLIENT.player.setPosition(var0);
            ClientPlayerEntityAccessor var8 = (ClientPlayerEntityAccessor)(Object)MINECRAFTCLIENT.player;
            ClientPlayerEntityAccessor var16 = var8;
            double var36 = var0.getX();
            var16.setLastX(var36);
            ClientPlayerEntityAccessor var17 = var8;
            double var39 = var0.getY();
            var17.setLastBaseY(var39);
            ClientPlayerEntityAccessor var18 = var8;
            double var42 = var0.getZ();
            var18.setLastZ(var42);
            break;
         case Path:
            Helper61.method1447(MINECRAFTCLIENT.player.getPos(), var0).forEach(Helper60::setValue1445);
      }
   }

   public static void setValue362(Vec3d var0) {
      int var9 = (int)Math.ceil(MINECRAFTCLIENT.player.getPos().distanceTo(var0) / 10.0) - 1;
      int var10 = 0;

      while (true) {
         int var22 = var10;
         int var28 = var9;
         if (var22 >= var28) {
            ClientPlayNetworkHandler var24 = MINECRAFTCLIENT.getNetworkHandler();
            double var31 = var0.x;
            double var34 = var0.y;
            double var36 = var0.z;
            PositionAndOnGround var29 = new PositionAndOnGround(var31, var34, var36, true);
            var24.sendPacket(var29);
            return;
         }

         ClientPlayNetworkHandler var26 = MINECRAFTCLIENT.getNetworkHandler();
         OnGroundOnly var30 = new OnGroundOnly(true);
         var26.sendPacket(var30);
         var10++;
      }
   }

   static void setValue1445(Vec3d var0) {
      ClientPlayNetworkHandler var9 = MINECRAFTCLIENT.player.networkHandler;
      double var28 = var0.getX();
      double var30 = var0.getY();
      double var32 = var0.getZ();
      PositionAndOnGround var2 = new PositionAndOnGround(var28, var30, var32, true);
      var9.sendPacket(var2);
      MINECRAFTCLIENT.player.setPosition(var0);
      ClientPlayerEntityAccessor var7 = (ClientPlayerEntityAccessor)(Object)MINECRAFTCLIENT.player;
      ClientPlayerEntityAccessor var15 = var7;
      double var20 = var0.getX();
      var15.setLastX(var20);
      ClientPlayerEntityAccessor var16 = var7;
      double var23 = var0.getY();
      var16.setLastBaseY(var23);
      ClientPlayerEntityAccessor var17 = var7;
      double var26 = var0.getZ();
      var17.setLastZ(var26);
   }
}
