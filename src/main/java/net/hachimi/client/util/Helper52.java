package net.hachimi.client.util;

import java.awt.Color;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.module.AutoAnchor;
import net.hachimi.client.impl.module.PhantomView;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Helper52 {
   public Vec3d vec3d;
   public Vec3d vec3d1;
   public double doubleVal = 0.0;

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      AutoAnchor var18 = AutoAnchor.getAutoAnchorModule995();
      if (var18 != null) {
         if (var18.isFlag84()) {
            if (var18.k.getValue()) {
               BlockPos var19 = var18.blockPos;
               if (var19 != null) {
                  Vec3d var146 = var19.toCenterPos();
                  this.vec3d = var146;
               }

               if (this.vec3d == null) {
                  return;
               }

               if (var18.c.getValue() >= 1.0) {
                  Helper52 var143 = this;
                  Interface31 var223 = var18.interface3117;
                  Long var251 = (long)(var18.d.getValue() * 1000.0);
                  double var225;
                  if (var223.method1912(var251)) {
                     var225 = 0.0;
                  } else {
                     var225 = 0.5;
                  }

                  var143.doubleVal = var225;
               } else {
                  Interface31 var49 = var18.interface3117;
                  Long var157 = (long)(var18.d.getValue() * 1000.0);
                  double var144;
                  if (var49.method1912(var157)) {
                     var144 = 0.0;
                  } else {
                     var144 = 0.5;
                  }

                  double var21 = var144;
                  double var159 = this.doubleVal;
                  double var252 = var21;
                  double var285 = var18.c.getValue() / 10.0;
                  double var161 = PhantomView.method130(var159, var252, var285);
                  this.doubleVal = var161;
               }

               if (this.doubleVal == 0.0) {
                  Object var163 = null;
                  this.vec3d1 = (Vec3d)var163;
                  return;
               }

               if (this.vec3d1 != null && !(var18.e.getValue() >= 1.0)) {
                  double var274 = this.vec3d1.x;
                  double var289 = this.vec3d.x;
                  double var303 = var18.e.getValue() / 10.0;
                  double var276 = PhantomView.method130(var274, var289, var303);
                  double var293 = this.vec3d1.y;
                  double var307 = this.vec3d.y;
                  double var321 = var18.e.getValue() / 10.0;
                  double var295 = PhantomView.method130(var293, var307, var321);
                  double var311 = this.vec3d1.z;
                  double var325 = this.vec3d.z;
                  double var333 = var18.e.getValue() / 10.0;
                  double var313 = PhantomView.method130(var311, var325, var333);
                  Vec3d var221 = new Vec3d(var276, var295, var313);
                  this.vec3d1 = var221;
               } else {
                  Vec3d var165 = this.vec3d;
                  this.vec3d1 = var165;
               }

               Vec3d var232 = this.vec3d1;
               Vec3d var255 = this.vec3d1;
               Box var68 = new Box(var232, var255);
               Box var335 = var68;
               Box var336;
               if (var18.f.getValue()) {
                  Box var74 = var335;
                  double var167 = this.doubleVal;
                  var336 = var74.expand(var167);
               } else {
                  var336 = var335.expand(0.5);
               }

               Color var79 = var18.h.getValue();
               double var174 = var18.h.getValue().getAlpha();
               double var257 = this.doubleVal;
               int var180 = (int)(var174 * var257 * 2.0);
               Color var337 = SaturationOutOfRangeHelper.method1994(var79, var180);
               Color var84 = var18.i.getValue();
               double var186 = var18.i.getValue().getAlpha();
               double var262 = this.doubleVal;
               int var192 = (int)(var186 * var262 * 2.0);
               Color var23 = SaturationOutOfRangeHelper.method1994(var84, var192);
               LinesSidesEnum var24 = var18.j.getValue();
               MatrixStack var91 = var1.getMatrixStack135();
               Box var193 = var336;
               Color var233 = var337;
               Color var266 = var23;
               LinesSidesEnum var8 = var24;
               method999(var91, var193, var233, var266, var8);
               if (var18.b.getValue() && this.vec3d1 != null) {
                  Interface31 var100 = var18.interface3117;
                  Long var204 = (long)(var18.d.getValue() * 1000.0);
                  if (!var100.method1912(var204)) {
                     StringBuilder var102 = new StringBuilder();
                     StringBuilder var25 = var102;
                     if (var18.a.getValue()) {
                        StringBuilder var108 = var25;
                        double var208 = Helper91.method1879(var18.doubleVal, 1);
                        StringBuilder var109 = var108.append(var208);
                     }

                     if (var18.a.getValue() && var18.config16.getValue()) {
                        StringBuilder var121 = var25.append("/");
                     }

                     if (var18.config16.getValue()) {
                        StringBuilder var127 = var25;
                        double var215 = Helper91.method1879(var18.doubleVal18, 1);
                        StringBuilder var128 = var127.append(var215);
                     }

                     double var236 = this.doubleVal;
                     int var26 = method1000((int)(255.0 * var236 * 2.0)).getRGB();
                     String var139 = var25.toString();
                     Vec3d var218 = this.vec3d1;
                     int var240 = var26;
                     Helper12.method176(var139, var218, var240);
                  }
               }
            }
         }
      }
   }

   private static void method999(MatrixStack var0, Box var1, Color var2, Color var3, LinesSidesEnum var4) {
      boolean var11 = var4.isFlag2023();
      boolean var12 = var4.isFlag2024();
      Helper117.method157(var0, var1, var2, var3, var11, var12);
   }

   private static Color method1000(int var0) {
      int var10 = Math.clamp(var0, 0, 255);
      return new Color(255, 255, 255, var10);
   }
}
