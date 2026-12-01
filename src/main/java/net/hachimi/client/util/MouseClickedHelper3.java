package net.hachimi.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.ToJsonInterface;
import net.hachimi.client.api.enums.AstolfoMioEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;

public class MouseClickedHelper3 extends MouseClickedHelper implements ToJsonInterface<MouseClickedHelper3> {
   private final String name;
   private final COMBATMISCEnum category;
   private final List<MouseClickedHelper4> moduleButtons;
   private float off;
   private float inner;
   private boolean open;
   private boolean drag;
   private final Animation categoryAnimation;
   private MouseClickedHelper2 searchButton;

   public MouseClickedHelper3(COMBATMISCEnum var1, float var2, float var3, float var4, float var5) {
      super(var2, var3, var4, var5);
      CopyOnWriteArrayList var35 = new CopyOnWriteArrayList();
      this.moduleButtons = var35;
      LINEARSINEINEnum var11 = LINEARSINEINEnum.CUBIC_OUT;
      Animation var36 = new Animation(false, 200.0F, var11);
      this.categoryAnimation = var36;
      this.category = var1;
      String var39 = TWOBTWOTHelper.method2062(var1);
      this.name = var39;

      for (Module var14 : Managers.manager2.getList530()) {
         if (var14.getCOMBATMISCEnum95() == var1) {
            List var30 = this.moduleButtons;
            Module var46 = var14;
            MouseClickedHelper4 var41 = new MouseClickedHelper4(var46, this, var2, var3);
            boolean var31 = var30.add(var41);
         }
      }

      COMBATMISCEnum var42 = COMBATMISCEnum.CLIENT;
      if (var1 == var42) {
         MouseClickedHelper2 var43 = new MouseClickedHelper2(this, var2, var3);
         this.searchButton = var43;
      }

      this.setOpen(true);
   }

   public MouseClickedHelper3(COMBATMISCEnum var1, float var2, float var3) {
      this(var1, var2, var3, 105.0F, 15.0F);
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4) {
      float var18 = UI.floatVal1;
      float var196 = Helper12.method76() + 6.0F;
      this.setHeight(var196);
      if (this.drag) {
         float var197 = this.x;
         float var272 = ClickGuiScreen.MOUSE_X;
         float var394 = this.px;
         float var273 = var272 - var394;
         float var198 = var197 + var273;
         this.x = var198;
         float var199 = this.y;
         float var275 = ClickGuiScreen.MOUSE_Y;
         float var396 = this.py;
         float var276 = var275 - var396;
         float var200 = var199 + var276;
         this.y = var200;
      }

      AstolfoMioEnum var19 = UI.getAstolfoMioEnum848();
      float var194;
      if (var19.isFlag865()) {
         float var270 = var18;
         var194 = 0.5F * var270;
      } else {
         var194 = 0.0F;
      }

      float var20 = var194;
      float var277 = var18;
      float var202 = 1.5F * var277;
      this.fheight = var202;
      if (this.searchButton != null) {
         float var203 = this.fheight;
         float var280 = this.searchButton.getHeight();
         float var9 = var18;
         float var398 = 4.0F * var9;
         float var281 = var280 + var398;
         float var204 = var203 + var281;
         this.fheight = var204;
      }

      Iterator var21 = this.moduleButtons.iterator();

      while (true) {
         MouseClickedHelper4 var22;
         while (true) {
            if (!var21.hasNext()) {
               UI var96 = UI.getUIModule845();
               double var224 = this.y;
               int var815 = var96.method802(var224);
               int var99;
               if (UI.isFlag87()) {
                  var99 = -16777216;
               } else {
                  var99 = -1;
               }

               int var816 = var99;
               float var192;
               if (var19.isFlag868()) {
                  float var226 = var18;
                  var192 = 1.5F * var226;
               } else {
                  var192 = 0.0F;
               }

               float var191;
               float var817;
               label124: {
                  var817 = var192;
                  if (!var19.isFlag868()) {
                     if (var19.isFlag865()) {
                        float var830 = 0.5F;
                        float var837 = var18;
                        var191 = var830 * var837;
                        break label124;
                     }

                     if (!var19.isFlag863()) {
                        float var109 = 0.5F;
                        float var227 = var18;
                        var191 = var109 * var227;
                        break label124;
                     }
                  }

                  var191 = 0.0F;
               }

               float var818 = var191;
               float var111 = this.width;
               float var228 = var18;
               float var819 = var111 * var228;
               float var114 = this.height;
               float var229 = var18;
               float var820 = var114 * var229;
               double var27 = this.categoryAnimation.method2029();
               if (var27 > 0.009999999776482582) {
                  double var232 = this.x;
                  float var417 = this.y;
                  float var472 = var820;
                  double var419 = var417 + var472;
                  float var566 = this.x;
                  float var11 = var819;
                  double var568 = var566 + var11;
                  float var670 = this.y;
                  float var13 = var820;
                  double var672 = var670 + var13;
                  double var774 = this.fheight;
                  double var16 = var27;
                  double var776 = var774 * var16;
                  double var674 = var672 + var776;
                  this.enableScissor(var232, var419, var568, var674);
                  float var305 = this.x;
                  float var473 = var18;
                  float var422 = 1.5F * var473;
                  float var306 = var305 + var422;
                  float var423 = var818;
                  double var308 = var306 - var423;
                  float var475 = this.y;
                  float var570 = var820;
                  double var477 = var475 + var570;
                  float var594 = var819;
                  float var704 = var18;
                  float var677 = 3.0F * var704;
                  float var595 = var594 - var677;
                  float var679 = var818 * 2.0F;
                  double var597 = var595 + var679;
                  float var707 = this.fheight;
                  float var15 = var18;
                  float var779 = 1.5F * var15;
                  float var708 = var707 - var779;
                  float var780 = var818;
                  double var710 = var708 + var780;
                  int var793 = var19.getColor866().getRGB();
                  this.fill(var1, var308, var477, var597, var710, var793);
                  float var29 = this.y;
                  if (this.searchButton != null) {
                     MouseClickedHelper2 var130 = this.searchButton;
                     float var311 = this.x;
                     float var479 = var18;
                     float var425 = 2.0F * var479;
                     float var312 = var311 + var425;
                     float var427 = this.y;
                     float var480 = var820;
                     float var428 = var427 + var480;
                     float var571 = var18;
                     float var482 = 2.0F * var571;
                     float var429 = var428 + var482;
                     var130.render(var1, var312, var429, var2, var3, var4);
                     float var131 = var29;
                     float var238 = this.searchButton.getHeight();
                     float var430 = var18;
                     float var314 = 4.0F * var430;
                     float var239 = var238 + var314;
                     var29 = var131 + var239;
                  }

                  float var240 = var29;
                  float var315 = var820;
                  float var241 = var240 + var315;
                  float var316 = var20;
                  float var242 = var241 + var316;
                  this.off = var242;
                  float var244 = this.off;
                  this.inner = var244;

                  for (MouseClickedHelper4 var31 : this.moduleButtons) {
                     if (MouseClickedHelper2.SEARCH_TEXT != null) {
                        if (MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
                           MouseClickedHelper4 var831 = var31;
                           DrawContext var838 = var1;
                           MouseClickedHelper3 var846 = this;
                           float var847 = var846.x;
                           float var859 = 1.5F;
                           float var865 = var18;
                           float var860 = var859 * var865;
                           float var848 = var847 + var860;
                           MouseClickedHelper3 var861 = this;
                           float var862 = var861.inner;
                           float var866 = var2;
                           float var868 = var3;
                           float var869 = var4;
                           var831.render(var838, var848, var862, var866, var868, var869);
                           MouseClickedHelper3 var832 = this;
                           float var839 = var832.off;
                           MouseClickedHelper4 var849 = var31;
                           float var850 = var849.getHeight();
                           float var863 = var20;
                           float var851 = var850 + var863;
                           double var852 = var851;
                           double var867 = var27;
                           double var853 = var852 * var867;
                           float var854 = (float)var853;
                           float var840 = var839 + var854;
                           var832.off = var840;
                           MouseClickedHelper3 var833 = this;
                           float var841 = var833.inner;
                           MouseClickedHelper4 var855 = var31;
                           float var856 = var855.getHeight();
                           float var864 = var20;
                           float var857 = var856 + var864;
                           float var842 = var841 + var857;
                           var833.inner = var842;
                           continue;
                        }

                        String var186 = var31.getModule().getName().toLowerCase();
                        String var264 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
                        if (!var186.contains(var264)) {
                           continue;
                        }
                     }

                     MouseClickedHelper4 var188 = var31;
                     DrawContext var265 = var1;
                     MouseClickedHelper3 var380 = this;
                     float var381 = var380.x;
                     float var466 = 1.5F;
                     float var562 = var18;
                     float var467 = var466 * var562;
                     float var382 = var381 + var467;
                     MouseClickedHelper3 var468 = this;
                     float var469 = var468.inner;
                     float var563 = var2;
                     float var593 = var3;
                     float var669 = var4;
                     var188.render(var265, var382, var469, var563, var593, var669);
                     MouseClickedHelper3 var189 = this;
                     float var266 = var189.off;
                     MouseClickedHelper4 var383 = var31;
                     float var384 = var383.getHeight();
                     float var470 = var20;
                     float var385 = var384 + var470;
                     double var386 = var385;
                     double var564 = var27;
                     double var388 = var386 * var564;
                     float var390 = (float)var388;
                     float var267 = var266 + var390;
                     var189.off = var267;
                     MouseClickedHelper3 var190 = this;
                     float var268 = var190.inner;
                     MouseClickedHelper4 var391 = var31;
                     float var392 = var391.getHeight();
                     float var471 = var20;
                     float var393 = var392 + var471;
                     float var269 = var268 + var393;
                     var190.inner = var269;
                  }

                  this.disableScissor();
                  if (!var19.isFlag868()) {
                     int var822 = UI.getColor847().getRGB();
                     float var318 = this.x;
                     float var431 = var819;
                     float var319 = var318 + var431;
                     float var484 = var18;
                     float var433 = 1.5F * var484;
                     float var320 = var319 - var433;
                     float var434 = var818;
                     double var322 = var320 + var434;
                     float var486 = this.y;
                     float var573 = var820;
                     double var488 = var486 + var573;
                     float var680 = var18;
                     float var601 = 1.5F * var680;
                     float var681 = var818;
                     double var603 = var601 - var681;
                     double var714 = this.fheight;
                     double var794 = var27;
                     double var716 = var714 * var794;
                     int var796 = var822;
                     this.fill(var1, var322, var488, var603, var716, var796);
                     double var326 = this.x;
                     float var491 = this.y;
                     float var574 = var820;
                     double var493 = var491 + var574;
                     float var682 = var18;
                     float var606 = 1.5F * var682;
                     float var683 = var818;
                     double var608 = var606 - var683;
                     double var720 = this.fheight;
                     double var797 = var27;
                     double var722 = var720 * var797;
                     int var799 = var822;
                     this.fill(var1, var326, var493, var608, var722, var799);
                     float var329 = this.x;
                     float var495 = var18;
                     float var436 = 1.5F * var495;
                     float var330 = var329 + var436;
                     float var437 = var818;
                     double var332 = var330 - var437;
                     float var497 = this.y;
                     float var575 = var820;
                     double var499 = var497 + var575;
                     double var612 = this.fheight;
                     double var724 = var27;
                     double var614 = var612 * var724;
                     double var501 = var499 + var614;
                     float var684 = var18;
                     double var618 = 1.5F * var684;
                     double var503 = var501 - var618;
                     double var621 = var818;
                     double var505 = var503 + var621;
                     float var623 = var819;
                     float var726 = var18;
                     float var686 = 3.0F * var726;
                     float var624 = var623 - var686;
                     float var688 = var818 * 2.0F;
                     double var626 = var624 + var688;
                     float var781 = var18;
                     float var729 = 1.5F * var781;
                     float var782 = var818;
                     double var731 = var729 - var782;
                     int var800 = var822;
                     this.fill(var1, var332, var505, var626, var731, var800);
                  }

                  if (var19.isFlag861()) {
                     float var335 = this.x;
                     float var438 = var819;
                     float var336 = var335 + var438;
                     float var439 = var817;
                     double var338 = var336 - var439;
                     float var508 = this.y;
                     float var576 = var820;
                     double var510 = var508 + var576;
                     float var689 = var18;
                     double var630 = 0.5F * var689;
                     float var734 = this.fheight;
                     float var783 = var817;
                     double var736 = var734 - var783;
                     double var801 = var27;
                     double var738 = var736 * var801;
                     int var803 = var815;
                     this.fill(var1, var338, var510, var630, var738, var803);
                     float var341 = this.x;
                     float var512 = var18;
                     float var441 = 0.5F * var512;
                     float var342 = var341 - var441;
                     float var442 = var817;
                     double var344 = var342 + var442;
                     float var514 = this.y;
                     float var577 = var820;
                     double var516 = var514 + var577;
                     float var690 = var18;
                     double var634 = 0.5F * var690;
                     float var741 = this.fheight;
                     float var784 = var817;
                     double var743 = var741 - var784;
                     double var804 = var27;
                     double var745 = var743 * var804;
                     int var806 = var815;
                     this.fill(var1, var344, var516, var634, var745, var806);
                  }
               }

               float var347 = this.x;
               float var443 = var817;
               double var349 = var347 + var443;
               double var520 = this.y;
               float var636 = var819;
               float var692 = var817 * 2.0F;
               double var638 = var636 - var692;
               double var749 = var820;
               int var808 = UI.getColor847().getRGB();
               this.fill(var1, var349, var520, var638, var749, var808);
               if (var19.isFlag861()) {
                  float var352 = this.x;
                  float var444 = var819;
                  float var353 = var352 + var444;
                  float var445 = var817;
                  double var355 = var353 - var445;
                  double var524 = this.y;
                  float var693 = var18;
                  double var642 = 0.5F * var693;
                  float var751 = var820;
                  float var809 = var18;
                  float var786 = 0.5F * var809;
                  double var753 = var751 + var786;
                  int var810 = var815;
                  this.fill(var1, var355, var524, var642, var753, var810);
                  float var358 = this.x;
                  float var526 = var18;
                  float var447 = 0.5F * var526;
                  float var359 = var358 - var447;
                  float var448 = var817;
                  double var361 = var359 + var448;
                  double var529 = this.y;
                  float var694 = var18;
                  double var646 = 0.5F * var694;
                  float var755 = var820;
                  float var811 = var18;
                  float var788 = 0.5F * var811;
                  double var757 = var755 + var788;
                  int var812 = var815;
                  this.fill(var1, var361, var529, var646, var757, var812);
                  float var364 = this.x;
                  float var531 = var18;
                  float var450 = 0.5F * var531;
                  float var365 = var364 - var450;
                  float var451 = var817;
                  double var367 = var365 + var451;
                  float var533 = this.y;
                  float var648 = var18;
                  float var579 = 0.5F * var648;
                  double var535 = var533 - var579;
                  float var649 = var819;
                  float var759 = var18;
                  float var696 = 1.0F * var759;
                  float var650 = var649 + var696;
                  float var698 = var817 * 2.0F;
                  double var652 = var650 - var698;
                  float var789 = var18;
                  double var763 = 0.5F * var789;
                  int var813 = var815;
                  this.fill(var1, var367, var535, var652, var763, var813);
                  float var370 = this.x;
                  float var537 = var18;
                  float var453 = 0.5F * var537;
                  float var371 = var370 - var453;
                  float var454 = var817;
                  double var373 = var371 + var454;
                  float var539 = this.y;
                  float var580 = var820;
                  double var541 = var539 + var580;
                  float var655 = this.fheight;
                  float var699 = var817;
                  double var657 = var655 - var699;
                  double var765 = var27;
                  double var659 = var657 * var765;
                  double var543 = var541 + var659;
                  float var661 = var819;
                  float var767 = var18;
                  float var701 = 1.0F * var767;
                  float var662 = var661 + var701;
                  float var703 = var817 * 2.0F;
                  double var664 = var662 - var703;
                  float var790 = var18;
                  double var771 = 0.5F * var790;
                  int var814 = var815;
                  this.fill(var1, var373, var543, var664, var771, var814);
               }

               String var821 = UI.method387(this.name);
               if (!var19.isFlag862()) {
                  String var375 = var821;
                  float var456 = this.x;
                  float var581 = var18;
                  float var546 = 5.0F * var581;
                  float var457 = var456 + var546;
                  float var548 = this.y;
                  float var666 = var18;
                  float var583 = 4.0F * var666;
                  float var549 = var548 + var583;
                  int var584 = var816;
                  this.drawStringScaled(var1, var375, var457, var549, var584);
               } else {
                  if (!this.category.getString96().isEmpty()) {
                     String var378 = this.category.getString96();
                     float var459 = this.x;
                     float var585 = var18;
                     float var551 = 4.0F * var585;
                     float var460 = var459 + var551;
                     float var553 = this.y;
                     float var667 = var18;
                     float var587 = 5.0F * var667;
                     float var554 = var553 + var587;
                     int var588 = var816;
                     this.drawIconScaled(var1, var378, var460, var554, var588);
                  }

                  float var174 = Helper12.method71(var821);
                  float var261 = var18;
                  float var823 = var174 * var261;
                  String var379 = var821;
                  float var462 = this.x;
                  float var555 = var819;
                  float var463 = var462 + var555;
                  float var556 = var823;
                  float var464 = var463 - var556;
                  float var589 = var18;
                  float var558 = 5.0F * var589;
                  float var465 = var464 - var558;
                  float var560 = this.y;
                  float var668 = var18;
                  float var591 = 4.0F * var668;
                  float var561 = var560 + var591;
                  int var592 = var816;
                  this.drawStringScaled(var1, var379, var465, var561, var592);
               }

               float var257 = ClickGuiScreen.MOUSE_X;
               this.px = var257;
               float var259 = ClickGuiScreen.MOUSE_Y;
               this.py = var259;
               return;
            }

            var22 = (MouseClickedHelper4)var21.next();
            if (MouseClickedHelper2.SEARCH_TEXT != null) {
               if (MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
                  MouseClickedHelper3 var824 = this;
                  float var834 = var824.fheight;
                  MouseClickedHelper4 var843 = var22;
                  float var844 = var843.getHeight();
                  float var858 = var20;
                  float var845 = var844 + var858;
                  float var835 = var834 + var845;
                  var824.fheight = var835;
                  MouseClickedHelper4 var825 = var22;
                  float var826 = var825.getScaledTime();
                  float var836 = 0.01F;
                  float var870;
                  int var827 = (var870 = var826 - var836) == 0.0F ? 0 : (var870 < 0.0F ? -1 : 1);
                  if (var827 < 0) {
                     continue;
                  }
                  break;
               }

               String var58 = var22.getModule().getName().toLowerCase();
               String var206 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
               if (!var58.contains(var206)) {
                  continue;
               }
            }

            MouseClickedHelper3 var60 = this;
            float var207 = var60.fheight;
            MouseClickedHelper4 var282 = var22;
            float var283 = var282.getHeight();
            float var399 = var20;
            float var284 = var283 + var399;
            float var208 = var207 + var284;
            var60.fheight = var208;
            MouseClickedHelper4 var61 = var22;
            float var62 = var61.getScaledTime();
            float var209 = 0.01F;
            float var871;
            int var63 = (var871 = var62 - var209) == 0.0F ? 0 : (var871 < 0.0F ? -1 : 1);
            if (var63 >= 0) {
               break;
            }
         }

         float var210 = this.fheight;
         float var400 = var18;
         float var286 = 2.0F * var400;
         float var402 = var22.getScaledTime();
         float var287 = var286 * var402;
         float var211 = var210 + var287;
         this.fheight = var211;

         for (ConfigHelper var24 : var22.getConfigButtons()) {
            if (var24.getConfig().isVisible()) {
               float var212 = this.fheight;
               float var289 = var24.getHeight();
               float var404 = var22.getScaledTime();
               float var290 = var289 * var404;
               float var213 = var212 + var290;
               this.fheight = var213;
               if (var19.isFlag865()) {
                  float var214 = this.fheight;
                  float var405 = var18;
                  float var292 = 0.5F * var405;
                  float var407 = var22.getScaledTime();
                  float var293 = var292 * var407;
                  float var215 = var214 + var293;
                  this.fheight = var215;
               }

               if (var24 instanceof MouseClickedHelper8 var25) {
                  if (var25.getScaledTime() > 0.01F) {
                     float var220 = this.fheight;
                     float var299 = var25.getPickerHeight();
                     float var413 = var25.getScaledTime();
                     float var300 = var299 * var413;
                     float var415 = var22.getScaledTime();
                     float var301 = var300 * var415;
                     float var221 = var220 + var301;
                     this.fheight = var221;
                     continue;
                  }

                  ConfigHelper var87 = var24;
                  boolean var88 = var87 instanceof MouseClickedHelper9;
                  if (!var88) {
                     continue;
                  }
               } else {
                  ConfigHelper var828 = var24;
                  boolean var829 = var828 instanceof MouseClickedHelper9;
                  if (!var829) {
                     continue;
                  }
               }

               MouseClickedHelper9 var26 = (MouseClickedHelper9)var24;
               if (var26.getDropdownFactor() > 0.01F) {
                  float var218 = this.fheight;
                  float var295 = var26.getDropdownHeight();
                  float var409 = var26.getDropdownFactor();
                  float var296 = var295 * var409;
                  float var411 = var22.getScaledTime();
                  float var297 = var296 * var411;
                  float var219 = var218 + var297;
                  this.fheight = var219;
               }
            }
         }
      }
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      super.mouseClicked(var1, var3, var5);
      if (var5 == 1) {
         if (this.isWithin(var1, var3)) {
            MouseClickedHelper3 var17 = this;
            boolean var51;
            if (!this.open) {
               var51 = true;
            } else {
               var51 = false;
            }

            var17.open = var51;
            Animation var19 = this.categoryAnimation;
            boolean var53 = this.open;
            var19.setValue2027(var53);
            if (UI.getUIModule845().isFlag764()) {
               HachimiclientManager var22 = Managers.hachimiclientManager;
               SoundEvent var54 = HachimiclientManager.SOUNDEVENT;
               var22.setValue737(var54);
               return;
            }

            return;
         }

         MouseClickedHelper3 var23 = this;
         boolean var24 = var23.isOpen();
         if (!var24) {
            return;
         }
      } else {
         MouseClickedHelper3 var69 = this;
         boolean var70 = var69.isOpen();
         if (!var70) {
            return;
         }
      }

      if (this.searchButton != null) {
         this.searchButton.mouseClicked(var1, var3, var5);
      }

      for (MouseClickedHelper4 var13 : this.moduleButtons) {
         if (MouseClickedHelper2.SEARCH_TEXT != null) {
            if (MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
               MouseClickedHelper4 var71 = var13;
               double var72 = var1;
               double var73 = var3;
               int var74 = var5;
               var71.mouseClicked(var72, var73, var74);
               continue;
            }

            String var43 = var13.getModule().getName().toLowerCase();
            String var58 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
            if (!var43.contains(var58)) {
               continue;
            }
         }

         MouseClickedHelper4 var45 = var13;
         double var59 = var1;
         double var65 = var3;
         int var68 = var5;
         var45.mouseClicked(var59, var65, var68);
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      super.mouseReleased(var1, var3, var5);
      this.drag = false;
      if (this.isOpen()) {
         if (this.searchButton != null) {
            this.searchButton.mouseReleased(var1, var3, var5);
         }

         for (MouseClickedHelper4 var13 : this.moduleButtons) {
            if (MouseClickedHelper2.SEARCH_TEXT != null) {
               if (MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
                  MouseClickedHelper4 var51 = var13;
                  double var52 = var1;
                  double var53 = var3;
                  int var54 = var5;
                  var51.mouseReleased(var52, var53, var54);
                  continue;
               }

               String var35 = var13.getModule().getName().toLowerCase();
               String var42 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
               if (!var35.contains(var42)) {
                  continue;
               }
            }

            MouseClickedHelper4 var37 = var13;
            double var43 = var1;
            double var47 = var3;
            int var50 = var5;
            var37.mouseReleased(var43, var47, var50);
         }
      }
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
      super.keyPressed(var1, var2, var3);
      if (this.isOpen()) {
         if (this.searchButton != null) {
            this.searchButton.keyPressed(var1, var2, var3);
         }

         for (MouseClickedHelper4 var9 : this.moduleButtons) {
            if (MouseClickedHelper2.SEARCH_TEXT != null) {
               if (MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
                  MouseClickedHelper4 var41 = var9;
                  int var42 = var1;
                  int var43 = var2;
                  int var44 = var3;
                  var41.keyPressed(var42, var43, var44);
                  continue;
               }

               String var30 = var9.getModule().getName().toLowerCase();
               String var35 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
               if (!var30.contains(var35)) {
                  continue;
               }
            }

            MouseClickedHelper4 var32 = var9;
            int var36 = var1;
            int var38 = var2;
            int var40 = var3;
            var32.keyPressed(var36, var38, var40);
         }
      }
   }

   @Override
   public void charTyped(char var1, int var2) {
      super.charTyped(var1, var2);
      if (this.isOpen()) {
         if (this.searchButton != null) {
            this.searchButton.charTyped(var1, var2);
         }

         for (MouseClickedHelper4 var7 : this.moduleButtons) {
            if (MouseClickedHelper2.SEARCH_TEXT != null) {
               if (!MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
                  String var28 = var7.getModule().getName().toLowerCase();
                  String var33 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
                  if (!var28.contains(var33)) {
                     continue;
                  }
               }

               MouseClickedHelper4 var30 = var7;
               char var34 = var1;
               int var36 = var2;
               var30.charTyped(var34, var36);
            } else {
               MouseClickedHelper4 var37 = var7;
               char var38 = var1;
               int var39 = var2;
               var37.charTyped(var38, var39);
            }
         }
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var4 = var1;
      JsonObject var5 = var4;
      String var20 = this.category.name();
      var5.addProperty("category", var20);
      JsonObject var6 = var4;
      Float var24 = this.getX();
      var6.addProperty("x", var24);
      JsonObject var7 = var4;
      Float var28 = this.getY();
      var7.addProperty("y", var28);
      JsonObject var8 = var4;
      Boolean var32 = this.isOpen();
      var8.addProperty("open", var32);
      return var4;
   }

   public MouseClickedHelper3 fromJson(JsonObject var1) {
      if (var1.has("x") && var1.has("y") && var1.has("open")) {
         JsonElement var6 = var1.get("x");
         JsonElement var7 = var1.get("y");
         JsonElement var8 = var1.get("open");
         float var35 = var6.getAsFloat();
         float var44 = var7.getAsFloat();
         this.setPos(var35, var44);
         boolean var37 = var8.getAsBoolean();
         this.setOpen(var37);
      }

      return null;
   }

   public boolean isWithinTotal(float var1, float var2) {
      double var12 = var1;
      double var14 = var2;
      double var17 = this.x;
      double var20 = this.y;
      float var22 = this.width;
      float var9 = UI.floatVal1;
      double var24 = var22 * var9;
      double var27 = this.getTotalHeight();
      return this.isMouseOver(var12, var14, var17, var20, var24, var27);
   }

   public void offset(float var1) {
      float var6 = this.off + var1;
      this.off = var6;
      float var8 = this.inner + var1;
      this.inner = var8;
   }

   public COMBATMISCEnum getCategory() {
      return this.category;
   }

   public boolean isOpen() {
      boolean var10;
      if (this.open) {
         if (this.categoryAnimation.method2029() > 0.10000000149011612) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   public void setOpen(boolean var1) {
      this.open = var1;
      this.categoryAnimation.setValue2027(var1);
   }

   public float getTotalHeight() {
      float var3 = this.height;
      float var2 = UI.floatVal1;
      float var4 = var3 * var2;
      float var7 = this.fheight;
      return var4 + var7;
   }

   public List<MouseClickedHelper4> getModuleButtons() {
      return this.moduleButtons;
   }

   public void setDragging(boolean var1) {
      this.drag = var1;
   }

   public boolean isDragging() {
      return this.drag;
   }

   public MouseClickedHelper2 getSearchButton() {
      return this.searchButton;
   }
}
