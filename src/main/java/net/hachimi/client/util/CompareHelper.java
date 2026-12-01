package net.hachimi.client.util;

import java.util.Comparator;

public class CompareHelper implements Comparator<Helper148> {
   public int method2208(Helper148 var1, Helper148 var2) {
      double var6 = var1.method2202();
      double var13 = var1.method2206();
      double var8 = var6 + var13;
      double var16 = var2.method2202();
      double var20 = var2.method2206();
      double var18 = var16 + var20;
      return (int)(var8 - var18);
   }

   public int compare(Helper148 var1, Helper148 var2) {
      return this.method2208(var1, var2);
   }
}
