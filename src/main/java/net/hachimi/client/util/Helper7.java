package net.hachimi.client.util;

import net.minecraft.util.math.Direction;

public class Helper7 {
   public static final byte FIELD = 2;
   public static final byte FIELD1 = 4;
   public static final byte FIELD2 = 8;
   public static final byte FIELD3 = 16;
   public static final byte FIELD4 = 32;
   public static final byte FIELD5 = 64;

   private Helper7() {
   }

   public static byte method123(Direction var0) {
      int[] var1 = Helper8.ARRAY;
      int var8 = var0.ordinal();

      return switch (var1[var8]) {
         case 1 -> 2;
         case 2 -> 4;
         case 3 -> 8;
         case 4 -> 16;
         case 5 -> 32;
         case 6 -> 64;
         default -> {
            Object var3 = null;
            Object var4 = null;
            MatchException var7 = new MatchException((String)var3, (Throwable)var4);
            throw var7;
         }
      };
   }

   public static boolean method124(int var0, byte var1) {
      boolean var5;
      if ((var0 & var1) == var1) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public static boolean method125(int var0, byte var1) {
      boolean var5;
      if (!method124(var0, var1)) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }
}
