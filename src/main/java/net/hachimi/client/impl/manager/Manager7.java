package net.hachimi.client.impl.manager;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper39;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Manager7 implements Interface30 {
   private double doubleVal;
   private double doubleVal1;
   private double doubleVal2;
   private BlockPos blockPos;
   private boolean flag;
   private boolean flag3;
   private boolean flag4;

   public Manager7() {
      EventBus.INSTANCE.subscribe(this);
   }

   public void setValue362(Vec3d var1) {
      double var6 = var1.getX();
      double var8 = var1.getY();
      double var10 = var1.getZ();
      this.method381(var6, var8, var10);
   }

   public void method646(double var1, double var3, double var5, float var7, float var8) {
      this.method640(var1, var3, var5);
      SingleplayerManager var21 = Managers.singleplayerManager;
      boolean var27 = this.isFlag87();
      Full var22 = new Full(var1, var3, var5, var7, var8, var27);
      var21.setValue612(var22);
   }

   public void method381(double var1, double var3, double var5) {
      this.method640(var1, var3, var5);
      SingleplayerManager var17 = Managers.singleplayerManager;
      boolean var23 = this.isFlag87();
      PositionAndOnGround var18 = new PositionAndOnGround(var1, var3, var5, var23);
      var17.setValue612(var18);
   }

   public void method640(double var1, double var3, double var5) {
      if (MINECRAFTCLIENT.player.isRiding()) {
         MINECRAFTCLIENT.player.getVehicle().setPosition(var1, var3, var5);
      } else {
         MINECRAFTCLIENT.player.setPosition(var1, var3, var5);
      }
   }

   public void method642(double var1, double var3) {
      double var11 = this.doubleVal1;
      this.method381(var1, var11, var3);
   }

   public void setValue359(double var1) {
      double var8 = this.doubleVal;
      double var10 = this.doubleVal2;
      this.method381(var8, var1, var10);
   }

   public Vec3d getVec3d349() {
      double var5 = this.method138();
      double var7 = this.method139();
      double var9 = this.method140();
      return new Vec3d(var5, var7, var9);
   }

   public Vec3d getVec3d374() {
      Vec3d var7 = this.getVec3d349();
      double var11 = MINECRAFTCLIENT.player.getStandingEyeHeight();
      return var7.add(0.0, var11, 0.0);
   }

   public final Vec3d method647(float var1) {
      double var13 = var1;
      double var31 = MINECRAFTCLIENT.player.prevX;
      double var48 = this.method138();
      double var7 = MathHelper.lerp(var13, var31, var48);
      double var18 = var1;
      double var35 = MINECRAFTCLIENT.player.prevY;
      double var51 = this.method139();
      double var20 = MathHelper.lerp(var18, var35, var51);
      double var40 = MINECRAFTCLIENT.player.getStandingEyeHeight();
      double var9 = var20 + var40;
      double var25 = var1;
      double var44 = MINECRAFTCLIENT.player.prevZ;
      double var54 = this.method140();
      double var11 = MathHelper.lerp(var25, var44, var54);
      double var46 = var7;
      double var56 = var9;
      double var5 = var11;
      return new Vec3d(var46, var56, var5);
   }

   public double method648(Entity var1) {
      double var8 = this.method138();
      double var30 = var1.getX();
      float var5 = (float)(var8 - var30);
      double var14 = this.method139();
      double var33 = var1.getY();
      float var6 = (float)(var14 - var33);
      double var20 = this.method140();
      double var36 = var1.getZ();
      float var7 = (float)(var20 - var36);
      double var26 = var5;
      double var39 = var6;
      double var41 = var7;
      return MathHelper.squaredMagnitude(var26, var39, var41);
   }

   public double method649(Entity var1) {
      Vec3d var6 = this.method647(1.0F);
      double var12 = var6.getX();
      double var34 = var1.getX();
      float var7 = (float)(var12 - var34);
      double var18 = var6.getY();
      double var37 = var1.getY();
      float var8 = (float)(var18 - var37);
      double var24 = var6.getZ();
      double var40 = var1.getZ();
      float var9 = (float)(var24 - var40);
      double var30 = var7;
      double var43 = var8;
      double var45 = var9;
      return MathHelper.squaredMagnitude(var30, var43, var45);
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (var1.getPacket417() instanceof PlayerMoveC2SPacket var7) {
            boolean var38 = var7.isOnGround();
            this.flag4 = var38;
            if (var7.changesPosition()) {
               PlayerMoveC2SPacket var39 = var7;
               double var59 = this.doubleVal;
               double var40 = var39.getX(var59);
               this.doubleVal = var40;
               PlayerMoveC2SPacket var42 = var7;
               double var62 = this.doubleVal1;
               double var43 = var42.getY(var62);
               this.doubleVal1 = var43;
               PlayerMoveC2SPacket var45 = var7;
               double var65 = this.doubleVal2;
               double var46 = var45.getZ(var65);
               this.doubleVal2 = var46;
               double var49 = this.doubleVal;
               double var67 = this.doubleVal1;
               double var69 = this.doubleVal2;
               BlockPos var51 = BlockPos.ofFloored(var49, var67, var69);
               this.blockPos = var51;
            }
         } else if (var1.getPacket417() instanceof ClientCommandC2SPacket var8) {
            int[] var32 = Helper39.ARRAY;
            int var54 = var8.getMode().ordinal();
            switch (var32[var54]) {
               case 1:
                  this.flag3 = true;
                  break;
               case 2:
                  this.flag3 = false;
                  break;
               case 3:
                  this.flag = true;
                  break;
               case 4:
                  this.flag = false;
            }
         }
      }
   }

   public double method138() {
      return this.doubleVal;
   }

   public double method139() {
      return this.doubleVal1;
   }

   public double method140() {
      return this.doubleVal2;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public boolean isFlag84() {
      return this.flag;
   }

   public boolean isFlag86() {
      return this.flag3;
   }

   public boolean isFlag87() {
      return this.flag4;
   }
}
