package net.hachimi.client.impl.module;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.STEPSHIFTEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager10;
import net.hachimi.client.impl.manager.Manager9;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class FastFall extends Toggle {
   private static FastFall fastFallModule;
   Config<Float> config1;
   Config<STEPSHIFTEnum> config2;
   Config<Boolean> config6;
   Config<Integer> config7;
   Config<Float> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   private boolean flag;
   private boolean flag12;
   private int intVal;
   private final Interface31 interface31;
   private boolean flag13;
   private boolean flag14;
   private boolean flag15;
   private boolean flag16;
   private double doubleVal;
   private final Interface31 z;

   public FastFall() {
      super("FastFall", "Falls down blocks faster", COMBATMISCEnum.MOVEMENT);
      Float var94 = 1.0F;
      Float var123 = 3.0F;
      Float var144 = 10.0F;
      NumberConfig var43 = new NumberConfig<>("Height", "The maximum fall height", var94, var123, var144);
      Config var24 = this.register(var43);
      this.config1 = var24;
      STEPSHIFTEnum var97 = STEPSHIFTEnum.STEP;
      STEPSHIFTEnum[] var125 = STEPSHIFTEnum.values();
      EnumConfig var44 = new EnumConfig<>("Mode", "The mode for falling down blocks", var97, var125);
      Config var26 = this.register(var44);
      this.config2 = var26;
      Boolean var101 = false;
      BooleanConfig var45 = new BooleanConfig("Accelerate", "Accels the fall speed", var101, () -> {
         Object var4 = this.config2.getValue();
         STEPSHIFTEnum var2 = STEPSHIFTEnum.STEP;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var28 = this.register(var45);
      this.config6 = var28;
      Integer var105 = 1;
      Integer var131 = 3;
      Integer var146 = 5;
      NumberConfig var46 = new NumberConfig<>("ShiftTicks", "Number of ticks to shift ahead", var105, var131, var146, () -> {
         Object var4 = this.config2.getValue();
         STEPSHIFTEnum var2 = STEPSHIFTEnum.SHIFT;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var30 = this.register(var46);
      this.config7 = var30;
      Float var109 = 0.1F;
      Float var134 = 1.0F;
      Float var148 = 5.0F;
      NumberConfig var47 = new NumberConfig<>("FallSpeed", "Downward speed in PLAIN mode", var109, var134, var148, () -> {
         Object var4 = this.config2.getValue();
         STEPSHIFTEnum var2 = STEPSHIFTEnum.PLAIN;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var32 = this.register(var47);
      this.config8 = var32;
      Boolean var113 = true;
      BooleanConfig var48 = new BooleanConfig("OnlyHole", "Only activate above a 1x1 hole", var113, () -> this.isFlag87());
      Config var34 = this.register(var48);
      this.config9 = var34;
      Boolean var117 = true;
      BooleanConfig var49 = new BooleanConfig("StopInLiquids", "Stop when above or in liquids", var117, () -> this.isFlag87());
      Config var36 = this.register(var49);
      this.config10 = var36;
      Boolean var121 = false;
      BooleanConfig var50 = new BooleanConfig("SafeDisable", "Auto-disable once inside the hole", var121, () -> {
         Object var4 = this.config2.getValue();
         STEPSHIFTEnum var2 = STEPSHIFTEnum.STRICT;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var38 = this.register(var50);
      this.config11 = var38;
      Helper98 var39 = new Helper98();
      this.interface31 = var39;
      Helper98 var40 = new Helper98();
      this.z = var40;
      fastFallModule = this;
   }

   public static FastFall getFastFallModule1385() {
      return fastFallModule;
   }

   private boolean isFlag87() {
      STEPSHIFTEnum var3 = this.config2.getValue();
      STEPSHIFTEnum var7 = var3;
      STEPSHIFTEnum var2 = STEPSHIFTEnum.PLAIN;
      if (var7 != var2) {
         STEPSHIFTEnum var8 = var3;
         STEPSHIFTEnum var11 = STEPSHIFTEnum.STRICT;
         if (var8 != var11) {
            STEPSHIFTEnum var9 = var3;
            STEPSHIFTEnum var12 = STEPSHIFTEnum.INSTANT;
            boolean var10;
            if (var9 == var12) {
               var10 = true;
            } else {
               var10 = false;
            }

            return var10;
         }
      }

      return true;
   }

   @Override
   public void onDisable() {
      this.flag12 = false;
      this.intVal = 0;
      this.flag13 = false;
      this.flag14 = false;
      this.flag15 = false;
      this.flag16 = false;
      this.doubleVal = 5.0E-324;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            StageEvent.EventStage var8 = var1.getStage();
            StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
            if (var8 == var3) {
               boolean var21 = MINECRAFTCLIENT.player.isOnGround();
               this.flag = var21;
               switch ((STEPSHIFTEnum)this.config2.getValue()) {
                  case STEP:
                     this.execute59();
                     break;
                  case PLAIN:
                     this.execute60();
                     break;
                  case STRICT:
                     this.execute61();
                     break;
                  case INSTANT:
                     this.execute62();
               }
            }
         }
      }
   }

   private void execute59() {
      if (!MINECRAFTCLIENT.player.isRiding()
         && !MINECRAFTCLIENT.player.isFallFlying()
         && !MINECRAFTCLIENT.player.isHoldingOntoLadder()
         && !MINECRAFTCLIENT.player.isInLava()
         && !MINECRAFTCLIENT.player.isTouchingWater()
         && !MINECRAFTCLIENT.player.input.jumping
         && !MINECRAFTCLIENT.player.input.sneaking) {
         if (Managers.manager9.method348(1000L)) {
            if (!Speed.getSpeedModule1430().isFlag84()
               && !LongJump.getLongJumpModule1405().isFlag84()
               && !Flight.getFlightModule1387().isFlag84()) {
               if (!PacketFly.getInstance().isFlag84()) {
                  double var10 = this.method138();
                  if (var10 > 0.01) {
                     double var50 = var10;
                     double var82 = this.config1.getValue().floatValue();
                     if (var50 <= var82 && MINECRAFTCLIENT.player.isOnGround()) {
                        Manager10 var56 = Managers.manager10;
                        double var63 = MINECRAFTCLIENT.player.getVelocity().x * 0.05;
                        double var89 = MINECRAFTCLIENT.player.getVelocity().z * 0.05;
                        var56.method643(var63, var89);
                        Manager10 var57 = Managers.manager10;
                        double var75;
                        if (this.config6.getValue()) {
                           var75 = MINECRAFTCLIENT.player.getVelocity().y - 0.6200000047683716;
                        } else {
                           var75 = -3.0;
                        }

                        var57.setValue360(var75);
                     }
                  }
               }
            }
         }
      }
   }

   private void execute60() {
      if (this.isFlag415()) {
         boolean var34 = this.isFlag764();
         this.flag13 = var34;
         double var9;
         if (this.config9.getValue()) {
            if (!this.flag13) {
               return;
            }

            FastFall var20 = this;
            double var21 = var20.method139();
            var9 = var21;
            double var23 = var9;
            double var3 = 0.01;
            double var68;
            int var25 = (var68 = var23 - var3) == 0.0 ? 0 : (var68 < 0.0 ? -1 : 1);
            if (var25 <= 0) {
               return;
            }
         } else {
            FastFall var64 = this;
            double var65 = var64.method139();
            var9 = var65;
            double var66 = var9;
            double var63 = 0.01;
            double var69;
            int var67 = (var69 = var66 - var63) == 0.0 ? 0 : (var69 < 0.0 ? -1 : 1);
            if (var67 <= 0) {
               return;
            }
         }

         double var26 = var9;
         double var54 = this.config1.getValue().floatValue();
         if (!(var26 > var54)) {
            if (MINECRAFTCLIENT.player.isOnGround()) {
               Manager10 var32 = Managers.manager10;
               double var40 = MINECRAFTCLIENT.player.getVelocity().x * 0.05;
               double var61 = MINECRAFTCLIENT.player.getVelocity().z * 0.05;
               var32.method643(var40, var61);
               Manager10 var33 = Managers.manager10;
               double var47 = this.config8.getValue().floatValue();
               var33.setValue360(var47);
            }
         }
      }
   }

   private void execute61() {
      if (this.isFlag415()) {
         label69: {
            boolean var80 = this.isFlag764();
            this.flag13 = var80;
            if (this.config9.getValue()) {
               if (!this.flag13) {
                  return;
               }

               MinecraftClient var18 = MINECRAFTCLIENT;
               ClientPlayerEntity var19 = var18.player;
               boolean var20 = var19.isOnGround();
               if (var20) {
                  break label69;
               }
            } else {
               MinecraftClient var114 = MINECRAFTCLIENT;
               ClientPlayerEntity var115 = var114.player;
               boolean var116 = var115.isOnGround();
               if (var116) {
                  break label69;
               }
            }

            if (this.flag14 && !this.flag15) {
               Interface31 var36 = this.z;
               Integer var84 = 500;
               if (var36.method1912(var84)) {
                  double var7 = this.method140();
                  if (var7 > 5.0E-324) {
                     double var46 = MINECRAFTCLIENT.player.getY();
                     double var98 = var7;
                     double var48 = var46 - var98;
                     double var105 = this.config1.getValue().floatValue();
                     if (var48 <= var105) {
                        double var85 = var7;
                        this.doubleVal = var85;
                        this.flag15 = true;
                        this.flag16 = false;
                     }
                  }
               }
            }

            if (this.flag15 && MINECRAFTCLIENT.player.getVelocity().y < 0.0 && !MINECRAFTCLIENT.player.isOnGround()) {
               ClientPlayerEntity var66 = MINECRAFTCLIENT.player;
               double var91 = MINECRAFTCLIENT.player.getX();
               double var109 = this.doubleVal;
               double var112 = MINECRAFTCLIENT.player.getZ();
               var66.setPosition(var91, var109, var112);
               Managers.manager10.setValue360(-1.0);
               this.flag16 = true;
            }

            if (this.config11.getValue() && this.flag16 && MINECRAFTCLIENT.player.isOnGround()) {
               this.execute53();
            }

            return;
         }

         this.flag14 = true;
         if (MINECRAFTCLIENT.player.getVelocity().horizontalLength() > 0.02) {
            this.z.execute1919();
            this.flag15 = false;
         }
      }
   }

   private void execute62() {
      if (this.isFlag415()) {
         boolean var51 = this.isFlag764();
         this.flag13 = var51;
         if (this.config9.getValue()) {
            if (!this.flag13) {
               return;
            }

            MinecraftClient var21 = MINECRAFTCLIENT;
            ClientPlayerEntity var22 = var21.player;
            boolean var23 = var22.isOnGround();
            if (!var23) {
               return;
            }
         } else {
            MinecraftClient var90 = MINECRAFTCLIENT;
            ClientPlayerEntity var91 = var90.player;
            boolean var92 = var91.isOnGround();
            if (!var92) {
               return;
            }
         }

         Interface31 var25 = this.z;
         Integer var53 = 500;
         if (var25.method1912(var53)) {
            double var8 = this.method140();
            if (!(var8 <= 5.0E-324)) {
               double var35 = MINECRAFTCLIENT.player.getY();
               double var67 = var8;
               double var10 = var35 - var67;
               if (!(var10 <= 0.01)) {
                  double var42 = var10;
                  double var76 = this.config1.getValue().floatValue();
                  if (!(var42 > var76)) {
                     ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
                     double var56 = MINECRAFTCLIENT.player.getX();
                     double var5 = var8;
                     double var88 = MINECRAFTCLIENT.player.getZ();
                     var46.setPosition(var56, var5, var88);
                     Manager10 var47 = Managers.manager10;
                     double var63 = MINECRAFTCLIENT.player.getVelocity().x * 0.05;
                     double var85 = MINECRAFTCLIENT.player.getVelocity().z * 0.05;
                     var47.method643(var63, var85);
                     Managers.manager10.setValue360(-0.1);
                     this.z.execute1919();
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickEvent(ClientPlayerEntityTickEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Object var19 = this.config2.getValue();
            STEPSHIFTEnum var3 = STEPSHIFTEnum.SHIFT;
            if (var19 == var3) {
               if (!MINECRAFTCLIENT.player.isRiding()
                  && !MINECRAFTCLIENT.player.isFallFlying()
                  && !MINECRAFTCLIENT.player.isHoldingOntoLadder()
                  && !MINECRAFTCLIENT.player.isInLava()
                  && !MINECRAFTCLIENT.player.isTouchingWater()
                  && !MINECRAFTCLIENT.player.input.jumping
                  && !MINECRAFTCLIENT.player.input.sneaking) {
                  if (Managers.manager9.method348(1000L)) {
                     Interface31 var46 = this.interface31;
                     Integer var89 = 1000;
                     if (var46.method1912(var89)
                        && !Speed.getSpeedModule1430().isFlag84()
                        && !LongJump.getLongJumpModule1405().isFlag84()
                        && !Flight.getFlightModule1387().isFlag84()) {
                        if (!PacketFly.getInstance().isFlag84()) {
                           double var12 = this.method138();
                           if (var12 > 0.01) {
                              double var62 = var12;
                              double var111 = this.config1.getValue().floatValue() + 0.01;
                              if (var62 <= var111) {
                                 if (MINECRAFTCLIENT.player.isOnGround()) {
                                    Manager10 var68 = Managers.manager10;
                                    double var95 = MINECRAFTCLIENT.player.getVelocity().x * 0.05;
                                    double var120 = MINECRAFTCLIENT.player.getVelocity().z * 0.05;
                                    var68.method643(var95, var120);
                                 }

                                 if (MINECRAFTCLIENT.player.getVelocity().y < 0.0 && this.flag && !MINECRAFTCLIENT.player.isOnGround()) {
                                    this.interface31.execute1919();
                                    var1.cancel();
                                    int var101 = this.config7.getValue();
                                    var1.setValue83(var101);
                                    this.flag12 = true;
                                    this.intVal = 0;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (!Flight.getFlightModule1387().isFlag84()) {
            if (!PacketFly.getInstance().isFlag84()) {
               if (this.flag12) {
                  Object var16 = this.config2.getValue();
                  STEPSHIFTEnum var3 = STEPSHIFTEnum.SHIFT;
                  if (var16 == var3) {
                     var1.setValue359(0.0);
                     var1.setValue361(0.0);
                     Managers.manager10.method643(0.0, 0.0);
                     int var32 = this.intVal + 1;
                     this.intVal = var32;
                     int var22 = this.intVal;
                     int var37 = this.config7.getValue();
                     if (var22 > var37) {
                        this.flag12 = false;
                        this.intVal = 0;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean isFlag415() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         if (MINECRAFTCLIENT.player.isRiding()) {
            return false;
         }

         if (MINECRAFTCLIENT.player.isFallFlying()) {
            return false;
         }

         if (MINECRAFTCLIENT.player.isSneaking()) {
            return false;
         }

         if (MINECRAFTCLIENT.player.isInsideWall()) {
            return false;
         }

         if (this.config10.getValue()) {
            if (MINECRAFTCLIENT.player.isTouchingWater()) {
               return false;
            }

            if (MINECRAFTCLIENT.player.isInLava()) {
               return false;
            }

            Manager9 var33 = Managers.manager9;
            long var2 = 1000L;
            boolean var34 = var33.method348(var2);
            if (!var34) {
               return false;
            }
         } else {
            Manager9 var63 = Managers.manager9;
            long var62 = 1000L;
            boolean var64 = var63.method348(var62);
            if (!var64) {
               return false;
            }
         }

         if (Speed.getSpeedModule1430().isFlag84() || LongJump.getLongJumpModule1405().isFlag84() || Flight.getFlightModule1387().isFlag84()) {
            return false;
         }

         if (PacketFly.getInstance().isFlag84()) {
            return false;
         }

         ClientWorld var44 = MINECRAFTCLIENT.world;
         BlockPos var61 = BlockPos.ofFloored(MINECRAFTCLIENT.player.getPos());
         BlockState var4 = var44.getBlockState(var61);
         return var4 == null ? true : !(var4.getBlock() instanceof BedBlock);
      } else {
         return false;
      }
   }

   private double method138() {
      Box var12 = MINECRAFTCLIENT.player.getBoundingBox();
      double var13 = 0.0;

      while (true) {
         double var19 = var13;
         double var40 = this.config1.getValue().floatValue() + 0.5;
         if (!(var19 < var40)) {
            return -1.0;
         }

         ClientWorld var25 = MINECRAFTCLIENT.world;
         ClientPlayerEntity var33 = MINECRAFTCLIENT.player;
         Box var42 = var12;
         double var46 = -var13;
         Box var43 = var42.offset(0.0, var46, 0.0);
         if (!var25.isSpaceEmpty(var33, var43)) {
            return var13;
         }

         var13 += 0.01;
      }
   }

   private double method139() {
      Box var13 = MINECRAFTCLIENT.player.getBoundingBox();
      double var64 = this.config1.getValue().floatValue();
      Box var14 = var13.stretch(0.0, var64, 0.0);
      double var38 = MINECRAFTCLIENT.player.getY();
      Box var8 = var14.withMaxY(var38);
      ClientWorld var17 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var41 = MINECRAFTCLIENT.player;
      Box var4 = var8;
      if (var17.isSpaceEmpty(var41, var4)) {
         return -1.0;
      }

      Double var51 = (double)MINECRAFTCLIENT.world.getBottomY();
      AtomicReference var19 = new AtomicReference<>(var51);
      AtomicReference var9 = var19;
      ClientWorld var21 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var43 = MINECRAFTCLIENT.player;
      Box var52 = var8;
      var21.getBlockCollisions(var43, var52).forEach(var1 -> {
         double var8x = (Double)var9.get();
         Axis var5 = Axis.Y;
         double var13x = var1.getMax(var5);
         Double var12 = Math.max(var8x, var13x);
         var9.set(var12);
      });
      double var25 = MINECRAFTCLIENT.player.getY();
      double var56 = (Double)var9.get();
      double var10 = var25 - var56;
      double var34;
      if (var10 > 0.001) {
         var34 = var10;
      } else {
         var34 = -1.0;
      }

      return var34;
   }

   private double method140() {
      Box var11 = MINECRAFTCLIENT.player.getBoundingBox();
      double var60 = this.config1.getValue().floatValue();
      Box var12 = var11.stretch(0.0, var60, 0.0);
      double var36 = MINECRAFTCLIENT.player.getY();
      Box var8 = var12.withMaxY(var36);
      ClientWorld var15 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var39 = MINECRAFTCLIENT.player;
      Box var4 = var8;
      if (var15.isSpaceEmpty(var39, var4)) {
         return 5.0E-324;
      }

      Double var49 = (double)MINECRAFTCLIENT.world.getBottomY();
      AtomicReference var19 = new AtomicReference<>(var49);
      AtomicReference var9 = var19;
      ClientWorld var21 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var41 = MINECRAFTCLIENT.player;
      Box var50 = var8;
      var21.getBlockCollisions(var41, var50).forEach(var1 -> {
         double var8x = (Double)var9.get();
         Axis var5 = Axis.Y;
         double var13 = var1.getMax(var5);
         Double var12x = Math.max(var8x, var13);
         var9.set(var12x);
      });
      double var26 = (Double)var9.get();
      double var54 = MINECRAFTCLIENT.world.getBottomY();
      double var32;
      if (var26 > var54) {
         var32 = (Double)var9.get();
      } else {
         var32 = 5.0E-324;
      }

      return var32;
   }

   private boolean isFlag764() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         Box var10 = MINECRAFTCLIENT.player.getBoundingBox();
         Vec3d var11 = var10.getCenter();
         double var12 = var10.minX;
         double var14 = var10.minZ;
         double var16 = var10.maxX;
         double var18 = var10.maxZ;
         HashMap<Vec3d, Vec3d> var45 = new HashMap<>();
         HashMap<Vec3d, Vec3d> var20 = var45;
         HashMap<Vec3d, Vec3d> var46 = var20;
         Vec3d var78 = var11;
         double var110 = var11.x;
         double var144 = var11.y - 1.0;
         double var176 = var11.z;
         Vec3d var2 = new Vec3d(var110, var144, var176);
         Object var47 = var46.put(var78, var2);
         HashMap<Vec3d, Vec3d> var48 = var20;
         double var95 = var12;
         double var123 = var11.y;
         double var6 = var14;
         Vec3d var79 = new Vec3d(var95, var123, var6);
         double var112 = var12;
         double var149 = var11.y - 1.0;
         double var180 = var14;
         Vec3d var91 = new Vec3d(var112, var149, var180);
         Object var49 = var48.put(var79, var91);
         HashMap<Vec3d, Vec3d> var50 = var20;
         double var97 = var16;
         double var126 = var11.y;
         double var167 = var14;
         Vec3d var80 = new Vec3d(var97, var126, var167);
         double var114 = var16;
         double var154 = var11.y - 1.0;
         double var184 = var14;
         Vec3d var92 = new Vec3d(var114, var154, var184);
         Object var51 = var50.put(var80, var92);
         HashMap<Vec3d, Vec3d> var52 = var20;
         double var99 = var12;
         double var129 = var11.y;
         double var169 = var18;
         Vec3d var81 = new Vec3d(var99, var129, var169);
         double var116 = var12;
         double var159 = var11.y - 1.0;
         double var188 = var18;
         Vec3d var93 = new Vec3d(var116, var159, var188);
         Object var53 = var52.put(var81, var93);
         HashMap<Vec3d, Vec3d> var54 = var20;
         double var101 = var16;
         double var132 = var11.y;
         double var171 = var18;
         Vec3d var82 = new Vec3d(var101, var132, var171);
         double var118 = var16;
         double var164 = var11.y - 1.0;
         double var192 = var18;
         Vec3d var94 = new Vec3d(var118, var164, var192);
         Object var55 = var54.put(var82, var94);

         for (Vec3d var22 : var20.keySet()) {
            ClientWorld var65 = MINECRAFTCLIENT.world;
            Vec3d var103 = var22;
            HashMap var120 = var20;
            Vec3d var134 = var22;
            Vec3d var122 = (Vec3d)var120.get(var134);
            ShapeType var135 = ShapeType.COLLIDER;
            FluidHandling var166 = FluidHandling.NONE;
            ClientPlayerEntity var174 = MINECRAFTCLIENT.player;
            RaycastContext var83 = new RaycastContext(var103, var122, var135, var166, var174);
            BlockHitResult var23 = var65.raycast(var83);
            if (var23 != null) {
               Type var69 = var23.getType();
               Type var84 = Type.BLOCK;
               if (var69 == var84) {
                  return false;
               }
            }
         }

         ClientWorld var72 = MINECRAFTCLIENT.world;
         double var87 = MINECRAFTCLIENT.player.getX();
         double var108 = MINECRAFTCLIENT.player.getY() - 1.0;
         double var140 = MINECRAFTCLIENT.player.getZ();
         BlockPos var89 = BlockPos.ofFloored(var87, var108, var140);
         BlockState var194 = var72.getBlockState(var89);
         boolean var77;
         if (var194 != null) {
            Block var76 = var194.getBlock();
            Block var90 = Blocks.AIR;
            if (var76 == var90) {
               var77 = true;
            } else {
               var77 = false;
            }
         } else {
            var77 = true;
         }

         return var77;
      } else {
         return false;
      }
   }
}
