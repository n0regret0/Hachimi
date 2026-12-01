package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.Vec3d;

public class ClientEvent5 extends Event {
   private final Vec3d vec3d;
   private final Vec3d vec3d1;

   public ClientEvent5(Vec3d var1, Vec3d var2) {
      this.vec3d = var1;
      this.vec3d1 = var2;
   }

   public Vec3d getVec3d349() {
      return this.vec3d;
   }

   public Vec3d getVec3d374() {
      return this.vec3d1;
   }
}
