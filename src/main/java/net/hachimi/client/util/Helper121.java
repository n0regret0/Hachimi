package net.hachimi.client.util;

import net.hachimi.client.api.enums.LINEARSINEINEnum;

public class Helper121 {
   private final LINEARSINEINEnum lINEARSINEINEnum;
   private double doubleVal;
   private double doubleVal1;
   private float floatVal;
   private long longVal = 0L;
   private boolean flag;

   public Helper121(double var1, double var3, float var5) {
      this(false, var1, var3, var5);
   }

   public Helper121(boolean var1, double var2, double var4, float var6) {
      this(var1, var2, var4, var6, LINEARSINEINEnum.LINEAR);
   }

   public Helper121(boolean var1, double var2, double var4, float var6, LINEARSINEINEnum var7) {
      this.doubleVal = var2;
      this.doubleVal1 = var4;
      this.floatVal = var6;
      this.flag = var1;
      this.lINEARSINEINEnum = var7;
   }

   public double method2042() {
      return this.doubleVal;
   }

   public void setValue2043(double var1) {
      this.doubleVal = var1;
   }

   public double method2044() {
      return this.doubleVal1;
   }

   public void setValue2045(double var1) {
      this.doubleVal1 = var1;
   }

   public void setValue2046(boolean var1) {
      double var19;
      if (!var1) {
         double var10 = System.currentTimeMillis();
         double var30 = this.method2048();
         double var21 = 1.0 - var30;
         double var34 = this.floatVal;
         double var23 = var21 * var34;
         var19 = var10 - var23;
      } else {
         double var17 = System.currentTimeMillis();
         double var26 = this.method2048();
         double var38 = this.floatVal;
         double var28 = var26 * var38;
         var19 = var17 - var28;
      }

      long var12 = (long)var19;
      this.longVal = var12;
      this.flag = var1;
   }

   public boolean isFlag2047() {
      return this.flag;
   }

   public double method2048() {
      LINEARSINEINEnum var3 = this.lINEARSINEINEnum;
      double var6 = this.method2049();
      return var3.ease(var6);
   }

   public double method2049() {
      double var9;
      if (this.flag) {
         long var2 = System.currentTimeMillis();
         long var29 = this.longVal;
         float var14 = (float)(var2 - var29);
         float var22 = this.floatVal;
         double var16 = var14 / var22;
         var9 = this.method2051(var16);
      } else {
         long var23 = System.currentTimeMillis();
         long var33 = this.longVal;
         float var27 = (float)(var23 - var33);
         float var32 = this.floatVal;
         float var28 = var27 / var32;
         double var20 = 1.0F - var28;
         var9 = this.method2051(var20);
      }

      return var9;
   }

   public double method2050() {
      double var4 = this.doubleVal;
      double var8 = this.doubleVal1;
      double var14 = this.doubleVal;
      double var10 = var8 - var14;
      double var17 = this.method2048();
      double var12 = var10 * var17;
      return var4 + var12;
   }

   private double method2051(double var1) {
      double var10;
      if (var1 < 0.0) {
         var10 = 0.0;
      } else {
         var10 = Math.min(var1, 1.0);
      }

      return var10;
   }

   public double method2052() {
      return this.floatVal;
   }

   public void setValue2053(float var1) {
      this.floatVal = var1;
   }

   public boolean isFlag2054() {
      if (!this.isFlag2047()) {
         if (this.method2048() == 0.0) {
            return true;
         }

         Helper121 var9 = this;
         boolean var10 = var9.isFlag2047();
         if (!var10) {
            return false;
         }
      } else {
         Helper121 var16 = this;
         boolean var17 = var16.isFlag2047();
         if (!var17) {
            return false;
         }
      }

      return this.method2048() == 1.0;
   }
}
