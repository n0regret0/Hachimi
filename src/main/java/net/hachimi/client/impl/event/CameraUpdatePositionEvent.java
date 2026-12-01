package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.Vec3d;

public class CameraUpdatePositionEvent extends Event {
   private double doubleVal;
   private double doubleVal1;
   private double doubleVal2;
   private final float floatVal;

   public CameraUpdatePositionEvent(double var1, double var3, double var5, float var7) {
      this.doubleVal = var1;
      this.doubleVal1 = var3;
      this.doubleVal2 = var5;
      this.floatVal = var7;
   }

   public double method138() {
      return this.doubleVal;
   }

   public double method139() {
      return this.doubleVal1;
   }

   public double method140() {
      return this.doubleVal2;
   }

   public float method137() {
      return this.floatVal;
   }

   public void setValue359(double var1) {
      this.doubleVal = var1;
   }

   public void setValue360(double var1) {
      this.doubleVal1 = var1;
   }

   public void setValue361(double var1) {
      this.doubleVal2 = var1;
   }

   public void setValue362(Vec3d var1) {
      double var6 = var1.getX();
      this.doubleVal = var6;
      double var9 = var1.getY();
      this.doubleVal1 = var9;
      double var12 = var1.getZ();
      this.doubleVal2 = var12;
   }

   public Vec3d getVec3d349() {
      double var5 = this.doubleVal;
      double var7 = this.doubleVal1;
      double var9 = this.doubleVal2;
      return new Vec3d(var5, var7, var9);
   }
}
