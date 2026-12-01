package net.hachimi.client.util;

import net.hachimi.client.api.enums.ScreenHotbarEnum;

// $VF: synthetic class
public class Helper113 {
   static final int[] ARRAY = new int[ScreenHotbarEnum.values().length];

   static {
      try {
         int[] var6 = ARRAY;
         int var12 = ScreenHotbarEnum.Pick.ordinal();
         var6[var12] = 1;
      } catch (NoSuchFieldError var23) {
      }

      try {
         int[] var8 = ARRAY;
         int var14 = ScreenHotbarEnum.Hotbar.ordinal();
         var8[var14] = 2;
      } catch (NoSuchFieldError var22) {
      }

      try {
         int[] var10 = ARRAY;
         int var16 = ScreenHotbarEnum.Screen.ordinal();
         var10[var16] = 3;
      } catch (NoSuchFieldError var21) {
      }
   }
}
