package net.hachimi.client.util;

import java.awt.Color;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.enums.FadeShrinkEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.impl.module.PlaceEcho;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class Helper78 {
   public final Helper98 helper98;
   public final Helper98 helper981;
   public final BlockPos blockPos;
   public boolean flag;
   final PlaceEcho placeEchoModule;

   public Helper78(PlaceEcho var1, BlockPos var2) {
      this.placeEchoModule = var1;
      Helper98 var10 = new Helper98();
      this.helper98 = var10;
      Helper98 var11 = new Helper98();
      this.helper981 = var11;
      this.flag = true;
      this.blockPos = var2;
   }

   public boolean method1727(Helper6 var1) {
      double var100;
      label38: {
         label37: {
            long var7;
            long var9;
            if (this.flag) {
               if (!this.placeEchoModule.config7.getValue()) {
                  ClientWorld var29 = Interface30.MINECRAFTCLIENT.world;
                  BlockPos var102 = this.blockPos;
                  if (var29.isAir(var102)) {
                     Helper98 var32 = this.helper981;
                     Number var107 = this.placeEchoModule.config8.getValue();
                     if (var32.method1912(var107)) {
                        return true;
                     }

                     this.helper98.execute1919();
                     BlockPos var164 = this.blockPos;
                     Box var108 = new Box(var164);
                     Color var146 = this.placeEchoModule.config13.getValue();
                     Color var169 = this.placeEchoModule.config12.getValue();
                     LinesSidesEnum var184 = this.placeEchoModule.config9.getValue();
                     var1.method119(var108, var146, var169, var184, 0);
                     return false;
                  }

                  Helper78 var39 = this;
                  boolean var109 = false;
                  var39.flag = var109;
                  Helper78 var40 = this;
                  Helper98 var41 = var40.helper98;
                  var41.execute1919();
               } else {
                  Helper78 var202 = this;
                  boolean var217 = false;
                  var202.flag = var217;
                  Helper78 var203 = this;
                  Helper98 var204 = var203.helper98;
                  var204.execute1919();
               }

               Helper78 var42 = this;
               Helper98 var43 = var42.helper98;
               long var44 = var43.method1914();
               var7 = var44;
               Helper78 var46 = this;
               PlaceEcho var47 = var46.placeEchoModule;
               Config var48 = var47.config6;
               Object var49 = var48.getValue();
               Integer var50 = (Integer)var49;
               int var51 = var50;
               long var52 = var51;
               var9 = var52;
               long var54 = var9;
               long var147 = 0L;
               long var219;
               int var56 = (var219 = var54 - var147) == 0L ? 0 : (var219 < 0L ? -1 : 1);
               if (var56 <= 0) {
                  break label37;
               }
            } else {
               Helper78 var205 = this;
               Helper98 var206 = var205.helper98;
               long var207 = var206.method1914();
               var7 = var207;
               Helper78 var208 = this;
               PlaceEcho var209 = var208.placeEchoModule;
               Config var210 = var209.config6;
               Object var211 = var210.getValue();
               Integer var212 = (Integer)var211;
               int var213 = var212;
               long var214 = var213;
               var9 = var214;
               long var215 = var9;
               long var218 = 0L;
               long var220;
               int var216 = (var220 = var215 - var218) == 0L ? 0 : (var220 < 0L ? -1 : 1);
               if (var216 <= 0) {
                  break label37;
               }
            }

            double var151 = var7;
            double var187 = var9;
            double var153 = var151 / var187;
            var100 = Math.min(1.0, var153);
            break label38;
         }

         var100 = 1.0;
      }

      double var11 = var100;
      LINEARSINEINEnum var63 = this.placeEchoModule.config1.getValue();
      double var110 = var11;
      double var13 = var63.ease(var110);
      if (var13 >= 1.0) {
         return true;
      }

      BlockPos var158 = this.blockPos;
      Box var69 = new Box(var158);
      Box var15 = var69;
      double var159 = var13;
      double var16 = 1.0 - var159;
      Object var77 = this.placeEchoModule.config2.getValue();
      FadeShrinkEnum var112 = FadeShrinkEnum.Shrink;
      if (var77 == var112) {
         double var161 = var13;
         double var18 = 0.5 * var161;
         Box var82 = var15;
         double var113 = var18;
         double var170 = var18;
         double var194 = var18;
         Box var83 = var82.shrink(var113, var170, var194);
         double var117 = -var18;
         double var174 = -var18;
         double var198 = -var18;
         var15 = var83.shrink(var117, var174, var198);
      }

      Color var89 = this.placeEchoModule.config11.getValue();
      double var125 = this.placeEchoModule.config11.getValue().getAlpha();
      double var176 = var16;
      int var129 = (int)(var125 * var176);
      Color var201 = SaturationOutOfRangeHelper.method1994(var89, var129);
      Color var95 = this.placeEchoModule.config10.getValue();
      double var136 = this.placeEchoModule.config10.getValue().getAlpha();
      double var178 = var16;
      int var140 = (int)(var136 * var178);
      Color var20 = SaturationOutOfRangeHelper.method1994(var95, var140);
      Box var141 = var15;
      Color var163 = var201;
      Color var180 = var20;
      LinesSidesEnum var193 = this.placeEchoModule.config9.getValue();
      var1.method119(var141, var163, var180, var193, 0);
      return false;
   }
}
