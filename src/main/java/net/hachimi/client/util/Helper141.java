package net.hachimi.client.util;

import net.hachimi.client.mixin.LimbAnimatorAccessor;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.Flutterer;
import net.minecraft.entity.LimbAnimator;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Arm;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Helper141 extends LivingEntity {
   public boolean flag;
   private final LivingEntity livingEntity;

   public Helper141(LivingEntity var1) {
      super(EntityType.PLAYER, MinecraftClient.getInstance().world);
      this.flag = false;
      this.copyPositionAndRotation(var1);
      float var38 = this.getYaw();
      this.prevYaw = var38;
      float var40 = this.getPitch();
      this.prevPitch = var40;
      float var42 = var1.headYaw;
      this.headYaw = var42;
      float var44 = this.headYaw;
      this.prevHeadYaw = var44;
      float var46 = var1.bodyYaw;
      this.bodyYaw = var46;
      float var48 = this.bodyYaw;
      this.prevBodyYaw = var48;
      boolean var50 = var1.isTouchingWater();
      this.touchingWater = var50;
      LimbAnimatorAccessor var17 = (LimbAnimatorAccessor)(Object)this.limbAnimator;
      float var53 = var1.limbAnimator.getPos();
      var17.hookSetPos(var53);
      LimbAnimator var19 = this.limbAnimator;
      float var56 = var1.limbAnimator.getSpeed();
      var19.setSpeed(var56);
      float var58 = var1.getMovementSpeed();
      this.setMovementSpeed(var58);
      boolean var60 = var1.isOnGround();
      this.setOnGround(var60);
      AttributeContainer var23 = this.getAttributes();
      AttributeContainer var62 = var1.getAttributes();
      var23.setFrom(var62);
      boolean var64 = var1.isSneaking();
      this.setSneaking(var64);
      boolean var66 = var1.isSwimming();
      this.setSwimming(var66);
      boolean var68 = var1.isSprinting();
      this.setSprinting(var68);
      EntityPose var69 = var1.getPose();
      this.setPose(var69);
      float var71 = var1.getHealth();
      this.setHealth(var71);
      float var73 = var1.getAbsorptionAmount();
      this.setAbsorptionAmount(var73);
      this.setId(1603476961);
      this.age = 100;
      this.livingEntity = var1;
   }

   public void execute2149() {
      float var59 = this.horizontalSpeed;
      this.prevHorizontalSpeed = var59;
      float var61 = this.getPitch();
      this.prevPitch = var61;
      float var63 = this.getYaw();
      this.prevYaw = var63;
      boolean var19 = this.updateWaterState();
      this.updateSwimming();
      this.bodyTrackingIncrements = 0;
      if (this.headTrackingIncrements > 0) {
         int var66 = this.headTrackingIncrements;
         double var76 = this.serverHeadYaw;
         this.lerpHeadYaw(var66, var76);
         int var68 = this.headTrackingIncrements - 1;
         this.headTrackingIncrements = var68;
      }

      Vec3d var9 = this.getVelocity();
      double var55;
      if (Math.abs(var9.x) < 0.003) {
         var55 = 0.0;
      } else {
         var55 = var9.x;
      }

      double var10 = var55;
      double var53;
      if (Math.abs(var9.y) < 0.003) {
         var53 = 0.0;
      } else {
         var53 = var9.y;
      }

      double var12 = var53;
      double var57;
      if (Math.abs(var9.z) < 0.003) {
         var57 = 0.0;
      } else {
         var57 = var9.z;
      }

      double var14 = var57;
      double var69 = var10;
      double var4 = var12;
      double var6 = var14;
      this.setVelocity(var69, var4, var6);
      float var72 = this.sidewaysSpeed * 0.98F;
      this.sidewaysSpeed = var72;
      float var74 = this.forwardSpeed * 0.98F;
      this.forwardSpeed = var74;
      double var89 = this.sidewaysSpeed;
      double var93 = this.upwardSpeed;
      double var96 = this.forwardSpeed;
      Vec3d var75 = new Vec3d(var89, var93, var96);
      this.setValue2150(var75);
   }

   public void setValue2150(Vec3d var1) {
      label173:
      if (this.livingEntity.isSwimming()) {
         double var15 = this.livingEntity.getRotationVector().y;
         double var294;
         if (var15 < -0.2) {
            var294 = 0.085;
         } else {
            var294 = 0.06;
         }

         double var17 = var294;
         if (var15 > 0.0 && !this.jumping) {
            double var51 = this.getX();
            double var404 = this.getY() + 1.0 - 0.1;
            double var560 = this.getZ();
            BlockPos var20 = BlockPos.ofFloored(var51, var404, var560);
            World var55 = this.getWorld();
            BlockPos var3 = var20;
            if (var55.getBlockState(var3).getFluidState().isEmpty()) {
               break label173;
            }
         }

         Vec3d var724 = this.getVelocity();
         Vec3d var395 = var724;
         double var598 = var15;
         double var691 = var724.y;
         double var600 = var598 - var691;
         double var693 = var17;
         double var602 = var600 * var693;
         Vec3d var396 = var395.add(0.0, var602, 0.0);
         this.setVelocity(var396);
      }

      double var720 = this.livingEntity.getFinalGravity();
      boolean var296;
      if (this.getVelocity().y <= 0.0) {
         var296 = true;
      } else {
         var296 = false;
      }

      boolean var722 = var296;
      if (var722) {
         LivingEntity var70 = this.livingEntity;
         RegistryEntry var299 = StatusEffects.SLOW_FALLING;
         if (var70.hasStatusEffect(var299)) {
            var720 = Math.min(var720, 0.01);
         }
      }

      label187: {
         label162: {
            label161: {
               BlockPos var19 = this.getBlockPos();
               World var79 = this.getWorld();
               BlockPos var300 = var19;
               FluidState var723 = var79.getFluidState(var300);
               if (this.livingEntity.isTouchingWater()) {
                  if (this.shouldSwimInFluids()) {
                     LivingEntity var87 = this.livingEntity;
                     FluidState var301 = var723;
                     if (!var87.canWalkOnFluid(var301)) {
                        double var21 = this.getY();
                        float var95;
                        if (this.livingEntity.isSprinting()) {
                           var95 = 0.9F;
                        } else {
                           var95 = this.getBaseMovementSpeedMultiplier();
                        }

                        float var24 = var95;
                        float var25 = 0.02F;
                        LivingEntity var98 = this.livingEntity;
                        RegistryEntry var302 = EntityAttributes.GENERIC_WATER_MOVEMENT_EFFICIENCY;
                        float var26 = (float)var98.getAttributeValue(var302);
                        if (!this.isOnGround()) {
                           var26 *= 0.5F;
                        }

                        if (var26 > 0.0F) {
                           float var108 = var24;
                           float var410 = var24;
                           float var306 = 0.54600006F - var410;
                           float var411 = var26;
                           float var307 = var306 * var411;
                           var24 = var108 + var307;
                           float var311 = this.livingEntity.getMovementSpeed() - 0.02F;
                           float var413 = var26;
                           float var312 = var311 * var413;
                           var25 = 0.02F + var312;
                        }

                        LivingEntity var113 = this.livingEntity;
                        RegistryEntry var313 = StatusEffects.DOLPHINS_GRACE;
                        if (var113.hasStatusEffect(var313)) {
                           var24 = 0.96F;
                        }

                        float var314 = var25;
                        this.updateVelocity(var314, var1);
                        MovementType var315 = MovementType.SELF;
                        Vec3d var416 = this.getVelocity();
                        this.move(var315, var416);
                        Vec3d var27 = this.getVelocity();
                        if (this.horizontalCollision && this.isClimbing()) {
                           double var418 = var27.x;
                           double var675 = var27.z;
                           Vec3d var124 = new Vec3d(var418, 0.2, var675);
                           var27 = var124;
                        }

                        Vec3d var316 = var27;
                        double var421 = var24;
                        double var678 = var24;
                        Vec3d var317 = var316.multiply(var421, 0.800000011920929, var678);
                        this.setVelocity(var317);
                        double var318 = var720;
                        boolean var6 = var722;
                        Vec3d var567 = this.getVelocity();
                        Vec3d var28 = this.applyFluidMovingSpeed(var318, var6, var567);
                        Vec3d var320 = var28;
                        this.setVelocity(var320);
                        if (this.horizontalCollision) {
                           double var322 = var28.x;
                           double var502 = var28.y + 0.6000000238418579;
                           double var605 = this.getY();
                           double var504 = var502 - var605;
                           double var607 = var21;
                           double var506 = var504 + var607;
                           double var610 = var28.z;
                           if (this.doesNotCollide(var322, var506, var610)) {
                              double var325 = var28.x;
                              double var613 = var28.z;
                              this.setVelocity(var325, 0.30000001192092896, var613);
                              return;
                           }
                        }

                        return;
                     }
                  }

                  Helper141 var135 = this;
                  LivingEntity var136 = var135.livingEntity;
                  boolean var137 = var136.isInLava();
                  if (!var137) {
                     break label161;
                  }
               } else {
                  Helper141 var749 = this;
                  LivingEntity var750 = var749.livingEntity;
                  boolean var751 = var750.isInLava();
                  if (!var751) {
                     break label161;
                  }
               }

               if (this.shouldSwimInFluids()) {
                  LivingEntity var141 = this.livingEntity;
                  FluidState var327 = var723;
                  if (!var141.canWalkOnFluid(var327)) {
                     double var725 = this.getY();
                     this.updateVelocity(0.02F, var1);
                     MovementType var329 = MovementType.SELF;
                     Vec3d var425 = this.getVelocity();
                     this.move(var329, var425);
                     LivingEntity var149 = this.livingEntity;
                     TagKey var330 = FluidTags.LAVA;
                     double var150 = var149.getFluidHeight(var330);
                     double var428 = this.livingEntity.getSwimHeight();
                     if (var150 <= var428) {
                        Vec3d var345 = this.getVelocity().multiply(0.5, 0.800000011920929, 0.5);
                        this.setVelocity(var345);
                        double var438 = var720;
                        boolean var576 = var722;
                        Vec3d var629 = this.getVelocity();
                        Vec3d var347 = this.applyFluidMovingSpeed(var438, var576, var629);
                        this.setVelocity(var347);
                     } else {
                        Vec3d var333 = this.getVelocity().multiply(0.5);
                        this.setVelocity(var333);
                     }

                     if (var720 != 0.0) {
                        Vec3d var335 = this.getVelocity();
                        double var572 = -var720 / 4.0;
                        Vec3d var336 = var335.add(0.0, var572, 0.0);
                        this.setVelocity(var336);
                     }

                     Vec3d var731 = this.getVelocity();
                     if (this.horizontalCollision) {
                        double var338 = var731.x;
                        double var513 = var731.y + 0.6000000238418579;
                        double var618 = this.getY();
                        double var515 = var513 - var618;
                        double var620 = var725;
                        double var517 = var515 + var620;
                        double var623 = var731.z;
                        if (this.doesNotCollide(var338, var517, var623)) {
                           double var341 = var731.x;
                           double var626 = var731.z;
                           this.setVelocity(var341, 0.30000001192092896, var626);
                           return;
                        }
                     }

                     return;
                  }

                  Helper141 var167 = this;
                  LivingEntity var168 = var167.livingEntity;
                  boolean var169 = var168.isFallFlying();
                  if (!var169) {
                     break label187;
                  }
                  break label162;
               }
            }

            Helper141 var752 = this;
            LivingEntity var753 = var752.livingEntity;
            boolean var754 = var753.isFallFlying();
            if (!var754) {
               break label187;
            }
         }

         Vec3d var728 = this.getVelocity();
         Vec3d var730 = this.livingEntity.getRotationVector();
         float var733 = this.getPitch() * 0.017453292F;
         double var228 = var730.x;
         double var462 = var730.x;
         double var230 = var228 * var462;
         double var465 = var730.z;
         double var590 = var730.z;
         double var467 = var465 * var590;
         double var735 = Math.sqrt(var230 + var467);
         double var741 = var728.horizontalLength();
         double var29 = var730.length();
         double var31 = Math.cos(var733);
         double var247 = var31;
         double var469 = var31;
         double var249 = var247 * var469;
         double var594 = var29 / 0.4;
         double var473 = Math.min(1.0, var594);
         double var745 = var249 * var473;
         Vec3d var253 = var728;
         double var528 = var720;
         double var701 = var745 * 0.75;
         double var642 = -1.0 + var701;
         double var530 = var528 * var642;
         Vec3d var729 = var253.add(0.0, var530, 0.0);
         if (var729.y < 0.0 && var735 > 0.0) {
            double var265 = var729.y * -0.1;
            double var481 = var745;
            double var33 = var265 * var481;
            Vec3d var269 = var729;
            double var365 = var730.x;
            double var532 = var33;
            double var367 = var365 * var532;
            double var534 = var735;
            double var369 = var367 / var534;
            double var536 = var33;
            double var647 = var730.z;
            double var703 = var33;
            double var649 = var647 * var703;
            double var705 = var735;
            double var651 = var649 / var705;
            var729 = var269.add(var369, var536, var651);
         }

         if (var733 < 0.0F && var735 > 0.0) {
            double var276 = var741;
            double var487 = MathHelper.sin(var733);
            double var747 = var276 * var487 * 0.04;
            Vec3d var282 = var729;
            double var375 = -var730.x;
            double var538 = var747;
            double var377 = var375 * var538;
            double var540 = var735;
            double var379 = var377 / var540;
            double var544 = var747 * 3.2;
            double var658 = -var730.z;
            double var707 = var747;
            double var660 = var658 * var707;
            double var709 = var735;
            double var662 = var660 / var709;
            var729 = var282.add(var379, var544, var662);
         }

         if (var735 > 0.0) {
            Vec3d var287 = var729;
            double var382 = var730.x;
            double var546 = var735;
            double var384 = var382 / var546;
            double var548 = var741;
            double var386 = var384 * var548;
            double var551 = var729.x;
            double var390 = (var386 - var551) * 0.1;
            double var665 = var730.z;
            double var711 = var735;
            double var667 = var665 / var711;
            double var713 = var741;
            double var669 = var667 * var713;
            double var716 = var729.z;
            double var673 = (var669 - var716) * 0.1;
            var729 = var287.add(var390, 0.0, var673);
         }

         Vec3d var393 = var729.multiply(0.9900000095367432, 0.9800000190734863, 0.9900000095367432);
         this.setVelocity(var393);
         MovementType var394 = MovementType.SELF;
         Vec3d var496 = this.getVelocity();
         this.move(var394, var496);
         return;
      }

      BlockPos var727 = this.getVelocityAffectingPos();
      World var173 = this.getWorld();
      BlockPos var348 = var727;
      float var23 = var173.getBlockState(var348).getBlock().getSlipperiness();
      float var218;
      if (this.isOnGround()) {
         if (!this.flag) {
            var218 = var23 * 0.91F;
         } else {
            var218 = 0.91F;
         }
      } else {
         var218 = 0.91F;
      }

      float var732 = var218;
      float var440 = var23;
      Vec3d var734 = this.applyMovementInput(var1, var440);
      double var737 = var734.y;
      LivingEntity var188 = this.livingEntity;
      RegistryEntry var351 = StatusEffects.LEVITATION;
      double var739;
      if (var188.hasStatusEffect(var351)) {
         double var190 = var737;
         LivingEntity var578 = this.livingEntity;
         RegistryEntry var630 = StatusEffects.LEVITATION;
         double var582 = var578.getStatusEffect(var630).getAmplifier() + 1;
         double var443 = 0.05 * var582;
         double var585 = var734.y;
         double var447 = (var443 - var585) * 0.2;
         var739 = var190 + var447;
      } else {
         World var208 = this.getWorld();
         BlockPos var360 = var727;
         if (!var208.isChunkLoaded(var360)) {
            double var215 = this.getY();
            double var459 = this.getWorld().getBottomY();
            double var297;
            if (var215 > var459) {
               var297 = -0.1;
            } else {
               var297 = 0.0;
            }

            var739 = var297;
         } else {
            double var210 = var737;
            double var454 = var720;
            var739 = var210 - var454;
         }
      }

      if (this.livingEntity.hasNoDrag()) {
         double var353 = var734.x;
         double var521 = var739;
         double var633 = var734.z;
         this.setVelocity(var353, var521, var633);
      } else {
         double var205;
         if (this instanceof Flutterer) {
            double var200 = var739;
            double var450 = var732;
            var205 = var200 * var450;
         } else {
            var205 = var739 * 0.9800000190734863;
         }

         double var743 = var205;
         double var356 = var734.x;
         double var524 = var732;
         double var358 = var356 * var524;
         double var526 = var743;
         double var636 = var734.z;
         double var697 = var732;
         double var638 = var636 * var697;
         this.setVelocity(var358, var526, var638);
      }
   }

   @Override
   protected float getVelocityMultiplier() {
      BlockPos var3 = this.getBlockPos();
      World var8 = this.getWorld();
      BlockPos var2 = var3;
      BlockState var4 = var8.getBlockState(var2);
      float var5 = var4.getBlock().getVelocityMultiplier();
      BlockState var13 = var4;
      Block var25 = Blocks.WATER;
      if (!var13.isOf(var25)) {
         BlockState var15 = var4;
         Block var26 = Blocks.BUBBLE_COLUMN;
         if (!var15.isOf(var26)) {
            float var23;
            if (var5 == 1.0F) {
               World var20 = this.getWorld();
               BlockPos var29 = this.getVelocityAffectingPos();
               var23 = var20.getBlockState(var29).getBlock().getVelocityMultiplier();
            } else {
               var23 = var5;
            }

            return var23;
         } else {
            return var5;
         }
      } else {
         return var5;
      }
   }

   @Override
   public boolean isDead() {
      return false;
   }

   @Override
   public Iterable<ItemStack> getArmorItems() {
      return null;
   }

   @Override
   public ItemStack getEquippedStack(EquipmentSlot var1) {
      return null;
   }

   @Override
   public void equipStack(EquipmentSlot var1, ItemStack var2) {
   }

   @Override
   public Arm getMainArm() {
      return null;
   }

   public void setValue2151(Vec2f var1) {
      float var5 = var1.x;
      this.forwardSpeed = var5;
      float var7 = var1.y;
      this.sidewaysSpeed = var7;
   }
}
