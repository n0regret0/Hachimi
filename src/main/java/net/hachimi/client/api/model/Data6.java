package net.hachimi.client.api.model;

import net.minecraft.util.math.Vec3d;

public record Data6(Vec3d vec3d, long longVal, int intVal) {
   public long method535() {
      long var1 = System.currentTimeMillis();
      long var6 = this.longVal;
      return var1 - var6;
   }
}
