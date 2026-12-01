package net.hachimi.client.impl.module.hud;

import java.awt.Color;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.LEFTMIDDLEEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.LeftRightEnum2;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.impl.gui.screen.HUDScreen;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper122;
import net.hachimi.client.util.Helper48;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class Notification extends Hud {
   public static Notification notificationModule;
   private final List<Helper48> list;
   final Helper122 helper1222;
   Config<Boolean> config13;
   Config<LeftRightEnum2> config14;
   double z;
   double y;
   double x;
   float w;
   float v;
   LINEARSINEINEnum u;

   public Notification() {
      super("Notification", "Notification");
      CopyOnWriteArrayList var26 = new CopyOnWriteArrayList();
      this.list = var26;
      Helper122 var27 = new Helper122();
      this.helper1222 = var27;
      Boolean var59 = true;
      BooleanConfig var46 = new BooleanConfig("OnChat", "Client messages", var59);
      Config var29 = this.register(var46);
      this.config13 = var29;
      LeftRightEnum2 var61 = LeftRightEnum2.Auto;
      LeftRightEnum2[] var62 = LeftRightEnum2.values();
      EnumConfig var47 = new EnumConfig<>("X-Location", "", var61, var62);
      Config var31 = this.register(var47);
      this.config14 = var31;
      this.z = 300.0;
      this.y = 200.0;
      this.x = 2000.0;
      LINEARSINEINEnum var38 = LINEARSINEINEnum.CUBIC_IN_OUT;
      this.u = var38;
      notificationModule = this;
      this.execute52();
      Config var20 = this.config1;
      Float var40 = 0.0F;
      var20.setValue(var40);
      Config var22 = this.config2;
      Float var42 = 10.0F;
      var22.setValue(var42);
      Config var24 = this.config6;
      LEFTMIDDLEEnum var43 = LEFTMIDDLEEnum.MIDDLE;
      var24.setValue(var43);
   }

   public static Notification getNotificationModule911() {
      return notificationModule;
   }

   @Override
   public void onDisable() {
      this.list.clear();
   }

   public void method546(String var1, int var2) {
      if (this.isFlag84()) {
         if (var2 != 0) {
            for (Helper48 var8 : this.list) {
               if (var8.intVal == var2) {
                  var8.flag1 = true;
               }
            }
         }

         List var23 = this.list;
         Helper48 var26 = new Helper48(var1, var2);
         boolean var24 = var23.add(var26);
      }
   }

   public static void method912(String var0, boolean var1) {
      if (notificationModule != null && notificationModule.isFlag84()) {
         String var12;
         if (var1) {
            var12 = "§a[+] §f";
         } else {
            var12 = "§c[-] §f";
         }

         String var5 = var12;
         Notification var10 = notificationModule;
         String var14 = var5 + var0;
         int var18 = var0.hashCode();
         var10.method546(var14, var18);
      }
   }

   public static void setValue913(String var0) {
      if (notificationModule != null && notificationModule.isFlag84()) {
         notificationModule.method546(var0, 0);
      }
   }

   public boolean isFlag764() {
      return this.config13.getValue();
   }

   @Override
   public void execute59() {
      this.v = 0.0F;
      this.w = 0.0F;
      int var8 = Helper12.method76() + 1;
      boolean var16 = this.list.removeIf(Notification::method914);

      for (Helper48 var10 : this.list) {
         Interface31 var26 = var10.interface31;
         Double var51 = this.x;
         if (!var26.method1912(var51)) {
            if (!var10.flag && var10.flag1) {
               Helper48 var32 = var10;
               boolean var52 = true;
               var32.flag = var52;
               Helper48 var33 = var10;
               Interface31 var34 = var33.interface31;
               var34.execute1919();
            }
         } else {
            Helper48 var108 = var10;
            boolean var111 = true;
            var108.flag = var111;
            Helper48 var109 = var10;
            Interface31 var110 = var109.interface31;
            var110.execute1919();
         }

         if (var10.flag) {
            Helper48 var37 = var10;
            LINEARSINEINEnum var86 = this.u;
            double var92 = var10.interface31.method1914();
            double var106 = this.y;
            double var96 = Math.min(var92 / var106, 1.0);
            double var87 = var86.ease(var96);
            double var55 = 1.0 - var87;
            var37.doubleVal = var55;
         } else {
            Helper48 var44 = var10;
            LINEARSINEINEnum var65 = this.u;
            double var80 = var10.interface31.method1914();
            double var102 = this.z;
            double var84 = Math.min(var80 / var102, 1.0);
            double var66 = var65.ease(var84);
            var44.doubleVal = var66;
         }

         if (!(var10.doubleVal < 0.03)) {
            float var60 = Helper12.method71(var10.string);
            float var69 = this.w;
            float var61 = Math.max(var60, var69);
            this.w = var61;
            float var62 = this.v;
            double var71 = var10.doubleVal;
            double var99 = var8;
            float var75 = (float)(var71 * var99);
            float var63 = var62 + var75;
            this.v = var63;
         }
      }
   }

   @Override
   public void setValue871(DrawContext var1) {
      MatrixStack var18 = var1.getMatrices();
      float var19 = this.method137();
      float var20 = this.method363();
      float var21 = this.method366();
      float var22 = this.method429();
      float var23 = this.config10.getValue();
      Color var24 = this.config11.getValue();
      double var25 = var24.getAlpha();
      float var53 = this.v;
      float var63 = Helper12.method76();
      double var55;
      if (var53 >= var63) {
         var55 = 1.0;
      } else {
         var55 = 0.0;
      }

      double var27 = var55;
      double var57 = var25;
      Helper122 var65 = this.helper1222;
      double var5 = var27;
      LINEARSINEINEnum var11 = LINEARSINEINEnum.BACK_OUT;
      double var66 = var65.method2055(var5, 300L, var11);
      int var29 = (int)(var57 * var66);
      MatrixStack var62 = var18;
      float var64 = var19;
      float var68 = var20;
      float var69 = var21;
      float var7 = var22;
      float var70 = var23;
      int var71 = var24.getRed();
      int var72 = var24.getGreen();
      int var73 = var24.getBlue();
      int var76 = Math.clamp(var29, 0, 255);
      Color var10 = new Color(var71, var72, var73, var76);
      Helper12.method190(var62, var64, var68, var69, var7, var70, var10);
   }

   @Override
   public float method366() {
      float var10;
      if (this.w < 5.0F && MINECRAFTCLIENT.currentScreen instanceof HUDScreen) {
         var10 = 5.0F;
      } else {
         float var9 = this.w;
         float var12 = super.method366();
         var10 = var9 + var12;
      }

      return var10;
   }

   @Override
   public float method429() {
      float var10;
      if (this.v < 5.0F) {
         if (MINECRAFTCLIENT.currentScreen instanceof HUDScreen) {
            var10 = 5.0F;
         } else {
            Notification var8 = this;
            float var9 = var8.v;
            Notification var11 = this;
            float var12 = var11.method429();
            var10 = var9 + var12;
         }
      } else {
         Notification var13 = this;
         float var14 = var13.v;
         Notification var15 = this;
         float var16 = var15.method429();
         var10 = var14 + var16;
      }

      return var10;
   }

   @Override
   public void setValue869(DrawContext var1) {
      float var12 = this.method137();
      int var13 = Helper12.method76() + 2;
      float var25 = this.method363();
      float var112 = var13;
      float var14 = var25 - var112;
      boolean var29 = this.list.removeIf(Notification::method914);

      for (Helper48 var16 : this.list) {
         Interface31 var39 = var16.interface31;
         Double var117 = this.x;
         if (!var39.method1912(var117)) {
            if (!var16.flag && var16.flag1) {
               Helper48 var45 = var16;
               boolean var118 = true;
               var45.flag = var118;
               Helper48 var46 = var16;
               Interface31 var47 = var46.interface31;
               var47.execute1919();
            }
         } else {
            Helper48 var212 = var16;
            boolean var223 = true;
            var212.flag = var223;
            Helper48 var213 = var16;
            Interface31 var214 = var213.interface31;
            var214.execute1919();
         }

         if (var16.flag) {
            Helper48 var110 = var16;
            LINEARSINEINEnum var185 = this.u;
            double var199 = var16.interface31.method1914();
            double var207 = this.y;
            double var203 = Math.min(var199 / var207, 1.0);
            double var186 = var185.ease(var203);
            double var150 = 1.0 - var186;
            var110.doubleVal = var150;
         } else {
            Helper48 var50 = var16;
            LINEARSINEINEnum var120 = this.u;
            double var155 = var16.interface31.method1914();
            double var188 = this.z;
            double var159 = Math.min(var155 / var188, 1.0);
            double var121 = var120.ease(var159);
            var50.doubleVal = var121;
         }

         if (!(var16.doubleVal < 0.03)) {
            float var211;
            var1.getMatrices().push();
            MatrixStack var17 = var1.getMatrices();
            float var59 = var14;
            float var124 = var13;
            float var18 = var59 + var124;
            MatrixStack var61 = var17;
            float var163 = var18;
            var61.translate(0.0F, var163, 0.0F);
            float var62 = var14;
            double var127 = var16.doubleVal;
            double var180 = var13;
            float var131 = (float)(var127 * var180);
            var14 = var62 + var131;
            float var19 = Helper12.method71(var16.string);
            Object var70 = this.config14.getValue();
            LeftRightEnum2 var132 = LeftRightEnum2.Right;
            label72:
            if (var70 != var132) {
               float var109;
               label70: {
                  label69: {
                     label68: {
                        label67: {
                           Object var73 = this.config14.getValue();
                           LeftRightEnum2 var133 = LeftRightEnum2.Auto;
                           if (var73 == var133) {
                              LEFTMIDDLEEnum var75 = this.getLEFTMIDDLEEnum904();
                              LEFTMIDDLEEnum var134 = LEFTMIDDLEEnum.RIGHT;
                              if (var75 == var134) {
                                 break label69;
                              }

                              LEFTMIDDLEEnum var77 = this.getLEFTMIDDLEEnum904();
                              LEFTMIDDLEEnum var135 = LEFTMIDDLEEnum.RIGHT_OFFSET;
                              if (var77 == var135) {
                                 break label69;
                              }

                              if (this.getString89().isEmpty()) {
                                 double var82 = var12;
                                 double var169 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2.0;
                                 if (var82 > var169) {
                                    break label69;
                                 }

                                 Notification var218 = this;
                                 Config var219 = var218.config14;
                                 Object var220 = var219.getValue();
                                 LeftRightEnum2 var227 = LeftRightEnum2.Middle;
                                 if (var220 == var227) {
                                    break label68;
                                 }
                                 break label67;
                              }
                           }

                           Notification var99 = this;
                           Config var100 = var99.config14;
                           Object var101 = var100.getValue();
                           LeftRightEnum2 var140 = LeftRightEnum2.Middle;
                           if (var101 == var140) {
                              break label68;
                           }
                        }

                        Object var104 = this.config14.getValue();
                        LeftRightEnum2 var141 = LeftRightEnum2.Auto;
                        if (var104 == var141) {
                           LEFTMIDDLEEnum var106 = this.getLEFTMIDDLEEnum904();
                           LEFTMIDDLEEnum var142 = LEFTMIDDLEEnum.MIDDLE;
                           if (var106 != var142) {
                              var109 = var12;
                           } else {
                              float var107 = var12;
                              Notification var143 = this;
                              float var144 = var143.w;
                              float var177 = 2.0F;
                              float var145 = var144 / var177;
                              float var108 = var107 + var145;
                              float var146 = var19;
                              float var178 = 2.0F;
                              float var147 = var146 / var178;
                              var109 = var108 - var147;
                           }
                        } else {
                           var109 = var12;
                        }
                        break label70;
                     }

                     float var221 = var12;
                     Notification var228 = this;
                     float var229 = var228.w;
                     float var233 = 2.0F;
                     float var230 = var229 / var233;
                     float var222 = var221 + var230;
                     float var231 = var19;
                     float var234 = 2.0F;
                     float var232 = var231 / var234;
                     var109 = var222 - var232;
                     break label70;
                  }

                  float var85 = var12;
                  Notification var136 = this;
                  float var137 = var136.w;
                  float var86 = var85 + var137;
                  float var138 = var19;
                  float var87 = var86 - var138;
                  var211 = var87;
                  break label72;
               }

               var211 = var109;
            } else {
               float var215 = var12;
               Notification var224 = this;
               float var225 = var224.w;
               float var216 = var215 + var225;
               float var226 = var19;
               float var217 = var216 - var226;
               var211 = var217;
            }

            double var172 = var16.doubleVal;
            int var20 = Math.clamp((int)(255.0 * var172), 0, 255);
            String var176 = var16.string;
            float var183 = var211;
            int var11 = var20;
            Color var7 = new Color(255, 255, 255, var11);
            int var205 = var7.getRGB();
            this.method195(var1, var176, var183, 0.0F, var205);
            var1.getMatrices().pop();
         }
      }
   }

   static boolean method914(Helper48 var0) {
      boolean var9;
      if (var0.doubleVal == 0.0 && var0.flag) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }
}
