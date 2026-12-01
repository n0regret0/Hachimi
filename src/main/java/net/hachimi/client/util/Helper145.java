package net.hachimi.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker.Builder;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;

public class Helper145 extends ProjectileEntity {
   private final ProjectileEntity projectileEntity;

   public Helper145(ProjectileEntity var1) {
      super(EntityType.ENDER_PEARL, MinecraftClient.getInstance().world);
      this.copyPositionAndRotation(var1);
      float var20 = this.getYaw();
      this.prevYaw = var20;
      float var22 = this.getPitch();
      this.prevPitch = var22;
      boolean var24 = var1.isTouchingWater();
      this.touchingWater = var24;
      Vec3d var26 = var1.getVelocity();
      this.setVelocity(var26);
      boolean var28 = var1.isOnGround();
      this.setOnGround(var28);
      boolean var30 = var1.isSneaking();
      this.setSneaking(var30);
      boolean var32 = var1.isSwimming();
      this.setSwimming(var32);
      boolean var34 = var1.isSprinting();
      this.setSprinting(var34);
      EntityPose var36 = var1.getPose();
      this.setPose(var36);
      this.setId(1603476961);
      int var39 = var1.age;
      this.age = var39;
      this.projectileEntity = var1;
   }

   @Override
   protected void initDataTracker(Builder var1) {
   }

   public HitResult getHitResult2190() {
      float var53 = this.horizontalSpeed;
      this.prevHorizontalSpeed = var53;
      boolean var18 = this.updateWaterState();
      HitResult var8 = ProjectileUtil.getCollision(this, var1 -> this.canHit(var1));
      Type var22 = var8.getType();
      Type var56 = Type.MISS;
      if (var22 != var56) {
         this.discard();
         return var8;
      }

      Vec3d var9 = this.getVelocity();
      double var26 = this.getX();
      double var70 = var9.x;
      double var10 = var26 + var70;
      double var31 = this.getY();
      double var73 = var9.y;
      double var12 = var31 + var73;
      double var36 = this.getZ();
      double var76 = var9.z;
      double var14 = var36 + var76;
      this.updateRotation();
      float var50;
      if (this.isTouchingWater()) {
         var50 = 0.8F;
      } else {
         var50 = 0.99F;
      }

      float var16 = var50;
      Vec3d var57 = var9;
      double var79 = var16;
      Vec3d var58 = var57.multiply(var79);
      this.setVelocity(var58);
      this.applyGravity();
      double var60 = this.getX();
      this.prevX = var60;
      double var63 = this.getY();
      this.prevY = var63;
      double var66 = this.getZ();
      this.prevZ = var66;
      double var68 = var10;
      double var4 = var12;
      double var6 = var14;
      this.setPosition(var68, var4, var6);
      return null;
   }

   @Override
   protected double getGravity() {
      double var4;
      if (this.projectileEntity instanceof ArrowEntity) {
         var4 = 0.05;
      } else {
         var4 = 0.03;
      }

      return var4;
   }
}
