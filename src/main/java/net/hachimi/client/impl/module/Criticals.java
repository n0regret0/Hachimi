package net.hachimi.client.impl.module;

import java.util.Random;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.enums.PACKETPACKETSTRICTEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.PlayerMoveC2SPacketAccessor;
import net.hachimi.client.util.Helper106;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper88;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;

public class Criticals extends Toggle {
   private static final double[] ARRAY;
   private static final int[] ARRAY1;
   private static final double DOUBLEVAL = 1.0E-5;
   public static final float FLOATVAL = (float)(Math.pow(0.20000000298023224, 3.0) * 8.0 * 0.15 - 0.001);
   private static Criticals criticalsModule;
   private final Helper98 helper98;
   Config<Boolean> config2;
   Config<PACKETPACKETSTRICTEnum> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> config16;
   Config<Boolean> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Boolean> u;
   private boolean t;
   private boolean s;
   private boolean r;
   private boolean q;

   public static Criticals getCriticalsModule1178() {
      return criticalsModule;
   }

   public static Criticals getCriticalsModule1179() {
      return criticalsModule;
   }

   public Criticals() {
      super("Criticals", "Modifies attacks to always land critical hits", COMBATMISCEnum.COMBAT);
      Helper98 var30 = new Helper98();
      this.helper98 = var30;
      Boolean var180 = true;
      BooleanConfig var69 = new BooleanConfig("Multitask", "Allows crits when other combat modules are enabled", var180);
      Config var32 = this.register(var69);
      this.config2 = var32;
      PACKETPACKETSTRICTEnum var183 = PACKETPACKETSTRICTEnum.PACKET;
      PACKETPACKETSTRICTEnum[] var249 = PACKETPACKETSTRICTEnum.values();
      EnumConfig var70 = new EnumConfig<>("Mode", "Mode for critical attack modifier", var183, var249);
      Config var34 = this.register(var70);
      this.config6 = var34;
      Boolean var187 = true;
      BooleanConfig var71 = new BooleanConfig("MovingDisable", "Automatically disables when you are moving", var187, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var36 = this.register(var71);
      this.config7 = var36;
      Boolean var191 = true;
      BooleanConfig var72 = new BooleanConfig("CrawlingDisable", "Automatically disables when you are crawling", var191, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var38 = this.register(var72);
      this.config8 = var38;
      Boolean var195 = true;
      BooleanConfig var73 = new BooleanConfig("BlinkingDisable", "Automatically disables when you are blinking", var195, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var40 = this.register(var73);
      this.config9 = var40;
      Boolean var199 = true;
      BooleanConfig var74 = new BooleanConfig("WebDisable", "Automatically disables when you in web", var199, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var42 = this.register(var74);
      this.config10 = var42;
      Boolean var203 = true;
      BooleanConfig var75 = new BooleanConfig("AutoJump", "Automatically jump once when enabled", var203, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var44 = this.register(var75);
      this.config11 = var44;
      Boolean var207 = true;
      BooleanConfig var76 = new BooleanConfig("OnlyTrapped", "Only jump when you are trapped (to prevent jumping out of the block)", var207, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var46 = this.register(var76);
      this.config12 = var46;
      Boolean var211 = true;
      BooleanConfig var77 = new BooleanConfig("LowJump", "Use mini jumps (to prevent you from jumping out of blocks)", var211, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var48 = this.register(var77);
      this.config13 = var48;
      Boolean var215 = false;
      BooleanConfig var78 = new BooleanConfig("1.21+", "Applicable minijump bypass 1.21+ grim server", var215, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var11;
         if (var4 == var2) {
            if (this.config13.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var50 = this.register(var78);
      this.config14 = var50;
      Boolean var219 = true;
      BooleanConfig var79 = new BooleanConfig("Static", "Keep you static in the air", var219, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var52 = this.register(var79);
      this.config15 = var52;
      Boolean var223 = false;
      BooleanConfig var80 = new BooleanConfig("GroundSpoof", "Set all move packet on ground to false", var223, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.RIGID;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var54 = this.register(var80);
      this.config16 = var54;
      Boolean var227 = true;
      BooleanConfig var81 = new BooleanConfig("BoatKiller", "Crit boat", var227);
      Config var56 = this.register(var81);
      this.z = var56;
      Boolean var231 = false;
      BooleanConfig var82 = new BooleanConfig("StopSprint", "Stop sprinting (Sprinting cant crit)", var231);
      Config var58 = this.register(var82);
      this.y = var58;
      Boolean var235 = false;
      BooleanConfig var83 = new BooleanConfig("PhasedOnly", "Only attempts criticals when phased", var235, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.GRIM;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config6.getValue();
            PACKETPACKETSTRICTEnum var10 = PACKETPACKETSTRICTEnum.GRIM_V3;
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
      Config var60 = this.register(var83);
      this.x = var60;
      Boolean var239 = false;
      BooleanConfig var84 = new BooleanConfig("WallsOnly", "Only attempts criticals in walls", var239, () -> {
         label27: {
            Object var4 = this.config6.getValue();
            PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.GRIM;
            if (var4 != var2) {
               Object var7 = this.config6.getValue();
               PACKETPACKETSTRICTEnum var15 = PACKETPACKETSTRICTEnum.GRIM_V3;
               if (var7 != var15) {
                  boolean var14 = false;
                  return var14;
               }

               Criticals var8 = this;
               Config var9 = var8.x;
               Object var10 = var9.getValue();
               Boolean var11 = (Boolean)var10;
               boolean var12 = var11;
               if (var12) {
                  break label27;
               }
            } else {
               Criticals var16 = this;
               Config var17 = var16.x;
               Object var18 = var17.getValue();
               Boolean var19 = (Boolean)var18;
               boolean var20 = var19;
               if (var20) {
                  break label27;
               }
            }

            boolean var21 = false;
            return var21;
         }

         boolean var22 = true;
         return var22;
      });
      Config var62 = this.register(var84);
      this.w = var62;
      Boolean var243 = false;
      BooleanConfig var85 = new BooleanConfig("MoveFix", "Pauses crits when moving", var243, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.GRIM;
         boolean var8;
         if (var4 != var2) {
            Object var7 = this.config6.getValue();
            PACKETPACKETSTRICTEnum var10 = PACKETPACKETSTRICTEnum.GRIM_V3;
            if (var7 == var10) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = true;
         }

         return var8;
      });
      Config var64 = this.register(var85);
      this.v = var64;
      Boolean var247 = false;
      BooleanConfig var86 = new BooleanConfig("CrawlPause", "Only attempts criticals when standing", var247, () -> {
         Object var4 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.GRIM;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config6.getValue();
            PACKETPACKETSTRICTEnum var10 = PACKETPACKETSTRICTEnum.GRIM_V3;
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
      Config var66 = this.register(var86);
      this.u = var66;
      criticalsModule = this;
   }

   @Override
   public String getModuleData() {
      return TWOBTWOTHelper.method2062(this.config6.getValue());
   }

   @Override
   protected void execute54() {
      this.q = true;
      this.t = false;
   }

   @Override
   public void onDisable() {
      this.s = false;
      this.r = false;
      this.t = false;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.t) {
               double var15 = Managers.manager7.method138() + 9.999999747378752E-5;
               double var17 = Managers.manager7.method139();
               double var19 = Managers.manager7.method140();
               float var21 = Managers.manager8.method366();
               float var43 = Managers.manager8.method687();
               float var154 = FLOATVAL * 2.0F;
               float var185 = MathHelper.clamp(var43 - var154, -90.0F, 90.0F);
               SingleplayerManager var47 = Managers.singleplayerManager;
               double var6 = var15;
               double var8 = var17;
               double var10 = var19;
               float var12 = var21;
               float var13 = var185;
               Full var156 = new Full(var6, var8, var10, var12, var13, true);
               var47.setValue612(var156);
               this.t = false;
            }

            Object var51 = this.config6.getValue();
            PACKETPACKETSTRICTEnum var158 = PACKETPACKETSTRICTEnum.RIGID;
            if (var51 == var158) {
               label167: {
                  label130: {
                     label129: {
                        label128: {
                           label143: {
                              if (this.config8.getValue()) {
                                 if (MINECRAFTCLIENT.player.isCrawling()) {
                                    this.execute53();
                                    return;
                                 }

                                 Criticals var61 = this;
                                 Config var62 = var61.config7;
                                 Object var63 = var62.getValue();
                                 Boolean var64 = (Boolean)var63;
                                 boolean var65 = var64;
                                 if (!var65) {
                                    break label143;
                                 }
                              } else {
                                 Criticals var186 = this;
                                 Config var187 = var186.config7;
                                 Object var188 = var187.getValue();
                                 Boolean var189 = (Boolean)var188;
                                 boolean var190 = var189;
                                 if (!var190) {
                                    break label143;
                                 }
                              }

                              if (MINECRAFTCLIENT.player.input.movementForward != 0.0F) {
                                 Criticals var191 = this;
                                 var191.execute53();
                                 return;
                              }

                              if (MINECRAFTCLIENT.player.input.movementSideways != 0.0F) {
                                 Criticals var76 = this;
                                 var76.execute53();
                                 return;
                              }

                              Criticals var77 = this;
                              Config var78 = var77.config9;
                              Object var79 = var78.getValue();
                              Boolean var80 = (Boolean)var79;
                              boolean var81 = var80;
                              if (!var81) {
                                 break label129;
                              }
                              break label128;
                           }

                           Criticals var192 = this;
                           Config var193 = var192.config9;
                           Object var194 = var193.getValue();
                           Boolean var195 = (Boolean)var194;
                           boolean var196 = var195;
                           if (!var196) {
                              break label129;
                           }
                        }

                        if (Blink.getBlinkModule1255() != null) {
                           if (Blink.getBlinkModule1255().isFlag84()) {
                              this.execute53();
                              return;
                           }

                           double var86 = 0.0;
                           boolean var88 = Helper149.method2224(var86);
                           if (var88) {
                              break label167;
                           }
                           break label130;
                        }
                     }

                     double var197 = 0.0;
                     boolean var198 = Helper149.method2224(var197);
                     if (var198) {
                        break label167;
                     }
                  }

                  if (this.config15.getValue()) {
                     if (MINECRAFTCLIENT.player.fallDistance > 0.0F) {
                        MINECRAFTCLIENT.player.setVelocity(0.0, 0.0, 0.0);
                        this.q = false;
                        return;
                     }

                     Criticals var107 = this;
                     Config var108 = var107.config11;
                     Object var109 = var108.getValue();
                     Boolean var110 = (Boolean)var109;
                     boolean var111 = var110;
                     if (!var111) {
                        return;
                     }
                  } else {
                     Criticals var199 = this;
                     Config var200 = var199.config11;
                     Object var201 = var200.getValue();
                     Boolean var202 = (Boolean)var201;
                     boolean var203 = var202;
                     if (!var203) {
                        return;
                     }
                  }

                  label168: {
                     label93:
                     if (this.config13.getValue()) {
                        if (this.config14.getValue()) {
                           if (this.getBlockPos406() == null) {
                              Criticals var213 = this;
                              Config var214 = var213.config12;
                              Object var215 = var214.getValue();
                              Boolean var216 = (Boolean)var215;
                              boolean var217 = var216;
                              if (!var217) {
                                 break label168;
                              }
                              break label93;
                           }

                           MinecraftClient var124 = MINECRAFTCLIENT;
                           ClientPlayerEntity var125 = var124.player;
                           boolean var126 = var125.isOnGround();
                           if (!var126) {
                              return;
                           }
                        } else {
                           MinecraftClient var204 = MINECRAFTCLIENT;
                           ClientPlayerEntity var205 = var204.player;
                           boolean var206 = var205.isOnGround();
                           if (!var206) {
                              return;
                           }
                        }

                        Vec3d var183;
                        if (!this.config15.getValue()) {
                           if (!this.q) {
                              return;
                           }

                           MinecraftClient var134 = MINECRAFTCLIENT;
                           ClientPlayerEntity var135 = var134.player;
                           Vec3d var136 = var135.getVelocity();
                           var183 = var136;
                           Vec3d var137 = var183;
                           double var138 = var137.y;
                           double var172 = 0.05;
                           double var223;
                           int var140 = (var223 = var138 - var172) == 0.0 ? 0 : (var223 < 0.0 ? -1 : 1);
                           if (var140 >= 0) {
                              return;
                           }
                        } else {
                           MinecraftClient var207 = MINECRAFTCLIENT;
                           ClientPlayerEntity var208 = var207.player;
                           Vec3d var209 = var208.getVelocity();
                           var183 = var209;
                           Vec3d var210 = var183;
                           double var211 = var210.y;
                           double var222 = 0.05;
                           double var224;
                           int var212 = (var224 = var211 - var222) == 0.0 ? 0 : (var224 < 0.0 ? -1 : 1);
                           if (var212 >= 0) {
                              return;
                           }
                        }

                        ClientPlayerEntity var142 = MINECRAFTCLIENT.player;
                        double var166 = var183.x;
                        double var181 = var183.z;
                        var142.setVelocity(var166, 0.05, var181);
                        this.q = false;
                        return;
                     } else {
                        Criticals var144 = this;
                        Config var145 = var144.config12;
                        Object var146 = var145.getValue();
                        Boolean var147 = (Boolean)var146;
                        boolean var148 = var147;
                        if (!var148) {
                           break label168;
                        }
                     }

                     if (this.getBoolean814()) {
                        MinecraftClient var151 = MINECRAFTCLIENT;
                        ClientPlayerEntity var152 = var151.player;
                        var152.jump();
                        Criticals var153 = this;
                        boolean var169 = false;
                        var153.q = var169;
                     }

                     return;
                  }

                  MinecraftClient var218 = MINECRAFTCLIENT;
                  ClientPlayerEntity var219 = var218.player;
                  var219.jump();
                  Criticals var220 = this;
                  boolean var221 = false;
                  var220.q = var221;
                  return;
               }

               if (this.config10.getValue()) {
                  this.execute53();
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Packet var10;
            label140: {
               label148: {
                  label138: {
                     label149: {
                        AutoCrystal var9 = AutoCrystal.getAutoCrystalModule1001();
                        if (var9 != null) {
                           if (var9.isFlag764()) {
                              return;
                           }

                           if (var9.isFlag765()) {
                              return;
                           }

                           Criticals var24 = this;
                           Config var25 = var24.config2;
                           Object var26 = var25.getValue();
                           Boolean var27 = (Boolean)var26;
                           boolean var28 = var27;
                           if (var28) {
                              break label149;
                           }
                        } else {
                           Criticals var142 = this;
                           Config var143 = var142.config2;
                           Object var144 = var143.getValue();
                           Boolean var145 = (Boolean)var144;
                           boolean var146 = var145;
                           if (var146) {
                              break label149;
                           }
                        }

                        label129: {
                           if (AutoTrap.getAutoTrapModule1139() != null) {
                              if (AutoTrap.getAutoTrapModule1139().isFlag764()) {
                                 return;
                              }

                              AutoXP var32 = AutoXP.getAutoXPModule1164();
                              if (var32 == null) {
                                 break label129;
                              }
                           } else {
                              AutoXP var147 = AutoXP.getAutoXPModule1164();
                              if (var147 == null) {
                                 break label129;
                              }
                           }

                           if (AutoXP.getAutoXPModule1164().isFlag84()) {
                              return;
                           }
                        }

                        ClientConnectionSendImmediatelyEvent var35 = var1;
                        Packet var36 = var35.getPacket417();
                        var10 = var36;
                        Packet var37 = var10;
                        boolean var38 = var37 instanceof EntityInterface;
                        if (!var38) {
                           break label148;
                        }
                        break label138;
                     }

                     ClientConnectionSendImmediatelyEvent var148 = var1;
                     Packet var149 = var148.getPacket417();
                     var10 = var149;
                     Packet var150 = var10;
                     boolean var151 = var150 instanceof EntityInterface;
                     if (!var151) {
                        break label148;
                     }
                  }

                  EntityInterface var11 = (EntityInterface)var10;
                  INTERACTATTACKEnum var42 = var11.getType();
                  INTERACTATTACKEnum var3 = INTERACTATTACKEnum.ATTACK;
                  if (var42 == var3) {
                     if (!MINECRAFTCLIENT.player.isRiding()
                        && !MINECRAFTCLIENT.player.isFallFlying()
                        && !MINECRAFTCLIENT.player.isTouchingWater()
                        && !MINECRAFTCLIENT.player.isInLava()
                        && !MINECRAFTCLIENT.player.isHoldingOntoLadder()) {
                        ClientPlayerEntity var59 = MINECRAFTCLIENT.player;
                        RegistryEntry var106 = StatusEffects.BLINDNESS;
                        if (var59.hasStatusEffect(var106)) {
                           return;
                        }

                        Entity var13 = var11.getEntity();
                        if (var13 != null && var13.isAlive() && var13 instanceof LivingEntity) {
                           if (!Helper88.method1878(var13)) {
                              Criticals var70 = this;
                              boolean var127;
                              if (this.y.getValue()) {
                                 if (MINECRAFTCLIENT.player.isSprinting()) {
                                    var127 = true;
                                 } else {
                                    var127 = false;
                                 }
                              } else {
                                 var127 = false;
                              }

                              var70.r = var127;
                              if (this.r) {
                                 SingleplayerManager var73 = Managers.singleplayerManager;
                                 ClientPlayerEntity var130 = MINECRAFTCLIENT.player;
                                 Mode var5 = Mode.STOP_SPRINTING;
                                 ClientCommandC2SPacket var115 = new ClientCommandC2SPacket(var130, var5);
                                 var73.setValue612(var115);
                              }

                              Entity var116 = var13;
                              this.setValue983(var116);
                              if (this.s) {
                                 SingleplayerManager var77 = Managers.singleplayerManager;
                                 double var132 = Managers.manager7.method138();
                                 double var138 = Managers.manager7.method139();
                                 double var140 = Managers.manager7.method140();
                                 PositionAndOnGround var117 = new PositionAndOnGround(var132, var138, var140, false);
                                 var77.setValue612(var117);
                                 this.s = false;
                              }

                              if (this.r) {
                                 SingleplayerManager var81 = Managers.singleplayerManager;
                                 ClientPlayerEntity var135 = MINECRAFTCLIENT.player;
                                 Mode var137 = Mode.START_SPRINTING;
                                 ClientCommandC2SPacket var119 = new ClientCommandC2SPacket(var135, var137);
                                 var81.setValue612(var119);
                                 this.r = false;
                                 return;
                              }
                           } else if (this.z.getValue()) {
                              for (int var14 = 0; var14 < 5; var14++) {
                                 SingleplayerManager var90 = Managers.singleplayerManager;
                                 Entity var122 = var13;
                                 boolean var129 = Managers.manager7.isFlag84();
                                 PlayerInteractEntityC2SPacket var123 = PlayerInteractEntityC2SPacket.attack(var122, var129);
                                 var90.setValue613(var123);
                                 SingleplayerManager var91 = Managers.singleplayerManager;
                                 Hand var136 = Hand.MAIN_HAND;
                                 HandSwingC2SPacket var124 = new HandSwingC2SPacket(var136);
                                 var91.setValue612(var124);
                              }
                           }

                           return;
                        }

                        return;
                     }

                     return;
                  }

                  Packet var92 = var10;
                  boolean var93 = var92 instanceof PlayerMoveC2SPacket;
                  if (!var93) {
                     return;
                  }
                  break label140;
               }

               Packet var152 = var10;
               boolean var153 = var152 instanceof PlayerMoveC2SPacket;
               if (!var153) {
                  return;
               }
            }

            PlayerMoveC2SPacket var12 = (PlayerMoveC2SPacket)var10;
            Object var98 = this.config6.getValue();
            PACKETPACKETSTRICTEnum var125 = PACKETPACKETSTRICTEnum.RIGID;
            if (var98 == var125 && this.config16.getValue()) {
               ((PlayerMoveC2SPacketAccessor)(Object)var12).hookSetOnGround(false);
            }
         }
      }
   }

   public void setValue983(Entity var1) {
      if (MINECRAFTCLIENT.player != null) {
         double var16 = Managers.manager7.method138();
         double var18 = Managers.manager7.method139();
         double var20 = Managers.manager7.method140();
         switch ((PACKETPACKETSTRICTEnum)this.config6.getValue()) {
            case PACKET:
               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  return;
               }

               if (MINECRAFTCLIENT.player.input.jumping) {
                  return;
               }

               SingleplayerManager var49 = Managers.singleplayerManager;
               double var4 = var16;
               double var185 = var18 + 0.0625;
               double var238 = var20;
               PositionAndOnGround var3 = new PositionAndOnGround(var4, var185, var238, false);
               var49.setValue612(var3);
               SingleplayerManager var50 = Managers.singleplayerManager;
               double var161 = var16;
               double var187 = var18;
               double var240 = var20;
               PositionAndOnGround var129 = new PositionAndOnGround(var161, var187, var240, false);
               var50.setValue612(var129);
               MINECRAFTCLIENT.player.addCritParticles(var1);
               return;
            case PACKET_STRICT:
               Criticals var342 = this;
               Helper98 var343 = var342.helper98;
               short var353 = 500;
               Integer var354 = Integer.valueOf(var353);
               boolean var344 = var343.method1912(var354);
               if (!var344) {
                  return;
               }
               break;
            case RIGID:
            default:
               return;
            case VANILLA:
               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  return;
               }

               if (MINECRAFTCLIENT.player.input.jumping) {
                  return;
               }

               byte var86;
               if (!RANDOM.nextBoolean()) {
                  var86 = 43;
               } else {
                  var86 = 34;
               }

               byte var316 = var86;
               Random var10 = RANDOM;
               byte var250 = var316;
               double var236 = var10.nextInt(var250);
               double var183 = 1.0 + var236;
               double var159 = 1.0E-7 * var183;
               double var318 = 1.0E-7 + var159;
               SingleplayerManager var91 = Managers.singleplayerManager;
               double var167 = var16;
               double var199 = var18 + 0.10159999877214432;
               double var255 = var318 * 3.0;
               double var201 = var199 + var255;
               double var257 = var20;
               PositionAndOnGround var139 = new PositionAndOnGround(var167, var201, var257, false);
               var91.setValue612(var139);
               SingleplayerManager var92 = Managers.singleplayerManager;
               double var169 = var16;
               double var205 = var18 + 0.02019999921321869;
               double var263 = var318 * 2.0;
               double var207 = var205 + var263;
               double var265 = var20;
               PositionAndOnGround var140 = new PositionAndOnGround(var169, var207, var265, false);
               var92.setValue612(var140);
               SingleplayerManager var93 = Managers.singleplayerManager;
               double var171 = var16;
               double var211 = var18 + 3.239E-4;
               double var269 = var318;
               double var213 = var211 + var269;
               double var271 = var20;
               PositionAndOnGround var141 = new PositionAndOnGround(var171, var213, var271, false);
               var93.setValue612(var141);
               MINECRAFTCLIENT.player.addCritParticles(var1);
               return;
            case GRIM:
               if (!this.isFlag87()) {
                  return;
               }

               Helper98 var100 = this.helper98;
               Integer var146 = 250;
               if (!var100.method1912(var146)) {
                  return;
               }

               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  return;
               }

               float var317 = Managers.manager8.method366();
               float var320 = Managers.manager8.method687();
               SingleplayerManager var109 = Managers.singleplayerManager;
               double var173 = var16;
               double var217 = var18 + 0.0625;
               double var275 = var20;
               float var303 = var317;
               float var309 = var320;
               Full var147 = new Full(var173, var217, var275, var303, var309, false);
               var109.setValue612(var147);
               SingleplayerManager var110 = Managers.singleplayerManager;
               double var175 = var16;
               double var221 = var18 + 0.0625013579;
               double var279 = var20;
               float var304 = var317;
               float var310 = var320;
               Full var148 = new Full(var175, var221, var279, var304, var310, false);
               var110.setValue612(var148);
               SingleplayerManager var111 = Managers.singleplayerManager;
               double var177 = var16;
               double var225 = var18 + 1.3579E-6;
               double var283 = var20;
               float var305 = var317;
               float var311 = var320;
               Full var149 = new Full(var177, var225, var283, var305, var311, false);
               var111.setValue612(var149);
               this.helper98.execute1919();
               return;
            case GRIM_V3:
               if (!this.isFlag87()) {
                  return;
               }

               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  return;
               }

               Aura var22 = Aura.getAuraModule982();
               if (var22 != null) {
                  if (var22.d) {
                     return;
                  }

                  Manager8 var62 = Managers.manager8;
                  float var63 = var62.method366();
                  float var23 = var63;
                  Manager8 var64 = Managers.manager8;
                  float var65 = var64.method687();
                  float var24 = var65;
                  float var66 = var24;
                  float var131 = FLOATVAL;
                  float var67 = var66 + var131;
                  float var132 = -90.0F;
                  float var155 = 90.0F;
                  float var68 = MathHelper.clamp(var67, var132, var155);
                  float var25 = var68;
                  SingleplayerManager var69 = Managers.singleplayerManager;
                  double var163 = var16;
                  double var189 = var18;
                  double var242 = 0.0626;
                  double var191 = var189 + var242;
                  double var244 = var20;
                  float var294 = var23;
                  float var14 = var25;
                  boolean var15 = false;
                  Full var133 = new Full(var163, var191, var244, var294, var14, var15);
                  var69.setValue612(var133);
                  float var70 = var24;
                  float var134 = FLOATVAL;
                  float var71 = var70 - var134;
                  float var135 = -90.0F;
                  float var156 = 90.0F;
                  float var72 = MathHelper.clamp(var71, var135, var156);
                  float var26 = var72;
                  SingleplayerManager var73 = Managers.singleplayerManager;
                  double var165 = var16;
                  double var193 = var18;
                  double var246 = 0.0455;
                  double var195 = var193 + var246;
                  double var248 = var20;
                  float var295 = var23;
                  float var308 = var26;
                  boolean var312 = false;
                  Full var136 = new Full(var165, var195, var248, var295, var308, var312);
                  var73.setValue612(var136);
                  Criticals var74 = this;
                  boolean var137 = true;
                  var74.t = var137;
                  MinecraftClient var75 = MINECRAFTCLIENT;
                  ClientPlayerEntity var76 = var75.player;
                  Entity var138 = var1;
                  var76.addCritParticles(var138);
               } else {
                  Manager8 var327 = Managers.manager8;
                  float var328 = var327.method366();
                  float var323 = var328;
                  Manager8 var329 = Managers.manager8;
                  float var330 = var329.method687();
                  float var324 = var330;
                  float var331 = var324;
                  float var345 = FLOATVAL;
                  float var332 = var331 + var345;
                  float var346 = -90.0F;
                  float var355 = 90.0F;
                  float var333 = MathHelper.clamp(var332, var346, var355);
                  float var325 = var333;
                  SingleplayerManager var334 = Managers.singleplayerManager;
                  double var357 = var16;
                  double var359 = var18;
                  double var363 = 0.0626;
                  double var360 = var359 + var363;
                  double var364 = var20;
                  float var367 = var323;
                  float var321 = var325;
                  boolean var322 = false;
                  Full var347 = new Full(var357, var360, var364, var367, var321, var322);
                  var334.setValue612(var347);
                  float var335 = var324;
                  float var348 = FLOATVAL;
                  float var336 = var335 - var348;
                  float var349 = -90.0F;
                  float var356 = 90.0F;
                  float var337 = MathHelper.clamp(var336, var349, var356);
                  float var326 = var337;
                  SingleplayerManager var338 = Managers.singleplayerManager;
                  double var358 = var16;
                  double var361 = var18;
                  double var365 = 0.0455;
                  double var362 = var361 + var365;
                  double var366 = var20;
                  float var368 = var323;
                  float var369 = var326;
                  boolean var370 = false;
                  Full var350 = new Full(var358, var362, var366, var368, var369, var370);
                  var338.setValue612(var350);
                  Criticals var339 = this;
                  boolean var351 = true;
                  var339.t = var351;
                  MinecraftClient var340 = MINECRAFTCLIENT;
                  ClientPlayerEntity var341 = var340.player;
                  Entity var352 = var1;
                  var341.addCritParticles(var352);
               }

               return;
            case LOW_HOP:
               Managers.manager10.setValue360(0.3425);
               return;
            case NCP:
               Criticals var114 = this;
               Helper98 var115 = var114.helper98;
               short var150 = 500;
               Integer var151 = Integer.valueOf(var150);
               boolean var116 = var115.method1912(var151);
               if (!var116) {
                  return;
               }
         }

         if (MINECRAFTCLIENT.player.isOnGround()) {
            if (!MINECRAFTCLIENT.player.input.jumping) {
               SingleplayerManager var124 = Managers.singleplayerManager;
               double var179 = var16;
               double var229 = var18 + 1.1000000199601345E-7;
               double var287 = var20;
               PositionAndOnGround var152 = new PositionAndOnGround(var179, var229, var287, false);
               var124.setValue612(var152);
               SingleplayerManager var125 = Managers.singleplayerManager;
               double var181 = var16;
               double var233 = var18 + 9.99999993922529E-9;
               double var291 = var20;
               PositionAndOnGround var153 = new PositionAndOnGround(var181, var233, var291, false);
               var125.setValue612(var153);
               this.s = true;
               this.helper98.execute1919();
            }
         }
      }
   }

   private boolean isFlag87() {
      label53: {
         label39: {
            if (this.x.getValue()) {
               if (!this.w.getValue()) {
                  if (!this.isFlag765()) {
                     return false;
                  }

                  Criticals var31 = this;
                  Config var32 = var31.v;
                  Object var33 = var32.getValue();
                  Boolean var34 = (Boolean)var33;
                  boolean var35 = var34;
                  if (!var35) {
                     break label53;
                  }
                  break label39;
               }

               if (!this.isFlag764()) {
                  return false;
               }
            }

            Criticals var14 = this;
            Config var15 = var14.v;
            Object var16 = var15.getValue();
            Boolean var17 = (Boolean)var16;
            boolean var18 = var17;
            if (!var18) {
               break label53;
            }
         }

         if (Helper106.isFlag87()) {
            return false;
         }

         Criticals var21 = this;
         Config var22 = var21.u;
         Object var23 = var22.getValue();
         Boolean var24 = (Boolean)var23;
         boolean var25 = var24;
         if (!var25) {
            return true;
         }

         return !MINECRAFTCLIENT.player.isCrawling();
      }

      Criticals var36 = this;
      Config var37 = var36.u;
      Object var38 = var37.getValue();
      Boolean var39 = (Boolean)var38;
      boolean var40 = var39;
      return !var40 ? true : !MINECRAFTCLIENT.player.isCrawling();
   }

   public boolean isFlag415() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         if (MINECRAFTCLIENT.player.isFallFlying() || MINECRAFTCLIENT.player.isTouchingWater() || MINECRAFTCLIENT.player.isInLava()) {
            return false;
         }

         if (MINECRAFTCLIENT.player.isHoldingOntoLadder()) {
            return false;
         }

         PACKETPACKETSTRICTEnum var3 = this.config6.getValue();
         PACKETPACKETSTRICTEnum var24 = var3;
         PACKETPACKETSTRICTEnum var2 = PACKETPACKETSTRICTEnum.GRIM_V3;
         if (var24 == var2) {
            if (this.v.getValue()) {
               if (Helper106.isFlag87()) {
                  return false;
               }

               MinecraftClient var32 = MINECRAFTCLIENT;
               ClientPlayerEntity var33 = var32.player;
               boolean var34 = var33.isCrawling();
               if (var34) {
                  return false;
               }
            } else {
               MinecraftClient var66 = MINECRAFTCLIENT;
               ClientPlayerEntity var67 = var66.player;
               boolean var68 = var67.isCrawling();
               if (var68) {
                  return false;
               }
            }

            if (!MINECRAFTCLIENT.player.isOnGround()) {
               return false;
            } else if (!this.x.getValue()) {
               return isFlag767();
            } else {
               return !method1028(MINECRAFTCLIENT.player.getEyeY()) ? false : isFlag767();
            }
         } else {
            PACKETPACKETSTRICTEnum var52 = var3;
            PACKETPACKETSTRICTEnum var65 = PACKETPACKETSTRICTEnum.GRIM;
            if (var52 == var65) {
               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  return true;
               }

               MinecraftClient var57 = MINECRAFTCLIENT;
               ClientPlayerEntity var58 = var57.player;
               boolean var59 = var58.isOnGround();
               if (!var59) {
                  return false;
               }
            } else {
               MinecraftClient var69 = MINECRAFTCLIENT;
               ClientPlayerEntity var70 = var69.player;
               boolean var71 = var70.isOnGround();
               if (!var71) {
                  return false;
               }
            }

            return MINECRAFTCLIENT.player.verticalCollision;
         }
      } else {
         return false;
      }
   }

   public boolean isFlag764() {
      Box var8 = MINECRAFTCLIENT.player.getBoundingBox();
      BlockPos var29 = MINECRAFTCLIENT.player.getBlockPos();

      for (BlockPos var4 : Helper137.method2139(var8, var29)) {
         ClientWorld var18 = MINECRAFTCLIENT.world;
         BlockPos var30 = var4;
         BlockState var5 = var18.getBlockState(var30);
         ClientWorld var21 = MINECRAFTCLIENT.world;
         BlockPos var32 = var4.up();
         BlockState var6 = var21.getBlockState(var32);
         if (var5.blocksMovement() && var6.blocksMovement()) {
            return true;
         }
      }

      return false;
   }

   public boolean isFlag765() {
      for (BlockPos var4 : Helper137.method2141(MINECRAFTCLIENT.player.getBoundingBox())) {
         ClientWorld var16 = MINECRAFTCLIENT.world;
         BlockPos var2 = var4;
         if (var16.getBlockState(var2).blocksMovement()) {
            return true;
         }
      }

      return false;
   }

   public BlockPos getBlockPos406() {
      Box var11 = MINECRAFTCLIENT.player.getBoundingBox().expand(2.0E-4);
      double[] var12 = ARRAY;
      int var13 = var12.length;
      int var14 = 0;

      while (true) {
         int var41 = var14;
         int var85 = var13;
         if (var41 >= var85) {
            return null;
         }

         double[] var43 = var12;
         int var86 = var14;
         double var15 = var43[var86];
         double[] var17 = ARRAY;
         int var18 = var17.length;
         int var19 = 0;

         while (true) {
            int var50 = var19;
            int var87 = var18;
            if (var50 >= var87) {
               var14++;
               break;
            }

            double[] var51 = var17;
            int var88 = var19;
            double var20 = var51[var88];
            double var102 = MINECRAFTCLIENT.player.getX();
            double var6 = var15;
            double var104 = var102 + var6;
            double var111 = MINECRAFTCLIENT.player.getY();
            double var114 = MINECRAFTCLIENT.player.getZ();
            double var9 = var20;
            double var116 = var114 + var9;
            Mutable var54 = new Mutable(var104, var111, var116);
            Mutable var22 = var54;

            for (int var23 = 1; var23 <= 2; var23++) {
               int[] var24 = ARRAY1;
               int var25 = var24.length;
               int var26 = 0;

               while (true) {
                  int var61 = var26;
                  int var90 = var25;
                  if (var61 >= var90) {
                     break;
                  }

                  int[] var62 = var24;
                  int var91 = var26;
                  int var27 = var62[var91];
                  int[] var28 = ARRAY1;
                  int var29 = var28.length;
                  int var30 = 0;

                  while (true) {
                     int var68 = var30;
                     int var92 = var29;
                     if (var68 >= var92) {
                        var26++;
                        break;
                     }

                     int[] var69 = var28;
                     int var93 = var30;
                     int var31 = var69[var93];
                     Mutable var71 = var22;
                     int var94 = var27;
                     int var5 = var31;
                     BlockPos var72 = var71.add(var94, 0, var5);
                     int var95 = var23;
                     BlockPos var32 = var72.up(var95);
                     ClientWorld var75 = MINECRAFTCLIENT.world;
                     BlockPos var96 = var32;
                     if (!var75.isAir(var96)) {
                        BlockPos var107 = var32;
                        Box var77 = new Box(var107);
                        Box var97 = var11;
                        if (var77.intersects(var97)) {
                           ClientWorld var80 = MINECRAFTCLIENT.world;
                           BlockPos var98 = var32;
                           BlockState var82 = var80.getBlockState(var98);
                           ClientWorld var100 = MINECRAFTCLIENT.world;
                           BlockPos var108 = var32;
                           if (var82.isFullCube(var100, var108)) {
                              return var32;
                           }
                        }

                        var30++;
                     } else {
                        var30++;
                     }
                  }
               }
            }

            var19++;
         }
      }
   }

   private boolean getBoolean814() {
      Vec3d var16 = MINECRAFTCLIENT.player.getEyePos();
      ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
      double var24 = var16.x - 0.3;
      double var29 = var16.y + 0.5;
      double var34 = var16.z - 0.3;
      double var39 = var16.x + 0.3;
      double var44 = var16.y + 1.0;
      double var49 = var16.z + 0.3;
      Box var2 = new Box(var24, var29, var34, var39, var44, var49);
      return Velocity.method922(var20, var2);
   }

   public static boolean isFlag767() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         boolean var16;
         if (!MINECRAFTCLIENT.player.isFallFlying()) {
            if (method1028(MINECRAFTCLIENT.player.getY() + 0.1)) {
               var16 = true;
            } else {
               var16 = false;
            }
         } else {
            var16 = false;
         }

         return var16;
      } else {
         return false;
      }
   }

   public static boolean method1028(double var0) {
      if (MINECRAFTCLIENT.player != null) {
         return MINECRAFTCLIENT.world == null ? false : method1180(MINECRAFTCLIENT.player, var0);
      } else {
         return false;
      }
   }

   public static boolean method1180(PlayerEntity var0, double var1) {
      if (var0 != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         Box var19 = var0.getBoundingBox().contract(1.0E-5, 0.0, 1.0E-5);
         double var64 = var19.minX;
         double var80 = var19.minZ;
         double var82 = var19.maxX;
         double var84 = var1 + 0.1;
         double var87 = var19.maxZ;
         Box var30 = new Box(var64, var1, var80, var82, var84, var87);
         Box var20 = var30;
         double var32 = var20.minX;
         double var67 = var20.minY;
         double var75 = var20.minZ;
         BlockPos var34 = BlockPos.ofFloored(var32, var67, var75);
         double var55 = var20.maxX;
         double var72 = var20.maxY;
         double var78 = var20.maxZ;
         BlockPos var57 = BlockPos.ofFloored(var55, var72, var78);

         for (BlockPos var22 : BlockPos.iterate(var34, var57)) {
            ClientWorld var44 = MINECRAFTCLIENT.world;
            BlockPos var58 = var22;
            BlockState var46 = var44.getBlockState(var58);
            ClientWorld var60 = MINECRAFTCLIENT.world;
            BlockPos var69 = var22;
            VoxelShape var24 = var46.getCollisionShape(var60, var69);
            if (!var24.isEmpty()) {
               Box var50 = var20;
               Box var62 = var24.getBoundingBox();
               BlockPos var70 = var22;
               Box var63 = var62.offset(var70);
               if (var50.intersects(var63)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public PACKETPACKETSTRICTEnum method1181() {
      return this.config6.getValue();
   }

   public boolean isFlag768() {
      return this.config2.getValue();
   }

   static {
      double[] var4 = new double[]{0.3, -0.3};
      ARRAY = var4;
      int[] var6 = new int[]{1, 0, -1};
      ARRAY1 = var6;
   }
}
