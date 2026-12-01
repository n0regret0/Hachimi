package net.hachimi.client.util;

import org.jetbrains.annotations.NotNull;

public class CloneHelper {
   public double doubleVal;
   public double doubleVal1;
   public double doubleVal2;

   public CloneHelper(double var1, double var3, double var5) {
      this.doubleVal = var1;
      this.doubleVal1 = var3;
      this.doubleVal2 = var5;
   }

   public final double method1889() {
      return this.doubleVal;
   }

   public final double method1890() {
      return this.doubleVal1;
   }

   public final double method1891() {
      return this.doubleVal2;
   }

   public CloneHelper method1892(double var1) {
      this.doubleVal = var1;
      return this;
   }

   public CloneHelper getCloneHelper1893() {
      this.doubleVal1 = 0.0;
      return this;
   }

   public CloneHelper method1894(double var1) {
      this.doubleVal2 = var1;
      return this;
   }

   @NotNull
   public CloneHelper method1895(@NotNull CloneHelper var1) {
      double var7 = var1.doubleVal;
      double var9 = var1.doubleVal1;
      double var11 = var1.doubleVal2;
      return this.method1896(var7, var9, var11);
   }

   @NotNull
   public CloneHelper method1896(double var1, double var3, double var5) {
      double var15 = this.doubleVal + var1;
      this.doubleVal = var15;
      double var19 = this.doubleVal1 + var3;
      this.doubleVal1 = var19;
      double var23 = this.doubleVal2 + var5;
      this.doubleVal2 = var23;
      return this;
   }

   @NotNull
   public CloneHelper method1897(@NotNull CloneHelper var1) {
      double var7 = var1.doubleVal;
      double var9 = var1.doubleVal1;
      double var11 = var1.doubleVal2;
      return this.method1898(var7, var9, var11);
   }

   @NotNull
   public CloneHelper method1898(double var1, double var3, double var5) {
      double var15 = this.doubleVal - var1;
      this.doubleVal = var15;
      double var19 = this.doubleVal1 - var3;
      this.doubleVal1 = var19;
      double var23 = this.doubleVal2 - var5;
      this.doubleVal2 = var23;
      return this;
   }

   @NotNull
   public CloneHelper getCloneHelper1899() {
      double var5 = this.doubleVal;
      double var7 = this.doubleVal1;
      double var9 = this.doubleVal2;
      return new CloneHelper(var5, var7, var9);
   }

   @NotNull
   public CloneHelper method1900(@NotNull CloneHelper var1) {
      double var7 = var1.doubleVal;
      double var9 = var1.doubleVal1;
      double var11 = var1.doubleVal2;
      return this.method1901(var7, var9, var11);
   }

   @NotNull
   public CloneHelper method1901(double var1, double var3, double var5) {
      double var15 = this.doubleVal * var1;
      this.doubleVal = var15;
      double var19 = this.doubleVal1 * var3;
      this.doubleVal1 = var19;
      double var23 = this.doubleVal2 * var5;
      this.doubleVal2 = var23;
      return this;
   }

   public double method1902() {
      double var5 = Helper101.method1926(this.doubleVal);
      double var15 = Helper101.method1926(this.doubleVal1);
      double var7 = var5 + var15;
      double var20 = Helper101.method1926(this.doubleVal2);
      return Math.sqrt(var7 + var20);
   }

   @NotNull
   @Override
   public Object clone() throws CloneNotSupportedException {
      return this.getCloneHelper1899();
   }
}
