package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.IDLECALCEnum;
import net.hachimi.client.api.enums.LIGHTERCRYSTALAURAEnum;
import net.hachimi.client.api.enums.NONEPAUSECARTEnum;
import net.hachimi.client.api.enums.NORMALPACKETEnum4;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.LivingEntityDamageEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager3;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper12;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AutoMineCart extends Toggle {
   private static AutoMineCart autoMineCartModule;
   Config<Float> config1;
   Config<Integer> config2;
   Config<Integer> config6;
   Config<Integer> config7;
   Config<Integer> config8;
   Config<Integer> config9;
   Config<Boolean> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<NORMALPACKETEnum4> config15;
   Config<LIGHTERCRYSTALAURAEnum> config16;
   Config<NONEPAUSECARTEnum> config17;
   Config<Boolean> config18;
   Config<Boolean> config19;
   Config<Boolean> config20;
   Config<Float> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Float> u;
   Config<Color> t;
   Config<Color> s;
   Config<Color> r;
   Config<Color> q;
   Config<Color> p;
   Config<Color> o;
   Config<Color> n;
   Config<Color> m;
   Config<Boolean> l;
   Config<Float> k;
   Config<Color> j;
   Config<Boolean> i;
   Config<Color> h;
   Config<Boolean> g;
   Config<Color> f;
   private IDLECALCEnum e;
   private int d;
   private int c;
   private int b;
   private int a;
   private BlockPos blockPos;
   private BlockPos blockPos21;
   private PlayerEntity playerEntity;
   private float floatVal;
   private float floatVal22;
   private long longVal;
   private float floatVal23;
   private float floatVal24;
   private boolean flag;
   private boolean flag25;

   public AutoMineCart() {
      super("AutoMineCart", "Places TNT minecarts on rails under targets and ignites them", COMBATMISCEnum.DEV);
      Float var391 = 1.0F;
      Float var527 = 5.0F;
      Float var605 = 15.0F;
      NumberConfig var160 = new NumberConfig<>("Range", "Target search range", var391, var527, var605);
      Config var67 = this.register(var160);
      this.config1 = var67;
      Integer var395 = 0;
      Integer var530 = 2;
      Integer var607 = 20;
      NumberConfig var161 = new NumberConfig<>("RailDelay", "Ticks to wait after placing rail", var395, var530, var607);
      Config var69 = this.register(var161);
      this.config2 = var69;
      Integer var399 = 0;
      Integer var533 = 2;
      Integer var609 = 20;
      NumberConfig var162 = new NumberConfig<>("CartDelay", "Ticks to wait after placing cart", var399, var533, var609);
      Config var71 = this.register(var162);
      this.config6 = var71;
      Integer var403 = 0;
      Integer var536 = 3;
      Integer var611 = 20;
      NumberConfig var163 = new NumberConfig<>("IgniteDelay", "Ticks to wait after igniting", var403, var536, var611);
      Config var73 = this.register(var163);
      this.config7 = var73;
      Integer var407 = 0;
      Integer var539 = 5;
      Integer var613 = 40;
      NumberConfig var164 = new NumberConfig<>("IgniteRetryDelay", "Ticks before retrying a failed ignite", var407, var539, var613);
      Config var75 = this.register(var164);
      this.config8 = var75;
      Integer var411 = 0;
      Integer var542 = 0;
      Integer var615 = 10;
      NumberConfig var165 = new NumberConfig<>("LimitPlacements", "Max carts per cycle (0 = unlimited)", var411, var542, var615);
      Config var77 = this.register(var165);
      this.config9 = var77;
      Boolean var415 = false;
      BooleanConfig var166 = new BooleanConfig("MultiPlace", "Place multiple carts before igniting", var415);
      Config var79 = this.register(var166);
      this.config10 = var79;
      Boolean var419 = false;
      BooleanConfig var167 = new BooleanConfig("InstantPlace", "Skip rail stage, place cart directly onto existing rail", var419);
      Config var81 = this.register(var167);
      this.config11 = var81;
      Boolean var423 = true;
      BooleanConfig var168 = new BooleanConfig("CheckRail", "Verify rail exists before placing cart", var423);
      Config var83 = this.register(var168);
      this.config12 = var83;
      Boolean var427 = false;
      BooleanConfig var169 = new BooleanConfig("BreakRail", "Break rail with pickaxe after igniting", var427);
      Config var85 = this.register(var169);
      this.config13 = var85;
      Boolean var431 = false;
      BooleanConfig var170 = new BooleanConfig("GhostSwitch", "Ghost switch bypass when swapping hotbar slots", var431);
      Config var87 = this.register(var170);
      this.config14 = var87;
      NORMALPACKETEnum4 var434 = NORMALPACKETEnum4.NORMAL;
      NORMALPACKETEnum4[] var549 = NORMALPACKETEnum4.values();
      EnumConfig var171 = new EnumConfig<>("PlaceMode", "How to send block place packets", var434, var549);
      Config var89 = this.register(var171);
      this.config15 = var89;
      LIGHTERCRYSTALAURAEnum var437 = LIGHTERCRYSTALAURAEnum.LIGHTER;
      LIGHTERCRYSTALAURAEnum[] var551 = LIGHTERCRYSTALAURAEnum.values();
      EnumConfig var172 = new EnumConfig<>("IgniteMode", "How to ignite the TNT minecart", var437, var551);
      Config var91 = this.register(var172);
      this.config16 = var91;
      NONEPAUSECARTEnum var440 = NONEPAUSECARTEnum.NONE;
      NONEPAUSECARTEnum[] var553 = NONEPAUSECARTEnum.values();
      EnumConfig var173 = new EnumConfig<>("PauseMode", "Pause when BedAura / CrystalAura fires", var440, var553);
      Config var93 = this.register(var173);
      this.config17 = var93;
      Boolean var444 = false;
      BooleanConfig var174 = new BooleanConfig("OnlyHole", "Only target players inside a hole", var444);
      Config var95 = this.register(var174);
      this.config18 = var95;
      Boolean var448 = false;
      BooleanConfig var175 = new BooleanConfig("OnlySelfHole", "Only run when you are inside a hole", var448);
      Config var97 = this.register(var175);
      this.config19 = var97;
      Boolean var452 = false;
      BooleanConfig var176 = new BooleanConfig("AutoDisable", "Disable after completing one ignite cycle", var452);
      Config var99 = this.register(var176);
      this.config20 = var99;
      Float var456 = 0.0F;
      Float var559 = 0.0F;
      Float var617 = 100.0F;
      NumberConfig var177 = new NumberConfig<>("DisableThreshold", "Disable after target takes this much damage (0 = off)", var456, var559, var617);
      Config var101 = this.register(var177);
      this.z = var101;
      Boolean var460 = true;
      BooleanConfig var178 = new BooleanConfig("AutoIgnite", "Ignite immediately when cart is placed", var460);
      Config var103 = this.register(var178);
      this.y = var103;
      Boolean var464 = true;
      BooleanConfig var179 = new BooleanConfig("Render", "Enable ESP rendering", var464);
      Config var105 = this.register(var179);
      this.x = var105;
      Boolean var468 = true;
      BooleanConfig var180 = new BooleanConfig("Filled", "Render filled box", var468, () -> this.x.getValue());
      Config var107 = this.register(var180);
      this.w = var107;
      Boolean var472 = true;
      BooleanConfig var181 = new BooleanConfig("Outline", "Render outline box", var472, () -> this.x.getValue());
      Config var109 = this.register(var181);
      this.v = var109;
      Float var476 = 0.5F;
      Float var570 = 1.0F;
      Float var619 = 4.0F;
      NumberConfig var182 = new NumberConfig<>("LineWidth", "Outline thickness", var476, var570, var619, () -> {
         boolean var11;
         if (this.x.getValue() && this.v.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var111 = this.register(var182);
      this.u = var111;
      Color var479 = new Color(1140916223, true);
      ColorConfig var183 = new ColorConfig("RailColor", "Rail stage fill color", var479, true, () -> {
         boolean var12;
         if (this.x.getValue() && this.w.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var113 = this.register(var183);
      this.t = var113;
      Color var482 = new Color(1157597184, true);
      ColorConfig var184 = new ColorConfig("CartColor", "Cart stage fill color", var482, true, () -> {
         boolean var12;
         if (this.x.getValue()) {
            if (this.w.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var115 = this.register(var184);
      this.s = var115;
      Color var485 = new Color(1157562368, true);
      ColorConfig var185 = new ColorConfig("IgniteColor", "Ignite stage fill color", var485, true, () -> {
         boolean var12;
         if (this.x.getValue() && this.w.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var117 = this.register(var185);
      this.r = var117;
      Color var488 = new Color(-16711681, true);
      ColorConfig var186 = new ColorConfig("RailLineColor", "Rail stage outline color", var488, true, () -> {
         boolean var12;
         if (this.x.getValue() && this.v.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var119 = this.register(var186);
      this.q = var119;
      Color var491 = new Color(-16742145, true);
      ColorConfig var187 = new ColorConfig("RailMirrorColor", "Rail stage secondary outline color", var491, true, () -> {
         boolean var12;
         if (this.x.getValue()) {
            if (this.v.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var121 = this.register(var187);
      this.p = var121;
      Color var494 = new Color(-30720, true);
      ColorConfig var188 = new ColorConfig("CartLineColor", "Cart stage outline color", var494, true, () -> {
         boolean var11;
         if (this.x.getValue() && this.v.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var123 = this.register(var188);
      this.o = var123;
      Color var497 = new Color(-65536, true);
      ColorConfig var189 = new ColorConfig("IgniteLineColor", "Ignite stage outline color", var497, true, () -> {
         boolean var12;
         if (this.x.getValue() && this.v.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var125 = this.register(var189);
      this.n = var125;
      Color var500 = new Color(-39424, true);
      ColorConfig var190 = new ColorConfig("IgniteMirrorColor", "Ignite stage secondary outline color", var500, true, () -> {
         boolean var11;
         if (this.x.getValue()) {
            if (this.v.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var127 = this.register(var190);
      this.m = var127;
      Boolean var504 = true;
      BooleanConfig var191 = new BooleanConfig("CartFlash", "Flash cart box color when placed", var504, () -> this.x.getValue());
      Config var129 = this.register(var191);
      this.l = var129;
      Float var508 = 0.5F;
      Float var592 = 3.0F;
      Float var645 = 10.0F;
      NumberConfig var192 = new NumberConfig<>("CartFlashSpeed", "Flash animation speed", var508, var592, var645, () -> {
         boolean var12;
         if (this.x.getValue() && this.l.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var131 = this.register(var192);
      this.k = var131;
      Color var511 = new Color(-256, true);
      ColorConfig var193 = new ColorConfig("CartFlashColor", "Cart flash color", var511, true, () -> {
         boolean var12;
         if (this.x.getValue() && this.l.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var133 = this.register(var193);
      this.j = var133;
      Boolean var515 = true;
      BooleanConfig var194 = new BooleanConfig("TargetRender", "Render box around current target", var515, () -> this.x.getValue());
      Config var135 = this.register(var194);
      this.i = var135;
      Color var518 = new Color(1157627903, true);
      ColorConfig var195 = new ColorConfig("TargetColor", "Target player box color", var518, true, () -> {
         boolean var11;
         if (this.x.getValue() && this.i.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var137 = this.register(var195);
      this.h = var137;
      Boolean var522 = false;
      BooleanConfig var196 = new BooleanConfig("JelloRender", "Render jello-style animated box on target", var522, () -> this.x.getValue());
      Config var139 = this.register(var196);
      this.g = var139;
      Color var525 = new Color(-2013200385, true);
      ColorConfig var197 = new ColorConfig("JelloColor", "Jello box color", var525, true, () -> {
         boolean var11;
         if (this.x.getValue() && this.g.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var141 = this.register(var197);
      this.f = var141;
      IDLECALCEnum var142 = IDLECALCEnum.IDLE;
      this.e = var142;
      this.d = 0;
      this.c = 0;
      this.b = 0;
      this.a = -1;
      Object var147 = null;
      this.blockPos = (BlockPos)var147;
      Object var148 = null;
      this.blockPos21 = (BlockPos)var148;
      Object var149 = null;
      this.playerEntity = (PlayerEntity)var149;
      this.floatVal = -1.0F;
      this.floatVal22 = 0.0F;
      this.longVal = 0L;
      this.floatVal23 = 1.0F;
      this.floatVal24 = 0.0F;
      this.flag = false;
      this.flag25 = false;
      autoMineCartModule = this;
   }

   public static AutoMineCart getAutoMineCartModule1251() {
      return autoMineCartModule;
   }

   @Override
   public void onDisable() {
      this.execute59();
   }

   private void execute59() {
      IDLECALCEnum var2 = IDLECALCEnum.IDLE;
      this.e = var2;
      this.d = 0;
      this.c = 0;
      this.b = 0;
      this.a = -1;
      Object var21 = null;
      this.blockPos = (BlockPos)var21;
      Object var22 = null;
      this.blockPos21 = (BlockPos)var22;
      Object var23 = null;
      this.playerEntity = (PlayerEntity)var23;
      this.floatVal = -1.0F;
      this.floatVal22 = 0.0F;
      this.longVal = 0L;
      this.floatVal23 = 1.0F;
      this.floatVal24 = 0.0F;
      this.flag = false;
      this.flag25 = false;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var8 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var8 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            if (MINECRAFTCLIENT.world != null) {
               if (!this.isFlag87()) {
                  if (this.d > 0) {
                     int var159 = this.d - 1;
                     this.d = var159;
                  } else if (this.c > 0) {
                     int var157 = this.c - 1;
                     this.c = var157;
                  } else {
                     if (this.l.getValue()) {
                        float var105 = this.floatVal22;
                        float var164 = this.k.getValue() * 0.04F;
                        float var107 = (var105 + var164) % 1.0F;
                        this.floatVal22 = var107;
                     }

                     this.execute973();
                     if (this.playerEntity != null) {
                        IDLECALCEnum var29 = this.e;
                        IDLECALCEnum var108 = IDLECALCEnum.IDLE;
                        if (var29 != var108) {
                           IDLECALCEnum var31 = this.e;
                           IDLECALCEnum var109 = IDLECALCEnum.CALC;
                           if (var31 != var109) {
                              double var34 = this.playerEntity.getX();
                              double var168 = this.playerEntity.getY();
                              double var174 = this.playerEntity.getZ();
                              BlockPos var7 = BlockPos.ofFloored(var34, var168, var174);
                              BlockPos var37 = var7;
                              BlockPos var111 = this.blockPos21;
                              if (!var37.equals(var111)) {
                                 IDLECALCEnum var112 = IDLECALCEnum.CALC;
                                 this.e = var112;
                                 BlockPos var113 = var7;
                                 this.blockPos21 = var113;
                              }
                           }
                        }
                     }

                     switch (this.e) {
                        case IDLE:
                           AutoMineCart var190 = this;
                           var190.execute61();
                           break;
                        case CALC:
                           AutoMineCart var101 = this;
                           var101.execute61();
                           break;
                        case RAIL:
                           if (!this.config11.getValue()) {
                              this.execute62();
                              int var154 = this.config2.getValue();
                              this.d = var154;
                           }

                           IDLECALCEnum var155 = IDLECALCEnum.CART;
                           this.e = var155;
                           break;
                        case CART:
                           boolean var79;
                           label93: {
                              label92: {
                                 if (this.config12.getValue()) {
                                    BlockPos var115 = this.blockPos;
                                    if (!this.method603(var115)) {
                                       IDLECALCEnum var116 = IDLECALCEnum.IDLE;
                                       this.e = var116;
                                       return;
                                    }

                                    AutoMineCart var54 = this;
                                    var54.execute948();
                                    AutoMineCart var55 = this;
                                    long var117 = System.currentTimeMillis();
                                    var55.longVal = var117;
                                    AutoMineCart var56 = this;
                                    int var119 = var56.b;
                                    byte var170 = 1;
                                    int var120 = var119 + var170;
                                    var56.b = var120;
                                    AutoMineCart var57 = this;
                                    Config var58 = var57.config9;
                                    Object var59 = var58.getValue();
                                    Integer var60 = (Integer)var59;
                                    int var61 = var60;
                                    if (var61 <= 0) {
                                       break label92;
                                    }
                                 } else {
                                    AutoMineCart var177 = this;
                                    var177.execute948();
                                    AutoMineCart var178 = this;
                                    long var191 = System.currentTimeMillis();
                                    var178.longVal = var191;
                                    AutoMineCart var179 = this;
                                    int var192 = var179.b;
                                    byte var194 = 1;
                                    int var193 = var192 + var194;
                                    var179.b = var193;
                                    AutoMineCart var180 = this;
                                    Config var181 = var180.config9;
                                    Object var182 = var181.getValue();
                                    Integer var183 = (Integer)var182;
                                    int var184 = var183;
                                    if (var184 <= 0) {
                                       break label92;
                                    }
                                 }

                                 int var63 = this.b;
                                 int var125 = this.config9.getValue();
                                 if (var63 >= var125) {
                                    var79 = true;
                                 } else {
                                    var79 = false;
                                 }
                                 break label93;
                              }

                              var79 = false;
                           }

                           label84: {
                              boolean var176 = var79;
                              if (this.config10.getValue()) {
                                 if (!var176) {
                                    int var130 = this.config6.getValue();
                                    this.d = var130;
                                    break;
                                 }

                                 AutoMineCart var71 = this;
                                 Config var72 = var71.y;
                                 Object var73 = var72.getValue();
                                 Boolean var74 = (Boolean)var73;
                                 boolean var75 = var74;
                                 if (var75) {
                                    break label84;
                                 }
                              } else {
                                 AutoMineCart var185 = this;
                                 Config var186 = var185.y;
                                 Object var187 = var186.getValue();
                                 Boolean var188 = (Boolean)var187;
                                 boolean var189 = var188;
                                 if (var189) {
                                    break label84;
                                 }
                              }

                              int var135 = this.config6.getValue();
                              this.d = var135;
                              IDLECALCEnum var136 = IDLECALCEnum.IGNITE;
                              this.e = var136;
                              break;
                           }

                           IDLECALCEnum var137 = IDLECALCEnum.IGNITE;
                           this.e = var137;
                           break;
                        case IGNITE:
                           if (!this.isFlag415()) {
                              int var149 = this.config8.getValue();
                              this.c = var149;
                              return;
                           }

                           int var142 = this.config7.getValue();
                           this.d = var142;
                           this.flag25 = true;
                           if (this.config13.getValue()) {
                              IDLECALCEnum var144 = IDLECALCEnum.BREAK;
                              this.e = var144;
                           } else {
                              this.execute60();
                           }
                           break;
                        case BREAK:
                           this.execute949();
                           this.execute60();
                     }
                  }
               }
            }
         }
      }
   }

   private void execute60() {
      if (this.config20.getValue()) {
         this.execute51();
      } else {
         this.b = 0;
         IDLECALCEnum var10 = IDLECALCEnum.IDLE;
         this.e = var10;
      }
   }

   @EventListener
   public void onLivingEntityDamageEvent(LivingEntityDamageEvent var1) {
      if (!(this.z.getValue() <= 0.0F)) {
         if (this.playerEntity != null) {
            LivingEntity var14 = var1.getLivingEntity372();
            PlayerEntity var32 = this.playerEntity;
            if (var14.equals(var32)) {
               float var18 = this.playerEntity.getHealth();
               float var35 = this.playerEntity.getAbsorptionAmount();
               float var4 = var18 + var35;
               if (this.floatVal < 0.0F) {
                  float var44 = var4;
                  this.floatVal = var44;
               } else {
                  float var24 = this.floatVal;
                  float var37 = var4;
                  float var26 = var24 - var37;
                  float var42 = this.z.getValue();
                  if (var26 >= var42) {
                     this.execute51();
                  }

                  float var43 = var4;
                  this.floatVal = var43;
               }
            }
         }
      }
   }

   private void execute61() {
      PlayerEntity var14 = this.getPlayerEntity580();
      this.playerEntity = var14;
      if (this.playerEntity == null) {
         IDLECALCEnum var29 = IDLECALCEnum.IDLE;
         this.e = var29;
      } else {
         PlayerEntity var31 = this.playerEntity;
         BlockPos var16 = this.method1167(var31);
         this.blockPos = var16;
         if (this.blockPos == null) {
            IDLECALCEnum var28 = IDLECALCEnum.IDLE;
            this.e = var28;
         } else {
            BlockPos var18 = this.blockPos;
            this.blockPos21 = var18;
            float var21 = this.playerEntity.getHealth();
            float var34 = this.playerEntity.getAbsorptionAmount();
            float var22 = var21 + var34;
            this.floatVal = var22;
            AutoMineCart var11 = this;
            IDLECALCEnum var30;
            if (this.config11.getValue()) {
               var30 = IDLECALCEnum.CART;
            } else {
               var30 = IDLECALCEnum.RAIL;
            }

            var11.e = var30;
         }
      }
   }

   private BlockPos method1167(PlayerEntity var1) {
      double var13 = var1.getX();
      double var37 = var1.getY();
      double var46 = var1.getZ();
      BlockPos var7 = BlockPos.ofFloored(var13, var37, var46);
      BlockPos var3 = var7;
      if (this.method438(var3)) {
         return var7;
      }

      Direction[] var19 = new Direction[4];
      Direction var5 = Direction.NORTH;
      var19[0] = var5;
      Direction var43 = Direction.SOUTH;
      var19[1] = var43;
      Direction var44 = Direction.EAST;
      var19[2] = var44;
      Direction var45 = Direction.WEST;
      var19[3] = var45;
      Direction[] var8 = var19;
      int var9 = var8.length;
      int var10 = 0;

      while (true) {
         int var23 = var10;
         int var33 = var9;
         if (var23 >= var33) {
            return null;
         }

         Direction[] var25 = var8;
         int var34 = var10;
         Direction var11 = var25[var34];
         BlockPos var27 = var7;
         Direction var35 = var11;
         BlockPos var12 = var27.offset(var35);
         BlockPos var36 = var12;
         if (this.method438(var36)) {
            return var12;
         }

         var10++;
      }
   }

   private boolean method438(BlockPos var1) {
      if (MINECRAFTCLIENT.world == null) {
         return false;
      }

      ClientWorld var11 = MINECRAFTCLIENT.world;
      BlockPos var26 = var1.down();
      BlockState var5 = var11.getBlockState(var26);
      BlockState var6 = MINECRAFTCLIENT.world.getBlockState(var1);
      ClientWorld var17 = MINECRAFTCLIENT.world;
      BlockPos var29 = var1.up();
      BlockState var7 = var17.getBlockState(var29);
      BlockState var19 = var5;
      ClientWorld var31 = MINECRAFTCLIENT.world;
      BlockPos var32 = var1.down();
      boolean var25;
      if (!var19.isSolidBlock(var31, var32) || !var6.isAir()) {
         var25 = false;
      } else if (var7.isAir()) {
         var25 = true;
      } else {
         var25 = false;
      }

      return var25;
   }

   private boolean isFlag87() {
      NONEPAUSECARTEnum var11 = this.config17.getValue();
      NONEPAUSECARTEnum var2 = NONEPAUSECARTEnum.NONE;
      if (var11 == var2) {
         return false;
      }

      BedAura var4 = BedAura.getBedAuraModule1165();
      AutoCrystal var5 = AutoCrystal.getAutoCrystalModule1001();
      boolean var25;
      if (var4 != null && var4.isFlag84()) {
         var25 = true;
      } else {
         var25 = false;
      }

      boolean var6 = var25;
      boolean var21;
      if (var5 != null) {
         if (var5.isFlag84()) {
            var21 = true;
         } else {
            var21 = false;
         }
      } else {
         var21 = false;
      }

      boolean var7 = var21;
      boolean var24;
      if (!var6) {
         if (var7) {
            var24 = true;
         } else {
            var24 = false;
         }
      } else {
         var24 = true;
      }

      return var24;
   }

   private PlayerEntity getPlayerEntity580() {
      double var7 = this.config1.getValue().floatValue();
      PlayerEntity var9 = null;
      double var10 = 1.7976931348623157E308;

      for (PlayerEntity var13 : MINECRAFTCLIENT.world.getPlayers()) {
         PlayerEntity var34 = var13;
         ClientPlayerEntity var69 = MINECRAFTCLIENT.player;
         if (var34 != var69 && var13.isAlive() && !var13.isInvisible()) {
            double var14;
            if (this.config18.getValue()) {
               PlayerEntity var70 = var13;
               if (!this.method566(var70)) {
                  continue;
               }

               MinecraftClient var46 = MINECRAFTCLIENT;
               ClientPlayerEntity var47 = var46.player;
               PlayerEntity var71 = var13;
               double var48 = var47.squaredDistanceTo(var71);
               var14 = var48;
               double var50 = var14;
               double var3 = var7;
               double var5 = var7;
               double var74 = var3 * var5;
               double var87;
               int var52 = (var87 = var50 - var74) == 0.0 ? 0 : (var87 < 0.0 ? -1 : 1);
               if (var52 > 0) {
                  continue;
               }
            } else {
               MinecraftClient var80 = MINECRAFTCLIENT;
               ClientPlayerEntity var81 = var80.player;
               PlayerEntity var85 = var13;
               double var82 = var81.squaredDistanceTo(var85);
               var14 = var82;
               double var83 = var14;
               double var78 = var7;
               double var79 = var7;
               double var86 = var78 * var79;
               double var88;
               int var84 = (var88 = var83 - var86) == 0.0 ? 0 : (var88 < 0.0 ? -1 : 1);
               if (var84 > 0) {
                  continue;
               }
            }

            double var53 = var14;
            double var76 = var10;
            if (var53 < var76) {
               var10 = var14;
               var9 = var13;
            }
         }
      }

      if (var9 != null) {
         if (!this.config19.getValue()) {
            return var9;
         }

         ClientPlayerEntity var73 = MINECRAFTCLIENT.player;
         if (!this.method566(var73)) {
            return null;
         }
      }

      return var9;
   }

   private boolean method566(PlayerEntity var1) {
      double var8 = var1.getX();
      double var15 = var1.getY();
      double var17 = var1.getZ();
      BlockPos var6 = BlockPos.ofFloored(var8, var15, var17);
      ErrorInHashManager3 var11 = Managers.errorInHashManager3;
      BlockPos var3 = var6;
      boolean var14;
      if (var11.method600(var3) != null) {
         var14 = true;
      } else {
         var14 = false;
      }

      return var14;
   }

   private boolean method603(BlockPos var1) {
      if (var1 != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         BlockState var4 = MINECRAFTCLIENT.world.getBlockState(var1);
         BlockState var11 = var4;
         Block var20 = Blocks.RAIL;
         if (!var11.isOf(var20)) {
            BlockState var13 = var4;
            Block var21 = Blocks.POWERED_RAIL;
            if (!var13.isOf(var21)) {
               BlockState var15 = var4;
               Block var22 = Blocks.DETECTOR_RAIL;
               if (!var15.isOf(var22)) {
                  BlockState var17 = var4;
                  Block var23 = Blocks.ACTIVATOR_RAIL;
                  boolean var19;
                  if (var17.isOf(var23)) {
                     var19 = true;
                  } else {
                     var19 = false;
                  }

                  return var19;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void execute62() {
      if (this.blockPos != null) {
         Item var2 = Items.RAIL;
         int var5 = this.method906(var2);
         if (var5 < 0) {
            Item var14 = Items.POWERED_RAIL;
            var5 = this.method906(var14);
         }

         if (var5 >= 0) {
            BlockPos var17 = this.blockPos.down();
            Direction var3 = Direction.UP;
            int var4 = var5;
            this.method1253(var17, var3, var4);
         }
      }
   }

   private void execute948() {
      if (this.blockPos != null) {
         Item var2 = Items.TNT_MINECART;
         int var5 = this.method906(var2);
         if (var5 >= 0) {
            BlockPos var12 = this.blockPos;
            Direction var3 = Direction.UP;
            int var4 = var5;
            this.method1253(var12, var3, var4);
         }
      }
   }

   private boolean isFlag415() {
      if (this.blockPos == null) {
         return false;
      }

      switch ((LIGHTERCRYSTALAURAEnum)this.config16.getValue()) {
         case LIGHTER:
            Item var2 = Items.FLINT_AND_STEEL;
            int var5 = this.method906(var2);
            if (var5 < 0) {
               return false;
            }

            BlockPos var31 = this.blockPos;
            Direction var3 = Direction.UP;
            int var4 = var5;
            this.method1253(var31, var3, var4);
            return true;
         case CRYSTAL_AURA:
            AutoCrystal var32 = AutoCrystal.getAutoCrystalModule1001();
            boolean var24;
            if (var32 != null) {
               if (var32.isFlag84()) {
                  var24 = true;
               } else {
                  var24 = false;
               }
            } else {
               var24 = false;
            }

            return var24;
         case BED_AURA:
            BedAura var33 = BedAura.getBedAuraModule1165();
            boolean var29;
            if (var33 != null) {
               if (var33.isFlag84()) {
                  var29 = true;
               } else {
                  var29 = false;
               }
            } else {
               var29 = false;
            }

            return var29;
         default:
            return false;
      }
   }

   private void execute949() {
      if (this.blockPos != null) {
         Item var2 = Items.DIAMOND_PICKAXE;
         int var7 = this.method906(var2);
         if (var7 < 0) {
            Item var23 = Items.IRON_PICKAXE;
            var7 = this.method906(var23);
         }

         if (var7 >= 0) {
            BlockPos var8 = this.blockPos;
            int var24 = var7;
            this.setValue199(var24);
            SingleplayerManager var19 = Managers.singleplayerManager;
            Action var3 = Action.START_DESTROY_BLOCK;
            BlockPos var4 = var8;
            Direction var5 = Direction.UP;
            PlayerActionC2SPacket var25 = new PlayerActionC2SPacket(var3, var4, var5, 0);
            var19.setValue612(var25);
            SingleplayerManager var20 = Managers.singleplayerManager;
            Action var28 = Action.STOP_DESTROY_BLOCK;
            BlockPos var30 = var8;
            Direction var31 = Direction.UP;
            PlayerActionC2SPacket var26 = new PlayerActionC2SPacket(var28, var30, var31, 0);
            var20.setValue612(var26);
            SingleplayerManager var21 = Managers.singleplayerManager;
            Hand var29 = Hand.MAIN_HAND;
            HandSwingC2SPacket var27 = new HandSwingC2SPacket(var29);
            var21.setValue612(var27);
            this.execute967();
         }
      }
   }

   private void method1253(BlockPos var1, Direction var2, int var3) {
      Vec3d var16 = Vec3d.ofCenter(var1);
      double var29 = var2.getOffsetX() * 0.5;
      double var40 = var2.getOffsetY() * 0.5;
      double var48 = var2.getOffsetZ() * 0.5;
      Vec3d var14 = var16.add(var29, var40, var48);
      Vec3d var6 = var14;
      BlockHitResult var18 = new BlockHitResult(var6, var2, var1, false);
      BlockHitResult var15 = var18;
      this.setValue199(var3);
      Managers.singleplayerManager.setValue614(var1x -> {
         Hand var3x = Hand.MAIN_HAND;
         return new PlayerInteractBlockC2SPacket(var3x, var15, var1x);
      });
      Object var23 = this.config15.getValue();
      NORMALPACKETEnum4 var34 = NORMALPACKETEnum4.NORMAL;
      if (var23 == var34) {
         SingleplayerManager var24 = Managers.singleplayerManager;
         Hand var43 = Hand.MAIN_HAND;
         HandSwingC2SPacket var35 = new HandSwingC2SPacket(var43);
         var24.setValue612(var35);
      }

      this.execute967();
   }

   private int method906(Item var1) {
      PlayerInventory var4 = MINECRAFTCLIENT.player.getInventory();

      for (int var5 = 0; var5 < 9; var5++) {
         PlayerInventory var11 = var4;
         int var15 = var5;
         if (var11.getStack(var15).isOf(var1)) {
            return var5;
         }
      }

      return -1;
   }

   private void setValue199(int var1) {
      if (var1 >= 0) {
         int var5 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         if (var5 == var1) {
            this.a = -1;
         } else {
            int var18 = var5;
            this.a = var18;
            MINECRAFTCLIENT.player.getInventory().selectedSlot = var1;
            SingleplayerManager var16 = Managers.singleplayerManager;
            UpdateSelectedSlotC2SPacket var20 = new UpdateSelectedSlotC2SPacket(var1);
            var16.setValue612(var20);
         }
      }
   }

   private void execute967() {
      if (this.a >= 0) {
         int var10 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
         int var16 = this.a;
         if (var10 != var16) {
            PlayerInventory var13 = MINECRAFTCLIENT.player.getInventory();
            int var18 = this.a;
            var13.selectedSlot = var18;
            SingleplayerManager var14 = Managers.singleplayerManager;
            int var21 = this.a;
            UpdateSelectedSlotC2SPacket var19 = new UpdateSelectedSlotC2SPacket(var21);
            var14.setValue612(var19);
         }

         this.a = -1;
      }
   }

   private void execute973() {
      if (this.g.getValue()) {
         boolean var18;
         label28: {
            IDLECALCEnum var13 = this.e;
            IDLECALCEnum var2 = IDLECALCEnum.IDLE;
            if (var13 != var2) {
               IDLECALCEnum var15 = this.e;
               IDLECALCEnum var27 = IDLECALCEnum.CALC;
               if (var15 != var27) {
                  if (this.playerEntity != null) {
                     var18 = true;
                  } else {
                     var18 = false;
                  }
                  break label28;
               }
            }

            var18 = false;
         }

         boolean var7 = var18;
         if (var7 && !this.flag) {
            float var37 = this.floatVal24 + 0.08F;
            float var29 = Math.min(1.0F, var37);
            this.floatVal24 = var29;
            float var48 = (float)(Math.sin(System.currentTimeMillis() * 0.005) * 0.04);
            float var31 = 1.0F + var48;
            this.floatVal23 = var31;
         } else {
            float var51 = this.floatVal24 - 0.06F;
            float var34 = Math.max(0.0F, var51);
            this.floatVal24 = var34;
            this.floatVal23 = 1.0F;
         }

         boolean var32 = var7;
         this.flag25 = var32;
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (this.x.getValue()) {
         if (MINECRAFTCLIENT.player != null) {
            if (MINECRAFTCLIENT.world != null) {
               if (this.blockPos != null) {
                  IDLECALCEnum var43 = this.e;
                  IDLECALCEnum var3 = IDLECALCEnum.IDLE;
                  if (var43 != var3) {
                     IDLECALCEnum var45 = this.e;
                     IDLECALCEnum var188 = IDLECALCEnum.CALC;
                     if (var45 == var188) {
                        return;
                     }

                     MatrixStack var19;
                     Box var20;
                     Color var314;
                     Color var315;
                     Color var316;
                     label109: {
                        label85: {
                           label84: {
                              var19 = var1.getMatrixStack135();
                              BlockPos var209 = this.blockPos;
                              Box var48 = new Box(var209);
                              var20 = var48;
                              switch (this.e) {
                                 case RAIL:
                                    var314 = this.t.getValue();
                                    var315 = this.q.getValue();
                                    var316 = this.p.getValue();
                                    break label109;
                                 case CART:
                                    AutoMineCart var320 = this;
                                    Config var321 = var320.l;
                                    Object var322 = var321.getValue();
                                    Boolean var323 = (Boolean)var322;
                                    boolean var324 = var323;
                                    if (var324) {
                                       break label84;
                                    }
                                    break;
                                 case IGNITE:
                                    var314 = this.r.getValue();
                                    var315 = this.n.getValue();
                                    var316 = this.m.getValue();
                                    break label109;
                                 case BREAK:
                                    AutoMineCart var52 = this;
                                    Config var53 = var52.l;
                                    Object var54 = var53.getValue();
                                    Boolean var55 = (Boolean)var54;
                                    boolean var56 = var55;
                                    if (var56) {
                                       break label84;
                                    }
                                    break;
                                 default:
                                    return;
                              }

                              var314 = this.s.getValue();
                              var315 = this.o.getValue();
                              break label85;
                           }

                           float var318 = (float)Math.abs(Math.sin(this.floatVal22 * 3.141592653589793));
                           Color var204 = this.s.getValue();
                           Color var268 = this.j.getValue();
                           float var279 = var318;
                           var314 = this.method1254(var204, var268, var279);
                           Color var208 = this.o.getValue();
                           Color var272 = this.j.getValue();
                           float var280 = var318;
                           var315 = this.method1254(var208, var272, var280);
                        }

                        var316 = var315;
                     }

                     if (this.w.getValue()) {
                        MatrixStack var71 = var19;
                        Box var189 = var20;
                        int var211 = var314.getRGB();
                        Helper12.method156(var71, var189, var211);
                     }

                     if (this.v.getValue()) {
                        MatrixStack var77 = var19;
                        Box var190 = var20;
                        float var216 = this.u.getValue();
                        int var273 = var315.getRGB();
                        Helper12.method170(var77, var190, var216, var273);
                        IDLECALCEnum var79 = this.e;
                        IDLECALCEnum var191 = IDLECALCEnum.RAIL;
                        if (var79 != var191) {
                           IDLECALCEnum var81 = this.e;
                           IDLECALCEnum var192 = IDLECALCEnum.IGNITE;
                           if (var81 == var192) {
                              Box var82 = var20;
                              double var193 = 0.02;
                              Box var83 = var82.expand(var193);
                              Box var21 = var83;
                              MatrixStack var84 = var19;
                              Box var195 = var21;
                              AutoMineCart var217 = this;
                              Config var218 = var217.u;
                              Object var219 = var218.getValue();
                              Float var220 = (Float)var219;
                              float var221 = var220;
                              float var274 = 0.5F;
                              float var222 = var221 * var274;
                              Color var275 = var316;
                              int var276 = var275.getRGB();
                              Helper12.method170(var84, var195, var222, var276);
                           }
                        } else {
                           Box var325 = var20;
                           double var328 = 0.02;
                           Box var326 = var325.expand(var328);
                           Box var319 = var326;
                           MatrixStack var327 = var19;
                           Box var329 = var319;
                           AutoMineCart var330 = this;
                           Config var331 = var330.u;
                           Object var332 = var331.getValue();
                           Float var333 = (Float)var332;
                           float var334 = var333;
                           float var336 = 0.5F;
                           float var335 = var334 * var336;
                           Color var337 = var316;
                           int var338 = var337.getRGB();
                           Helper12.method170(var327, var329, var335, var338);
                        }
                     }

                     if (this.i.getValue() && this.playerEntity != null && this.playerEntity.isAlive()) {
                        MatrixStack var95 = var19;
                        Box var198 = this.playerEntity.getBoundingBox();
                        int var227 = this.h.getValue().getRGB();
                        Helper12.method156(var95, var198, var227);
                     }

                     if (this.g.getValue() && this.floatVal24 > 0.0F && this.playerEntity != null && this.playerEntity.isAlive()) {
                        Box var317 = this.playerEntity.getBoundingBox();
                        Vec3d var22 = var317.getCenter();
                        double var115 = var317.maxX;
                        double var229 = var317.minX;
                        double var119 = (var115 - var229) / 2.0;
                        double var235 = this.floatVal23;
                        double var23 = var119 * var235;
                        double var124 = var317.maxY;
                        double var238 = var317.minY;
                        double var128 = (var124 - var238) / 2.0;
                        double var244 = this.floatVal23;
                        double var25 = var128 * var244;
                        double var133 = var317.maxZ;
                        double var247 = var317.minZ;
                        double var137 = (var133 - var247) / 2.0;
                        double var253 = this.floatVal23;
                        double var27 = var137 * var253;
                        double var256 = var22.x;
                        double var6 = var23;
                        double var258 = var256 - var6;
                        double var282 = var22.y;
                        double var9 = var25;
                        double var284 = var282 - var9;
                        double var293 = var22.z;
                        double var11 = var27;
                        double var295 = var293 - var11;
                        double var300 = var22.x;
                        double var13 = var23;
                        double var302 = var300 + var13;
                        double var305 = var22.y;
                        double var15 = var25;
                        double var307 = var305 + var15;
                        double var310 = var22.z;
                        double var17 = var27;
                        double var312 = var310 + var17;
                        Box var141 = new Box(var258, var284, var295, var302, var307, var312);
                        Box var29 = var141;
                        Color var30 = this.f.getValue();
                        int var261 = var30.getRed();
                        int var278 = var30.getGreen();
                        int var287 = var30.getBlue();
                        float var289 = var30.getAlpha();
                        float var298 = this.floatVal24;
                        int var291 = (int)(var289 * var298);
                        Color var146 = new Color(var261, var278, var287, var291);
                        int var31 = var146.getRGB();
                        MatrixStack var148 = var19;
                        Box var200 = var29;
                        int var262 = var31;
                        Helper12.method156(var148, var200, var262);
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   private Color method1254(Color var1, Color var2, float var3) {
      float var23 = var1.getRed();
      int var41 = var2.getRed();
      int var61 = var1.getRed();
      float var44 = (var41 - var61) * var3;
      int var25 = (int)(var23 + var44);
      int var10 = this.method626(var25);
      float var28 = var1.getGreen();
      int var46 = var2.getGreen();
      int var64 = var1.getGreen();
      float var49 = (var46 - var64) * var3;
      int var30 = (int)(var28 + var49);
      int var11 = this.method626(var30);
      float var33 = var1.getBlue();
      int var51 = var2.getBlue();
      int var67 = var1.getBlue();
      float var54 = (var51 - var67) * var3;
      int var35 = (int)(var33 + var54);
      int var12 = this.method626(var35);
      float var38 = var1.getAlpha();
      int var56 = var2.getAlpha();
      int var70 = var1.getAlpha();
      float var59 = (var56 - var70) * var3;
      int var40 = (int)(var38 + var59);
      int var13 = this.method626(var40);
      int var60 = var10;
      int var72 = var11;
      int var8 = var12;
      int var9 = var13;
      return new Color(var60, var72, var8, var9);
   }

   private int method626(int var1) {
      int var6 = Math.min(255, var1);
      return Math.max(0, var6);
   }
}
