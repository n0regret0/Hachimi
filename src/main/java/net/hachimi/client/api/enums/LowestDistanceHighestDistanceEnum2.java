package net.hachimi.client.api.enums;

import java.util.Comparator;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.util.Helper110;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

public enum LowestDistanceHighestDistanceEnum2 implements Comparator<Entity> {
   LowestDistance(
      Comparator.comparingDouble(var0 -> Interface30.MINECRAFTCLIENT.player == null ? 0.0 : Interface30.MINECRAFTCLIENT.player.squaredDistanceTo(var0))
   ),
   HighestDistance(
      Comparator.<Entity>comparingDouble(var0 -> Interface30.MINECRAFTCLIENT.player == null ? 0.0 : Interface30.MINECRAFTCLIENT.player.squaredDistanceTo(var0))
         .reversed()
   ),
   LowestHealth(LowestDistanceHighestDistanceEnum2::method1868),
   HighestHealth((var0, var1) -> method1868(var1, var0)),
   ClosestAngle((var0, var1) -> {
      if (!(var0 instanceof LivingEntity)) {
         byte var44;
         if (var1 instanceof LivingEntity) {
            var44 = -1;
         } else {
            var44 = 0;
         }

         return var44;
      } else {
         if (!(var1 instanceof LivingEntity)) {
            return 1;
         }

         if (Interface30.MINECRAFTCLIENT.player == null) {
            return 0;
         }

         float var19 = Helper110.method1427(var0.getEyePos());
         float var46 = Interface30.MINECRAFTCLIENT.player.getYaw();
         float var7 = MathHelper.angleBetween(var19, var46);
         float var23 = Helper110.method1427(var1.getEyePos());
         float var49 = Interface30.MINECRAFTCLIENT.player.getYaw();
         float var8 = MathHelper.angleBetween(var23, var49);
         float var27 = Helper110.method1963(var0.getEyePos());
         float var52 = Interface30.MINECRAFTCLIENT.player.getPitch();
         float var9 = Math.abs(var27 - var52);
         float var32 = Helper110.method1963(var1.getEyePos());
         float var55 = Interface30.MINECRAFTCLIENT.player.getPitch();
         float var10 = Math.abs(var32 - var55);
         float var35 = var7;
         float var56 = var7;
         float var36 = var35 * var56;
         float var57 = var9;
         float var4 = var9;
         float var58 = var57 * var4;
         double var38 = var36 + var58;
         float var59 = var8;
         float var5 = var8;
         float var60 = var59 * var5;
         float var64 = var10;
         float var6 = var10;
         float var65 = var64 * var6;
         double var62 = var60 + var65;
         return Double.compare(var38, var62);
      }
   });

   private final Comparator<Entity> comparator;

   LowestDistanceHighestDistanceEnum2(Comparator<Entity> var3) {
      this.comparator = var3;
   }

   public int compare(Entity var1, Entity var2) {
      return this.comparator.compare(var1, var2);
   }

   private static int method1868(Entity var0, Entity var1) {
      if (var0 instanceof LivingEntity var4) {
         if (var1 instanceof LivingEntity var5) {
            float var15 = var4.getHealth();
            float var20 = var5.getHealth();
            return Float.compare(var15, var20);
         } else {
            return 1;
         }
      } else {
         byte var19;
         if (var1 instanceof LivingEntity) {
            var19 = -1;
         } else {
            var19 = 0;
         }

         return var19;
      }
   }
}
