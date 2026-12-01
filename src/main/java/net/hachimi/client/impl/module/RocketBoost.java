package net.hachimi.client.impl.module;

import net.hachimi.client.api.LastSpoofedYawInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NormalDirectEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.FireworkRocketEntityFireworkAddVelocEvent;
import net.hachimi.client.impl.event.LivingEntityOnElytraVelocityEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent;
import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.ClientPlayerEntityAccessor;
import net.hachimi.client.mixin.FireworkRocketEntityAccessor;
import net.hachimi.client.util.Helper111;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class RocketBoost extends Toggle {
   private static RocketBoost rocketBoostModule;
   public final Config<NormalDirectEnum> config1;
   public final Config<Float> config2;
   public final Config<Float> config6;
   public final Config<Float> config7;
   public final Config<Float> config8;
   public final Config<Float> config9;
   public final Config<Float> config10;
   public final Config<Float> config11;
   private Vec3d vec3d;
   private static final double DOUBLEVAL = 0.01;

   public RocketBoost() {
      super("RocketBoost", "Allows you to change the acceleration of your firework", COMBATMISCEnum.MOVEMENT);
      NormalDirectEnum var91 = NormalDirectEnum.Normal;
      NormalDirectEnum[] var120 = NormalDirectEnum.values();
      EnumConfig var41 = new EnumConfig<>("Mode", "mode", var91, var120);
      Config var23 = this.register(var41);
      this.config1 = var23;
      Float var95 = 0.0F;
      Float var123 = 1.7F;
      Float var142 = 5.0F;
      NumberConfig var42 = new NumberConfig<>("DirectSpeed", ":)", var95, var123, var142, () -> {
         Object var4 = this.config1.getValue();
         NormalDirectEnum var2 = NormalDirectEnum.Direct;
         boolean var8;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            NormalDirectEnum var9 = NormalDirectEnum.Grim;
            if (var7 == var9) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = true;
         }

         return var8;
      });
      Config var25 = this.register(var42);
      this.config2 = var25;
      Float var99 = 0.0F;
      Float var126 = 1.5F;
      Float var144 = 10.0F;
      NumberConfig var43 = new NumberConfig<>("Accelerate", ":0", var99, var126, var144, () -> {
         Object var4 = this.config1.getValue();
         NormalDirectEnum var2 = NormalDirectEnum.Grim;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var27 = this.register(var43);
      this.config6 = var27;
      Float var103 = 0.0F;
      Float var129 = 8.0F;
      Float var146 = 10.0F;
      NumberConfig var44 = new NumberConfig<>("YSpeed", ":(", var103, var129, var146, () -> {
         Object var4 = this.config1.getValue();
         NormalDirectEnum var2 = NormalDirectEnum.Grim;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var29 = this.register(var44);
      this.config7 = var29;
      Float var107 = 0.0F;
      Float var132 = 0.01F;
      Float var148 = 0.05F;
      NumberConfig var45 = new NumberConfig<>("Compensation", ":>", var107, var132, var148, () -> {
         Object var4 = this.config1.getValue();
         NormalDirectEnum var2 = NormalDirectEnum.Grim;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var31 = this.register(var45);
      this.config8 = var31;
      Float var111 = 0.0F;
      Float var135 = 0.1F;
      Float var150 = 5.0F;
      NumberConfig var46 = new NumberConfig<>("BaseSpeed", "offset * baseSpeed + (offset * speed - velocity) * factor", var111, var135, var150, () -> {
         Object var4 = this.config1.getValue();
         NormalDirectEnum var2 = NormalDirectEnum.Normal;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var33 = this.register(var46);
      this.config9 = var33;
      Float var115 = 0.0F;
      Float var138 = 1.5F;
      Float var152 = 5.0F;
      NumberConfig var47 = new NumberConfig<>("Speed", "offset * baseSpeed + (offset * speed - velocity) * factor", var115, var138, var152, () -> {
         Object var4 = this.config1.getValue();
         NormalDirectEnum var2 = NormalDirectEnum.Normal;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var35 = this.register(var47);
      this.config10 = var35;
      Float var119 = 0.0F;
      Float var141 = 0.5F;
      Float var154 = 5.0F;
      NumberConfig var48 = new NumberConfig<>("Factor", "offset * baseSpeed + (offset * speed - velocity) * factor", var119, var141, var154, () -> {
         Object var4 = this.config1.getValue();
         NormalDirectEnum var2 = NormalDirectEnum.Normal;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var37 = this.register(var48);
      this.config11 = var37;
      Vec3d var38 = Vec3d.ZERO;
      this.vec3d = var38;
      rocketBoostModule = this;
   }

   public static RocketBoost getRocketBoostModule1418() {
      return rocketBoostModule;
   }

   public boolean isFlag87() {
      return this.isFlag415();
   }

   public float method1419(boolean var1) {
      if (this.isFlag84()) {
         return !this.isFlag415() ? 0.0F : this.config10.getValue();
      } else {
         return 0.0F;
      }
   }

   @EventListener
   public void onPlayerEntityTravelHeadEvent(PlayerEntityTravelHeadEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            AutoMace var4 = AutoMace.getAutoMaceModule1109();
            if (var4 != null) {
               if (var4.isFlag767()) {
                  return;
               }

               RocketBoost var15 = this;
               Config var16 = var15.config1;
               Object var17 = var16.getValue();
               NormalDirectEnum var3 = NormalDirectEnum.Grim;
               if (var17 != var3) {
                  return;
               }
            } else {
               RocketBoost var39 = this;
               Config var40 = var39.config1;
               Object var41 = var40.getValue();
               NormalDirectEnum var38 = NormalDirectEnum.Grim;
               if (var41 != var38) {
                  return;
               }
            }

            if (this.isFlag415() && MINECRAFTCLIENT.player.isFallFlying()) {
               double var5 = this.config2.getValue().floatValue();
               Vec3d var31 = this.getVec3d349();
               double var35 = var5;
               Vec3d var7 = var31.multiply(var35);
               ClientPlayerEntity var34 = MINECRAFTCLIENT.player;
               Vec3d var37 = var7;
               var34.setVelocity(var37);
            }
         }
      }
   }

   @EventListener(priority = -99999)
   public void onEntityEvent(EntityEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntityAccessor var11 = (ClientPlayerEntityAccessor)(Object)MINECRAFTCLIENT.player;
         double var23 = var1.method138();
         double var38 = var11.getLastX();
         double var12 = var23 - var38;
         double var28 = var1.method139();
         double var41 = var11.getLastBaseY();
         double var14 = var28 - var41;
         double var33 = var1.method140();
         double var44 = var11.getLastZ();
         double var16 = var33 - var44;
         double var5 = var12;
         double var7 = var14;
         double var9 = var16;
         Vec3d var3 = new Vec3d(var5, var7, var9);
         this.vec3d = var3;
      }
   }

   public Vec3d method1420(Vec3d var1, Vec3d var2) {
      if (var1.lengthSquared() < 1.0E-6) {
         return null;
      }

      Vec3d var25 = this.vec3d;
      ClientPlayerEntity var95 = MINECRAFTCLIENT.player;
      Vec3d var4 = var25;
      Vec3d var26 = method1428(var95, var4, var2);
      float var27 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedPitch();
      float var28 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedYaw();
      float var105 = var27;
      float var350 = var28;
      Vec3d var29 = method1425(var105, var350);
      Vec3d var30 = var2.normalize();
      Vec3d var31 = var29.normalize();
      double var363 = var30.getX();
      double var113 = Math.min(-0.05, var363);
      double var531 = var31.getX();
      double var367 = Math.min(-0.05, var531);
      double var32 = var113 + var367;
      double var370 = var30.getY();
      double var119 = Math.min(-0.05, var370);
      double var534 = var31.getY();
      double var374 = Math.min(-0.05, var534);
      double var34 = var119 + var374;
      double var377 = var30.getZ();
      double var125 = Math.min(-0.05, var377);
      double var537 = var31.getZ();
      double var381 = Math.min(-0.05, var537);
      double var36 = var125 + var381;
      double var384 = var30.getX();
      double var131 = Math.max(0.05, var384);
      double var540 = var31.getX();
      double var388 = Math.max(0.05, var540);
      double var38 = var131 + var388;
      double var391 = var30.getY();
      double var137 = Math.max(0.05, var391);
      double var543 = var31.getY();
      double var395 = Math.max(0.05, var543);
      double var40 = var137 + var395;
      double var398 = var30.getZ();
      double var143 = Math.max(0.05, var398);
      double var546 = var31.getZ();
      double var402 = Math.max(0.05, var546);
      double var42 = var143 + var402;
      double var152 = this.config6.getValue().floatValue();
      double var405 = var1.length();
      double var44 = Math.min(var152, var405);
      double var158 = -var44;
      double var407 = var32;
      double var548 = var44;
      double var409 = var407 * var548;
      double var589 = Math.max(var158, var409);
      double var162 = var44;
      double var411 = var38;
      double var550 = var44;
      double var413 = var411 * var550;
      double var595 = Math.min(var162, var413);
      double var168 = -var44;
      double var415 = var34;
      double var552 = var44;
      double var417 = var415 * var552;
      double var591 = Math.max(var168, var417);
      double var172 = var44;
      double var419 = var40;
      double var554 = var44;
      double var421 = var419 * var554;
      double var597 = Math.min(var172, var421);
      double var178 = -var44;
      double var423 = var36;
      double var556 = var44;
      double var425 = var423 * var556;
      double var593 = Math.max(var178, var425);
      double var182 = var44;
      double var427 = var42;
      double var558 = var44;
      double var429 = var427 * var558;
      double var599 = Math.min(var182, var429);
      double var431 = var589;
      double var561 = var25.x;
      double var433 = var431 - var561;
      double var46 = Math.min(0.0, var433);
      double var435 = var595;
      double var564 = var25.x;
      double var437 = var435 - var564;
      double var48 = Math.max(0.0, var437);
      double var439 = var591;
      double var567 = var25.y;
      double var441 = var439 - var567;
      double var50 = Math.min(0.0, var441);
      double var443 = var597;
      double var570 = var25.y;
      double var445 = var443 - var570;
      double var52 = Math.max(0.0, var445);
      double var447 = var593;
      double var573 = var25.z;
      double var449 = var447 - var573;
      double var54 = Math.min(0.0, var449);
      double var451 = var599;
      double var576 = var25.z;
      double var453 = var451 - var576;
      double var56 = Math.max(0.0, var453);
      double var211 = var26.x;
      double var455 = var46;
      double var58 = var211 + var455;
      double var216 = var26.x;
      double var457 = var48;
      double var60 = var216 + var457;
      double var221 = var26.y;
      double var459 = var50;
      double var62 = var221 + var459;
      double var226 = var26.y;
      double var461 = var52;
      double var64 = var226 + var461;
      double var231 = var26.z;
      double var463 = var54;
      double var66 = var231 + var463;
      double var236 = var26.z;
      double var465 = var56;
      double var68 = var236 + var465;
      if (var64 > 1.0E-6) {
         double var70 = var1.length();
         double var247 = var1.horizontalLength();
         double var579 = var1.y;
         double var471 = 0.04 * var579;
         if (var247 < var471) {
            double var250 = var70;
            double var478 = this.config8.getValue().floatValue();
            double var252 = var250 + var478;
            double var480 = var70;
            double var72 = var252 / var480;
            ClientPlayerEntity var257 = MINECRAFTCLIENT.player;
            double var482 = var72;
            Vec3d var352 = var1.multiply(var482);
            double var74 = method1428(var257, var352, var2).y;
            double var261 = var64;
            double var485 = var74;
            var64 = Math.max(var261, var485);
         }
      }

      double var348;
      double var601;
      double var603;
      double var605;
      label63: {
         label62: {
            label61: {
               var601 = var1.x;
               var603 = var1.y;
               var605 = var1.z;
               if (var601 == 0.0) {
                  if (var603 != 0.0) {
                     double var607 = var601;
                     double var609 = 0.0;
                     double var610;
                     int var608 = (var610 = var607 - var609) == 0.0 ? 0 : (var610 < 0.0 ? -1 : 1);
                     if (var608 > 0) {
                        break label62;
                     }
                     break label61;
                  }

                  if (var605 == 0.0) {
                     return null;
                  }
               }

               double var284 = var601;
               double var493 = 0.0;
               double var611;
               int var286 = (var611 = var284 - var493) == 0.0 ? 0 : (var611 < 0.0 ? -1 : 1);
               if (var286 > 0) {
                  break label62;
               }
            }

            if (var601 < 0.0) {
               double var290 = var601;
               double var497 = var58;
               var348 = var290 / var497;
            } else {
               var348 = 0.0;
            }
            break label63;
         }

         double var346 = var601;
         double var527 = var60;
         var348 = var346 / var527;
      }

      double var76 = var348;
      double var344;
      if (var603 > 0.0) {
         double var295 = var603;
         double var501 = var64;
         var344 = var295 / var501;
      } else if (var603 < 0.0) {
         double var342 = var603;
         double var525 = var62;
         var344 = var342 / var525;
      } else {
         var344 = 0.0;
      }

      double var78 = var344;
      double var337;
      if (var605 > 0.0) {
         double var300 = var605;
         double var505 = var68;
         var337 = var300 / var505;
      } else if (var605 < 0.0) {
         double var335 = var605;
         double var521 = var66;
         var337 = var335 / var521;
      } else {
         var337 = 0.0;
      }

      double var80 = var337;
      double var302 = var76;
      double var507 = var78;
      double var581 = var80;
      double var509 = Math.max(var507, var581);
      double var82 = Math.max(var302, var509);
      if (var82 < 1.0E-6) {
         return null;
      }

      Vec3d var84 = method1428(MINECRAFTCLIENT.player, var1, var2);
      double var314 = var1.length();
      double var515 = var84.length();
      double var85 = var314 / var515;
      double var318 = var82;
      double var517 = var85;
      if (var318 >= var517) {
         return null;
      }

      double var7 = var82;
      double var356 = 1.0 / var7;
      Vec3d var87 = var1.multiply(var356);
      Vec3d var330;
      if (this.config7.getValue() == 0.0F) {
         var330 = var87;
      } else {
         Vec3d var331 = var87;
         double var359 = var601;
         double var529 = var603;
         double var10 = var605;
         double var12 = var58;
         double var14 = var60;
         double var16 = var62;
         double var18 = var64;
         double var20 = var66;
         double var22 = var68;
         double var587 = this.config7.getValue().floatValue();
         var330 = method1421(var331, var359, var529, var10, var12, var14, var16, var18, var20, var22, var587);
      }

      return var330;
   }

   public static Vec3d method1421(
      Vec3d var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double var19
   ) {
      double var43;
      if (var19 > 0.0) {
         if (Double.isFinite(var19)) {
            var43 = var19;
         } else {
            var43 = 1.7976931348623157E308;
         }
      } else {
         var43 = 1.7976931348623157E308;
      }

      double var36 = var43;
      double var59 = var0.x;
      double var47 = method1422(var1, var7, var9, var59, 1.7976931348623157E308);
      double var66 = var0.y;
      double var32 = var36;
      double var51 = method1422(var3, var11, var13, var66, var32);
      double var71 = var0.z;
      double var57 = method1422(var5, var15, var17, var71, 1.7976931348623157E308);
      return new Vec3d(var47, var51, var57);
   }

   private static double method1422(double var0, double var2, double var4, double var6, double var8) {
      if (var0 > 0.0) {
         double var32 = Math.min(var4 - 0.01, var8);
         return Math.max(var6, var32);
      }

      double var26;
      if (var0 < 0.0) {
         double var38 = var2 + 0.01;
         double var48 = -var8;
         double var40 = Math.max(var38, var48);
         var26 = Math.min(var6, var40);
      } else {
         var26 = var6;
      }

      return var26;
   }

   @EventListener
   public void onLivingEntityOnElytraVelocityEvent(LivingEntityOnElytraVelocityEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            AutoMace var5 = AutoMace.getAutoMaceModule1109();
            if (var5 != null) {
               if (var5.isFlag767()) {
                  return;
               }

               RocketBoost var18 = this;
               Config var19 = var18.config1;
               Object var20 = var19.getValue();
               NormalDirectEnum var3 = NormalDirectEnum.Grim;
               if (var20 != var3) {
                  return;
               }
            } else {
               RocketBoost var45 = this;
               Config var46 = var45.config1;
               Object var47 = var46.getValue();
               NormalDirectEnum var44 = NormalDirectEnum.Grim;
               if (var47 != var44) {
                  return;
               }
            }

            if (this.isFlag415()) {
               var1.cancel();
               Vec3d var6 = this.getVec3d349();
               double var7 = this.config2.getValue().floatValue();
               Vec3d var33 = var6;
               double var40 = var7;
               Vec3d var42 = var33.multiply(var40);
               Vec3d var4 = var6;
               Vec3d var10 = this.method1420(var42, var4);
               if (var10 != null) {
                  ClientPlayerEntity var39 = MINECRAFTCLIENT.player;
                  Vec3d var43 = var10;
                  var39.setVelocity(var43);
               }
            }
         }
      }
   }

   @EventListener
   public void onFireworkRocketEntityFireworkAddVelocEvent(FireworkRocketEntityFireworkAddVelocEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         var1.cancel();
         switch ((NormalDirectEnum)this.config1.getValue()) {
            case Normal:
               Vec3d var168 = this.getVec3d349();
               double var169 = this.config10.getValue().floatValue();
               double var171 = this.config11.getValue().floatValue();
               double var17 = this.config9.getValue().floatValue();
               Vec3d var19 = MINECRAFTCLIENT.player.getVelocity();
               double var78 = var168.x;
               double var92 = var17;
               double var80 = var78 * var92;
               double var95 = var168.x;
               double var118 = var169;
               double var97 = var95 * var118;
               double var121 = var19.x;
               double var99 = var97 - var121;
               double var123 = var171;
               double var101 = var99 * var123;
               double var82 = var80 + var101;
               double var104 = var168.y;
               double var125 = var17;
               double var106 = var104 * var125;
               double var128 = var168.y;
               double var145 = var169;
               double var130 = var128 * var145;
               double var148 = var19.y;
               double var132 = var130 - var148;
               double var150 = var171;
               double var134 = var132 * var150;
               double var108 = var106 + var134;
               double var137 = var168.z;
               double var152 = var17;
               double var139 = var137 * var152;
               double var155 = var168.z;
               double var10 = var169;
               double var157 = var155 * var10;
               double var164 = var19.z;
               double var159 = var157 - var164;
               double var166 = var171;
               double var161 = var159 * var166;
               double var141 = var139 + var161;
               var1.method381(var82, var108, var141);
               break;
            case Direct:
               Vec3d var12 = this.getVec3d349();
               double var13 = this.config2.getValue().floatValue();
               Vec3d var15 = MINECRAFTCLIENT.player.getVelocity();
               Vec3d var40 = var12;
               double var70 = var13;
               Vec3d var16 = var40.multiply(var70);
               double var73 = var16.x;
               double var85 = var15.x;
               double var75 = var73 - var85;
               double var88 = var16.y;
               double var111 = var15.y;
               double var90 = var88 - var111;
               double var114 = var16.z;
               double var143 = var15.z;
               double var116 = var114 - var143;
               var1.method381(var75, var90, var116);
               break;
            case Grim:
               var1.method381(0.0, 0.0, 0.0);
         }
      }
   }

   private Vec3d getVec3d349() {
      if (Helper111.flag6) {
         float var14 = Helper111.floatVal5;
         float var17 = Helper111.floatVal4;
         return method1425(var14, var17);
      }

      if (Managers.manager8.isFlag87()) {
         if (AntiCheat.getAntiCheatModule756() == null) {
            MinecraftClient var18 = MINECRAFTCLIENT;
            ClientPlayerEntity var19 = var18.player;
            return var19.getRotationVector();
         }

         if (AntiCheat.getAntiCheatModule756().isFlag773()) {
            float var9 = Managers.manager8.method363();
            float var16 = Managers.manager8.method137();
            return method1425(var9, var16);
         }
      }

      MinecraftClient var11 = MINECRAFTCLIENT;
      ClientPlayerEntity var12 = var11.player;
      return var12.getRotationVector();
   }

   public static Vec3d method1425(float var0, float var1) {
      float var9 = var0 * 0.017453292F;
      float var10 = var1 * 0.017453292F;
      float var11 = MathHelper.cos(var10);
      float var12 = MathHelper.sin(var10);
      float var13 = MathHelper.cos(var9);
      float var14 = MathHelper.sin(var9);
      float var4 = var12;
      float var5 = var13;
      double var29 = var4 * var5;
      double var31 = var14;
      float var7 = var11;
      float var8 = var13;
      double var34 = var7 * var8;
      return new Vec3d(var29, var31, var34);
   }

   public static double method1426(ClientPlayerEntity var0) {
      if (var0.getVelocity().y <= 0.0) {
         RegistryEntry var2 = StatusEffects.SLOW_FALLING;
         if (var0.hasStatusEffect(var2)) {
            return Math.min(var0.getFinalGravity(), 0.01);
         }

         ClientPlayerEntity var14 = var0;
         return var14.getFinalGravity();
      } else {
         ClientPlayerEntity var11 = var0;
         return var11.getFinalGravity();
      }
   }

   public static float method1427(Vec3d var0) {
      return (float)Math.toDegrees(Math.asin(-var0.y));
   }

   public static Vec3d method1428(ClientPlayerEntity var0, Vec3d var1, Vec3d var2) {
      float var14 = method1427(var2) * 0.017453292F;
      double var31 = var2.x;
      double var124 = var2.x;
      double var33 = var31 * var124;
      double var127 = var2.z;
      double var181 = var2.z;
      double var129 = var127 * var181;
      double var15 = Math.sqrt(var33 + var129);
      double var17 = var1.horizontalLength();
      double var19 = method1426(var0);
      double var21 = MathHelper.square(Math.cos(var14));
      double var53 = var1.y;
      double var131 = var19;
      double var187 = var21 * 0.75 - 1.0;
      double var133 = var131 * var187;
      double var23 = var53 + var133;
      double var136 = var1.x;
      double var189 = var23;
      double var222 = var1.z;
      Vec3d var57 = new Vec3d(var136, var189, var222);
      Vec3d var25 = var57;
      if (var23 < 0.0 && var15 > 0.0) {
         double var66 = var23 * -0.1;
         double var144 = var21;
         double var26 = var66 * var144;
         Vec3d var70 = var25;
         double var97 = var2.x;
         double var6 = var26;
         double var99 = var97 * var6;
         double var158 = var15;
         double var101 = var99 / var158;
         double var160 = var26;
         double var191 = var2.z;
         double var12 = var26;
         double var193 = var191 * var12;
         double var224 = var15;
         double var195 = var193 / var224;
         var25 = var70.add(var101, var160, var195);
      }

      if (var14 < 0.0F && var15 > 0.0) {
         double var77 = var17;
         double var150 = MathHelper.sin(var14);
         double var237 = var77 * var150 * 0.04;
         Vec3d var83 = var25;
         double var107 = -var2.x;
         double var162 = var237;
         double var109 = var107 * var162;
         double var164 = var15;
         double var111 = var109 / var164;
         double var168 = var237 * 3.2;
         double var202 = -var2.z;
         double var226 = var237;
         double var204 = var202 * var226;
         double var228 = var15;
         double var206 = var204 / var228;
         var25 = var83.add(var111, var168, var206);
      }

      if (var15 > 0.0) {
         double var88 = var17;
         double var156 = var15;
         double var239 = var88 / var156;
         Vec3d var92 = var25;
         double var114 = var2.x;
         double var170 = var239;
         double var116 = var114 * var170;
         double var173 = var25.x;
         double var120 = (var116 - var173) * 0.1;
         double var209 = var2.z;
         double var230 = var239;
         double var211 = var209 * var230;
         double var233 = var25.z;
         double var215 = (var211 - var233) * 0.1;
         var25 = var92.add(var120, 0.0, var215);
      }

      return var25.multiply(0.99, 0.98, 0.99);
   }

   private boolean isFlag415() {
      for (Entity var4 : MINECRAFTCLIENT.world.getEntities()) {
         if (var4 instanceof FireworkRocketEntity var5 && ((FireworkRocketEntityAccessor)(Object)var5).hookWasShotByEntity()) {
            LivingEntity var24 = ((FireworkRocketEntityAccessor)(Object)var5).hookGetShooter();
            ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
            if (var24 == var26) {
               return true;
            }
         }
      }

      return false;
   }
}
