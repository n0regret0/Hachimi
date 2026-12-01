package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;

@Cancelable
public class ClientPlayerEntityMoveEvent extends Event {
   private final MovementType movementType;
   private double doubleVal;
   private double doubleVal1;
   private double doubleVal2;

   public ClientPlayerEntityMoveEvent(MovementType var1, Vec3d var2) {
      this.movementType = var1;
      double var10 = var2.getX();
      this.doubleVal = var10;
      double var13 = var2.getY();
      this.doubleVal1 = var13;
      double var16 = var2.getZ();
      this.doubleVal2 = var16;
   }

   public MovementType getMovementType383() {
      return this.movementType;
   }

   public Vec3d getVec3d349() {
      double var5 = this.doubleVal;
      double var7 = this.doubleVal1;
      double var9 = this.doubleVal2;
      return new Vec3d(var5, var7, var9);
   }

   public void setValue362(Vec3d var1) {
      double var6 = var1.getX();
      this.doubleVal = var6;
      double var9 = var1.getY();
      this.doubleVal1 = var9;
      double var12 = var1.getZ();
      this.doubleVal2 = var12;
   }

   public double method138() {
      return this.doubleVal;
   }

   public void setValue359(double var1) {
      this.doubleVal = var1;
   }

   public double method139() {
      return this.doubleVal1;
   }

   public void setValue360(double var1) {
      this.doubleVal1 = var1;
   }

   public double method140() {
      return this.doubleVal2;
   }

   public void setValue361(double var1) {
      this.doubleVal2 = var1;
   }
}
