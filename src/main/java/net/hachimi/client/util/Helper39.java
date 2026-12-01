package net.hachimi.client.util;

import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

// $VF: synthetic class
public class Helper39 {
   public static final int[] ARRAY = new int[Mode.values().length];

   static {
      try {
         int[] var6 = ARRAY;
         int var14 = Mode.START_SPRINTING.ordinal();
         var6[var14] = 1;
      } catch (NoSuchFieldError var30) {
      }

      try {
         int[] var8 = ARRAY;
         int var16 = Mode.STOP_SPRINTING.ordinal();
         var8[var16] = 2;
      } catch (NoSuchFieldError var29) {
      }

      try {
         int[] var9 = ARRAY;
         int var18 = Mode.PRESS_SHIFT_KEY.ordinal();
         var9[var18] = 3;
      } catch (NoSuchFieldError var28) {
      }

      try {
         int[] var10 = ARRAY;
         int var20 = Mode.RELEASE_SHIFT_KEY.ordinal();
         var10[var20] = 4;
      } catch (NoSuchFieldError var27) {
      }
   }
}
