package net.hachimi.client.util;

import net.minecraft.util.math.Direction;

// $VF: synthetic class
public class Helper49 {
   public static final int[] ARRAY = new int[Direction.values().length];

   static {
      try {
         int[] var6 = ARRAY;
         int var14 = Direction.EAST.ordinal();
         var6[var14] = 1;
      } catch (NoSuchFieldError var30) {
      }

      try {
         int[] var8 = ARRAY;
         int var16 = Direction.WEST.ordinal();
         var8[var16] = 2;
      } catch (NoSuchFieldError var29) {
      }

      try {
         int[] var10 = ARRAY;
         int var18 = Direction.SOUTH.ordinal();
         var10[var18] = 3;
      } catch (NoSuchFieldError var28) {
      }

      try {
         int[] var11 = ARRAY;
         int var20 = Direction.NORTH.ordinal();
         var11[var20] = 4;
      } catch (NoSuchFieldError var27) {
      }
   }
}
