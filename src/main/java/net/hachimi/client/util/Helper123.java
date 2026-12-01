package net.hachimi.client.util;

import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;

// $VF: synthetic class
public class Helper123 {
   static final int[] ARRAY;
   static final int[] ARRAY1 = new int[Axis.values().length];

   static {
      try {
         int[] var6 = ARRAY1;
         int var27 = Axis.X.ordinal();
         var6[var27] = 1;
      } catch (NoSuchFieldError var68) {
      }

      try {
         int[] var7 = ARRAY1;
         int var29 = Axis.Y.ordinal();
         var7[var29] = 2;
      } catch (NoSuchFieldError var67) {
      }

      try {
         int[] var8 = ARRAY1;
         int var31 = Axis.Z.ordinal();
         var8[var31] = 3;
      } catch (NoSuchFieldError var66) {
      }

      ARRAY = new int[Direction.values().length];

      try {
         int[] var13 = ARRAY;
         int var33 = Direction.UP.ordinal();
         var13[var33] = 1;
      } catch (NoSuchFieldError var65) {
      }

      try {
         int[] var15 = ARRAY;
         int var35 = Direction.DOWN.ordinal();
         var15[var35] = 2;
      } catch (NoSuchFieldError var64) {
      }

      try {
         int[] var16 = ARRAY;
         int var37 = Direction.NORTH.ordinal();
         var16[var37] = 3;
      } catch (NoSuchFieldError var63) {
      }

      try {
         int[] var17 = ARRAY;
         int var39 = Direction.SOUTH.ordinal();
         var17[var39] = 4;
      } catch (NoSuchFieldError var62) {
      }

      try {
         int[] var18 = ARRAY;
         int var41 = Direction.EAST.ordinal();
         var18[var41] = 5;
      } catch (NoSuchFieldError var61) {
      }

      try {
         int[] var20 = ARRAY;
         int var43 = Direction.WEST.ordinal();
         var20[var43] = 6;
      } catch (NoSuchFieldError var60) {
      }
   }
}
