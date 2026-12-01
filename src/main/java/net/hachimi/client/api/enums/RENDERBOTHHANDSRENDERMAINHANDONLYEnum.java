package net.hachimi.client.api.enums;

import net.minecraft.util.Hand;

public enum RENDERBOTHHANDSRENDERMAINHANDONLYEnum {
   RENDER_BOTH_HANDS(true, true),
   RENDER_MAIN_HAND_ONLY(true, false),
   RENDER_OFF_HAND_ONLY(false, true);

   public final boolean flag;
   public final boolean flag1;

   RENDERBOTHHANDSRENDERMAINHANDONLYEnum(boolean var3, boolean var4) {
      this.flag = var3;
      this.flag1 = var4;
   }

   public static RENDERBOTHHANDSRENDERMAINHANDONLYEnum method218(Hand var0) {
      Hand var2 = Hand.MAIN_HAND;
      RENDERBOTHHANDSRENDERMAINHANDONLYEnum var3;
      if (var0 == var2) {
         var3 = RENDER_MAIN_HAND_ONLY;
      } else {
         var3 = RENDER_OFF_HAND_ONLY;
      }

      return var3;
   }
}
