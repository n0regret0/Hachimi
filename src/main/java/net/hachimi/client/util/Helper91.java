package net.hachimi.client.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Helper91 {
   private static final int INTVAL = 750;
   private static final int INTVAL1 = 1500;
   private static final int INTVAL2 = 1025;
   private static final double[] ARRAY;

   public static double method1879(double var0, int var2) {
      BigDecimal var3 = new BigDecimal(var0);
      BigDecimal var7 = var3;
      RoundingMode var13 = RoundingMode.HALF_UP;
      return var7.setScale(var2, var13).doubleValue();
   }

   public static double method1880(int var0, double[] var1) {
      double[] var7 = new double[2];
      double[] var8 = new double[2];
      double[] var9 = new double[2];
      var7[0] = 2.718281828459045;
      var7[1] = 1.4456468917292502E-16;
      double[] var53 = var9;
      method1884(1.0, var53);

      while (var0 > 0) {
         if ((var0 & 1) != 0) {
            double[] var31 = var9;
            double[] var44 = var7;
            double[] var63 = var8;
            method1882(var31, var44, var63);
            double[] var32 = var9;
            double var65 = var8[0];
            var32[0] = var65;
            double[] var33 = var9;
            double var68 = var8[1];
            var33[1] = var68;
         }

         double[] var34 = var7;
         double[] var47 = var7;
         double[] var70 = var8;
         method1882(var34, var47, var70);
         double[] var35 = var7;
         double var72 = var8[0];
         var35[0] = var72;
         double[] var36 = var7;
         double var75 = var8[1];
         var36[1] = var75;
         var0 >>= 1;
      }

      if (var1 != null) {
         double var55 = var9[0];
         var1[0] = var55;
         double var58 = var9[1];
         var1[1] = var58;
         setValue1885(var1);
      }

      double var25 = var9[0];
      double var61 = var9[1];
      return var25 + var61;
   }

   public static double method1881(double var0, double[] var2) {
      double[] var9 = new double[2];
      double[] var10 = new double[2];
      double[] var11 = new double[2];
      double[] var12 = new double[2];
      double[] var5 = var9;
      method1884(var0, var5);
      double[] var23 = var10;
      var10[1] = 0.0;
      var23[0] = 0.0;

      for (int var13 = ARRAY.length - 1; var13 >= 0; var13 += -1) {
         double[] var36 = var9;
         double[] var50 = var10;
         double[] var68 = var12;
         method1883(var36, var50, var68);
         double[] var37 = var10;
         double var70 = var12[0];
         var37[0] = var70;
         double[] var38 = var10;
         double var73 = var12[1];
         var38[1] = var73;
         double[] var39 = ARRAY;
         int var53 = var13;
         double var40 = var39[var53];
         double[] var75 = var12;
         method1884(var40, var75);
         double[] var42 = var12;
         double[] var54 = var11;
         method1887(var42, var54);
         double[] var43 = var10;
         double[] var55 = var11;
         double[] var76 = var12;
         method1886(var43, var55, var76);
         double[] var44 = var10;
         double var78 = var12[0];
         var44[0] = var78;
         double[] var45 = var10;
         double var81 = var12[1];
         var45[1] = var81;
      }

      if (var2 != null) {
         double var60 = var10[0];
         var2[0] = var60;
         double var63 = var10[1];
         var2[1] = var63;
      }

      double var32 = var10[0];
      double var66 = var10[1];
      return var32 + var66;
   }

   private static void method1882(double[] var0, double[] var1, double[] var2) {
      double[] var11 = new double[2];
      double[] var12 = new double[2];
      double[] var13 = new double[2];
      double var22 = var0[0];
      double[] var5 = var11;
      method1884(var22, var5);
      double var25 = var1[0];
      double[] var120 = var12;
      method1884(var25, var120);
      double[] var27 = var11;
      double[] var91 = var12;
      double[] var121 = var13;
      method1883(var27, var91, var121);
      double var123 = var13[0];
      var2[0] = var123;
      double var126 = var13[1];
      var2[1] = var126;
      double var31 = var1[1];
      double[] var128 = var12;
      method1884(var31, var128);
      double[] var33 = var11;
      double[] var95 = var12;
      double[] var129 = var13;
      method1883(var33, var95, var129);
      double var35 = var2[0];
      double var131 = var13[0];
      double var14 = var35 + var131;
      double var133 = var2[1];
      double var7 = var14;
      double var231 = var2[0];
      double var197 = var7 - var231;
      double var234 = var13[0];
      double var199 = var197 - var234;
      double var135 = var133 - var199;
      var2[1] = var135;
      double var137 = var14;
      var2[0] = var137;
      double var42 = var2[0];
      double var140 = var13[1];
      double var277 = var42 + var140;
      double var142 = var2[1];
      double var201 = var277;
      double var237 = var2[0];
      double var203 = var201 - var237;
      double var240 = var13[1];
      double var205 = var203 - var240;
      double var144 = var142 - var205;
      var2[1] = var144;
      double var146 = var277;
      var2[0] = var146;
      double var49 = var0[1];
      double[] var148 = var11;
      method1884(var49, var148);
      double var52 = var1[0];
      double[] var149 = var12;
      method1884(var52, var149);
      double[] var54 = var11;
      double[] var104 = var12;
      double[] var150 = var13;
      method1883(var54, var104, var150);
      double var56 = var2[0];
      double var152 = var13[0];
      double var279 = var56 + var152;
      double var154 = var2[1];
      double var207 = var279;
      double var243 = var2[0];
      double var209 = var207 - var243;
      double var246 = var13[0];
      double var211 = var209 - var246;
      double var156 = var154 - var211;
      var2[1] = var156;
      double var158 = var279;
      var2[0] = var158;
      double var63 = var2[0];
      double var161 = var13[1];
      double var281 = var63 + var161;
      double var163 = var2[1];
      double var213 = var281;
      double var249 = var2[0];
      double var215 = var213 - var249;
      double var252 = var13[1];
      double var217 = var215 - var252;
      double var165 = var163 - var217;
      var2[1] = var165;
      double var167 = var281;
      var2[0] = var167;
      double var70 = var0[1];
      double[] var169 = var11;
      method1884(var70, var169);
      double var73 = var1[1];
      double[] var170 = var12;
      method1884(var73, var170);
      double[] var75 = var11;
      double[] var113 = var12;
      double[] var171 = var13;
      method1883(var75, var113, var171);
      double var77 = var2[0];
      double var173 = var13[0];
      double var283 = var77 + var173;
      double var175 = var2[1];
      double var219 = var283;
      double var255 = var2[0];
      double var221 = var219 - var255;
      double var258 = var13[0];
      double var223 = var221 - var258;
      double var177 = var175 - var223;
      var2[1] = var177;
      double var179 = var283;
      var2[0] = var179;
      double var84 = var2[0];
      double var182 = var13[1];
      double var285 = var84 + var182;
      double var184 = var2[1];
      double var225 = var285;
      double var261 = var2[0];
      double var227 = var225 - var261;
      double var264 = var13[1];
      double var229 = var227 - var264;
      double var186 = var184 - var229;
      var2[1] = var186;
      double var188 = var285;
      var2[0] = var188;
   }

   private static void method1883(double[] var0, double[] var1, double[] var2) {
      double var14 = var0[0];
      double var28 = var1[0];
      double var16 = var14 * var28;
      var2[0] = var16;
      double var19 = var0[0];
      double var31 = var1[1];
      double var21 = var19 * var31;
      double var34 = var0[1];
      double var46 = var1[0];
      double var36 = var34 * var46;
      double var23 = var21 + var36;
      double var39 = var0[1];
      double var49 = var1[1];
      double var41 = var39 * var49;
      double var25 = var23 + var41;
      var2[1] = var25;
      setValue1885(var2);
   }

   private static void method1884(double var0, double[] var2) {
      if (var0 < 8.0E298) {
         if (var0 > -8.0E298) {
            double var11 = var0 * 1.073741824E9;
            double var8 = var11;
            double var38 = var0 + var8;
            double var60 = var11;
            double var40 = var38 - var60;
            var2[0] = var40;
            double var63 = var2[0];
            double var44 = var0 - var63;
            var2[1] = var44;
         } else {
            double var23 = var0;
            double var46 = 9.313225746154785E-10;
            double var25 = var23 * var46;
            double var75 = var25;
            double[] var27 = var2;
            byte var30 = 0;
            double var48 = var0;
            double var65 = var75;
            double var50 = var48 + var65;
            double var67 = var0;
            double var52 = var50 - var67;
            double var69 = 1.073741824E9;
            double var54 = var52 * var69;
            var27[var30] = var54;
            double[] var28 = var2;
            byte var31 = 1;
            double var56 = var0;
            double[] var71 = var2;
            byte var74 = 0;
            double var72 = var71[var74];
            double var58 = var56 - var72;
            var28[var31] = var58;
         }
      } else {
         double var77 = var0;
         double var83 = 9.313225746154785E-10;
         double var78 = var77 * var83;
         double var96 = var78;
         double[] var79 = var2;
         byte var81 = 0;
         double var84 = var0;
         double var90 = var96;
         double var85 = var84 + var90;
         double var91 = var0;
         double var86 = var85 - var91;
         double var92 = 1.073741824E9;
         double var87 = var86 * var92;
         var79[var81] = var87;
         double[] var80 = var2;
         byte var82 = 1;
         double var88 = var0;
         double[] var93 = var2;
         byte var95 = 0;
         double var94 = var93[var95];
         double var89 = var88 - var94;
         var80[var82] = var89;
      }
   }

   private static void setValue1885(double[] var0) {
      double var14 = var0[0];
      double var48 = var0[1];
      double var8 = var14 + var48;
      double var18 = var8;
      double var51 = var0[0];
      double var20 = var18 - var51;
      double var54 = var0[1];
      double var10 = -(var20 - var54);
      if (var8 < 8.0E298) {
         if (var8 > -8.0E298) {
            double var12 = var8 * 1.073741824E9;
            double var62 = var8;
            double var5 = var12;
            double var64 = var62 + var5;
            double var92 = var12;
            double var66 = var64 - var92;
            var0[0] = var66;
            double var68 = var8;
            double var95 = var0[0];
            double var70 = var68 - var95;
            double var97 = var10;
            double var72 = var70 + var97;
            var0[1] = var72;
         } else {
            double var38 = var8;
            double var74 = 9.313225746154785E-10;
            double var40 = var38 * var74;
            double var111 = var40;
            double[] var42 = var0;
            byte var46 = 0;
            double var76 = var8;
            double var99 = var111;
            double var78 = var76 + var99;
            double var101 = var8;
            double var80 = var78 - var101;
            double var103 = 1.073741824E9;
            double var82 = var80 * var103;
            var42[var46] = var82;
            double[] var43 = var0;
            byte var47 = 1;
            double var84 = var8;
            double[] var105 = var0;
            byte var110 = 0;
            double var106 = var105[var110];
            double var86 = var84 - var106;
            double var108 = var10;
            double var88 = var86 + var108;
            var43[var47] = var88;
         }
      } else {
         double var113 = var8;
         double var119 = 9.313225746154785E-10;
         double var114 = var113 * var119;
         double var134 = var114;
         double[] var115 = var0;
         byte var117 = 0;
         double var120 = var8;
         double var127 = var134;
         double var121 = var120 + var127;
         double var128 = var8;
         double var122 = var121 - var128;
         double var129 = 1.073741824E9;
         double var123 = var122 * var129;
         var115[var117] = var123;
         double[] var116 = var0;
         byte var118 = 1;
         double var124 = var8;
         double[] var130 = var0;
         byte var133 = 0;
         double var131 = var130[var133];
         double var125 = var124 - var131;
         double var132 = var10;
         double var126 = var125 + var132;
         var116[var118] = var126;
      }
   }

   private static void method1886(double[] var0, double[] var1, double[] var2) {
      double var12 = var0[0];
      double var22 = var1[0];
      double var14 = var12 + var22;
      var2[0] = var14;
      double var17 = var0[1];
      double var25 = var1[1];
      double var19 = var17 + var25;
      var2[1] = var19;
      setValue1885(var2);
   }

   public static void method1887(double[] var0, double[] var1) {
      double var14 = 2.384185791015625E-7;
      double var16 = 0.9999997615814209;
      if (var0[0] == 0.0) {
         double var63 = var0[1];
         var0[0] = var63;
         var0[1] = 0.0;
      }

      double var119 = var0[0];
      double var69 = 0.9999997615814209 / var119;
      var1[0] = var69;
      double var122 = var0[0];
      double var73 = 2.384185791015625E-7 * var122;
      double var159 = var0[1];
      double var126 = 0.9999997615814209 * var159;
      double var75 = var73 - var126;
      double var129 = var0[0];
      double var162 = var0[0];
      double var131 = var129 * var162;
      double var165 = var0[0];
      double var171 = var0[1];
      double var167 = var165 * var171;
      double var133 = var131 + var167;
      double var77 = var75 / var133;
      var1[1] = var77;
      double var32 = var1[1];
      double var80 = var1[1];
      if (var32 != var80) {
         var1[1] = 0.0;
      }

      setValue1885(var1);

      for (int var18 = 0; var18 < 2; var18++) {
         double var85 = var1[0];
         double var136 = var0[0];
         double var87 = var85 * var136;
         double var41 = 1.0 - var87;
         double var90 = var1[0];
         double var139 = var0[1];
         double var92 = var90 * var139;
         double var43 = var41 - var92;
         double var95 = var1[1];
         double var142 = var0[0];
         double var97 = var95 * var142;
         double var45 = var43 - var97;
         double var100 = var1[1];
         double var145 = var0[1];
         double var102 = var100 * var145;
         double var49 = var45 - var102;
         double var105 = var1[0];
         double var148 = var1[1];
         double var107 = var105 + var148;
         double var173 = var49 * var107;
         double var109 = var1[1];
         double var150 = var173;
         double var111 = var109 + var150;
         var1[1] = var111;
      }
   }

   private static double method1888(double var0) {
      int var14 = (int)var0;
      double var24;
      double var26;
      double var28;
      double var220;
      if (var0 < 0.0) {
         if (var0 < -746.0) {
            return 0.0;
         }

         if (var14 < -709) {
            return method1888(var0 + 40.19140625) / 2.8504009514401178E17;
         }

         if (var14 == -709) {
            return method1888(var0 + 1.494140625) / 4.455505956692757;
         }

         var14 += -1;
         double[] var47 = Helper93.ARRAY;
         short var139 = 750;
         int var152 = var14;
         int var140 = var139 + var152;
         double var48 = var47[var140];
         double var10 = var48;
         double[] var50 = Helper93.ARRAY1;
         short var141 = 750;
         int var153 = var14;
         int var142 = var141 + var153;
         double var51 = var50[var142];
         double var12 = var51;
         double var53 = var0;
         int var154 = var14;
         double var155 = var154;
         double var55 = var53 - var155;
         double var157 = 1024.0;
         double var57 = var55 * var157;
         int var59 = (int)var57;
         int var15 = var59;
         double[] var60 = Helper92.ARRAY;
         int var143 = var15;
         double var61 = var60[var143];
         double var16 = var61;
         double[] var63 = Helper92.ARRAY1;
         int var144 = var15;
         double var64 = var63[var144];
         double var18 = var64;
         double var66 = var0;
         int var159 = var14;
         double var160 = var159;
         int var7 = var15;
         double var206 = var7;
         double var8 = 1024.0;
         double var208 = var206 / var8;
         double var162 = var160 + var208;
         double var68 = var66 - var162;
         double var20 = var68;
         double var70 = 0.04168701738764507;
         double var22 = var70;
         double var72 = var22;
         double var164 = var20;
         double var74 = var72 * var164;
         double var166 = 0.1666666505023083;
         double var76 = var74 + var166;
         double var214 = var76;
         double var78 = var214;
         double var168 = var20;
         double var80 = var78 * var168;
         double var170 = 0.5000000000042687;
         double var82 = var80 + var170;
         double var216 = var82;
         double var84 = var216;
         double var172 = var20;
         double var86 = var84 * var172;
         double var174 = 1.0;
         double var88 = var86 + var174;
         double var218 = var88;
         double var90 = var218;
         double var176 = var20;
         double var92 = var90 * var176;
         double var178 = -3.940510424527919E-20;
         double var94 = var92 + var178;
         var220 = var94;
         double var96 = var10;
         double var180 = var16;
         double var98 = var96 * var180;
         var24 = var98;
         double var100 = var10;
         double var182 = var18;
         double var102 = var100 * var182;
         double var184 = var12;
         double var210 = var16;
         double var186 = var184 * var210;
         double var104 = var102 + var186;
         double var188 = var12;
         double var212 = var18;
         double var190 = var188 * var212;
         double var106 = var104 + var190;
         var26 = var106;
         double var108 = var26;
         double var192 = var24;
         double var110 = var108 + var192;
         var28 = var110;
         double var112 = var28;
         double var194 = 1.0 / 0.0;
         int var114 = Double.compare(var112, var194);
         if (var114 == 0) {
            return 1.0 / 0.0;
         }
      } else {
         if (var14 > 709) {
            return 1.0 / 0.0;
         }

         double[] var232 = Helper93.ARRAY;
         short var269 = 750;
         int var275 = var14;
         int var270 = var269 + var275;
         double var233 = var232[var270];
         double var224 = var233;
         double[] var234 = Helper93.ARRAY1;
         short var271 = 750;
         int var276 = var14;
         int var272 = var271 + var276;
         double var235 = var234[var272];
         double var225 = var235;
         double var236 = var0;
         int var277 = var14;
         double var278 = var277;
         double var237 = var236 - var278;
         double var279 = 1024.0;
         double var238 = var237 * var279;
         int var239 = (int)var238;
         int var227 = var239;
         double[] var240 = Helper92.ARRAY;
         int var273 = var227;
         double var241 = var240[var273];
         double var228 = var241;
         double[] var242 = Helper92.ARRAY1;
         int var274 = var227;
         double var243 = var242[var274];
         double var229 = var243;
         double var244 = var0;
         int var280 = var14;
         double var281 = var280;
         int var222 = var227;
         double var299 = var222;
         double var223 = 1024.0;
         double var300 = var299 / var223;
         double var282 = var281 + var300;
         double var245 = var244 - var282;
         double var230 = var245;
         double var246 = 0.04168701738764507;
         double var231 = var246;
         double var247 = var231;
         double var283 = var230;
         double var248 = var247 * var283;
         double var284 = 0.1666666505023083;
         double var249 = var248 + var284;
         double var303 = var249;
         double var250 = var303;
         double var285 = var230;
         double var251 = var250 * var285;
         double var286 = 0.5000000000042687;
         double var252 = var251 + var286;
         double var304 = var252;
         double var253 = var304;
         double var287 = var230;
         double var254 = var253 * var287;
         double var288 = 1.0;
         double var255 = var254 + var288;
         double var305 = var255;
         double var256 = var305;
         double var289 = var230;
         double var257 = var256 * var289;
         double var290 = -3.940510424527919E-20;
         double var258 = var257 + var290;
         var220 = var258;
         double var259 = var224;
         double var291 = var228;
         double var260 = var259 * var291;
         var24 = var260;
         double var261 = var224;
         double var292 = var229;
         double var262 = var261 * var292;
         double var293 = var225;
         double var301 = var228;
         double var294 = var293 * var301;
         double var263 = var262 + var294;
         double var295 = var225;
         double var302 = var229;
         double var296 = var295 * var302;
         double var264 = var263 + var296;
         var26 = var264;
         double var265 = var26;
         double var297 = var24;
         double var266 = var265 + var297;
         var28 = var266;
         double var267 = var28;
         double var298 = 1.0 / 0.0;
         int var268 = Double.compare(var267, var298);
         if (var268 == 0) {
            return 1.0 / 0.0;
         }
      }

      double var115 = var28;
      double var196 = var220;
      double var117 = var115 * var196;
      double var198 = var26;
      double var119 = var117 + var198;
      double var200 = var24;
      return var119 + var200;
   }

   static {
      double[] var4 = new double[]{
         1.0,
         1.0,
         2.0,
         6.0,
         24.0,
         120.0,
         720.0,
         5040.0,
         40320.0,
         362880.0,
         3628800.0,
         3.99168E7,
         4.790016E8,
         6.2270208E9,
         8.71782912E10,
         1.307674368E12,
         2.0922789888E13,
         3.55687428096E14,
         6.402373705728E15,
         1.21645100408832E17
      };
      ARRAY = var4;
   }
}
