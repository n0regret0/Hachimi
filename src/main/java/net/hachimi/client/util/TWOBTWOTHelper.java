package net.hachimi.client.util;

import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;

public class TWOBTWOTHelper {
   public static String method2062(Enum<?> var0) {
      String var5 = var0.toString();
      String var16 = var5;
      String var60 = var0.name();
      if (!var16.equals(var60)) {
         return var5;
      }

      String var6 = var0.name();
      if (var6.equalsIgnoreCase("TWO_B_TWO_T")) {
         return "2b2t";
      }

      if (var6.equalsIgnoreCase("GRIM_V3")) {
         return "GrimV3";
      }

      if (!var6.contains("_")) {
         char var98 = var6.charAt(0);
         String var51 = var6;
         String var83 = String.valueOf(var98);
         String var99 = var51.split(var83, 2)[1];
         String var56 = String.valueOf(var98).toUpperCase();
         String var86 = var99.toLowerCase();
         return var56 + var86;
      }

      String[] var7 = var6.split("_");
      StringBuilder var31 = new StringBuilder();
      StringBuilder var8 = var31;
      String[] var9 = var7;
      int var10 = var9.length;
      int var11 = 0;

      while (true) {
         int var36 = var11;
         int var70 = var10;
         if (var36 >= var70) {
            return var8.toString();
         }

         String[] var39 = var9;
         int var71 = var11;
         String var12 = var39[var71];
         char var13 = var12.charAt(0);
         String var43 = var12;
         String var74 = String.valueOf(var13);
         String var14 = var43.split(var74, 2)[1];
         StringBuilder var46 = var8;
         String var78 = String.valueOf(var13).toUpperCase();
         StringBuilder var47 = var46.append(var78);
         String var80 = var14.toLowerCase();
         StringBuilder var48 = var47.append(var80);
         var11++;
      }
   }

   public static String method2063(Direction var0) {
      int[] var1 = Helper123.ARRAY;
      int var14 = var0.ordinal();

      return switch (var1[var14]) {
         case 1 -> "Up";
         case 2 -> "Down";
         case 3 -> "North";
         case 4 -> "South";
         case 5 -> "East";
         case 6 -> "West";
         default -> {
            Object var25 = null;
            Object var4 = null;
            MatchException var11 = new MatchException((String)var25, (Throwable)var4);
            throw var11;
         }
      };
   }

   public static String method2064(Axis var0) {
      int[] var1 = Helper123.ARRAY1;
      int var11 = var0.ordinal();

      return switch (var1[var11]) {
         case 1 -> "X";
         case 2 -> "Y";
         case 3 -> "Z";
         default -> {
            Object var17 = null;
            Object var4 = null;
            MatchException var10 = new MatchException((String)var17, (Throwable)var4);
            throw var10;
         }
      };
   }
}
