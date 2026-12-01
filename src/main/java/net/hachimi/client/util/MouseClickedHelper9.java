package net.hachimi.client.util;

import java.awt.Color;
import java.util.Arrays;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;

public class MouseClickedHelper9 extends ConfigHelper<Enum<?>> {
   private final Animation dropdownAnimation;
   private int selectedIndex;
   private int enumCount;
   private boolean open;
   private float dropdownHeight;

   public MouseClickedHelper9(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<Enum<?>> var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
      LINEARSINEINEnum var18 = LINEARSINEINEnum.CUBIC_OUT;
      Animation var14 = new Animation(false, 200.0F, var18);
      this.dropdownAnimation = var14;
      this.selectedIndex = -1;
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var18 = UI.floatVal1;
      boolean var39 = this.open;
      boolean var128 = this.dropdownAnimation.isFlag2028();
      if (var39 != var128) {
         Animation var41 = this.dropdownAnimation;
         boolean var130 = this.open;
         var41.setValue2027(var130);
      }

      Enum[] var19 = (Enum[])this.config.getValue().getDeclaringClass().getEnumConstants();
      int var132 = var19.length;
      this.enumCount = var132;
      int var20 = 0;

      int var22;
      int var125;
      String var361;
      label45: {
         while (true) {
            int var51 = var20;
            int var134 = var19.length;
            if (var51 < var134) {
               Enum var55 = this.config.getValue();
               Enum[] var135 = var19;
               int var9 = var20;
               Enum var136 = var135[var9];
               if (!var55.equals(var136)) {
                  var20++;
                  continue;
               }

               int var137 = var20;
               this.selectedIndex = var137;
               MouseClickedHelper9 var58 = this;
               MouseClickedHelper9 var138 = this;
               int var139 = var138.enumCount;
               float var140 = var139;
               int var187 = Helper12.method76();
               float var188 = var187;
               float var10 = 1.0F;
               float var189 = var188 + var10;
               float var141 = var140 * var189;
               float var190 = 3.0F;
               float var142 = var141 + var190;
               float var191 = var18;
               float var143 = var142 * var191;
               var58.dropdownHeight = var143;
               MouseClickedHelper9 var59 = this;
               int var144 = Helper12.method76();
               UI var192 = UI.getUIModule845();
               int var193 = var192.method77();
               int var145 = var144 + var193;
               float var146 = var145;
               var59.setHeight(var146);
               MouseClickedHelper9 var60 = this;
               float var147 = var2;
               var60.x = var147;
               MouseClickedHelper9 var61 = this;
               float var148 = var3;
               var61.y = var148;
               MouseClickedHelper9 var62 = this;
               Config var63 = var62.config;
               Object var64 = var63.getValue();
               Enum var65 = (Enum)var64;
               String var66 = TWOBTWOTHelper.method2062(var65);
               String var67 = UI.method387(var66);
               var361 = var67;
               MouseClickedHelper9 var68 = this;
               float var149 = var4;
               float var194 = var5;
               boolean var69 = var68.isWithin(var149, var194);
               boolean var21 = var69;
               MouseClickedHelper9 var70 = this;
               boolean var150 = true;
               boolean var195 = var21;
               Color var71 = var70.getAnimatedButtonColor(var150, var195);
               int var72 = var71.getRGB();
               var22 = var72;
               MouseClickedHelper9 var73 = this;
               DrawContext var151 = var1;
               int var196 = var22;
               var73.rect(var151, var196);
               boolean var74 = UI.isFlag87();
               if (var74) {
                  break;
               }
            } else {
               MouseClickedHelper9 var364 = this;
               MouseClickedHelper9 var381 = this;
               int var382 = var381.enumCount;
               float var383 = var382;
               int var395 = Helper12.method76();
               float var396 = var395;
               float var362 = 1.0F;
               float var397 = var396 + var362;
               float var384 = var383 * var397;
               float var398 = 3.0F;
               float var385 = var384 + var398;
               float var399 = var18;
               float var386 = var385 * var399;
               var364.dropdownHeight = var386;
               MouseClickedHelper9 var365 = this;
               int var387 = Helper12.method76();
               UI var400 = UI.getUIModule845();
               int var401 = var400.method77();
               int var388 = var387 + var401;
               float var389 = var388;
               var365.setHeight(var389);
               MouseClickedHelper9 var366 = this;
               float var390 = var2;
               var366.x = var390;
               MouseClickedHelper9 var367 = this;
               float var391 = var3;
               var367.y = var391;
               MouseClickedHelper9 var368 = this;
               Config var369 = var368.config;
               Object var370 = var369.getValue();
               Enum var371 = (Enum)var370;
               String var372 = TWOBTWOTHelper.method2062(var371);
               String var373 = UI.method387(var372);
               var361 = var373;
               MouseClickedHelper9 var374 = this;
               float var392 = var4;
               float var402 = var5;
               boolean var375 = var374.isWithin(var392, var402);
               boolean var363 = var375;
               MouseClickedHelper9 var376 = this;
               boolean var393 = true;
               boolean var403 = var363;
               Color var377 = var376.getAnimatedButtonColor(var393, var403);
               int var378 = var377.getRGB();
               var22 = var378;
               MouseClickedHelper9 var379 = this;
               DrawContext var394 = var1;
               int var404 = var22;
               var379.rect(var394, var404);
               boolean var380 = UI.isFlag87();
               if (var380) {
                  break;
               }
            }

            var125 = -1;
            break label45;
         }

         var125 = -16777216;
      }

      int var23 = var125;
      String var197 = UI.method387(this.config.getDisplayName());
      float var12 = var18;
      float var242 = 2.0F * var12;
      float var224 = var2 + var242;
      float var276 = UI.getUIModule845().method137();
      float var13 = var18;
      float var277 = var276 * var13;
      float var244 = var3 + var277;
      int var278 = var23;
      this.drawStringScaled(var1, var197, var224, var244, var278);
      float var82 = Helper12.method71(var361);
      float var153 = var18;
      float var25 = var82 * var153;
      String var198 = var361;
      float var246 = this.width;
      float var279 = var18;
      float var247 = var246 * var279;
      float var226 = var2 + var247;
      float var248 = var25;
      float var227 = var226 - var248;
      float var280 = var18;
      float var250 = 2.0F * var280;
      float var228 = var227 - var250;
      float var282 = UI.getUIModule845().method137();
      float var299 = var18;
      float var283 = var282 * var299;
      float var252 = var3 + var283;
      this.drawStringScaled(var1, var198, var228, var252, -5592406);
      float var26 = this.getDropdownFactor();
      if (var26 > 0.01F) {
         float var90 = this.height;
         float var156 = var18;
         float var27 = var90 * var156;
         double var159 = this.x;
         float var230 = this.y;
         float var253 = var27;
         double var232 = var230 + var253;
         float var286 = this.x;
         float var301 = this.width;
         float var14 = var18;
         float var302 = var301 * var14;
         double var288 = var286 + var302;
         float var320 = this.y;
         float var15 = var27;
         float var321 = var320 + var15;
         float var331 = this.dropdownHeight;
         float var16 = var26;
         float var332 = var331 * var16;
         double var323 = var321 + var332;
         this.enableScissor(var159, var232, var288, var323);
         double var201 = this.x;
         float var255 = this.y;
         float var290 = var27;
         double var257 = var255 + var290;
         float var325 = var18;
         double var305 = 0.5F * var325;
         float var334 = this.dropdownHeight;
         float var350 = var26;
         float var335 = var334 * var350;
         float var17 = var18;
         float var352 = 0.5F * var17;
         double var337 = var335 - var352;
         int var357 = var22;
         this.fill(var1, var201, var257, var305, var337, var357);
         float var204 = this.x;
         float var235 = this.width;
         float var259 = var18;
         float var236 = var235 * var259;
         float var205 = var204 + var236;
         float var260 = var18;
         float var238 = 0.5F * var260;
         double var207 = var205 - var238;
         float var262 = this.y;
         float var291 = var27;
         double var264 = var262 + var291;
         float var326 = var18;
         double var309 = 0.5F * var326;
         float var340 = this.dropdownHeight;
         float var353 = var26;
         float var341 = var340 * var353;
         float var358 = var18;
         float var355 = 0.5F * var358;
         double var343 = var341 - var355;
         int var359 = var22;
         this.fill(var1, var207, var264, var309, var343, var359);
         float var210 = this.x;
         float var266 = var18;
         float var240 = 0.5F * var266;
         double var212 = var210 + var240;
         float var268 = this.y;
         float var292 = var27;
         float var269 = var268 + var292;
         float var294 = this.dropdownHeight;
         float var311 = var26;
         float var295 = var294 * var311;
         float var270 = var269 + var295;
         float var312 = var18;
         float var297 = 1.0F * var312;
         double var272 = var270 - var297;
         float var314 = this.width;
         float var327 = var18;
         float var315 = var314 * var327;
         float var345 = var18;
         float var329 = 1.0F * var345;
         double var317 = var315 - var329;
         float var356 = var18;
         double var348 = 0.5F * var356;
         int var360 = var22;
         this.fill(var1, var212, var272, var317, var348, var360);
         int var28 = 0;
         float var99 = Helper12.method76() + 1.0F;
         float var165 = var18;
         float var29 = var99 * var165;
         Enum[] var30 = var19;
         int var31 = var30.length;
         int var32 = 0;

         while (true) {
            int var105 = var32;
            int var166 = var31;
            if (var105 >= var166) {
               MouseClickedHelper4 var107 = this.moduleButton;
               float var168 = this.dropdownHeight;
               float var214 = var26;
               float var169 = var168 * var214;
               var107.offset(var169);
               MouseClickedHelper3 var110 = (MouseClickedHelper3)this.frame;
               float var171 = this.dropdownHeight;
               float var215 = var26;
               float var172 = var171 * var215;
               float var218 = this.moduleButton.getScaledTime();
               float var173 = var172 * var218;
               var110.offset(var173);
               this.disableScissor();
               break;
            }

            Enum[] var112 = var30;
            int var174 = var32;
            String var34 = UI.method387(TWOBTWOTHelper.method2062(var112[var174]));
            float var176 = UI.getUIModule845().method137();
            float var219 = var18;
            float var177 = var176 * var219;
            float var35 = var2 + var177;
            float var178 = var27;
            float var120 = var3 + var178;
            float var220 = var18;
            float var180 = 2.0F * var220;
            float var121 = var120 + var180;
            float var182 = var28;
            float var221 = var29;
            float var183 = var182 * var221;
            float var36 = var121 + var183;
            int var123 = var28;
            int var185 = this.selectedIndex;
            int var126;
            if (var123 == var185) {
               var126 = var23;
            } else {
               var126 = -5592406;
            }

            int var37 = var126;
            String var222 = var34;
            float var241 = var35;
            float var274 = var36;
            int var298 = var37;
            this.drawStringScaled(var1, var222, var241, var274, var298);
            var28++;
            var32++;
         }
      }
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      float var19 = UI.floatVal1;
      Enum var20 = this.config.getValue();
      Enum[] var21 = (Enum[])var20.getDeclaringClass().getEnumConstants();
      String[] var22 = Arrays.stream(var21).map(Enum::name).toArray(String[]::new);
      int var23 = 0;

      while (true) {
         int var39 = var23;
         int var80 = var21.length;
         if (var39 < var80) {
            Enum var40 = var20;
            Enum[] var81 = var21;
            int var8 = var23;
            Enum var82 = var81[var8];
            if (!var40.equals(var82)) {
               var23++;
               continue;
            }

            int var83 = var23;
            this.selectedIndex = var83;
            MouseClickedHelper9 var43 = this;
            double var84 = var1;
            double var9 = var3;
            boolean var44 = var43.isWithin(var84, var9);
            if (var44) {
               break;
            }
         } else {
            MouseClickedHelper9 var181 = this;
            double var187 = var1;
            double var180 = var3;
            boolean var182 = var181.isWithin(var187, var180);
            if (var182) {
               break;
            }
         }

         if (this.open) {
            double var132 = this.x;
            float var138 = this.y;
            float var148 = this.height;
            float var14 = var19;
            float var149 = var148 * var14;
            double var140 = var138 + var149;
            float var157 = this.width;
            float var15 = var19;
            double var159 = var157 * var15;
            float var169 = this.dropdownHeight;
            float var18 = var19;
            float var176 = 1.0F * var18;
            double var171 = var169 - var176;
            if (this.isMouseOver(var1, var3, var132, var140, var159, var171)) {
               if (var5 == 0) {
                  float var64 = Helper12.method76() + 1.0F;
                  float var104 = var19;
                  float var178 = var64 * var104;
                  int var24 = 0;

                  while (true) {
                     int var67 = var24;
                     int var106 = var22.length;
                     if (var67 >= var106) {
                        Enum var183 = var20;
                        Class var184 = var183.getDeclaringClass();
                        Class var194 = var184;
                        MouseClickedHelper9 var185 = this;
                        Config var186 = var185.config;
                        Class var188 = var194;
                        String[] var190 = var22;
                        MouseClickedHelper9 var192 = this;
                        int var193 = var192.selectedIndex;
                        String var191 = var190[var193];
                        Enum var189 = Enum.valueOf(var188, var191);
                        var186.setValue(var189);
                        break;
                     }

                     double var136 = this.x;
                     float var143 = this.y;
                     float var151 = this.height;
                     float var161 = var19;
                     float var152 = var151 * var161;
                     float var144 = var143 + var152;
                     float var154 = var24;
                     float var162 = var178;
                     float var155 = var154 * var162;
                     double var146 = var144 + var155;
                     float var164 = this.width;
                     float var168 = var19;
                     double var166 = var164 * var168;
                     double var174 = var178;
                     if (this.isMouseOver(var1, var3, var136, var146, var166, var174)) {
                        int var109 = var24;
                        this.selectedIndex = var109;
                        Enum var71 = var20;
                        Class var72 = var71.getDeclaringClass();
                        Class var179 = var72;
                        MouseClickedHelper9 var73 = this;
                        Config var74 = var73.config;
                        Class var110 = var179;
                        String[] var120 = var22;
                        MouseClickedHelper9 var129 = this;
                        int var130 = var129.selectedIndex;
                        String var121 = var120[var130];
                        Enum var111 = Enum.valueOf(var110, var121);
                        var74.setValue(var111);
                        break;
                     }

                     var24++;
                  }
               }

               if (UI.getUIModule845().isFlag764()) {
                  HachimiclientManager var77 = Managers.hachimiclientManager;
                  SoundEvent var112 = HachimiclientManager.SOUNDEVENT;
                  var77.setValue737(var112);
               }

               return;
            }
         }

         return;
      }

      if (var5 == 0) {
         MouseClickedHelper9 var46 = this;
         int var88 = this.selectedIndex + 1;
         int var116 = var22.length - 1;
         int var91;
         if (var88 > var116) {
            var91 = 0;
         } else {
            var91 = this.selectedIndex + 1;
         }

         var46.selectedIndex = var91;
         Class var177 = var20.getDeclaringClass();
         Config var50 = this.config;
         Class var92 = var177;
         String[] var118 = var22;
         int var124 = this.selectedIndex;
         String var119 = var118[var124];
         Enum var93 = Enum.valueOf(var92, var119);
         var50.setValue(var93);
      } else if (var5 == 1) {
         int var97 = var22.length;
         this.enumCount = var97;
         MouseClickedHelper9 var56 = this;
         boolean var100;
         if (!this.open) {
            var100 = true;
         } else {
            var100 = false;
         }

         var56.open = var100;
      }

      if (UI.getUIModule845().isFlag764()) {
         HachimiclientManager var53 = Managers.hachimiclientManager;
         SoundEvent var94 = HachimiclientManager.SOUNDEVENT;
         var53.setValue737(var94);
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
   }

   @Override
   public void charTyped(char var1, int var2) {
   }

   public float getDropdownFactor() {
      return (float)this.dropdownAnimation.method2029();
   }

   public float getDropdownHeight() {
      return this.dropdownHeight;
   }

   public void closePopup() {
      this.open = false;
   }

   public boolean isPopupOpen() {
      return this.open;
   }
}
