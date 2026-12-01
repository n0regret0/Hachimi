package net.hachimi.client.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class Helper95 {
   public static Vec3d method1906(BlockPos var0, Direction var1) {
      Vec3d var9 = var0.toCenterPos();
      int[] var11 = Helper96.ARRAY;
      int var21 = var1.ordinal();

      return switch (var11[var21]) {
         case 1 -> var9.add(0.0, 0.5, 0.0);
         case 2 -> var9.add(0.0, -0.5, 0.0);
         case 3 -> var9.add(0.0, 0.0, -0.5);
         case 4 -> var9.add(0.0, 0.0, 0.5);
         case 5 -> var9.add(-0.5, 0.0, 0.0);
         case 6 -> var9.add(0.5, 0.0, 0.0);
         default -> {
            Object var4 = null;
            Object var42 = null;
            MatchException var19 = new MatchException((String)var4, (Throwable)var42);
            throw var19;
         }
      };
   }
}
