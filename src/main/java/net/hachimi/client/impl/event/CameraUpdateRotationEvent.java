package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.Vec2f;

public class CameraUpdateRotationEvent extends Event {
   private float floatVal;
   private float floatVal1;
   private final float floatVal2;

   public CameraUpdateRotationEvent(float var1, float var2, float var3) {
      this.floatVal = var1;
      this.floatVal1 = var2;
      this.floatVal2 = var3;
   }

   public float method137() {
      return this.floatVal;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public float method363() {
      return this.floatVal1;
   }

   public void setValue364(float var1) {
      this.floatVal1 = var1;
   }

   public void setValue365(Vec2f var1) {
      float var5 = var1.x;
      this.floatVal = var5;
      float var7 = var1.y;
      this.floatVal1 = var7;
   }

   public float method366() {
      return this.floatVal2;
   }
}
