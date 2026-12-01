package net.hachimi.client.util;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;
import org.apache.commons.lang3.ArrayUtils;

public class MouseClickedHelper2 extends AnimatedButtonColorHelper {
   public static String SEARCH_TEXT = null;
   private final Interface31 idleTimer;
   private char[] buffer;
   private boolean typing;
   private boolean unfocused;
   private boolean idling;

   public MouseClickedHelper2(MouseClickedHelper var1, float var2, float var3) {
      super(var1, var2, var3, 102.0F, 13.0F);
      Helper98 var12 = new Helper98();
      this.idleTimer = var12;
      char[] var14 = "".toCharArray();
      this.buffer = var14;
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4) {
      float var12 = this.x;
      float var13 = this.y;
      this.render(var1, var12, var13, var2, var3, var4);
   }

   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var14 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var46 = UI.getUIModule845().method77();
      float var37 = var8 + var46;
      this.setHeight(var37);
      this.x = var2;
      this.y = var3;
      int var15 = UI.getUIModule845().method851(-1);
      String var35;
      if (this.typing) {
         char[] var51 = this.buffer;
         String var34 = new String(var51);
         String var45 = this.getInsertionPoint();
         var35 = var34 + var45;
      } else {
         var35 = UI.method387("Search..");
      }

      String var16 = var35;
      if (this.unfocused && var16.isEmpty()) {
         var16 = UI.method387("Search..");
      }

      String var49 = var16;
      float var12 = var14;
      float var53 = 3.0F * var12;
      float var52 = var2 + var53;
      float var57 = UI.getUIModule845().method137();
      float var13 = var14;
      float var58 = var57 * var13;
      float var55 = var3 + var58;
      int var59 = var15;
      this.drawStringScaled(var1, var49, var52, var55, var59);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      if (this.isWithin(var1, var3)) {
         if (var5 == 0) {
            label35: {
               MouseClickedHelper2 var18;
               boolean var34;
               label34: {
                  label33: {
                     if (this.typing) {
                        if (this.unfocused) {
                           break label35;
                        }

                        var18 = this;
                        MouseClickedHelper2 var28 = this;
                        boolean var29 = var28.typing;
                        if (!var29) {
                           break label33;
                        }
                     } else {
                        var18 = this;
                        MouseClickedHelper2 var35 = this;
                        boolean var36 = var35.typing;
                        if (!var36) {
                           break label33;
                        }
                     }

                     var34 = false;
                     break label34;
                  }

                  var34 = true;
               }

               var18.typing = var34;
               if (!this.typing) {
                  SEARCH_TEXT = null;
                  char[] var31 = "".toCharArray();
                  this.buffer = var31;
               }
            }

            this.unfocused = false;
            if (UI.getUIModule845().isFlag764()) {
               HachimiclientManager var26 = Managers.hachimiclientManager;
               SoundEvent var33 = HachimiclientManager.SOUNDEVENT;
               var26.setValue737(var33);
            }
         }
      } else {
         this.unfocused = true;
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
      if (this.typing) {
         switch (var1) {
            case 32:
               this.unfocused = true;
               break;
            case 256:
               MouseClickedHelper2 var33 = this;
               boolean var32 = false;
               var33.typing = var32;
               Object var34 = null;
               SEARCH_TEXT = (String)var34;
               MouseClickedHelper2 var35 = this;
               String var36 = "";
               char[] var37 = var36.toCharArray();
               var35.buffer = var37;
               break;
            case 257:
               MouseClickedHelper2 var10 = this;
               boolean var5 = false;
               var10.typing = var5;
               Object var11 = null;
               SEARCH_TEXT = (String)var11;
               MouseClickedHelper2 var12 = this;
               String var21 = "";
               char[] var22 = var21.toCharArray();
               var12.buffer = var22;
               break;
            case 259:
               if (this.buffer.length != 0 && !this.unfocused) {
                  char[] var25 = this.buffer;
                  int var29 = this.buffer.length - 1;
                  char[] var26 = ArrayUtils.remove(var25, var29);
                  this.buffer = var26;
                  char[] var31 = this.buffer;
                  String var20 = new String(var31);
                  SEARCH_TEXT = var20;
               }
         }
      }
   }

   @Override
   public void charTyped(char var1, int var2) {
      if (this.typing && !this.unfocused) {
         char[] var12 = ArrayUtils.add(this.buffer, var1);
         this.buffer = var12;
         char[] var14 = this.buffer;
         String var10 = new String(var14);
         SEARCH_TEXT = var10;
      }
   }

   public boolean isTyping() {
      return this.typing;
   }

   public String getInsertionPoint() {
      Interface31 var4 = this.idleTimer;
      Integer var17 = 250;
      if (var4.method1912(var17)) {
         MouseClickedHelper2 var6 = this;
         boolean var21;
         if (!this.idling) {
            var21 = true;
         } else {
            var21 = false;
         }

         var6.idling = var21;
         this.idleTimer.execute1919();
      }

      String var15;
      if (this.idling && this.typing && !this.unfocused) {
         var15 = "_";
      } else {
         var15 = "";
      }

      return var15;
   }
}
