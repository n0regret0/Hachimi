package net.hachimi.client.util;

import net.minecraft.util.math.BlockPos;

public class Helper132 {
   public double doubleVal;
   public double doubleVal1;
   public double doubleVal2;
   public double doubleVal3;
   public double doubleVal4;
   public double doubleVal5;

   public Helper132(double var1, double var3, double var5, double var7, double var9, double var11) {
      double var24 = Math.min(var1, var7);
      this.doubleVal = var24;
      double var28 = Math.min(var3, var9);
      this.doubleVal1 = var28;
      double var32 = Math.min(var5, var11);
      this.doubleVal2 = var32;
      double var36 = Math.max(var1, var7);
      this.doubleVal3 = var36;
      double var40 = Math.max(var3, var9);
      this.doubleVal4 = var40;
      double var44 = Math.max(var5, var11);
      this.doubleVal5 = var44;
   }

   public Helper132(BlockPos var1) {
      this(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1);
   }

   public Helper132(CloneHelper var1, CloneHelper var2) {
      this(var1.doubleVal, var1.doubleVal1, var1.doubleVal2, var2.doubleVal, var2.doubleVal1, var2.doubleVal2);
   }

   public Helper132 getHelper1322096() {
      double var18 = this.doubleVal;
      double var67 = this.doubleVal3;
      double var6 = Math.min(var18, var67);
      double var23 = this.doubleVal1;
      double var70 = this.doubleVal1;
      double var8 = Math.min(var23, var70);
      double var28 = this.doubleVal2;
      double var73 = this.doubleVal5;
      double var10 = Math.min(var28, var73);
      double var33 = this.doubleVal;
      double var76 = this.doubleVal3;
      double var12 = Math.max(var33, var76);
      double var38 = this.doubleVal1;
      double var79 = this.doubleVal4;
      double var14 = Math.max(var38, var79);
      double var43 = this.doubleVal2;
      double var82 = this.doubleVal5;
      double var16 = Math.max(var43, var82);
      double var2 = var6;
      this.doubleVal = var2;
      double var55 = this.doubleVal1;
      double var84 = this.doubleVal4;
      double var57 = Math.min(var55, var84);
      this.doubleVal1 = var57;
      double var59 = var10;
      this.doubleVal2 = var59;
      double var61 = var12;
      this.doubleVal3 = var61;
      double var63 = var14;
      this.doubleVal4 = var63;
      double var65 = var16;
      this.doubleVal5 = var65;
      return this;
   }

   public Helper132 method2097(double var1, double var3, double var5) {
      double var15 = this.doubleVal + var1;
      this.doubleVal = var15;
      double var19 = this.doubleVal1 + var3;
      this.doubleVal1 = var19;
      double var23 = this.doubleVal2 + var5;
      this.doubleVal2 = var23;
      return this;
   }

   public Helper132 method2098(double var1, double var3, double var5) {
      double var15 = this.doubleVal3 + var1;
      this.doubleVal3 = var15;
      double var19 = this.doubleVal4 + var3;
      this.doubleVal4 = var19;
      double var23 = this.doubleVal5 + var5;
      this.doubleVal5 = var23;
      return this;
   }

   public CloneHelper getCloneHelper2099() {
      double var5 = this.doubleVal3;
      double var7 = this.doubleVal4;
      double var9 = this.doubleVal5;
      return new CloneHelper(var5, var7, var9);
   }

   public CloneHelper getCloneHelper2100() {
      double var5 = this.doubleVal;
      double var7 = this.doubleVal1;
      double var9 = this.doubleVal2;
      return new CloneHelper(var5, var7, var9);
   }
}
