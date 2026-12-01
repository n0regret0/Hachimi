package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.Vec3d;

@Cancelable
public class EntitySetVelocityEvent extends Event {
   private Vec3d vec3d;

   public EntitySetVelocityEvent(Vec3d var1) {
      this.vec3d = var1;
   }

   public void setValue362(Vec3d var1) {
      this.vec3d = var1;
   }

   public void method381(double var1, double var3, double var5) {
      Vec3d var8 = new Vec3d(var1, var3, var5);
      this.vec3d = var8;
   }

   public Vec3d getVec3d349() {
      return this.vec3d;
   }
}
