package net.hachimi.client.util;

import java.util.Random;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;

public class HachimiclientHelper {
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/snowflake.png");
   private float floatVal;
   private float floatVal1;
   private float floatVal2;
   private float floatVal3;
   private float floatVal4;
   private float floatVal5;
   private final float floatVal6;
   private float floatVal7;
   private float floatVal8;
   private boolean flag = false;
   private final float floatVal9;

   public HachimiclientHelper(float var1, float var2, Random var3, int var4) {
      this.floatVal = var1;
      this.floatVal1 = var2;
      float var24 = (var3.nextFloat() - 0.5F) * 0.5F;
      this.floatVal2 = var24;
      float var28 = var3.nextFloat() * 0.8F + 0.2F;
      this.floatVal3 = var28;
      float var32 = var3.nextFloat() * 2.0F + 1.0F;
      this.floatVal4 = var32;
      this.floatVal6 = 100.0F;
      float var35 = this.floatVal6;
      this.floatVal5 = var35;
      float var38 = var3.nextFloat() * 360.0F;
      this.floatVal7 = var38;
      float var42 = (var3.nextFloat() - 0.5F) * 2.0F;
      this.floatVal8 = var42;
      float var45 = var4 * 0.8F;
      this.floatVal9 = var45;
   }

   public void method507(float var1, int var2) {
      float var33 = this.floatVal;
      float var75 = this.floatVal2 * var1;
      float var34 = var33 + var75;
      this.floatVal = var34;
      float var35 = this.floatVal1;
      float var78 = this.floatVal3 * var1;
      float var36 = var35 + var78;
      this.floatVal1 = var36;
      float var37 = this.floatVal7;
      float var81 = this.floatVal8 * var1;
      float var38 = var37 + var81;
      this.floatVal7 = var38;
      double var41 = this.floatVal2;
      double var95 = (Math.random() - 0.5) * 0.1;
      float var45 = (float)(var41 + var95);
      this.floatVal2 = var45;
      double var48 = this.floatVal3;
      double var99 = Math.random() * 0.05;
      float var52 = (float)(var48 + var99);
      this.floatVal3 = var52;
      float var55 = MathHelper.clamp(this.floatVal2, -1.0F, 1.0F);
      this.floatVal2 = var55;
      float var58 = MathHelper.clamp(this.floatVal3, 0.1F, 1.5F);
      this.floatVal3 = var58;
      float var17 = this.floatVal1;
      float var60 = this.floatVal9;
      if (var17 >= var60 && !this.flag) {
         this.flag = true;
      }

      if (this.flag) {
         float var25 = this.floatVal1;
         float var63 = this.floatVal9;
         float var26 = var25 - var63;
         float var65 = var2;
         float var85 = this.floatVal9;
         float var66 = var65 - var85;
         float var9 = var26 / var66;
         float var68 = this.floatVal6;
         float var104 = MathHelper.clamp(var9, 0.0F, 1.0F);
         float var87 = 1.0F - var104;
         float var69 = var68 * var87;
         this.floatVal5 = var69;
      }

      float var30 = this.floatVal1;
      float var72 = var2 + 50;
      if (var30 > var72) {
         this.floatVal5 = 0.0F;
      }
   }

   public void setValue508(DrawContext var1) {
      if (!(this.floatVal5 <= 0.0F)) {
         float var43;
         if (this.flag) {
            float var42 = this.floatVal5;
            float var58 = this.floatVal6;
            var43 = var42 / var58;
         } else {
            var43 = 0.5F;
         }

         int var15 = (int)(var43 * 128.0F) << 24 | 16777215;
         var1.getMatrices().push();
         MatrixStack var30 = var1.getMatrices();
         float var48 = this.floatVal;
         float var59 = this.floatVal1;
         var30.translate(var48, var59, 0.0F);
         MatrixStack var32 = var1.getMatrices();
         Quaternionf var49 = new Quaternionf();
         float var66 = (float)Math.toRadians(this.floatVal7);
         Quaternionf var50 = var49.rotateZ(var66);
         var32.multiply(var50);
         float var16 = this.floatVal4 / 2.0F;
         int var55 = (int)(this.floatVal4 * 3.0F);
         int var17 = Math.max(1, var55);
         Identifier var56 = IDENTIFIER;
         int var70 = -(var17 / 2);
         int var74 = -(var17 / 2);
         int var75 = var17;
         int var7 = var17;
         var1.drawTexture(var56, var70, var74, var75, var7, 0.0F, 0.0F, 16, 16, 16, 16);
         var1.getMatrices().pop();
      }
   }

   public boolean isFlag509() {
      boolean var5;
      if (this.floatVal5 > 0.0F) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean method510(int var1, int var2) {
      if (!(this.floatVal < -20.0F)) {
         float var9 = this.floatVal;
         float var17 = var1 + 20;
         if (!(var9 > var17)) {
            float var12 = this.floatVal1;
            float var20 = var2 + 50;
            boolean var14;
            if (var12 > var20) {
               var14 = true;
            } else {
               var14 = false;
            }

            return var14;
         }
      }

      return true;
   }
}
