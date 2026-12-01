package net.hachimi.client.impl.event.entity;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class EntityEvent extends Event {
   private double doubleVal;
   private double doubleVal1;
   private double doubleVal2;
   private float floatVal;
   private float floatVal3;
   private boolean flag;
   private boolean flag4;
   private boolean flag5;

   public EntityEvent(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      this.doubleVal = var1;
      this.doubleVal1 = var3;
      this.doubleVal2 = var5;
      this.floatVal = var7;
      this.floatVal3 = var8;
      this.flag = var9;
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

   public float method137() {
      return this.floatVal;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public float method363() {
      return this.floatVal3;
   }

   public void setValue364(float var1) {
      this.floatVal3 = var1;
   }

   public boolean isFlag84() {
      return this.flag;
   }

   public boolean isFlag86() {
      return this.flag;
   }

   public void setValue85(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag87() {
      return this.flag4;
   }

   public void setValue88(boolean var1) {
      this.flag4 = var1;
   }

   public boolean isFlag415() {
      return this.flag5;
   }

   public void setValue416(boolean var1) {
      this.flag5 = var1;
   }

   public void execute51() {
      this.cancel();
   }
}
