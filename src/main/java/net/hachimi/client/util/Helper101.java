package net.hachimi.client.util;

import org.jetbrains.annotations.NotNull;

public class Helper101 {
   private static final float[] ARRAY = new float[65536];

   @NotNull
   public static CloneHelper method1922(@NotNull CloneHelper var0, @NotNull CloneHelper var1, @NotNull CloneHelper var2) {
      Helper132 var3 = new Helper132(var1, var2);
      Helper132 var10 = var3.getHelper1322096();
      return method1923(var0, var10);
   }

   @NotNull
   public static CloneHelper method1923(@NotNull CloneHelper var0, @NotNull Helper132 var1) {
      double var6 = var0.method1889();
      double var9 = var0.method1890();
      double var11 = var0.method1891();
      return method1924(var6, var9, var11, var1);
   }

   @NotNull
   public static CloneHelper method1924(double var0, double var2, double var4, @NotNull Helper132 var6) {
      double var16 = var6.doubleVal;
      double var22 = var6.doubleVal3;
      double var14 = method1929(var0, var16, var22);
      double var25 = var6.doubleVal1;
      double var31 = var6.doubleVal4;
      double var20 = method1929(var2, var25, var31);
      double var34 = var6.doubleVal2;
      double var36 = var6.doubleVal5;
      double var29 = method1929(var4, var34, var36);
      return new CloneHelper(var14, var20, var29);
   }

   public static float method1925(float var0) {
      return var0 * 0.017453292F;
   }

   public static double method1926(double var0) {
      return var0 * var0;
   }

   public static float method1927(float var0) {
      float[] var1 = ARRAY;
      int var7 = (int)(var0 * 10430.378F) & 65535;
      return var1[var7];
   }

   public static float method1928(float var0) {
      float[] var1 = ARRAY;
      int var8 = (int)(var0 * 10430.378F + 16384.0F) & 65535;
      return var1[var8];
   }

   public static double method1929(double var0, double var2, double var4) {
      double var13;
      if (var0 < var2) {
         var13 = var2;
      } else {
         var13 = Math.min(var0, var4);
      }

      return var13;
   }

   public static int method1930(int var0, int var1, int var2) {
      int var5;
      if (var0 < var1) {
         var5 = var1;
      } else {
         var5 = Math.min(var0, var2);
      }

      return var5;
   }

   public static float method1931(float var0, float var1, float var2) {
      float var7;
      if (var0 < var1) {
         var7 = var1;
      } else {
         var7 = Math.min(var0, var2);
      }

      return var7;
   }

   static {
      for (int var5 = 0; var5 < 65536; var5++) {
         float[] var9 = ARRAY;
         int var10 = var5;
         float var21 = (float)StrictMath.sin(var5 * 3.141592653589793 * 2.0 / 65536.0);
         var9[var10] = var21;
      }
   }
}
