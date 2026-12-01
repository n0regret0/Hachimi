package net.hachimi.client.util;

import java.awt.Color;
import net.hachimi.client.api.MouseClickedInterface;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.module.UI;

public abstract class AnimatedButtonColorHelper extends StringScaledHelper implements MouseClickedInterface {
   private static final Color TRANSPARENT;
   protected final MouseClickedHelper frame;
   protected final Animation hoverAnimation;
   protected final AnimateHelper colorTransition;

   public AnimatedButtonColorHelper(MouseClickedHelper var1, float var2, float var3, float var4, float var5) {
      LINEARSINEINEnum var10 = LINEARSINEINEnum.LINEAR;
      Animation var7 = new Animation(false, 150.0F, var10);
      this.hoverAnimation = var7;
      AnimateHelper var18 = new AnimateHelper();
      this.colorTransition = var18;
      this.frame = var1;
      this.x = var2;
      this.y = var3;
      this.width = var4;
      this.height = var5;
   }

   public AnimatedButtonColorHelper(MouseClickedHelper var1) {
      LINEARSINEINEnum var6 = LINEARSINEINEnum.LINEAR;
      Animation var3 = new Animation(false, 150.0F, var6);
      this.hoverAnimation = var3;
      AnimateHelper var10 = new AnimateHelper();
      this.colorTransition = var10;
      this.frame = var1;
   }

   public Color getAnimatedButtonColor(boolean var1, boolean var2) {
      Color var37;
      if (var1) {
         UI var17 = UI.getUIModule845();
         double var26 = this.y;
         int var38 = var17.method802(var26);
         Color var19;
         int var31 = var38;
         short var36;
         if (var2) {
            var36 = 200;
         } else {
            var36 = 160;
         }

         int var32 = Helper116.method1984(var31, var36);
         var19 = new Color(var32, true);
         var37 = var19;
      } else if (var2) {
         UI var10 = UI.getUIModule845();
         double var21 = this.y;
         int var8 = var10.method802(var21);
         int var28 = Helper116.method1984(var8, 60);
         Color var12 = new Color(var28, true);
         var37 = var12;
      } else {
         var37 = TRANSPARENT;
      }

      AnimateHelper var14 = this.colorTransition;
      Color var23 = var37;
      LINEARSINEINEnum var7 = LINEARSINEINEnum.QUINT_OUT;
      return var14.animate(var23, 150L, var7);
   }

   public Color animateColor(Color var1, long var2, LINEARSINEINEnum var4) {
      return this.colorTransition.animate(var1, var2, var4);
   }

   @Override
   public void mouseClicked(double var1, double var3, int var5) {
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

   public MouseClickedHelper getFrame() {
      return this.frame;
   }

   static {
      Color var0 = new Color(0, 0, 0, 0);
      TRANSPARENT = var0;
   }
}
