package net.hachimi.client.util;

import net.hachimi.client.api.enums.VanillaNCPEnum;
import net.minecraft.util.math.Direction;

// $VF: synthetic class
public class Helper136 {
   static final int[] ARRAY;
   static final int[] ARRAY1 = new int[Direction.values().length];

   static {
      try {
         int[] var6 = ARRAY1;
         int var27 = Direction.NORTH.ordinal();
         var6[var27] = 1;
      } catch (NoSuchFieldError var68) {
      }

      try {
         int[] var8 = ARRAY1;
         int var29 = Direction.SOUTH.ordinal();
         var8[var29] = 2;
      } catch (NoSuchFieldError var67) {
      }

      try {
         int[] var9 = ARRAY1;
         int var31 = Direction.EAST.ordinal();
         var9[var31] = 3;
      } catch (NoSuchFieldError var66) {
      }

      try {
         int[] var10 = ARRAY1;
         int var33 = Direction.WEST.ordinal();
         var10[var33] = 4;
      } catch (NoSuchFieldError var65) {
      }

      try {
         int[] var11 = ARRAY1;
         int var35 = Direction.UP.ordinal();
         var11[var35] = 5;
      } catch (NoSuchFieldError var64) {
      }

      try {
         int[] var13 = ARRAY1;
         int var37 = Direction.DOWN.ordinal();
         var13[var37] = 6;
      } catch (NoSuchFieldError var63) {
      }

      ARRAY = new int[VanillaNCPEnum.values().length];

      try {
         int[] var17 = ARRAY;
         int var39 = VanillaNCPEnum.Vanilla.ordinal();
         var17[var39] = 1;
      } catch (NoSuchFieldError var62) {
      }

      try {
         int[] var19 = ARRAY;
         int var41 = VanillaNCPEnum.NCP.ordinal();
         var19[var41] = 2;
      } catch (NoSuchFieldError var61) {
      }

      try {
         int[] var21 = ARRAY;
         int var43 = VanillaNCPEnum.Grim.ordinal();
         var21[var43] = 3;
      } catch (NoSuchFieldError var60) {
      }
   }
}
