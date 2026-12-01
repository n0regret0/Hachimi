package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class EntityGetCameraPosVecEvent extends Event {
   private final Entity entity;
   private final float floatVal;
   private Vec3d vec3d;

   public EntityGetCameraPosVecEvent(float var1, Entity var2, Vec3d var3) {
      this.entity = var2;
      this.floatVal = var1;
      this.vec3d = var3;
   }

   public Entity getEntity350() {
      return this.entity;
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
}
