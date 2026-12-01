package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.AmbientEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.entity.vehicle.ChestMinecartEntity;
import net.minecraft.entity.vehicle.FurnaceMinecartEntity;
import net.minecraft.entity.vehicle.MinecartEntity;
import net.minecraft.util.math.BlockPos;

public class Helper88 implements Interface30 {
   public static BlockPos method1877(Entity var0) {
      int var5 = var0.getBlockX();
      int var10 = (int)Math.round(var0.getY());
      int var11 = var0.getBlockZ();
      return new BlockPos(var5, var10, var11);
   }

   public static float method989(Entity var0) {
      if (var0 instanceof LivingEntity var3) {
         float var9 = var3.getHealth();
         float var11 = var3.getAbsorptionAmount();
         return var9 + var11;
      } else {
         return 0.0F;
      }
   }

   public static boolean method576(Entity var0) {
      boolean var5;
      if (var0 instanceof Monster) {
         if (!method936(var0)) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   private static boolean method936(Entity var0) {
      label88: {
         label59: {
            label67: {
               label57: {
                  label68: {
                     if (var0 instanceof EndermanEntity) {
                        if (!((EndermanEntity)var0).isAttacking()) {
                           return true;
                        }

                        Entity var12 = var0;
                        boolean var13 = var12 instanceof ZombifiedPiglinEntity;
                        if (!var13) {
                           break label68;
                        }
                     } else {
                        Entity var37 = var0;
                        boolean var38 = var37 instanceof ZombifiedPiglinEntity;
                        if (!var38) {
                           break label68;
                        }
                     }

                     if (!((ZombifiedPiglinEntity)var0).isAttacking()) {
                        return true;
                     }

                     Entity var18 = var0;
                     boolean var19 = var18 instanceof WolfEntity;
                     if (!var19) {
                        break label67;
                     }
                     break label57;
                  }

                  Entity var39 = var0;
                  boolean var40 = var39 instanceof WolfEntity;
                  if (!var40) {
                     break label67;
                  }
               }

               if (!((WolfEntity)var0).isAttacking()) {
                  return true;
               }

               Entity var24 = var0;
               boolean var25 = var24 instanceof IronGolemEntity;
               if (!var25) {
                  break label88;
               }
               break label59;
            }

            Entity var41 = var0;
            boolean var42 = var41 instanceof IronGolemEntity;
            if (!var42) {
               break label88;
            }
         }

         if (!((IronGolemEntity)var0).isAttacking()) {
            return true;
         }

         Entity var30 = var0;
         boolean var31 = var30 instanceof BeeEntity;
         if (!var31) {
            return false;
         }

         return !((BeeEntity)var0).isAttacking();
      }

      Entity var43 = var0;
      boolean var44 = var43 instanceof BeeEntity;
      return !var44 ? false : !((BeeEntity)var0).isAttacking();
   }

   public static boolean method937(Entity var0) {
      boolean var9;
      if (var0 instanceof EndermanEntity || var0 instanceof ZombifiedPiglinEntity || var0 instanceof WolfEntity) {
         var9 = true;
      } else if (var0 instanceof IronGolemEntity) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public static boolean method938(Entity var0) {
      boolean var7;
      if (var0 instanceof PassiveEntity || var0 instanceof AmbientEntity) {
         var7 = true;
      } else if (var0 instanceof SquidEntity) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   public static boolean method1878(Entity var0) {
      boolean var9;
      if (var0 instanceof BoatEntity || var0 instanceof MinecartEntity || var0 instanceof FurnaceMinecartEntity) {
         var9 = true;
      } else if (var0 instanceof ChestMinecartEntity) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }
}
