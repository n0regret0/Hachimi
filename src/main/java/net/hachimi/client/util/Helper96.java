package net.hachimi.client.util;

import net.minecraft.util.math.Direction;

// $VF: synthetic class
public class Helper96 {
   static final int[] ARRAY = new int[Direction.values().length];

   static {
      try {
         int[] var6 = ARRAY;
         int var18 = Direction.UP.ordinal();
         var6[var18] = 1;
      } catch (NoSuchFieldError var44) {
      }

      try {
         int[] var8 = ARRAY;
         int var20 = Direction.DOWN.ordinal();
         var8[var20] = 2;
      } catch (NoSuchFieldError var43) {
      }

      try {
         int[] var10 = ARRAY;
         int var22 = Direction.NORTH.ordinal();
         var10[var22] = 3;
      } catch (NoSuchFieldError var42) {
      }

      try {
         int[] var12 = ARRAY;
         int var24 = Direction.SOUTH.ordinal();
         var12[var24] = 4;
      } catch (NoSuchFieldError var41) {
      }

      try {
         int[] var14 = ARRAY;
         int var26 = Direction.WEST.ordinal();
         var14[var26] = 5;
      } catch (NoSuchFieldError var40) {
      }

      try {
         int[] var15 = ARRAY;
         int var28 = Direction.EAST.ordinal();
         var15[var28] = 6;
      } catch (NoSuchFieldError var39) {
      }
   }
}
