package net.hachimi.client.impl.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LEFTMIDDLEEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.TOPMIDDLEEnum;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.manager.RadiusManager;
import net.hachimi.client.impl.module.HUD;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ConfigHelper;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.MouseClickedHelper11;
import net.hachimi.client.util.MouseClickedHelper12;
import net.hachimi.client.util.MouseClickedHelper2;
import net.hachimi.client.util.MouseClickedHelper3;
import net.hachimi.client.util.MouseClickedHelper4;
import net.hachimi.client.util.MouseClickedHelper5;
import net.hachimi.client.util.MouseClickedHelper8;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import org.joml.Matrix4f;

public class HUDScreen extends Screen implements Interface30 {
   private final List<MouseClickedHelper3> list;
   private final HUD hUDModule;
   private final Animation animation;
   private Hud hudModule;
   private double doubleVal;
   private double doubleVal1;
   private int intVal;
   private int intVal2;
   private String string;
   private boolean flag;

   public HUDScreen() {
      this(HUD.getHUDModule472());
   }

   public HUDScreen(HUD var1) {
      super(Text.literal("HUD"));
      CopyOnWriteArrayList var35 = new CopyOnWriteArrayList();
      this.list = var35;
      LINEARSINEINEnum var7 = LINEARSINEINEnum.LINEAR;
      Animation var36 = new Animation(false, 200.0F, var7);
      this.animation = var36;
      this.flag = true;
      this.hUDModule = var1;
      float var8 = 15.0F;
      COMBATMISCEnum[] var9 = COMBATMISCEnum.values();
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         int var23 = var11;
         int var39 = var10;
         if (var23 >= var39) {
            return;
         }

         COMBATMISCEnum[] var24 = var9;
         int var40 = var11;
         COMBATMISCEnum var12 = var24[var40];
         COMBATMISCEnum var26 = var12;
         COMBATMISCEnum var41 = COMBATMISCEnum.HUD;
         if (var26 == var41) {
            COMBATMISCEnum var46 = var12;
            float var49 = var8;
            MouseClickedHelper3 var27 = new MouseClickedHelper3(var46, var49, 15.0F);
            MouseClickedHelper3 var13 = var27;
            List var29 = this.list;
            MouseClickedHelper3 var42 = var13;
            boolean var30 = var29.add(var42);
            float var31 = var8;
            float var45 = var13.getWidth() + 2.0F;
            var8 = var31 + var45;
         }

         var11++;
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      if (this.hudModule != null) {
         if (this.intVal == var2) {
            if (this.intVal2 != var3) {
               HUDScreen var29 = this;
               HUDScreen var157 = this;
               Hud var158 = var157.hudModule;
               int var7 = var2;
               double var201 = var7;
               HUDScreen var9 = this;
               double var268 = var9.doubleVal;
               double var203 = var201 - var268;
               float var205 = (float)var203;
               int var8 = var3;
               double var238 = var8;
               HUDScreen var10 = this;
               double var285 = var10.doubleVal1;
               double var240 = var238 - var285;
               float var242 = (float)var240;
               var29.method470(var158, var205, var242);
               HUDScreen var30 = this;
               int var159 = var2;
               var30.intVal = var159;
               HUDScreen var31 = this;
               int var160 = var3;
               var31.intVal2 = var160;
            }
         } else {
            HUDScreen var315 = this;
            HUDScreen var322 = this;
            Hud var323 = var322.hudModule;
            int var311 = var2;
            double var328 = var311;
            HUDScreen var313 = this;
            double var336 = var313.doubleVal;
            double var329 = var328 - var336;
            float var330 = (float)var329;
            int var312 = var3;
            double var333 = var312;
            HUDScreen var314 = this;
            double var337 = var314.doubleVal1;
            double var334 = var333 - var337;
            float var335 = (float)var334;
            var315.method470(var323, var330, var335);
            HUDScreen var316 = this;
            int var324 = var2;
            var316.intVal = var324;
            HUDScreen var317 = this;
            int var325 = var3;
            var317.intVal2 = var325;
         }
      }

      if (UI.getUIModule845() != null && UI.getUIModule845().isFlag415()) {
         MINECRAFTCLIENT.gameRenderer.renderBlur(var4);
         MINECRAFTCLIENT.getFramebuffer().beginWrite(false);
      }

      var1.getMatrices().push();
      int var244 = var1.getScaledWindowWidth();
      int var271 = var1.getScaledWindowHeight();
      var1.fill(0, 0, var244, var271, 1711276032);
      float var212 = MINECRAFTCLIENT.getWindow().getScaledHeight() / 2.0F - 0.5F;
      float var250 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      Color var288 = Color.WHITE;
      method473(var1, 0.0F, var212, var250, 1.0F, var288);
      float var170 = MINECRAFTCLIENT.getWindow().getScaledWidth() / 2.0F - 0.5F;
      float var276 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      Color var289 = Color.WHITE;
      method473(var1, var170, 0.0F, 1.0F, var276, var289);
      boolean var15 = false;

      label142:
      for (MouseClickedHelper3 var308 : this.list) {
         MouseClickedHelper3 var94 = var308;
         float var186 = var2;
         float var232 = var3;
         if (var94.isWithin(var186, var232) && ClickGuiScreen.MOUSE_LEFT_HOLD && this.isFlag84() && this.hudModule == null) {
            var308.setDragging(true);
         }

         float var155;
         if (this.hudModule != null) {
            var155 = -9999.0F;
         } else {
            var155 = var2;
         }

         float var309 = var155;
         float var106;
         if (this.hudModule != null) {
            var106 = -9999.0F;
         } else {
            var106 = var3;
         }

         float var310 = var106;
         MouseClickedHelper3 var107 = var308;
         float var233 = var309;
         float var267 = var310;
         var107.render(var1, var233, var267, var4);
         Iterator var20 = var308.getModuleButtons().iterator();

         while (true) {
            MouseClickedHelper4 var21;
            while (true) {
               if (!var20.hasNext()) {
                  continue label142;
               }

               label150: {
                  var21 = (MouseClickedHelper4)var20.next();
                  if (MouseClickedHelper2.SEARCH_TEXT != null && !MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
                     String var122 = var21.getModule().getName().toLowerCase();
                     String var190 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
                     if (!var122.contains(var190)) {
                        continue;
                     }

                     MouseClickedHelper4 var318 = var21;
                     int var326 = var2;
                     float var327 = var326;
                     int var331 = var3;
                     float var332 = var331;
                     boolean var319 = var318.isWithin(var327, var332);
                     if (var319) {
                        break label150;
                     }
                  } else {
                     MouseClickedHelper4 var124 = var21;
                     int var191 = var2;
                     float var192 = var191;
                     int var234 = var3;
                     float var235 = var234;
                     boolean var125 = var124.isWithin(var192, var235);
                     if (var125) {
                        break label150;
                     }
                  }

                  MouseClickedHelper4 var132 = var21;
                  boolean var133 = var132.isOpen();
                  if (!var133) {
                     continue;
                  }
                  break;
               }

               if (!var21.getModule().getString81().isEmpty()) {
                  String var195 = var21.getModule().getString81();
                  this.string = var195;
                  var15 = true;
                  continue label142;
               }

               MouseClickedHelper4 var320 = var21;
               boolean var321 = var320.isOpen();
               if (var321) {
                  break;
               }
            }

            for (ConfigHelper var23 : var21.getConfigButtons()) {
               if (var23.getConfig().isVisible() && !var23.getConfig().getDescription().isEmpty()) {
                  ConfigHelper var149 = var23;
                  float var197 = var2;
                  float var237 = var3;
                  if (var149.isWithin(var197, var237)) {
                     String var200 = var23.getConfig().getDescription();
                     this.string = var200;
                     var15 = true;
                     break;
                  }
               }
            }
         }
      }

      var1.getMatrices().pop();
      if (UI.getUIModule845() != null && UI.getUIModule845().isFlag765()) {
         Animation var56 = this.animation;
         boolean var184;
         if (var15 && ClickGuiScreen.ACTIVE_COMPONENT == null) {
            var184 = true;
         } else {
            var184 = false;
         }

         var56.setValue2027(var184);
         if (this.animation.method2029() > 0.009999999776482582 && this.string != null) {
            var1.getMatrices().push();
            MatrixStack var67 = var1.getMatrices();
            float var173 = UI.floatVal1;
            float var218 = UI.floatVal1;
            var67.scale(var173, var218, 1.0F);
            float var174 = UI.floatVal1;
            float var307 = 1.0F / var174;
            int var17 = Helper12.method71(this.string);
            double var221 = this.animation.method2029();
            int var18 = (int)(60.0 * var221);
            int var11 = var18;
            int var291 = 50 + var11;
            Color var78 = new Color(0, 0, 0, var291);
            int var19 = var78.getRGB();
            MatrixStack var81 = var1.getMatrices();
            float var177 = var2 + 10.0F;
            float var225 = var307;
            double var179 = var177 * var225;
            float var256 = var3 - 8.0F;
            float var279 = var307;
            double var258 = var256 * var279;
            double var295 = var17 + 4.0F;
            double var305 = Helper12.method76() + 2.0F;
            int var14 = var19;
            Helper12.method181(var81, var179, var258, var295, var305, var14);
            String var182 = this.string;
            float var228 = var2 + 12.0F;
            float var261 = var307;
            float var229 = var228 * var261;
            float var264 = var3 - 6.0F;
            float var281 = var307;
            float var265 = var264 * var281;
            float var301 = (float)this.animation.method2029();
            int var283 = Helper116.method1987(-1, var301);
            Helper12.method195(var1, var182, var229, var265, var283);
            var1.getMatrices().pop();
         }
      }

      ClickGuiScreen.MOUSE_LEFT_CLICK = false;
      ClickGuiScreen.MOUSE_RIGHT_CLICK = false;
      ClickGuiScreen.MOUSE_X = var2;
      ClickGuiScreen.MOUSE_Y = var3;
      if (Managers.radiusManager != null) {
         Managers.radiusManager.method519(var1, var4, true);
      }
   }

   private void method470(Hud var1, float var2, float var3) {
      double var25 = var1.method366();
      double var27 = var1.method429();
      double var29 = MINECRAFTCLIENT.getWindow().getScaledWidth();
      double var31 = MINECRAFTCLIENT.getWindow().getScaledHeight();
      double var33 = var29 / 2.0;
      double var35 = var31 / 2.0;
      double var37 = var33 / 2.0;
      double var92 = var33;
      double var402 = var33 / 2.0;
      double var39 = var92 + var402;
      double var41 = var35 / 2.0;
      double var100 = var35;
      double var408 = var35 / 2.0;
      double var43 = var100 + var408;
      double var105 = var2;
      double var412 = var25 / 2.0;
      double var45 = var105 + var412;
      double var110 = var3;
      double var416 = var27 / 2.0;
      double var47 = var110 + var416;
      double var114 = var45;
      double var418 = var33;
      boolean var121;
      if (Math.abs(var114 - var418) <= 5.0) {
         var121 = true;
      } else {
         var121 = false;
      }

      boolean var49 = var121;
      double var122 = var47;
      double var422 = var35;
      boolean var344;
      if (Math.abs(var122 - var422) <= 5.0) {
         var344 = true;
      } else {
         var344 = false;
      }

      boolean var50 = var344;
      double var130 = var2;
      double var426 = var37;
      LEFTMIDDLEEnum var652;
      float var653;
      if (var130 < var426) {
         var652 = LEFTMIDDLEEnum.LEFT;
         float var320;
         if (var49) {
            var320 = 0.0F;
         } else {
            var320 = Math.max(var2, 0.0F);
         }

         var653 = var320;
      } else {
         double var322 = var2;
         double var536 = var25;
         double var324 = var322 + var536;
         double var538 = var39;
         if (var324 > var538) {
            var652 = LEFTMIDDLEEnum.RIGHT;
            float var345;
            if (var49) {
               var345 = 0.0F;
            } else {
               double var330 = var2;
               double var540 = var29;
               double var628 = var25;
               double var542 = var540 - var628;
               var345 = (float)Math.min(var330 - var542, 0.0);
            }

            var653 = var345;
         } else {
            var652 = LEFTMIDDLEEnum.MIDDLE;
            float var343;
            if (var49) {
               var343 = 0.0F;
            } else {
               double var339 = var2;
               double var546 = var33;
               double var632 = var25 / 2.0;
               double var548 = var546 - var632;
               var343 = (float)(var339 - var548);
            }

            var653 = var343;
         }
      }

      double var137 = var3;
      double var428 = var41;
      TOPMIDDLEEnum var654;
      float var655;
      if (var137 < var428) {
         var654 = TOPMIDDLEEnum.TOP;
         float var295;
         if (var50) {
            var295 = 0.0F;
         } else {
            var295 = Math.max(var3, 0.0F);
         }

         var655 = var295;
      } else {
         double var297 = var3;
         double var522 = var27;
         double var299 = var297 + var522;
         double var524 = var43;
         if (var299 > var524) {
            var654 = TOPMIDDLEEnum.BOTTOM;
            float var319;
            if (var50) {
               var319 = 0.0F;
            } else {
               double var313 = var3;
               double var530 = var31;
               double var626 = var27;
               double var532 = var530 - var626;
               var319 = (float)Math.min(var313 - var532, 0.0);
            }

            var655 = var319;
         } else {
            var654 = TOPMIDDLEEnum.MIDDLE;
            float var309;
            if (var50) {
               var309 = 0.0F;
            } else {
               double var305 = var3;
               double var526 = var35;
               double var624 = var27 / 2.0;
               double var528 = var526 - var624;
               var309 = (float)(var305 - var528);
            }

            var655 = var309;
         }
      }

      float var346 = var653;
      float var430 = var655;
      LEFTMIDDLEEnum var8 = var652;
      TOPMIDDLEEnum var592 = var654;
      var1.method899(var346, var430, var8, var592);
      if (Managers.radiusManager != null) {
         label135:
         for (Hud var52 : Managers.radiusManager.getList522()) {
            if (var52.isFlag84() && var52 != var1) {
               Hud var53 = var52;

               while (var53 != null) {
                  RadiusManager var291 = Managers.radiusManager;
                  String var393 = var53.getString89();
                  var53 = var291.method521(var393);
                  if (var53 == var1) {
                     continue label135;
                  }
               }

               double var54 = var52.method137();
               double var56 = var52.method363();
               double var58 = var52.method366();
               double var60 = var52.method429();
               double var350 = var2 - 1.0F;
               double var552 = var3 - 1.0F;
               double var634 = var25 + 2.0;
               double var648 = var27 + 2.0;
               double var650 = var54;
               double var19 = var56;
               double var21 = var58;
               double var23 = var60;
               if (this.method471(var350, var552, var634, var648, var650, var19, var21, var23)) {
                  String var62 = var52.getId();
                  double var178 = var2;
                  double var432 = var25;
                  double var180 = var178 + var432;
                  double var434 = var54;
                  double var594 = var58;
                  double var436 = var434 + var594;
                  if (Math.abs(var180 - var436) <= 2.5) {
                     LEFTMIDDLEEnum var521 = LEFTMIDDLEEnum.RIGHT_OFFSET;
                     String var585 = var62;
                     var1.method901(0.0F, var521, var585);
                  } else {
                     double var188 = var2;
                     double var440 = var54;
                     if (Math.abs(var188 - var440) <= 2.5) {
                        LEFTMIDDLEEnum var444 = LEFTMIDDLEEnum.LEFT_OFFSET;
                        String var554 = var62;
                        var1.method901(0.0F, var444, var554);
                     } else {
                        double var254 = var2;
                        double var490 = var25;
                        double var256 = var254 + var490;
                        double var492 = var54;
                        if (Math.abs(var256 - var492) <= 10.0) {
                           LEFTMIDDLEEnum var520 = LEFTMIDDLEEnum.LEFT;
                           String var584 = var62;
                           var1.method901(0.0F, var520, var584);
                        } else {
                           double var264 = var2;
                           double var496 = var54;
                           double var610 = var58;
                           double var498 = var496 + var610;
                           if (Math.abs(var264 - var498) <= 10.0) {
                              LEFTMIDDLEEnum var519 = LEFTMIDDLEEnum.RIGHT;
                              String var583 = var62;
                              var1.method901(0.0F, var519, var583);
                           } else {
                              double var272 = var2;
                              double var504 = var25 / 2.0;
                              double var274 = var272 + var504;
                              double var506 = var54;
                              double var616 = var58 / 2.0;
                              double var508 = var506 + var616;
                              if (Math.abs(var274 - var508) <= 2.5) {
                                 LEFTMIDDLEEnum var512 = LEFTMIDDLEEnum.MIDDLE;
                                 String var571 = var62;
                                 var1.method901(0.0F, var512, var571);
                              } else {
                                 double var283 = var2;
                                 double var513 = var54;
                                 double var620 = var58 / 2.0;
                                 double var515 = var513 + var620;
                                 if (var283 <= var515) {
                                    double var384 = var2;
                                    double var580 = var54;
                                    float var388 = (float)(var384 - var580);
                                    LEFTMIDDLEEnum var518 = LEFTMIDDLEEnum.LEFT_OFFSET;
                                    String var582 = var62;
                                    var1.method901(var388, var518, var582);
                                 } else {
                                    double var374 = var54;
                                    double var572 = var58;
                                    double var376 = var374 + var572;
                                    double var575 = var2;
                                    double var378 = var376 - var575;
                                    double var577 = var25;
                                    float var382 = (float)(var378 - var577);
                                    LEFTMIDDLEEnum var517 = LEFTMIDDLEEnum.RIGHT_OFFSET;
                                    String var579 = var62;
                                    var1.method901(var382, var517, var579);
                                 }
                              }
                           }
                        }
                     }
                  }

                  double var197 = var3;
                  double var445 = var27;
                  double var199 = var197 + var445;
                  double var447 = var56;
                  double var596 = var60;
                  double var449 = var447 + var596;
                  if (Math.abs(var199 - var449) <= 2.5) {
                     TOPMIDDLEEnum var489 = TOPMIDDLEEnum.BOTTOM_OFFSET;
                     String var570 = var62;
                     var1.method900(0.0F, var489, var570);
                  } else {
                     double var207 = var3;
                     double var453 = var56;
                     if (Math.abs(var207 - var453) <= 2.5) {
                        TOPMIDDLEEnum var457 = TOPMIDDLEEnum.TOP_OFFSET;
                        String var555 = var62;
                        var1.method900(0.0F, var457, var555);
                     } else {
                        double var216 = var3;
                        double var458 = var27;
                        double var218 = var216 + var458;
                        double var460 = var56;
                        if (Math.abs(var218 - var460) <= 10.0) {
                           TOPMIDDLEEnum var488 = TOPMIDDLEEnum.TOP;
                           String var569 = var62;
                           var1.method900(0.0F, var488, var569);
                        } else {
                           double var226 = var3;
                           double var464 = var56;
                           double var598 = var60;
                           double var466 = var464 + var598;
                           if (Math.abs(var226 - var466) <= 10.0) {
                              TOPMIDDLEEnum var470 = TOPMIDDLEEnum.BOTTOM;
                              String var556 = var62;
                              var1.method900(0.0F, var470, var556);
                           } else {
                              double var235 = var3;
                              double var473 = var27 / 2.0;
                              double var237 = var235 + var473;
                              double var475 = var56;
                              double var604 = var60 / 2.0;
                              double var477 = var475 + var604;
                              if (Math.abs(var237 - var477) <= 2.5) {
                                 TOPMIDDLEEnum var487 = TOPMIDDLEEnum.MIDDLE;
                                 String var568 = var62;
                                 var1.method900(0.0F, var487, var568);
                              } else {
                                 double var245 = var3;
                                 double var481 = var56;
                                 double var608 = var60 / 2.0;
                                 double var483 = var481 + var608;
                                 if (var245 <= var483) {
                                    double var356 = var3;
                                    double var557 = var56;
                                    float var360 = (float)(var356 - var557);
                                    TOPMIDDLEEnum var485 = TOPMIDDLEEnum.TOP_OFFSET;
                                    String var559 = var62;
                                    var1.method900(var360, var485, var559);
                                 } else {
                                    double var361 = var56;
                                    double var560 = var60;
                                    double var363 = var361 + var560;
                                    double var563 = var3;
                                    double var365 = var363 - var563;
                                    double var565 = var27;
                                    float var369 = (float)(var365 - var565);
                                    TOPMIDDLEEnum var486 = TOPMIDDLEEnum.BOTTOM_OFFSET;
                                    String var567 = var62;
                                    var1.method900(var369, var486, var567);
                                 }
                              }
                           }
                        }
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   private boolean method471(double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      if (!(var1 + var5 <= var9) && !(var9 + var13 <= var1)) {
         if (var3 + var7 <= var11) {
            return false;
         }

         if (!(var11 + var15 <= var3)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0) {
         if (Managers.radiusManager != null) {
            for (Hud var77 : Managers.radiusManager.getList522()) {
               if (var77.isFlag84() && var77.method897(var1, var3)) {
                  Hud var53 = var77;
                  this.hudModule = var53;
                  float var57 = (int)var1;
                  float var68 = var77.method137();
                  double var59 = var57 - var68;
                  this.doubleVal = var59;
                  float var64 = (int)var3;
                  float var70 = var77.method363();
                  double var66 = var64 - var70;
                  this.doubleVal1 = var66;
                  return true;
               }
            }

            boolean var45 = true;
            ClickGuiScreen.MOUSE_LEFT_CLICK = var45;
            boolean var46 = true;
            ClickGuiScreen.MOUSE_LEFT_HOLD = var46;
         } else {
            boolean var78 = true;
            ClickGuiScreen.MOUSE_LEFT_CLICK = var78;
            boolean var79 = true;
            ClickGuiScreen.MOUSE_LEFT_HOLD = var79;
         }
      } else if (var5 == 1) {
         ClickGuiScreen.MOUSE_RIGHT_CLICK = true;
         ClickGuiScreen.MOUSE_RIGHT_HOLD = true;
      }

      Iterator var12 = this.list.iterator();

      while (var12.hasNext()) {
         ((MouseClickedHelper3)var12.next()).mouseClicked(var1, var3, var5);
      }

      return super.mouseClicked(var1, var3, var5);
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      if (var5 == 0) {
         Object var33 = null;
         this.hudModule = (Hud)var33;
         ClickGuiScreen.ACTIVE_COMPONENT = null;
         ClickGuiScreen.MOUSE_LEFT_HOLD = false;
      } else if (var5 == 1) {
         ClickGuiScreen.MOUSE_RIGHT_HOLD = false;
      }

      Iterator var11 = this.list.iterator();

      while (var11.hasNext()) {
         ((MouseClickedHelper3)var11.next()).mouseReleased(var1, var3, var5);
      }

      return super.mouseReleased(var1, var3, var5);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int var25;
      if (UI.getUIModule845() != null) {
         var25 = UI.getUIModule845().method853();
      } else {
         var25 = 30;
      }

      int var21 = var25;

      for (MouseClickedHelper3 var23 : this.list) {
         if (ClickGuiScreen.SHIFT_HELD) {
            double var47 = var23.getX();
            double var69 = var21;
            double var62 = var7 * var69;
            float var71 = (float)(var47 + var62);
            MouseClickedHelper3 var52 = var23;
            float var56 = var71;
            float var65 = var23.getY();
            var52.setPos(var56, var65);
         } else {
            double var39 = var23.getY();
            double var66 = var21;
            double var57 = var7 * var66;
            float var24 = (float)(var39 + var57);
            MouseClickedHelper3 var44 = var23;
            float var55 = var23.getX();
            float var59 = var24;
            var44.setPos(var55, var59);
         }
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (var1 != 340) {
         if (var1 == 344) {
            boolean var19 = true;
            ClickGuiScreen.SHIFT_HELD = var19;
         }
      } else {
         boolean var96 = true;
         ClickGuiScreen.SHIFT_HELD = var96;
      }

      this.flag = true;

      for (MouseClickedHelper3 var9 : this.list) {
         Iterator var10;
         if (var9.getSearchButton() != null) {
            if (var9.getSearchButton().isTyping()) {
               this.flag = false;
               continue;
            }

            MouseClickedHelper3 var35 = var9;
            List var36 = var35.getModuleButtons();
            Iterator var37 = var36.iterator();
            var10 = var37;
         } else {
            MouseClickedHelper3 var97 = var9;
            List var98 = var97.getModuleButtons();
            Iterator var99 = var98.iterator();
            var10 = var99;
         }

         label94:
         while (var10.hasNext()) {
            Iterator var12 = ((MouseClickedHelper4)var10.next()).getConfigButtons().iterator();

            while (true) {
               if (!var12.hasNext()) {
                  continue label94;
               }

               ConfigHelper var13;
               label87: {
                  label105: {
                     label85: {
                        label106: {
                           var13 = (ConfigHelper)var12.next();
                           if (var13 instanceof MouseClickedHelper5) {
                              if (((MouseClickedHelper5)var13).isListening()) {
                                 break;
                              }

                              ConfigHelper var57 = var13;
                              boolean var58 = var57 instanceof MouseClickedHelper12;
                              if (!var58) {
                                 break label106;
                              }
                           } else {
                              ConfigHelper var100 = var13;
                              boolean var101 = var100 instanceof MouseClickedHelper12;
                              if (!var101) {
                                 break label106;
                              }
                           }

                           if (((MouseClickedHelper12)var13).isTyping()) {
                              break;
                           }

                           ConfigHelper var63 = var13;
                           boolean var64 = var63 instanceof MouseClickedHelper8;
                           if (!var64) {
                              break label105;
                           }
                           break label85;
                        }

                        ConfigHelper var102 = var13;
                        boolean var103 = var102 instanceof MouseClickedHelper8;
                        if (!var103) {
                           break label105;
                        }
                     }

                     if (((MouseClickedHelper8)var13).isTyping()) {
                        break;
                     }

                     ConfigHelper var69 = var13;
                     boolean var70 = var69 instanceof MouseClickedHelper11;
                     if (!var70) {
                        continue;
                     }
                     break label87;
                  }

                  ConfigHelper var104 = var13;
                  boolean var105 = var104 instanceof MouseClickedHelper11;
                  if (!var105) {
                     continue;
                  }
               }

               if (((MouseClickedHelper11)var13).isTyping()) {
                  HUDScreen var106 = this;
                  boolean var107 = false;
                  var106.flag = var107;
                  continue label94;
               }
            }

            HUDScreen var75 = this;
            boolean var90 = false;
            var75.flag = var90;
         }
      }

      Iterator var95 = this.list.iterator();

      while (var95.hasNext()) {
         ((MouseClickedHelper3)var95.next()).keyPressed(var1, var2, var3);
      }

      return super.keyPressed(var1, var2, var3);
   }

   @Override
   public boolean keyReleased(int var1, int var2, int var3) {
      if (var1 != 340) {
         if (var1 == 344) {
            boolean var9 = false;
            ClickGuiScreen.SHIFT_HELD = var9;
         }
      } else {
         boolean var10 = false;
         ClickGuiScreen.SHIFT_HELD = var10;
      }

      return super.keyReleased(var1, var2, var3);
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      Iterator var6 = this.list.iterator();

      while (var6.hasNext()) {
         ((MouseClickedHelper3)var6.next()).charTyped(var1, var2);
      }

      return super.charTyped(var1, var2);
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   @Override
   public void close() {
      Object var2 = null;
      this.hudModule = (Hud)var2;
      super.close();
   }

   @Override
   public void onDisplayed() {
      ClickGuiScreen.MOUSE_LEFT_CLICK = false;
      ClickGuiScreen.MOUSE_LEFT_HOLD = false;
      ClickGuiScreen.MOUSE_RIGHT_CLICK = false;
      ClickGuiScreen.MOUSE_RIGHT_HOLD = false;
      ClickGuiScreen.SHIFT_HELD = false;
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return this.flag;
   }

   public HUD getHUDModule472() {
      return this.hUDModule;
   }

   public static void method473(DrawContext var0, float var1, float var2, float var3, float var4, Color var5) {
      float var11 = var1 + var3;
      float var12 = var2 + var4;
      Matrix4f var13 = var0.getMatrices().peek().getPositionMatrix();
      float var23 = var1;
      float var54 = var11;
      if (var23 < var54) {
         float var14 = var1;
         var1 = var11;
         var11 = var14;
      }

      float var28 = var2;
      float var55 = var12;
      if (var28 < var55) {
         float var76 = var2;
         var2 = var12;
         var12 = var76;
      }

      RenderSystem.enableBlend();
      ShaderProgram var33 = RenderSystem.getShader();
      ShaderProgram var56 = GameRenderer.getPositionColorProgram();
      if (var33 != var56) {
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      }

      Tessellator var35 = Tessellator.getInstance();
      DrawMode var57 = DrawMode.QUADS;
      VertexFormat var8 = VertexFormats.POSITION_COLOR;
      BufferBuilder var77 = var35.begin(var57, var8);
      int var15 = var5.getRGB();
      BufferBuilder var39 = var77;
      Matrix4f var58 = var13;
      float var66 = var1;
      float var9 = var2;
      VertexConsumer var40 = var39.vertex(var58, var66, var9, 0.0F);
      int var59 = var15;
      VertexConsumer var41 = var40.color(var59);
      BufferBuilder var42 = var77;
      Matrix4f var60 = var13;
      float var67 = var1;
      float var70 = var12;
      VertexConsumer var43 = var42.vertex(var60, var67, var70, 0.0F);
      int var61 = var15;
      VertexConsumer var44 = var43.color(var61);
      BufferBuilder var45 = var77;
      Matrix4f var62 = var13;
      float var68 = var11;
      float var71 = var12;
      VertexConsumer var46 = var45.vertex(var62, var68, var71, 0.0F);
      int var63 = var15;
      VertexConsumer var47 = var46.color(var63);
      BufferBuilder var48 = var77;
      Matrix4f var64 = var13;
      float var69 = var11;
      float var72 = var2;
      VertexConsumer var49 = var48.vertex(var64, var69, var72, 0.0F);
      int var65 = var15;
      VertexConsumer var50 = var49.color(var65);
      BufferRenderer.drawWithGlobalProgram(var77.end());
      RenderSystem.disableBlend();
   }

   private boolean isFlag84() {
      Iterator var2 = this.list.iterator();

      while (var2.hasNext()) {
         if (((MouseClickedHelper3)var2.next()).isDragging()) {
            return false;
         }
      }

      return true;
   }
}
