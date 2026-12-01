package net.hachimi.client.api.render;

import net.hachimi.client.api.enums.LINEARSINEINEnum;

public class Animation {
   private final LINEARSINEINEnum lINEARSINEINEnum;
   private float floatVal;
   private long longVal = 0L;
   private boolean flag;

   public Animation(float var1) {
      this(false, var1);
   }

   public Animation(boolean var1, float var2) {
      this(var1, var2, LINEARSINEINEnum.LINEAR);
   }

   public Animation(boolean var1, float var2, LINEARSINEINEnum var3) {
      this.floatVal = var2;
      this.flag = var1;
      this.lINEARSINEINEnum = var3;
   }

   public void setValue2027(boolean var1) {
      double var18;
      if (!var1) {
         double var16 = System.currentTimeMillis();
         double var34 = this.method2029();
         double var26 = 1.0 - var34;
         double var38 = this.floatVal;
         double var28 = var26 * var38;
         var18 = var16 - var28;
      } else {
         double var9 = System.currentTimeMillis();
         double var20 = this.method2029();
         double var31 = this.floatVal;
         double var22 = var20 * var31;
         var18 = var9 - var22;
      }

      long var11 = (long)var18;
      this.longVal = var11;
      this.flag = var1;
   }

   public boolean isFlag2028() {
      return this.flag;
   }

   public double method2029() {
      LINEARSINEINEnum var3 = this.lINEARSINEINEnum;
      double var6 = this.method2030();
      return var3.ease(var6);
   }

   public double method2030() {
      double var10;
      if (this.flag) {
         long var2 = System.currentTimeMillis();
         long var29 = this.longVal;
         float var14 = (float)(var2 - var29);
         float var22 = this.floatVal;
         double var16 = var14 / var22;
         var10 = this.method2032(var16);
      } else {
         long var23 = System.currentTimeMillis();
         long var33 = this.longVal;
         float var27 = (float)(var23 - var33);
         float var32 = this.floatVal;
         float var28 = var27 / var32;
         double var20 = 1.0F - var28;
         var10 = this.method2032(var20);
      }

      return var10;
   }

   public double method2031() {
      double var10 = this.method2029();
      double var8 = 1.0 * var10;
      return 1.0 + var8;
   }

   private double method2032(double var1) {
      double var10;
      if (var1 < 0.0) {
         var10 = 0.0;
      } else {
         var10 = Math.min(var1, 1.0);
      }

      return var10;
   }

   public double method2033() {
      return this.floatVal;
   }

   public void setValue2034(float var1) {
      this.floatVal = var1;
   }

   public boolean isFlag2035() {
      if (!this.isFlag2028()) {
         if (this.method2029() == 0.0) {
            return true;
         }

         Animation var9 = this;
         boolean var10 = var9.isFlag2028();
         if (!var10) {
            return false;
         }
      } else {
         Animation var16 = this;
         boolean var17 = var16.isFlag2028();
         if (!var17) {
            return false;
         }
      }

      boolean var15;
      if (this.method2029() == 1.0) {
         var15 = true;
      } else {
         var15 = false;
      }

      return var15;
   }

   public void execute2036() {
      long var2 = System.currentTimeMillis();
      this.longVal = var2;
   }

   public void execute2037() {
      this.execute2036();
   }
}
