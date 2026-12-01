package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class EntityCameraPositionVecEvent extends Event {
   private Vec3d vec3d;
   private final float floatVal;
   private final Entity entity;

   public EntityCameraPositionVecEvent(Vec3d var1, Entity var2, float var3) {
      this.vec3d = var1;
      this.floatVal = var3;
      this.entity = var2;
   }

   public float method137() {
      return this.floatVal;
   }

   public Vec3d getVec3d349() {
      return this.vec3d;
   }

   public void setValue362(Vec3d var1) {
      this.vec3d = var1;
   }

   public Entity getEntity350() {
      return this.entity;
   }
}
