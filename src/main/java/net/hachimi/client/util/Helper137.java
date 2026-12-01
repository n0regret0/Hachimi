package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.List;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Helper137 implements Interface30 {
   public static final Direction[] ARRAY = Direction.values();
   public static final Direction[] ARRAY1;
   public static final Direction[] ARRAY2;
   public static final Direction[] ARRAY3;

   public static Vec3d method2134(Vec3d var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      double var25 = Math.clamp(var0.x, var1, var7);
      double var30 = Math.clamp(var0.y, var3, var9);
      double var37 = Math.clamp(var0.z, var5, var11);
      return new Vec3d(var25, var30, var37);
   }

   public static Vec3d method1126(Vec3d var0, Box var1) {
      double var10 = var1.minX;
      double var12 = var1.minY;
      double var14 = var1.minZ;
      double var16 = var1.maxX;
      double var18 = var1.maxY;
      double var20 = var1.maxZ;
      return method2134(var0, var10, var12, var14, var16, var18, var20);
   }

   public static Vec3d method1020(Box var0) {
      return method1126(MINECRAFTCLIENT.player.getEyePos(), var0);
   }

   public static Box method2135(List<BlockPos> var0) {
      int var8 = 2147483647;
      int var9 = 2147483647;
      int var10 = 2147483647;
      int var11 = -2147483648;
      int var12 = -2147483648;
      int var13 = -2147483648;

      for (BlockPos var15 : var0) {
         int var30 = var15.getX();
         int var53 = var8;
         if (var30 < var53) {
            var8 = var15.getX();
         }

         int var34 = var15.getY();
         int var54 = var9;
         if (var34 < var54) {
            var9 = var15.getY();
         }

         int var38 = var15.getZ();
         int var55 = var10;
         if (var38 < var55) {
            var10 = var15.getZ();
         }

         int var42 = var15.getX();
         int var56 = var11;
         if (var42 > var56) {
            var11 = var15.getX();
         }

         int var46 = var15.getY();
         int var57 = var12;
         if (var46 > var57) {
            var12 = var15.getY();
         }

         int var50 = var15.getZ();
         int var58 = var13;
         if (var50 > var58) {
            var13 = var15.getZ();
         }
      }

      double var59 = var8;
      double var61 = var9;
      double var63 = var10;
      double var65 = var11;
      double var67 = var12;
      double var69 = var13;
      return new Box(var59, var61, var63, var65, var67, var69);
   }

   public static boolean method2136(Box var0, BlockPos var1) {
      for (BlockPos var5 : method2138(var0, var1)) {
         ClientWorld var14 = MINECRAFTCLIENT.world;
         BlockPos var20 = var5;
         if (method1212(var14.getBlockState(var20).getBlock())) {
            return true;
         }
      }

      return false;
   }

   public static boolean method1212(Block var0) {
      if (var0 instanceof AirBlock) {
         return false;
      }

      float var3 = var0.getHardness();
      boolean var12;
      if (var3 != -1.0F) {
         if (var3 == 100.0F) {
            var12 = true;
         } else {
            var12 = false;
         }
      } else {
         var12 = true;
      }

      return var12;
   }

   public static Direction method2137(BlockPos var0, LivingEntity var1) {
      double var10 = var1.getX();
      double var52 = var0.getX() + 0.5;
      if (Math.abs(var10 - var52) < 2.0) {
         double var18 = var1.getZ();
         double var60 = var0.getZ() + 0.5;
         if (Math.abs(var18 - var60) < 2.0) {
            EntityPose var7 = var1.getPose();
            double var28 = var1.getY();
            EntityPose var4 = var7;
            double var66 = var1.getEyeHeight(var4);
            double var8 = var28 + var66;
            double var32 = var8;
            double var70 = var0.getY();
            if (var32 - var70 > 2.0) {
               return Direction.UP;
            }

            double var40 = var0.getY();
            double var74 = var8;
            if (var40 - var74 > 0.0) {
               return Direction.DOWN;
            }
         }
      }

      return var1.getHorizontalFacing().getOpposite();
   }

   public static List<BlockPos> method2138(Box var0, BlockPos var1) {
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

   public static List<BlockPos> method1202(Box var0) {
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

   public static List<BlockPos> method2079(Box var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var5 = var1;
      int var6 = MathHelper.floor(var0.minX);
      int var7 = MathHelper.floor(var0.minY);
      int var8 = MathHelper.floor(var0.minZ);
      int var9 = MathHelper.floor(var0.maxX);
      int var10 = MathHelper.floor(var0.maxY);
      int var11 = MathHelper.floor(var0.maxZ);
      int var12 = var6;

      while (true) {
         int var40 = var12;
         int var48 = var9;
         if (var40 > var48) {
            return var5;
         }

         int var13 = var7;

         while (true) {
            int var42 = var13;
            int var49 = var10;
            if (var42 > var49) {
               var12++;
               break;
            }

            int var14 = var8;

            while (true) {
               int var44 = var14;
               int var50 = var11;
               if (var44 > var50) {
                  var13++;
                  break;
               }

               ArrayList var45 = var5;
               int var2 = var12;
               int var3 = var13;
               int var4 = var14;
               BlockPos var51 = new BlockPos(var2, var3, var4);
               boolean var46 = var45.add(var51);
               var14++;
            }
         }
      }
   }

   public static List<BlockPos> method2139(Box var0, BlockPos var1) {
      return method2138(var0, var1);
   }

   public static List<BlockPos> method2140(Box var0, Vec3d var1) {
      BlockPos var5 = BlockPos.ofFloored(var1);
      return method2138(var0, var5);
   }

   public static List<BlockPos> method2141(Box var0) {
      return method1202(var0);
   }

   public static List<BlockPos> method2142(Box var0, Vec3d var1) {
      return method1202(var0);
   }

   static {
      Direction[] var4 = new Direction[4];
      Direction var2 = Direction.NORTH;
      var4[0] = var2;
      Direction var22 = Direction.WEST;
      var4[1] = var22;
      Direction var23 = Direction.EAST;
      var4[2] = var23;
      Direction var24 = Direction.SOUTH;
      var4[3] = var24;
      ARRAY1 = var4;
      Direction[] var6 = new Direction[5];
      Direction var25 = Direction.NORTH;
      var6[0] = var25;
      Direction var26 = Direction.WEST;
      var6[1] = var26;
      Direction var27 = Direction.EAST;
      var6[2] = var27;
      Direction var28 = Direction.SOUTH;
      var6[3] = var28;
      Direction var29 = Direction.DOWN;
      var6[4] = var29;
      ARRAY2 = var6;
      Direction[] var8 = new Direction[5];
      Direction var30 = Direction.NORTH;
      var8[0] = var30;
      Direction var31 = Direction.WEST;
      var8[1] = var31;
      Direction var32 = Direction.EAST;
      var8[2] = var32;
      Direction var33 = Direction.SOUTH;
      var8[3] = var33;
      Direction var34 = Direction.UP;
      var8[4] = var34;
      ARRAY3 = var8;
   }
}
