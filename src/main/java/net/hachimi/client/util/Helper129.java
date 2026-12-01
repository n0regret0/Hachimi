package net.hachimi.client.util;

import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public class Helper129 extends Helper127 {
   public static final Helper129 HELPER129;
   private static final double DOUBLEVAL = 0.4;
   private static final double DOUBLEVAL1 = 1.62;
   private static final double DOUBLEVAL2 = 2.0E-4;

   private static boolean method2086(Box var0, Box var1) {
      double var7 = var1.maxX - 1.0E-7;
      double var42 = var0.minX;
      if (var7 > var42) {
         double var13 = var1.minX + 1.0E-7;
         double var47 = var0.maxX;
         if (var13 < var47) {
            double var19 = var1.maxY - 1.0E-7;
            double var52 = var0.minY;
            if (var19 > var52) {
               double var25 = var1.minY + 1.0E-7;
               double var57 = var0.maxY;
               if (var25 < var57) {
                  double var31 = var1.maxZ - 1.0E-7;
                  double var62 = var0.minZ;
                  if (var31 > var62) {
                     double var37 = var1.minZ + 1.0E-7;
                     double var67 = var0.maxZ;
                     if (var37 < var67) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   @Override
   public Direction method2083(BlockPos var1, PlayerEntity var2, ClientWorld var3) {
      if (Helper144.flag7) {
         Direction var10 = null;
         double var11 = 1.7976931348623157E308;
         Direction[] var14 = Direction.values();
         int var15 = var14.length;
         int var16 = 0;

         while (true) {
            int var29 = var16;
            int var5 = var15;
            if (var29 >= var5) {
               return var10;
            }

            Direction[] var30 = var14;
            int var60 = var16;
            Direction var17 = var30[var60];
            Vec3d var18 = var2.getEyePos();
            Vec3d var35 = var1.toCenterPos();
            Direction var61 = var17;
            Vec3d var19 = var35.offset(var61, 0.5);
            Vec3d var37 = var18;
            Vec3d var62 = var19;
            double var20 = var37.distanceTo(var62);
            double var40 = var20;
            double var67 = var11;
            if (var40 < var67) {
               Direction var69 = var17;
               if (this.method2084(var1, var69, var3, var2)) {
                  var11 = var20;
                  var10 = var17;
               }
            }

            var16++;
         }
      } else {
         Direction[] var73 = Direction.values();
         int var74 = var73.length;
         int var13 = 0;

         while (true) {
            int var53 = var13;
            int var64 = var74;
            if (var53 >= var64) {
               return null;
            }

            Direction[] var55 = var73;
            int var65 = var13;
            Direction var75 = var55[var65];
            Direction var70 = var75;
            if (this.method2084(var1, var70, var3, var2)) {
               return var75;
            }

            var13++;
         }
      }
   }

   @Override
   public boolean method2084(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4) {
      Box var9 = this.method2087(var1, var3);
      Box var10 = this.method2089(var4);
      Box var14 = var10;
      Box var46 = var9;
      if (method2086(var14, var46)) {
         return true;
      }

      int[] var16 = Helper128.ARRAY1;
      int var48 = var2.ordinal();

      return switch (var16[var48]) {
         case 1 -> {
            double var23 = var10.minZ;
            double var53 = var9.minZ;
            if (!(var23 > var53)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 2 -> {
            double var36 = var10.maxZ;
            double var63 = var9.maxZ;
            if (!(var36 < var63)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 3 -> {
            double var27 = var10.maxX;
            double var56 = var9.maxX;
            if (!(var27 < var56)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 4 -> {
            double var19 = var10.minX;
            double var50 = var9.minX;
            if (!(var19 > var50)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 5 -> {
            double var40 = var10.maxY;
            double var66 = var9.maxY;
            if (!(var40 < var66)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 6 -> {
            double var32 = var10.minY;
            double var60 = var9.minY;
            if (!(var32 > var60)) {
               yield true;
            } else {
               yield false;
            }
         }
         default -> {
            Object var58 = null;
            Object var8 = null;
            MatchException var30 = new MatchException((String)var58, (Throwable)var8);
            throw var30;
         }
      };
   }

   @Override
   public boolean method2085(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4, BlockPos var5, BlockState var6) {
      Box var12 = this.method2088(var1, var3, var5, var6);
      Box var13 = this.method2089(var4);
      Box var17 = var13;
      Box var49 = var12;
      if (method2086(var17, var49)) {
         return true;
      }

      int[] var20 = Helper128.ARRAY1;
      int var51 = var2.ordinal();

      return switch (var20[var51]) {
         case 1 -> {
            double var37 = var13.minZ;
            double var63 = var12.minZ;
            if (!(var37 > var63)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 2 -> {
            double var45 = var13.maxZ;
            double var69 = var12.maxZ;
            if (!(var45 < var69)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 3 -> {
            double var32 = var13.maxX;
            double var60 = var12.maxX;
            if (!(var32 < var60)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 4 -> {
            double var23 = var13.minX;
            double var53 = var12.minX;
            if (!(var23 > var53)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 5 -> {
            double var41 = var13.maxY;
            double var66 = var12.maxY;
            if (!(var41 < var66)) {
               yield true;
            } else {
               yield false;
            }
         }
         case 6 -> {
            double var27 = var13.minY;
            double var56 = var12.minY;
            if (!(var27 > var56)) {
               yield true;
            } else {
               yield false;
            }
         }
         default -> {
            Object var58 = null;
            Object var71 = null;
            MatchException var30 = new MatchException((String)var58, (Throwable)var71);
            throw var30;
         }
      };
   }

   private Box method2087(BlockPos var1, ClientWorld var2) {
      VoxelShape var19 = var2.getBlockState(var1).getCollisionShape(var2, var1);
      double var35 = var1.getX();
      double var44 = var1.getY();
      double var54 = var1.getZ();
      VoxelShape var14 = var19.offset(var35, var44, var54);
      Box var21 = new Box(var1);
      Box var15 = var21;

      for (Box var17 : var14.getBoundingBoxes()) {
         double var39 = var17.minX;
         double var46 = var15.minX;
         double var41 = Math.max(var39, var46);
         double var49 = var17.minY;
         double var56 = var15.minY;
         double var51 = Math.max(var49, var56);
         double var59 = var17.minZ;
         double var63 = var15.minZ;
         double var61 = Math.max(var59, var63);
         double var66 = var17.maxX;
         double var70 = var15.maxX;
         double var68 = Math.min(var66, var70);
         double var73 = var17.maxY;
         double var77 = var15.maxY;
         double var75 = Math.min(var73, var77);
         double var80 = var17.maxZ;
         double var84 = var15.maxZ;
         double var82 = Math.min(var80, var84);
         Box var30 = new Box(var41, var51, var61, var68, var75, var82);
         var15 = var30;
      }

      return var15;
   }

   private Box method2088(BlockPos var1, ClientWorld var2, BlockPos var3, BlockState var4) {
      VoxelShape var107;
      if (var3.equals(var1)) {
         VoxelShape var21 = var4.getCollisionShape(var2, var1);
         double var41 = var1.getX();
         double var57 = var1.getY();
         double var71 = var1.getZ();
         var107 = var21.offset(var41, var57, var71);
      } else {
         VoxelShape var36 = var2.getBlockState(var1).getCollisionShape(var2, var1);
         double var47 = var1.getX();
         double var61 = var1.getY();
         double var75 = var1.getZ();
         var107 = var36.offset(var47, var61, var75);
      }

      Box var23 = new Box(var1);
      Box var16 = var23;

      for (Box var18 : var107.getBoundingBoxes()) {
         double var51 = var18.minX;
         double var63 = var16.minX;
         double var53 = Math.max(var51, var63);
         double var66 = var18.minY;
         double var77 = var16.minY;
         double var68 = Math.max(var66, var77);
         double var80 = var18.minZ;
         double var84 = var16.minZ;
         double var82 = Math.max(var80, var84);
         double var87 = var18.maxX;
         double var91 = var16.maxX;
         double var89 = Math.min(var87, var91);
         double var94 = var18.maxY;
         double var98 = var16.maxY;
         double var96 = Math.min(var94, var98);
         double var101 = var18.maxZ;
         double var105 = var16.maxZ;
         double var103 = Math.min(var101, var105);
         Box var32 = new Box(var53, var68, var82, var89, var96, var103);
         var16 = var32;
      }

      return var16;
   }

   private Box method2089(PlayerEntity var1) {
      double var14 = var1.getX();
      double var18 = var1.getY() + 0.4;
      double var21 = var1.getZ();
      double var23 = var1.getX();
      double var27 = var1.getY() + 1.62;
      double var30 = var1.getZ();
      Box var2 = new Box(var14, var18, var21, var23, var27, var30);
      return var2.expand(2.0E-4);
   }

   static {
      Helper129 var0 = new Helper129();
      HELPER129 = var0;
   }
}
