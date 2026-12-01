package net.hachimi.client.util;

public class Helper92 {
   public static final double[] ARRAY = new double[1025];
   public static final double[] ARRAY1 = new double[1025];

   private Helper92() {
   }

   static {
      double[] var5 = new double[2];
      double var6 = 9.765625E-4;
      int var8 = 0;

      while (true) {
         int var17 = var8;
         int var27 = ARRAY.length;
         if (var17 >= var27) {
            break;
         }

         double var21 = var8 * 9.765625E-4;
         double[] var30 = var5;
         double var23 = Helper91.method1881(var21, var30);
         double[] var25 = ARRAY;
         int var28 = var8;
         double var32 = var5[0];
         var25[var28] = var32;
         double[] var26 = ARRAY1;
         int var29 = var8;
         double var35 = var5[1];
         var26[var29] = var35;
         var8++;
      }
   }
}
