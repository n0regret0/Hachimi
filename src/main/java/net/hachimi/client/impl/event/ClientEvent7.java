package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.util.math.Vec3d;

@Cancelable
public class ClientEvent7 extends StageEvent {
   private final Vec3d vec3d;
   private final float floatVal;
   private final float floatVal1;
   private Vec3d vec3d2;

   public ClientEvent7(Vec3d var1, float var2, float var3, Vec3d var4) {
      this.vec3d = var1;
      this.floatVal = var2;
      this.floatVal1 = var3;
      this.vec3d2 = var4;
   }

   public Vec3d getVec3d349() {
      return this.vec3d;
   }

   public float method137() {
      return this.floatVal;
   }

   public Vec3d getVec3d374() {
      return this.vec3d2;
   }

   public void setValue362(Vec3d var1) {
      this.vec3d2 = var1;
   }
}
