package net.hachimi.client.util;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Formatting;
import org.apache.commons.lang3.ArrayUtils;

public class MouseClickedHelper12 extends ConfigHelper<String> {
   private char[] buffer;
   private boolean typing;
   private boolean idling;
   private final Interface31 idleTimer;

   public MouseClickedHelper12(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<String> var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
      Helper98 var14 = new Helper98();
      this.idleTimer = var14;
      char[] var18 = ((String)var3.getValue()).toCharArray();
      this.buffer = var18;
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var14 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var52 = UI.getUIModule845().method77();
      float var41 = var8 + var52;
      this.setHeight(var41);
      this.x = var2;
      this.y = var3;
      int var38;
      if (UI.isFlag87()) {
         var38 = -16777216;
      } else {
         var38 = -1;
      }

      byte var15 = (byte)var38;
      boolean var54 = this.isWithin(var4, var5);
      int var17 = this.getAnimatedButtonColor(false, var54).getRGB();
      if (var17 != 0) {
         int var55 = var17;
         this.rect(var1, var55);
      }

      String var39;
      if (this.typing) {
         char[] var57 = this.buffer;
         String var32 = new String(var57);
         String var48 = this.getInsertionPoint();
         var39 = var32 + var48;
      } else {
         String var37 = UI.method387(this.config.getDisplayName());
         String var51 = String.valueOf(Formatting.GRAY);
         char[] var65 = this.buffer;
         String var59 = new String(var65);
         var39 = var37 + var51 + " " + var59;
      }

      String var58 = var39;
      float var12 = var14;
      float var61 = 2.0F * var12;
      float var60 = var2 + var61;
      float var67 = UI.getUIModule845().method137();
      float var13 = var14;
      float var68 = var67 * var13;
      float var63 = var3 + var68;
      byte var69 = var15;
      this.drawStringScaled(var1, var58, var60, var63, var69);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      if (this.isWithin(var1, var3)) {
         if (var5 == 0) {
            if (this.typing) {
               Config var16 = this.config;
               char[] var28 = this.buffer;
               String var23 = new String(var28);
               var16.setValue(var23);
               this.typing = false;
            } else {
               this.typing = true;
            }

            if (UI.getUIModule845().isFlag764()) {
               HachimiclientManager var20 = Managers.hachimiclientManager;
               SoundEvent var25 = HachimiclientManager.SOUNDEVENT;
               var20.setValue737(var25);
            }
         }
      } else {
         this.endTyping();
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
      if (this.typing) {
         switch (var1) {
            case 256:
               char[] var26 = this.config.getValue().toCharArray();
               this.buffer = var26;
               this.typing = false;
               break;
            case 257:
               Config var10 = this.config;
               char[] var32 = this.buffer;
               String var5 = new String(var32);
               var10.setValue(var5);
               this.typing = false;
               break;
            case 259:
               if (this.buffer.length != 0) {
                  char[] var20 = this.buffer;
                  int var31 = this.buffer.length - 1;
                  char[] var21 = ArrayUtils.remove(var20, var31);
                  this.buffer = var21;
               }
         }
      }
   }

   @Override
   public void charTyped(char var1, int var2) {
      if (this.typing) {
         char[] var9 = ArrayUtils.add(this.buffer, var1);
         this.buffer = var9;
      }
   }

   public void endTyping() {
      this.typing = false;
   }

   public boolean isTyping() {
      return this.typing;
   }

   public String getInsertionPoint() {
      Interface31 var4 = this.idleTimer;
      Integer var15 = 250;
      if (var4.method1912(var15)) {
         MouseClickedHelper12 var6 = this;
         boolean var18;
         if (!this.idling) {
            var18 = true;
         } else {
            var18 = false;
         }

         var6.idling = var18;
         this.idleTimer.execute1919();
      }

      String var14;
      if (this.idling) {
         if (this.typing) {
            var14 = "_";
         } else {
            var14 = "";
         }
      } else {
         var14 = "";
      }

      return var14;
   }
}
