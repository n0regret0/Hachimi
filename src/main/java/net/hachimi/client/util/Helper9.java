package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Helper9 implements Interface30 {
   public static Vec3d method126(Vec3d var0, Vec3d var1, float var2) {
      double var10 = var0.x;
      double var14 = var2;
      double var23 = var1.x;
      double var35 = var0.x;
      double var16 = MathHelper.lerp(var14, var23, var35);
      double var12 = var10 - var16;
      double var19 = var0.y;
      double var26 = var2;
      double var38 = var1.y;
      double var45 = var0.y;
      double var28 = MathHelper.lerp(var26, var38, var45);
      double var21 = var19 - var28;
      double var31 = var0.z;
      double var41 = var2;
      double var48 = var1.z;
      double var50 = var0.z;
      double var43 = MathHelper.lerp(var41, var48, var50);
      double var33 = var31 - var43;
      return new Vec3d(var12, var21, var33);
   }

   public static Vec3d method127(Entity var0, float var1) {
      double var9 = var0.getX();
      double var13 = var1;
      double var22 = var0.lastRenderX;
      double var34 = var0.getX();
      double var15 = MathHelper.lerp(var13, var22, var34);
      double var11 = var9 - var15;
      double var18 = var0.getY();
      double var25 = var1;
      double var37 = var0.lastRenderY;
      double var44 = var0.getY();
      double var27 = MathHelper.lerp(var25, var37, var44);
      double var20 = var18 - var27;
      double var30 = var0.getZ();
      double var40 = var1;
      double var47 = var0.lastRenderZ;
      double var49 = var0.getZ();
      double var42 = MathHelper.lerp(var40, var47, var49);
      double var32 = var30 - var42;
      return new Vec3d(var11, var20, var32);
   }

   public static Vec3d method128(Entity var0, float var1) {
      double var8 = var0.prevX;
      double var12 = var0.getX();
      double var23 = var0.prevX;
      double var14 = var12 - var23;
      double var26 = var1;
      double var16 = var14 * var26;
      double var10 = var8 + var16;
      double var19 = var0.prevY;
      double var29 = var0.getY();
      double var40 = var0.prevY;
      double var31 = var29 - var40;
      double var43 = var1;
      double var33 = var31 * var43;
      double var21 = var19 + var33;
      double var36 = var0.prevZ;
      double var46 = var0.getZ();
      double var52 = var0.prevZ;
      double var48 = var46 - var52;
      double var55 = var1;
      double var50 = var48 * var55;
      double var38 = var36 + var50;
      return new Vec3d(var10, var21, var38);
   }

   public static float method129(float var0, float var1, float var2) {
      float var8 = (var1 - var0) * var2;
      return var0 + var8;
   }

   public static double method130(double var0, double var2, double var4) {
      double var16 = (var2 - var0) * var4;
      return var0 + var16;
   }

   public static double method131(double var0, double var2, double var4) {
      return method130(var0, var2, var4);
   }

   public static Box method132(Box var0, Box var1) {
      double var25;
      if (MINECRAFTCLIENT.isPaused()) {
         var25 = 1.0;
      } else {
         var25 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
      }

      double var18 = var25;
      double var27 = var0.minX;
      double var31 = var1.minX;
      double var6 = var18;
      double var29 = method130(var27, var31, var6);
      double var34 = var0.minY;
      double var39 = var1.minY;
      double var8 = var18;
      double var36 = method130(var34, var39, var8);
      double var42 = var0.minZ;
      double var47 = var1.minZ;
      double var10 = var18;
      double var44 = method130(var42, var47, var10);
      double var50 = var0.maxX;
      double var55 = var1.maxX;
      double var12 = var18;
      double var52 = method130(var50, var55, var12);
      double var58 = var0.maxY;
      double var63 = var1.maxY;
      double var14 = var18;
      double var60 = method130(var58, var63, var14);
      double var66 = var0.maxZ;
      double var71 = var1.maxZ;
      double var16 = var18;
      double var68 = method130(var66, var71, var16);
      return new Box(var29, var36, var44, var52, var60, var68);
   }

   public static Box method133(Entity var0) {
      Box var6 = var0.getBoundingBox();
      Box var10 = var0.getBoundingBox();
      double var14 = var0.prevX;
      double var19 = var0.getX();
      double var16 = var14 - var19;
      double var22 = var0.prevY;
      double var26 = var0.getY();
      double var24 = var22 - var26;
      double var29 = var0.prevZ;
      double var33 = var0.getZ();
      double var31 = var29 - var33;
      Box var12 = var10.offset(var16, var24, var31);
      Box var18 = var6;
      return method132(var12, var18);
   }
}
