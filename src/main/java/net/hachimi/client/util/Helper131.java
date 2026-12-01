package net.hachimi.client.util;

import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class Helper131 extends Helper127 {
   public static final Helper131 HELPER131;

   @Override
   public Direction method2083(BlockPos var1, PlayerEntity var2, ClientWorld var3) {
      if (Helper144.flag7) {
         Direction var8 = null;
         double var9 = 1.7976931348623157E308;
         Direction[] var11 = Direction.values();
         int var12 = var11.length;
         int var13 = 0;

         while (true) {
            int var26 = var13;
            int var5 = var12;
            if (var26 >= var5) {
               return var8;
            }

            Direction[] var27 = var11;
            int var45 = var13;
            Direction var14 = var27[var45];
            Vec3d var15 = var2.getEyePos();
            Vec3d var32 = var1.toCenterPos();
            Direction var46 = var14;
            Vec3d var16 = var32.offset(var46, 0.5);
            Vec3d var34 = var15;
            Vec3d var47 = var16;
            double var17 = var34.distanceTo(var47);
            double var37 = var17;
            double var48 = var9;
            if (var37 < var48) {
               var9 = var17;
               var8 = var14;
            }

            var13++;
         }
      } else {
         return Direction.DOWN;
      }
   }

   @Override
   public boolean method2084(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4) {
      return true;
   }

   @Override
   public boolean method2085(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4, BlockPos var5, BlockState var6) {
      return this.method2084(var1, var2, var3, var4);
   }

   static {
      Helper131 var0 = new Helper131();
      HELPER131 = var0;
   }
}
