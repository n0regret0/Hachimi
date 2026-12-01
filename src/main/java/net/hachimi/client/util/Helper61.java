package net.hachimi.client.util;

import java.util.ArrayList;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.WallSignBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Helper61 implements Interface30 {
   private static boolean method438(BlockPos var0) {
      ClientWorld var7 = MINECRAFTCLIENT.world;
      int var25 = var0.getX();
      int var26 = var0.getY();
      int var27 = var0.getZ();
      BlockPos var2 = new BlockPos(var25, var26, var27);
      Block var6 = var7.getBlockState(var2).getBlock();
      Block var10 = var6;
      Block var20 = Blocks.AIR;
      if (var10 != var20 && !(var6 instanceof PlantBlock)) {
         Block var13 = var6;
         Block var21 = Blocks.VINE;
         if (var13 != var21) {
            Block var14 = var6;
            Block var22 = Blocks.LADDER;
            if (var14 != var22) {
               Block var15 = var6;
               Block var23 = Blocks.WATER;
               if (var15 != var23) {
                  Block var16 = var6;
                  Block var24 = Blocks.WATER_CAULDRON;
                  if (var16 != var24) {
                     boolean var19;
                     if (var6 instanceof WallSignBlock) {
                        var19 = true;
                     } else {
                        var19 = false;
                     }

                     return var19;
                  }
               }
            }
         }
      }

      return true;
   }

   public static ArrayList<Vec3d> method1446(LivingEntity var0, LivingEntity var1) {
      double var11 = var0.getX();
      double var15 = var0.getY();
      double var19 = var0.getZ();
      Vec3d var2 = new Vec3d(var11, var15, var19);
      double var13 = var1.getX();
      double var17 = var1.getY();
      double var21 = var1.getZ();
      Vec3d var10 = new Vec3d(var13, var17, var21);
      return method1447(var2, var10);
   }

   public static ArrayList<Vec3d> method1447(Vec3d var0, Vec3d var1) {
      if (!method438(BlockPos.ofFloored(var0))) {
         var0 = var0.add(0.0, 1.0, 0.0);
      }

      Vec3d var5 = var0;
      Helper147 var42 = new Helper147(var5, var1);
      Helper147 var14 = var42;
      var14.execute51();
      int var15 = 0;
      Vec3d var16 = null;
      Vec3d var17 = null;
      ArrayList var47 = new ArrayList();
      ArrayList var18 = var47;
      ArrayList<Vec3d> var19 = var14.getArrayList2132();

      for (Vec3d var21 : var19) {
         label68: {
            label67: {
               if (var15 != 0) {
                  int var59 = var15;
                  int var133 = var19.size() - 1;
                  if (var59 != var133) {
                     boolean var22 = true;
                     Vec3d var61 = var21;
                     Vec3d var134 = var17;
                     if (var61.squaredDistanceTo(var134) > 25.0) {
                        var22 = false;
                     } else {
                        double var66 = var17.getX();
                        double var146 = var21.getX();
                        double var23 = Math.min(var66, var146);
                        double var71 = var17.getY();
                        double var149 = var21.getY();
                        double var25 = Math.min(var71, var149);
                        double var76 = var17.getZ();
                        double var152 = var21.getZ();
                        double var27 = Math.min(var76, var152);
                        double var81 = var17.getX();
                        double var155 = var21.getX();
                        double var29 = Math.max(var81, var155);
                        double var86 = var17.getY();
                        double var158 = var21.getY();
                        double var31 = Math.max(var86, var158);
                        double var91 = var17.getZ();
                        double var161 = var21.getZ();
                        double var33 = Math.max(var91, var161);
                        int var35 = (int)var23;

                        label57:
                        while (true) {
                           double var99 = var35;
                           double var163 = var29;
                           if (!(var99 <= var163)) {
                              break;
                           }

                           int var36 = (int)var25;

                           while (true) {
                              double var106 = var36;
                              double var165 = var31;
                              if (!(var106 <= var165)) {
                                 var35++;
                                 break;
                              }

                              int var37 = (int)var27;

                              while (true) {
                                 double var113 = var37;
                                 double var167 = var33;
                                 if (!(var113 <= var167)) {
                                    var36++;
                                    break;
                                 }

                                 int var116 = var35;
                                 int var135 = var36;
                                 int var169 = var37;
                                 if (!Helper147.method2193(var116, var135, var169)) {
                                    var22 = false;
                                    break label57;
                                 }

                                 var37++;
                              }
                           }
                        }
                     }

                     if (!var22) {
                        ArrayList var120 = var18;
                        Vec3d var137 = var16.add(0.5, 0.0, 0.5);
                        boolean var121 = var120.add(var137);
                        var17 = var16;
                     }
                     break label68;
                  }

                  Vec3d var125 = var16;
                  if (var125 == null) {
                     break label67;
                  }
               } else {
                  Vec3d var170 = var16;
                  if (var170 == null) {
                     break label67;
                  }
               }

               ArrayList var126 = var18;
               Vec3d var139 = var16.add(0.5, 0.0, 0.5);
               boolean var127 = var126.add(var139);
            }

            ArrayList var128 = var18;
            Vec3d var141 = var21.add(0.5, 0.0, 0.5);
            boolean var129 = var128.add(var141);
            var17 = var21;
         }

         var16 = var21;
         var15++;
      }

      return var18;
   }
}
