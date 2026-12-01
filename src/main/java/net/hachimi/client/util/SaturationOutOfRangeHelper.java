package net.hachimi.client.util;

import java.awt.Color;

public class SaturationOutOfRangeHelper {
   public static Color method1989(Color var0, Color var1, double var2) {
      double var95 = Math.min(Math.max(var2, 0.0), 1.0);
      double var28 = var0.getRed();
      int var42 = var1.getRed();
      int var57 = var0.getRed();
      double var44 = var42 - var57;
      double var11 = var95;
      double var46 = var44 * var11;
      int var33 = Math.min((int)(var28 + var46), 255);
      double var36 = var0.getGreen();
      int var59 = var1.getGreen();
      int var75 = var0.getGreen();
      double var61 = var59 - var75;
      double var13 = var95;
      double var63 = var61 * var13;
      int var41 = Math.min((int)(var36 + var63), 255);
      double var51 = var0.getBlue();
      int var77 = var1.getBlue();
      int var85 = var0.getBlue();
      double var79 = var77 - var85;
      double var15 = var95;
      double var81 = var79 * var15;
      int var56 = Math.min((int)(var51 + var81), 255);
      double var68 = var0.getAlpha();
      int var87 = var1.getAlpha();
      int var94 = var0.getAlpha();
      double var89 = var87 - var94;
      double var17 = var95;
      double var91 = var89 * var17;
      int var73 = Math.min((int)(var68 + var91), 255);
      return new Color(var33, var41, var56, var73);
   }

   public static Color method1990(Color var0, Color var1, double var2, int var4, double var5) {
      double var20 = System.currentTimeMillis() * var5;
      double var58 = Math.max(var4, 1);
      double var43 = var2 / var58 * 1000.0;
      double var14 = (var20 + var43) % 2000.0;
      double var37;
      if (var14 < 1000.0) {
         var37 = var14 / 1000.0;
      } else {
         double var53 = var14;
         var37 = (2000.0 - var53) / 1000.0;
      }

      double var51 = var37;
      return method1989(var0, var1, var51);
   }

   public static Color method1991(Color var0, double var1, int var3, double var4) {
      float[] var12 = new float[3];
      int var19 = var0.getRed();
      int var49 = var0.getGreen();
      int var55 = var0.getBlue();
      float[] var9 = var12;
      float[] var20 = Color.RGBtoHSB(var19, var49, var55, var9);
      double var25 = System.currentTimeMillis() * var4;
      double var86 = Math.max(var3, 1);
      double var62 = var1 / var86 * 1000.0;
      double var13 = (var25 + var62) % 2000.0;
      double var47;
      if (var13 < 1000.0) {
         var47 = var13 / 1000.0;
      } else {
         double var76 = var13;
         var47 = (2000.0 - var76) / 1000.0;
      }

      float var51 = (float)var47 * 0.6F;
      float var97 = 0.4F + var51;
      float var40 = var12[0];
      float var54 = var12[1];
      float var72 = var97;
      int var16 = Color.HSBtoRGB(var40, var54, var72);
      int var75 = var16 >> 16 & 0xFF;
      int var84 = var16 >> 8 & 0xFF;
      int var93 = var16 & 0xFF;
      int var96 = var0.getAlpha();
      return new Color(var75, var84, var93, var96);
   }

   public static Color method1992(double var0, double var2, float var4, float var5) {
      int var15 = Color.HSBtoRGB((float)(((System.currentTimeMillis() / var2 + var0) % 1.0 + 1.0) % 1.0), var4, var5);
      int var43 = var15 >> 16 & 0xFF;
      int var47 = var15 >> 8 & 0xFF;
      int var50 = var15 & 0xFF;
      return new Color(var43, var47, var50, 255);
   }

   public static Color method1993(double var0, double var2, float var4, float var5, int var6) {
      Color var16 = method1992(var0, var2, var4, var5);
      int var20 = var16.getRed();
      int var21 = var16.getGreen();
      int var23 = var16.getBlue();
      int var26 = Math.min(255, var6);
      int var25 = Math.max(0, var26);
      return new Color(var20, var21, var23, var25);
   }

   public static Color method1994(Color var0, int var1) {
      int var9 = var0.getRed();
      int var10 = var0.getGreen();
      int var11 = var0.getBlue();
      int var13 = Math.min(255, var1);
      int var12 = Math.max(0, var13);
      return new Color(var9, var10, var11, var12);
   }

   public static int method1995(int var0, int var1) {
      int var6 = var0 & 16777215;
      int var11 = Math.min(255, var1);
      int var10 = Math.max(0, var11) << 24;
      return var6 | var10;
   }

   public static Color method1996(float var0, float var1, float var2, float var3) {
      if (!(var1 < 0.0F)) {
         if (var1 > 100.0F) {
            String var114 = "Saturation out of range";
            IllegalArgumentException var111 = new IllegalArgumentException(var114);
            throw var111;
         }

         if (!(var2 < 0.0F)) {
            if (var2 > 100.0F) {
               String var113 = "Lightness out of range";
               IllegalArgumentException var110 = new IllegalArgumentException(var113);
               throw var110;
            }

            if (!(var3 < 0.0F)) {
               if (var3 > 1.0F) {
                  String var112 = "Alpha out of range";
                  IllegalArgumentException var109 = new IllegalArgumentException(var112);
                  throw var109;
               }

               float var103 = var0 % 360.0F;
               float var33;
               if (var2 < 0.5) {
                  float var44 = var2;
                  float var68 = 1.0F + var1;
                  var33 = var44 * var68;
               } else {
                  float var31 = var2 / 100.0F;
                  var2 = var31;
                  float var56 = var1 / 100.0F;
                  float var105 = var56;
                  float var32 = var31 + var56;
                  float var57 = var105;
                  float var70 = var2;
                  float var58 = var57 * var70;
                  var33 = var32 - var58;
               }

               float var11 = var33;
               float var59 = var2;
               float var35 = 2.0F * var59;
               float var60 = var11;
               float var106 = var35 - var60;
               float var61 = var106;
               float var71 = var11;
               float var83 = var103 / 360.0F;
               float var104 = var83;
               float var84 = var83 + 0.33333334F;
               float var62 = method1997(var61, var71, var84);
               float var108 = Math.max(0.0F, var62);
               float var63 = var106;
               float var72 = var11;
               float var85 = var104;
               float var64 = method1997(var63, var72, var85);
               float var12 = Math.max(0.0F, var64);
               float var65 = var106;
               float var73 = var11;
               float var87 = var104 - 0.33333334F;
               float var66 = method1997(var65, var73, var87);
               float var107 = Math.max(0.0F, var66);
               float var75 = Math.min(var108, 1.0F);
               float var90 = Math.min(var12, 1.0F);
               float var98 = Math.min(var107, 1.0F);
               return new Color(var75, var90, var98, var3);
            } else {
               String var78 = "Alpha out of range";
               IllegalArgumentException var45 = new IllegalArgumentException(var78);
               throw var45;
            }
         } else {
            String var80 = "Lightness out of range";
            IllegalArgumentException var46 = new IllegalArgumentException(var80);
            throw var46;
         }
      } else {
         String var82 = "Saturation out of range";
         IllegalArgumentException var47 = new IllegalArgumentException(var82);
         throw var47;
      }
   }

   private static float method1997(float var0, float var1, float var2) {
      if (var2 < 0.0F) {
         var2++;
      }

      if (var2 > 1.0F) {
         var2--;
      }

      float var32 = var2;
      if (6.0F * var32 < 1.0F) {
         float var44 = (var1 - var0) * 6.0F;
         float var51 = var2;
         float var45 = var44 * var51;
         return var0 + var45;
      } else {
         float var34 = var2;
         if (2.0F * var34 < 1.0F) {
            return var1;
         } else {
            float var36 = var2;
            if (3.0F * var36 < 2.0F) {
               float var40 = (var1 - var0) * 6.0F;
               float var6 = var2;
               float var48 = 0.6666667F - var6;
               float var41 = var40 * var48;
               return var0 + var41;
            } else {
               return var0;
            }
         }
      }
   }

   public static Color method1998(float var0, Color var1, Color var2) {
      float var12 = var1.getRed() / 255.0F;
      float var13 = var2.getRed() / 255.0F;
      float var14 = var1.getGreen() / 255.0F;
      float var15 = var2.getGreen() / 255.0F;
      float var16 = var1.getBlue() / 255.0F;
      float var17 = var2.getBlue() / 255.0F;
      float var18 = var1.getAlpha() / 255.0F;
      float var19 = var2.getAlpha() / 255.0F;
      float var59 = var12 * var0;
      float var61 = var13;
      float var66 = 1.0F - var0;
      float var62 = var61 * var66;
      float var60 = var59 + var62;
      float var64 = var14 * var0;
      float var68 = var15;
      float var74 = 1.0F - var0;
      float var69 = var68 * var74;
      float var65 = var64 + var69;
      float var71 = var16 * var0;
      float var76 = var17;
      float var82 = 1.0F - var0;
      float var77 = var76 * var82;
      float var72 = var71 + var77;
      float var79 = var18 * var0;
      float var84 = var19;
      float var87 = 1.0F - var0;
      float var85 = var84 * var87;
      float var80 = var79 + var85;
      return new Color(var60, var65, var72, var80);
   }

   public static int method1999(int var0, float var1) {
      int var7 = (int)(255.0F * var1);
      return method2000(var0, var7);
   }

   public static int method2000(int var0, int var1) {
      int var5 = var1 << 24;
      int var12 = (var0 >> 16 & 0xFF) << 16;
      int var6 = var5 | var12;
      int var16 = (var0 >> 8 & 0xFF) << 8;
      int var7 = var6 | var16;
      int var18 = var0 & 0xFF;
      return var7 | var18;
   }

   public static int method2001(int var0, float var1) {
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
}
