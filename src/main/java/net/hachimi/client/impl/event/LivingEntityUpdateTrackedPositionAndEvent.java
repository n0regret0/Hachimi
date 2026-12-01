package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;

public class LivingEntityUpdateTrackedPositionAndEvent extends Event {
   private final LivingEntity livingEntity;
   private final double doubleVal;
   private final double doubleVal1;
   private final double doubleVal2;
   private final float floatVal;
   private final float floatVal3;

   public LivingEntityUpdateTrackedPositionAndEvent(LivingEntity var1, double var2, double var4, double var6, float var8, float var9) {
      this.livingEntity = var1;
      this.doubleVal = var2;
      this.doubleVal1 = var4;
      this.doubleVal2 = var6;
      this.floatVal = var8;
      this.floatVal3 = var9;
   }

   public LivingEntity getLivingEntity372() {
      return this.livingEntity;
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

   public float method363() {
      return this.floatVal3;
   }
}
