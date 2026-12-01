package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.init.Managers;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Helper86 implements Interface30 {
   public static final Interface31 INTERFACE31;
   public static boolean flag = false;
   public static BlockPos blockPos;
   public static BlockState blockState = Blocks.AIR.getDefaultState();

   public static void method1854(BlockPos var0, boolean var1, boolean var2) {
      Box var3 = new Box(var0);
      method1855(var3, var1, var2);
   }

   public static void method1855(Box var0, boolean var1, boolean var2) {
      ClientWorld var10 = MINECRAFTCLIENT.world;
      Class<EndCrystalEntity> var4 = EndCrystalEntity.class;
      Box var20 = var0.expand(0.5);
      Iterator var8 = var10.getEntitiesByClass(var4, var20, Entity::isAlive).iterator();

      while (var8.hasNext()) {
         method1856((EndCrystalEntity)var8.next(), var1, var2);
      }
   }

   public static void method1856(Entity var0, boolean var1, boolean var2) {
      AntiCheat var6 = AntiCheat.getAntiCheatModule756();
      Interface31 var7 = INTERFACE31;
      Long var14 = 0L;
      if (var7.method1912(var14)) {
         if (var2) {
            if (!MINECRAFTCLIENT.player.isUsingItem()) {
               Entity var16 = var0;
               boolean var17 = var1;
               method1857(var16, var17);
            }
         } else {
            Entity var13 = var0;
            boolean var15 = var1;
            method1857(var13, var15);
         }
      }
   }

   public static void method1857(Entity var0, boolean var1) {
      if (var0 != null) {
         Box var9 = var0.getBoundingBox();
         Vec3d var10 = MINECRAFTCLIENT.player.getEyePos();
         double var52 = var10.x;
         double var65 = var9.minX;
         double var72 = var9.maxX;
         double var54 = method130(var52, var65, var72);
         double var68 = var10.y;
         double var75 = var9.minY;
         double var82 = var9.maxY;
         double var70 = method130(var68, var75, var82);
         double var78 = var10.z;
         double var85 = var9.minZ;
         double var87 = var9.maxZ;
         double var80 = method130(var78, var85, var87);
         Vec3d var21 = new Vec3d(var54, var70, var80);
         Vec3d var11 = var21;
         AntiCheat var12 = AntiCheat.getAntiCheatModule756();
         float var24;
         if (var12 != null) {
            var24 = var12.method76();
         } else {
            var24 = 6.0F;
         }

         float var13 = var24;
         Vec3d var25 = var10;
         Vec3d var47 = var11;
         double var26 = var25.distanceTo(var47);
         double var57 = var13;
         if (!(var26 > var57)) {
            boolean var34;
            label37: {
               INTERFACE31.execute1919();
               if (var1) {
                  if (var12 == null) {
                     var34 = false;
                     break label37;
                  }

                  if (var12.isFlag771()) {
                     var34 = true;
                     break label37;
                  }
               }

               var34 = false;
            }

            boolean var14 = var34;
            if (var14) {
               float[] var15 = Helper110.method1962(var11);
               Manager8 var38 = Managers.manager8;
               float var49 = var15[0];
               float var61 = var15[1];
               var38.method683(var49, var61);
            }

            SingleplayerManager var39 = Managers.singleplayerManager;
            boolean var64 = MINECRAFTCLIENT.player.isSneaking();
            PlayerInteractEntityC2SPacket var51 = PlayerInteractEntityC2SPacket.attack(var0, var64);
            var39.setValue612(var51);
            MINECRAFTCLIENT.player.resetLastAttackedTicks();
            setValue759(Hand.MAIN_HAND);
            if (var14) {
               Managers.manager8.execute51();
            }
         }
      }
   }

   public static List<PlayerEntity> method1858(double var0) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = var2;

      for (Entity var5 : MINECRAFTCLIENT.world.getEntities()) {
         if (var5 instanceof PlayerEntity var6 && method1859(var6, var0)) {
            ArrayList var22 = var3;
            PlayerEntity var27 = var6;
            boolean var23 = var22.add(var27);
         }
      }

      return var3;
   }

   public static PlayerEntity method751(double var0) {
      PlayerEntity var6 = null;

      for (PlayerEntity var8 : method1858(var0)) {
         if (var6 != null) {
            ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
            PlayerEntity var3 = var8;
            double var21 = var20.squaredDistanceTo(var3);
            ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
            PlayerEntity var5 = var6;
            double var27 = var26.squaredDistanceTo(var5);
            if (var21 < var27) {
               PlayerEntity var24 = var8;
               var6 = var24;
            }
         } else {
            PlayerEntity var29 = var8;
            var6 = var29;
         }
      }

      return var6;
   }

   public static boolean method1859(Entity var0, double var1) {
      if (!method576(var0)) {
         return false;
      }

      boolean var15;
      if (MINECRAFTCLIENT.player.distanceTo(var0) <= var1) {
         var15 = true;
      } else {
         var15 = false;
      }

      return var15;
   }

   public static boolean method576(Entity var0) {
      if (var0 != null && var0.isAlive()) {
         ClientPlayerEntity var16 = MINECRAFTCLIENT.player;
         if (var0 == var16) {
            return false;
         } else if (var0 instanceof PlayerEntity var3) {
            MsgManager var12 = Managers.msgManager;
            Text var18 = var3.getName();
            return !var12.method567(var18);
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean method1860(Entity var0, double var1) {
      boolean var7;
      if (!method1859(var0, var1)) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   public static boolean method936(Entity var0) {
      boolean var3;
      if (!method576(var0)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static void setValue759(Hand var0) {
      SingleplayerManager var1 = Managers.singleplayerManager;
      HandSwingC2SPacket var2 = new HandSwingC2SPacket(var0);
      var1.setValue612(var2);
   }

   private static double method130(double var0, double var2, double var4) {
      double var14 = Math.min(var4, var0);
      return Math.max(var2, var14);
   }

   static {
      Helper98 var0 = new Helper98();
      INTERFACE31 = var0;
   }
}
