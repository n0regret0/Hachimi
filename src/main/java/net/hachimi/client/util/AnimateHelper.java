package net.hachimi.client.util;

import java.awt.Color;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.minecraft.util.math.MathHelper;

public class AnimateHelper {
   private Color startColor;
   private Color targetColor;
   private long startTime;
   private long duration;

   public AnimateHelper() {
      long var2 = System.currentTimeMillis();
      this.startTime = var2;
      this.duration = 150L;
   }

   public Color animate(Color var1, long var2, LINEARSINEINEnum var4) {
      long var25 = Math.max(1L, var2);
      this.duration = var25;
      if (this.startColor != null) {
         if (this.targetColor == null) {
            AnimateHelper var22 = this;
            Color var35 = var1;
            var22.startColor = var35;
            AnimateHelper var23 = this;
            Color var36 = var1;
            var23.targetColor = var36;
            AnimateHelper var24 = this;
            long var37 = System.currentTimeMillis();
            var24.startTime = var37;
         } else {
            Color var28 = this.targetColor;
            if (!var1.equals(var28)) {
               Color var30 = this.evaluate(var4);
               this.startColor = var30;
               this.targetColor = var1;
               long var32 = System.currentTimeMillis();
               this.startTime = var32;
            }
         }
      } else {
         AnimateHelper var39 = this;
         Color var42 = var1;
         var39.startColor = var42;
         AnimateHelper var40 = this;
         Color var43 = var1;
         var40.targetColor = var43;
         AnimateHelper var41 = this;
         long var44 = System.currentTimeMillis();
         var41.startTime = var44;
      }

      return this.evaluate(var4);
   }

   private Color evaluate(LINEARSINEINEnum var1) {
      long var2 = System.currentTimeMillis();
      long var67 = this.startTime;
      double var21 = var2 - var67;
      double var72 = this.duration;
      double var4 = MathHelper.clamp(var21 / var72, 0.0, 1.0);
      double var13 = var1.ease(var4);
      int var32 = this.startColor.getRed();
      int var53 = this.targetColor.getRed();
      double var76 = var13;
      int var15 = MathHelper.clamp(lerp(var32, var53, var76), 0, 255);
      int var37 = this.startColor.getGreen();
      int var57 = this.targetColor.getGreen();
      double var79 = var13;
      int var16 = MathHelper.clamp(lerp(var37, var57, var79), 0, 255);
      int var42 = this.startColor.getBlue();
      int var61 = this.targetColor.getBlue();
      double var82 = var13;
      int var17 = MathHelper.clamp(lerp(var42, var61, var82), 0, 255);
      int var47 = this.startColor.getAlpha();
      int var65 = this.targetColor.getAlpha();
      double var85 = var13;
      int var18 = MathHelper.clamp(lerp(var47, var65, var85), 0, 255);
      int var88 = var15;
      int var7 = var16;
      int var89 = var17;
      int var10 = var18;
      return new Color(var88, var7, var89, var10);
   }

   private static int lerp(int var0, int var1, double var2) {
      double var9 = var0;
      double var17 = (var1 - var0) * var2;
      return (int)(var9 + var17);
   }
}
