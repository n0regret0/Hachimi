package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.CHEATPLACEEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DamagePacketEnum;
import net.hachimi.client.api.enums.DisableLimitEnum;
import net.hachimi.client.api.enums.GRIMNCPEnum;
import net.hachimi.client.api.enums.NORMALPACKETEnum;
import net.hachimi.client.api.enums.NORMALPACKETEnum2;
import net.hachimi.client.api.enums.NormalHeadOnlyEnum;
import net.hachimi.client.api.enums.NormalPacketEnum3;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.VANILLAGRIMEnum;
import net.hachimi.client.api.enums.VanillaNCPEnum;
import net.hachimi.client.api.model.Data9;
import net.hachimi.client.api.module.Concurrent;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.PlayerMoveC2SPacketAccessor;
import net.hachimi.client.util.GlobalHelper;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AntiCheat extends Concurrent {
   private static AntiCheat antiCheatModule;
   public static final float FLOATVAL = (float)(Math.pow(0.20000000298023224, 3.0) * 8.0 * 0.15 - 0.001);
   Config<CHEATPLACEEnum> config;
   Config<GRIMNCPEnum> config1;
   Config<Boolean> config2;
   Config<Double> config3;
   Config<VANILLAGRIMEnum> config4;
   Config<Boolean> config5;
   Config<Boolean> config6;
   Config<VanillaNCPEnum> config7;
   Config<NORMALPACKETEnum2> config8;
   Config<NormalPacketEnum3> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Float> config16;
   Config<NormalPacketEnum3> config17;
   Config<Float> config18;
   Config<NORMALPACKETEnum> config19;
   Config<Boolean> config20;
   Config<Boolean> config21;
   Config<Boolean> config22;
   Config<NormalHeadOnlyEnum> config23;
   Config<DisableLimitEnum> z;
   Config<Boolean> y;
   private final Helper98 x;
   private float w;
   private boolean v;
   private final GlobalHelper u;

   public static AntiCheat getAntiCheatModule756() {
      return antiCheatModule;
   }

   public AntiCheat() {
      super("AntiCheat", "Settings for anticheat configs", COMBATMISCEnum.CLIENT);
      CHEATPLACEEnum var258 = CHEATPLACEEnum.CHEAT;
      CHEATPLACEEnum[] var351 = CHEATPLACEEnum.values();
      EnumConfig var100 = new EnumConfig<>("Page", "The pages", var258, var351);
      Config var44 = this.register(var100);
      this.config = var44;
      GRIMNCPEnum var261 = GRIMNCPEnum.GRIM;
      GRIMNCPEnum[] var353 = GRIMNCPEnum.values();
      EnumConfig var101 = new EnumConfig<>("Mode", "Applies anticheat optimizations", var261, var353, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.CHEAT;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var46 = this.register(var101);
      this.config1 = var46;
      Boolean var265 = true;
      BooleanConfig var102 = new BooleanConfig("Pick", "Use pick to swap item (SwapAction-Pick)", var265, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.CHEAT;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var48 = this.register(var102);
      this.config2 = var48;
      Double var270 = 0.0;
      Double var360 = 1.0;
      Double var423 = 2.0;
      NumberConfig var103 = new NumberConfig<>("Damage", "Multiplier for mining progress required", var270, var360, var423, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.CHEAT;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var50 = this.register(var103);
      this.config3 = var50;
      VANILLAGRIMEnum var273 = VANILLAGRIMEnum.VANILLA;
      VANILLAGRIMEnum[] var363 = new VANILLAGRIMEnum[3];
      VANILLAGRIMEnum var11 = VANILLAGRIMEnum.VANILLA;
      var363[0] = var11;
      VANILLAGRIMEnum var452 = VANILLAGRIMEnum.GRIM;
      var363[1] = var452;
      VANILLAGRIMEnum var453 = VANILLAGRIMEnum.GRIM_STRICT;
      var363[2] = var453;
      EnumConfig var104 = new EnumConfig<>("MiningMode", "Mine packet mode (Vanilla / Grim / GrimStrict)", var273, var363, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.CHEAT;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var52 = this.register(var104);
      this.config4 = var52;
      Boolean var277 = false;
      BooleanConfig var105 = new BooleanConfig("WebJumpFix", "Fixes sprint jumping in webs on Grim", var277, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.CHEAT;
         boolean var7;
         if (var4 == var2) {
            if (this.isFlag771()) {
               var7 = true;
            } else {
               var7 = false;
            }
         } else {
            var7 = false;
         }

         return var7;
      });
      Config var54 = this.register(var105);
      this.config5 = var54;
      Boolean var281 = false;
      BooleanConfig var106 = new BooleanConfig(
         "Limiter", "Limits outbound packets per second (280/320 Global, 90/100 Interacts) to prevent packet flood kicks", var281, () -> {
            Object var4 = this.config.getValue();
            CHEATPLACEEnum var2 = CHEATPLACEEnum.CHEAT;
            boolean var6;
            if (var4 == var2) {
               var6 = true;
            } else {
               var6 = false;
            }

            return var6;
         }
      );
      Config var56 = this.register(var106);
      this.config6 = var56;
      VanillaNCPEnum var284 = VanillaNCPEnum.Vanilla;
      VanillaNCPEnum[] var371 = VanillaNCPEnum.values();
      EnumConfig var107 = new EnumConfig<>("Placement", "Check if the direction can be clicked (used to bypass anti cheat)", var284, var371, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var58 = this.register(var107);
      this.config7 = var58;
      NORMALPACKETEnum2 var287 = NORMALPACKETEnum2.PACKET;
      NORMALPACKETEnum2[] var373 = NORMALPACKETEnum2.values();
      EnumConfig var108 = new EnumConfig<>("Place", "Place mode", var287, var373, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var60 = this.register(var108);
      this.config8 = var60;
      NormalPacketEnum3 var290 = NormalPacketEnum3.Normal;
      NormalPacketEnum3[] var375 = NormalPacketEnum3.values();
      EnumConfig var109 = new EnumConfig<>("PlaceSwing", "Swing side for block interaction", var290, var375, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var62 = this.register(var109);
      this.config9 = var62;
      Boolean var294 = true;
      BooleanConfig var110 = new BooleanConfig("MultiPlace", "Allows placement on unconfirmed blocks", var294, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var64 = this.register(var110);
      this.config10 = var64;
      Boolean var298 = true;
      BooleanConfig var111 = new BooleanConfig("MultiPoint", "Use the closest hit vector for block interaction", var298, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var66 = this.register(var111);
      this.config11 = var66;
      Boolean var302 = true;
      BooleanConfig var112 = new BooleanConfig("ClosestDirection", "Use the closest direction for block interaction", var302, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var68 = this.register(var112);
      this.config12 = var68;
      Boolean var306 = false;
      BooleanConfig var113 = new BooleanConfig("GrimAirplace", "Allow you air place on Grim AntiCheat (Version restrictions)", var306, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var8;
         if (var4 == var2) {
            if (this.isFlag771()) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = false;
         }

         return var8;
      });
      Config var70 = this.register(var113);
      this.config13 = var70;
      Boolean var310 = false;
      BooleanConfig var114 = new BooleanConfig("SneakingSpoof", "When interact block is clickable send sneak packet", var310, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var72 = this.register(var114);
      this.config14 = var72;
      Boolean var314 = false;
      BooleanConfig var115 = new BooleanConfig("NoScreenClose", "Prevents the server from closing your inventory screen", var314, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var7;
         if (var4 == var2) {
            if (this.isFlag771()) {
               var7 = true;
            } else {
               var7 = false;
            }
         } else {
            var7 = false;
         }

         return var7;
      });
      Config var74 = this.register(var115);
      this.config15 = var74;
      Float var318 = 0.0F;
      Float var396 = 2.0F;
      Float var433 = 25.0F;
      NumberConfig var116 = new NumberConfig<>("PlaceThreshold", "Max ticks to place on entities", var318, var396, var433, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.PLACE;
         boolean var9;
         if (var4 == var2) {
            Object var7 = this.config1.getValue();
            GRIMNCPEnum var10 = GRIMNCPEnum.VANILLA;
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
      Config var76 = this.register(var116);
      this.config16 = var76;
      NormalPacketEnum3 var321 = NormalPacketEnum3.Normal;
      NormalPacketEnum3[] var398 = NormalPacketEnum3.values();
      EnumConfig var117 = new EnumConfig<>("AttackSwing", "Swing side for attack entity", var321, var398, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ATTACK;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var78 = this.register(var117);
      this.config17 = var78;
      Float var325 = 0.0F;
      Float var401 = 1.0F;
      Float var437 = 20.0F;
      NumberConfig var118 = new NumberConfig<>("AttackDelay", "Delay (tick) for break crystal", var325, var401, var437, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ATTACK;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var80 = this.register(var118);
      this.config18 = var80;
      NORMALPACKETEnum var328 = NORMALPACKETEnum.NORMAL;
      NORMALPACKETEnum[] var403 = NORMALPACKETEnum.values();
      EnumConfig var119 = new EnumConfig<>("Attack", "Attack mode", var328, var403, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ATTACK;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var82 = this.register(var119);
      this.config19 = var82;
      Boolean var332 = false;
      BooleanConfig var120 = new BooleanConfig("NoBadSlot", "Cancel duplicate slot change packets", var332, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ATTACK;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var84 = this.register(var120);
      this.config20 = var84;
      Boolean var336 = false;
      BooleanConfig var121 = new BooleanConfig("MovementSync", "Fixes movement on Grim when rotating", var336, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ROTATE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var86 = this.register(var121);
      this.config21 = var86;
      Boolean var340 = false;
      BooleanConfig var122 = new BooleanConfig("MouseSensFix", "Fixes movement on Grim when applying mouse sensitivity", var340, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ROTATE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var88 = this.register(var122);
      this.config22 = var88;
      NormalHeadOnlyEnum var343 = NormalHeadOnlyEnum.Normal;
      NormalHeadOnlyEnum[] var414 = NormalHeadOnlyEnum.values();
      EnumConfig var123 = new EnumConfig<>("Animation", "Rotation apply player animation", var343, var414, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ROTATE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var90 = this.register(var123);
      this.config23 = var90;
      DisableLimitEnum var346 = DisableLimitEnum.Disable;
      DisableLimitEnum[] var416 = DisableLimitEnum.values();
      EnumConfig var124 = new EnumConfig<>("RotateBack", "Snap back to bypass the grim check", var346, var416, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ROTATE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var92 = this.register(var124);
      this.z = var92;
      Boolean var350 = false;
      BooleanConfig var125 = new BooleanConfig("RaytraceFix", "Allows you to spoof your raytrace", var350, () -> {
         Object var4 = this.config.getValue();
         CHEATPLACEEnum var2 = CHEATPLACEEnum.ROTATE;
         boolean var7;
         if (var4 == var2) {
            if (this.isFlag772()) {
               var7 = true;
            } else {
               var7 = false;
            }
         } else {
            var7 = false;
         }

         return var7;
      });
      Config var94 = this.register(var125);
      this.y = var94;
      Helper98 var95 = new Helper98();
      this.x = var95;
      this.w = 0.0F / 0.0F;
      GlobalHelper var97 = new GlobalHelper();
      this.u = var97;
      antiCheatModule = this;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      Helper144.execute51();
   }

   @EventListener(priority = 10000)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label132: {
               if (!this.v) {
                  if (!var1.isCanceled() && var1.getPacket417() instanceof PlayerActionC2SPacket var11) {
                     Action var32 = var11.getAction();
                     Action var3 = Action.START_DESTROY_BLOCK;
                     if (var32 == var3 && var11.getPos().getY() != -999) {
                        SpeedMine var186 = SpeedMine.getSpeedMineModule1560();
                        boolean var146;
                        if (var186 != null && var186.isFlag84()) {
                           Object var42 = var186.getConfig1578().getValue();
                           DamagePacketEnum var148 = DamagePacketEnum.Damage;
                           if (var42 == var148) {
                              var146 = true;
                           } else {
                              var146 = false;
                           }
                        } else {
                           var146 = true;
                        }

                        if (var146) {
                           VANILLAGRIMEnum var14 = this.config4.getValue();
                           VANILLAGRIMEnum var48 = var14;
                           VANILLAGRIMEnum var149 = VANILLAGRIMEnum.GRIM_STRICT;
                           if (var48 == var149) {
                              this.v = true;

                              try {
                                 Managers.singleplayerManager.setValue614(var1x -> {
                                    Action var3x = Action.STOP_DESTROY_BLOCK;
                                    BlockPos var7x = var11.getPos();
                                    Direction var8x = var11.getDirection();
                                    return new PlayerActionC2SPacket(var3x, var7x, var8x, var1x);
                                 });
                              } catch (Throwable var196) {
                                 this.v = false;
                                 throw var196;
                              }

                              this.v = false;
                           } else {
                              VANILLAGRIMEnum var49 = var14;
                              VANILLAGRIMEnum var150 = VANILLAGRIMEnum.GRIM;
                              if (var49 == var150) {
                                 this.v = true;

                                 try {
                                    Managers.singleplayerManager.setValue614(var0 -> {
                                       Action var2 = Action.START_DESTROY_BLOCK;
                                       BlockPos var3x = new BlockPos(0, -999, 0);
                                       Direction var7x = Direction.UP;
                                       return new PlayerActionC2SPacket(var2, var3x, var7x, var0);
                                    });
                                 } catch (Throwable var195) {
                                    this.v = false;
                                    throw var195;
                                 }

                                 this.v = false;
                              }
                           }
                        }
                     }
                  }

                  AntiCheat var53 = this;
                  boolean var54 = var53.isFlag772();
                  if (!var54) {
                     break label132;
                  }
               } else {
                  AntiCheat var197 = this;
                  boolean var198 = var197.isFlag772();
                  if (!var198) {
                     break label132;
                  }
               }

               if (this.y.getValue() && var1.getPacket417() instanceof PlayerInteractBlockC2SPacket var183) {
                  Helper98 var67 = this.x;
                  Integer var155 = 250;
                  if (var67.method1912(var155)) {
                     BlockHitResult var188 = var183.getBlockHitResult();
                     BlockPos var191 = var188.getBlockPos();
                     Vec3d var192 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var77 = var191.toCenterPos();
                     Direction var157 = var188.getSide();
                     Vec3d var15 = var77.offset(var157, 0.5);
                     ClientWorld var80 = MINECRAFTCLIENT.world;
                     Vec3d var6 = var192;
                     Vec3d var7 = var15;
                     ShapeType var8 = ShapeType.COLLIDER;
                     FluidHandling var9 = FluidHandling.NONE;
                     ClientPlayerEntity var182 = MINECRAFTCLIENT.player;
                     RaycastContext var158 = new RaycastContext(var6, var7, var8, var9, var182);
                     BlockHitResult var16 = var80.raycast(var158);
                     Box var17 = MINECRAFTCLIENT.player.getBoundingBox().stretch(0.0, 0.15, 0.0);
                     ClientWorld var87 = MINECRAFTCLIENT.world;
                     Box var161 = var17;
                     if (var87.isSpaceEmpty(var161) && var16 != null) {
                        Type var91 = var16.getType();
                        Type var162 = Type.BLOCK;
                        if (var91 == var162) {
                           BlockPos var93 = var16.getBlockPos();
                           BlockPos var163 = var191;
                           if (!var93.equals(var163)) {
                              this.w = -75.0F;
                              this.x.execute1919();
                           }
                        }
                     }
                  }
               }
            }

            if (var1.getPacket417() instanceof PlayerMoveC2SPacket var184 && var184.changesLook() && !Float.isNaN(this.w)) {
               PlayerMoveC2SPacketAccessor var110 = (PlayerMoveC2SPacketAccessor)(Object)var184;
               float var166 = this.w;
               var110.hookSetPitch(var166);
               this.w = 0.0F / 0.0F;
            }

            if (this.config20.getValue() && var1.getPacket417() instanceof UpdateSelectedSlotC2SPacket var185) {
               int var124 = Managers.manager6.method77();
               int var169 = var185.getSelectedSlot();
               if (var124 == var169) {
                  var1.cancel();
               }
            }

            if (this.config6.getValue() && !var1.isCanceled()) {
               GlobalHelper var134 = this.u;
               Packet var171 = var1.getPacket417();
               if (var134.method824(var171)) {
                  var1.cancel();
               }
            }
         }
      }
   }

   @EventListener
   public void onBlockListConfigAddEvent(BlockListConfigAddEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.POST;
      if (var4 == var3) {
         Config var6 = var1.getConfig97();
         Config var14 = this.y;
         if (var6 == var14 && !this.y.getValue()) {
            this.w = 0.0F / 0.0F;
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.isFlag771() && this.config15.getValue()) {
               Packet var4 = var1.getPacket417();
               if (var4 instanceof CloseScreenS2CPacket && ((CloseScreenS2CPacket)var4).getSyncId() == 0) {
                  var1.cancel();
               }
            }
         }
      }
   }

   public static void method758(NormalPacketEnum3 var0, Hand var1) {
      if (MINECRAFTCLIENT.player != null) {
         switch (var0) {
            case Normal:
               MINECRAFTCLIENT.player.swingHand(var1);
               SingleplayerManager var11 = Managers.singleplayerManager;
               HandSwingC2SPacket var15 = new HandSwingC2SPacket(var1);
               var11.setValue612(var15);
               break;
            case Packet:
               SingleplayerManager var8 = Managers.singleplayerManager;
               HandSwingC2SPacket var3 = new HandSwingC2SPacket(var1);
               var8.setValue612(var3);
               break;
            case Render:
               MINECRAFTCLIENT.player.swingHand(var1);
         }
      }
   }

   public void setValue759(Hand var1) {
      method758(this.config17.getValue(), var1);
   }

   public void setValue760(Hand var1) {
      method758(this.config9.getValue(), var1);
   }

   public void method203(int var1, int var2) {
      if (this.config2.getValue()) {
         Manager6 var11 = Managers.manager6;
         SlotActionType var6 = SlotActionType.PICKUP;
         int var12 = var11.method629(var1, 0, var6);
         Manager6 var13 = Managers.manager6;
         int var20 = var2 + 36;
         SlotActionType var27 = SlotActionType.PICKUP;
         int var14 = var13.method629(var20, 0, var27);
         Manager6 var15 = Managers.manager6;
         SlotActionType var28 = SlotActionType.PICKUP;
         int var16 = var15.method629(var1, 0, var28);
      } else {
         Manager6 var17 = Managers.manager6;
         SlotActionType var29 = SlotActionType.SWAP;
         int var18 = var17.method629(var1, var2, var29);
      }
   }

   public boolean isFlag86() {
      return this.config2.getValue();
   }

   public boolean isFlag87() {
      return this.config14.getValue();
   }

   public VanillaNCPEnum getVanillaNCPEnum761() {
      return this.config7.getValue();
   }

   public NormalPacketEnum3 getNormalPacketEnum3762() {
      return this.config17.getValue();
   }

   public NormalPacketEnum3 getNormalPacketEnum3763() {
      return this.config9.getValue();
   }

   public float method137() {
      return this.config18.getValue();
   }

   public boolean isFlag415() {
      Object var4 = this.config19.getValue();
      NORMALPACKETEnum var2 = NORMALPACKETEnum.PACKET;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag764() {
      Object var4 = this.config8.getValue();
      NORMALPACKETEnum2 var2 = NORMALPACKETEnum2.PACKET;
      boolean var8;
      if (var4 != var2) {
         Object var7 = this.config8.getValue();
         NORMALPACKETEnum2 var9 = NORMALPACKETEnum2.SOUND_PACKET;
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

   public boolean isFlag765() {
      Object var4 = this.config8.getValue();
      NORMALPACKETEnum2 var2 = NORMALPACKETEnum2.SOUND_PACKET;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean getBoolean814() {
      return this.config10.getValue();
   }

   public boolean isFlag767() {
      return this.config11.getValue();
   }

   public boolean isFlag768() {
      return this.config12.getValue();
   }

   public boolean isFlag769() {
      boolean var8;
      if (this.isFlag771()) {
         if (this.config13.getValue()) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public double method138() {
      return this.config3.getValue();
   }

   public double method139() {
      return this.config3.getValue();
   }

   public boolean isFlag770() {
      return this.isFlag769();
   }

   public boolean isFlag771() {
      Object var4 = this.config1.getValue();
      GRIMNCPEnum var2 = GRIMNCPEnum.GRIM;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag772() {
      Object var4 = this.config1.getValue();
      GRIMNCPEnum var2 = GRIMNCPEnum.N_C_P;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag773() {
      if (!this.config21.getValue()) {
         return false;
      }

      Disabler var2 = Disabler.getDisablerModule1260();
      boolean var12;
      if (var2 != null) {
         if (!var2.isFlag84()) {
            var12 = true;
         } else {
            var12 = false;
         }
      } else {
         var12 = true;
      }

      return var12;
   }

   public DisableLimitEnum getDisableLimitEnum774() {
      return this.z.getValue();
   }

   public boolean isFlag775() {
      return this.config22.getValue();
   }

   public NormalHeadOnlyEnum getNormalHeadOnlyEnum776() {
      return this.config23.getValue();
   }

   public boolean isFlag777() {
      return this.config10.getValue();
   }

   public boolean isFlag778() {
      return this.config11.getValue();
   }

   public boolean isFlag779() {
      return this.config12.getValue();
   }

   public boolean isFlag780() {
      Object var4 = this.config8.getValue();
      NORMALPACKETEnum2 var2 = NORMALPACKETEnum2.PACKET;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag781() {
      return this.config14.getValue();
   }

   public NORMALPACKETEnum getNORMALPACKETEnum782() {
      return this.config19.getValue();
   }

   public VANILLAGRIMEnum getVANILLAGRIMEnum783() {
      return this.config4.getValue();
   }

   public boolean isFlag784() {
      if (this.isFlag771()) {
         Object var6 = this.config4.getValue();
         VANILLAGRIMEnum var2 = VANILLAGRIMEnum.GRIM_STRICT;
         if (var6 == var2) {
            return true;
         }
      }

      return false;
   }

   public boolean isFlag785() {
      boolean var8;
      if (this.isFlag771() && this.config5.getValue()) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public int method76() {
      Object var4 = this.config1.getValue();
      GRIMNCPEnum var2 = GRIMNCPEnum.VANILLA;
      int var11;
      if (var4 == var2) {
         var11 = 0;
      } else {
         var11 = Math.round(this.config16.getValue() * 10.0F);
      }

      return var11;
   }

   public boolean isFlag786() {
      Object var4 = this.config4.getValue();
      VANILLAGRIMEnum var2 = VANILLAGRIMEnum.GRIM_STRICT;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public NormalPacketEnum6 getNormalPacketEnum6787() {
      return NormalPacketEnum6.valueOf(this.config17.getValue().name());
   }

   public NormalPacketEnum6 getNormalPacketEnum6788() {
      return NormalPacketEnum6.valueOf(this.config9.getValue().name());
   }

   public boolean isFlag789() {
      return this.config6.getValue();
   }

   public boolean isFlag790() {
      boolean var10;
      if (this.config6.getValue()) {
         GlobalHelper var8 = this.u;
         Data9 var12 = this.u.getData9820();
         if (var8.method823(var12)) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   public int method77() {
      GlobalHelper var3 = this.u;
      Data9 var6 = this.u.getData9820();
      return var3.method822(var6);
   }

   public int method396() {
      return this.u.getData9820().intVal();
   }

   public boolean method618(Packet<?> var1) {
      return this.u.method824(var1);
   }

   public boolean isFlag791() {
      return this.isFlag769();
   }

   public boolean isFlag792() {
      return this.isFlag764();
   }
}
