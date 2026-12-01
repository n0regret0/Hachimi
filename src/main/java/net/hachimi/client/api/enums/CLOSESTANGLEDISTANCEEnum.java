package net.hachimi.client.api.enums;

import java.util.Comparator;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.util.Helper110;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public enum CLOSESTANGLEDISTANCEEnum implements Interface30 {
   CLOSEST_ANGLE("ClosestAngle", Comparator.comparingDouble(var0 -> {
      if (MINECRAFTCLIENT.player == null) {
         return 0.0;
      }

      float var7 = MINECRAFTCLIENT.gameRenderer.getCamera().getYaw();
      Vec3d var17 = var0.getPos();
      double var32 = var0.getHeight() * 0.5;
      float var8 = Helper110.method1962(var17.add(0.0, var32, 0.0))[0];
      float var21 = var7;
      float var28 = var8;
      return Math.abs(MathHelper.wrapDegrees(var21 - var28));
   })),
   DISTANCE("Distance", Comparator.comparingDouble(var0 -> {
      double var6;
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var8 = MINECRAFTCLIENT.player;
         var6 = var0.distanceTo(var8);
      } else {
         var6 = 0.0;
      }

      return var6;
   })),
   HEALTH("Health", Comparator.comparingDouble(var0 -> {
      double var8;
      if (var0 instanceof LivingEntity) {
         var8 = ((LivingEntity)var0).getHealth();
      } else {
         var8 = 3.4028234663852886E38;
      }

      return var8;
   }));

   public final String name;
   public final Comparator<Entity> comparator;

   CLOSESTANGLEDISTANCEEnum(String var3, Comparator<Entity> var4) {
      this.name = var3;
      this.comparator = var4;
   }

   public String getString81() {
      return this.name;
   }
}
