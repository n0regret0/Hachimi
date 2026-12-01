package net.hachimi.client.util;

import net.hachimi.client.api.enums.VanillaNCPEnum;
import net.minecraft.util.math.Direction;

// $VF: synthetic class
public class Helper128 {
   static final int[] ARRAY;
   static final int[] ARRAY1 = new int[Direction.values().length];

   static {
      try {
         int[] var6 = ARRAY1;
         int var25 = Direction.NORTH.ordinal();
         var6[var25] = 1;
      } catch (NoSuchFieldError var61) {
      }

      try {
         int[] var7 = ARRAY1;
         int var27 = Direction.SOUTH.ordinal();
         var7[var27] = 2;
      } catch (NoSuchFieldError var60) {
      }

      try {
         int[] var8 = ARRAY1;
         int var29 = Direction.EAST.ordinal();
         var8[var29] = 3;
      } catch (NoSuchFieldError var59) {
      }

      try {
         int[] var10 = ARRAY1;
         int var31 = Direction.WEST.ordinal();
         var10[var31] = 4;
      } catch (NoSuchFieldError var58) {
      }

      try {
         int[] var12 = ARRAY1;
         int var33 = Direction.UP.ordinal();
         var12[var33] = 5;
      } catch (NoSuchFieldError var57) {
      }

      try {
         int[] var13 = ARRAY1;
         int var35 = Direction.DOWN.ordinal();
         var13[var35] = 6;
      } catch (NoSuchFieldError var56) {
      }

      ARRAY = new int[VanillaNCPEnum.values().length];

      try {
         int[] var18 = ARRAY;
         int var37 = VanillaNCPEnum.NCP.ordinal();
         var18[var37] = 1;
      } catch (NoSuchFieldError var55) {
      }

      try {
         int[] var20 = ARRAY;
         int var39 = VanillaNCPEnum.Grim.ordinal();
         var20[var39] = 2;
      } catch (NoSuchFieldError var54) {
      }
   }
}
