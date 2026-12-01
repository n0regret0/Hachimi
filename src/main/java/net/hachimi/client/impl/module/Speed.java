package net.hachimi.client.impl.module;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.STRAFESTRAFESTRICTEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityOnPushOutOfBlocksEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.event.EntityStepCollisionEvent;
import net.hachimi.client.impl.event.LivingEntityPlayerAiStepEvent;
import net.hachimi.client.impl.event.PlayerEntityJumpPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper134;
import net.hachimi.client.util.Helper89;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity.AnimationStage;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockCollisionSpliterator;

public class Speed extends Toggle {
   private static Speed speedModule;
   Config<STRAFESTRAFESTRICTEnum> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   private double doubleVal;
   private double doubleVal10;
   private int intVal;
   private boolean flag;
   private Box box;
   private final Interface31 interface31;
   private boolean flag11;

   public Speed() {
      super("Speed", "Move faster", COMBATMISCEnum.MOVEMENT);
      STRAFESTRAFESTRICTEnum var75 = STRAFESTRAFESTRICTEnum.STRAFE;
      STRAFESTRAFESTRICTEnum[] var96 = STRAFESTRAFESTRICTEnum.values();
      EnumConfig var37 = new EnumConfig<>("Mode", "Speed mode", var75, var96);
      Config var22 = this.register(var37);
      this.config1 = var22;
      Float var79 = 0.0F;
      Float var99 = 1.0F;
      Float var112 = 10.0F;
      NumberConfig var38 = new NumberConfig<>("Speed", "The speed multiplier", var79, var99, var112, () -> {
         Object var4 = this.config1.getValue();
         STRAFESTRAFESTRICTEnum var2 = STRAFESTRAFESTRICTEnum.STRAFE_STRICT;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            STRAFESTRAFESTRICTEnum var10 = STRAFESTRAFESTRICTEnum.GRIM;
            if (var7 != var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var24 = this.register(var38);
      this.config2 = var24;
      Boolean var83 = false;
      BooleanConfig var39 = new BooleanConfig("Boost", "Boosts speed after nearby explosions", var83, () -> {
         Object var4 = this.config1.getValue();
         STRAFESTRAFESTRICTEnum var2 = STRAFESTRAFESTRICTEnum.STRAFE_STRICT;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config1.getValue();
            STRAFESTRAFESTRICTEnum var10 = STRAFESTRAFESTRICTEnum.STRAFE;
            if (var7 == var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = true;
         }

         return var9;
      });
      Config var26 = this.register(var39);
      this.config6 = var26;
      Boolean var87 = false;
      BooleanConfig var40 = new BooleanConfig("InLiquid", "Applies speed in water and lava", var87, () -> {
         Object var4 = this.config1.getValue();
         STRAFESTRAFESTRICTEnum var2 = STRAFESTRAFESTRICTEnum.GRIM;
         boolean var5;
         if (var4 != var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var28 = this.register(var40);
      this.config7 = var28;
      Boolean var91 = true;
      BooleanConfig var41 = new BooleanConfig("UseTimer", "Uses timer to increase acceleration", var91, () -> {
         Object var4 = this.config1.getValue();
         STRAFESTRAFESTRICTEnum var2 = STRAFESTRAFESTRICTEnum.GRIM;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var30 = this.register(var41);
      this.config8 = var30;
      Boolean var95 = true;
      BooleanConfig var42 = new BooleanConfig("PauseInBlocks", "Pauses speed while inside blocks", var95, () -> {
         Object var4 = this.config1.getValue();
         STRAFESTRAFESTRICTEnum var2 = STRAFESTRAFESTRICTEnum.GRIM;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var32 = this.register(var42);
      this.config9 = var32;
      this.intVal = 4;
      Helper98 var34 = new Helper98();
      this.interface31 = var34;
      speedModule = this;
   }

   public static Speed getSpeedModule1430() {
      return speedModule;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void execute54() {
      this.execute59();
      this.flag = false;
      boolean var16 = Timer.getTimerModule1346().isFlag84();
      this.flag11 = var16;
      if (this.config8.getValue() && !this.flag11 && this.isFlag769()) {
         Timer.getTimerModule1346().execute52();
      }
   }

   @Override
   public void onDisable() {
      this.execute59();
      if (Timer.getTimerModule1346().isFlag84()) {
         Timer.getTimerModule1346().execute59();
         if (!this.flag11) {
            Timer.getTimerModule1346().execute53();
         }
      }
   }

   public void execute59() {
      this.doubleVal10 = 0.0;
      this.doubleVal = 0.0;
      this.intVal = 4;
   }

   @EventListener(priority = 100)
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (Managers.manager12.method619(10L)) {
            StageEvent.EventStage var18 = var1.getStage();
            StageEvent.EventStage var39 = StageEvent.EventStage.POST;
            if (var18 == var39) {
               Object var37 = this.config1.getValue();
               STRAFESTRAFESTRICTEnum var51 = STRAFESTRAFESTRICTEnum.GRIM;
               if (var37 == var51) {
                  Box var54 = MINECRAFTCLIENT.player.getBoundingBox();
                  this.box = var54;
               }
            } else {
               if (!Helper106.isFlag86()) {
                  this.intVal = 4;
                  this.doubleVal = 0.0;
               }

               double var24 = MINECRAFTCLIENT.player.getX();
               double var56 = MINECRAFTCLIENT.player.prevX;
               double var10 = var24 - var56;
               double var30 = MINECRAFTCLIENT.player.getZ();
               double var60 = MINECRAFTCLIENT.player.prevZ;
               double var12 = var30 - var60;
               double var43 = var10;
               double var6 = var10;
               double var45 = var43 * var6;
               double var62 = var12;
               double var8 = var12;
               double var64 = var62 * var8;
               double var49 = Math.sqrt(var45 + var64);
               this.doubleVal10 = var49;
            }
         }
      }
   }

   @EventListener
   public void onLivingEntityPlayerAiStepEvent(LivingEntityPlayerAiStepEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Object var17 = this.config1.getValue();
         STRAFESTRAFESTRICTEnum var3 = STRAFESTRAFESTRICTEnum.STRAFE_STRICT;
         if (var17 == var3) {
            if (!this.isFlag767()) {
               MINECRAFTCLIENT.player.setSprinting(true);
            }

            if (!this.getBoolean814() && Helper106.isFlag86()) {
               if (MINECRAFTCLIENT.player.groundCollision) {
                  float var30 = MINECRAFTCLIENT.player.getYaw();
                  Input var60 = MINECRAFTCLIENT.player.input;
                  double[] var10 = Helper106.method1940(var30, var60, 1.0);
                  double var33 = var10[1];
                  double var72 = var10[0];
                  float var12 = (float)Math.toRadians((float)(Math.toDegrees(Math.atan2(var33, var72)) - 90.0));
                  Vec3d var13 = MINECRAFTCLIENT.player.getVelocity();
                  ClientPlayerEntity var52 = MINECRAFTCLIENT.player;
                  double var63 = var13.x;
                  double var7 = Helper106.method138();
                  double var79 = 0.4 + var7;
                  double var84 = var13.z;
                  var52.setVelocity(var63, var79, var84);
                  ClientPlayerEntity var54 = MINECRAFTCLIENT.player;
                  double var68 = MathHelper.sin(var12) * 0.2F;
                  double var89 = MathHelper.cos(var12) * 0.2F;
                  var54.addVelocity(var68, 0.0, var89);
                  MINECRAFTCLIENT.player.setSprinting(true);
               }
            }
         }
      }
   }

   @EventListener
   public void onPlayerEntityJumpPreEvent(PlayerEntityJumpPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            Object var9 = this.config1.getValue();
            STRAFESTRAFESTRICTEnum var14 = STRAFESTRAFESTRICTEnum.STRAFE_STRICT;
            if (var9 == var14 && Helper106.isFlag86() && !this.isFlag767()) {
               var1.cancel();
            }
         }
      }
   }

   @EventListener
   public void onEntityStepCollisionEvent(EntityStepCollisionEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         StageEvent.EventStage var8 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var8 == var3 && MINECRAFTCLIENT.player.isOnGround() && var1.method137() > 0.6) {
            this.flag = true;
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityOnPushOutOfBlocksEvent(ClientPlayerEntityOnPushOutOfBlocksEvent var1) {
      Object var5 = this.config1.getValue();
      STRAFESTRAFESTRICTEnum var3 = STRAFESTRAFESTRICTEnum.GRIM;
      if (var5 == var3) {
         var1.cancel();
      }
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         MovementType var8 = var1.getMovementType383();
         MovementType var3 = MovementType.SELF;
         if (var8 == var3) {
            if (Managers.manager12.method619(10L)) {
               if (this.flag) {
                  this.flag = false;
               } else {
                  switch ((STRAFESTRAFESTRICTEnum)this.config1.getValue()) {
                     case STRAFE:
                        this.setValue1388(var1);
                        break;
                     case STRAFE_STRICT:
                        this.setValue1389(var1);
                        break;
                     case VANILLA:
                        this.setValue1433(var1);
                        break;
                     case GRIM:
                        this.setValue1434(var1);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket) {
               this.execute59();
            } else if (var1.getPacket417() instanceof ExplosionS2CPacket var8) {
               if (!Helper106.isFlag86() || !Managers.manager12.method348(500L)) {
                  return;
               }

               if (!this.config6.getValue()) {
                  return;
               }

               double var56 = var8.getX();
               double var63 = var8.getY();
               double var65 = var8.getZ();
               Vec3d var35 = new Vec3d(var56, var63, var65);
               Vec3d var67 = var35;
               ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
               Vec3d var54 = var67;
               double var10 = ErrorInHashHelper3.method2152(var37, var54, false);
               ClientPlayerEntity var41 = MINECRAFTCLIENT.player;
               Vec3d var55 = var67;
               if (Math.sqrt(var41.squaredDistanceTo(var55)) > 6.0) {
                  return;
               }

               if (var10 < 4.0) {
                  return;
               }

               this.interface31.execute1919();
            }
         }
      }
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      Config var4 = var1.getConfig97();
      Config var24 = this.config8;
      if (var4 == var24) {
         StageEvent.EventStage var6 = var1.getStage();
         StageEvent.EventStage var25 = StageEvent.EventStage.POST;
         if (var6 == var25 && this.isFlag769()) {
            if (this.config8.getValue()) {
               boolean var27 = Timer.getTimerModule1346().isFlag84();
               this.flag11 = var27;
               if (!this.flag11) {
                  Timer.getTimerModule1346().execute52();
               }
            } else if (Timer.getTimerModule1346().isFlag84()) {
               Timer.getTimerModule1346().execute59();
               if (!this.flag11) {
                  Timer.getTimerModule1346().execute53();
               }
            }
         }
      }
   }

   private void setValue1388(ClientPlayerEntityMoveEvent var1) {
      if (!this.isFlag415() && !this.isFlag764() && !this.isFlag765() && !MINECRAFTCLIENT.player.isFallFlying() && !MINECRAFTCLIENT.player.isSpectator()) {
         if (!LongJump.getLongJumpModule1405().isFlag84()) {
            double var15 = var1.method139();
            if (this.config8.getValue()) {
               Timer var47 = Timer.getTimerModule1346();
               float var150;
               if (Managers.manager12.method348(250L)) {
                  var150 = 1.0888F;
               } else {
                  var150 = 1.0F;
               }

               var47.setValue358(var150);
            }

            Interface31 var49 = this.interface31;
            Long var112 = 1000L;
            float var56;
            if (!var49.method1912(var112)) {
               if (this.config6.getValue()) {
                  var56 = 1.2F;
               } else {
                  var56 = 1.0F;
               }
            } else {
               var56 = 1.0F;
            }

            double var18;
            boolean var20;
            label92: {
               label105: {
                  label90: {
                     label106: {
                        float var17 = var56;
                        double var157 = this.config2.getValue().floatValue();
                        double var59 = 0.2873 * var157;
                        double var160 = var17;
                        var18 = var59 * var160;
                        var20 = Helper106.isFlag86();
                        if (this.intVal == 1) {
                           if (var20) {
                              double var7 = var18;
                              double var168 = Helper106.method1943(false, var7);
                              double var118 = 1.35 * var168 - 0.01;
                              this.doubleVal = var118;
                              break label92;
                           }

                           Speed var86 = this;
                           int var87 = var86.intVal;
                           byte var133 = 2;
                           if (var87 != var133) {
                              break label106;
                           }
                        } else {
                           Speed var200 = this;
                           int var201 = var200.intVal;
                           byte var206 = 2;
                           if (var201 != var206) {
                              break label106;
                           }
                        }

                        if (var20 && MINECRAFTCLIENT.player.groundCollision) {
                           double var166 = Helper106.method138();
                           var15 = 0.42 + var166;
                           double var148 = this.doubleVal * 1.535;
                           this.doubleVal = var148;
                           break label92;
                        }

                        Speed var92 = this;
                        int var93 = var92.intVal;
                        byte var134 = 3;
                        if (var93 == var134) {
                           break label105;
                        }
                        break label90;
                     }

                     Speed var202 = this;
                     int var203 = var202.intVal;
                     byte var207 = 3;
                     if (var203 == var207) {
                        break label105;
                     }
                  }

                  label107: {
                     if (!this.isFlag87()) {
                        if (!MINECRAFTCLIENT.player.verticalCollision) {
                           break label107;
                        }

                        Speed var99 = this;
                        int var100 = var99.intVal;
                        if (var100 <= 0) {
                           break label107;
                        }
                     } else {
                        Speed var204 = this;
                        int var205 = var204.intVal;
                        if (var205 <= 0) {
                           break label107;
                        }
                     }

                     Speed var101 = this;
                     byte var151;
                     if (var20) {
                        var151 = 1;
                     } else {
                        var151 = 0;
                     }

                     var101.intVal = var151;
                  }

                  double var137 = this.doubleVal10;
                  double var180 = this.doubleVal10 / 159.0;
                  double var139 = var137 - var180;
                  this.doubleVal = var139;
                  break label92;
               }

               double var142 = this.doubleVal10;
               double var193 = this.doubleVal10;
               double var13 = var18;
               double var198 = Helper106.method1943(true, var13);
               double var195 = var193 - var198;
               double var184 = 0.6600000262260437 * var195;
               double var144 = var142 - var184;
               this.doubleVal = var144;
            }

            double var121 = this.doubleVal;
            double var188 = var18;
            double var173 = Helper106.method1943(false, var188);
            double var123 = Math.max(var121, var173);
            this.doubleVal = var123;
            double var21 = 0.0;
            double var23 = 0.0;
            if (var20) {
               float var74 = Helper106.method137();
               Input var127 = MINECRAFTCLIENT.player.input;
               double var163 = this.doubleVal;
               double[] var25 = Helper106.method1940(var74, var127, var163);
               var21 = var25[0];
               var23 = var25[1];
            }

            double var175 = var21;
            double var9 = var15;
            double var11 = var23;
            Vec3d var130 = new Vec3d(var175, var9, var11);
            var1.setValue362(var130);
            var1.cancel();
            if (var20) {
               int var132 = this.intVal + 1;
               this.intVal = var132;
            }
         }
      }
   }

   private void setValue1389(ClientPlayerEntityMoveEvent var1) {
      if (!this.getBoolean814()) {
         if (this.config8.getValue()) {
            Timer var15 = Timer.getTimerModule1346();
            float var33;
            if (Managers.manager12.method348(250L)) {
               var33 = 1.0888F;
            } else {
               var33 = 1.0F;
            }

            var15.setValue358(var33);
         }

         if (!Helper106.isFlag86()) {
            var1.setValue359(0.0);
            var1.setValue361(0.0);
            var1.cancel();
         } else {
            double var7 = Helper106.method1944(false);
            if (Managers.manager12.method348(500L)) {
               double var22 = var7;
               double var43 = var1.method138();
               double var47 = var1.method140();
               double var45 = Math.hypot(var43, var47);
               var7 = Math.max(var22, var45);
            }

            double var36 = var7;
            double[] var27 = Helper106.method1941(var1, var36);
            var1.cancel();
         }
      }
   }

   private void setValue1433(ClientPlayerEntityMoveEvent var1) {
      if (!this.isFlag415() && !this.isFlag764()) {
         if (!MINECRAFTCLIENT.player.isFallFlying()) {
            double var20 = this.config2.getValue().floatValue();
            double var14 = Helper106.method1943(false, var20);
            double[] var12 = Helper106.method1941(var1, var14);
            var1.cancel();
         }
      }
   }

   private void setValue1434(ClientPlayerEntityMoveEvent var1) {
      if (this.box != null && Helper106.isFlag86()) {
         if (Managers.manager12.method348(100L)) {
            boolean var10 = Managers.singleplayerManager.isFlag87();
            int var11 = 0;

            for (BlockEntity var13 : Helper134.getList522()) {
               if (var13 instanceof ShulkerBoxBlockEntity var14) {
                  Box var15 = this.box.expand(0.5);
                  BlockPos var16 = var13.getPos();
                  ShulkerBoxBlockEntity var41 = var14;
                  BlockState var82 = Blocks.SHULKER_BOX.getDefaultState();
                  Box var42 = var41.getBoundingBox(var82);
                  BlockPos var83 = var16;
                  Box var17 = var42.offset(var83);
                  Box var44 = var15;
                  Box var84 = var17;
                  if (var44.intersects(var84)) {
                     AnimationStage var47 = var14.getAnimationStage();
                     AnimationStage var85 = AnimationStage.CLOSED;
                     if (var47 != var85 && !var10) {
                        var11 += 4;
                     }
                  }
               }
            }

            float var50;
            if (var10) {
               var50 = 0.06F;
            } else {
               var50 = 0.08F;
            }

            float var102 = var50;

            for (Entity var106 : MINECRAFTCLIENT.world.getEntities()) {
               if (!(var106 instanceof Helper89)) {
                  Entity var72 = var106;
                  ClientPlayerEntity var91 = MINECRAFTCLIENT.player;
                  if (var72 != var91 && var106.isPushable()) {
                     Entity var92 = var106;
                     boolean var97 = var10;
                     if (this.method1435(var92, var97)) {
                        if (var106 instanceof BoatEntity) {
                           var11 += 4;
                        }

                        var11++;
                     }
                  }
               }
            }

            if (var11 != 0) {
               Vec3d var104 = var1.getVec3d349();
               Vec3d var105 = var104.normalize();
               double var93 = var105.x;
               double var100 = var105.z;
               Vec3d var62 = new Vec3d(var93, 0.0, var100);
               Vec3d var107 = var62;
               float var63 = var102;
               float var87 = var11;
               float var108 = var63 * var87;
               Vec3d var88 = var104;
               Vec3d var95 = var107;
               double var98 = var108;
               Vec3d var96 = var95.multiply(var98);
               Vec3d var89 = var88.add(var96);
               var1.setValue362(var89);
               var1.cancel();
            }
         }
      }
   }

   private boolean method1435(Entity var1, boolean var2) {
      Box var10 = var1.getBoundingBox();
      Box var20;
      if (var2) {
         var20 = this.box.expand(0.4000000059604645, 0.20000000298023224, 0.4000000059604645);
      } else {
         var20 = this.box.expand(1.0);
      }

      Box var11 = var20;
      Box var16 = var10;
      Box var21 = var11;
      return var16.intersects(var21);
   }

   private boolean isFlag87() {
      Box var9 = MINECRAFTCLIENT.player.getBoundingBox();
      ClientWorld var13 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var16 = MINECRAFTCLIENT.player;
      Box var3 = var9;
      double var20 = MINECRAFTCLIENT.player.getVelocity().y;
      Box var17 = var3.offset(0.0, var20, 0.0);
      boolean var15;
      if (!var13.isSpaceEmpty(var16, var17)) {
         var15 = true;
      } else {
         var15 = false;
      }

      return var15;
   }

   public boolean isFlag415() {
      if (!this.config9.getValue()) {
         return false;
      }

      Box var13 = MINECRAFTCLIENT.player.getBoundingBox();
      BlockPos var14 = MINECRAFTCLIENT.player.getBlockPos();
      double var42 = var14.getX();
      double var47 = var13.minY;
      double var51 = var14.getZ();
      double var57 = var14.getX() + 1.0;
      double var60 = var13.maxY;
      double var65 = var14.getZ() + 1.0;
      Box var28 = new Box(var42, var47, var51, var57, var60, var65);
      Box var15 = var28.contract(1.0E-7);
      ClientWorld var45 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
      Box var49 = var15;
      BlockCollisionSpliterator var30 = new BlockCollisionSpliterator<>(var45, var46, var49, true, (var0, var1) -> var1);
      BlockCollisionSpliterator var16 = var30;

      while (var16.hasNext()) {
         if (!((VoxelShape)var16.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public boolean isFlag764() {
      if (!MINECRAFTCLIENT.player.isTouchingWater()) {
         if (!MINECRAFTCLIENT.player.isInLava()) {
            return false;
         }

         Speed var7 = this;
         Config var8 = var7.config7;
         Object var9 = var8.getValue();
         Boolean var10 = (Boolean)var9;
         boolean var11 = var10;
         if (!var11) {
            return true;
         }
      } else {
         Speed var13 = this;
         Config var14 = var13.config7;
         Object var15 = var14.getValue();
         Boolean var16 = (Boolean)var15;
         boolean var17 = var16;
         if (!var17) {
            return true;
         }
      }

      return false;
   }

   private boolean isFlag765() {
      if (!MINECRAFTCLIENT.player.isCreative()) {
         if (MINECRAFTCLIENT.player.isSpectator()) {
            return false;
         }

         boolean var13;
         if (MINECRAFTCLIENT.player.getHungerManager().getFoodLevel() <= 6) {
            var13 = true;
         } else {
            var13 = false;
         }

         return var13;
      } else {
         return false;
      }
   }

   private boolean getBoolean814() {
      boolean var15;
      if (this.isFlag415() || this.isFlag764() || this.isFlag765() || MINECRAFTCLIENT.player.isFallFlying() || MINECRAFTCLIENT.player.isSpectator()) {
         var15 = true;
      } else if (LongJump.getLongJumpModule1405().isFlag84()) {
         var15 = true;
      } else {
         var15 = false;
      }

      return var15;
   }

   public boolean isFlag767() {
      boolean var17;
      if (MINECRAFTCLIENT.player == null
         || MINECRAFTCLIENT.world == null
         || this.isFlag415()
         || this.isFlag764()
         || this.isFlag765()
         || MINECRAFTCLIENT.player.isFallFlying()) {
         var17 = true;
      } else if (MINECRAFTCLIENT.player.isSpectator()) {
         var17 = true;
      } else {
         var17 = false;
      }

      return var17;
   }

   public Vec2f method1436(float var1) {
      if (!Helper106.isFlag86()) {
         return Vec2f.ZERO;
      }

      float var9 = Helper106.method137();
      Input var13 = MINECRAFTCLIENT.player.input;
      double var14 = var1;
      double[] var7 = Helper106.method1940(var9, var13, var14);
      float var19 = (float)var7[0];
      float var23 = (float)var7[1];
      return new Vec2f(var19, var23);
   }

   public Vec2f method1437(float var1) {
      float var10;
      float var11;
      label21: {
         var10 = MINECRAFTCLIENT.player.input.movementForward;
         var11 = MINECRAFTCLIENT.player.input.movementSideways;
         if (var10 == 0.0F) {
            if (var11 == 0.0F) {
               return Vec2f.ZERO;
            }

            float var24 = var10;
            float var34 = 0.0F;
            float var117;
            int var25 = (var117 = var24 - var34) == 0.0F ? 0 : (var117 < 0.0F ? -1 : 1);
            if (var25 == 0) {
               break label21;
            }
         } else {
            float var114 = var10;
            float var116 = 0.0F;
            float var118;
            int var115 = (var118 = var114 - var116) == 0.0F ? 0 : (var118 < 0.0F ? -1 : 1);
            if (var115 == 0) {
               break label21;
            }
         }

         if (var11 != 0.0F) {
            float var28 = var10;
            float var40 = (float)Math.sin(0.7853981633974483);
            var10 = var28 * var40;
            float var30 = var11;
            float var45 = (float)Math.cos(0.7853981633974483);
            var11 = var30 * var45;
         }
      }

      double var47 = var10 * var1;
      double var71 = -Math.sin(Math.toRadians(MINECRAFTCLIENT.player.getYaw()));
      double var49 = var47 * var71;
      double var75 = var11 * var1;
      double var101 = Math.cos(Math.toRadians(MINECRAFTCLIENT.player.getYaw()));
      double var77 = var75 * var101;
      float var53 = (float)(var49 + var77);
      double var56 = var10 * var1;
      double var87 = Math.cos(Math.toRadians(MINECRAFTCLIENT.player.getYaw()));
      double var58 = var56 * var87;
      double var91 = var11 * var1;
      double var112 = -Math.sin(Math.toRadians(MINECRAFTCLIENT.player.getYaw()));
      double var93 = var91 * var112;
      float var62 = (float)(var58 - var93);
      return new Vec2f(var53, var62);
   }

   public void execute60() {
      boolean var4;
      if (!this.flag11) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.flag11 = var4;
   }

   public boolean isFlag768() {
      boolean var8;
      if (this.isFlag84()) {
         if (this.config8.getValue()) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public void execute61() {
      this.execute59();
   }

   public boolean isFlag769() {
      Object var4 = this.config1.getValue();
      STRAFESTRAFESTRICTEnum var2 = STRAFESTRAFESTRICTEnum.STRAFE;
      boolean var8;
      if (var4 != var2) {
         Object var7 = this.config1.getValue();
         STRAFESTRAFESTRICTEnum var9 = STRAFESTRAFESTRICTEnum.STRAFE_STRICT;
         if (var7 == var9) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = true;
      }

      return var8;
   }
}
