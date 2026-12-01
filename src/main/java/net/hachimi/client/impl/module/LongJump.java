package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NORMALGLIDEEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.event.EntityGetPoseHookEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager10;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ElytraItem;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class LongJump extends Toggle {
   private static LongJump longJumpModule;
   Config<NORMALGLIDEEnum> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   private int intVal;
   private double doubleVal;
   private double doubleVal8;
   private int intVal9;
   private int intVal10;
   private static final String a = "Error in hash";

   public LongJump() {
      super("LongJump", "Allows the player to jump farther", COMBATMISCEnum.MOVEMENT);
      NORMALGLIDEEnum var53 = NORMALGLIDEEnum.NORMAL;
      NORMALGLIDEEnum[] var66 = NORMALGLIDEEnum.values();
      EnumConfig var27 = new EnumConfig<>("Mode", "The mode for long jump", var53, var66);
      Config var18 = this.register(var27);
      this.config1 = var18;
      Float var57 = 0.1F;
      Float var69 = 4.5F;
      Float var74 = 10.0F;
      NumberConfig var28 = new NumberConfig<>("Boost", "The jump boost speed", var57, var69, var74, () -> {
         Object var4 = this.config1.getValue();
         NORMALGLIDEEnum var2 = NORMALGLIDEEnum.NORMAL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var20 = this.register(var28);
      this.config2 = var20;
      Boolean var61 = false;
      BooleanConfig var29 = new BooleanConfig("VanillaBoost", "Uses vanilla elytra boost", var61, () -> {
         Object var4 = this.config1.getValue();
         NORMALGLIDEEnum var2 = NORMALGLIDEEnum.GRIM;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var22 = this.register(var29);
      this.config6 = var22;
      Boolean var65 = true;
      BooleanConfig var30 = new BooleanConfig("AutoDisable", "Automatically disables when rubberband is detected", var65);
      Config var24 = this.register(var30);
      this.config7 = var24;
      longJumpModule = this;
   }

   public static LongJump getLongJumpModule1405() {
      return longJumpModule;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void execute54() {
      this.intVal10 = 0;
   }

   @Override
   public void onDisable() {
      this.intVal = 0;
      this.doubleVal = 0.0;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         StageEvent.EventStage var30 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
         if (var30 == var3) {
            double var33 = MINECRAFTCLIENT.player.getX();
            double var179 = MINECRAFTCLIENT.player.prevX;
            double var14 = var33 - var179;
            double var39 = MINECRAFTCLIENT.player.getZ();
            double var183 = MINECRAFTCLIENT.player.prevZ;
            double var16 = var39 - var183;
            double var145 = var14;
            double var5 = var14;
            double var147 = var145 * var5;
            double var229 = var16;
            double var8 = var16;
            double var231 = var229 * var8;
            double var151 = Math.sqrt(var147 + var231);
            this.doubleVal = var151;
            Object var46 = this.config1.getValue();
            NORMALGLIDEEnum var153 = NORMALGLIDEEnum.GRIM;
            if (var46 == var153) {
               Box var18 = MINECRAFTCLIENT.player.getBoundingBox();
               boolean var19 = false;
               double var20 = 0.0;

               while (true) {
                  if (!(var20 < 2.0)) {
                     boolean var266 = var19;
                     if (!var266) {
                        return;
                     }
                     break;
                  }

                  ClientWorld var57 = MINECRAFTCLIENT.world;
                  ClientPlayerEntity var155 = MINECRAFTCLIENT.player;
                  Box var187 = var18;
                  double var257 = -var20;
                  Box var188 = var187.offset(0.0, var257, 0.0);
                  if (!var57.isSpaceEmpty(var155, var188)) {
                     var19 = true;
                     boolean var60 = var19;
                     if (!var60) {
                        return;
                     }
                     break;
                  }

                  var20 += 0.01;
               }

               int var262 = -1;
               int var22 = 0;

               while (true) {
                  if (var22 >= 36) {
                     int var267 = var262;
                     byte var268 = -1;
                     if (var267 == var268) {
                        return;
                     }
                     break;
                  }

                  PlayerInventory var66 = MINECRAFTCLIENT.player.getInventory();
                  int var157 = var22;
                  if (var66.getStack(var157).getItem() instanceof ElytraItem) {
                     var262 = var22;
                     int var72 = var262;
                     byte var158 = -1;
                     if (var72 == var158) {
                        return;
                     }
                     break;
                  }

                  var22++;
               }

               if (MINECRAFTCLIENT.player.isOnGround()) {
                  MINECRAFTCLIENT.player.jump();
               } else if (MINECRAFTCLIENT.player.getVelocity().y < 0.0 && !MINECRAFTCLIENT.player.isFallFlying()) {
                  Manager6 var85 = Managers.manager6;
                  int var160;
                  if (var262 < 9) {
                     var160 = var262 + 36;
                  } else {
                     var160 = var262;
                  }

                  SlotActionType var235 = SlotActionType.PICKUP;
                  int var86 = var85.method629(var160, 0, var235);
                  Manager6 var87 = Managers.manager6;
                  SlotActionType var236 = SlotActionType.PICKUP;
                  int var88 = var87.method629(6, 0, var236);
                  Manager6 var89 = Managers.manager6;
                  int var177;
                  if (var262 < 9) {
                     var177 = var262 + 36;
                  } else {
                     var177 = var262;
                  }

                  SlotActionType var237 = SlotActionType.PICKUP;
                  int var90 = var89.method629(var177, 0, var237);
                  SingleplayerManager var91 = Managers.singleplayerManager;
                  ClientPlayerEntity var239 = MINECRAFTCLIENT.player;
                  Mode var7 = Mode.START_FALL_FLYING;
                  ClientCommandC2SPacket var163 = new ClientCommandC2SPacket(var239, var7);
                  var91.setValue612(var163);
                  MINECRAFTCLIENT.player.startFallFlying();
                  Manager6 var94 = Managers.manager6;
                  SlotActionType var240 = SlotActionType.PICKUP;
                  int var95 = var94.method629(6, 0, var240);
                  Manager6 var96 = Managers.manager6;
                  int var174;
                  if (var262 < 9) {
                     var174 = var262 + 36;
                  } else {
                     var174 = var262;
                  }

                  SlotActionType var241 = SlotActionType.PICKUP;
                  int var97 = var96.method629(var174, 0, var241);
                  Manager6 var98 = Managers.manager6;
                  SlotActionType var242 = SlotActionType.PICKUP;
                  int var99 = var98.method629(6, 0, var242);
               }

               if (this.config6.getValue()) {
                  if (!MINECRAFTCLIENT.player.isFallFlying() || MINECRAFTCLIENT.player.isTouchingWater() || MINECRAFTCLIENT.player.isInLava()) {
                     return;
                  }

                  if (MINECRAFTCLIENT.player.getHungerManager().getFoodLevel() <= 6.0F) {
                     return;
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y < 0.0) {
                     double var210 = Math.cos(Math.toRadians(MINECRAFTCLIENT.player.getYaw() + 90.0F));
                     double var263 = 0.014000000432133675 * var210;
                     double var220 = Math.sin(Math.toRadians(MINECRAFTCLIENT.player.getYaw() + 90.0F));
                     double var24 = 0.014000000432133675 * var220;
                     double var222 = var263;
                     double var10 = var24;
                     Vec3d var134 = new Vec3d(var222, 0.0, var10);
                     Vec3d var26 = var134;
                     Vec3d var27 = MINECRAFTCLIENT.player.getVelocity();
                     Manager10 var138 = Managers.manager10;
                     double var169 = var27.x;
                     double var246 = var26.x;
                     double var171 = var169 + var246;
                     double var249 = var27.z;
                     double var260 = var26.z;
                     double var251 = var249 + var260;
                     var138.method643(var171, var251);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onEntityGetPoseHookEvent(EntityGetPoseHookEvent var1) {
      Object var5 = this.config1.getValue();
      NORMALGLIDEEnum var3 = NORMALGLIDEEnum.GRIM;
      if (var5 == var3) {
         Entity var7 = var1.getEntity350();
         ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
         if (var7 == var10) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      Object var23 = this.config1.getValue();
      NORMALGLIDEEnum var3 = NORMALGLIDEEnum.NORMAL;
      if (var23 == var3) {
         if (MINECRAFTCLIENT.player == null
            || MINECRAFTCLIENT.world == null
            || Flight.getFlightModule1387().isFlag84()
            || Disabler.getDisablerModule1260().isFlag765()
            || PacketFly.getInstance().isFlag84()) {
            return;
         }

         if (!Helper106.isFlag84()) {
            return;
         }

         double var15 = 1.0;
         double var17 = 1.0;
         ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
         RegistryEntry var103 = StatusEffects.SPEED;
         if (var40.hasStatusEffect(var103)) {
            ClientPlayerEntity var43 = MINECRAFTCLIENT.player;
            RegistryEntry var104 = StatusEffects.SPEED;
            double var195 = var43.getStatusEffect(var104).getAmplifier() + 1.0;
            double var161 = 0.2 * var195;
            var15 = 1.0 + var161;
         }

         ClientPlayerEntity var53 = MINECRAFTCLIENT.player;
         RegistryEntry var105 = StatusEffects.SLOWNESS;
         if (var53.hasStatusEffect(var105)) {
            ClientPlayerEntity var56 = MINECRAFTCLIENT.player;
            RegistryEntry var106 = StatusEffects.SLOWNESS;
            double var199 = var56.getStatusEffect(var106).getAmplifier() + 1.0;
            double var165 = 0.2 * var199;
            var17 = 1.0 + var165;
         }

         double var167 = var15;
         double var67 = 0.2872999906539917 * var167;
         double var169 = var17;
         double var213 = var67 / var169;
         if (this.intVal == 0) {
            this.intVal = 1;
            double var113 = this.config2.getValue().floatValue();
            double var6 = var213;
            double var117 = var113 * var6 - 0.01;
            this.doubleVal8 = var117;
         } else if (this.intVal == 1) {
            this.intVal = 2;
            Managers.manager10.setValue360(0.42);
            var1.setValue360(0.42);
            double var144 = this.doubleVal8 * 2.149;
            this.doubleVal8 = var144;
         } else if (this.intVal == 2) {
            this.intVal = 3;
            double var172 = this.doubleVal;
            double var201 = var213;
            double var174 = var172 - var201;
            double var215 = 0.66 * var174;
            double var149 = this.doubleVal;
            double var186 = var215;
            double var151 = var149 - var186;
            this.doubleVal8 = var151;
         } else {
            ClientWorld var96 = MINECRAFTCLIENT.world;
            ClientPlayerEntity var154 = MINECRAFTCLIENT.player;
            Box var178 = MINECRAFTCLIENT.player.getBoundingBox();
            double var205 = MINECRAFTCLIENT.player.getVelocity().getY();
            Box var179 = var178.offset(0.0, var205, 0.0);
            if (var96.isSpaceEmpty(var154, var179)) {
               if (MINECRAFTCLIENT.player.verticalCollision) {
                  LongJump var101 = this;
                  byte var155 = 0;
                  var101.intVal = var155;
               }
            } else {
               LongJump var217 = this;
               byte var218 = 0;
               var217.intVal = var218;
            }

            double var157 = this.doubleVal;
            double var193 = this.doubleVal / 159.0;
            double var159 = var157 - var193;
            this.doubleVal8 = var159;
         }

         double var120 = this.doubleVal8;
         double var182 = var213;
         double var122 = Math.max(var120, var182);
         this.doubleVal8 = var122;
         var1.cancel();
         Speed var77 = Speed.getSpeedModule1430();
         float var127 = (float)this.doubleVal8;
         Vec2f var21 = var77.method1436(var127);
         double var130 = var21.x;
         var1.setValue359(var130);
         double var134 = var21.y;
         var1.setValue361(var134);
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      StageEvent.EventStage var17 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var17 == var3) {
         Object var20 = this.config1.getValue();
         NORMALGLIDEEnum var345 = NORMALGLIDEEnum.GLIDE;
         if (var20 == var345) {
            if (Flight.getFlightModule1387().isFlag84() || MINECRAFTCLIENT.player.isFallFlying() || MINECRAFTCLIENT.player.isHoldingOntoLadder()) {
               return;
            }

            if (MINECRAFTCLIENT.player.isTouchingWater()) {
               return;
            }

            if (MINECRAFTCLIENT.player.isOnGround()) {
               this.doubleVal = 0.0;
            }

            float var38 = MINECRAFTCLIENT.player.getYaw();
            short var583;
            if (MINECRAFTCLIENT.player.forwardSpeed < 0.0F) {
               var583 = 180;
            } else {
               var583 = 0;
            }

            float var352 = var583;
            float var39 = var38 + var352;
            float var357;
            if (MINECRAFTCLIENT.player.sidewaysSpeed > 0.0F) {
               float var582 = -90.0F;
               float var757;
               if (MINECRAFTCLIENT.player.forwardSpeed < 0.0F) {
                  var757 = -0.5F;
               } else if (MINECRAFTCLIENT.player.forwardSpeed > 0.0F) {
                  var757 = 0.5F;
               } else {
                  var757 = 1.0F;
               }

               var357 = var582 * var757;
            } else {
               var357 = 0.0F;
            }

            float var40 = var39 + var357;
            float var363;
            if (MINECRAFTCLIENT.player.sidewaysSpeed < 0.0F) {
               float var362 = -90.0F;
               float var758;
               if (MINECRAFTCLIENT.player.forwardSpeed < 0.0F) {
                  var758 = -0.5F;
               } else if (MINECRAFTCLIENT.player.forwardSpeed > 0.0F) {
                  var758 = 0.5F;
               } else {
                  var758 = 1.0F;
               }

               var363 = var362 * var758;
            } else {
               var363 = 0.0F;
            }

            float var12 = var40 - var363;
            float var13 = (float)Math.cos((var12 + 90.0F) * 3.141592653589793 / 180.0);
            float var14 = (float)Math.sin((var12 + 90.0F) * 3.141592653589793 / 180.0);
            if (!MINECRAFTCLIENT.player.verticalCollision) {
               int var393 = this.intVal9 + 1;
               this.intVal9 = var393;
               if (MINECRAFTCLIENT.player.input.sneaking) {
                  ClientPlayNetworkHandler var100 = MINECRAFTCLIENT.player.networkHandler;
                  PositionAndOnGround var394 = new PositionAndOnGround(0.0, 2.147483647E9, 0.0, false);
                  var100.sendPacket(var394);
               }

               this.intVal10 = 0;
               if (!MINECRAFTCLIENT.player.verticalCollision) {
                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.07190068807140403) {
                     Manager10 var111 = Managers.manager10;
                     double var401 = MINECRAFTCLIENT.player.getVelocity().y * 0.3499999940395355;
                     var111.setValue360(var401);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.10306193759436909) {
                     Manager10 var118 = Managers.manager10;
                     double var408 = MINECRAFTCLIENT.player.getVelocity().y * 0.550000011920929;
                     var118.setValue360(var408);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.13395038817442878) {
                     Manager10 var125 = Managers.manager10;
                     double var415 = MINECRAFTCLIENT.player.getVelocity().y * 0.6700000166893005;
                     var125.setValue360(var415);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.16635183030382) {
                     Manager10 var132 = Managers.manager10;
                     double var422 = MINECRAFTCLIENT.player.getVelocity().y * 0.6899999976158142;
                     var132.setValue360(var422);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.19088711097794803) {
                     Manager10 var139 = Managers.manager10;
                     double var429 = MINECRAFTCLIENT.player.getVelocity().y * 0.7099999785423279;
                     var139.setValue360(var429);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.21121925191528862) {
                     Manager10 var146 = Managers.manager10;
                     double var436 = MINECRAFTCLIENT.player.getVelocity().y * 0.20000000298023224;
                     var146.setValue360(var436);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.11979897632390576) {
                     Manager10 var153 = Managers.manager10;
                     double var443 = MINECRAFTCLIENT.player.getVelocity().y * 0.9300000071525574;
                     var153.setValue360(var443);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.18758479151225355) {
                     Manager10 var160 = Managers.manager10;
                     double var450 = MINECRAFTCLIENT.player.getVelocity().y * 0.7200000286102295;
                     var160.setValue360(var450);
                  }

                  if (MINECRAFTCLIENT.player.getVelocity().y == -0.21075983825251726) {
                     Manager10 var167 = Managers.manager10;
                     double var457 = MINECRAFTCLIENT.player.getVelocity().y * 0.7599999904632568;
                     var167.setValue360(var457);
                  }

                  ClientPlayerEntity var460 = MINECRAFTCLIENT.player;
                  if (this.method1406(var460, 70.0) < 0.5) {
                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.23537393014173347) {
                        Manager10 var178 = Managers.manager10;
                        double var466 = MINECRAFTCLIENT.player.getVelocity().y * 0.029999999329447746;
                        var178.setValue360(var466);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.08531999505205401) {
                        Manager10 var185 = Managers.manager10;
                        double var473 = MINECRAFTCLIENT.player.getVelocity().y * -0.5;
                        var185.setValue360(var473);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.03659320313669756) {
                        Manager10 var192 = Managers.manager10;
                        double var480 = MINECRAFTCLIENT.player.getVelocity().y * -0.10000000149011612;
                        var192.setValue360(var480);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.07481386749524899) {
                        Manager10 var199 = Managers.manager10;
                        double var487 = MINECRAFTCLIENT.player.getVelocity().y * -0.07000000029802322;
                        var199.setValue360(var487);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.0732677700939672) {
                        Manager10 var206 = Managers.manager10;
                        double var494 = MINECRAFTCLIENT.player.getVelocity().y * -0.05000000074505806;
                        var206.setValue360(var494);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.07480988066790395) {
                        Manager10 var213 = Managers.manager10;
                        double var501 = MINECRAFTCLIENT.player.getVelocity().y * -0.03999999910593033;
                        var213.setValue360(var501);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.0784000015258789) {
                        Manager10 var220 = Managers.manager10;
                        double var508 = MINECRAFTCLIENT.player.getVelocity().y * 0.10000000149011612;
                        var220.setValue360(var508);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.08608320193943977) {
                        Manager10 var227 = Managers.manager10;
                        double var515 = MINECRAFTCLIENT.player.getVelocity().y * 0.10000000149011612;
                        var227.setValue360(var515);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.08683615560584318) {
                        Manager10 var234 = Managers.manager10;
                        double var522 = MINECRAFTCLIENT.player.getVelocity().y * 0.05000000074505806;
                        var234.setValue360(var522);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.08265497329678266) {
                        Manager10 var241 = Managers.manager10;
                        double var529 = MINECRAFTCLIENT.player.getVelocity().y * 0.05000000074505806;
                        var241.setValue360(var529);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.08245009535659828) {
                        Manager10 var248 = Managers.manager10;
                        double var536 = MINECRAFTCLIENT.player.getVelocity().y * 0.05000000074505806;
                        var248.setValue360(var536);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.08244005633718426) {
                        Managers.manager10.setValue360(-0.08243956442521608);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y == -0.08243956442521608) {
                        Managers.manager10.setValue360(-0.08244005590677261);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y > -0.1
                        && MINECRAFTCLIENT.player.getVelocity().y < -0.08
                        && !MINECRAFTCLIENT.player.isOnGround()
                        && MINECRAFTCLIENT.player.input.pressingForward) {
                        Managers.manager10.setValue360(-9.999999747378752E-5);
                     }
                  } else {
                     if (MINECRAFTCLIENT.player.getVelocity().y < -0.2 && MINECRAFTCLIENT.player.getVelocity().y > -0.24) {
                        Manager10 var305 = Managers.manager10;
                        double var559 = MINECRAFTCLIENT.player.getVelocity().y * 0.7;
                        var305.setValue360(var559);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y < -0.25 && MINECRAFTCLIENT.player.getVelocity().y > -0.32) {
                        Manager10 var318 = Managers.manager10;
                        double var566 = MINECRAFTCLIENT.player.getVelocity().y * 0.8;
                        var318.setValue360(var566);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y < -0.35 && MINECRAFTCLIENT.player.getVelocity().y > -0.8) {
                        Manager10 var331 = Managers.manager10;
                        double var573 = MINECRAFTCLIENT.player.getVelocity().y * 0.98;
                        var331.setValue360(var573);
                     }

                     if (MINECRAFTCLIENT.player.getVelocity().y < -0.8 && MINECRAFTCLIENT.player.getVelocity().y > -1.6) {
                        Manager10 var344 = Managers.manager10;
                        double var580 = MINECRAFTCLIENT.player.getVelocity().y * 0.99;
                        var344.setValue360(var580);
                     }
                  }
               }

               Managers.manager4.setValue358(0.85F);
               double[] var285 = new double[]{
                  0.420606,
                  0.417924,
                  0.415258,
                  0.412609,
                  0.409977,
                  0.407361,
                  0.404761,
                  0.402178,
                  0.399611,
                  0.39706,
                  0.394525,
                  0.392,
                  0.3894,
                  0.38644,
                  0.383655,
                  0.381105,
                  0.37867,
                  0.37625,
                  0.37384,
                  0.37145,
                  0.369,
                  0.3666,
                  0.3642,
                  0.3618,
                  0.35945,
                  0.357,
                  0.354,
                  0.351,
                  0.348,
                  0.345,
                  0.342,
                  0.339,
                  0.336,
                  0.333,
                  0.33,
                  0.327,
                  0.324,
                  0.321,
                  0.318,
                  0.315,
                  0.312,
                  0.309,
                  0.307,
                  0.305,
                  0.303,
                  0.3,
                  0.297,
                  0.295,
                  0.293,
                  0.291,
                  0.289,
                  0.287,
                  0.285,
                  0.283,
                  0.281,
                  0.279,
                  0.277,
                  0.275,
                  0.273,
                  0.271,
                  0.269,
                  0.267,
                  0.265,
                  0.263,
                  0.261,
                  0.259,
                  0.257,
                  0.255,
                  0.253,
                  0.251,
                  0.249,
                  0.247,
                  0.245,
                  0.243,
                  0.241,
                  0.239,
                  0.237
               };
               double[] var15 = var285;
               if (MINECRAFTCLIENT.player.input.pressingForward) {
                  try {
                     Manager10 var290 = Managers.manager10;
                     double var546 = var13;
                     double[] var996 = var15;
                     int var1021 = this.intVal9 - 1;
                     double var997 = var996[var1021];
                     double var550 = var546 * var997 * 3.0;
                     double var1002 = var14;
                     double[] var1055 = var15;
                     int var1061 = this.intVal9 - 1;
                     double var1056 = var1055[var1061];
                     double var1006 = var1002 * var1056 * 3.0;
                     var290.method643(var550, var1006);
                  } catch (ArrayIndexOutOfBoundsException var1102) {
                  }

                  return;
               }

               Managers.manager10.method643(0.0, 0.0);
               return;
            }

            Managers.manager4.setValue358(1.0F);
            this.intVal9 = 0;
            int var369 = this.intVal10 + 1;
            this.intVal10 = var369;
            Manager10 var70 = Managers.manager10;
            double var375 = MINECRAFTCLIENT.player.getVelocity().x / 13.0;
            double var767 = MINECRAFTCLIENT.player.getVelocity().z / 13.0;
            var70.method643(var375, var767);
            if (this.intVal10 == 1) {
               ClientPlayNetworkHandler var75 = MINECRAFTCLIENT.player.networkHandler;
               double var771 = MINECRAFTCLIENT.player.getX();
               double var1024 = MINECRAFTCLIENT.player.getY();
               double var1063 = MINECRAFTCLIENT.player.getZ();
               boolean var1089 = MINECRAFTCLIENT.player.isOnGround();
               PositionAndOnGround var378 = new PositionAndOnGround(var771, var1024, var1063, var1089);
               var75.sendPacket(var378);
               ClientPlayNetworkHandler var78 = MINECRAFTCLIENT.player.networkHandler;
               double var777 = MINECRAFTCLIENT.player.getX() + 0.0624;
               double var1030 = MINECRAFTCLIENT.player.getY();
               double var1067 = MINECRAFTCLIENT.player.getZ();
               boolean var1092 = MINECRAFTCLIENT.player.isOnGround();
               PositionAndOnGround var379 = new PositionAndOnGround(var777, var1030, var1067, var1092);
               var78.sendPacket(var379);
               ClientPlayNetworkHandler var81 = MINECRAFTCLIENT.player.networkHandler;
               double var781 = MINECRAFTCLIENT.player.getX();
               double var1036 = MINECRAFTCLIENT.player.getY() + 0.419;
               double var1073 = MINECRAFTCLIENT.player.getZ();
               boolean var1095 = MINECRAFTCLIENT.player.isOnGround();
               PositionAndOnGround var380 = new PositionAndOnGround(var781, var1036, var1073, var1095);
               var81.sendPacket(var380);
               ClientPlayNetworkHandler var84 = MINECRAFTCLIENT.player.networkHandler;
               double var787 = MINECRAFTCLIENT.player.getX() + 0.0624;
               double var1042 = MINECRAFTCLIENT.player.getY();
               double var1077 = MINECRAFTCLIENT.player.getZ();
               boolean var1098 = MINECRAFTCLIENT.player.isOnGround();
               PositionAndOnGround var381 = new PositionAndOnGround(var787, var1042, var1077, var1098);
               var84.sendPacket(var381);
               ClientPlayNetworkHandler var87 = MINECRAFTCLIENT.player.networkHandler;
               double var791 = MINECRAFTCLIENT.player.getX();
               double var1048 = MINECRAFTCLIENT.player.getY() + 0.419;
               double var1083 = MINECRAFTCLIENT.player.getZ();
               boolean var1101 = MINECRAFTCLIENT.player.isOnGround();
               PositionAndOnGround var382 = new PositionAndOnGround(var791, var1048, var1083, var1101);
               var87.sendPacket(var382);
            }

            if (this.intVal10 > 2) {
               this.intVal10 = 0;
               Manager10 var91 = Managers.manager10;
               double var388 = var13 * 0.3;
               double var798 = var14 * 0.3;
               var91.method643(var388, var798);
               Managers.manager10.setValue360(0.42399999499320984);
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!(MINECRAFTCLIENT.currentScreen instanceof DownloadingTerrainScreen)) {
            if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket && this.config7.getValue()) {
               this.execute53();
            }
         }
      }
   }

   private double method1406(PlayerEntity var1, double var2) {
      return 1.0;
   }
}
