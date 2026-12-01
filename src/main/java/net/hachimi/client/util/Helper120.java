package net.hachimi.client.util;

public class Helper120 {
   private double doubleVal;

   public double method2038(double var1, double var3, double var5) {
      double var32 = Math.exp(-var3 * var5);
      double var16 = 1.0 - var32;
      double var24 = this.doubleVal;
      double var38 = this.doubleVal;
      double var34 = var1 - var38;
      double var40 = var16;
      double var36 = var34 * var40;
      double var26 = var24 + var36;
      this.doubleVal = var26;
      return this.doubleVal;
   }

   public void setValue2039(double var1) {
      this.doubleVal = var1;
   }

   public double method2040() {
      return this.doubleVal;
   }

   public void execute2041() {
      this.doubleVal = 0.0;
   }
}
