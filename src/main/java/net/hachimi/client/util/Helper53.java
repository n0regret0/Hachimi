package net.hachimi.client.util;

import java.awt.Color;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.SLIDERFADEEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.module.AutoCrystal;
import net.hachimi.client.impl.module.PhantomView;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Helper53 {
   public Vec3d vec3d;
   public Vec3d vec3d1;
   public double doubleVal = 0.0;

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      AutoCrystal var17 = AutoCrystal.getAutoCrystalModule1001();
      if (var17 != null) {
         if (var17.isFlag84()) {
            SLIDERFADEEnum var18 = var17.config59.getValue();
            if (var18.isFlag1104()) {
               if (var18.isFlag1106()) {
                  Iterator var601 = var17.map.entrySet().iterator();

                  label154:
                  while (var601.hasNext()) {
                     Entry var605 = (Entry)var601.next();
                     BlockPos var185 = (BlockPos)var605.getKey();
                     BlockPos var423 = var17.x;
                     if (!var185.equals(var423)) {
                        if (((Animation)var605.getValue()).method2029() > 0.0) {
                           Entry var232 = var605;
                           Object var233 = var232.getKey();
                           BlockPos var234 = (BlockPos)var233;
                           BlockPos var609 = var234;
                           Entry var235 = var605;
                           Object var236 = var235.getValue();
                           Animation var237 = (Animation)var236;
                           double var238 = var237.method2029();
                           double var611 = var238;

                           while (true) {
                              ((Animation)var605.getValue()).setValue2027(false);
                              double var248 = var17.config62.getValue().getAlpha();
                              double var495 = ((Animation)var605.getValue()).method2029();
                              int var615 = (int)(var248 * var495);
                              double var258 = var17.config61.getValue().getAlpha();
                              double var500 = ((Animation)var605.getValue()).method2029();
                              int var617 = (int)(var258 * var500);
                              Color var266 = var17.config62.getValue();
                              int var431 = var615;
                              Color var26 = SaturationOutOfRangeHelper.method1994(var266, var431);
                              Color var271 = var17.config61.getValue();
                              int var432 = var617;
                              Color var27 = SaturationOutOfRangeHelper.method1994(var271, var432);
                              LinesSidesEnum var28 = var17.config60.getValue();
                              MatrixStack var278 = var1.getMatrixStack135();
                              BlockPos var435 = (BlockPos)var605.getKey();
                              Color var502 = var26;
                              Color var537 = var27;
                              LinesSidesEnum var543 = var28;
                              method1099(var278, var435, var502, var537, var543);

                              BlockPos var330;
                              BlockPos var450;
                              do {
                                 if (!var601.hasNext()) {
                                    if (var17.config69.getValue() && var609 != null) {
                                       StringBuilder var287 = new StringBuilder();
                                       StringBuilder var29 = var287;
                                       if (var17.config70.getValue()) {
                                          StringBuilder var293 = var29;
                                          double var439 = Helper91.method1879(var17.w, 1);
                                          StringBuilder var294 = var293.append(var439);
                                       }

                                       if (var17.config70.getValue() && var17.config71.getValue()) {
                                          StringBuilder var306 = var29.append("/");
                                       }

                                       if (var17.config71.getValue()) {
                                          StringBuilder var312 = var29;
                                          double var446 = Helper91.method1879(var17.v, 1);
                                          StringBuilder var313 = var312.append(var446);
                                       }

                                       Vec3d var30 = var609.toCenterPos();
                                       double var504 = var611;
                                       int var31 = method1103((int)(255.0 * var504)).getRGB();
                                       String var324 = var29.toString();
                                       Vec3d var448 = var30;
                                       int var506 = var31;
                                       Helper12.method176(var324, var448, var506);
                                    }
                                    break label154;
                                 }

                                 var605 = (Entry)var601.next();
                                 var330 = (BlockPos)var605.getKey();
                                 var450 = var17.x;
                              } while (var330.equals(var450));

                              double var335 = ((Animation)var605.getValue()).method2029();
                              double var507 = var611;
                              if (var335 > var507) {
                                 var232 = var605;
                                 var233 = var232.getKey();
                                 var234 = (BlockPos)var233;
                                 var609 = var234;
                                 var235 = var605;
                                 var236 = var235.getValue();
                                 var237 = (Animation)var236;
                                 var238 = var237.method2029();
                                 var611 = var238;
                              }
                           }
                        }

                        ((Animation)var605.getValue()).setValue2027(false);
                        double var201 = var17.config62.getValue().getAlpha();
                        double var484 = ((Animation)var605.getValue()).method2029();
                        int var608 = (int)(var201 * var484);
                        double var211 = var17.config61.getValue().getAlpha();
                        double var489 = ((Animation)var605.getValue()).method2029();
                        int var610 = (int)(var211 * var489);
                        Color var219 = var17.config62.getValue();
                        int var425 = var608;
                        Color var613 = SaturationOutOfRangeHelper.method1994(var219, var425);
                        Color var224 = var17.config61.getValue();
                        int var426 = var610;
                        Color var614 = SaturationOutOfRangeHelper.method1994(var224, var426);
                        LinesSidesEnum var616 = var17.config60.getValue();
                        MatrixStack var231 = var1.getMatrixStack135();
                        BlockPos var429 = (BlockPos)var605.getKey();
                        Color var491 = var613;
                        Color var536 = var614;
                        LinesSidesEnum var542 = var616;
                        method1099(var231, var429, var491, var536, var542);
                     }
                  }
               } else if (var18.isFlag1105()) {
                  BlockPos var19 = var17.x;
                  if (var19 != null) {
                     Vec3d var340 = var19.toCenterPos();
                     this.vec3d = var340;
                  }

                  if (this.vec3d == null) {
                     return;
                  }

                  if (var17.config67.getValue() >= 1.0) {
                     Helper53 var58 = this;
                     Interface31 var342 = var17.interface31;
                     Long var463 = (long)(var17.config66.getValue() * 1000.0);
                     double var451;
                     if (var342.method1912(var463)) {
                        var451 = 0.0;
                     } else {
                        var451 = 0.5;
                     }

                     var58.doubleVal = var451;
                  } else {
                     Interface31 var170 = var17.interface31;
                     Long var416 = (long)(var17.config66.getValue() * 1000.0);
                     double var338;
                     if (var170.method1912(var416)) {
                        var338 = 0.0;
                     } else {
                        var338 = 0.5;
                     }

                     double var606 = var338;
                     double var418 = this.doubleVal;
                     double var534 = var606;
                     double var559 = var17.config67.getValue() / 10.0;
                     double var420 = PhantomView.method130(var418, var534, var559);
                     this.doubleVal = var420;
                  }

                  if (this.doubleVal == 0.0) {
                     Object var405 = null;
                     this.vec3d1 = (Vec3d)var405;
                     return;
                  }

                  if (this.vec3d1 != null) {
                     if (!(var17.config65.getValue() >= 1.0)) {
                        double var510 = this.vec3d1.x;
                        double var545 = this.vec3d.x;
                        double var566 = var17.config65.getValue() / 10.0;
                        double var512 = PhantomView.method130(var510, var545, var566);
                        double var549 = this.vec3d1.y;
                        double var570 = this.vec3d.y;
                        double var586 = var17.config65.getValue() / 10.0;
                        double var551 = PhantomView.method130(var549, var570, var586);
                        double var574 = this.vec3d1.z;
                        double var590 = this.vec3d.z;
                        double var598 = var17.config65.getValue() / 10.0;
                        double var576 = PhantomView.method130(var574, var590, var598);
                        Vec3d var344 = new Vec3d(var512, var551, var576);
                        this.vec3d1 = var344;
                     } else {
                        Helper53 var167 = this;
                        Helper53 var403 = this;
                        Vec3d var404 = var403.vec3d;
                        var167.vec3d1 = var404;
                     }
                  } else {
                     Helper53 var618 = this;
                     Helper53 var626 = this;
                     Vec3d var627 = var626.vec3d;
                     var618.vec3d1 = var627;
                  }

                  Vec3d var469 = this.vec3d1;
                  Vec3d var515 = this.vec3d1;
                  Box var73 = new Box(var469, var515);
                  Box var20 = var73;
                  Box var603;
                  if (var17.config64.getValue()) {
                     Box var79 = var20;
                     double var346 = this.doubleVal;
                     var603 = var79.expand(var346);
                  } else {
                     var603 = var20.expand(0.5);
                  }

                  Color var84 = var17.config62.getValue();
                  double var353 = var17.config62.getValue().getAlpha();
                  double var517 = this.doubleVal;
                  int var359 = (int)(var353 * var517 * 2.0);
                  Color var21 = SaturationOutOfRangeHelper.method1994(var84, var359);
                  Color var89 = var17.config61.getValue();
                  double var365 = var17.config61.getValue().getAlpha();
                  double var522 = this.doubleVal;
                  int var371 = (int)(var365 * var522 * 2.0);
                  Color var22 = SaturationOutOfRangeHelper.method1994(var89, var371);
                  LinesSidesEnum var23 = var17.config60.getValue();
                  MatrixStack var96 = var1.getMatrixStack135();
                  Box var372 = var603;
                  Color var470 = var21;
                  Color var526 = var22;
                  LinesSidesEnum var541 = var23;
                  method1100(var96, var372, var470, var526, var541);
                  if (var17.config69.getValue() && this.vec3d1 != null) {
                     Interface31 var105 = var17.interface31;
                     Long var383 = (long)(var17.config66.getValue() * 1000.0);
                     if (!var105.method1912(var383)) {
                        StringBuilder var107 = new StringBuilder();
                        StringBuilder var24 = var107;
                        if (var17.config70.getValue()) {
                           StringBuilder var113 = var24;
                           double var387 = Helper91.method1879(var17.w, 1);
                           StringBuilder var114 = var113.append(var387);
                        }

                        if (var17.config70.getValue() && var17.config71.getValue()) {
                           StringBuilder var126 = var24.append("/");
                        }

                        if (var17.config71.getValue()) {
                           StringBuilder var132 = var24;
                           double var394 = Helper91.method1879(var17.v, 1);
                           StringBuilder var133 = var132.append(var394);
                        }

                        double var473 = this.doubleVal;
                        int var25 = method1103((int)(255.0 * var473 * 2.0)).getRGB();
                        String var144 = var24.toString();
                        Vec3d var397 = this.vec3d1;
                        int var477 = var25;
                        Helper12.method176(var144, var397, var477);
                     }
                  }
               }
            }

            if (var18.isFlag1106()) {
               boolean var151 = var17.map.entrySet().removeIf(Helper53::method1101);
               if (var17.x != null && var17.isFlag767()) {
                  Animation var602 = method1102(var17.config68.getValue().floatValue());
                  Map var163 = var17.map;
                  BlockPos var400 = var17.x;
                  Animation var478 = var602;
                  Object var164 = var163.put(var400, var478);
               }
            }
         }
      }
   }

   private static void method1099(MatrixStack var0, BlockPos var1, Color var2, Color var3, LinesSidesEnum var4) {
      Box var6 = new Box(var1);
      method1100(var0, var6, var2, var3, var4);
   }

   private static void method1100(MatrixStack var0, Box var1, Color var2, Color var3, LinesSidesEnum var4) {
      boolean var11 = var4.isFlag2023();
      boolean var12 = var4.isFlag2024();
      Helper117.method157(var0, var1, var2, var3, var11, var12);
   }

   static boolean method1101(Entry<BlockPos, Animation> var0) {
      boolean var9;
      if (var0.getValue().method2029() == 0.0) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   private static Animation method1102(float var0) {
      return new Animation(true, var0);
   }

   private static Color method1103(int var0) {
      int var10 = Math.clamp(var0, 0, 255);
      return new Color(255, 255, 255, var10);
   }
}
