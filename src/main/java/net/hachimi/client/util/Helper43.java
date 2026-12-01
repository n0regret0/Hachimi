package net.hachimi.client.util;

import net.hachimi.client.api.enums.LinearSineOutEnum;

public class Helper43 {
   private long longVal;
   private long longVal1;
   private boolean flag;

   public Helper43(long var1) {
      this.longVal = var1;
      long var11 = System.currentTimeMillis();
      this.longVal1 = var11;
      boolean var16;
      if (var1 > 0L) {
         var16 = true;
      } else {
         var16 = false;
      }

      this.flag = var16;
   }

   public void setValue716(long var1) {
      this.longVal = var1;
      boolean var12;
      if (var1 > 0L) {
         var12 = true;
      } else {
         var12 = false;
      }

      this.flag = var12;
   }

   public double method717() {
      if (this.longVal <= 0L) {
         return 0.0;
      }

      long var11 = System.currentTimeMillis();
      long var30 = this.longVal1;
      double var15 = var11 - var30;
      double var35 = this.longVal;
      double var4 = var15 / var35;
      double var27;
      if (this.flag) {
         var27 = Math.min(var4, 1.0);
      } else {
         double var37 = var4;
         var27 = Math.max(1.0 - var37, 0.0);
      }

      return var27;
   }

   public double method718(LinearSineOutEnum var1) {
      double var6 = this.method717();
      return var1.ease(var6);
   }
}
