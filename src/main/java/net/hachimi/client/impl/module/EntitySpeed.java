package net.hachimi.client.impl.module;

import java.text.DecimalFormat;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class EntitySpeed extends Toggle {
   Config<Float> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   private final Interface31 interface31;

   public EntitySpeed() {
      super("EntitySpeed", "Increases riding entity speeds", COMBATMISCEnum.MOVEMENT);
      Float var45 = 0.1F;
      Float var55 = 0.5F;
      Float var58 = 4.0F;
      NumberConfig var24 = new NumberConfig<>("Speed", "The speed of the entity while moving", var45, var55, var58);
      Config var16 = this.register(var24);
      this.config1 = var16;
      Boolean var49 = false;
      BooleanConfig var25 = new BooleanConfig("AntiStuck", "Prevents entities from getting stuck when moving up", var49);
      Config var18 = this.register(var25);
      this.config2 = var18;
      Boolean var53 = false;
      BooleanConfig var26 = new BooleanConfig("Strict", "The NCP-Updated bypass for speeding up entity movement", var53);
      Config var20 = this.register(var26);
      this.config6 = var20;
      Helper98 var21 = new Helper98();
      this.interface31 = var21;
   }

   @Override
   public String getModuleData() {
      DecimalFormat var1 = new DecimalFormat("0.0");
      DecimalFormat var6 = var1;
      Object var10 = this.config1.getValue();
      return var6.format(var10);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var23 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var23 == var3) {
         if (MINECRAFTCLIENT.player.isRiding() && MINECRAFTCLIENT.player.getControllingVehicle() != null) {
            double var15;
            double var17;
            label97: {
               label96: {
                  label105: {
                     BlockPos var22;
                     label94: {
                        label106: {
                           BlockPos var21;
                           label92: {
                              var15 = Math.cos(Math.toRadians(MINECRAFTCLIENT.player.getYaw() + 90.0F));
                              var17 = Math.sin(Math.toRadians(MINECRAFTCLIENT.player.getYaw() + 90.0F));
                              double var52 = MINECRAFTCLIENT.player.getX();
                              double var8 = var15;
                              double var192 = 2.0 * var8;
                              double var54 = var52 + var192;
                              double var198 = MINECRAFTCLIENT.player.getY() - 1.0;
                              double var236 = MINECRAFTCLIENT.player.getZ();
                              double var13 = var17;
                              double var277 = 2.0 * var13;
                              double var238 = var236 + var277;
                              BlockPos var19 = BlockPos.ofFloored(var54, var198, var238);
                              double var59 = MINECRAFTCLIENT.player.getX();
                              double var240 = var15;
                              double var202 = 2.0 * var240;
                              double var61 = var59 + var202;
                              double var208 = MINECRAFTCLIENT.player.getY() - 2.0;
                              double var246 = MINECRAFTCLIENT.player.getZ();
                              double var289 = var17;
                              double var281 = 2.0 * var289;
                              double var248 = var246 + var281;
                              BlockPos var20 = BlockPos.ofFloored(var61, var208, var248);
                              if (this.config2.getValue() && !MINECRAFTCLIENT.player.getControllingVehicle().isOnGround()) {
                                 ClientWorld var74 = MINECRAFTCLIENT.world;
                                 BlockPos var165 = var19;
                                 if (!var74.getBlockState(var165).blocksMovement()) {
                                    ClientWorld var78 = MINECRAFTCLIENT.world;
                                    BlockPos var166 = var20;
                                    if (!var78.getBlockState(var166).blocksMovement()) {
                                       this.interface31.execute1919();
                                       return;
                                    }

                                    MinecraftClient var293 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var294 = var293.player;
                                    double var295 = var294.getX();
                                    double var325 = 2.0;
                                    double var335 = var15;
                                    double var326 = var325 * var335;
                                    double var296 = var295 + var326;
                                    MinecraftClient var327 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var328 = var327.player;
                                    double var329 = var328.getY();
                                    MinecraftClient var336 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var337 = var336.player;
                                    double var338 = var337.getZ();
                                    double var345 = 2.0;
                                    double var348 = var17;
                                    double var346 = var345 * var348;
                                    double var339 = var338 + var346;
                                    BlockPos var297 = BlockPos.ofFloored(var296, var329, var339);
                                    var21 = var297;
                                    EntitySpeed var298 = this;
                                    Config var299 = var298.config2;
                                    Object var300 = var299.getValue();
                                    Boolean var301 = (Boolean)var300;
                                    boolean var302 = var301;
                                    if (!var302) {
                                       break label106;
                                    }
                                    break label92;
                                 }
                              }

                              MinecraftClient var83 = MINECRAFTCLIENT;
                              ClientPlayerEntity var84 = var83.player;
                              double var85 = var84.getX();
                              double var210 = 2.0;
                              double var250 = var15;
                              double var212 = var210 * var250;
                              double var87 = var85 + var212;
                              MinecraftClient var214 = MINECRAFTCLIENT;
                              ClientPlayerEntity var215 = var214.player;
                              double var216 = var215.getY();
                              MinecraftClient var252 = MINECRAFTCLIENT;
                              ClientPlayerEntity var253 = var252.player;
                              double var254 = var253.getZ();
                              double var283 = 2.0;
                              double var291 = var17;
                              double var285 = var283 * var291;
                              double var256 = var254 + var285;
                              BlockPos var89 = BlockPos.ofFloored(var87, var216, var256);
                              var21 = var89;
                              EntitySpeed var90 = this;
                              Config var91 = var90.config2;
                              Object var92 = var91.getValue();
                              Boolean var93 = (Boolean)var92;
                              boolean var94 = var93;
                              if (!var94) {
                                 break label106;
                              }
                           }

                           ClientWorld var96 = MINECRAFTCLIENT.world;
                           BlockPos var167 = var21;
                           if (var96.getBlockState(var167).blocksMovement()) {
                              this.interface31.execute1919();
                              return;
                           }

                           MinecraftClient var101 = MINECRAFTCLIENT;
                           ClientPlayerEntity var102 = var101.player;
                           double var103 = var102.getX();
                           double var218 = var15;
                           double var105 = var103 + var218;
                           MinecraftClient var220 = MINECRAFTCLIENT;
                           ClientPlayerEntity var221 = var220.player;
                           double var222 = var221.getY();
                           double var258 = 1.0;
                           double var224 = var222 + var258;
                           MinecraftClient var260 = MINECRAFTCLIENT;
                           ClientPlayerEntity var261 = var260.player;
                           double var262 = var261.getZ();
                           double var287 = var17;
                           double var264 = var262 + var287;
                           BlockPos var107 = BlockPos.ofFloored(var105, var224, var264);
                           var22 = var107;
                           EntitySpeed var108 = this;
                           Config var109 = var108.config2;
                           Object var110 = var109.getValue();
                           Boolean var111 = (Boolean)var110;
                           boolean var112 = var111;
                           if (!var112) {
                              break label105;
                           }
                           break label94;
                        }

                        MinecraftClient var303 = MINECRAFTCLIENT;
                        ClientPlayerEntity var304 = var303.player;
                        double var305 = var304.getX();
                        double var330 = var15;
                        double var306 = var305 + var330;
                        MinecraftClient var331 = MINECRAFTCLIENT;
                        ClientPlayerEntity var332 = var331.player;
                        double var333 = var332.getY();
                        double var340 = 1.0;
                        double var334 = var333 + var340;
                        MinecraftClient var341 = MINECRAFTCLIENT;
                        ClientPlayerEntity var342 = var341.player;
                        double var343 = var342.getZ();
                        double var347 = var17;
                        double var344 = var343 + var347;
                        BlockPos var307 = BlockPos.ofFloored(var306, var334, var344);
                        var22 = var307;
                        EntitySpeed var308 = this;
                        Config var309 = var308.config2;
                        Object var310 = var309.getValue();
                        Boolean var311 = (Boolean)var310;
                        boolean var312 = var311;
                        if (!var312) {
                           break label105;
                        }
                     }

                     ClientWorld var114 = MINECRAFTCLIENT.world;
                     BlockPos var168 = var22;
                     if (var114.getBlockState(var168).blocksMovement()) {
                        this.interface31.execute1919();
                        return;
                     }

                     MinecraftClient var119 = MINECRAFTCLIENT;
                     ClientPlayerEntity var120 = var119.player;
                     Input var121 = var120.input;
                     boolean var122 = var121.jumping;
                     if (!var122) {
                        break label97;
                     }
                     break label96;
                  }

                  MinecraftClient var313 = MINECRAFTCLIENT;
                  ClientPlayerEntity var314 = var313.player;
                  Input var315 = var314.input;
                  boolean var316 = var315.jumping;
                  if (!var316) {
                     break label97;
                  }
               }

               this.interface31.execute1919();
            }

            label72: {
               label71: {
                  label70: {
                     label69: {
                        Interface31 var126 = this.interface31;
                        Integer var170 = 10000;
                        if (!var126.method1912(var170)) {
                           if (this.config2.getValue()) {
                              return;
                           }

                           MinecraftClient var133 = MINECRAFTCLIENT;
                           ClientPlayerEntity var134 = var133.player;
                           Entity var135 = var134.getControllingVehicle();
                           boolean var136 = var135.isTouchingWater();
                           if (!var136) {
                              break label69;
                           }
                        } else {
                           MinecraftClient var317 = MINECRAFTCLIENT;
                           ClientPlayerEntity var318 = var317.player;
                           Entity var319 = var318.getControllingVehicle();
                           boolean var320 = var319.isTouchingWater();
                           if (!var320) {
                              break label69;
                           }
                        }

                        if (!MINECRAFTCLIENT.player.input.jumping) {
                           Interface31 var142 = this.interface31;
                           Integer var172 = 1000;
                           if (var142.method1912(var172)) {
                              break label72;
                           }

                           MinecraftClient var144 = MINECRAFTCLIENT;
                           ClientPlayerEntity var145 = var144.player;
                           Entity var146 = var145.getControllingVehicle();
                           boolean var147 = var146.isOnGround();
                           if (!var147) {
                              break label71;
                           }
                           break label70;
                        }
                     }

                     MinecraftClient var321 = MINECRAFTCLIENT;
                     ClientPlayerEntity var322 = var321.player;
                     Entity var323 = var322.getControllingVehicle();
                     boolean var324 = var323.isOnGround();
                     if (!var324) {
                        break label71;
                     }
                  }

                  Entity var150 = MINECRAFTCLIENT.player.getControllingVehicle();
                  double var176 = MINECRAFTCLIENT.player.getVelocity().x;
                  double var270 = MINECRAFTCLIENT.player.getVelocity().z;
                  var150.setVelocity(var176, 0.4, var270);
               }

               Entity var153 = MINECRAFTCLIENT.player.getControllingVehicle();
               double var181 = MINECRAFTCLIENT.player.getVelocity().x;
               double var275 = MINECRAFTCLIENT.player.getVelocity().z;
               var153.setVelocity(var181, -0.4, var275);
            }

            if (this.config6.getValue()) {
               SingleplayerManager var159 = Managers.singleplayerManager;
               Entity var185 = MINECRAFTCLIENT.player.getControllingVehicle();
               Hand var231 = Hand.MAIN_HAND;
               PlayerInteractEntityC2SPacket var186 = PlayerInteractEntityC2SPacket.interact(var185, false, var231);
               var159.setValue612(var186);
            }

            float var191 = this.config1.getValue();
            double var227 = var15;
            double var266 = var17;
            this.method1382(var191, var227, var266);
            this.interface31.execute1919();
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.isRiding() && !MINECRAFTCLIENT.options.sneakKey.isPressed()) {
         if (MINECRAFTCLIENT.player.getControllingVehicle() != null) {
            if (this.config6.getValue()) {
               if (var1.getPacket417() instanceof EntityPassengersSetS2CPacket) {
                  var1.cancel();
               } else if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket) {
                  var1.cancel();
               }
            }
         }
      }
   }

   private void method1382(float var1, double var2, double var4) {
      Vec3d var19 = MINECRAFTCLIENT.player.getControllingVehicle().getVelocity();
      float var20 = MINECRAFTCLIENT.player.input.movementForward;
      float var21 = MINECRAFTCLIENT.player.input.movementSideways;
      if (var20 == 0.0F) {
         if (var21 == 0.0F) {
            Entity var39 = MINECRAFTCLIENT.player.getControllingVehicle();
            double var54 = var19.y;
            var39.setVelocity(0.0, var54, 0.0);
         } else {
            MinecraftClient var89 = MINECRAFTCLIENT;
            ClientPlayerEntity var90 = var89.player;
            Entity var91 = var90.getControllingVehicle();
            float var92 = var20;
            float var83 = var1;
            float var93 = var92 * var83;
            double var94 = var93;
            double var97 = var2;
            double var95 = var94 * var97;
            float var98 = var21;
            float var84 = var1;
            float var99 = var98 * var84;
            double var100 = var99;
            double var104 = var4;
            double var101 = var100 * var104;
            double var96 = var95 + var101;
            Vec3d var102 = var19;
            double var103 = var102.y;
            float var105 = var20;
            float var85 = var1;
            float var106 = var105 * var85;
            double var107 = var106;
            double var86 = var4;
            double var108 = var107 * var86;
            float var110 = var21;
            float var87 = var1;
            float var111 = var110 * var87;
            double var112 = var111;
            double var88 = var2;
            double var113 = var112 * var88;
            double var109 = var108 - var113;
            var91.setVelocity(var96, var103, var109);
         }
      } else {
         MinecraftClient var40 = MINECRAFTCLIENT;
         ClientPlayerEntity var41 = var40.player;
         Entity var42 = var41.getControllingVehicle();
         float var46 = var20;
         float var8 = var1;
         float var47 = var46 * var8;
         double var48 = var47;
         double var56 = var2;
         double var50 = var48 * var56;
         float var58 = var21;
         float var10 = var1;
         float var59 = var58 * var10;
         double var60 = var59;
         double var67 = var4;
         double var62 = var60 * var67;
         double var52 = var50 + var62;
         Vec3d var64 = var19;
         double var65 = var64.y;
         float var69 = var20;
         float var13 = var1;
         float var70 = var69 * var13;
         double var71 = var70;
         double var14 = var4;
         double var73 = var71 * var14;
         float var77 = var21;
         float var16 = var1;
         float var78 = var77 * var16;
         double var79 = var78;
         double var17 = var2;
         double var81 = var79 * var17;
         double var75 = var73 - var81;
         var42.setVelocity(var52, var65, var75);
      }
   }
}
