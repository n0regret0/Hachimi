package net.hachimi.client.util;

import java.util.Random;
import net.hachimi.client.api.Interface30;

public class Helper90 implements Interface30 {
   private static final String STRING = "0123456789abcdef";

   public static String method1290(int var0) {
      StringBuilder var1 = new StringBuilder(var0);
      StringBuilder var4 = var1;

      for (int var5 = 0; var5 < var0; var5++) {
         Random var11 = RANDOM;
         int var18 = "0123456789abcdef".length();
         int var6 = var11.nextInt(var18);
         StringBuilder var13 = var4;
         int var24 = var6;
         char var21 = "0123456789abcdef".charAt(var24);
         StringBuilder var14 = var13.append(var21);
      }

      return var4.toString();
   }
}
