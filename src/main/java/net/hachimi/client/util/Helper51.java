package net.hachimi.client.util;

import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;

// $VF: synthetic class
public class Helper51 {
   public static final int[] ARRAY;
   public static final int[] ARRAY1 = new int[NormalPacketEnum6.values().length];

   static {
      try {
         int[] var6 = ARRAY1;
         int var23 = NormalPacketEnum6.Normal.ordinal();
         var6[var23] = 1;
      } catch (NoSuchFieldError var54) {
      }

      try {
         int[] var7 = ARRAY1;
         int var25 = NormalPacketEnum6.Packet.ordinal();
         var7[var25] = 2;
      } catch (NoSuchFieldError var53) {
      }

      try {
         int[] var8 = ARRAY1;
         int var27 = NormalPacketEnum6.Render.ordinal();
         var8[var27] = 3;
      } catch (NoSuchFieldError var52) {
      }

      try {
         int[] var10 = ARRAY1;
         int var29 = NormalPacketEnum6.None.ordinal();
         var10[var29] = 4;
      } catch (NoSuchFieldError var51) {
      }

      ARRAY = new int[Operation.values().length];

      try {
         int[] var15 = ARRAY;
         int var31 = Operation.ADD_VALUE.ordinal();
         var15[var31] = 1;
      } catch (NoSuchFieldError var50) {
      }

      try {
         int[] var17 = ARRAY;
         int var33 = Operation.ADD_MULTIPLIED_BASE.ordinal();
         var17[var33] = 2;
      } catch (NoSuchFieldError var49) {
      }

      try {
         int[] var18 = ARRAY;
         int var35 = Operation.ADD_MULTIPLIED_TOTAL.ordinal();
         var18[var35] = 3;
      } catch (NoSuchFieldError var48) {
      }
   }
}
