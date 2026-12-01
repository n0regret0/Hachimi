package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.ANTILATENCYEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent2;
import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.PlayerMoveC2SPacketAccessor;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public class NoFall extends Toggle {
   Config<ANTILATENCYEnum> config1;
   Config<Integer> config2;
   Config<Boolean> config6;
   Config<Integer> config7;
   private double doubleVal;
   private int intVal;
   private double doubleVal8;
   private boolean flag;
   private boolean flag9;
   private boolean flag10;
   private int intVal11;

   public NoFall() {
      super("NoFall", "Prevents all fall damage", COMBATMISCEnum.MOVEMENT);
      ANTILATENCYEnum var59 = ANTILATENCYEnum.ANTI;
      ANTILATENCYEnum[] var72 = ANTILATENCYEnum.values();
      EnumConfig var33 = new EnumConfig<>("Mode", "The mode to prevent fall damage", var59, var72);
      Config var20 = this.register(var33);
      this.config1 = var20;
      Integer var63 = 0;
      Integer var75 = 3;
      Integer var82 = 20;
      NumberConfig var34 = new NumberConfig<>("FallDistance", "Min fall distance for triggering", var63, var75, var82);
      Config var22 = this.register(var34);
      this.config2 = var22;
      Boolean var67 = false;
      BooleanConfig var35 = new BooleanConfig("GroundSpoof", "More secure, but more lag", var67, () -> {
         Object var4 = this.config1.getValue();
         ANTILATENCYEnum var2 = ANTILATENCYEnum.GRIM_LATEST;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var24 = this.register(var35);
      this.config6 = var24;
      Integer var71 = 0;
      Integer var81 = 30;
      Integer var84 = 60;
      NumberConfig var36 = new NumberConfig<>("Timeout", "Anti fall failed time (tick)", var71, var81, var84, () -> {
         Object var4 = this.config1.getValue();
         ANTILATENCYEnum var2 = ANTILATENCYEnum.GRIM_LATEST;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var26 = this.register(var36);
      this.config7 = var26;
      this.doubleVal8 = 0.0;
      this.flag = false;
      this.flag9 = false;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void onDisable() {
      this.flag10 = false;
      this.intVal11 = 0;
      this.flag9 = false;
   }

   @EventListener(priority = -1)
   public void onEntityEvent(EntityEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Object var9 = this.config1.getValue();
         ANTILATENCYEnum var3 = ANTILATENCYEnum.GRIM_JUMP;
         if (var9 == var3) {
            if (!MINECRAFTCLIENT.player.isTouchingWater()) {
               if (!var1.isFlag86()) {
                  NoFall var17 = this;
                  float var31 = MINECRAFTCLIENT.player.fallDistance;
                  float var45 = this.config2.getValue().intValue();
                  int var40;
                  if (!(var31 > var45)) {
                     var40 = 0;
                  } else {
                     var40 = this.intVal11 + 1;
                     this.intVal11 = var40;
                  }

                  var17.intVal11 = var40;
               }

               if (var1.isFlag86() && this.intVal11 > 0 && !this.flag10) {
                  double var37 = var1.method139() + 10.0;
                  var1.setValue360(var37);
                  var1.cancel();
                  this.flag10 = true;
               }
            } else {
               this.intVal11 = 0;
               this.flag10 = false;
            }
         }
      }
   }

   @EventListener(priority = -100)
   public void onPlayerEntityTravelHeadEvent2(PlayerEntityTravelHeadEvent2 var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.flag9) {
            MINECRAFTCLIENT.player.input.movementSideways = 0.0F;
            MINECRAFTCLIENT.player.input.movementForward = 0.0F;
         }

         if (this.flag10) {
            StageEvent.EventStage var16 = var1.getStage();
            StageEvent.EventStage var22 = StageEvent.EventStage.POST;
            if (var16 == var22) {
               MINECRAFTCLIENT.player.input.jumping = true;
               this.flag10 = false;
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var12 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var12 == var3 && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Object var19 = this.config1.getValue();
            ANTILATENCYEnum var60 = ANTILATENCYEnum.GRIM_LATEST;
            if (var19 != var60) {
               if (this.isFlag415()) {
                  Object var46 = this.config1.getValue();
                  ANTILATENCYEnum var83 = ANTILATENCYEnum.LIMIT;
                  if (var46 == var83) {
                     RegistryKey var55 = MINECRAFTCLIENT.world.getRegistryKey();
                     RegistryKey var86 = World.NETHER;
                     if (var55 == var86) {
                        SingleplayerManager var59 = Managers.singleplayerManager;
                        double var101 = MINECRAFTCLIENT.player.getX();
                        double var120 = MINECRAFTCLIENT.player.getZ();
                        PositionAndOnGround var88 = new PositionAndOnGround(var101, 0.0, var120, true);
                        var59.setValue612(var88);
                     } else {
                        SingleplayerManager var56 = Managers.singleplayerManager;
                        PositionAndOnGround var87 = new PositionAndOnGround(0.0, 64.0, 0.0, true);
                        var56.setValue612(var87);
                     }

                     MINECRAFTCLIENT.player.onLanding();
                  } else {
                     Object var49 = this.config1.getValue();
                     ANTILATENCYEnum var84 = ANTILATENCYEnum.GRIM;
                     if (var49 == var84) {
                        SingleplayerManager var50 = Managers.singleplayerManager;
                        double var95 = MINECRAFTCLIENT.player.getX();
                        double var106 = MINECRAFTCLIENT.player.getY() + 1.0E-9;
                        double var114 = MINECRAFTCLIENT.player.getZ();
                        float var123 = MINECRAFTCLIENT.player.getYaw();
                        float var127 = MINECRAFTCLIENT.player.getPitch();
                        Full var85 = new Full(var95, var106, var114, var123, var127, false);
                        var50.setValue612(var85);
                        MINECRAFTCLIENT.player.onLanding();
                     }
                  }
               }
            } else if (!this.flag9) {
               NoFall var41 = this;
               double var81;
               if (!MINECRAFTCLIENT.player.isTouchingWater()) {
                  var81 = MINECRAFTCLIENT.player.fallDistance;
               } else {
                  var81 = 0.0;
               }

               var41.doubleVal8 = var81;
            } else {
               if (MINECRAFTCLIENT.player.isOnGround()) {
                  MINECRAFTCLIENT.player.jump();
                  double var63 = MINECRAFTCLIENT.player.getY();
                  this.doubleVal = var63;
               }

               int var66 = this.intVal + 1;
               this.intVal = var66;
               double var33 = MINECRAFTCLIENT.player.getY() - 1.0;
               double var92 = this.doubleVal;
               if (!(var33 > var92)) {
                  int var37 = this.intVal;
                  int var71 = this.config7.getValue();
                  if (var37 > var71) {
                     NoFall var38 = this;
                     boolean var72 = false;
                     var38.flag9 = var72;
                     NoFall var39 = this;
                     byte var73 = 0;
                     var39.intVal = var73;
                     NoFall var40 = this;
                     boolean var74 = true;
                     var40.flag = var74;
                     KeyBinding.updatePressedStates();
                  }
               } else {
                  NoFall var128 = this;
                  boolean var131 = false;
                  var128.flag9 = var131;
                  NoFall var129 = this;
                  byte var132 = 0;
                  var129.intVal = var132;
                  NoFall var130 = this;
                  boolean var133 = true;
                  var130.flag = var133;
                  KeyBinding.updatePressedStates();
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         label87: {
            label74: {
               Object var12 = this.config1.getValue();
               ANTILATENCYEnum var3 = ANTILATENCYEnum.GRIM_JUMP;
               if (var12 == var3 && var1.getPacket417() instanceof PlayerMoveC2SPacket) {
                  if (!this.flag10) {
                     NoFall var149 = this;
                     Config var150 = var149.config1;
                     Object var151 = var150.getValue();
                     ANTILATENCYEnum var152 = ANTILATENCYEnum.GRIM_LATEST;
                     if (var151 != var152) {
                        break label87;
                     }
                     break label74;
                  }

                  if (this.intVal11 == 0) {
                     var1.cancel();
                     return;
                  }
               }

               NoFall var21 = this;
               Config var22 = var21.config1;
               Object var23 = var22.getValue();
               ANTILATENCYEnum var92 = ANTILATENCYEnum.GRIM_LATEST;
               if (var23 != var92) {
                  break label87;
               }
            }

            if (var1.getPacket417() instanceof PlayerMoveC2SPacket var8 && !MINECRAFTCLIENT.player.isTouchingWater()) {
               if (!this.flag && var8.isOnGround()) {
                  double var38 = this.doubleVal8;
                  double var131 = this.config2.getValue().intValue();
                  if (var38 > var131) {
                     PlayerMoveC2SPacket var93 = var8;
                     double var134 = this.doubleVal;
                     double var94 = var93.getY(var134);
                     this.doubleVal = var94;
                     SingleplayerManager var42 = Managers.singleplayerManager;
                     ClientPlayerEntity var136 = MINECRAFTCLIENT.player;
                     Mode var6 = Mode.START_FALL_FLYING;
                     ClientCommandC2SPacket var96 = new ClientCommandC2SPacket(var136, var6);
                     var42.setValue613(var96);
                     if (!MINECRAFTCLIENT.player.isSneaking()) {
                        SingleplayerManager var46 = Managers.singleplayerManager;
                        ClientPlayerEntity var138 = MINECRAFTCLIENT.player;
                        Mode var143 = Mode.PRESS_SHIFT_KEY;
                        ClientCommandC2SPacket var97 = new ClientCommandC2SPacket(var138, var143);
                        var46.setValue612(var97);
                        SingleplayerManager var47 = Managers.singleplayerManager;
                        ClientPlayerEntity var140 = MINECRAFTCLIENT.player;
                        Mode var144 = Mode.RELEASE_SHIFT_KEY;
                        ClientCommandC2SPacket var98 = new ClientCommandC2SPacket(var140, var144);
                        var47.setValue612(var98);
                     }

                     this.flag9 = true;
                     if (this.config6.getValue()) {
                        ((PlayerMoveC2SPacketAccessor)(Object)var8).hookSetOnGround(false);
                     }

                     return;
                  }
               }

               boolean var102 = var8.isOnGround();
               this.flag = var102;
            }

            return;
         }

         if (this.isFlag415()) {
            if (var1.getPacket417() instanceof PlayerMoveC2SPacket var145) {
               Object var67 = this.config1.getValue();
               ANTILATENCYEnum var103 = ANTILATENCYEnum.PACKET;
               if (var67 == var103) {
                  ((PlayerMoveC2SPacketAccessor)(Object)var145).hookSetOnGround(true);
               } else {
                  Object var72 = this.config1.getValue();
                  ANTILATENCYEnum var105 = ANTILATENCYEnum.ANTI;
                  if (var72 == var105) {
                     PlayerMoveC2SPacket var87 = var145;
                     double var121 = MINECRAFTCLIENT.player.getY();
                     double var147 = var87.getY(var121);
                     PlayerMoveC2SPacketAccessor var91 = (PlayerMoveC2SPacketAccessor)(Object)var145;
                     double var125 = var147 + 0.10000000149011612;
                     var91.hookSetY(var125);
                  } else {
                     Object var75 = this.config1.getValue();
                     ANTILATENCYEnum var106 = ANTILATENCYEnum.STRICT;
                     if (var75 == var106 && this.isFlag87()) {
                        float var80 = MINECRAFTCLIENT.player.fallDistance;
                        float var112 = this.config2.getValue().intValue();
                        if (var80 >= var112) {
                           Managers.manager10.setValue360(0.0);
                           PlayerMoveC2SPacketAccessor var84 = (PlayerMoveC2SPacketAccessor)(Object)var145;
                           double var116 = this.doubleVal;
                           var84.hookSetY(var116);
                           MINECRAFTCLIENT.player.fallDistance = 0.0F;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public double method138() {
      int var9 = (int)Math.round(MINECRAFTCLIENT.player.getY());

      while (var9 > 0) {
         Box var10 = MINECRAFTCLIENT.player.getBoundingBox();
         double var36 = var10.minX;
         double var44 = var9 - 1.0;
         double var47 = var10.minZ;
         double var49 = var10.maxX;
         double var51 = var9;
         double var53 = var10.maxZ;
         Box var22 = new Box(var36, var44, var47, var49, var51, var53);
         Box var11 = var22;
         ClientWorld var24 = MINECRAFTCLIENT.world;
         Box var35 = var11;
         if (var24.isSpaceEmpty(var35)) {
            double var27 = var11.minY;
            double var40 = MINECRAFTCLIENT.player.getY();
            if (!(var27 > var40)) {
               return var9;
            }

            var9 += -1;
         } else {
            var9 += -1;
         }
      }

      return 0.0;
   }

   public boolean isFlag87() {
      double var16 = this.method138() - 0.1;
      this.doubleVal = var16;
      double var8 = MINECRAFTCLIENT.player.getY();
      double var18 = this.doubleVal;
      boolean var13;
      if (var8 - var18 < 3.0) {
         var13 = true;
      } else {
         var13 = false;
      }

      return var13;
   }

   private boolean isFlag415() {
      float var4 = MINECRAFTCLIENT.player.fallDistance;
      float var21 = this.config2.getValue().intValue();
      if (var4 > var21) {
         if (MINECRAFTCLIENT.player.isOnGround()) {
            return false;
         }

         if (!MINECRAFTCLIENT.player.isFallFlying() && !Flight.getFlightModule1387().isFlag84() && !PacketFly.getInstance().isFlag84()) {
            return true;
         }
      }

      return false;
   }
}
