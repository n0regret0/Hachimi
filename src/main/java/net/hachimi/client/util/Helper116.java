package net.hachimi.client.util;

import java.awt.Color;

public class Helper116 {
   public static Color method1980(float var0, float var1, float var2, float var3) {
      if (!(var1 < 0.0F)) {
         if (var1 > 100.0F) {
            String var122 = "Color parameter outside of expected range - Saturation";
            IllegalArgumentException var119 = new IllegalArgumentException(var122);
            throw var119;
         }

         if (!(var2 < 0.0F)) {
            if (var2 > 100.0F) {
               String var121 = "Color parameter outside of expected range - Lightness";
               IllegalArgumentException var118 = new IllegalArgumentException(var121);
               throw var118;
            }

            if (!(var3 < 0.0F)) {
               if (var3 > 1.0F) {
                  String var120 = "Color parameter outside of expected range - Alpha";
                  IllegalArgumentException var117 = new IllegalArgumentException(var120);
                  throw var117;
               }

               float var107 = var0 % 360.0F;
               float var11 = 0.0F;
               float var32;
               if (var2 < 0.5) {
                  float var31 = var2;
                  float var62 = 1.0F + var1;
                  var32 = var31 * var62;
               } else {
                  float var50 = var2 / 100.0F;
                  var2 = var50;
                  float var76 = var1 / 100.0F;
                  float var112 = var76;
                  float var51 = var50 + var76;
                  float var77 = var112;
                  float var85 = var2;
                  float var78 = var77 * var85;
                  var32 = var51 - var78;
               }

               float var115 = var32;
               float var63 = var2;
               float var34 = 2.0F * var63;
               float var64 = var115;
               float var109 = var34 - var64;
               float var65 = var109;
               float var80 = var115;
               float var92 = var107 / 360.0F;
               float var108 = var92;
               float var93 = var92 + 0.33333334F;
               float var66 = method1982(var65, var80, var93);
               float var113 = Math.max(0.0F, var66);
               float var67 = var109;
               float var81 = var115;
               float var94 = var108;
               float var68 = method1982(var67, var81, var94);
               float var12 = Math.max(0.0F, var68);
               float var69 = var109;
               float var82 = var115;
               float var96 = var108 - 0.33333334F;
               float var70 = method1982(var69, var82, var96);
               float var110 = Math.max(0.0F, var70);
               float var114 = Math.min(var113, 1.0F);
               float var116 = Math.min(var12, 1.0F);
               float var111 = Math.min(var110, 1.0F);
               float var83 = var114;
               float var97 = var116;
               float var103 = var111;
               return new Color(var83, var97, var103, var3);
            } else {
               String var87 = "Color parameter outside of expected range - Alpha";
               IllegalArgumentException var52 = new IllegalArgumentException(var87);
               throw var52;
            }
         } else {
            String var89 = "Color parameter outside of expected range - Lightness";
            IllegalArgumentException var53 = new IllegalArgumentException(var89);
            throw var53;
         }
      } else {
         String var91 = "Color parameter outside of expected range - Saturation";
         IllegalArgumentException var54 = new IllegalArgumentException(var91);
         throw var54;
      }
   }

   public static Color method1981(float var0, Color var1, Color var2) {
      float var12 = var1.getRed() / 255.0F;
      float var13 = var1.getGreen() / 255.0F;
      float var14 = var1.getBlue() / 255.0F;
      float var15 = var1.getAlpha() / 255.0F;
      float var16 = var2.getRed() / 255.0F;
      float var17 = var2.getGreen() / 255.0F;
      float var18 = var2.getBlue() / 255.0F;
      float var19 = var2.getAlpha() / 255.0F;
      float var59 = var12 * var0;
      float var61 = var16;
      float var66 = 1.0F - var0;
      float var62 = var61 * var66;
      float var60 = var59 + var62;
      float var64 = var13 * var0;
      float var68 = var17;
      float var74 = 1.0F - var0;
      float var69 = var68 * var74;
      float var65 = var64 + var69;
      float var71 = var14 * var0;
      float var76 = var18;
      float var82 = 1.0F - var0;
      float var77 = var76 * var82;
      float var72 = var71 + var77;
      float var79 = var15 * var0;
      float var84 = var19;
      float var87 = 1.0F - var0;
      float var85 = var84 * var87;
      float var80 = var79 + var85;
      return new Color(var60, var65, var72, var80);
   }

   private static float method1982(float var0, float var1, float var2) {
      if (var2 < 0.0F) {
         var2++;
      }

      if (var2 > 1.0F) {
         var2--;
      }

      float var35 = var2;
      if (6.0F * var35 < 1.0F) {
         float var39 = (var1 - var0) * 6.0F;
         float var50 = var2;
         float var40 = var39 * var50;
         return var0 + var40;
      } else {
         float var41 = var2;
         if (2.0F * var41 < 1.0F) {
            return var1;
         } else {
            float var43 = var2;
            if (3.0F * var43 < 2.0F) {
               float var47 = (var1 - var0) * 6.0F;
               float var6 = var2;
               float var54 = 0.6666667F - var6;
               float var48 = var47 * var54;
               return var0 + var48;
            } else {
               return var0;
            }
         }
      }
   }

   public static int method1983(int var0, float var1) {
      int var7 = (int)(255.0F * var1);
      return method1984(var0, var7);
   }

   public static int method1984(int var0, int var1) {
      int var18 = var0 >> 16;
      int var5 = 0xFF & var18;
      int var6 = 0xFF & var0;
      int var21 = var0 >> 8;
      int var7 = 0xFF & var21;
      int var14 = var1 << 24;
      int var24 = var5 << 16;
      int var15 = var14 | var24;
      int var26 = var7 << 8;
      int var16 = var15 | var26;
      int var27 = var6;
      return var16 | var27;
   }

   public static Color method1985(Color var0, int var1) {
      int var9 = var0.getRed();
      int var10 = var0.getGreen();
      int var11 = var0.getBlue();
      int var13 = Math.min(255, var1);
      int var12 = Math.max(0, var13);
      return new Color(var9, var10, var11, var12);
   }

   public static Color method1986(Color var0, float var1) {
      int var7 = (int)(255.0F * var1);
      return method1985(var0, var7);
   }

   public static int method1987(int var0, float var1) {
      if (var1 == 1.0F) {
         return var0;
      }

      float var5 = var0 >> 24 & 0xFF;
      float var23 = Math.min(1.0F, var1);
      float var32 = Math.max(0.0F, var23);
      float var24 = var5;
      float var30 = var32;
      int var26 = (int)(var24 * var30);
      int var18 = Math.max(10, var26) << 24;
      int var29 = var0 & 16777215;
      return var18 | var29;
   }

   public static Color method1988(Color var0, Color var1, float var2) {
      return method1981(var2, var0, var1);
   }
}
