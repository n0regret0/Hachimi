package net.hachimi.client.util;

import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class Helper66 {
   private BlockHitResult blockHitResult;
   private float[] array;

   public Helper66(BlockHitResult var1, float[] var2) {
      this.blockHitResult = var1;
      this.array = var2;
   }

   public static Helper66 method1550(BlockPos var0, Direction var1) {
      Vec3d var9 = var0.toCenterPos();
      BlockHitResult var3 = new BlockHitResult(var9, var1, var0, false);
      Object var8 = null;
      return new Helper66(var3, (float[])var8);
   }

   public BlockHitResult getBlockHitResult1551() {
      return this.blockHitResult;
   }

   public void setValue1552(BlockHitResult var1) {
      this.blockHitResult = var1;
   }

   public BlockPos getBlockPos1553() {
      BlockPos var4 = this.blockHitResult.getBlockPos();
      Direction var7 = this.blockHitResult.getSide();
      return var4.offset(var7);
   }

   public float[] method1554() {
      return this.array;
   }

   public void setValue1555(float[] var1) {
      this.array = var1;
   }
}
