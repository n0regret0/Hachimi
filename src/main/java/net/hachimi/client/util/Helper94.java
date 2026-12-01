package net.hachimi.client.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Helper94 extends BlockPos {
   public Helper94(double var1, double var3, double var5) {
      super(MathHelper.floor(var1), MathHelper.floor(var3), MathHelper.floor(var5));
   }

   public Helper94(Vec3d var1) {
      this(var1.x, var1.y, var1.z);
   }
}
