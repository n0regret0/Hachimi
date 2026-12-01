package net.hachimi.client.util;

import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;

// $VF: synthetic class
public class Helper50 {
   public static final int[] ARRAY;
   public static final int[] ARRAY1 = new int[Direction.values().length];

   static {
      try {
         int[] var6 = ARRAY1;
         int var27 = Direction.DOWN.ordinal();
         var6[var27] = 1;
      } catch (NoSuchFieldError var68) {
      }

      try {
         int[] var8 = ARRAY1;
         int var29 = Direction.UP.ordinal();
         var8[var29] = 2;
      } catch (NoSuchFieldError var67) {
      }

      try {
         int[] var9 = ARRAY1;
         int var31 = Direction.NORTH.ordinal();
         var9[var31] = 3;
      } catch (NoSuchFieldError var66) {
      }

      try {
         int[] var11 = ARRAY1;
         int var33 = Direction.SOUTH.ordinal();
         var11[var33] = 4;
      } catch (NoSuchFieldError var65) {
      }

      try {
         int[] var12 = ARRAY1;
         int var35 = Direction.WEST.ordinal();
         var12[var35] = 5;
      } catch (NoSuchFieldError var64) {
      }

      try {
         int[] var14 = ARRAY1;
         int var37 = Direction.EAST.ordinal();
         var14[var37] = 6;
      } catch (NoSuchFieldError var63) {
      }

      ARRAY = new int[Axis.values().length];

      try {
         int[] var19 = ARRAY;
         int var39 = Axis.X.ordinal();
         var19[var39] = 1;
      } catch (NoSuchFieldError var62) {
      }

      try {
         int[] var21 = ARRAY;
         int var41 = Axis.Y.ordinal();
         var21[var41] = 2;
      } catch (NoSuchFieldError var61) {
      }

      try {
         int[] var23 = ARRAY;
         int var43 = Axis.Z.ordinal();
         var23[var43] = 3;
      } catch (NoSuchFieldError var60) {
      }
   }
}
