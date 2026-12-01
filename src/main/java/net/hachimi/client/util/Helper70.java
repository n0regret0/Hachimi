package net.hachimi.client.util;

import net.hachimi.client.api.enums.OBSIDIANOBSIDIANBEDROCKEnum;

// $VF: synthetic class
public class Helper70 {
   public static final int[] ARRAY = new int[OBSIDIANOBSIDIANBEDROCKEnum.values().length];

   static {
      try {
         int[] var6 = ARRAY;
         int var14 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN.ordinal();
         var6[var14] = 1;
      } catch (NoSuchFieldError var30) {
      }

      try {
         int[] var8 = ARRAY;
         int var16 = OBSIDIANOBSIDIANBEDROCKEnum.OBSIDIAN_BEDROCK.ordinal();
         var8[var16] = 2;
      } catch (NoSuchFieldError var29) {
      }

      try {
         int[] var10 = ARRAY;
         int var18 = OBSIDIANOBSIDIANBEDROCKEnum.BEDROCK.ordinal();
         var10[var18] = 3;
      } catch (NoSuchFieldError var28) {
      }

      try {
         int[] var11 = ARRAY;
         int var20 = OBSIDIANOBSIDIANBEDROCKEnum.VOID.ordinal();
         var11[var20] = 4;
      } catch (NoSuchFieldError var27) {
      }
   }
}
