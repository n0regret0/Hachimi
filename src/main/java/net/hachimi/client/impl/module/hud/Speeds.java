package net.hachimi.client.impl.module.hud;

import java.text.DecimalFormat;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.KMHBPSEnum2;
import net.hachimi.client.api.module.InfoHud;
import net.hachimi.client.impl.module.Timer;
import net.hachimi.client.util.Helper98;
import net.minecraft.util.math.Vec3d;

public class Speeds extends InfoHud {
   Config<KMHBPSEnum2> x;
   Config<Boolean> w;
   Config<Boolean> v;
   private final DecimalFormat u;
   Vec3d t;
   Vec3d s;
   final Helper98 r;

   public Speeds() {
      super("Speeds", "");
      KMHBPSEnum2 var45 = KMHBPSEnum2.K_M_H;
      KMHBPSEnum2[] var54 = KMHBPSEnum2.values();
      EnumConfig var24 = new EnumConfig<>("Speed", "Displays the current movement speed of the player", var45, var54);
      Config var16 = this.register(var24);
      this.x = var16;
      Boolean var49 = true;
      BooleanConfig var25 = new BooleanConfig("Correct", "Display real speed", var49);
      Config var18 = this.register(var25);
      this.w = var18;
      Boolean var53 = false;
      BooleanConfig var26 = new BooleanConfig("WithY", "With y speed", var53);
      Config var20 = this.register(var26);
      this.v = var20;
      DecimalFormat var21 = new DecimalFormat("0.0#");
      this.u = var21;
      Helper98 var22 = new Helper98();
      this.r = var22;
   }

   @Override
   public void execute59() {
      double var10;
      if (this.w.getValue()) {
         Helper98 var102 = this.r;
         Integer var188 = 500;
         if (var102.method1912(var188)) {
            Vec3d var190 = this.s;
            this.t = var190;
            Vec3d var193 = MINECRAFTCLIENT.player.getPos();
            this.s = var193;
            this.r.execute1919();
         }

         if (this.t != null) {
            if (this.s != null) {
               double var114 = this.t.getX();
               double var257 = this.s.getX();
               double var333 = (var114 - var257) / 10.0;
               double var122 = this.t.getY();
               double var263 = this.s.getY();
               double var126 = (var122 - var263) / 10.0;
               byte var272;
               if (this.v.getValue()) {
                  var272 = 1;
               } else {
                  var272 = 0;
               }

               double var273 = var272;
               double var339 = var126 * var273;
               double var132 = this.t.getZ();
               double var277 = this.s.getZ();
               double var345 = (var132 - var277) / 10.0;
               Object var140 = this.x.getValue();
               KMHBPSEnum2 var194 = KMHBPSEnum2.K_M_H;
               if (var140 == var194) {
                  double var141 = var333;
                  double var281 = var333;
                  double var143 = var141 * var281;
                  double var283 = var345;
                  double var319 = var345;
                  double var285 = var283 * var319;
                  double var145 = var143 + var285;
                  double var287 = var339;
                  double var321 = var339;
                  double var289 = var287 * var321;
                  var10 = Math.sqrt(var145 + var289) / 1000.0 / 1.388888888888889E-5;
               } else {
                  double var335 = var333 * 20.0;
                  double var341 = var339 * 20.0;
                  double var347 = var345 * 20.0;
                  double var167 = var335;
                  double var301 = var335;
                  double var169 = var167 * var301;
                  double var303 = var347;
                  double var323 = var347;
                  double var305 = var303 * var323;
                  double var171 = var169 + var305;
                  double var307 = var341;
                  double var325 = var341;
                  double var309 = var307 * var325;
                  var10 = Math.abs(Math.sqrt(var171 + var309));
               }
            } else {
               double var179 = 0.0;
               var10 = var179;
            }
         } else {
            double var349 = 0.0;
            var10 = var349;
         }
      } else {
         double var25 = MINECRAFTCLIENT.player.getX();
         double var196 = MINECRAFTCLIENT.player.prevX;
         double var12 = var25 - var196;
         double var31 = MINECRAFTCLIENT.player.getY();
         double var200 = MINECRAFTCLIENT.player.prevY;
         double var33 = var31 - var200;
         byte var254;
         if (this.v.getValue()) {
            var254 = 1;
         } else {
            var254 = 0;
         }

         double var207 = var254;
         double var14 = var33 * var207;
         double var39 = MINECRAFTCLIENT.player.getZ();
         double var211 = MINECRAFTCLIENT.player.prevZ;
         double var16 = var39 - var211;
         float var47;
         if (Timer.getTimerModule1346() != null && Timer.getTimerModule1346().isFlag84()) {
            var47 = Timer.getTimerModule1346().method137();
         } else {
            var47 = 1.0F;
         }

         float var18 = var47;
         Object var50 = this.x.getValue();
         KMHBPSEnum2 var2 = KMHBPSEnum2.K_M_H;
         if (var50 == var2) {
            double var85 = var12;
            double var237 = var12;
            double var87 = var85 * var237;
            double var239 = var16;
            double var315 = var16;
            double var241 = var239 * var315;
            double var89 = var87 + var241;
            double var243 = var14;
            double var317 = var14;
            double var245 = var243 * var317;
            double var97 = Math.sqrt(var89 + var245) / 1000.0 / 1.388888888888889E-5;
            double var252 = var18;
            var10 = var97 * var252;
         } else {
            double var330 = var12 * 20.0;
            double var337 = var14 * 20.0;
            double var343 = var16 * 20.0;
            double var63 = var330;
            double var219 = var330;
            double var65 = var63 * var219;
            double var221 = var343;
            double var5 = var343;
            double var223 = var221 * var5;
            double var67 = var65 + var223;
            double var225 = var337;
            double var311 = var337;
            double var227 = var225 * var311;
            double var73 = Math.abs(Math.sqrt(var67 + var227));
            double var230 = var18;
            var10 = var73 * var230;
         }
      }

      Object var79 = this.x.getValue();
      KMHBPSEnum2 var181 = KMHBPSEnum2.K_M_H;
      String var81;
      if (var79 == var181) {
         var81 = "km/h";
      } else {
         var81 = "b/s";
      }

      String var332 = var81;
      Object[] var235 = new Object[2];
      DecimalFormat var327 = this.u;
      double var8 = var10;
      String var328 = var327.format(var8);
      var235[0] = var328;
      String var329 = var332;
      var235[1] = var329;
      String var185 = String.format("Speed §f%s%s", var235);
      this.string14 = var185;
      super.execute59();
   }
}
