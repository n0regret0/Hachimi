package net.hachimi.client.util;

import net.minecraft.entity.EquipmentSlot;

// $VF: synthetic class
public class Helper63 {
   public static final int[] ARRAY = new int[EquipmentSlot.values().length];

   static {
      try {
         int[] var6 = ARRAY;
         int var14 = EquipmentSlot.HEAD.ordinal();
         var6[var14] = 1;
      } catch (NoSuchFieldError var30) {
      }

      try {
         int[] var7 = ARRAY;
         int var16 = EquipmentSlot.CHEST.ordinal();
         var7[var16] = 2;
      } catch (NoSuchFieldError var29) {
      }

      try {
         int[] var9 = ARRAY;
         int var18 = EquipmentSlot.LEGS.ordinal();
         var9[var18] = 3;
      } catch (NoSuchFieldError var28) {
      }

      try {
         int[] var10 = ARRAY;
         int var20 = EquipmentSlot.FEET.ordinal();
         var10[var20] = 4;
      } catch (NoSuchFieldError var27) {
      }
   }
}
