package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper144;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class PenisBuilder extends Toggle {
   Config<ScreenHotbarEnum> config1;
   Config<Boolean> config2;

   public PenisBuilder() {
      super("PenisBuilder", "Build a pillar in an instant", COMBATMISCEnum.MISC);
      ScreenHotbarEnum var32 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var37 = ScreenHotbarEnum.values();
      EnumConfig var18 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var32, var37);
      Config var13 = this.register(var18);
      this.config1 = var13;
      Boolean var36 = true;
      BooleanConfig var19 = new BooleanConfig("Rotate", "Rotate before placing", var36);
      Config var15 = this.register(var19);
      this.config2 = var15;
   }

   @Override
   protected void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         Item var2 = Items.OBSIDIAN;
         ScreenHotbarEnum var104 = this.config1.getValue();
         Helper112 var16 = new Helper112(var2, var104);
         Helper112 var8 = var16.getHelper1121968();
         if (var8.isFlag84()) {
            int var9 = Managers.manager6.method77();
            if (this.config2.getValue()) {
               Helper110.method755(MINECRAFTCLIENT.player.getYaw(), 90.0F);
            }

            Helper112 var30 = var8;
            int var69 = var9;
            var30.setValue83(var69);
            int var10 = 0;

            do {
               double var34 = MINECRAFTCLIENT.player.getX();
               double var87 = MINECRAFTCLIENT.player.getY() + 0.41999998688698;
               double var111 = MINECRAFTCLIENT.player.getZ();
               PositionAndOnGround var11 = method1324(var34, var87, var111);
               SingleplayerManager var37 = Managers.singleplayerManager;
               PositionAndOnGround var70 = var11;
               var37.setValue612(var70);
               double var40 = MINECRAFTCLIENT.player.getX();
               double var93 = MINECRAFTCLIENT.player.getY() + 0.7531999805212;
               double var117 = MINECRAFTCLIENT.player.getZ();
               PositionAndOnGround var125 = method1324(var40, var93, var117);
               SingleplayerManager var43 = Managers.singleplayerManager;
               PositionAndOnGround var71 = var125;
               var43.setValue612(var71);
               double var46 = MINECRAFTCLIENT.player.getX();
               double var99 = MINECRAFTCLIENT.player.getY() + 1.0;
               double var123 = MINECRAFTCLIENT.player.getZ();
               PositionAndOnGround var126 = method1324(var46, var99, var123);
               SingleplayerManager var49 = Managers.singleplayerManager;
               PositionAndOnGround var72 = var126;
               var49.setValue612(var72);
               Vec3d var12 = MINECRAFTCLIENT.player.getPos().add(0.0, 1.0, 0.0);
               ClientPlayerEntity var55 = MINECRAFTCLIENT.player;
               Vec3d var75 = var12;
               var55.setPosition(var75);
               BlockPos var13 = MINECRAFTCLIENT.player.getBlockPos().down();
               Hand var60 = Hand.MAIN_HAND;
               Vec3d var77 = var13.toBottomCenterPos();
               Direction var101 = Direction.UP;
               BlockPos var108 = var13.down();
               BlockHitResult var78 = method1088(var77, var101, var108);
               PlayerInteractBlockC2SPacket var14 = method1323(var60, var78);
               ClientPlayNetworkHandler var63 = MINECRAFTCLIENT.getNetworkHandler();
               PlayerInteractBlockC2SPacket var79 = var14;
               var63.sendPacket(var79);
               NormalPacketEnum6 var64 = Helper144.normalPacketEnum61;
               Hand var80 = Hand.MAIN_HAND;
               var64.swing(var80);
            } while (++var10 < 5);

            Helper112 var66 = var8;
            int var82 = var9;
            var66.setValue199(var82);
            Helper110.execute52();
         }
      }

      this.execute53();
   }

   private static BlockHitResult method1088(Vec3d var0, Direction var1, BlockPos var2) {
      return new BlockHitResult(var0, var1, var2, false);
   }

   private static PlayerInteractBlockC2SPacket method1323(Hand var0, BlockHitResult var1) {
      return new PlayerInteractBlockC2SPacket(var0, var1, 0);
   }

   private static PositionAndOnGround method1324(double var0, double var2, double var4) {
      return new PositionAndOnGround(var0, var2, var4, true);
   }
}
