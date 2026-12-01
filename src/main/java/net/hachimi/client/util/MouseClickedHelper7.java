package net.hachimi.client.util;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.manager.HachimiclientManager;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.init.Managers;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvent;

public class MouseClickedHelper7 extends ConfigHelper<Boolean> {
   public MouseClickedHelper7(MouseClickedHelper3 var1, MouseClickedHelper4 var2, Config<Boolean> var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
      Animation var13 = var3.getAnimation();
      boolean var17 = (Boolean)var3.getValue();
      var13.setValue2027(var17);
   }

   @Override
   public void render(DrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var14 = UI.floatVal1;
      int var8 = Helper12.method76();
      int var50 = UI.getUIModule845().method77();
      float var35 = var8 + var50;
      this.setHeight(var35);
      this.x = var2;
      this.y = var3;
      boolean var15 = this.isWithin(var4, var5);
      boolean var23 = var15;
      boolean var41 = this.hoverAnimation.isFlag2028();
      if (var23 != var41) {
         Animation var25 = this.hoverAnimation;
         boolean var42 = var15;
         var25.setValue2027(var42);
      }

      boolean var47 = this.config.getValue();
      boolean var52 = var15;
      int var16 = this.getAnimatedButtonColor(var47, var52).getRGB();
      if (var16 != 0) {
         int var53 = var16;
         this.rect(var1, var53);
      }

      int var33;
      if (UI.isFlag87()) {
         var33 = -16777216;
      } else {
         var33 = -1;
      }

      byte var17 = (byte)var33;
      String var57 = UI.method387(this.config.getDisplayName());
      float var12 = var14;
      float var59 = 2.0F * var12;
      float var58 = var2 + var59;
      float var63 = UI.getUIModule845().method137();
      float var13 = var14;
      float var64 = var63 * var13;
      float var61 = var3 + var64;
      byte var65 = var17;
      this.drawStringScaled(var1, var57, var58, var61, var65);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
      if (this.isWithin(var1, var3) && var5 == 0) {
         boolean var11 = this.config.getValue();
         Config var20 = this.config;
         boolean var25;
         if (!var11) {
            var25 = true;
         } else {
            var25 = false;
         }

         Boolean var26 = var25;
         var20.setValue(var26);
         if (UI.getUIModule845().isFlag764()) {
            HachimiclientManager var23 = Managers.hachimiclientManager;
            SoundEvent var27 = HachimiclientManager.SOUNDEVENT;
            var23.setValue737(var27);
         }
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
}
