package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class Helper130 extends Helper127 {
   public static final Helper130 HELPER130;

   @Override
   public Direction method2083(BlockPos var1, PlayerEntity var2, ClientWorld var3) {
      double var21 = var2.getX();
      double var80 = var2.getEyeY();
      double var93 = var2.getZ();
      BlockPos var10 = BlockPos.ofFloored(var21, var80, var93);
      BlockPos var82 = var10;
      if (this.method2090(var1, var82)) {
         return Direction.DOWN;
      }

      VoxelShape var28 = var3.getBlockState(var1).getOutlineShape(var3, var1);
      VoxelShape var74 = VoxelShapes.fullCube();
      boolean var70;
      if (var28 == var74) {
         var70 = true;
      } else {
         var70 = false;
      }

      boolean var11 = var70;
      BlockPos var84 = var10;
      boolean var7 = var11;
      List<Direction> var12 = this.method2091(var1, var84, var7);
      if (Helper144.flag7) {
         Direction var98 = null;
         double var99 = 1.7976931348623157E308;

         for (Direction var16 : var12) {
            Vec3d var17 = var2.getEyePos();
            Vec3d var57 = var1.toCenterPos();
            Direction var77 = var16;
            Vec3d var18 = var57.offset(var77, 0.5);
            Vec3d var59 = var17;
            Vec3d var78 = var18;
            double var19 = var59.distanceTo(var78);
            double var62 = var19;
            double var88 = var99;
            if (var62 < var88) {
               List var92 = var12;
               Direction var96 = var16;
               boolean var97 = var11;
               if (!this.method2093(var1, var3, var92, var96, var97)) {
                  var99 = var19;
                  var98 = var16;
               }
            }
         }

         return var98;
      } else {
         for (Direction var14 : var12) {
            List var91 = var12;
            Direction var95 = var14;
            boolean var9 = var11;
            if (!this.method2093(var1, var3, var91, var95, var9)) {
               return var14;
            }
         }

         return null;
      }
   }

   @Override
   public boolean method2084(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4) {
      double var14 = var4.getX();
      double var38 = var4.getEyeY();
      double var45 = var4.getZ();
      BlockPos var11 = BlockPos.ofFloored(var14, var38, var45);
      BlockPos var40 = var11;
      if (this.method2090(var1, var40)) {
         return true;
      }

      VoxelShape var22 = var3.getBlockState(var1).getOutlineShape(var3, var1);
      VoxelShape var34 = VoxelShapes.fullCube();
      boolean var31;
      if (var22 == var34) {
         var31 = true;
      } else {
         var31 = false;
      }

      boolean var12 = var31;
      BlockPos var42 = var11;
      boolean var8 = var12;
      List var13 = this.method2091(var1, var42, var8);
      if (!var13.contains(var2)) {
         return false;
      }

      List var44 = var13;
      boolean var10 = var12;
      boolean var30;
      if (!this.method2093(var1, var3, var44, var2, var10)) {
         var30 = true;
      } else {
         var30 = false;
      }

      return var30;
   }

   @Override
   public boolean method2085(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4, BlockPos var5, BlockState var6) {
      double var19 = var4.getX();
      double var47 = var4.getEyeY();
      double var54 = var4.getZ();
      BlockPos var15 = BlockPos.ofFloored(var19, var47, var54);
      BlockPos var49 = var15;
      if (this.method2090(var1, var49)) {
         return true;
      }

      BlockState var37;
      if (var5.equals(var1)) {
         var37 = var6;
      } else {
         var37 = var3.getBlockState(var1);
      }

      VoxelShape var28 = var37.getOutlineShape(var3, var1);
      VoxelShape var43 = VoxelShapes.fullCube();
      boolean var39;
      if (var28 == var43) {
         var39 = true;
      } else {
         var39 = false;
      }

      boolean var17 = var39;
      BlockPos var51 = var15;
      boolean var10 = var17;
      List var18 = this.method2091(var1, var51, var10);
      if (!var18.contains(var2)) {
         return false;
      }

      List var53 = var18;
      boolean var12 = var17;
      boolean var35;
      if (!this.method2094(var1, var3, var53, var2, var12, var5, var6)) {
         var35 = true;
      } else {
         var35 = false;
      }

      return var35;
   }

   private boolean method2090(BlockPos var1, BlockPos var2) {
      int var5 = var2.getX();
      int var11 = var1.getX();
      boolean var10;
      if (var5 == var11) {
         int var7 = var2.getY();
         int var13 = var1.getY();
         if (var7 == var13) {
            int var9 = var2.getZ();
            int var15 = var1.getZ();
            if (var9 == var15) {
               var10 = true;
               return var10;
            }
         }

         var10 = false;
      } else {
         var10 = false;
      }

      return var10;
   }

   private List<Direction> method2091(BlockPos var1, BlockPos var2, boolean var3) {
      int var10 = var2.getX();
      int var12 = var1.getX();
      int var11 = var10 - var12;
      int var14 = var2.getY();
      int var16 = var1.getY();
      int var15 = var14 - var16;
      int var18 = var2.getZ();
      int var20 = var1.getZ();
      int var19 = var18 - var20;
      return this.method2092(var11, var15, var19, var3);
   }

   private List<Direction> method2092(int var1, int var2, int var3, boolean var4) {
      ArrayList var5 = new ArrayList(6);
      ArrayList var7 = var5;
      if (!var4) {
         if (var1 == 0) {
            ArrayList var10 = var7;
            Direction var33 = Direction.EAST;
            boolean var11 = var10.add(var33);
            ArrayList var12 = var7;
            Direction var34 = Direction.WEST;
            boolean var13 = var12.add(var34);
         }

         if (var3 == 0) {
            ArrayList var15 = var7;
            Direction var35 = Direction.SOUTH;
            boolean var16 = var15.add(var35);
            ArrayList var17 = var7;
            Direction var36 = Direction.NORTH;
            boolean var18 = var17.add(var36);
         }
      }

      if (var2 == 0) {
         ArrayList var20 = var7;
         Direction var37 = Direction.UP;
         boolean var21 = var20.add(var37);
         ArrayList var22 = var7;
         Direction var38 = Direction.DOWN;
         boolean var23 = var22.add(var38);
      } else {
         ArrayList var31 = var7;
         Direction var44;
         if (var2 > 0) {
            var44 = Direction.UP;
         } else {
            var44 = Direction.DOWN;
         }

         boolean var32 = var31.add(var44);
      }

      if (var1 != 0) {
         ArrayList var25 = var7;
         Direction var40;
         if (var1 > 0) {
            var40 = Direction.EAST;
         } else {
            var40 = Direction.WEST;
         }

         boolean var26 = var25.add(var40);
      }

      if (var3 != 0) {
         ArrayList var28 = var7;
         Direction var43;
         if (var3 > 0) {
            var43 = Direction.SOUTH;
         } else {
            var43 = Direction.NORTH;
         }

         boolean var29 = var28.add(var43);
      }

      return var7;
   }

   private boolean method2093(BlockPos var1, ClientWorld var2, List<Direction> var3, Direction var4, boolean var5) {
      if (!var5) {
         for (Direction var45 : var3) {
            BlockPos var11 = var1.offset(var45);
            BlockPos var46 = var11;
            BlockState var12 = var2.getBlockState(var46);
            BlockState var34 = var12;
            BlockPos var51 = var11;
            VoxelShape var35 = var34.getOutlineShape(var2, var51);
            VoxelShape var48 = VoxelShapes.fullCube();
            if (var35 != var48) {
               return false;
            }

            BlockState var36 = var12;
            BlockPos var52 = var11;
            if (var36.getCollisionShape(var2, var52).isEmpty()) {
               return false;
            }
         }

         return true;
      } else {
         BlockPos var9 = var1.offset(var4);
         BlockPos var41 = var9;
         BlockState var10 = var2.getBlockState(var41);
         BlockState var17 = var10;
         BlockPos var8 = var9;
         VoxelShape var18 = var17.getOutlineShape(var2, var8);
         VoxelShape var43 = VoxelShapes.fullCube();
         if (var18 == var43) {
            BlockState var19 = var10;
            BlockPos var50 = var9;
            if (!var19.getCollisionShape(var2, var50).isEmpty()) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean method2094(BlockPos var1, ClientWorld var2, List<Direction> var3, Direction var4, boolean var5, BlockPos var6, BlockState var7) {
      if (var5) {
         BlockPos var11 = var1.offset(var4);
         BlockPos var47 = var11;
         BlockState var46;
         if (var6.equals(var47)) {
            var46 = var7;
         } else {
            BlockPos var48 = var11;
            var46 = var2.getBlockState(var48);
         }

         BlockState var12 = var46;
         BlockState var20 = var12;
         BlockPos var10 = var11;
         VoxelShape var21 = var20.getOutlineShape(var2, var10);
         VoxelShape var50 = VoxelShapes.fullCube();
         boolean var25;
         if (var21 == var50) {
            BlockState var22 = var12;
            BlockPos var58 = var11;
            if (!var22.getCollisionShape(var2, var58).isEmpty()) {
               var25 = true;
            } else {
               var25 = false;
            }
         } else {
            var25 = false;
         }

         return var25;
      } else {
         for (Direction var52 : var3) {
            BlockPos var13 = var1.offset(var52);
            BlockPos var53 = var13;
            BlockState var38;
            if (var6.equals(var53)) {
               var38 = var7;
            } else {
               BlockPos var57 = var13;
               var38 = var2.getBlockState(var57);
            }

            BlockState var14 = var38;
            BlockState var39 = var14;
            BlockPos var59 = var13;
            VoxelShape var40 = var39.getOutlineShape(var2, var59);
            VoxelShape var55 = VoxelShapes.fullCube();
            if (var40 != var55) {
               return false;
            }

            BlockState var41 = var14;
            BlockPos var60 = var13;
            if (var41.getCollisionShape(var2, var60).isEmpty()) {
               return false;
            }
         }

         return true;
      }
   }

   static {
      Helper130 var0 = new Helper130();
      HELPER130 = var0;
   }
}
