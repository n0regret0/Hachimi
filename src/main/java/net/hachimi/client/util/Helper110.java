package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.DisableLimitEnum;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.init.Managers;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Helper110 implements Interface30 {
   private static float floatVal;
   private static float floatVal1;
   private static float floatVal2;
   private static float floatVal3;
   private static float floatVal4;
   private static float floatVal5;
   public static int intVal;

   public static void method682(float var0, float var1) {
      if (MINECRAFTCLIENT.player != null) {
         intVal = MINECRAFTCLIENT.player.age;
      }

      floatVal3 = floatVal2;
      floatVal1 = floatVal;
      floatVal5 = floatVal4;
      float var3 = floatVal5;
      floatVal4 = method1959(var0, var3);
      floatVal2 = var0;
      floatVal = var1;
   }

   private static float method1959(float var0, float var1) {
      if (MINECRAFTCLIENT.player == null) {
         return var0;
      }

      float var7 = var1;
      double var18 = MINECRAFTCLIENT.player.getX();
      double var97 = MINECRAFTCLIENT.player.prevX;
      double var8 = var18 - var97;
      double var24 = MINECRAFTCLIENT.player.getZ();
      double var101 = MINECRAFTCLIENT.player.prevZ;
      double var10 = var24 - var101;
      double var28 = var8;
      double var103 = var8;
      double var30 = var28 * var103;
      double var105 = var10;
      double var5 = var10;
      double var107 = var105 * var5;
      if (var30 + var107 > 0.002500000176951289) {
         double var35 = var10;
         double var111 = var8;
         float var12 = (float)MathHelper.atan2(var35, var111) * 57.295776F - 90.0F;
         float var43 = MathHelper.wrapDegrees(var0);
         float var79 = var12;
         float var13 = MathHelper.abs(var43 - var79);
         float var80 = var13;
         if (95.0F < var80 && var13 < 265.0F) {
            var7 = var12 - 180.0F;
         } else {
            var7 = var12;
         }
      }

      if (MINECRAFTCLIENT.player.handSwingProgress > 0.0F) {
         var7 = var0;
      }

      float var87 = MathHelper.wrapDegrees(var7 - var1) * 0.3F;
      float var88 = var1 + var87;
      float var118 = MathHelper.wrapDegrees(var0 - var88);
      if (var118 < -75.0F) {
         var118 = -75.0F;
      } else if (var118 >= 75.0F) {
         var118 = 75.0F;
      }

      float var90 = var118;
      float var117 = var0 - var90;
      float var67 = var118;
      float var91 = var118;
      if (var67 * var91 > 2500.0F) {
         float var70 = var117;
         float var94 = var118 * 0.2F;
         var117 = var70 + var94;
      }

      return var117;
   }

   public static float method129(float var0, float var1, float var2) {
      float var8 = (var1 - var0) * var2;
      return var0 + var8;
   }

   public static float method222(float var0) {
      float var1 = floatVal5;
      float var2 = floatVal4;
      return method129(var1, var2, var0);
   }

   public static float method225(float var0) {
      float var1 = floatVal3;
      float var2 = floatVal2;
      return method129(var1, var2, var0);
   }

   public static float method1960(float var0) {
      float var1 = floatVal1;
      float var2 = floatVal;
      return method129(var1, var2, var0);
   }

   public static float method137() {
      return floatVal;
   }

   public static float method363() {
      return floatVal2;
   }

   public static float method366() {
      return floatVal4;
   }

   public static float method429() {
      return floatVal1;
   }

   public static float method687() {
      return floatVal3;
   }

   public static float method856() {
      return floatVal5;
   }

   public static void method683(float var0, float var1) {
      method755(var0, var1);
   }

   public static void execute51() {
      execute52();
   }

   public static void method1572(BlockPos var0, Direction var1) {
      method1961(var0, var1);
   }

   public static void method755(float var0, float var1) {
      Managers.manager8.method683(var0, var1);
   }

   public static void setValue362(Vec3d var0) {
      float[] var4 = method1962(var0);
      float var7 = var4[0];
      float var9 = var4[1];
      method755(var7, var9);
   }

   public static void setValue1445(Vec3d var0) {
      setValue362(var0);
   }

   public static void method1961(BlockPos var0, Direction var1) {
      setValue362(Helper144.method2183(var0, var1));
   }

   public static void execute52() {
      AntiCheat var2 = AntiCheat.getAntiCheatModule756();
      if (var2 != null) {
         DisableLimitEnum var5 = var2.getDisableLimitEnum774();
         DisableLimitEnum var1 = DisableLimitEnum.Force;
         if (var5 == var1) {
            Managers.manager8.execute51();
         }
      }
   }

   public static float[] method1953(Vec3d var0, Vec3d var1) {
      double var20 = var1.x;
      double var72 = var0.x;
      double var8 = var20 - var72;
      double var25 = var1.y;
      double var75 = var0.y;
      double var10 = var25 - var75;
      double var30 = var1.z;
      double var78 = var0.z;
      double var12 = var30 - var78;
      double var34 = var8;
      double var80 = var8;
      double var36 = var34 * var80;
      double var82 = var12;
      double var6 = var12;
      double var84 = var82 * var6;
      double var14 = Math.sqrt(var36 + var84);
      double var42 = var12;
      double var86 = var8;
      float var16 = (float)Math.toDegrees(Math.atan2(var42, var86)) - 90.0F;
      double var50 = var10;
      double var88 = var14;
      float var17 = (float)(-Math.toDegrees(Math.atan2(var50, var88)));
      float var61;
      if (MINECRAFTCLIENT.player != null) {
         var61 = MINECRAFTCLIENT.player.getYaw();
      } else {
         var61 = 0.0F;
      }

      float var18 = var61;
      float var62 = var16;
      float var70 = var18;
      float var64 = MathHelper.wrapDegrees(var62 - var70);
      float var71 = var18;
      float var19 = var64 + var71;
      float[] var67 = new float[2];
      float var5 = var19;
      var67[0] = var5;
      float var93 = MathHelper.wrapDegrees(var17);
      var67[1] = var93;
      return var67;
   }

   public static float[] method1962(Vec3d var0) {
      return method1953(MINECRAFTCLIENT.player.getEyePos(), var0);
   }

   public static float[] method1954(Vec3d var0, Vec3d var1) {
      return method1953(var0, var1);
   }

   public static float method1427(Vec3d var0) {
      Vec3d var4 = MINECRAFTCLIENT.player.getEyePos();
      double var12 = var0.x;
      double var30 = var4.x;
      double var5 = var12 - var30;
      double var17 = var0.z;
      double var33 = var4.z;
      double var21 = var17 - var33;
      double var35 = var5;
      return MathHelper.wrapDegrees((float)Math.toDegrees(Math.atan2(var21, var35)) - 90.0F);
   }

   public static float method1963(Vec3d var0) {
      Vec3d var5 = MINECRAFTCLIENT.player.getEyePos();
      double var17 = var0.x;
      double var49 = var5.x;
      double var6 = var17 - var49;
      double var22 = var0.y;
      double var52 = var5.y;
      double var8 = var22 - var52;
      double var27 = var0.z;
      double var55 = var5.z;
      double var10 = var27 - var55;
      double var31 = var6;
      double var57 = var6;
      double var33 = var31 * var57;
      double var59 = var10;
      double var3 = var10;
      double var61 = var59 * var3;
      double var12 = Math.sqrt(var33 + var61);
      double var39 = var8;
      double var63 = var12;
      return MathHelper.wrapDegrees((float)(-Math.toDegrees(Math.atan2(var39, var63))));
   }

   public static float[] method1955(float[] var0, float[] var1, float var2) {
      float var23 = MathHelper.clamp(var2 / 100.0F, 0.1F, 0.9F);
      float var7 = (1.0F - var23) * 10.0F;
      float var13 = var1[0];
      float var27 = var1[0];
      float var44 = var0[0];
      double var30 = -method1957(var27, var44);
      double var54 = var7;
      float var34 = (float)(var30 / var54);
      float var8 = var13 + var34;
      float var16 = var1[1];
      float var37 = var1[1];
      float var47 = var0[1];
      float var38 = var37 - var47;
      float var48 = var7;
      float var39 = var38 / var48;
      float var59 = MathHelper.clamp(var16 + var39, -90.0F, 90.0F);
      float[] var21 = new float[2];
      float var57 = var8;
      var21[0] = var57;
      float var58 = var59;
      var21[1] = var58;
      return var21;
   }

   public static float[] method1964(float[] var0, float[] var1) {
      return method1955(var0, var1, 50.0F);
   }

   public static double method1957(float var0, float var1) {
      return ((var0 - var1) % 360.0 + 540.0) % 360.0 - 180.0;
   }

   public static double method1958(float var0, float var1) {
      return ((var0 - var1) % 180.0 + 270.0) % 180.0 - 90.0;
   }

   public static Vec3d method1425(float var0, float var1) {
      float var9 = var0 * 0.017453292F;
      float var10 = var1 * 0.017453292F;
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

   public static Vec3d method1965(float var0, float var1) {
      return method1425(var0, var1);
   }

   public static Vec3d getVec3d349() {
      float var3 = MINECRAFTCLIENT.player.getPitch();
      float var6 = MINECRAFTCLIENT.player.getYaw();
      return method1425(var3, var6);
   }
}
