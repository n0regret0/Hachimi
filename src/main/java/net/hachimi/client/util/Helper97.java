package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;

public class Helper97 {
   public static Box method1907(List<BlockPos> var0) {
      int var9 = 2147483647;
      int var10 = 2147483647;
      int var11 = 2147483647;
      int var12 = -2147483648;
      int var13 = -2147483648;
      int var14 = -2147483648;

      for (BlockPos var16 : var0) {
         int var30 = var16.getX();
         int var2 = var9;
         if (var30 < var2) {
            var9 = var16.getX();
         }

         int var34 = var16.getY();
         int var54 = var10;
         if (var34 < var54) {
            var10 = var16.getY();
         }

         int var38 = var16.getZ();
         int var55 = var11;
         if (var38 < var55) {
            var11 = var16.getZ();
         }

         int var42 = var16.getX();
         int var56 = var12;
         if (var42 > var56) {
            var12 = var16.getX();
         }

         int var46 = var16.getY();
         int var57 = var13;
         if (var46 > var57) {
            var13 = var16.getY();
         }

         int var50 = var16.getZ();
         int var58 = var14;
         if (var50 > var58) {
            var14 = var16.getZ();
         }
      }

      double var59 = var9;
      double var61 = var10;
      double var63 = var11;
      double var65 = var12;
      double var67 = var13;
      double var69 = var14;
      return new Box(var59, var61, var63, var65, var67, var69);
   }

   public static BlockPos method1908(double var0, double var2, double var4) {
      int var11 = MathHelper.floor(var0);
      int var12 = (int)Math.round(var2);
      int var13 = MathHelper.floor(var4);
      int var8 = var11;
      int var9 = var12;
      int var10 = var13;
      return new BlockPos(var8, var9, var10);
   }

   public static boolean method1909(Box var0, BlockPos var1) {
      return method1910(var0, var1).stream().anyMatch(Helper125::method603);
   }

   public static List<BlockPos> method1910(Box var0, BlockPos var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var7 = var2;
      int var8 = (int)Math.floor(var0.minX);

      while (true) {
         double var17 = var8;
         double var36 = Math.ceil(var0.maxX);
         if (!(var17 < var36)) {
            return var7;
         }

         int var9 = (int)Math.floor(var0.minZ);

         while (true) {
            double var27 = var9;
            double var41 = Math.ceil(var0.maxZ);
            if (!(var27 < var41)) {
               var8++;
               break;
            }

            ArrayList var30 = var7;
            int var4 = var8;
            int var43 = var1.getY();
            int var6 = var9;
            BlockPos var33 = new BlockPos(var4, var43, var6);
            boolean var31 = var30.add(var33);
            var9++;
         }
      }
   }

   public static List<BlockPos> method1911(Box var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var6 = var1;
      int var7 = (int)Math.floor(var0.minX);

      while (true) {
         double var17 = var7;
         double var46 = Math.ceil(var0.maxX);
         if (!(var17 < var46)) {
            return var6;
         }

         int var8 = (int)Math.floor(var0.minY);

         while (true) {
            double var28 = var8;
            double var51 = Math.ceil(var0.maxY);
            if (!(var28 < var51)) {
               var7++;
               break;
            }

            int var9 = (int)Math.floor(var0.minZ);

            while (true) {
               double var38 = var9;
               double var56 = Math.ceil(var0.maxZ);
               if (!(var38 < var56)) {
                  var8++;
                  break;
               }

               ArrayList var41 = var6;
               int var3 = var7;
               int var4 = var8;
               int var5 = var9;
               BlockPos var43 = new BlockPos(var3, var4, var5);
               boolean var42 = var41.add(var43);
               var9++;
            }
         }
      }
   }
}
