package net.hachimi.client.api.model;

import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;

public record Data34(Vec3d vec3d, long longVal) implements Position {
   @Override
   public double getX() {
      return this.vec3d.getX();
   }

   @Override
   public double getY() {
      return this.vec3d.getY();
   }

   @Override
   public double getZ() {
      return this.vec3d.getZ();
   }
}
