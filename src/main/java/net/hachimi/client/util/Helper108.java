package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Helper108 implements Interface30 {
   public static boolean method1946(Vec3d var0, Entity var1) {
      Vec3d var16 = var1.getEyePos();
      ShapeType var5 = ShapeType.COLLIDER;
      FluidHandling var6 = FluidHandling.NONE;
      RaycastContext var2 = new RaycastContext(var16, var0, var5, var6, var1);
      RaycastContext var8 = var2;
      ClientWorld var10 = MINECRAFTCLIENT.world;
      RaycastContext var14 = var8;
      Type var12 = var10.raycast(var14).getType();
      Type var15 = Type.MISS;
      boolean var13;
      if (var12 == var15) {
         var13 = true;
      } else {
         var13 = false;
      }

      return var13;
   }

   public static HitResult method1947(double var0, Vec3d var2, float[] var3) {
      Camera var14 = MINECRAFTCLIENT.gameRenderer.getCamera();
      float var21 = var3[1];
      float var32 = var3[0];
      Vec3d var15 = Helper109.method1425(var21, var32);
      double var36 = var15.x * var0;
      double var50 = var15.y * var0;
      double var59 = var15.z * var0;
      Vec3d var16 = var2.add(var36, var50, var59);
      Box var25 = new Box(var2, var2);
      Vec3d var39 = var15.multiply(var0);
      Box var17 = var25.stretch(var39).expand(1.0, 1.0, 1.0);
      Entity var29 = var14.getFocusedEntity();
      Vec3d var46 = var16;
      Box var55 = var17;
      double var65 = var0 * var0;
      return ProjectileUtil.raycast(var29, var2, var46, var55, var0x -> {
         boolean var5;
         if (!var0x.isSpectator()) {
            if (var0x.canHit()) {
               var5 = true;
            } else {
               var5 = false;
            }
         } else {
            var5 = false;
         }

         return var5;
      }, var65);
   }

   public static HitResult method1948(double var0) {
      Camera var13 = MINECRAFTCLIENT.gameRenderer.getCamera();
      Vec3d var14 = var13.getPos();
      float var23 = var13.getPitch();
      float var35 = var13.getYaw();
      Vec3d var15 = Helper109.method1425(var23, var35);
      Vec3d var25 = var14;
      double var39 = var15.x * var0;
      double var50 = var15.y * var0;
      double var58 = var15.z * var0;
      Vec3d var16 = var25.add(var39, var50, var58);
      Box var29 = var13.getFocusedEntity().getBoundingBox();
      Vec3d var42 = var15.multiply(var0);
      Box var17 = var29.stretch(var42).expand(1.0, 1.0, 1.0);
      Entity var33 = var13.getFocusedEntity();
      Vec3d var45 = var14;
      Vec3d var46 = var16;
      Box var54 = var17;
      double var64 = var0 * var0;
      return ProjectileUtil.raycast(var33, var45, var46, var54, var0x -> {
         boolean var5;
         if (!var0x.isSpectator()) {
            if (var0x.canHit()) {
               var5 = true;
            } else {
               var5 = false;
            }
         } else {
            var5 = false;
         }

         return var5;
      }, var64);
   }

   public static HitResult method1949(double var0, float[] var2) {
      double var9 = MINECRAFTCLIENT.player.getStandingEyeHeight();
      double var21 = MINECRAFTCLIENT.player.getX();
      double var25 = MINECRAFTCLIENT.player.getY();
      double var7 = var9;
      double var27 = var25 + var7;
      double var31 = MINECRAFTCLIENT.player.getZ();
      Vec3d var16 = new Vec3d(var21, var27, var31);
      Vec3d var23 = var16;
      return method1950(var0, var23, var2);
   }

   public static HitResult method1950(double var0, Vec3d var2, float[] var3) {
      if (!Float.isNaN(var3[0])) {
         if (Float.isNaN(var3[1])) {
            return null;
         }

         float var25 = var3[1];
         float var33 = var3[0];
         Vec3d var17 = Helper109.method1425(var25, var33);
         ClientWorld var28 = MINECRAFTCLIENT.world;
         double var38 = var17.x * var0;
         double var44 = var17.y * var0;
         double var51 = var17.z * var0;
         Vec3d var35 = var2.add(var38, var44, var51);
         ShapeType var40 = ShapeType.COLLIDER;
         FluidHandling var10 = FluidHandling.NONE;
         ClientPlayerEntity var47 = MINECRAFTCLIENT.player;
         RaycastContext var34 = new RaycastContext(var2, var35, var40, var10, var47);
         return var28.raycast(var34);
      } else {
         return null;
      }
   }

   public static EntityHitResult method1951(double var0, Vec3d var2, float[] var3) {
      return (EntityHitResult)method1947(var0, var2, var3);
   }

   public static EntityHitResult method1952(double var0) {
      return (EntityHitResult)method1948(var0);
   }
}
