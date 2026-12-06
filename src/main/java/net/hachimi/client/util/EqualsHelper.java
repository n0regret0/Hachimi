package net.hachimi.client.util;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import net.hachimi.client.api.enums.OBSIDIANOBSIDIANBEDROCKEnum;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;

public class EqualsHelper implements Position {
   private final List<BlockPos> list;
   private final BlockPos blockPos;
   private final OBSIDIANOBSIDIANBEDROCKEnum oBSIDIANOBSIDIANBEDROCKE;

   public EqualsHelper(BlockPos var1, OBSIDIANOBSIDIANBEDROCKEnum var2, BlockPos... var3) {
      this.blockPos = var1;
      this.oBSIDIANOBSIDIANBEDROCKE = var2;
      ArrayList var14 = Lists.newArrayList(var3);
      this.list = var14;
      boolean var11 = this.list.add(var1);
   }

   public double method586(Entity var1) {
      Vec3d var4 = var1.getEyePos();
      Vec3d var7 = this.getVec3d596();
      return var4.squaredDistanceTo(var7);
   }

   public boolean isFlag587() {
      boolean var5;
      if (this.list.size() == 5) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag588() {
      boolean var5;
      if (this.list.size() == 8) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag589() {
      boolean var10;
      if (this.isFlag588()) {
         List var8 = this.list;
         BlockPos var12 = this.blockPos.add(2, 0, 0);
         if (var8.contains(var12)) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   public boolean isFlag590() {
      boolean var10;
      if (this.isFlag588()) {
         List var8 = this.list;
         BlockPos var12 = this.blockPos.add(0, 0, 2);
         if (var8.contains(var12)) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   public boolean isFlag591() {
      boolean var5;
      if (this.list.size() == 12) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public OBSIDIANOBSIDIANBEDROCKEnum method592() {
      return this.oBSIDIANOBSIDIANBEDROCKE;
   }

   public BlockPos getBlockPos593() {
      return this.blockPos;
   }

   public List<BlockPos> getList594() {
      return this.list;
   }

   public boolean method595(BlockPos... var1) {
      List var4 = this.list;
      List var6 = Arrays.asList(var1);
      return var4.addAll(var6);
   }

   public Vec3d getVec3d596() {
      if (this.isFlag589()) {
         BlockPos var32 = this.blockPos.add(1, 0, 0);
         BlockPos var31 = var32;
         return Vec3d.of(var31);
      }

      BlockPos var30;
      if (this.isFlag590()) {
         var30 = this.blockPos.add(0, 0, -1);
      } else {
         if (!this.isFlag591()) {
            return this.blockPos.toCenterPos();
         }

         var30 = this.blockPos.add(1, 0, -1);
      }

      BlockPos var16 = var30;
      return Vec3d.of(var16);
   }

   public Box method597(double var1) {
      Box var15 = null;
      OBSIDIANOBSIDIANBEDROCKEnum var17 = this.method592();
      OBSIDIANOBSIDIANBEDROCKEnum var4 = OBSIDIANOBSIDIANBEDROCKEnum.VOID;
      if (var17 == var4) {
         double var32 = this.getX();
         double var46 = this.getY();
         double var60 = this.getZ();
         double var76 = this.getX() + 1.0;
         double var101 = this.getY() + 1.0;
         double var134 = this.getZ() + 1.0;
         Box var18 = new Box(var32, var46, var60, var76, var101, var134);
         var15 = var18;
      } else if (this.isFlag589()) {
         double var35 = this.getX();
         double var49 = this.getY();
         double var63 = this.getZ();
         double var81 = this.getX() + 2.0;
         double var108 = this.getY() + var1;
         double var141 = this.getZ() + 1.0;
         Box var22 = new Box(var35, var49, var63, var81, var108, var141);
         var15 = var22;
      } else if (this.isFlag590()) {
         double var38 = this.getX();
         double var52 = this.getY();
         double var66 = this.getZ();
         double var86 = this.getX() + 1.0;
         double var115 = this.getY() + var1;
         double var148 = this.getZ() + 2.0;
         Box var25 = new Box(var38, var52, var66, var86, var115, var148);
         var15 = var25;
      } else if (this.isFlag591()) {
         double var44 = this.getX();
         double var58 = this.getY();
         double var72 = this.getZ();
         double var96 = this.getX() + 2.0;
         double var129 = this.getY() + var1;
         double var162 = this.getZ() + 2.0;
         Box var31 = new Box(var44, var58, var72, var96, var129, var162);
         var15 = var31;
      } else if (this.isFlag587()) {
         double var41 = this.getX();
         double var55 = this.getY();
         double var69 = this.getZ();
         double var91 = this.getX() + 1.0;
         double var122 = this.getY() + var1;
         double var155 = this.getZ() + 1.0;
         Box var30 = new Box(var41, var55, var69, var91, var122, var155);
         var15 = var30;
      }

      return var15;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      }
      if (var1 instanceof EqualsHelper var4) {
         return new HashSet<>(var4.getList594()).equals(new HashSet<>(this.list));
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return new HashSet<>(this.list).hashCode();
   }

   @Override
   public double getX() {
      return this.blockPos.getX();
   }

   @Override
   public double getY() {
      return this.blockPos.getY();
   }

   @Override
   public double getZ() {
      return this.blockPos.getZ();
   }
}
