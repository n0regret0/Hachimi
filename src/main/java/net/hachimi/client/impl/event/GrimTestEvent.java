package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

@Cancelable
public class GrimTestEvent extends Event {
   public LivingEntity livingEntity;
   public float floatVal;
   public float floatVal1;

   public GrimTestEvent(LivingEntity var1, float var2, float var3) {
      this.livingEntity = var1;
      this.floatVal = var2;
      this.floatVal1 = var3;
   }

   public final Vec3d getVec3d349() {
      float var8 = this.floatVal1 * 0.017453292F;
      float var9 = this.floatVal * 0.017453292F;
      float var10 = MathHelper.cos(var9);
      float var11 = MathHelper.sin(var9);
      float var12 = MathHelper.cos(var8);
      float var13 = MathHelper.sin(var8);
      float var3 = var11;
      float var4 = var12;
      double var30 = var3 * var4;
      double var32 = var13;
      float var6 = var10;
      float var7 = var12;
      double var35 = var6 * var7;
      return new Vec3d(var30, var32, var35);
   }
}
