package net.hachimi.client.util;

public class Helper93 {
   public static final double[] ARRAY = new double[1500];
   public static final double[] ARRAY1 = new double[1500];

   private Helper93() {
   }

   static {
      double[] var4 = new double[2];
      double[] var5 = new double[2];

      for (int var6 = 0; var6 < 750; var6++) {
         int var16 = var6;
         double[] var25 = var4;
         double var17 = Helper91.method1880(var16, var25);
         double[] var19 = ARRAY;
         int var27 = var6 + 750;
         double var36 = var4[0];
         var19[var27] = var36;
         double[] var20 = ARRAY1;
         int var29 = var6 + 750;
         double var40 = var4[1];
         var20[var29] = var40;
         if (var6 != 0) {
            double[] var22 = var4;
            double[] var30 = var5;
            Helper91.method1887(var22, var30);
            double[] var23 = ARRAY;
            int var42 = var6;
            int var32 = 750 - var42;
            double var44 = var5[0];
            var23[var32] = var44;
            double[] var24 = ARRAY1;
            int var46 = var6;
            int var34 = 750 - var46;
            double var48 = var5[1];
            var24[var34] = var48;
         }
      }
   }
}
