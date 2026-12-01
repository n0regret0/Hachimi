package net.hachimi.client.util;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.enums.AstolfoMioEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.sound.SoundEvent;

public class MouseClickedHelper4 extends AnimatedButtonColorHelper {
   private static final Color GRAY_COLOR;
   private static final DecimalFormat HOVER_FORMAT;
   private final Module module;
   private final List<ConfigHelper<?>> configComponents;
   private final Animation settingsAnimation;
   private final Helper122 hoverOffsetAnimation;
   private float off;
   private boolean open;

   public MouseClickedHelper4(Module var1, MouseClickedHelper3 var2, float var3, float var4) {
      super(var2, var3, var4, 102.0F, 13.0F);
      CopyOnWriteArrayList var89 = new CopyOnWriteArrayList();
      this.configComponents = var89;
      LINEARSINEINEnum var130 = LINEARSINEINEnum.CUBIC_OUT;
      Animation var90 = new Animation(false, 200.0F, var130);
      this.settingsAnimation = var90;
      Helper122 var91 = new Helper122();
      this.hoverOffsetAnimation = var91;
      this.module = var1;

      for (Config var14 : var1.getConfigs()) {
         if (!var14.getName().equalsIgnoreCase("Enabled")) {
            if (var14.getValue() instanceof Boolean) {
               List var35 = this.configComponents;
               Config var131 = var14;
               MouseClickedHelper7 var96 = new MouseClickedHelper7(var2, this, var131, var3, var4);
               boolean var36 = var35.add(var96);
            } else if (var14.getValue() instanceof Double) {
               List var87 = this.configComponents;
               Config var140 = var14;
               MouseClickedHelper11 var105 = new MouseClickedHelper11(var2, this, var140, var3, var4);
               boolean var88 = var87.add(var105);
            } else if (var14.getValue() instanceof Float) {
               List var84 = this.configComponents;
               Config var139 = var14;
               MouseClickedHelper11 var104 = new MouseClickedHelper11(var2, this, var139, var3, var4);
               boolean var85 = var84.add(var104);
            } else if (var14.getValue() instanceof Integer) {
               List var81 = this.configComponents;
               Config var138 = var14;
               MouseClickedHelper11 var103 = new MouseClickedHelper11(var2, this, var138, var3, var4);
               boolean var82 = var81.add(var103);
            } else if (var14.getValue() instanceof Enum) {
               List var50 = this.configComponents;
               Config var132 = var14;
               MouseClickedHelper9 var97 = new MouseClickedHelper9(var2, this, var132, var3, var4);
               boolean var51 = var50.add(var97);
            } else if (var14.getValue() instanceof String) {
               List var78 = this.configComponents;
               Config var137 = var14;
               MouseClickedHelper12 var102 = new MouseClickedHelper12(var2, this, var137, var3, var4);
               boolean var79 = var78.add(var102);
            } else if (var14.getValue() instanceof ToJsonHelper) {
               List var75 = this.configComponents;
               Config var136 = var14;
               MouseClickedHelper5 var101 = new MouseClickedHelper5(var2, this, var136, var3, var4);
               boolean var76 = var75.add(var101);
            } else if (var14.getValue() instanceof Color) {
               List var62 = this.configComponents;
               Config var133 = var14;
               MouseClickedHelper8 var98 = new MouseClickedHelper8(var2, this, var133, var3, var4);
               boolean var63 = var62.add(var98);
            } else if (var14 instanceof BlockListConfig) {
               List var67 = this.configComponents;
               Config var134 = var14;
               MouseClickedHelper6 var99 = new MouseClickedHelper6(var2, this, var134, var3, var4);
               boolean var68 = var67.add(var99);
            } else if (var14 instanceof ItemListConfig) {
               List var72 = this.configComponents;
               Config var135 = var14;
               MouseClickedHelper10 var100 = new MouseClickedHelper10(var2, this, var135, var3, var4);
               boolean var73 = var72.add(var100);
            }
         }
      }

      this.open = false;
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4) {
      float var12 = this.x;
      float var13 = this.y;
      this.render(var1, var12, var13, var2, var3, var4);
   }

   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var21 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var293 = UI.getUIModule845().method77();
      float var227 = var8 + var293;
      this.setHeight(var227);
      this.x = var2;
      this.y = var3;
      boolean var22 = this.isWithin(var4, var5);
      boolean var41 = var22;
      boolean var233 = this.hoverAnimation.isFlag2028();
      if (var41 != var233) {
         Animation var43 = this.hoverAnimation;
         boolean var234 = var22;
         var43.setValue2027(var234);
      }

      AstolfoMioEnum var23 = UI.getAstolfoMioEnum848();
      Module var26 = this.module;
      boolean var224;
      if (var26 instanceof Toggle) {
         if (((Toggle)var26).isFlag84()) {
            var224 = true;
         } else {
            var224 = false;
         }
      } else {
         var224 = true;
      }

      boolean var24 = var224;
      int var223;
      if (UI.isFlag87()) {
         var223 = -16777216;
      } else {
         var223 = -1;
      }

      byte var558 = (byte)var223;
      Color var559 = null;
      if (var23.isFlag863()) {
         boolean var290 = var24;
         boolean var345 = var22;
         var559 = this.getAnimatedButtonColor(var290, var345);
         int var347 = var559.getRGB();
         this.rect(var1, var347);
         int var222;
         if (UI.getUIModule845().isFlag769() && !var24) {
            var222 = -5592406;
         } else {
            var222 = var558;
         }

         int var564 = var222;
         String var348 = UI.method387(this.module.getName());
         float var471 = var21;
         float var431 = 3.0F * var471;
         float var390 = var2 + var431;
         float var473 = UI.getUIModule845().method137();
         float var501 = var21;
         float var474 = var473 * var501;
         float var433 = var3 + var474;
         int var475 = var564;
         this.drawStringScaled(var1, var348, var390, var433, var475);
      } else {
         Color var225;
         if (!var24) {
            if (UI.getUIModule845().isFlag769()) {
               var225 = GRAY_COLOR;
            } else {
               byte var344 = var558;
               var225 = new Color(var344);
            }
         } else {
            UI var295 = UI.getUIModule845();
            double var350 = this.y;
            int var296 = var295.method802(var350);
            var225 = new Color(var296);
         }

         Color var235 = var225;
         LINEARSINEINEnum var11 = LINEARSINEINEnum.QUINT_OUT;
         int var28 = this.animateColor(var235, 150L, var11).getRGB();
         var1.getMatrices().push();
         double var63 = -1.0;
         Helper122 var300 = this.hoverOffsetAnimation;
         double var387;
         if (var22) {
            var387 = 1.0;
         } else {
            var387 = 0.0;
         }

         LINEARSINEINEnum var15 = LINEARSINEINEnum.QUAD_OUT;
         double var301 = var300.method2055(var387, 50L, var15);
         double var29 = var63 * var301;

         try {
            DecimalFormat var67 = HOVER_FORMAT;
            double var236 = var29;
            var29 = Double.parseDouble(var67.format(var236));
         } catch (NumberFormatException var581) {
         }

         MatrixStack var73 = var1.getMatrices();
         double var353 = var29;
         double var435 = var21;
         double var355 = var353 * var435;
         var73.translate(0.0, var355, 0.0);
         String var303 = UI.method387(this.module.getName());
         float var439 = var21;
         float var392 = 3.0F * var439;
         float var358 = var2 + var392;
         float var441 = UI.getUIModule845().method137();
         float var14 = var21;
         float var442 = var441 * var14;
         float var394 = var3 + var442;
         int var443 = var28;
         this.drawStringScaled(var1, var303, var358, var394, var443);
         var1.getMatrices().pop();
      }

      if (ClickGuiScreen.SHIFT_HELD) {
         Module var565 = this.module;
         if (var565 instanceof Toggle) {
            int var208;
            if (((Toggle)var565).isHidden()) {
               var208 = -8355712;
            } else {
               var208 = var558;
            }

            int var566 = var208;
            float var398 = this.width - 11.5F;
            float var445 = var21;
            float var399 = var398 * var445;
            float var361 = var2 + var399;
            float var447 = UI.getUIModule845().method137();
            float var476 = var21;
            float var448 = var447 * var476;
            float var401 = var3 + var448;
            int var450 = Helper116.method1984(var566, 255);
            this.drawIconScaled(var1, "a", var361, var401, var450);
         }
      }

      if (UI.getUIModule845().isFlag768()) {
         float var96 = Helper12.method71("*");
         float var243 = var21;
         float var561 = var96 * var243;
         float var405 = this.width - 4.0F;
         float var452 = var21;
         float var406 = var405 * var452;
         float var364 = var2 + var406;
         float var407 = var561;
         float var365 = var364 - var407;
         float var479 = UI.getUIModule845().method137();
         float var454 = 1.0F + var479;
         float var480 = var21;
         float var455 = var454 * var480;
         float var409 = var3 + var455;
         byte var456 = var558;
         this.drawStringScaled(var1, "*", var365, var409, var456);
      }

      double var562 = this.settingsAnimation.method2029();
      if (!(var562 > 0.009999999776482582)) {
         for (ConfigHelper var570 : this.configComponents) {
            if (var570 instanceof MouseClickedHelper5) {
               ((MouseClickedHelper5)var570).setListening(false);
            }

            if (var570 instanceof MouseClickedHelper12) {
               ((MouseClickedHelper12)var570).endTyping();
            }

            if (var570 instanceof MouseClickedHelper8) {
               ((MouseClickedHelper8)var570).endTyping();
            }

            if (var570 instanceof MouseClickedHelper11) {
               ((MouseClickedHelper11)var570).endTyping();
            }
         }
      } else {
         float var246 = this.y;
         float var312 = this.height;
         float var366 = var21;
         float var313 = var312 * var366;
         float var247 = var246 + var313;
         float var367 = var21;
         float var315 = 0.5F * var367;
         float var248 = var247 + var315;
         this.off = var248;
         float var568 = 0.0F;
         float var179;
         if (var23.isFlag865()) {
            float var288 = var21;
            var179 = 0.5F * var288;
         } else {
            var179 = 0.0F;
         }

         float var31 = var179;

         for (ConfigHelper var33 : this.configComponents) {
            if (var33.getConfig().isVisible()) {
               float var121 = var568;
               float var250 = var33.getHeight();
               float var316 = var31;
               float var251 = var250 + var316;
               var568 = var121 + var251;
               if (var33 instanceof MouseClickedHelper8 var34) {
                  if (var34.getScaledTime() > 0.01F) {
                     float var139 = var568;
                     float var259 = var34.getPickerHeight();
                     float var322 = var34.getScaledTime();
                     float var260 = var259 * var322;
                     float var324 = this.getScaledTime();
                     float var261 = var260 * var324;
                     var568 = var139 + var261;
                     continue;
                  }

                  ConfigHelper var130 = var33;
                  boolean var131 = var130 instanceof MouseClickedHelper9;
                  if (!var131) {
                     continue;
                  }
               } else {
                  ConfigHelper var582 = var33;
                  boolean var583 = var582 instanceof MouseClickedHelper9;
                  if (!var583) {
                     continue;
                  }
               }

               MouseClickedHelper9 var35 = (MouseClickedHelper9)var33;
               if (var35.getDropdownFactor() > 0.01F) {
                  float var137 = var568;
                  float var255 = var35.getDropdownHeight();
                  float var318 = var35.getDropdownFactor();
                  float var256 = var255 * var318;
                  float var320 = this.getScaledTime();
                  float var257 = var256 * var320;
                  var568 = var137 + var257;
               }
            }
         }

         double var264 = this.x;
         float var369 = this.off;
         float var410 = var21;
         double var371 = var369 - var410;
         float var458 = this.x;
         float var482 = this.width;
         float var502 = var21;
         float var483 = var482 * var502;
         double var460 = var458 + var483;
         double var505 = this.off;
         float var18 = var21;
         float var527 = 1.0F * var18;
         float var544 = var568;
         double var529 = var527 + var544;
         double var19 = var562;
         double var531 = var529 * var19;
         double var507 = var505 + var531;
         this.enableScissor(var264, var371, var460, var507);

         for (ConfigHelper var579 : this.configComponents) {
            if (!var579.getConfig().isVisible()) {
               var579.setPos(-9999.0F, -9999.0F);
               if (var579 instanceof MouseClickedHelper11 var580 && var580.isTyping()) {
                  var580.endTyping();
               }
            } else {
               ConfigHelper var161 = var579;
               float var411 = var21;
               float var374 = 1.0F * var411;
               float var327 = var2 + var374;
               float var376 = this.off;
               var161.render(var1, var327, var376, var4, var5, var6);
               MouseClickedHelper3 var164 = (MouseClickedHelper3)this.frame;
               float var269 = var579.getHeight();
               float var328 = var31;
               double var271 = var269 + var328;
               double var377 = var562;
               float var275 = (float)(var271 * var377);
               var164.offset(var275);
               float var276 = this.off;
               float var330 = var579.getHeight();
               float var379 = var31;
               float var331 = var330 + var379;
               float var277 = var276 + var331;
               this.off = var277;
            }
         }

         if (var23.isFlag863() && var559 != null) {
            int var574 = var559.getRGB();
            double var333 = var2;
            float var414 = this.y;
            float var464 = this.height;
            float var485 = var21;
            float var465 = var464 * var485;
            double var416 = var414 + var465;
            float var509 = var21;
            double var488 = 0.5F * var509;
            float var512 = this.off;
            float var534 = this.y;
            float var546 = this.height;
            float var556 = var21;
            float var547 = var546 * var556;
            float var535 = var534 + var547;
            float var513 = var512 - var535;
            float var548 = var21;
            float var537 = 0.5F * var548;
            double var515 = var513 + var537;
            int var549 = var574;
            this.fill(var1, var333, var416, var488, var515, var549);
            float var381 = this.width;
            float var418 = var21;
            float var382 = var381 * var418;
            float var336 = var2 + var382;
            float var419 = var21;
            float var384 = 0.5F * var419;
            double var338 = var336 - var384;
            float var421 = this.y;
            float var467 = this.height;
            float var490 = var21;
            float var468 = var467 * var490;
            double var423 = var421 + var468;
            float var510 = var21;
            double var493 = 0.5F * var510;
            float var518 = this.off;
            float var539 = this.y;
            float var551 = this.height;
            float var557 = var21;
            float var552 = var551 * var557;
            float var540 = var539 + var552;
            float var519 = var518 - var540;
            float var553 = var21;
            float var542 = 0.5F * var553;
            double var521 = var519 + var542;
            int var554 = var574;
            this.fill(var1, var338, var423, var493, var521, var554);
            double var341 = var2;
            float var426 = this.off;
            float var495 = var21;
            float var470 = 0.5F * var495;
            double var428 = var426 + var470;
            float var497 = this.width;
            float var511 = var21;
            double var499 = var497 * var511;
            float var543 = var21;
            double var525 = 0.5F * var543;
            int var555 = var574;
            this.fill(var1, var341, var428, var499, var525, var555);
         }

         this.disableScissor();
         MouseClickedHelper3 var177 = (MouseClickedHelper3)this.frame;
         float var343 = var21;
         double var283 = 2.0F * var343;
         double var385 = var562;
         float var287 = (float)(var283 * var385);
         var177.offset(var287);
      }
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      if (this.isWithin(var1, var3)) {
         label52: {
            if (var5 == 0) {
               if (this.module instanceof Toggle var12) {
                  if (ClickGuiScreen.SHIFT_HELD) {
                     Toggle var30 = var12;
                     boolean var56;
                     if (!var12.isHidden()) {
                        var56 = true;
                     } else {
                        var56 = false;
                     }

                     var30.setHidden(var56);
                  } else {
                     var12.execute51();
                  }
                  break label52;
               }

               int var20 = var5;
               byte var46 = 1;
               if (var20 != var46) {
                  break label52;
               }
            } else {
               int var62 = var5;
               byte var63 = 1;
               if (var62 != var63) {
                  break label52;
               }
            }

            MouseClickedHelper4 var21 = this;
            boolean var57;
            if (!this.open) {
               var57 = true;
            } else {
               var57 = false;
            }

            var21.open = var57;
            Animation var23 = this.settingsAnimation;
            boolean var50 = this.open;
            var23.setValue2027(var50);
         }

         if (UI.getUIModule845().isFlag764()) {
            HachimiclientManager var26 = Managers.hachimiclientManager;
            SoundEvent var51 = HachimiclientManager.SOUNDEVENT;
            var26.setValue737(var51);
            return;
         }
      } else if (this.open) {
         for (ConfigHelper var61 : this.configComponents) {
            if (var61.getConfig().isVisible()) {
               var61.mouseClicked(var1, var3, var5);
            }
         }
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      if (this.open) {
         for (ConfigHelper var13 : this.configComponents) {
            if (var13.getConfig().isVisible()) {
               var13.mouseReleased(var1, var3, var5);
            }
         }
      }
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
      if (this.open) {
         for (ConfigHelper var9 : this.configComponents) {
            if (var9.getConfig().isVisible()) {
               var9.keyPressed(var1, var2, var3);
            }
         }
      }
   }

   @Override
   public void charTyped(char var1, int var2) {
      if (this.open) {
         for (ConfigHelper var7 : this.configComponents) {
            if (var7.getConfig().isVisible()) {
               var7.charTyped(var1, var2);
            }
         }
      }
   }

   public void offset(float var1) {
      float var5 = this.off + var1;
      this.off = var5;
   }

   public boolean isOpen() {
      return this.open;
   }

   public float getScaledTime() {
      return (float)this.settingsAnimation.method2029();
   }

   public Module getModule() {
      return this.module;
   }

   public List<ConfigHelper<?>> getConfigButtons() {
      return this.configComponents;
   }

   static {
      Color var0 = new Color(-5592406);
      GRAY_COLOR = var0;
      DecimalFormat var4 = new DecimalFormat("0.0");
      HOVER_FORMAT = var4;
   }
}
