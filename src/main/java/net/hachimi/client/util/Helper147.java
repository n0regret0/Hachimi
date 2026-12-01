package net.hachimi.client.util;

import java.util.ArrayList;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CactusBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.PaneBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.PistonExtensionBlock;
import net.minecraft.block.PistonHeadBlock;
import net.minecraft.block.SkullBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Helper147 implements Interface30 {
   private static final Vec3d[] ARRAY;
   private final Vec3d vec3d;
   private final Vec3d vec3d1;
   private final ArrayList<Helper148> arrayList;
   private final ArrayList<Helper148> arrayList2;
   private ArrayList<Vec3d> arrayList3;

   public Helper147(Vec3d var1, Vec3d var2) {
      ArrayList var4 = new ArrayList();
      this.arrayList = var4;
      Vec3d var11 = this.method1019(var1);
      this.vec3d = var11;
      ArrayList var12 = new ArrayList();
      this.arrayList2 = var12;
      Vec3d var14 = this.method1019(var2);
      this.vec3d1 = var14;
      ArrayList var15 = new ArrayList();
      this.arrayList3 = var15;
   }

   public static boolean method1017(Vec3d var0) {
      int var6 = (int)var0.getX();
      int var10 = (int)var0.getY();
      int var13 = (int)var0.getZ();
      return method2193(var6, var10, var13);
   }

   public static boolean method2193(int var0, int var1, int var2) {
      BlockPos var3 = new BlockPos(var0, var1, var2);
      BlockPos var7 = var3;
      int var22 = var1 + 1;
      BlockPos var10 = new BlockPos(var0, var22, var2);
      BlockPos var8 = var10;
      int var24 = var1 - 1;
      BlockPos var11 = new BlockPos(var0, var24, var2);
      BlockPos var9 = var11;
      boolean var18;
      if (method438(var7) || method438(var8)) {
         var18 = false;
      } else if (method603(var9)) {
         var18 = true;
      } else {
         var18 = false;
      }

      return var18;
   }

   private static boolean method438(BlockPos var0) {
      BlockState var4 = MINECRAFTCLIENT.world.getBlockState(var0);
      Block var5 = var4.getBlock();
      BlockState var10 = var4;
      ClientWorld var42 = MINECRAFTCLIENT.world;
      boolean var40;
      if (var10.isFullCube(var42, var0)
         || var5 instanceof SlabBlock
         || var5 instanceof StairsBlock
         || var5 instanceof CactusBlock
         || var5 instanceof ChestBlock
         || var5 instanceof EnderChestBlock
         || var5 instanceof SkullBlock
         || var5 instanceof PaneBlock
         || var5 instanceof FenceBlock
         || var5 instanceof WallBlock
         || var5 instanceof StainedGlassBlock
         || var5 instanceof PistonBlock
         || var5 instanceof PistonExtensionBlock
         || var5 instanceof PistonHeadBlock) {
         var40 = true;
      } else if (var5 instanceof TrapdoorBlock) {
         var40 = true;
      } else {
         var40 = false;
      }

      return var40;
   }

   private static boolean method603(BlockPos var0) {
      Block var3 = MINECRAFTCLIENT.world.getBlockState(var0).getBlock();
      boolean var11;
      if (!(var3 instanceof FenceBlock)) {
         if (!(var3 instanceof WallBlock)) {
            var11 = true;
         } else {
            var11 = false;
         }
      } else {
         var11 = false;
      }

      return var11;
   }

   public ArrayList<Vec3d> getArrayList2132() {
      return this.arrayList3;
   }

   public void execute51() {
      this.execute52();
   }

   public void execute52() {
      this.arrayList3.clear();
      this.arrayList2.clear();
      ArrayList var24 = new ArrayList();
      ArrayList var11 = var24;
      ArrayList var25 = var11;
      Vec3d var84 = this.vec3d;
      boolean var26 = var25.add(var84);
      ArrayList var28 = this.arrayList2;
      Vec3d var121 = this.vec3d;
      Object var3 = null;
      ArrayList var4 = var11;
      Vec3d var126 = this.vec3d;
      Vec3d var133 = this.vec3d1;
      double var127 = var126.squaredDistanceTo(var133);
      Helper148 var85 = new Helper148(var121, (Helper148)var3, var4, var127, 0.0, 0.0);
      boolean var29 = var28.add(var85);
      int var12 = 0;

      label64:
      while (true) {
         if (var12 < 1000) {
            ArrayList var33 = this.arrayList2;
            CompareHelper var87 = new CompareHelper();
            var33.sort(var87);
            int var13 = 0;
            if (!this.arrayList2.isEmpty()) {
               ArrayList<Helper148> var112 = this.arrayList2;

               for (Helper148 var15 : new ArrayList<>(var112)) {
                  if (++var13 > 4) {
                     var12++;
                     continue label64;
                  }

                  ArrayList var47 = this.arrayList2;
                  Helper148 var89 = var15;
                  boolean var48 = var47.remove(var89);
                  ArrayList var50 = this.arrayList;
                  Helper148 var90 = var15;
                  boolean var51 = var50.add(var90);
                  Vec3d[] var16 = ARRAY;
                  int var17 = var16.length;
                  int var18 = 0;

                  while (true) {
                     int var56 = var18;
                     int var91 = var17;
                     if (var56 >= var91) {
                        Vec3d var94 = var15.getVec3d2196().add(0.0, 1.0, 0.0);
                        Vec3d var134 = this.method1019(var94);
                        Vec3d var135;
                        if (method1017(var134)) {
                           Helper148 var95 = var15;
                           Vec3d var115 = var134;
                           if (this.method2195(var95, var115)) {
                              return;
                           }

                           Helper147 var63 = this;
                           Helper148 var96 = var15;
                           Vec3d var97 = var96.getVec3d2196();
                           double var116 = 0.0;
                           double var124 = -1.0;
                           double var131 = 0.0;
                           Vec3d var98 = var97.add(var116, var124, var131);
                           Vec3d var64 = var63.method1019(var98);
                           var135 = var64;
                           Vec3d var65 = var135;
                           boolean var66 = method1017(var65);
                           if (!var66) {
                              break;
                           }
                        } else {
                           Helper147 var136 = this;
                           Helper148 var145 = var15;
                           Vec3d var146 = var145.getVec3d2196();
                           double var149 = 0.0;
                           double var150 = -1.0;
                           double var151 = 0.0;
                           Vec3d var147 = var146.add(var149, var150, var151);
                           Vec3d var137 = var136.method1019(var147);
                           var135 = var137;
                           Vec3d var138 = var135;
                           boolean var139 = method1017(var138);
                           if (!var139) {
                              break;
                           }
                        }

                        Helper148 var99 = var15;
                        Vec3d var118 = var135;
                        if (this.method2195(var99, var118)) {
                           return;
                        }
                        break;
                     }

                     Vec3d[] var69 = var16;
                     int var100 = var18;
                     Vec3d var19 = var69[var100];
                     Vec3d var102 = var15.getVec3d2196();
                     Vec3d var119 = var19;
                     Vec3d var103 = var102.add(var119);
                     Vec3d var20 = this.method1019(var103);
                     if (method1017(var20)) {
                        Helper148 var104 = var15;
                        Vec3d var120 = var20;
                        if (this.method2195(var104, var120)) {
                           return;
                        }

                        var18++;
                     } else {
                        var18++;
                     }
                  }
               }

               var12++;
               continue;
            }

            Helper147 var77 = this;
            ArrayList var78 = var77.arrayList;
            CompareHelper var105 = new CompareHelper();
            var78.sort(var105);
            Helper147 var79 = this;
            ArrayList var80 = var79.arrayList;
            boolean var81 = var80.isEmpty();
            if (var81) {
               break;
            }
         } else {
            Helper147 var140 = this;
            ArrayList var141 = var140.arrayList;
            CompareHelper var148 = new CompareHelper();
            var141.sort(var148);
            Helper147 var142 = this;
            ArrayList var143 = var142.arrayList;
            boolean var144 = var143.isEmpty();
            if (var144) {
               break;
            }
         }

         ArrayList var110 = this.arrayList.getFirst().getArrayList2200();
         this.arrayList3 = var110;
         break;
      }
   }

   public Helper148 method2194(Vec3d var1) {
      for (Helper148 var5 : this.arrayList) {
         double var15 = var5.getVec3d2196().getX();
         double var54 = var1.getX();
         if (var15 == var54) {
            double var20 = var5.getVec3d2196().getY();
            double var57 = var1.getY();
            if (var20 == var57) {
               double var25 = var5.getVec3d2196().getZ();
               double var60 = var1.getZ();
               if (var25 == var60) {
                  return var5;
               }
            }
         }
      }

      for (Helper148 var72 : this.arrayList2) {
         double var40 = var72.getVec3d2196().getX();
         double var63 = var1.getX();
         if (var40 == var63) {
            double var45 = var72.getVec3d2196().getY();
            double var66 = var1.getY();
            if (var45 == var66) {
               double var50 = var72.getVec3d2196().getZ();
               double var69 = var1.getZ();
               if (var50 == var69) {
                  return var72;
               }
            }
         }
      }

      return null;
   }

   public boolean method2195(Helper148 var1, Vec3d var2) {
      Helper148 var16 = this.method2194(var2);
      double var67;
      if (var1 != null) {
         var67 = var1.method2206();
      } else {
         var67 = 0.0;
      }

      label45: {
         double var17 = var67;
         if (var16 != null) {
            if (var16.method2204() > 0.0) {
               ArrayList var86 = var1.getArrayList2200();
               ArrayList var27 = new ArrayList(var86);
               ArrayList var19 = var27;
               boolean var29 = var19.add(var2);
               var16.setValue2197(var2);
               var16.setValue2199(var1);
               Helper148 var32 = var16;
               ArrayList var72 = var19;
               var32.setValue2201(var72);
               Helper148 var33 = var16;
               Vec3d var88 = this.vec3d1;
               double var74 = var2.squaredDistanceTo(var88);
               var33.setValue2203(var74);
               var16.execute2205();
               Helper148 var35 = var16;
               double var76 = var17;
               var35.setValue2207(var76);
            }
         } else {
            label36: {
               double var38 = var2.getX();
               double var91 = this.vec3d1.getX();
               if (var38 == var91) {
                  double var42 = var2.getY();
                  double var95 = this.vec3d1.getY();
                  if (var42 == var95) {
                     double var46 = var2.getZ();
                     double var99 = this.vec3d1.getZ();
                     if (var46 == var99) {
                        Helper147 var112 = this;
                        ArrayList var113 = var112.arrayList3;
                        var113.clear();
                        Helper147 var114 = this;
                        Helper148 var120 = var1;
                        ArrayList var121 = var120.getArrayList2200();
                        var114.arrayList3 = var121;
                        Helper147 var115 = this;
                        ArrayList var116 = var115.arrayList3;
                        Vec3d var122 = var2;
                        boolean var117 = var116.add(var122);
                        return true;
                     }

                     Vec3d var109 = var2;
                     Helper147 var118 = this;
                     Vec3d var119 = var118.vec3d1;
                     double var110 = var109.squaredDistanceTo(var119);
                     double var123 = 9.0;
                     double var124;
                     int var111 = (var124 = var110 - var123) == 0.0 ? 0 : (var124 < 0.0 ? -1 : 1);
                     if (var111 <= 0) {
                        break label45;
                     }
                     break label36;
                  }
               }

               Vec3d var49 = var2;
               Helper147 var78 = this;
               Vec3d var79 = var78.vec3d1;
               double var50 = var49.squaredDistanceTo(var79);
               double var101 = 9.0;
               double var125;
               int var52 = (var125 = var50 - var101) == 0.0 ? 0 : (var125 < 0.0 ? -1 : 1);
               if (var52 <= 0) {
                  break label45;
               }
            }

            ArrayList var104 = var1.getArrayList2200();
            ArrayList var53 = new ArrayList(var104);
            ArrayList var108 = var53;
            boolean var55 = var108.add(var2);
            ArrayList var57 = this.arrayList2;
            ArrayList var9 = var108;
            Vec3d var107 = this.vec3d1;
            double var105 = var2.squaredDistanceTo(var107);
            double var14 = var17;
            Helper148 var81 = new Helper148(var2, var1, var9, var105, 0.0, var14);
            boolean var58 = var57.add(var81);
         }

         return false;
      }

      Helper147 var59 = this;
      ArrayList var60 = var59.arrayList3;
      var60.clear();
      Helper147 var61 = this;
      Helper148 var82 = var1;
      ArrayList var83 = var82.getArrayList2200();
      var61.arrayList3 = var83;
      Helper147 var62 = this;
      ArrayList var63 = var62.arrayList3;
      Vec3d var84 = var2;
      boolean var64 = var63.add(var84);
      return true;
   }

   public Vec3d method1019(Vec3d var1) {
      double var8 = Math.floor(var1.x);
      double var12 = Math.floor(var1.y);
      double var16 = Math.floor(var1.z);
      return new Vec3d(var8, var12, var16);
   }

   static {
      Vec3d[] var9 = new Vec3d[4];
      Vec3d var2 = new Vec3d(1.0, 0.0, 0.0);
      var9[0] = var2;
      Vec3d var13 = new Vec3d(-1.0, 0.0, 0.0);
      var9[1] = var13;
      Vec3d var14 = new Vec3d(0.0, 0.0, 1.0);
      var9[2] = var14;
      Vec3d var15 = new Vec3d(0.0, 0.0, -1.0);
      var9[3] = var15;
      ARRAY = var9;
   }
}
