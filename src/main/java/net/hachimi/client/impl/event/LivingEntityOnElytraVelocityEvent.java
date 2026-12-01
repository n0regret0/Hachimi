package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.Vec3d;

@Cancelable
public class LivingEntityOnElytraVelocityEvent extends Event {
   private final Vec3d vec3d;

   public LivingEntityOnElytraVelocityEvent(Vec3d var1) {
      this.vec3d = var1;
   }

   public Vec3d getVec3d349() {
      return this.vec3d;
   }
}
