package net.hachimi.client.impl.module;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.FACTORFASTEnum;
import net.hachimi.client.api.enums.FULLSEMIEnum2;
import net.hachimi.client.api.enums.TICKSPEEDEnum;
import net.hachimi.client.api.enums.UPDOWNEnum2;
import net.hachimi.client.api.model.Data34;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityOnPushOutOfBlocksEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.PlayerPositionLookS2CPacketAccessor;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class PacketFly extends Toggle {
   public static PacketFly packetFlyModule;
   Config<FACTORFASTEnum> config1;
   Config<Float> config2;
   Config<Float> config6;
   Config<FULLSEMIEnum2> config7;
   Config<UPDOWNEnum2> config8;
   Config<TICKSPEEDEnum> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   private int intVal;
   private boolean flag;
   private int intVal15;
   private int intVal16;
   private boolean flag17;
   private static final float FLOATVAL = 0.0624F;
   private static final double z;
   private final Set<PlayerMoveC2SPacket> y;
   private final ConcurrentMap<Integer, Data34> x;

   public PacketFly() {
      super("PacketFly", "Allows player to fly by abusing 1.9+ packet exploit", COMBATMISCEnum.EXPLOIT);
      FACTORFASTEnum var120 = FACTORFASTEnum.FAST;
      FACTORFASTEnum[] var158 = FACTORFASTEnum.values();
      EnumConfig var52 = new EnumConfig<>("Mode", "The packetfly mode for spoofing packets", var120, var158);
      Config var27 = this.register(var52);
      this.config1 = var27;
      Float var124 = 1.0F;
      Float var161 = 1.0F;
      Float var176 = 10.0F;
      NumberConfig var53 = new NumberConfig<>("Factor", "The tick factor when applying packets", var124, var161, var176, () -> {
         Object var4 = this.config1.getValue();
         FACTORFASTEnum var2 = FACTORFASTEnum.FACTOR;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var29 = this.register(var53);
      this.config2 = var29;
      Float var128 = 0.0F;
      Float var164 = 0.0F;
      Float var178 = 2.5F;
      NumberConfig var54 = new NumberConfig<>("Reduction", "The reduction vertical factor", var128, var164, var178);
      Config var31 = this.register(var54);
      this.config6 = var31;
      FULLSEMIEnum2 var131 = FULLSEMIEnum2.FULL;
      FULLSEMIEnum2[] var166 = FULLSEMIEnum2.values();
      EnumConfig var55 = new EnumConfig<>("Phase", "The phase/noclip type for moving through blocks", var131, var166);
      Config var33 = this.register(var55);
      this.config7 = var33;
      UPDOWNEnum2 var134 = UPDOWNEnum2.DOWN;
      UPDOWNEnum2[] var168 = UPDOWNEnum2.values();
      EnumConfig var56 = new EnumConfig<>("Type", "The out of bounds packet type", var134, var168);
      Config var35 = this.register(var56);
      this.config8 = var35;
      TICKSPEEDEnum var137 = TICKSPEEDEnum.OFF;
      TICKSPEEDEnum[] var170 = TICKSPEEDEnum.values();
      EnumConfig var57 = new EnumConfig<>("Limit", "The horizontal speed limit", var137, var170);
      Config var37 = this.register(var57);
      this.config9 = var37;
      Boolean var141 = false;
      BooleanConfig var58 = new BooleanConfig("Limit-Vertical", "Slows down when moving vertically", var141);
      Config var39 = this.register(var58);
      this.config10 = var39;
      Boolean var145 = false;
      BooleanConfig var59 = new BooleanConfig("Conceal", "Conceals the out of bounds packet", var145);
      Config var41 = this.register(var59);
      this.config11 = var41;
      Boolean var149 = true;
      BooleanConfig var60 = new BooleanConfig("LimitJitter", "Prevents the jitter when flying", var149);
      Config var43 = this.register(var60);
      this.config12 = var43;
      Boolean var153 = false;
      BooleanConfig var61 = new BooleanConfig("Conceal-Slow", "Slows down the speed to the concealed speed", var153);
      Config var45 = this.register(var61);
      this.config13 = var45;
      Boolean var157 = true;
      BooleanConfig var62 = new BooleanConfig("AntiKick", "Prevents the vanilla anticheat from kicking for flying", var157);
      Config var47 = this.register(var62);
      this.config14 = var47;
      HashSet var48 = new HashSet();
      this.y = var48;
      ConcurrentHashMap var49 = new ConcurrentHashMap();
      this.x = var49;
      packetFlyModule = this;
   }

   public static PacketFly getInstance() {
      return packetFlyModule;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config1.getValue());
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.player != null) {
         this.x.clear();
         this.intVal16 = 0;
         MINECRAFTCLIENT.player.noClip = false;
      }
   }

   @EventListener
   public void onDisconnect(ClientConnectionDisconnectEvent var1) {
      this.execute53();
   }

   @EventListener
   public void onScreenOpen(MinecraftClient2SetScreenEvent var1) {
      if (var1.getScreen353() instanceof DeathScreen) {
         this.execute53();
      }
   }

   @EventListener
   public void onPacketOutbound(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof PlayerMoveC2SPacket var4) {
         Set var12 = this.y;
         PlayerMoveC2SPacket var3 = var4;
         if (!var12.contains(var3) && !MINECRAFTCLIENT.isInSingleplayer()) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onPacketInbound(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !MINECRAFTCLIENT.isInSingleplayer()) {
         if (!(MINECRAFTCLIENT.currentScreen instanceof DownloadingTerrainScreen)) {
            if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var6) {
               label64: {
                  ConcurrentMap var23 = this.x;
                  Integer var76 = var6.getTeleportId();
                  Data34 var111 = (Data34)var23.remove(var76);
                  if (var111 != null) {
                     double var28 = var111.getX();
                     double var91 = var6.getX();
                     if (var28 == var91) {
                        double var32 = var111.getY();
                        double var94 = var6.getY();
                        if (var32 == var94) {
                           double var36 = var111.getZ();
                           double var97 = var6.getZ();
                           if (var36 == var97) {
                              Object var41 = this.config1.getValue();
                              FACTORFASTEnum var77 = FACTORFASTEnum.SETBACK;
                              if (var41 != var77) {
                                 var1.cancel();
                              }

                              SingleplayerManager var43 = Managers.singleplayerManager;
                              int var108 = var6.getTeleportId();
                              TeleportConfirmC2SPacket var78 = new TeleportConfirmC2SPacket(var108);
                              var43.setValue612(var78);
                              return;
                           }
                        }
                     }

                     PacketFly var44 = this;
                     Config var45 = var44.config11;
                     Object var46 = var45.getValue();
                     Boolean var47 = (Boolean)var46;
                     boolean var48 = var47;
                     if (!var48) {
                        break label64;
                     }
                  } else {
                     PacketFly var112 = this;
                     Config var113 = var112.config11;
                     Object var114 = var113.getValue();
                     Boolean var115 = (Boolean)var114;
                     boolean var116 = var115;
                     if (!var116) {
                        break label64;
                     }
                  }

                  label48:
                  if (var111 != null) {
                     double var51 = var111.getX();
                     double var100 = var6.getX();
                     if (var51 == var100) {
                        double var55 = var111.getY();
                        double var103 = var6.getY();
                        if (var55 == var103) {
                           double var59 = var111.getZ();
                           double var106 = var6.getZ();
                           if (var59 != var106) {
                              PacketFly var117 = this;
                              boolean var118 = true;
                              var117.flag17 = var118;
                           }
                           break label48;
                        }
                     }

                     PacketFly var62 = this;
                     boolean var79 = true;
                     var62.flag17 = var79;
                  }
               }

               Set var64 = var6.getFlags();
               PositionFlag var80 = PositionFlag.X_ROT;
               boolean var65 = var64.remove(var80);
               Set var67 = var6.getFlags();
               PositionFlag var81 = PositionFlag.Y_ROT;
               boolean var68 = var67.remove(var81);
               PlayerPositionLookS2CPacketAccessor var70 = (PlayerPositionLookS2CPacketAccessor)(Object)var6;
               float var84 = MINECRAFTCLIENT.player.getYaw();
               var70.setYaw(var84);
               PlayerPositionLookS2CPacketAccessor var72 = (PlayerPositionLookS2CPacketAccessor)(Object)var6;
               float var87 = MINECRAFTCLIENT.player.getPitch();
               var72.setPitch(var87);
               SingleplayerManager var73 = Managers.singleplayerManager;
               int var110 = var6.getTeleportId();
               TeleportConfirmC2SPacket var88 = new TeleportConfirmC2SPacket(var110);
               var73.setValue612(var88);
               int var90 = var6.getTeleportId();
               this.intVal16 = var90;
            }
         }
      }
   }

   @EventListener
   public void onPlayerUpdate(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      StageEvent.EventStage var19 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var19 == var3) {
         float var66;
         boolean var367;
         label193: {
            label192: {
               Object var22 = this.config1.getValue();
               FACTORFASTEnum var249 = FACTORFASTEnum.SETBACK;
               if (var22 != var249) {
                  if (this.intVal16 == 0 && !MINECRAFTCLIENT.isInSingleplayer()) {
                     if (this.checkAntiKick(4)) {
                        Vec3d var8 = MINECRAFTCLIENT.player.getPos();
                        Vec3d var251 = var8;
                        this.sendMovePacket(var251);
                        if (this.flag17 && this.config11.getValue()) {
                           Vec3d var4 = var8;
                           Vec3d var253 = this.getConcealVec(var4);
                           this.sendMovePacket(var253);
                           this.flag17 = false;
                        }

                        UPDOWNEnum2 var258 = this.config8.getValue();
                        Vec3d var311 = var8;
                        Vec3d var259 = var258.getOutOfBoundsVec3d(var311);
                        this.sendMovePacket(var259);
                        Object var45 = this.config1.getValue();
                        FACTORFASTEnum var260 = FACTORFASTEnum.SETBACK;
                        if (var45 != var260) {
                           ConcurrentMap var47 = this.x;
                           int var313 = this.intVal16 + 1;
                           this.intVal16 = var313;
                           Integer var262 = var313;
                           Vec3d var352 = var8;
                           long var6 = System.currentTimeMillis();
                           Data34 var314 = new Data34(var352, var6);
                           Object var48 = var47.put(var262, var314);
                           if (this.config12.getValue()) {
                              SingleplayerManager var54 = Managers.singleplayerManager;
                              int var344 = this.intVal16;
                              TeleportConfirmC2SPacket var263 = new TeleportConfirmC2SPacket(var344);
                              var54.setValue612(var263);
                           }
                        }
                     }

                     return;
                  }

                  PacketFly var55 = this;
                  boolean var56 = var55.isBlockPhased();
                  var367 = var56;
                  PacketFly var57 = this;
                  Config var58 = var57.config13;
                  Object var59 = var58.getValue();
                  Boolean var60 = (Boolean)var59;
                  boolean var61 = var60;
                  if (var61) {
                     break label192;
                  }
               } else {
                  PacketFly var370 = this;
                  boolean var371 = var370.isBlockPhased();
                  var367 = var371;
                  PacketFly var372 = this;
                  Config var373 = var372.config13;
                  Object var374 = var373.getValue();
                  Boolean var375 = (Boolean)var374;
                  boolean var376 = var375;
                  if (var376) {
                     break label192;
                  }
               }

               Object var64 = this.config7.getValue();
               FULLSEMIEnum2 var264 = FULLSEMIEnum2.FULL;
               if (var64 == var264) {
                  if (var367) {
                     var66 = 0.031F;
                  } else {
                     PacketFly var245 = this;
                     var66 = var245.getLimitedSpeed();
                  }
               } else {
                  PacketFly var401 = this;
                  var66 = var401.getLimitedSpeed();
               }
               break label193;
            }

            var66 = 0.031F;
         }

         float var9;
         boolean var10;
         double var368;
         var9 = var66;
         var10 = false;
         label184:
         if (MINECRAFTCLIENT.options.jumpKey.isPressed()) {
            if (this.config14.getValue()) {
               if (!var367) {
                  PacketFly var183 = this;
                  Object var302 = this.config1.getValue();
                  FACTORFASTEnum var334 = FACTORFASTEnum.SETBACK;
                  byte var307;
                  if (var302 == var334) {
                     var307 = 10;
                  } else {
                     var307 = 20;
                  }

                  boolean var193;
                  label164: {
                     if (var183.checkAntiKick(var307)) {
                        if (MINECRAFTCLIENT.player.forwardSpeed != 0.0F) {
                           var193 = false;
                           break label164;
                        }

                        if (MINECRAFTCLIENT.player.sidewaysSpeed == 0.0F) {
                           var193 = true;
                           break label164;
                        }
                     }

                     var193 = false;
                  }

                  var10 = var193;
                  double var195;
                  if (var10) {
                     var195 = -0.032;
                  } else {
                     var195 = 0.06239999830722809;
                  }

                  var368 = var195;
                  if (this.config10.getValue()) {
                     if (MINECRAFTCLIENT.player.forwardSpeed == 0.0F) {
                        if (MINECRAFTCLIENT.player.sidewaysSpeed != 0.0F) {
                           float var210 = var9;
                           double var211 = var210;
                           double var335 = z;
                           double var213 = var211 * var335;
                           float var215 = (float)var213;
                           var9 = var215;
                           double var216 = var368;
                           double var337 = z;
                           double var218 = var216 * var337;
                           var368 = var218;
                        }
                     } else {
                        float var383 = var9;
                        double var384 = var383;
                        double var404 = z;
                        double var385 = var384 * var404;
                        float var386 = (float)var385;
                        var9 = var386;
                        double var387 = var368;
                        double var405 = z;
                        double var388 = var387 * var405;
                        var368 = var388;
                     }
                  }
                  break label184;
               }

               double var220 = 0.06239999830722809;
               var368 = var220;
               PacketFly var222 = this;
               Config var223 = var222.config10;
               Object var224 = var223.getValue();
               Boolean var225 = (Boolean)var224;
               boolean var226 = var225;
               if (!var226) {
                  break label184;
               }
            } else {
               double var389 = 0.06239999830722809;
               var368 = var389;
               PacketFly var390 = this;
               Config var391 = var390.config10;
               Object var392 = var391.getValue();
               Boolean var393 = (Boolean)var392;
               boolean var394 = var393;
               if (!var394) {
                  break label184;
               }
            }

            if (MINECRAFTCLIENT.player.forwardSpeed == 0.0F) {
               if (MINECRAFTCLIENT.player.sidewaysSpeed != 0.0F) {
                  float var235 = var9;
                  double var236 = var235;
                  double var339 = z;
                  double var238 = var236 * var339;
                  float var240 = (float)var238;
                  var9 = var240;
                  double var241 = var368;
                  double var341 = z;
                  double var243 = var241 * var341;
                  var368 = var243;
               }
            } else {
               float var395 = var9;
               double var396 = var395;
               double var406 = z;
               double var397 = var396 * var406;
               float var398 = (float)var397;
               var9 = var398;
               double var399 = var368;
               double var407 = z;
               double var400 = var399 * var407;
               var368 = var400;
            }
         } else if (MINECRAFTCLIENT.options.sneakKey.isPressed()) {
            var368 = -0.06239999830722809;
            if (this.config10.getValue()) {
               if (MINECRAFTCLIENT.player.forwardSpeed == 0.0F) {
                  if (MINECRAFTCLIENT.player.sidewaysSpeed != 0.0F) {
                     float var91 = var9;
                     double var92 = var91;
                     double var315 = z;
                     double var94 = var92 * var315;
                     float var96 = (float)var94;
                     var9 = var96;
                     double var97 = var368;
                     double var317 = z;
                     double var99 = var97 * var317;
                     var368 = var99;
                  }
               } else {
                  float var377 = var9;
                  double var378 = var377;
                  double var402 = z;
                  double var379 = var378 * var402;
                  float var380 = (float)var379;
                  var9 = var380;
                  double var381 = var368;
                  double var403 = z;
                  double var382 = var381 * var403;
                  var368 = var382;
               }
            }
         } else if (!var367 && this.config14.getValue()) {
            boolean var246;
            if (!this.checkAntiKick(4) || MINECRAFTCLIENT.player.forwardSpeed != 0.0F) {
               var246 = false;
            } else if (MINECRAFTCLIENT.player.sidewaysSpeed == 0.0F) {
               var246 = true;
            } else {
               var246 = false;
            }

            var10 = var246;
            double var247;
            if (var10) {
               var247 = -0.04;
            } else {
               var247 = 0.0;
            }

            var368 = var247;
         } else {
            var368 = 0.0;
         }

         Object var103 = this.config7.getValue();
         FULLSEMIEnum2 var267 = FULLSEMIEnum2.FULL;
         if (var103 == var267 && var367 && var368 != 0.0) {
            double var108 = var368;
            double var358 = this.config6.getValue().floatValue();
            double var323 = 2.5 + var358;
            var368 = var108 / var323;
         }

         int var11 = 1;
         float var268 = var9;
         Vec2f var12 = this.handleFlightMotion(var268);

         while (true) {
            int var115 = var11;
            Object var271 = this.config1.getValue();
            FACTORFASTEnum var325 = FACTORFASTEnum.FACTOR;
            int var310;
            if (var271 == var325) {
               var310 = this.config2.getValue().intValue();
            } else {
               var310 = 1;
            }

            if (var115 > var310) {
               return;
            }

            float var117 = var12.x;
            float var277 = var11;
            double var13 = var117 * var277;
            float var122 = var12.y;
            float var279 = var11;
            double var15 = var122 * var279;
            if (!var10) {
               double var127 = var368;
               double var327 = var11;
               var368 = var127 * var327;
            }

            ClientPlayerEntity var132 = MINECRAFTCLIENT.player;
            double var280 = var13;
            double var345 = var368;
            double var361 = var15;
            var132.setVelocity(var280, var345, var361);
            if (!MINECRAFTCLIENT.isInSingleplayer()) {
               Vec3d var138 = MINECRAFTCLIENT.player.getPos();
               double var282 = var13;
               double var347 = var368;
               double var363 = var15;
               Vec3d var18 = var138.add(var282, var347, var363);
               Vec3d var284 = var18;
               this.sendMovePacket(var284);
               if (this.flag17 && this.config11.getValue()) {
                  Vec3d var329 = var18;
                  Vec3d var286 = this.getConcealVec(var329);
                  this.sendMovePacket(var286);
                  this.flag17 = false;
               }

               UPDOWNEnum2 var291 = this.config8.getValue();
               Vec3d var330 = var18;
               Vec3d var292 = var291.getOutOfBoundsVec3d(var330);
               this.sendMovePacket(var292);
               Object var153 = this.config1.getValue();
               FACTORFASTEnum var293 = FACTORFASTEnum.SETBACK;
               if (var153 != var293) {
                  ConcurrentMap var155 = this.x;
                  int var332 = this.intVal16 + 1;
                  this.intVal16 = var332;
                  Integer var295 = var332;
                  Vec3d var360 = var18;
                  long var365 = System.currentTimeMillis();
                  Data34 var333 = new Data34(var360, var365);
                  Object var156 = var155.put(var295, var333);
                  SingleplayerManager var157 = Managers.singleplayerManager;
                  int var351 = this.intVal16;
                  TeleportConfirmC2SPacket var296 = new TeleportConfirmC2SPacket(var351);
                  var157.setValue612(var296);
               }
            }

            var11++;
         }
      }
   }

   @EventListener
   public void onPlayerMove(ClientPlayerEntityMoveEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Vec3d var4 = MINECRAFTCLIENT.player.getVelocity();
         double var18 = var4.x;
         var1.setValue359(var18);
         double var21 = var4.y;
         var1.setValue360(var21);
         double var24 = var4.z;
         var1.setValue361(var24);
         Object var14 = this.config7.getValue();
         FULLSEMIEnum2 var26 = FULLSEMIEnum2.OFF;
         if (var14 != var26) {
            MINECRAFTCLIENT.player.noClip = true;
         }

         var1.cancel();
      }
   }

   @EventListener
   public void onTick(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         boolean var8 = this.x.entrySet().removeIf(var0 -> {
            Data34 var5 = var0.getValue();
            long var10 = System.currentTimeMillis();
            long var18 = var5.longVal();
            long var14 = var10 - var18;
            long var21 = TimeUnit.SECONDS.toMillis(30L);
            boolean var17;
            if (var14 > var21) {
               var17 = true;
            } else {
               var17 = false;
            }

            return var17;
         });
      }
   }

   @EventListener
   public void onPushOutOfBlocks(ClientPlayerEntityOnPushOutOfBlocksEvent var1) {
      var1.cancel();
   }

   private void sendMovePacket(Vec3d var1) {
      double var14 = var1.getX();
      double var16 = var1.getY();
      double var18 = var1.getZ();
      boolean var21 = MINECRAFTCLIENT.player.isOnGround();
      PositionAndOnGround var2 = new PositionAndOnGround(var14, var16, var18, var21);
      PositionAndOnGround var7 = var2;
      SingleplayerManager var8 = Managers.singleplayerManager;
      PositionAndOnGround var12 = var7;
      var8.setValue612(var12);
      Set var10 = this.y;
      PositionAndOnGround var13 = var7;
      boolean var11 = var10.add(var13);
   }

   private Vec3d getConcealVec(Vec3d var1) {
      Vec3d var2;
      double var12 = var1.x;
      double var14 = RANDOM.nextDouble(278.0, 295.0);
      double var24;
      if (var1.y > 127.5) {
         var24 = -1.0;
      } else {
         var24 = 1.0;
      }

      double var16 = var14 * var24;
      double var22 = var1.z;
      var2 = new Vec3d(var12, var16, var22);
      return var2;
   }

   private float getLimitedSpeed() {
      return switch ((TICKSPEEDEnum)this.config9.getValue()) {
         case TICK -> 0.1899F;
         case SPEED -> {
            if (!this.flag) {
               if (this.checkLimitSpeed(7)) {
                  this.flag = true;
               }

               yield 0.253F;
            } else {
               if (this.checkLimitSpeed(7)) {
                  this.flag = false;
               }

               yield 0.198F;
            }
         }
         case BOTH -> {
            if (!this.flag) {
               if (this.checkLimitSpeed(1)) {
                  this.flag = true;
               }

               yield 0.256F;
            } else {
               if (this.checkLimitSpeed(1)) {
                  this.flag = false;
               }

               yield 0.1899F;
            }
         }
         case OFF -> 0.26F;
         default -> {
            Object var2 = null;
            Object var3 = null;
            MatchException var8 = new MatchException((String)var2, (Throwable)var3);
            throw var8;
         }
      };
   }

   private Vec2f handleFlightMotion(float var1) {
      float var8;
      float var9;
      float var10;
      label44: {
         var8 = MINECRAFTCLIENT.player.input.movementForward;
         var9 = MINECRAFTCLIENT.player.input.movementSideways;
         float var22 = MINECRAFTCLIENT.player.prevYaw;
         float var67 = MINECRAFTCLIENT.player.getYaw();
         float var84 = MINECRAFTCLIENT.player.prevYaw;
         float var68 = var67 - var84;
         float var87 = MINECRAFTCLIENT.getRenderTickCounter().getTickDelta(true);
         float var69 = var68 * var87;
         var10 = var22 + var69;
         if (var8 == 0.0F) {
            if (var9 == 0.0F) {
               return Vec2f.ZERO;
            }

            float var29 = var8;
            float var72 = 0.0F;
            float var113;
            int var30 = (var113 = var29 - var72) == 0.0F ? 0 : (var113 < 0.0F ? -1 : 1);
            if (var30 == 0) {
               break label44;
            }
         } else {
            float var110 = var8;
            float var112 = 0.0F;
            float var114;
            int var111 = (var114 = var110 - var112) == 0.0F ? 0 : (var114 < 0.0F ? -1 : 1);
            if (var111 == 0) {
               break label44;
            }
         }

         if (var9 >= 1.0F) {
            float var63 = var10;
            float var82;
            if (var8 > 0.0F) {
               var82 = -45.0F;
            } else {
               var82 = 45.0F;
            }

            var10 = var63 + var82;
            var9 = 0.0F;
         } else if (var9 <= -1.0F) {
            float var35 = var10;
            float var79;
            if (var8 > 0.0F) {
               var79 = 45.0F;
            } else {
               var79 = -45.0F;
            }

            var10 = var35 + var79;
            var9 = 0.0F;
         }

         if (var8 > 0.0F) {
            var8 = 1.0F;
         } else if (var8 < 0.0F) {
            var8 = -1.0F;
         }
      }

      float var11 = (float)Math.cos(Math.toRadians(var10));
      float var12 = (float)(-Math.sin(Math.toRadians(var10)));
      float var90 = var8 * var1;
      float var95 = var12;
      float var91 = var90 * var95;
      float var97 = var9 * var1;
      float var103 = var11;
      float var98 = var97 * var103;
      float var92 = var91 + var98;
      float var100 = var8 * var1;
      float var105 = var11;
      float var101 = var100 * var105;
      float var107 = var9 * var1;
      float var109 = var12;
      float var108 = var107 * var109;
      float var102 = var101 - var108;
      return new Vec2f(var92, var102);
   }

   private boolean checkAntiKick(int var1) {
      int var8 = this.intVal15 + 1;
      this.intVal15 = var8;
      if (var8 >= var1) {
         this.intVal15 = 0;
         return true;
      } else {
         return false;
      }
   }

   private boolean checkLimitSpeed(int var1) {
      int var8 = this.intVal + 1;
      this.intVal = var8;
      if (var8 >= var1) {
         this.intVal = 0;
         return true;
      } else {
         return false;
      }
   }

   private boolean isBlockPhased() {
      ClientWorld var10 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
      Box var16 = MINECRAFTCLIENT.player.getBoundingBox().expand(-0.0625, -0.0625, -0.0625);
      boolean var12;
      if (!var10.isSpaceEmpty(var13, var16)) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   static {
      double var6 = Math.sqrt(2.0);
      z = 1.0 / var6;
   }
}
