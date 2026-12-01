package net.hachimi.client.util;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.ArrayUtils;

public class MouseClickedHelper8 extends ConfigHelper<Color> {
   private boolean open;
   private final Animation pickerAnimation;
   private float[] selectedColor;
   private boolean ignoreSetColor;
   private char[] buffer;
   private boolean typing;
   private int dragTarget;
   private boolean idling;
   private final Interface31 idleTimer;

   public MouseClickedHelper8(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<Color> var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
      LINEARSINEINEnum var47 = LINEARSINEINEnum.CUBIC_OUT;
      Animation var24 = new Animation(false, 200.0F, var47);
      this.pickerAnimation = var24;
      Helper98 var25 = new Helper98();
      this.idleTimer = var25;
      ColorConfig var13 = (ColorConfig)var3;
      float[] var14 = var13.getHsb();
      float[] var27 = new float[4];
      float var40 = var14[0];
      var27[0] = var40;
      float var42 = var14[1];
      var27[1] = var42;
      float var51 = var14[2];
      float var44 = 1.0F - var51;
      var27[2] = var44;
      float var46 = var14[3];
      var27[3] = var46;
      this.selectedColor = var27;
      char[] var31 = Integer.toHexString(var13.getRgb()).toCharArray();
      this.buffer = var31;
      EventBus.INSTANCE.subscribe(this);
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var20 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var314 = UI.getUIModule845().method77();
      float var197 = var8 + var314;
      this.setHeight(var197);
      this.x = var2;
      this.y = var3;
      int var21 = ((ColorConfig)this.config).getRgb();
      boolean var316 = this.isWithin(var4, var5);
      int var23 = this.getAnimatedButtonColor(false, var316).getRGB();
      if (var23 != 0) {
         int var317 = var23;
         this.rect(var1, var317);
      }

      float var450 = this.width - 11.0F;
      float var553 = var20;
      float var451 = var450 * var553;
      double var320 = var2 + var451;
      float var669 = (this.height - 10.0F) / 2.0F;
      float var754 = var20;
      float var670 = var669 * var754;
      double var556 = var3 + var670;
      float var14 = var20;
      double var757 = 10.0F * var14;
      float var16 = var20;
      double var877 = 10.0F * var16;
      int var17 = var21;
      this.fill(var1, var320, var556, var757, var877, var17);
      int var195;
      if (UI.isFlag87()) {
         var195 = -16777216;
      } else {
         var195 = -1;
      }

      int var24 = var195;
      String var325 = UI.method387(this.config.getDisplayName());
      float var671 = var20;
      float var559 = 2.0F * var671;
      float var453 = var2 + var559;
      float var673 = UI.getUIModule845().method137();
      float var759 = var20;
      float var674 = var673 * var759;
      float var561 = var3 + var674;
      int var675 = var24;
      this.drawStringScaled(var1, var325, var453, var561, var675);
      if (this.pickerAnimation.method2029() <= 0.009999999776482582) {
         this.endTyping();
      } else {
         ColorConfig var25 = (ColorConfig)this.config;
         if (var25.isGlobal()) {
            Color var26 = Settings.getSettingsModule836().getColor368();
            int var62 = var26.getRed();
            int var206 = var26.getGreen();
            int var329 = var26.getBlue();
            Object var454 = null;
            float[] var27 = Color.RGBtoHSB(var62, var206, var329, (float[])var454);
            float[] var208 = new float[4];
            float var563 = var27[0];
            var208[0] = var563;
            float var565 = var27[1];
            var208[1] = var565;
            float var679 = var27[2];
            float var567 = 1.0F - var679;
            var208[2] = var567;
            float var570 = this.selectedColor[3];
            var208[3] = var570;
            this.selectedColor = var208;
         }

         if (ClickGuiScreen.ACTIVE_COMPONENT == this) {
            if (this.dragTarget == 0 && !var25.isGlobal()) {
               float var71 = this.x;
               float var210 = var20;
               float var959 = var71 + var210;
               float var74 = this.x;
               float var213 = this.width - 1.0F;
               float var331 = var20;
               float var214 = var213 * var331;
               float var963 = var74 + var214;
               float var77 = this.y;
               float var217 = this.height + 0.5F;
               float var333 = var20;
               float var218 = var217 * var333;
               float var28 = var77 + var218;
               float var80 = this.y;
               float var220 = this.height;
               float var335 = this.width;
               float var221 = var220 + var335;
               float var336 = var20;
               float var222 = var221 * var336;
               float var29 = var80 + var222;
               float[] var83 = this.selectedColor;
               float var459 = var959;
               float var338 = var4 - var459;
               float var460 = var963;
               float var571 = var959;
               float var461 = var460 - var571;
               float var340 = MathHelper.clamp(var338 / var461, 0.001F, 0.999F);
               var83[1] = var340;
               float[] var85 = this.selectedColor;
               float var463 = var28;
               float var342 = var5 - var463;
               float var464 = var29;
               float var573 = var28;
               float var465 = var464 - var573;
               float var344 = MathHelper.clamp(var342 / var465, 0.001F, 0.999F);
               var85[2] = var344;
            }

            if (this.dragTarget == 1 && !var25.isGlobal()) {
               float[] var91 = this.selectedColor;
               float var468 = this.x;
               float var575 = var20;
               float var469 = var468 + var575;
               float var346 = var4 - var469;
               float var472 = this.width - 1.0F;
               float var577 = var20;
               float var473 = var472 * var577;
               float var348 = MathHelper.clamp(var346 / var473, 0.001F, 0.999F);
               var91[0] = var348;
            }

            if (var25.allowAlpha() && this.dragTarget == 2) {
               float[] var97 = this.selectedColor;
               float var476 = this.x;
               float var579 = var20;
               float var477 = var476 + var579;
               float var350 = var4 - var477;
               float var480 = this.width - 1.0F;
               float var581 = var20;
               float var481 = var480 * var581;
               float var352 = MathHelper.clamp(var350 / var481, 0.001F, 0.999F);
               var97[3] = var352;
            }

            float var100 = this.selectedColor[0];
            float var232 = this.selectedColor[1];
            float var485 = this.selectedColor[2];
            float var355 = 1.0F - var485;
            Color var960 = Color.getHSBColor(var100, var232, var355);
            float var359 = var960.getRed() / 255.0F;
            float var490 = var960.getGreen() / 255.0F;
            float var588 = var960.getBlue() / 255.0F;
            float var685 = MathHelper.clamp(this.selectedColor[3], 0.0F, 1.0F);
            Color var102 = new Color(var359, var490, var588, var685);
            Color var961 = var102;
            this.ignoreSetColor = true;
            ColorConfig var104 = var25;
            Color var234 = var961;
            var104.setValue(var234);
            this.ignoreSetColor = false;
         }

         float[] var962 = this.selectedColor;
         int var964 = Color.HSBtoRGB(var962[0], 1.0F, 1.0F);
         double var240 = this.x;
         float var492 = this.y;
         float var590 = this.height;
         float var686 = var20;
         float var591 = var590 * var686;
         double var494 = var492 + var591;
         float var688 = this.x;
         float var764 = this.width;
         float var848 = var20;
         float var765 = var764 * var848;
         double var690 = var688 + var765;
         float var850 = this.y;
         float var880 = this.height;
         float var927 = var20;
         float var881 = var880 * var927;
         float var851 = var850 + var881;
         float var883 = this.getPickerHeight();
         float var929 = this.getScaledTime();
         float var884 = var883 * var929;
         double var853 = var851 + var884;
         this.enableScissor(var240, var494, var690, var853);
         float var965 = 0.0F;

         while (true) {
            float var113 = var965;
            float var244 = this.width - 2.0F;
            float var362 = var20;
            float var245 = var244 * var362;
            if (!(var113 < var245)) {
               float var364 = this.x;
               float var496 = var20;
               float var365 = var364 + var496;
               float var499 = this.width - 2.0F;
               float var593 = var20;
               float var500 = var499 * var593;
               float var595 = var962[0];
               float var501 = var500 * var595;
               double var367 = var365 + var501;
               float var597 = this.y;
               float var695 = this.height + 4.0F;
               float var768 = this.width;
               float var696 = var695 + var768;
               float var769 = var20;
               float var697 = var696 * var769;
               double var599 = var597 + var697;
               double var771 = var20;
               float var930 = var20;
               double var887 = 8.0F * var930;
               this.fill(var1, var367, var599, var771, var887, -1);
               float var370 = this.x;
               float var502 = var20;
               float var371 = var370 + var502;
               float var504 = this.y;
               float var603 = this.height + 2.0F;
               float var699 = var20;
               float var604 = var603 * var699;
               float var505 = var504 + var604;
               float var606 = this.x;
               float var702 = this.width - 1.0F;
               float var774 = var20;
               float var703 = var702 * var774;
               float var607 = var606 + var703;
               float var705 = this.y;
               float var777 = this.height + 2.0F;
               float var857 = this.width;
               float var778 = var777 + var857;
               float var858 = var20;
               float var779 = var778 * var858;
               float var706 = var705 + var779;
               int var859 = var964;
               this.fillGradientQuad(var1, var371, var505, var607, var706, -1, var859, true);
               float var373 = this.x;
               float var506 = var20;
               float var374 = var373 + var506;
               float var508 = this.y;
               float var610 = this.height + 2.0F;
               float var708 = var20;
               float var611 = var610 * var708;
               float var509 = var508 + var611;
               float var613 = this.x;
               float var711 = this.width - 1.0F;
               float var782 = var20;
               float var712 = var711 * var782;
               float var614 = var613 + var712;
               float var714 = this.y;
               float var785 = this.height + 2.0F;
               float var862 = this.width;
               float var786 = var785 + var862;
               float var863 = var20;
               float var787 = var786 * var863;
               float var715 = var714 + var787;
               this.fillGradientQuad(var1, var374, var509, var614, var715, 0, -16777216, false);
               float var376 = this.x;
               float var511 = this.width;
               float var615 = var20;
               float var512 = var511 * var615;
               float var617 = var962[1];
               float var513 = var512 * var617;
               double var378 = var376 + var513;
               float var619 = this.y;
               float var719 = this.height + 1.0F;
               float var791 = this.width;
               float var866 = var962[2];
               float var792 = var791 * var866;
               float var720 = var719 + var792;
               float var793 = var20;
               float var721 = var720 * var793;
               double var621 = var619 + var721;
               float var867 = var20;
               double var796 = 2.0F * var867;
               float var931 = var20;
               double var894 = 2.0F * var931;
               this.fill(var1, var378, var621, var796, var894, -1);
               if (var25.allowAlpha()) {
                  boolean var966 = false;
                  float var968 = 0.0F;

                  while (true) {
                     float var123 = var968;
                     float var252 = this.width - 2.0F;
                     float var381 = var20;
                     float var253 = var252 * var381;
                     if (!(var123 < var253)) {
                        float var383 = this.x;
                        float var514 = var20;
                        double var385 = var383 + var514;
                        float var624 = this.y;
                        float var724 = this.height + 15.0F;
                        float var800 = this.width;
                        float var725 = var724 + var800;
                        float var801 = var20;
                        float var726 = var725 * var801;
                        double var626 = var624 + var726;
                        float var804 = this.width - 2.0F;
                        float var869 = var20;
                        double var806 = var804 * var869;
                        float var932 = var20;
                        double var898 = 8.0F * var932;
                        int var944 = var964;
                        this.fillGradientHorizontal(var1, var385, var626, var806, var898, var944, 0);
                        float var388 = this.x;
                        float var515 = var20;
                        float var389 = var388 + var515;
                        float var518 = this.width - 2.0F;
                        float var629 = var20;
                        float var519 = var518 * var629;
                        float var631 = var962[3];
                        float var520 = var519 * var631;
                        double var391 = var389 + var520;
                        float var633 = this.y;
                        float var730 = this.height + 15.0F;
                        float var810 = this.width;
                        float var731 = var730 + var810;
                        float var811 = var20;
                        float var732 = var731 * var811;
                        double var635 = var633 + var732;
                        double var813 = var20;
                        float var933 = var20;
                        double var902 = 8.0F * var933;
                        this.fill(var1, var391, var635, var813, var902, -1);
                        break;
                     }

                     float var163 = this.x;
                     float var298 = var20;
                     float var164 = var163 + var298;
                     float var299 = var968;
                     float var971 = var164 + var299;
                     float var300 = var20;
                     double var972 = 4.0F * var300;
                     double var171 = var971;
                     double var426 = var972;
                     double var173 = var171 + var426;
                     float var430 = this.width - 2.0F;
                     float var550 = var20;
                     double var432 = var430 * var550;
                     if (var173 > var432) {
                        float var178 = this.width - 2.0F;
                        float var302 = var20;
                        float var179 = var178 * var302;
                        float var303 = var968;
                        var972 = var179 - var303;
                     }

                     MouseClickedHelper8 var183 = this;
                     DrawContext var304 = var1;
                     double var435 = var971;
                     float var653 = this.y;
                     float var740 = this.height + 15.0F;
                     float var830 = this.width;
                     float var741 = var740 + var830;
                     float var831 = var20;
                     float var742 = var741 * var831;
                     double var655 = var653 + var742;
                     double var832 = var972;
                     float var939 = var20;
                     double var917 = 4.0F * var939;
                     int var952;
                     if (var966) {
                        var952 = -1;
                     } else {
                        var952 = -7303024;
                     }

                     var183.fill(var304, var435, var655, var832, var917, var952);
                     MouseClickedHelper8 var184 = this;
                     DrawContext var305 = var1;
                     double var438 = var971;
                     float var658 = this.y;
                     float var745 = this.height + 19.0F;
                     float var836 = this.width;
                     float var746 = var745 + var836;
                     float var837 = var20;
                     float var747 = var746 * var837;
                     double var660 = var658 + var747;
                     double var838 = var972;
                     float var940 = var20;
                     double var921 = 4.0F * var940;
                     int var956;
                     if (var966) {
                        var956 = -7303024;
                     } else {
                        var956 = -1;
                     }

                     var184.fill(var305, var438, var660, var838, var921, var956);
                     boolean var186;
                     if (!var966) {
                        var186 = true;
                     } else {
                        var186 = false;
                     }

                     var966 = var186;
                     float var187 = var968;
                     float var440 = var20;
                     float var307 = 4.0F * var440;
                     var968 = var187 + var307;
                  }
               }

               String var130;
               if (this.typing) {
                  char[] var394 = this.buffer;
                  String var129 = new String(var394);
                  String var257 = this.getInsertionPoint();
                  var130 = var129 + var257;
               } else {
                  char[] var425 = this.buffer;
                  var130 = new String(var425);
               }

               String var967 = var130;
               float var132 = this.y;
               float var259 = this.height;
               float var423;
               if (var25.allowAlpha()) {
                  var423 = 26.0F;
               } else {
                  var423 = 14.0F;
               }

               float var260 = var259 + var423;
               float var398 = this.width;
               float var261 = var260 + var398;
               float var399 = var20;
               float var262 = var261 * var399;
               float var969 = var132 + var262;
               if (this.config.getName().equalsIgnoreCase("Theme") || this.config.getName().equalsIgnoreCase("Global")) {
                  MouseClickedHelper8 var974 = this;
                  DrawContext var975 = var1;
                  MouseClickedHelper8 var976 = this;
                  float var977 = var976.x;
                  MouseClickedHelper8 var980 = this;
                  float var981 = var980.width;
                  float var984 = 14.0F;
                  float var982 = var981 - var984;
                  float var985 = var20;
                  float var983 = var982 * var985;
                  float var978 = var977 + var983;
                  double var979 = var978;
                  float var986 = var969;
                  double var987 = var986;
                  float var988 = 13.0F;
                  float var991 = var20;
                  float var989 = var988 * var991;
                  double var990 = var989;
                  float var992 = 12.0F;
                  float var995 = var20;
                  float var993 = var992 * var995;
                  double var994 = var993;
                  UI var996 = UI.getUIModule845();
                  float var998 = 1.0F;
                  int var997 = var996.method849(var998);
                  var974.fill(var975, var979, var987, var990, var994, var997);
               } else if (var25.isGlobal()) {
                  MouseClickedHelper8 var144 = this;
                  DrawContext var267 = var1;
                  MouseClickedHelper8 var402 = this;
                  float var403 = var402.x;
                  MouseClickedHelper8 var523 = this;
                  float var524 = var523.width;
                  float var637 = 14.0F;
                  float var525 = var524 - var637;
                  float var638 = var20;
                  float var526 = var525 * var638;
                  float var404 = var403 + var526;
                  double var405 = var404;
                  float var639 = var969;
                  double var640 = var639;
                  float var815 = 13.0F;
                  float var870 = var20;
                  float var816 = var815 * var870;
                  double var817 = var816;
                  float var904 = 12.0F;
                  float var934 = var20;
                  float var905 = var904 * var934;
                  double var906 = var905;
                  UI var946 = UI.getUIModule845();
                  float var957 = 1.0F;
                  int var947 = var946.method849(var957);
                  var144.fill(var267, var405, var640, var817, var906, var947);
               }

               float var408 = this.x;
               float var527 = var20;
               double var410 = var408 + var527;
               double var643 = var969;
               float var821 = this.width - 17.0F;
               float var872 = var20;
               double var823 = var821 * var872;
               float var935 = var20;
               double var910 = 12.0F * var935;
               this.fill(var1, var410, var643, var823, var910, 814780560);
               String var413 = "#" + var967;
               float var529 = this.x;
               float var733 = var20;
               float var646 = 3.0F * var733;
               float var530 = var529 + var646;
               float var647 = var969;
               float var825 = var20;
               float var735 = 2.0F * var825;
               float var648 = var647 + var735;
               int var736 = var24;
               this.drawStringScaled(var1, var413, var530, var648, var736);
               float var148 = this.x;
               float var272 = this.width - 13.0F;
               float var415 = var20;
               float var273 = var272 * var415;
               float var30 = var148 + var273;
               float var150 = var969;
               float var274 = var20;
               float var31 = var150 + var274;
               TextureManager var153 = MINECRAFTCLIENT.getTextureManager();
               Identifier var277 = Identifier.of("hachimiclient", "textures/sync_clickgui.png");
               var153.bindTexture(var277);
               Identifier var280 = Identifier.of("hachimiclient", "textures/sync_clickgui.png");
               RenderSystem.setShaderTexture(0, var280);
               float var422 = var30;
               float var535 = var31;
               float var873 = var20;
               float var827 = 11.0F * var873;
               float var912 = var20;
               float var875 = 10.0F * var912;
               float var936 = var20;
               float var914 = 11.0F * var936;
               float var949 = var20;
               float var938 = 10.0F * var949;
               this.drawTexture(var1, var422, var535, 0.0F, 0.0F, var827, var875, var914, var938);
               MouseClickedHelper4 var157 = this.moduleButton;
               double var284 = this.getPickerHeight();
               double var538 = this.pickerAnimation.method2029();
               float var288 = (float)(var284 * var538);
               var157.offset(var288);
               MouseClickedHelper3 var160 = (MouseClickedHelper3)this.frame;
               double var291 = this.getPickerHeight();
               double var542 = this.pickerAnimation.method2029();
               double var293 = var291 * var542;
               double var547 = this.moduleButton.getScaledTime();
               float var297 = (float)(var293 * var547);
               var160.offset(var297);
               this.disableScissor();
               return;
            }

            float var189 = var965;
            float var310 = this.width - 2.0F;
            float var442 = var20;
            float var311 = var310 * var442;
            float var970 = var189 / var311;
            float var444 = this.x;
            float var551 = var20;
            float var445 = var444 + var551;
            float var552 = var965;
            double var447 = var445 + var552;
            float var663 = this.y;
            float var750 = this.height + 4.0F;
            float var842 = this.width;
            float var751 = var750 + var842;
            float var843 = var20;
            float var752 = var751 * var843;
            double var665 = var663 + var752;
            double var845 = var20;
            float var941 = var20;
            double var925 = 8.0F * var941;
            int var955 = Color.getHSBColor(var970, 1.0F, 1.0F).getRGB();
            this.fill(var1, var447, var665, var845, var925, var955);
            float var192 = var965;
            float var313 = var20;
            var965 = var192 + var313;
         }
      }
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      float var20 = UI.floatVal1;
      ColorConfig var21 = (ColorConfig)this.config;
      float var30 = this.y;
      float var97 = this.height;
      float var138;
      if (var21.allowAlpha()) {
         var138 = 26.0F;
      } else {
         var138 = 14.0F;
      }

      float var98 = var97 + var138;
      float var140 = this.width;
      float var99 = var98 + var140;
      float var141 = var20;
      float var100 = var99 * var141;
      float var22 = var30 + var100;
      float var169 = this.x;
      float var13 = var20;
      double var171 = var169 + var13;
      double var206 = var22;
      float var242 = this.width - 17.0F;
      float var278 = var20;
      double var244 = var242 * var278;
      float var19 = var20;
      double var287 = 12.0F * var19;
      boolean var23 = this.isMouseOver(var1, var3, var171, var206, var244, var287);
      if (!var23) {
         this.endTyping();
      }

      if (this.isWithin(var1, var3) && var5 == 1) {
         MouseClickedHelper8 var39 = this;
         boolean var136;
         if (!this.open) {
            var136 = true;
         } else {
            var136 = false;
         }

         var39.open = var136;
         Animation var41 = this.pickerAnimation;
         boolean var109 = this.open;
         var41.setValue2027(var109);
         if (UI.getUIModule845().isFlag764()) {
            HachimiclientManager var44 = Managers.hachimiclientManager;
            SoundEvent var110 = HachimiclientManager.SOUNDEVENT;
            var44.setValue737(var110);
         }
      }

      if (var5 == 0 && this.open) {
         float var174 = this.x;
         float var198 = var20;
         double var176 = var174 + var198;
         float var209 = this.y;
         float var229 = this.height + 2.0F;
         float var247 = var20;
         float var230 = var229 * var247;
         double var211 = var209 + var230;
         float var250 = this.width - 1.0F;
         float var280 = var20;
         double var252 = var250 * var280;
         float var290 = this.width;
         float var306 = var20;
         double var292 = var290 * var306;
         if (this.isMouseOver(var1, var3, var176, var211, var252, var292)) {
            ClickGuiScreen.ACTIVE_COMPONENT = this;
            this.dragTarget = 0;
         } else {
            float var179 = this.x;
            float var199 = var20;
            double var181 = var179 + var199;
            float var214 = this.y;
            float var233 = this.height + 4.0F;
            float var256 = this.width;
            float var234 = var233 + var256;
            float var257 = var20;
            float var235 = var234 * var257;
            double var216 = var214 + var235;
            float var260 = this.width - 2.0F;
            float var282 = var20;
            double var262 = var260 * var282;
            float var307 = var20;
            double var296 = 8.0F * var307;
            if (this.isMouseOver(var1, var3, var181, var216, var262, var296)) {
               ClickGuiScreen.ACTIVE_COMPONENT = this;
               this.dragTarget = 1;
            } else if (var21.allowAlpha()) {
               float var194 = this.x;
               float var205 = var20;
               double var196 = var194 + var205;
               float var224 = this.y;
               float var238 = this.height + 15.0F;
               float var270 = this.width;
               float var239 = var238 + var270;
               float var271 = var20;
               float var240 = var239 * var271;
               double var226 = var224 + var240;
               float var274 = this.width - 2.0F;
               float var285 = var20;
               double var276 = var274 * var285;
               float var309 = var20;
               double var304 = 8.0F * var309;
               if (this.isMouseOver(var1, var3, var196, var226, var276, var304)) {
                  ClickGuiScreen.ACTIVE_COMPONENT = this;
                  this.dragTarget = 2;
               }
            }
         }

         if (var23) {
            if (this.typing) {
               try {
                  ColorConfig var57 = var21;
                  char[] var151 = this.buffer;
                  String var116 = new String(var151);
                  String var117 = var116.trim();
                  Color var24 = var57.parseColor(var117);
                  Config var60 = this.config;
                  Color var118 = var24;
                  var60.setValue(var118);
               } catch (NumberFormatException var312) {
               }

               this.typing = false;
            } else {
               this.typing = true;
            }

            if (UI.getUIModule845().isFlag764()) {
               HachimiclientManager var64 = Managers.hachimiclientManager;
               SoundEvent var120 = HachimiclientManager.SOUNDEVENT;
               var64.setValue737(var120);
            }
         }

         if (!this.config.getName().equalsIgnoreCase("Global") && !this.config.getName().equalsIgnoreCase("Theme")) {
            float var184 = this.x;
            float var202 = this.width - 14.0F;
            float var219 = var20;
            float var203 = var202 * var219;
            double var186 = var184 + var203;
            double var221 = var22;
            float var283 = var20;
            double var266 = 13.0F * var283;
            float var308 = var20;
            double var300 = 12.0F * var308;
            if (this.isMouseOver(var1, var3, var186, var221, var266, var300)) {
               boolean var96;
               if (!var21.isGlobal()) {
                  var96 = true;
               } else {
                  var96 = false;
               }

               boolean var310 = var96;
               ColorConfig var77 = var21;
               boolean var127 = var310;
               var77.setGlobal(var127);
               float[] var25 = ((ColorConfig)this.config).getHsb();
               float[] var129 = new float[4];
               float var162 = var25[0];
               var129[0] = var162;
               float var164 = var25[1];
               var129[1] = var164;
               float var191 = var25[2];
               float var166 = 1.0F - var191;
               var129[2] = var166;
               float var168 = var25[3];
               var129[3] = var168;
               this.selectedColor = var129;
               if (UI.getUIModule845().isFlag764()) {
                  HachimiclientManager var85 = Managers.hachimiclientManager;
                  SoundEvent var130 = HachimiclientManager.SOUNDEVENT;
                  var85.setValue737(var130);
               }
            }
         }
      }
   }

   @EventListener
   public void onConfigUpdate(BlockListConfigAddEvent var1) {
      Config var9 = var1.getConfig97();
      Config var20 = this.getConfig();
      if (var9 == var20) {
         StageEvent.EventStage var11 = var1.getStage();
         StageEvent.EventStage var21 = StageEvent.EventStage.POST;
         if (var11 == var21) {
            if (!this.ignoreSetColor) {
               float[] var8 = ((ColorConfig)this.config).getHsb();
               float[] var23 = new float[4];
               float var33 = var8[0];
               var23[0] = var33;
               float var35 = var8[1];
               var23[1] = var35;
               float var42 = var8[2];
               float var37 = 1.0F - var42;
               var23[2] = var37;
               float var39 = var8[3];
               var23[3] = var39;
               this.selectedColor = var23;
            }

            char[] var29 = Integer.toHexString(((ColorConfig)this.config).getRgb()).toCharArray();
            this.buffer = var29;
         }
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
      if (this.typing) {
         ColorConfig var8 = (ColorConfig)this.config;
         switch (var1) {
            case 256:
               char[] var30 = Integer.toHexString(var8.getRgb()).toCharArray();
               this.buffer = var30;
               this.typing = false;
               break;
            case 257:
               try {
                  ColorConfig var21 = var8;
                  char[] var47 = this.buffer;
                  String var35 = new String(var47);
                  String var36 = var35.trim();
                  Color var9 = var21.parseColor(var36);
                  Config var24 = this.config;
                  Color var37 = var9;
                  var24.setValue(var37);
               } catch (NumberFormatException var49) {
               }

               char[] var41 = Integer.toHexString(var8.getRgb()).toCharArray();
               this.buffer = var41;
               this.typing = false;
               break;
            case 259:
               if (this.buffer.length != 0) {
                  char[] var33 = this.buffer;
                  int var45 = this.buffer.length - 1;
                  char[] var34 = ArrayUtils.remove(var33, var45);
                  this.buffer = var34;
               }
         }
      }
   }

   @Override
   public void charTyped(char var1, int var2) {
      if (this.typing && this.buffer.length < 8 && this.isHexDigit(var1)) {
         char[] var16 = ArrayUtils.add(this.buffer, var1);
         this.buffer = var16;
      }
   }

   public boolean isHexDigit(char var1) {
      label35: {
         label40: {
            if (var1 >= '0') {
               if (var1 <= '9') {
                  return true;
               }

               char var5 = var1;
               byte var11 = 65;
               if (var5 < var11) {
                  break label40;
               }
            } else {
               char var14 = var1;
               byte var16 = 65;
               if (var14 < var16) {
                  break label40;
               }
            }

            if (var1 <= 'F') {
               return true;
            }

            char var7 = var1;
            byte var13 = 97;
            if (var7 < var13) {
               return false;
            }
            break label35;
         }

         char var15 = var1;
         byte var17 = 97;
         if (var15 < var17) {
            return false;
         }
      }

      boolean var9;
      if (var1 <= 'f') {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public float getPickerHeight() {
      float var2 = UI.floatVal1;
      float var4 = 29.0F * var2;
      if (((ColorConfig)this.config).allowAlpha()) {
         float var10 = var4;
         float var3 = UI.floatVal1;
         float var15 = 10.0F * var3;
         var4 = var10 + var15;
      }

      float var12 = var4;
      float var17 = this.width;
      float var19 = UI.floatVal1;
      float var18 = var17 * var19;
      return var12 + var18;
   }

   public void endTyping() {
      this.typing = false;
   }

   public String getInsertionPoint() {
      Interface31 var4 = this.idleTimer;
      Integer var15 = 250;
      if (var4.method1912(var15)) {
         MouseClickedHelper8 var6 = this;
         boolean var19;
         if (!this.idling) {
            var19 = true;
         } else {
            var19 = false;
         }

         var6.idling = var19;
         this.idleTimer.execute1919();
      }

      String var14;
      if (this.idling && this.typing) {
         var14 = "_";
      } else {
         var14 = "";
      }

      return var14;
   }

   public boolean isTyping() {
      return this.typing;
   }

   public float getScaledTime() {
      return (float)this.pickerAnimation.method2029();
   }
}
