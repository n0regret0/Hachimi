package net.hachimi.client.util;

import java.awt.Color;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Helper6 implements Interface30 {
   public final Helper13 helper13;
   public final Helper13 helper131;
   public final Helper13 helper132;
   public final Helper13 helper133;

   public Helper6() {
      Helper13 var2 = new Helper13(true);
      this.helper13 = var2;
      Helper13 var8 = new Helper13(false);
      this.helper131 = var8;
      Helper13 var10 = this.helper13;
      this.helper132 = var10;
      Helper13 var12 = this.helper131;
      this.helper133 = var12;
   }

   public void execute51() {
      this.helper13.execute51();
      this.helper131.execute51();
   }

   public void execute52() {
      this.helper13.execute53();
      this.helper131.execute53();
   }

   public void setValue100(MatrixStack var1) {
      this.helper131.setValue100(var1);
      this.helper13.setValue100(var1);
   }

   public void method101(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14) {
      Helper13 var29 = this.helper13;
      int var33 = this.helper13.method200(var1, var3, var5).method202(var13).method76();
      int var39 = this.helper13.method200(var7, var9, var11).method202(var14).method76();
      var29.method203(var33, var39);
   }

   public void method102(double var1, double var3, double var5, double var7, double var9, double var11, Color var13) {
      this.method101(var1, var3, var5, var7, var9, var11, var13, var13);
   }

   public void method103(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14, double var15) {
      double var376 = var15 / 250.0;
      Vec3d var40 = MINECRAFTCLIENT.gameRenderer.getCamera().getPos();
      double var41 = var7 - var1;
      double var43 = var9 - var3;
      double var45 = var11 - var5;
      double var91 = (var1 + var7) * 0.5;
      double var215 = var40.x;
      double var47 = var91 - var215;
      double var99 = (var3 + var9) * 0.5;
      double var222 = var40.y;
      double var49 = var99 - var222;
      double var107 = (var5 + var11) * 0.5;
      double var229 = var40.z;
      double var51 = var107 - var229;
      double var111 = var43;
      double var231 = var51;
      double var113 = var111 * var231;
      double var233 = var45;
      double var24 = var49;
      double var235 = var233 * var24;
      double var53 = var113 - var235;
      double var117 = var45;
      double var237 = var47;
      double var119 = var117 * var237;
      double var239 = var41;
      double var307 = var51;
      double var241 = var239 * var307;
      double var55 = var119 - var241;
      double var123 = var41;
      double var243 = var49;
      double var125 = var123 * var243;
      double var245 = var43;
      double var309 = var47;
      double var247 = var245 * var309;
      double var57 = var125 - var247;
      double var129 = var53;
      double var249 = var53;
      double var131 = var129 * var249;
      double var251 = var55;
      double var311 = var55;
      double var253 = var251 * var311;
      double var133 = var131 + var253;
      double var255 = var57;
      double var313 = var57;
      double var257 = var255 * var313;
      double var59 = Math.sqrt(var133 + var257);
      if (var59 < 1.0E-10) {
         if (Math.abs(var43) < 0.9) {
            var53 = var45;
            var55 = 0.0;
            var57 = -var41;
         } else {
            var53 = 0.0;
            var55 = -var45;
            var57 = var43;
         }

         double var155 = var53;
         double var263 = var53;
         double var157 = var155 * var263;
         double var265 = var55;
         double var315 = var55;
         double var267 = var265 * var315;
         double var159 = var157 + var267;
         double var269 = var57;
         double var317 = var57;
         double var271 = var269 * var317;
         var59 = Math.sqrt(var159 + var271);
         if (!(var59 < 1.0E-10)) {
            double var395 = var376;
            double var412 = 0.5;
            double var396 = var395 * var412;
            double var391 = var396;
            double var397 = var53;
            double var413 = var59;
            double var398 = var397 / var413;
            double var414 = var391;
            double var399 = var398 * var414;
            double var392 = var399;
            double var400 = var55;
            double var415 = var59;
            double var401 = var400 / var415;
            double var416 = var391;
            double var402 = var401 * var416;
            double var393 = var402;
            double var403 = var57;
            double var417 = var59;
            double var404 = var403 / var417;
            double var418 = var391;
            double var405 = var404 * var418;
            double var394 = var405;
            Helper6 var406 = this;
            Helper13 var407 = var406.helper131;
            Helper6 var378 = this;
            Helper13 var408 = var378.helper131;
            double var419 = var1;
            double var434 = var392;
            double var420 = var419 - var434;
            double var435 = var3;
            double var381 = var393;
            double var436 = var435 - var381;
            double var450 = var5;
            double var383 = var394;
            double var451 = var450 - var383;
            Helper13 var409 = var408.method200(var420, var436, var451);
            Color var421 = var13;
            Helper13 var410 = var409.method202(var421);
            int var411 = var410.method76();
            Helper6 var422 = this;
            Helper13 var423 = var422.helper131;
            double var379 = var1;
            double var380 = var392;
            double var427 = var379 + var380;
            double var445 = var3;
            double var382 = var393;
            double var446 = var445 + var382;
            double var455 = var5;
            double var384 = var394;
            double var456 = var455 + var384;
            Helper13 var424 = var423.method200(var427, var446, var456);
            Color var428 = var13;
            Helper13 var425 = var424.method202(var428);
            int var426 = var425.method76();
            Helper6 var429 = this;
            Helper13 var430 = var429.helper131;
            double var437 = var7;
            double var452 = var392;
            double var438 = var437 + var452;
            double var453 = var9;
            double var460 = var393;
            double var454 = var453 + var460;
            double var461 = var11;
            double var385 = var394;
            double var462 = var461 + var385;
            Helper13 var431 = var430.method200(var438, var454, var462);
            Color var439 = var14;
            Helper13 var432 = var431.method202(var439);
            int var433 = var432.method76();
            Helper6 var440 = this;
            Helper13 var441 = var440.helper131;
            double var447 = var7;
            double var457 = var392;
            double var448 = var447 - var457;
            double var458 = var9;
            double var463 = var393;
            double var459 = var458 - var463;
            double var464 = var11;
            double var386 = var394;
            double var465 = var464 - var386;
            Helper13 var442 = var441.method200(var448, var459, var465);
            Color var449 = var14;
            Helper13 var443 = var442.method202(var449);
            int var444 = var443.method76();
            var407.method204(var411, var426, var433, var444);
         }
      } else {
         double var168 = var376;
         double var275 = 0.5;
         double var170 = var168 * var275;
         double var61 = var170;
         double var172 = var53;
         double var277 = var59;
         double var174 = var172 / var277;
         double var279 = var61;
         double var176 = var174 * var279;
         double var63 = var176;
         double var178 = var55;
         double var281 = var59;
         double var180 = var178 / var281;
         double var283 = var61;
         double var182 = var180 * var283;
         double var65 = var182;
         double var184 = var57;
         double var285 = var59;
         double var186 = var184 / var285;
         double var287 = var61;
         double var188 = var186 * var287;
         double var67 = var188;
         Helper6 var190 = this;
         Helper13 var191 = var190.helper131;
         Helper6 var19 = this;
         Helper13 var200 = var19.helper131;
         double var289 = var1;
         double var319 = var63;
         double var291 = var289 - var319;
         double var321 = var3;
         double var28 = var65;
         double var323 = var321 - var28;
         double var344 = var5;
         double var32 = var67;
         double var346 = var344 - var32;
         Helper13 var201 = var200.method200(var291, var323, var346);
         Color var293 = var13;
         Helper13 var202 = var201.method202(var293);
         int var203 = var202.method76();
         Helper6 var294 = this;
         Helper13 var295 = var294.helper131;
         double var22 = var1;
         double var26 = var63;
         double var299 = var22 + var26;
         double var335 = var3;
         double var30 = var65;
         double var337 = var335 + var30;
         double var354 = var5;
         double var34 = var67;
         double var356 = var354 + var34;
         Helper13 var296 = var295.method200(var299, var337, var356);
         Color var301 = var13;
         Helper13 var297 = var296.method202(var301);
         int var298 = var297.method76();
         Helper6 var302 = this;
         Helper13 var303 = var302.helper131;
         double var325 = var7;
         double var348 = var63;
         double var327 = var325 + var348;
         double var350 = var9;
         double var364 = var65;
         double var352 = var350 + var364;
         double var366 = var11;
         double var36 = var67;
         double var368 = var366 + var36;
         Helper13 var304 = var303.method200(var327, var352, var368);
         Color var329 = var14;
         Helper13 var305 = var304.method202(var329);
         int var306 = var305.method76();
         Helper6 var330 = this;
         Helper13 var331 = var330.helper131;
         double var339 = var7;
         double var358 = var63;
         double var341 = var339 - var358;
         double var360 = var9;
         double var370 = var65;
         double var362 = var360 - var370;
         double var372 = var11;
         double var38 = var67;
         double var374 = var372 - var38;
         Helper13 var332 = var331.method200(var341, var362, var374);
         Color var343 = var14;
         Helper13 var333 = var332.method202(var343);
         int var334 = var333.method76();
         var191.method204(var203, var298, var306, var334);
      }
   }

   public void method104(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, double var14) {
      this.method103(var1, var3, var5, var7, var9, var11, var13, var13, var14);
   }

   public void method105(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, int var14) {
      if (var13 != null && var13.getAlpha() > 0) {
         int var23 = this.helper13.method200(var1, var3, var5).method202(var13).method76();
         int var24 = this.helper13.method200(var1, var3, var11).method202(var13).method76();
         int var25 = this.helper13.method200(var7, var3, var5).method202(var13).method76();
         int var26 = this.helper13.method200(var7, var3, var11).method202(var13).method76();
         int var27 = this.helper13.method200(var1, var9, var5).method202(var13).method76();
         int var28 = this.helper13.method200(var1, var9, var11).method202(var13).method76();
         int var29 = this.helper13.method200(var7, var9, var5).method202(var13).method76();
         int var30 = this.helper13.method200(var7, var9, var11).method202(var13).method76();
         if (var14 == 0) {
            Helper13 var149 = this.helper13;
            int var230 = var23;
            int var253 = var27;
            var149.method203(var230, var253);
            Helper13 var151 = this.helper13;
            int var231 = var24;
            int var254 = var28;
            var151.method203(var231, var254);
            Helper13 var153 = this.helper13;
            int var232 = var25;
            int var255 = var29;
            var153.method203(var232, var255);
            Helper13 var155 = this.helper13;
            int var233 = var26;
            int var256 = var30;
            var155.method203(var233, var256);
            Helper13 var157 = this.helper13;
            int var234 = var23;
            int var257 = var24;
            var157.method203(var234, var257);
            Helper13 var159 = this.helper13;
            int var235 = var25;
            int var258 = var26;
            var159.method203(var235, var258);
            Helper13 var161 = this.helper13;
            int var236 = var23;
            int var259 = var25;
            var161.method203(var236, var259);
            Helper13 var163 = this.helper13;
            int var237 = var24;
            int var260 = var26;
            var163.method203(var237, var260);
            Helper13 var165 = this.helper13;
            int var238 = var27;
            int var261 = var28;
            var165.method203(var238, var261);
            Helper13 var167 = this.helper13;
            int var239 = var29;
            int var262 = var30;
            var167.method203(var239, var262);
            Helper13 var169 = this.helper13;
            int var240 = var27;
            int var263 = var29;
            var169.method203(var240, var263);
            Helper13 var171 = this.helper13;
            int var241 = var28;
            int var264 = var30;
            var171.method203(var241, var264);
         } else {
            if (Helper7.method125(var14, (byte)32) && Helper7.method125(var14, (byte)8)) {
               Helper13 var79 = this.helper13;
               int var196 = var23;
               int var18 = var27;
               var79.method203(var196, var18);
            }

            if (Helper7.method125(var14, (byte)32) && Helper7.method125(var14, (byte)16)) {
               Helper13 var85 = this.helper13;
               int var199 = var24;
               int var242 = var28;
               var85.method203(var199, var242);
            }

            if (Helper7.method125(var14, (byte)64) && Helper7.method125(var14, (byte)8)) {
               Helper13 var91 = this.helper13;
               int var202 = var25;
               int var243 = var29;
               var91.method203(var202, var243);
            }

            if (Helper7.method125(var14, (byte)64) && Helper7.method125(var14, (byte)16)) {
               Helper13 var97 = this.helper13;
               int var205 = var26;
               int var244 = var30;
               var97.method203(var205, var244);
            }

            if (Helper7.method125(var14, (byte)32) && Helper7.method125(var14, (byte)4)) {
               Helper13 var103 = this.helper13;
               int var208 = var23;
               int var245 = var24;
               var103.method203(var208, var245);
            }

            if (Helper7.method125(var14, (byte)64) && Helper7.method125(var14, (byte)4)) {
               Helper13 var109 = this.helper13;
               int var211 = var25;
               int var246 = var26;
               var109.method203(var211, var246);
            }

            if (Helper7.method125(var14, (byte)8) && Helper7.method125(var14, (byte)4)) {
               Helper13 var115 = this.helper13;
               int var214 = var23;
               int var247 = var25;
               var115.method203(var214, var247);
            }

            if (Helper7.method125(var14, (byte)16) && Helper7.method125(var14, (byte)4)) {
               Helper13 var121 = this.helper13;
               int var217 = var24;
               int var248 = var26;
               var121.method203(var217, var248);
            }

            if (Helper7.method125(var14, (byte)32) && Helper7.method125(var14, (byte)2)) {
               Helper13 var127 = this.helper13;
               int var220 = var27;
               int var249 = var28;
               var127.method203(var220, var249);
            }

            if (Helper7.method125(var14, (byte)64) && Helper7.method125(var14, (byte)2)) {
               Helper13 var133 = this.helper13;
               int var223 = var29;
               int var250 = var30;
               var133.method203(var223, var250);
            }

            if (Helper7.method125(var14, (byte)8) && Helper7.method125(var14, (byte)2)) {
               Helper13 var139 = this.helper13;
               int var226 = var27;
               int var251 = var29;
               var139.method203(var226, var251);
            }

            if (Helper7.method125(var14, (byte)16) && Helper7.method125(var14, (byte)2)) {
               Helper13 var145 = this.helper13;
               int var229 = var28;
               int var252 = var30;
               var145.method203(var229, var252);
            }
         }

         this.helper13.execute52();
      }
   }

   public void method106(int var1, int var2, int var3, Color var4, int var5) {
      double var18 = var1;
      double var20 = var2;
      double var22 = var3;
      double var25 = var1 + 1;
      double var28 = var2 + 1;
      double var31 = var3 + 1;
      this.method105(var18, var20, var22, var25, var28, var31, var4, var5);
   }

   public void method107(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      Color var25,
      Color var26,
      Color var27,
      Color var28
   ) {
      Helper13 var47 = this.helper131;
      int var51 = this.helper131.method200(var1, var3, var5).method202(var28).method76();
      int var57 = this.helper131.method200(var7, var9, var11).method202(var25).method76();
      int var63 = this.helper131.method200(var13, var15, var17).method202(var26).method76();
      int var71 = this.helper131.method200(var19, var21, var23).method202(var27).method76();
      var47.method204(var51, var57, var63, var71);
   }

   public void method108(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      Color var25
   ) {
      this.method107(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var25, var25, var25);
   }

   public void method109(double var1, double var3, double var5, double var7, double var9, double var11, Color var13) {
      this.method108(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13);
   }

   public void method110(double var1, double var3, double var5, double var7, double var9, Color var11) {
      this.method108(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11);
   }

   public void method111(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14) {
      this.method107(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var13, var14, var14);
   }

   public void method112(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      Color var25,
      Color var26,
      LinesSidesEnum var27
   ) {
      if (var27.isFlag2023()) {
         int var55 = this.helper13.method200(var1, var3, var5).method202(var26).method76();
         int var56 = this.helper13.method200(var7, var9, var11).method202(var26).method76();
         int var57 = this.helper13.method200(var13, var15, var17).method202(var26).method76();
         int var58 = this.helper13.method200(var19, var21, var23).method202(var26).method76();
         Helper13 var81 = this.helper13;
         int var101 = var55;
         int var31 = var56;
         var81.method203(var101, var31);
         Helper13 var83 = this.helper13;
         int var102 = var56;
         int var107 = var57;
         var83.method203(var102, var107);
         Helper13 var85 = this.helper13;
         int var103 = var57;
         int var108 = var58;
         var85.method203(var103, var108);
         Helper13 var87 = this.helper13;
         int var104 = var58;
         int var109 = var55;
         var87.method203(var104, var109);
      }

      if (var27.isFlag2024()) {
         this.method108(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
      }
   }

   public void method113(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14, LinesSidesEnum var15) {
      this.method112(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var14, var15);
   }

   public void method114(double var1, double var3, double var5, double var7, double var9, Color var11, Color var12, LinesSidesEnum var13) {
      this.method112(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11, var12, var13);
   }

   public void method115(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, int var14) {
      if (var13 != null && var13.getAlpha() > 0) {
         int var24 = this.helper131.method200(var1, var3, var5).method202(var13).method76();
         int var25 = this.helper131.method200(var1, var3, var11).method202(var13).method76();
         int var26 = this.helper131.method200(var7, var3, var5).method202(var13).method76();
         int var27 = this.helper131.method200(var7, var3, var11).method202(var13).method76();
         int var28 = this.helper131.method200(var1, var9, var5).method202(var13).method76();
         int var29 = this.helper131.method200(var1, var9, var11).method202(var13).method76();
         int var30 = this.helper131.method200(var7, var9, var5).method202(var13).method76();
         int var31 = this.helper131.method200(var7, var9, var11).method202(var13).method76();
         if (var14 == 0) {
            Helper13 var76 = this.helper131;
            int var135 = var24;
            int var18 = var25;
            int var178 = var29;
            int var21 = var28;
            var76.method204(var135, var18, var178, var21);
            Helper13 var78 = this.helper131;
            int var136 = var26;
            int var153 = var30;
            int var179 = var31;
            int var190 = var27;
            var78.method204(var136, var153, var179, var190);
            Helper13 var80 = this.helper131;
            int var137 = var24;
            int var154 = var28;
            int var180 = var30;
            int var191 = var26;
            var80.method204(var137, var154, var180, var191);
            Helper13 var82 = this.helper131;
            int var138 = var25;
            int var155 = var27;
            int var181 = var31;
            int var192 = var29;
            var82.method204(var138, var155, var181, var192);
            Helper13 var84 = this.helper131;
            int var139 = var24;
            int var156 = var26;
            int var182 = var27;
            int var193 = var25;
            var84.method204(var139, var156, var182, var193);
            Helper13 var86 = this.helper131;
            int var140 = var28;
            int var157 = var29;
            int var183 = var31;
            int var194 = var30;
            var86.method204(var140, var157, var183, var194);
         } else {
            if (Helper7.method125(var14, (byte)32)) {
               Helper13 var92 = this.helper131;
               int var142 = var24;
               int var158 = var25;
               int var184 = var29;
               int var195 = var28;
               var92.method204(var142, var158, var184, var195);
            }

            if (Helper7.method125(var14, (byte)64)) {
               Helper13 var96 = this.helper131;
               int var144 = var26;
               int var159 = var30;
               int var185 = var31;
               int var196 = var27;
               var96.method204(var144, var159, var185, var196);
            }

            if (Helper7.method125(var14, (byte)8)) {
               Helper13 var100 = this.helper131;
               int var146 = var24;
               int var160 = var28;
               int var186 = var30;
               int var197 = var26;
               var100.method204(var146, var160, var186, var197);
            }

            if (Helper7.method125(var14, (byte)16)) {
               Helper13 var104 = this.helper131;
               int var148 = var25;
               int var161 = var27;
               int var187 = var31;
               int var198 = var29;
               var104.method204(var148, var161, var187, var198);
            }

            if (Helper7.method125(var14, (byte)4)) {
               Helper13 var108 = this.helper131;
               int var150 = var24;
               int var162 = var26;
               int var188 = var27;
               int var199 = var25;
               var108.method204(var150, var162, var188, var199);
            }

            if (Helper7.method125(var14, (byte)2)) {
               Helper13 var112 = this.helper131;
               int var152 = var28;
               int var163 = var29;
               int var189 = var31;
               int var200 = var30;
               var112.method204(var152, var163, var189, var200);
            }
         }

         this.helper131.execute52();
      }
   }

   public void method116(int var1, int var2, int var3, Color var4, int var5) {
      double var18 = var1;
      double var20 = var2;
      double var22 = var3;
      double var25 = var1 + 1;
      double var28 = var2 + 1;
      double var31 = var3 + 1;
      this.method115(var18, var20, var22, var25, var28, var31, var4, var5);
   }

   public void method117(
      double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14, LinesSidesEnum var15, int var16
   ) {
      if (var15.isFlag2023()) {
         this.method105(var1, var3, var5, var7, var9, var11, var14, var16);
      }

      if (var15.isFlag2024()) {
         this.method115(var1, var3, var5, var7, var9, var11, var13, var16);
      }
   }

   public void method118(BlockPos var1, Color var2, Color var3, LinesSidesEnum var4) {
      double var20 = var1.getX();
      double var23 = var1.getY();
      double var26 = var1.getZ();
      double var30 = var1.getX() + 1;
      double var34 = var1.getY() + 1;
      double var38 = var1.getZ() + 1;
      this.method117(var20, var23, var26, var30, var34, var38, var2, var3, var4, 0);
   }

   public void method119(Box var1, Color var2, Color var3, LinesSidesEnum var4, int var5) {
      double var17 = var1.minX;
      double var19 = var1.minY;
      double var21 = var1.minZ;
      double var23 = var1.maxX;
      double var25 = var1.maxY;
      double var27 = var1.maxZ;
      this.method117(var17, var19, var21, var23, var25, var27, var2, var3, var4, var5);
   }

   public void method120(double var1, double var3, double var5, double var7, double var9, double var11, Color var13, Color var14, LinesSidesEnum var15) {
      this.method117(var1, var3, var5, var7, var9, var11, var13, var14, var15, 0);
   }

   public void method121(Box var1, Color var2, Color var3, LinesSidesEnum var4) {
      this.method119(var1, var2, var3, var4, 0);
   }

   public void method122(Box var1, LinesSidesEnum var2, Color var3, Color var4) {
      double var31 = var1.minX;
      double var33 = var1.minY;
      double var35 = var1.minZ;
      double var37 = var1.maxX;
      double var39 = var1.maxY;
      double var41 = var1.maxZ;
      if (var2.isFlag2023()) {
         double var6 = var31;
         double var8 = var33;
         double var10 = var35;
         double var12 = var31;
         double var14 = var39;
         double var16 = var35;
         this.method101(var6, var8, var10, var12, var14, var16, var4, var3);
         double var82 = var31;
         double var116 = var33;
         double var150 = var41;
         double var184 = var31;
         double var218 = var39;
         double var252 = var41;
         this.method101(var82, var116, var150, var184, var218, var252, var4, var3);
         double var84 = var37;
         double var118 = var33;
         double var152 = var35;
         double var186 = var37;
         double var220 = var39;
         double var254 = var35;
         this.method101(var84, var118, var152, var186, var220, var254, var4, var3);
         double var86 = var37;
         double var120 = var33;
         double var154 = var41;
         double var188 = var37;
         double var222 = var39;
         double var256 = var41;
         this.method101(var86, var120, var154, var188, var222, var256, var4, var3);
         double var88 = var31;
         double var122 = var33;
         double var156 = var35;
         double var190 = var37;
         double var224 = var33;
         double var258 = var35;
         this.method102(var88, var122, var156, var190, var224, var258, var4);
         double var90 = var31;
         double var124 = var39;
         double var158 = var35;
         double var192 = var37;
         double var226 = var39;
         double var260 = var35;
         this.method102(var90, var124, var158, var192, var226, var260, var3);
         double var92 = var31;
         double var126 = var33;
         double var160 = var41;
         double var194 = var37;
         double var228 = var33;
         double var262 = var41;
         this.method102(var92, var126, var160, var194, var228, var262, var4);
         double var94 = var31;
         double var128 = var39;
         double var162 = var41;
         double var196 = var37;
         double var230 = var39;
         double var264 = var41;
         this.method102(var94, var128, var162, var196, var230, var264, var3);
         double var96 = var31;
         double var130 = var33;
         double var164 = var35;
         double var198 = var31;
         double var232 = var33;
         double var266 = var41;
         this.method102(var96, var130, var164, var198, var232, var266, var4);
         double var98 = var31;
         double var132 = var39;
         double var166 = var35;
         double var200 = var31;
         double var234 = var39;
         double var268 = var41;
         this.method102(var98, var132, var166, var200, var234, var268, var3);
         double var100 = var37;
         double var134 = var33;
         double var168 = var35;
         double var202 = var37;
         double var236 = var33;
         double var270 = var41;
         this.method102(var100, var134, var168, var202, var236, var270, var4);
         double var102 = var37;
         double var136 = var39;
         double var170 = var35;
         double var204 = var37;
         double var238 = var39;
         double var272 = var41;
         this.method102(var102, var136, var170, var204, var238, var272, var3);
      }

      if (var2.isFlag2024()) {
         double var104 = var31;
         double var138 = var39;
         double var172 = var35;
         double var206 = var31;
         double var240 = var39;
         double var274 = var41;
         double var297 = var37;
         double var20 = var39;
         double var22 = var41;
         double var24 = var37;
         double var26 = var39;
         double var28 = var35;
         this.method108(var104, var138, var172, var206, var240, var274, var297, var20, var22, var24, var26, var28, var3);
         double var106 = var31;
         double var140 = var33;
         double var174 = var35;
         double var208 = var31;
         double var242 = var33;
         double var276 = var41;
         double var299 = var37;
         double var312 = var33;
         double var314 = var41;
         double var316 = var37;
         double var318 = var33;
         double var320 = var35;
         this.method108(var106, var140, var174, var208, var242, var276, var299, var312, var314, var316, var318, var320, var4);
         double var108 = var31;
         double var142 = var33;
         double var176 = var35;
         double var210 = var37;
         double var244 = var39;
         double var278 = var35;
         this.method111(var108, var142, var176, var210, var244, var278, var3, var4);
         double var110 = var31;
         double var144 = var33;
         double var178 = var41;
         double var212 = var37;
         double var246 = var39;
         double var280 = var41;
         this.method111(var110, var144, var178, var212, var246, var280, var3, var4);
         double var112 = var31;
         double var146 = var33;
         double var180 = var35;
         double var214 = var31;
         double var248 = var39;
         double var282 = var41;
         this.method111(var112, var146, var180, var214, var248, var282, var3, var4);
         double var114 = var37;
         double var148 = var33;
         double var182 = var35;
         double var216 = var37;
         double var250 = var39;
         double var284 = var41;
         this.method111(var114, var148, var182, var216, var250, var284, var3, var4);
      }
   }
}
