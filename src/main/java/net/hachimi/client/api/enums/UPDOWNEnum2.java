package net.hachimi.client.api.enums;


import net.hachimi.client.api.Interface30;
import net.minecraft.util.math.Vec3d;

public enum UPDOWNEnum2 {
   UP {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         return var1.subtract(0.0, 1337.0, 0.0);
      }
   },
   DOWN {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         return var1.add(0.0, 1337.0, 0.0);
      }
   },
   PRESERVE {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         double var12 = Interface30.RANDOM.nextDouble(100000.0);
         double var14 = Interface30.RANDOM.nextDouble(100000.0);
         return var1.add(var12, 0.0, var14);
      }
   },
   PRESERVE_BOUNDED {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         return Vec3d.ZERO;
      }
   },
   BOUNDED {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         Vec3d var2;
         double var8 = var1.x;
         double var12 = -var1.y;
         double var22;
         if (var1.y < 127.5) {
            var22 = 255.0;
         } else {
            var22 = 0.0;
         }

         double var14 = var12 + var22;
         double var20 = var1.z;
         var2 = new Vec3d(var8, var14, var20);
         return var2;
      }
   },
   CONCEAL {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         double var16 = Interface30.RANDOM.nextDouble(-100000.0, 100000.0);
         double var18 = Interface30.RANDOM.nextDouble(-100000.0, 100000.0);
         return var1.add(var16, 2.0, var18);
      }
   },
   LIMIT {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         double var15 = Interface30.RANDOM.nextDouble(-50.0, 50.0);
         double var17 = Interface30.RANDOM.nextDouble(50.0, 80.0);
         double var24;
         if (Interface30.RANDOM.nextBoolean()) {
            var24 = 1.0;
         } else {
            var24 = -1.0;
         }

         double var19 = var17 * var24;
         double var27 = Interface30.RANDOM.nextDouble(-50.0, 50.0);
         return var1.add(var15, var19, var27);
      }
   },
   LIMIT_JITTER {
      @Override
      public Vec3d getOutOfBoundsVec3d(Vec3d var1) {
         double var15 = Interface30.RANDOM.nextDouble(-10.0, 10.0);
         double var17 = Interface30.RANDOM.nextDouble(80.0, 100.0);
         double var27;
         if (Interface30.RANDOM.nextBoolean()) {
            var27 = 1.0;
         } else {
            var27 = -1.0;
         }

         double var19 = var17 * var27;
         double var25 = Interface30.RANDOM.nextDouble(-10.0, 10.0);
         return var1.add(var15, var19, var25);
      }
   };
   public abstract Vec3d getOutOfBoundsVec3d(Vec3d var1);
}
