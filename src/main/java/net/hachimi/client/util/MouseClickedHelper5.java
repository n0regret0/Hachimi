package net.hachimi.client.util;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.impl.gui.screen.ClickGuiScreen;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;

public class MouseClickedHelper5 extends ConfigHelper<ToJsonHelper> {
   private boolean listening;

   public MouseClickedHelper5(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<ToJsonHelper> var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var14 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var80 = UI.getUIModule845().method77();
      float var66 = var8 + var80;
      this.setHeight(var66);
      this.x = var2;
      this.y = var3;
      ToJsonHelper var15 = this.config.getValue();
      String var33;
      if (this.listening) {
         var33 = "...";
      } else {
         var33 = var15.getString89();
      }

      String var16 = var33;
      String var63;
      if (var16.length() != 1) {
         var63 = UI.method387(var16);
      } else {
         var63 = var16;
      }

      String var17 = var63;
      boolean var18 = this.isWithin(var4, var5);
      boolean var83 = var18;
      int var19 = this.getAnimatedButtonColor(false, var83).getRGB();
      if (var19 != 0) {
         int var84 = var19;
         this.rect(var1, var84);
      }

      int var44;
      if (UI.isFlag87()) {
         var44 = -16777216;
      } else {
         var44 = -1;
      }

      byte var20 = (byte)var44;
      float var12 = var14;
      float var100 = 2.0F * var12;
      float var92 = var2 + var100;
      float var116 = UI.getUIModule845().method137();
      float var13 = var14;
      float var117 = var116 * var13;
      float var102 = var3 + var117;
      byte var118 = var20;
      this.drawIconScaled(var1, "A", var92, var102, var118);
      String var58;
      if (!var18 || !ClickGuiScreen.SHIFT_HELD) {
         var58 = UI.method387(this.config.getDisplayName());
      } else if (var15.isFlag84()) {
         var58 = "Hold";
      } else {
         var58 = "Toggle";
      }

      String var88 = var58;
      float var119 = var14;
      float var104 = 13.0F * var119;
      float var94 = var2 + var104;
      float var121 = UI.getUIModule845().method137();
      float var130 = var14;
      float var122 = var121 * var130;
      float var106 = var3 + var122;
      byte var123 = var20;
      this.drawStringScaled(var1, var88, var94, var106, var123);
      float var54 = Helper12.method71(var17);
      float var77 = var14;
      float var22 = var54 * var77;
      String var89 = var17;
      float var108 = this.width;
      float var124 = var14;
      float var109 = var108 * var124;
      float var96 = var2 + var109;
      float var110 = var22;
      float var97 = var96 - var110;
      float var125 = var14;
      float var112 = 2.0F * var125;
      float var98 = var97 - var112;
      float var127 = UI.getUIModule845().method137();
      float var131 = var14;
      float var128 = var127 * var131;
      float var114 = var3 + var128;
      this.drawStringScaled(var1, var89, var98, var114, -5592406);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      if (this.listening) {
         MacroConfig var15 = (MacroConfig)this.config;
         int var35 = 1000 + var5;
         var15.setValue(var35);
         this.listening = false;
      } else if (this.isWithin(var1, var3)) {
         if (var5 == 0) {
            if (ClickGuiScreen.SHIFT_HELD) {
               ToJsonHelper var11 = this.config.getValue();
               ToJsonHelper var33 = var11;
               boolean var45;
               if (!var11.isFlag84()) {
                  var45 = true;
               } else {
                  var45 = false;
               }

               var33.setValue85(var45);
            } else {
               this.listening = true;
            }
         } else if (var5 != 1) {
            if (var5 == 2) {
               MouseClickedHelper5 var22 = this;
               Config var23 = var22.config;
               MacroConfig var24 = (MacroConfig)var23;
               byte var41 = -1;
               var24.setValue(var41);
            }
         } else {
            MouseClickedHelper5 var46 = this;
            Config var47 = var46.config;
            MacroConfig var48 = (MacroConfig)var47;
            byte var49 = -1;
            var48.setValue(var49);
         }

         if (UI.getUIModule845().isFlag764()) {
            HachimiclientManager var27 = Managers.hachimiclientManager;
            SoundEvent var42 = HachimiclientManager.SOUNDEVENT;
            var27.setValue737(var42);
         }
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   @Override
   public void keyPressed(int var1, int var2, int var3) {
      if (this.listening) {
         if (var1 == 256 || var1 == 259) {
            MouseClickedHelper5 var22 = this;
            Config var23 = var22.config;
            MacroConfig var24 = (MacroConfig)var23;
            byte var25 = -1;
            var24.setValue(var25);
         } else if (var1 == 261) {
            MouseClickedHelper5 var14 = this;
            Config var15 = var14.config;
            MacroConfig var16 = (MacroConfig)var15;
            byte var21 = -1;
            var16.setValue(var21);
         } else {
            ((MacroConfig)this.config).setValue(var1);
         }

         this.listening = false;
      }
   }

   @Override
   public void charTyped(char var1, int var2) {
   }

   public boolean isListening() {
      return this.listening;
   }

   public void setListening(boolean var1) {
      this.listening = var1;
   }
}
