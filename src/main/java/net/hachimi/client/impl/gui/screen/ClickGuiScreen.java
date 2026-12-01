package net.hachimi.client.impl.gui.screen;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.module.UI;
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
import net.hachimi.client.util.ScissorStackUnderflowHelper;
import net.hachimi.client.util.StringScaledHelper;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen implements Interface30 {
   public static int MOUSE_X;
   public static int MOUSE_Y;
   public static boolean MOUSE_RIGHT_CLICK;
   public static boolean MOUSE_RIGHT_HOLD;
   public static boolean MOUSE_LEFT_CLICK;
   public static boolean MOUSE_LEFT_HOLD;
   public static boolean SHIFT_HELD;
   public static StringScaledHelper ACTIVE_COMPONENT;
   public static final ScissorStackUnderflowHelper SCISSOR_STACK;
   private final List<MouseClickedHelper3> frames;
   private final UI module;
   private String hoveredDescription;
   private final Animation descriptionAnimation;
   private boolean shouldCloseOnEsc;

   public ClickGuiScreen(UI var1) {
      super(Text.literal("ClickGui"));
      CopyOnWriteArrayList var35 = new CopyOnWriteArrayList();
      this.frames = var35;
      LINEARSINEINEnum var7 = LINEARSINEINEnum.LINEAR;
      Animation var36 = new Animation(false, 200.0F, var7);
      this.descriptionAnimation = var36;
      this.shouldCloseOnEsc = true;
      this.module = var1;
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
         if (var26 != var41) {
            COMBATMISCEnum var46 = var12;
            float var50 = var8;
            MouseClickedHelper3 var27 = new MouseClickedHelper3(var46, var50, 15.0F);
            MouseClickedHelper3 var13 = var27;
            List var29 = this.frames;
            MouseClickedHelper3 var42 = var13;
            boolean var30 = var29.add(var42);
            float var31 = var8;
            float var44 = var13.getWidth();
            float var51 = UI.floatVal1;
            float var48 = 3.0F * var51;
            float var45 = var44 + var48;
            var8 = var31 + var45;
         }

         var11++;
      }
   }

   @Override
   public void render(DrawContext var1, int var2, int var3, float var4) {
      if (UI.getUIModule845().isFlag415()) {
         MINECRAFTCLIENT.gameRenderer.renderBlur(var4);
         MINECRAFTCLIENT.getFramebuffer().beginWrite(false);
      }

      int var16 = var1.getScaledWindowWidth();
      int var17 = var1.getScaledWindowHeight();
      int var8 = var16;
      int var272 = (int)(var17 / 2.0);
      UI var10 = UI.getUIModule845();
      int var310 = UI.getColor368().getRGB();
      int var293 = var10.method851(var310);
      UI var311 = UI.getUIModule845();
      int var320 = UI.getColor838().getRGB();
      int var312 = var311.method851(var320);
      var1.fillGradient(0, 0, var8, var272, var293, var312);
      int var208 = (int)(var17 * 0.5);
      int var239 = var16;
      int var275 = var17;
      UI var294 = UI.getUIModule845();
      int var314 = UI.getColor838().getRGB();
      int var295 = var294.method851(var314);
      UI var315 = UI.getUIModule845();
      int var322 = UI.getColor846().getRGB();
      int var316 = var315.method851(var322);
      var1.fillGradient(0, var208, var239, var275, var295, var316);
      var1.getMatrices().push();
      int var18 = UI.getUIModule845().method851(-1);
      if (UI.getUIModule845().getBoolean814()) {
         var1.getMatrices().push();
         MatrixStack var46 = var1.getMatrices();
         float var161 = UI.floatVal1;
         float var209 = UI.floatVal1;
         var46.scale(var161, var209, 1.0F);
         float var19 = Helper12.method76();
         int var276 = var18;
         Helper12.method195(var1, "shift + f1 to reset clickgui", 1.0F, 1.0F, var276);
         float var277 = var19;
         float var245 = 1.0F + var277;
         int var278 = var18;
         Helper12.method195(var1, "shift + scroll to scroll horizontally", 1.0F, var245, var278);
         float var280 = var19 * 2.0F;
         float var248 = 1.0F + var280;
         int var281 = var18;
         Helper12.method195(var1, "shift + click a bind to switch between hold and toggle", 1.0F, var248, var281);
         float var283 = var19 * 3.0F;
         float var251 = 1.0F + var283;
         int var284 = var18;
         Helper12.method195(var1, "shift + click a module to hide it in the module list", 1.0F, var251, var284);
         var1.getMatrices().pop();
      }

      this.applyOpenAnimationOffset(var1);
      boolean var329 = false;

      label113:
      for (MouseClickedHelper3 var21 : this.frames) {
         MouseClickedHelper3 var65 = var21;
         float var172 = var2;
         float var219 = var3;
         if (var65.isWithin(var172, var219) && MOUSE_LEFT_HOLD && this.checkDragging()) {
            var21.setDragging(true);
         }

         MouseClickedHelper3 var71 = var21;
         float var221 = var2;
         float var253 = var3;
         var71.render(var1, var221, var253, var4);
         if (var21.isOpen()) {
            Iterator var22 = var21.getModuleButtons().iterator();

            while (true) {
               MouseClickedHelper4 var23;
               while (true) {
                  if (!var22.hasNext()) {
                     continue label113;
                  }

                  label96: {
                     label95: {
                        var23 = (MouseClickedHelper4)var22.next();
                        if (MouseClickedHelper2.SEARCH_TEXT != null) {
                           if (MouseClickedHelper2.SEARCH_TEXT.isEmpty()) {
                              MouseClickedHelper4 var334 = var23;
                              int var338 = var2;
                              float var339 = var338;
                              int var340 = var3;
                              float var341 = var340;
                              boolean var335 = var334.isWithin(var339, var341);
                              if (var335) {
                                 break label96;
                              }
                              break label95;
                           }

                           String var88 = var23.getModule().getName().toLowerCase();
                           String var176 = MouseClickedHelper2.SEARCH_TEXT.toLowerCase();
                           if (!var88.contains(var176)) {
                              continue;
                           }
                        }

                        MouseClickedHelper4 var90 = var23;
                        int var177 = var2;
                        float var178 = var177;
                        int var222 = var3;
                        float var223 = var222;
                        boolean var91 = var90.isWithin(var178, var223);
                        if (var91) {
                           break label96;
                        }
                     }

                     MouseClickedHelper4 var98 = var23;
                     boolean var99 = var98.isOpen();
                     if (!var99) {
                        continue;
                     }
                     break;
                  }

                  if (!var23.getModule().getString81().isEmpty()) {
                     String var181 = var23.getModule().getString81();
                     this.hoveredDescription = var181;
                     var329 = true;
                     continue label113;
                  }

                  MouseClickedHelper4 var336 = var23;
                  boolean var337 = var336.isOpen();
                  if (var337) {
                     break;
                  }
               }

               for (ConfigHelper var25 : var23.getConfigButtons()) {
                  if (var25.getConfig().isVisible() && !var25.getConfig().getDescription().isEmpty()) {
                     ConfigHelper var115 = var25;
                     float var183 = var2;
                     float var225 = var3;
                     if (var115.isWithin(var183, var225)) {
                        String var186 = var25.getConfig().getDescription();
                        this.hoveredDescription = var186;
                        var329 = true;
                        break;
                     }
                  }
               }
            }
         }
      }

      var1.getMatrices().pop();
      if (UI.getUIModule845().isFlag765()) {
         Animation var124 = this.descriptionAnimation;
         boolean var202;
         if (!var329 || SHIFT_HELD) {
            var202 = false;
         } else if (ACTIVE_COMPONENT == null) {
            var202 = true;
         } else {
            var202 = false;
         }

         var124.setValue2027(var202);
         if (this.descriptionAnimation.method2029() > 0.009999999776482582 && this.hoveredDescription != null) {
            var1.getMatrices().push();
            MatrixStack var135 = var1.getMatrices();
            float var190 = UI.floatVal1;
            float var228 = UI.floatVal1;
            var135.scale(var190, var228, 1.0F);
            float var191 = UI.floatVal1;
            float var330 = 1.0F / var191;
            int var331 = Helper12.method71(this.hoveredDescription);
            double var231 = this.descriptionAnimation.method2029();
            int var332 = (int)(60.0 * var231);
            UI var146 = UI.getUIModule845();
            int var323 = var332;
            int var318 = 50 + var323;
            Color var192 = new Color(0, 0, 0, var318);
            int var193 = var192.getRGB();
            int var333 = var146.method851(var193);
            MatrixStack var149 = var1.getMatrices();
            float var196 = var2 + 10.0F;
            float var234 = var330;
            double var198 = var196 * var234;
            float var258 = var3 - 8.0F;
            float var288 = var330;
            double var260 = var258 * var288;
            double var302 = var331 + 4.0F;
            double var327 = Helper12.method76() + 2.0F;
            int var15 = var333;
            Helper12.method181(var149, var198, var260, var302, var327, var15);
            String var201 = this.hoveredDescription;
            float var237 = var2 + 12.0F;
            float var263 = var330;
            float var238 = var237 * var263;
            float var266 = var3 - 6.0F;
            float var290 = var330;
            float var267 = var266 * var290;
            float var308 = (float)this.descriptionAnimation.method2029();
            int var292 = Helper116.method1987(-1, var308);
            Helper12.method195(var1, var201, var238, var267, var292);
            var1.getMatrices().pop();
         }
      }

      MOUSE_LEFT_CLICK = false;
      MOUSE_RIGHT_CLICK = false;
      MOUSE_X = var2;
      MOUSE_Y = var3;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 0) {
         MOUSE_LEFT_CLICK = true;
         MOUSE_LEFT_HOLD = true;
      } else if (var5 == 1) {
         MOUSE_RIGHT_CLICK = true;
         MOUSE_RIGHT_HOLD = true;
      }

      Iterator var12 = this.frames.iterator();

      while (var12.hasNext()) {
         ((MouseClickedHelper3)var12.next()).mouseClicked(var1, var3, var5);
      }

      return super.mouseClicked(var1, var3, var5);
   }

   @Override
   public boolean mouseReleased(double var1, double var3, int var5) {
      if (var5 == 0) {
         MOUSE_LEFT_HOLD = false;
         ACTIVE_COMPONENT = null;
      } else if (var5 == 1) {
         MOUSE_RIGHT_HOLD = false;
      }

      Iterator var12 = this.frames.iterator();

      while (var12.hasNext()) {
         ((MouseClickedHelper3)var12.next()).mouseReleased(var1, var3, var5);
      }

      return super.mouseReleased(var1, var3, var5);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int var20 = UI.getUIModule845().method853();

      for (MouseClickedHelper3 var22 : this.frames) {
         if (SHIFT_HELD) {
            double var36 = var22.getX();
            double var65 = var20;
            double var56 = var7 * var65;
            float var23 = (float)(var36 + var56);
            MouseClickedHelper3 var41 = var22;
            float var10 = var23;
            float var59 = var22.getY();
            var41.setPos(var10, var59);
         } else {
            double var44 = var22.getY();
            double var68 = var20;
            double var62 = var7 * var68;
            float var70 = (float)(var44 + var62);
            MouseClickedHelper3 var49 = var22;
            float var53 = var22.getX();
            float var64 = var70;
            var49.setPos(var53, var64);
         }
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (var1 != 340) {
         if (var1 == 344) {
            boolean var19 = true;
            SHIFT_HELD = var19;
         }
      } else {
         boolean var107 = true;
         SHIFT_HELD = var107;
      }

      Iterator var8;
      if (var1 == 290) {
         if (SHIFT_HELD) {
            UI var102 = this.module;
            ClickGuiScreen var22 = new ClickGuiScreen(var102);
            UI.clickGuiScreen = var22;
            this.module.execute53();
            this.module.execute52();
            return true;
         }

         ClickGuiScreen var28 = this;
         boolean var97 = true;
         var28.shouldCloseOnEsc = var97;
         ClickGuiScreen var29 = this;
         List var30 = var29.frames;
         Iterator var31 = var30.iterator();
         var8 = var31;
      } else {
         ClickGuiScreen var108 = this;
         boolean var122 = true;
         var108.shouldCloseOnEsc = var122;
         ClickGuiScreen var109 = this;
         List var110 = var109.frames;
         Iterator var111 = var110.iterator();
         var8 = var111;
      }

      while (var8.hasNext()) {
         MouseClickedHelper3 var9 = (MouseClickedHelper3)var8.next();
         Iterator var10;
         if (var9.getSearchButton() != null) {
            if (var9.getSearchButton().isTyping()) {
               this.shouldCloseOnEsc = false;
               continue;
            }

            MouseClickedHelper3 var43 = var9;
            List var44 = var43.getModuleButtons();
            Iterator var45 = var44.iterator();
            var10 = var45;
         } else {
            MouseClickedHelper3 var112 = var9;
            List var113 = var112.getModuleButtons();
            Iterator var114 = var113.iterator();
            var10 = var114;
         }

         label101:
         while (var10.hasNext()) {
            Iterator var12 = ((MouseClickedHelper4)var10.next()).getConfigButtons().iterator();

            while (true) {
               if (!var12.hasNext()) {
                  continue label101;
               }

               ConfigHelper var13;
               label94: {
                  label112: {
                     label92: {
                        label113: {
                           var13 = (ConfigHelper)var12.next();
                           if (var13 instanceof MouseClickedHelper5) {
                              if (((MouseClickedHelper5)var13).isListening()) {
                                 break;
                              }

                              ConfigHelper var65 = var13;
                              boolean var66 = var65 instanceof MouseClickedHelper12;
                              if (!var66) {
                                 break label113;
                              }
                           } else {
                              ConfigHelper var115 = var13;
                              boolean var116 = var115 instanceof MouseClickedHelper12;
                              if (!var116) {
                                 break label113;
                              }
                           }

                           if (((MouseClickedHelper12)var13).isTyping()) {
                              break;
                           }

                           ConfigHelper var71 = var13;
                           boolean var72 = var71 instanceof MouseClickedHelper8;
                           if (!var72) {
                              break label112;
                           }
                           break label92;
                        }

                        ConfigHelper var117 = var13;
                        boolean var118 = var117 instanceof MouseClickedHelper8;
                        if (!var118) {
                           break label112;
                        }
                     }

                     if (((MouseClickedHelper8)var13).isTyping()) {
                        break;
                     }

                     ConfigHelper var77 = var13;
                     boolean var78 = var77 instanceof MouseClickedHelper11;
                     if (!var78) {
                        continue;
                     }
                     break label94;
                  }

                  ConfigHelper var119 = var13;
                  boolean var120 = var119 instanceof MouseClickedHelper11;
                  if (!var120) {
                     continue;
                  }
               }

               if (((MouseClickedHelper11)var13).isTyping()) {
                  ClickGuiScreen var121 = this;
                  boolean var123 = false;
                  var121.shouldCloseOnEsc = var123;
                  continue label101;
               }
            }

            ClickGuiScreen var83 = this;
            boolean var99 = false;
            var83.shouldCloseOnEsc = var99;
         }
      }

      Iterator var106 = this.frames.iterator();

      while (var106.hasNext()) {
         ((MouseClickedHelper3)var106.next()).keyPressed(var1, var2, var3);
      }

      return super.keyPressed(var1, var2, var3);
   }

   @Override
   public boolean keyReleased(int var1, int var2, int var3) {
      if (var1 != 340) {
         if (var1 == 344) {
            boolean var9 = false;
            SHIFT_HELD = var9;
         }
      } else {
         boolean var10 = false;
         SHIFT_HELD = var10;
      }

      return super.keyReleased(var1, var2, var3);
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      Iterator var6 = this.frames.iterator();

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
      this.module.execute53();
      MOUSE_LEFT_CLICK = false;
      MOUSE_LEFT_HOLD = false;
      MOUSE_RIGHT_CLICK = false;
      MOUSE_RIGHT_HOLD = false;
      SHIFT_HELD = false;
      ACTIVE_COMPONENT = null;
      super.close();
   }

   @Override
   public void onDisplayed() {
      MOUSE_LEFT_CLICK = false;
      MOUSE_LEFT_HOLD = false;
      MOUSE_RIGHT_CLICK = false;
      MOUSE_RIGHT_HOLD = false;
      SHIFT_HELD = false;
      ACTIVE_COMPONENT = null;
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return this.shouldCloseOnEsc;
   }

   private void applyOpenAnimationOffset(DrawContext var1) {
      float var6 = UI.getUIModule845().method366();
      if (var6 != 1.0F) {
         float var14 = var1.getScaledWindowHeight() / 8.0F;
         float var20 = var6 - 1.0F;
         float var7 = var14 * var20;
         MatrixStack var17 = var1.getMatrices();
         float var22 = var7;
         var17.translate(0.0F, var22, 0.0F);
      }
   }

   private boolean checkDragging() {
      Iterator var2 = this.frames.iterator();

      while (var2.hasNext()) {
         if (((MouseClickedHelper3)var2.next()).isDragging()) {
            return false;
         }
      }

      return true;
   }

   public List<MouseClickedHelper3> getCategoryFrames() {
      return this.frames;
   }

   public List<MouseClickedHelper3> getFrames() {
      return this.frames;
   }

   static {
      ScissorStackUnderflowHelper var0 = new ScissorStackUnderflowHelper();
      SCISSOR_STACK = var0;
   }
}
