package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Helper109 implements Interface30 {
   public static float[] method1953(Vec3d var0, Vec3d var1) {
      Vec3d var8 = var1.subtract(var0);
      double var13 = var8.z;
      double var34 = var8.x;
      float var9 = (float)(Math.toDegrees(Math.atan2(var13, var34)) - 90.0);
      double var23 = var8.y;
      double var39 = var8.x;
      double var48 = var8.z;
      double var41 = Math.hypot(var39, var48);
      float var10 = (float)Math.toDegrees(-Math.atan2(var23, var41));
      float[] var33 = new float[2];
      float var45 = MathHelper.wrapDegrees(var9);
      var33[0] = var45;
      float var47 = MathHelper.clamp(var10, -90.0F, 90.0F);
      var33[1] = var47;
      return var33;
   }

   public static float[] method1954(Vec3d var0, Vec3d var1) {
      Vec3d var8 = var1.subtract(var0);
      double var18 = var8.z;
      double var60 = var8.x;
      float var9 = (float)(Math.toDegrees(Math.atan2(var18, var60)) - 90.0);
      double var28 = var8.y;
      double var65 = var8.x;
      double var81 = var8.z;
      double var67 = Math.hypot(var65, var81);
      float var10 = (float)Math.toDegrees(-Math.atan2(var28, var67));
      MinecraftClient var11 = MinecraftClient.getInstance();
      if (var11.player == null) {
         float[] var53 = new float[2];
         float var78 = MathHelper.wrapDegrees(var9);
         var53[0] = var78;
         float var80 = MathHelper.clamp(var10, -90.0F, 90.0F);
         var53[1] = var80;
         return var53;
      } else {
         float var12 = var11.player.getYaw();
         float var13 = var11.player.getPitch();
         float var46 = var12;
         float var54 = var9;
         float var69 = var12;
         float var56 = MathHelper.wrapDegrees(var54 - var69);
         float var14 = var46 + var56;
         float var48 = var13;
         float var57 = var10;
         float var70 = var13;
         float var59 = MathHelper.wrapDegrees(var57 - var70);
         float var15 = var48 + var59;
         float[] var51 = new float[2];
         float var5 = var14;
         var51[0] = var5;
         float var76 = MathHelper.clamp(var15, -90.0F, 90.0F);
         var51[1] = var76;
         return var51;
      }
   }

   public static float[] method1955(float[] var0, float[] var1, float var2) {
      float var20 = MathHelper.clamp(var2 / 100.0F, 0.1F, 0.9F);
      float var9 = (1.0F - var20) * 10.0F;
      float[] var10 = new float[2];
      float[] var15 = var10;
      float var27 = var1[0];
      float var37 = var1[0];
      float var53 = var0[0];
      double var40 = -method1957(var37, var53);
      double var60 = var9;
      float var44 = (float)(var40 / var60);
      float var28 = var27 + var44;
      var15[0] = var28;
      float[] var16 = var10;
      float var30 = var1[1];
      float var47 = var1[1];
      float var56 = var0[1];
      float var48 = var47 - var56;
      float var57 = var9;
      float var49 = var48 / var57;
      float var31 = var30 + var49;
      var16[1] = var31;
      float[] var17 = var10;
      float var34 = MathHelper.clamp(var10[1], -90.0F, 90.0F);
      var17[1] = var34;
      return var10;
   }

   public static Vec3d method1425(float var0, float var1) {
      float var9 = var1 * 0.017453292F;
      float var10 = var0 * 0.017453292F;
      float var11 = MathHelper.cos(var10);
      float var12 = MathHelper.sin(var10);
      float var13 = MathHelper.cos(var9);
      float var14 = MathHelper.sin(var9);
      float var4 = var12;
      float var5 = var13;
      double var29 = var4 * var5;
      double var31 = var14;
      float var7 = var11;
      float var8 = var13;
      double var34 = var7 * var8;
      return new Vec3d(var29, var31, var34);
   }

   public static float method1956(float var0, float var1, float var2, float var3) {
      float var7 = MathHelper.wrapDegrees(var2 - var0);
      float var8 = var3 - var1;
      float var13 = var7;
      float var22 = var7;
      float var14 = var13 * var22;
      float var23 = var8;
      float var6 = var8;
      float var24 = var23 * var6;
      return (float)Math.sqrt(var14 + var24);
   }

   public static double method1957(float var0, float var1) {
      return ((var0 - var1) % 360.0 + 540.0) % 360.0 - 180.0;
   }

   public static double method1958(float var0, float var1) {
      return ((var0 - var1) % 180.0 + 270.0) % 180.0 - 90.0;
   }
}
