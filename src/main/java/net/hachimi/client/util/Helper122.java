package net.hachimi.client.util;

import net.hachimi.client.api.enums.LINEARSINEINEnum;

public class Helper122 {
   public double doubleVal;
   public double doubleVal1;
   private long longVal = 0L;
   private long longVal2;

   public Helper122() {
      long var6 = System.currentTimeMillis();
      this.longVal2 = var6;
   }

   public double method2055(double var1, long var3, LINEARSINEINEnum var5) {
      double var32 = this.doubleVal1;
      if (var1 != var32) {
         double var24 = this.doubleVal;
         double var41 = this.doubleVal1;
         double var52 = this.doubleVal;
         double var43 = var41 - var52;
         double var55 = this.method2060(var5);
         double var45 = var43 * var55;
         double var26 = var24 + var45;
         this.doubleVal = var26;
         this.doubleVal1 = var1;
         this.execute2056();
      }

      this.longVal = var3;
      double var20 = this.doubleVal;
      double var35 = this.doubleVal1;
      double var47 = this.doubleVal;
      double var37 = var35 - var47;
      double var50 = this.method2060(var5);
      double var39 = var37 * var50;
      return var20 + var39;
   }

   public void execute2056() {
      long var2 = System.currentTimeMillis();
      this.longVal2 = var2;
   }

   public boolean isFlag2057() {
      long var3 = this.method2058();
      long var7 = this.longVal;
      boolean var6;
      if (var3 >= var7) {
         var6 = true;
      } else {
         var6 = false;
      }

      return var6;
   }

   protected long method2058() {
      long var1 = System.currentTimeMillis();
      long var6 = this.longVal2;
      return var1 - var6;
   }

   public double method2059() {
      if (!this.isFlag2057()) {
         if (this.longVal <= 0L) {
            return 1.0;
         }

         double var12 = this.method2058();
         double var21 = this.longVal;
         return var12 / var21;
      } else {
         return 1.0;
      }
   }

   public double method2060(LINEARSINEINEnum var1) {
      double var6 = this.method2059();
      return var1.ease(var6);
   }
}
