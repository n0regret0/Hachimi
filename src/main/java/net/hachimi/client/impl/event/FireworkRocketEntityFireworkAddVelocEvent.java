package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class FireworkRocketEntityFireworkAddVelocEvent extends Event {
   private double doubleVal;
   private double doubleVal1;
   private double doubleVal2;

   public FireworkRocketEntityFireworkAddVelocEvent() {
   }

   public FireworkRocketEntityFireworkAddVelocEvent(double var1, double var3, double var5) {
      this.doubleVal = var1;
      this.doubleVal1 = var3;
      this.doubleVal2 = var5;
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

   public void method381(double var1, double var3, double var5) {
      this.doubleVal = var1;
      this.doubleVal1 = var3;
      this.doubleVal2 = var5;
   }
}
