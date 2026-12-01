package net.hachimi.client.util;

import net.hachimi.client.api.enums.CURRENTAVERAGEEnum;

// $VF: synthetic class
public class Helper45 {
   public static final int[] ARRAY = new int[CURRENTAVERAGEEnum.values().length];

   static {
      try {
         int[] var6 = ARRAY;
         int var14 = CURRENTAVERAGEEnum.AVERAGE.ordinal();
         var6[var14] = 1;
      } catch (NoSuchFieldError var30) {
      }

      try {
         int[] var7 = ARRAY;
         int var16 = CURRENTAVERAGEEnum.CURRENT.ordinal();
         var7[var16] = 2;
      } catch (NoSuchFieldError var29) {
      }

      try {
         int[] var8 = ARRAY;
         int var18 = CURRENTAVERAGEEnum.MINIMAL.ordinal();
         var8[var18] = 3;
      } catch (NoSuchFieldError var28) {
      }

      try {
         int[] var10 = ARRAY;
         int var20 = CURRENTAVERAGEEnum.NONE.ordinal();
         var10[var20] = 4;
      } catch (NoSuchFieldError var27) {
      }
   }
}
