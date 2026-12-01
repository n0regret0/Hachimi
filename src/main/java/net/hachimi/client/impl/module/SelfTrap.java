package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.AlwaysMiningEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NeverOnActivateEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.VANILLASEQUENTIALEnum;
import net.hachimi.client.api.model.Data37;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper42;
import net.hachimi.client.util.Helper44;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class SelfTrap extends BlockPlacer {
   private static final List<List<Data37>> LIST;
   private static final Set<BlockPos> SET;
   private static final Set<BlockPos> SET1;
   private static final Set<BlockPos> SET2;
   private static SelfTrap selfTrapModule;
   public final Config<VANILLASEQUENTIALEnum> config6;
   public final Config<Boolean> config7;
   public final Config<Boolean> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> z;
   public final Config<Boolean> y;
   public final Config<List<Block>> x;
   public final Config<Integer> w;
   public final Config<Integer> v;
   public final Config<ScreenHotbarEnum> u;
   public final Config<NeverOnActivateEnum> t;
   public final Config<Boolean> s;
   public final Config<Double> r;
   public final Config<Boolean> q;
   public final Config<Boolean> p;
   public final Config<Double> o;
   public final Config<Boolean> n;
   public final Config<Double> m;
   public final Config<Boolean> l;
   public final Config<Integer> k;
   public final Config<Integer> j;
   public final Config<Boolean> i;
   public final Config<AlwaysMiningEnum> h;
   public final Config<AlwaysMiningEnum> g;
   public final Config<Boolean> f;
   public final Config<Boolean> e;
   public final Config<Boolean> d;
   public final Config<Boolean> c;
   public final Config<Boolean> b;
   public final Config<Boolean> a;
   private int intVal13;
   private int intVal14;
   private int intVal15;

   public SelfTrap() {
      super("SelfTrap", "Surrounds you in blocks to prevent massive crystal damage", COMBATMISCEnum.COMBAT, 950);
      VANILLASEQUENTIALEnum var315 = VANILLASEQUENTIALEnum.VANILLA;
      VANILLASEQUENTIALEnum[] var443 = VANILLASEQUENTIALEnum.values();
      EnumConfig var114 = new EnumConfig<>("Timing", "Timing for replacing blocks", var315, var443);
      Config var47 = this.register(var114);
      this.config6 = var47;
      Boolean var319 = false;
      BooleanConfig var115 = new BooleanConfig("Explosions", "Pre places before explosions", var319, () -> {
         Object var4 = this.config6.getValue();
         VANILLASEQUENTIALEnum var2 = VANILLASEQUENTIALEnum.SEQUENTIAL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var49 = this.register(var115);
      this.config7 = var49;
      Boolean var323 = false;
      BooleanConfig var116 = new BooleanConfig("Spawn", "Pre places before end crystal spawn", var323, () -> {
         Object var4 = this.config6.getValue();
         VANILLASEQUENTIALEnum var2 = VANILLASEQUENTIALEnum.SEQUENTIAL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var51 = this.register(var116);
      this.config8 = var51;
      Boolean var327 = false;
      BooleanConfig var117 = new BooleanConfig("Broke", "Pre places when block broke", var327, () -> {
         Object var4 = this.config6.getValue();
         VANILLASEQUENTIALEnum var2 = VANILLASEQUENTIALEnum.SEQUENTIAL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var53 = this.register(var117);
      this.config9 = var53;
      Boolean var331 = true;
      BooleanConfig var118 = new BooleanConfig("Surround", "Surround your self", var331);
      Config var55 = this.register(var118);
      this.config10 = var55;
      Boolean var335 = false;
      BooleanConfig var119 = new BooleanConfig("Trap", "Trap your self", var335);
      Config var57 = this.register(var119);
      this.config11 = var57;
      Boolean var339 = false;
      BooleanConfig var120 = new BooleanConfig("StandHead", "Trap your head when you standing", var339);
      Config var59 = this.register(var120);
      this.config12 = var59;
      Boolean var343 = false;
      BooleanConfig var121 = new BooleanConfig("CrawlHead", "Trap your head when you crawling", var343);
      Config var61 = this.register(var121);
      this.z = var61;
      Boolean var347 = false;
      BooleanConfig var122 = new BooleanConfig("MineDownward", "Allow you to mine down", var347);
      Config var63 = this.register(var122);
      this.y = var63;
      Block[] var351 = new Block[2];
      Block var10 = Blocks.OBSIDIAN;
      var351[0] = var10;
      Block var523 = Blocks.ENDER_CHEST;
      var351[1] = var523;
      BlockListConfig var123 = new BlockListConfig("Blocks", "What blocks to use for surround", var351);
      Config var65 = this.register(var123);
      this.x = var65;
      Integer var355 = 0;
      Integer var461 = 2;
      Integer var507 = 20;
      NumberConfig var124 = new NumberConfig<>("Delay", "Delay, in ticks, between placements", var355, var461, var507);
      Config var67 = this.register(var124);
      this.w = var67;
      Integer var359 = 1;
      Integer var464 = 1;
      Integer var509 = 8;
      NumberConfig var125 = new NumberConfig<>("BPT", "in places, number of blocks", var359, var464, var509);
      Config var69 = this.register(var125);
      this.v = var69;
      ScreenHotbarEnum var362 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var466 = ScreenHotbarEnum.values();
      EnumConfig var126 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var362, var466);
      Config var71 = this.register(var126);
      this.u = var71;
      NeverOnActivateEnum var365 = NeverOnActivateEnum.OnActivate;
      NeverOnActivateEnum[] var468 = NeverOnActivateEnum.values();
      EnumConfig var127 = new EnumConfig<>("Center", "Teleports you to the center of the block", var365, var468);
      Config var73 = this.register(var127);
      this.t = var73;
      Boolean var369 = true;
      BooleanConfig var128 = new BooleanConfig("Rotate", "Automatically faces towards the obsidian being placed", var369);
      Config var75 = this.register(var128);
      this.s = var75;
      Double var374 = 0.0;
      Double var473 = 4.5;
      Double var512 = 6.0;
      NumberConfig var129 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var374, var473, var512);
      Config var77 = this.register(var129);
      this.r = var77;
      Boolean var378 = true;
      BooleanConfig var130 = new BooleanConfig("Protect", "Attempts to break crystals around surround positions to prevent surround break", var378);
      Config var79 = this.register(var130);
      this.q = var79;
      Boolean var382 = true;
      BooleanConfig var131 = new BooleanConfig("BreakCrystal", "Break crystals when placing blocks", var382);
      Config var81 = this.register(var131);
      this.p = var81;
      Double var387 = 0.0;
      Double var479 = 3.0;
      Double var515 = 6.0;
      NumberConfig var132 = new NumberConfig<>("BreakRange", "The distance of your entity reach", var387, var479, var515);
      Config var83 = this.register(var132);
      this.o = var83;
      Boolean var391 = true;
      BooleanConfig var133 = new BooleanConfig("AssumeBreak", "Assuming it has been broken", var391);
      Config var85 = this.register(var133);
      this.n = var85;
      Double var396 = 0.0;
      Double var484 = 0.7;
      Double var518 = 2.0;
      NumberConfig var134 = new NumberConfig<>("BreakTime", "Break time", var396, var484, var518, () -> this.n.getValue());
      Config var87 = this.register(var134);
      this.m = var87;
      Boolean var400 = false;
      BooleanConfig var135 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var400);
      Config var89 = this.register(var135);
      this.l = var89;
      Integer var404 = 0;
      Integer var488 = 2;
      Integer var520 = 8;
      NumberConfig var136 = new NumberConfig<>("Support", "The maximum number of blocks for helper can place", var404, var488, var520);
      Config var91 = this.register(var136);
      this.k = var91;
      Integer var408 = 0;
      Integer var491 = 3;
      Integer var522 = 20;
      NumberConfig var137 = new NumberConfig<>("CalcDelay", "Delay, in ticks, between support calculations", var408, var491, var522, () -> {
         boolean var6;
         if (this.k.getValue() > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var93 = this.register(var137);
      this.j = var93;
      Boolean var412 = false;
      BooleanConfig var138 = new BooleanConfig("Multi", "Allow multiple assignblocks", var412, () -> {
         boolean var6;
         if (this.k.getValue() > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var95 = this.register(var138);
      this.i = var95;
      AlwaysMiningEnum var415 = AlwaysMiningEnum.Disable;
      AlwaysMiningEnum[] var496 = AlwaysMiningEnum.values();
      EnumConfig var139 = new EnumConfig<>("Extend", "Extends surround (Mining: if the block is being mined)", var415, var496);
      Config var97 = this.register(var139);
      this.h = var97;
      AlwaysMiningEnum var418 = AlwaysMiningEnum.Disable;
      AlwaysMiningEnum[] var498 = AlwaysMiningEnum.values();
      EnumConfig var140 = new EnumConfig<>("TrapExtend", "Extends trap (Mining: if the block is being mined)", var418, var498);
      Config var99 = this.register(var140);
      this.g = var99;
      Boolean var422 = false;
      BooleanConfig var141 = new BooleanConfig("GroundOnly", "Works only when you are standing on blocks", var422);
      Config var101 = this.register(var141);
      this.f = var101;
      Boolean var426 = false;
      BooleanConfig var142 = new BooleanConfig("PauseOnFlying", "Pauses the current process while you are flying", var426);
      Config var103 = this.register(var142);
      this.e = var103;
      Boolean var430 = false;
      BooleanConfig var143 = new BooleanConfig("PauseInFluid", "Pauses the current process while you are swimming", var430);
      Config var105 = this.register(var143);
      this.d = var105;
      Boolean var434 = false;
      BooleanConfig var144 = new BooleanConfig("DisableOnYDiff", "Automatically disables when your y level changes", var434);
      Config var107 = this.register(var144);
      this.c = var107;
      Boolean var438 = true;
      BooleanConfig var145 = new BooleanConfig("DisableOnJump", "Automatically disables when you jumping", var438);
      Config var109 = this.register(var145);
      this.b = var109;
      Boolean var442 = true;
      BooleanConfig var146 = new BooleanConfig("DisableOnDeath", "Toggles off when you die", var442);
      Config var111 = this.register(var146);
      this.a = var111;
      selfTrapModule = this;
   }

   public static SelfTrap getSelfTrapModule1216() {
      return selfTrapModule;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         Object var6 = this.t.getValue();
         NeverOnActivateEnum var2 = NeverOnActivateEnum.OnActivate;
         if (var6 == var2) {
            Helper149.execute52();
         }

         this.intVal13 = 0;
         this.intVal14 = 0;
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label121: {
               label114: {
                  label122: {
                     this.execute60();
                     if (this.c.getValue()) {
                        double var16 = MINECRAFTCLIENT.player.prevY;
                        double var109 = MINECRAFTCLIENT.player.getY();
                        if (var16 < var109) {
                           this.execute53();
                           return;
                        }

                        SelfTrap var20 = this;
                        Config var21 = var20.b;
                        Object var22 = var21.getValue();
                        Boolean var23 = (Boolean)var22;
                        boolean var24 = var23;
                        if (!var24) {
                           break label122;
                        }
                     } else {
                        SelfTrap var113 = this;
                        Config var114 = var113.b;
                        Object var115 = var114.getValue();
                        Boolean var116 = (Boolean)var115;
                        boolean var117 = var116;
                        if (!var117) {
                           break label122;
                        }
                     }

                     if (MINECRAFTCLIENT.player.input.jumping) {
                        this.execute53();
                        return;
                     }

                     SelfTrap var30 = this;
                     int var31 = var30.intVal13;
                     if (var31 > 0) {
                        break label121;
                     }
                     break label114;
                  }

                  SelfTrap var118 = this;
                  int var119 = var118.intVal13;
                  if (var119 > 0) {
                     break label121;
                  }
               }

               label100: {
                  label99: {
                     label123: {
                        Blink var112;
                        label97: {
                           label124: {
                              label95: {
                                 label125: {
                                    label93: {
                                       label128: {
                                          if (this.f.getValue() && !MINECRAFTCLIENT.player.isOnGround()) {
                                             BlockPos var4 = MINECRAFTCLIENT.player.getBlockPos();
                                             ClientWorld var45 = MINECRAFTCLIENT.world;
                                             BlockPos var95 = var4;
                                             if (!(var45.getBlockState(var95).getBlock() instanceof LadderBlock)) {
                                                return;
                                             }

                                             SelfTrap var120 = this;
                                             Config var121 = var120.e;
                                             Object var122 = var121.getValue();
                                             Boolean var123 = (Boolean)var122;
                                             boolean var124 = var123;
                                             if (!var124) {
                                                break label128;
                                             }
                                          } else {
                                             SelfTrap var49 = this;
                                             Config var50 = var49.e;
                                             Object var51 = var50.getValue();
                                             Boolean var52 = (Boolean)var51;
                                             boolean var53 = var52;
                                             if (!var53) {
                                                break label128;
                                             }
                                          }

                                          if (MINECRAFTCLIENT.player.isFallFlying()) {
                                             return;
                                          }

                                          SelfTrap var57 = this;
                                          Config var58 = var57.d;
                                          Object var59 = var58.getValue();
                                          Boolean var60 = (Boolean)var59;
                                          boolean var61 = var60;
                                          if (!var61) {
                                             break label125;
                                          }
                                          break label93;
                                       }

                                       SelfTrap var125 = this;
                                       Config var126 = var125.d;
                                       Object var127 = var126.getValue();
                                       Boolean var128 = (Boolean)var127;
                                       boolean var129 = var128;
                                       if (!var129) {
                                          break label125;
                                       }
                                    }

                                    if (MINECRAFTCLIENT.player.isInFluid()) {
                                       return;
                                    }

                                    SelfTrap var65 = this;
                                    Config var66 = var65.config1;
                                    Object var67 = var66.getValue();
                                    Boolean var68 = (Boolean)var67;
                                    boolean var69 = var68;
                                    if (var69) {
                                       break label124;
                                    }
                                    break label95;
                                 }

                                 SelfTrap var130 = this;
                                 Config var131 = var130.config1;
                                 Object var132 = var131.getValue();
                                 Boolean var133 = (Boolean)var132;
                                 boolean var134 = var133;
                                 if (var134) {
                                    break label124;
                                 }
                              }

                              if (MINECRAFTCLIENT.player.isUsingItem()) {
                                 return;
                              }

                              Blink var73 = Blink.getBlinkModule1255();
                              var112 = var73;
                              Blink var74 = var112;
                              if (var74 == null) {
                                 break label123;
                              }
                              break label97;
                           }

                           Blink var135 = Blink.getBlinkModule1255();
                           var112 = var135;
                           Blink var136 = var112;
                           if (var136 == null) {
                              break label123;
                           }
                        }

                        if (var112.isFlag84()) {
                           return;
                        }

                        SelfTrap var77 = this;
                        Config var78 = var77.t;
                        Object var79 = var78.getValue();
                        NeverOnActivateEnum var96 = NeverOnActivateEnum.Always;
                        if (var79 != var96) {
                           break label100;
                        }
                        break label99;
                     }

                     SelfTrap var137 = this;
                     Config var138 = var137.t;
                     Object var139 = var138.getValue();
                     NeverOnActivateEnum var140 = NeverOnActivateEnum.Always;
                     if (var139 != var140) {
                        break label100;
                     }
                  }

                  Helper149.execute52();
               }

               this.intVal15 = 0;
               boolean var82 = SET2.removeIf(this::method696);
               boolean var84 = SET1.removeIf(this::method438);
               if (!SET.isEmpty()) {
                  boolean var88 = SET.removeIf(this::method438);
                  boolean var90 = SET2.removeIf(this::method603);
                  boolean var92 = SET1.removeIf(this::method438);
               }

               return;
            }

            int var94 = this.intVal13 - 1;
            this.intVal13 = var94;
         }
      }
   }

   boolean method438(BlockPos var1) {
      int var5 = this.intVal15;
      int var15 = this.v.getValue();
      if (var5 < var15) {
         if (this.method709(var1, false)) {
            int var18 = this.intVal15 + 1;
            this.intVal15 = var18;
            int var23 = this.w.getValue();
            this.intVal13 = var23;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean method709(BlockPos var1, boolean var2) {
      Helper42 var17;
      boolean var18;
      label54: {
         Helper126 var16;
         label61: {
            List var103 = this.x.getValue();
            boolean var126 = this.l.getValue();
            ScreenHotbarEnum var144 = this.u.getValue();
            Helper126 var3 = new Helper126(var1, var103, var126, var144);
            var16 = var3;
            var17 = Managers.manager16.method707(var1);
            if (this.n.getValue() && var17 != null) {
               Helper44 var31 = var17.helper44;
               long var73 = (long)(this.m.getValue() * 1000.0);
               if (!var31.method722(var73)) {
                  if (var17.flag1) {
                     Helper126 var189 = var16;
                     SelfTrap var192 = this;
                     Config var193 = var192.r;
                     Object var194 = var193.getValue();
                     Double var195 = (Double)var194;
                     double var196 = var195;
                     SelfTrap var204 = this;
                     Config var205 = var204.s;
                     Object var206 = var205.getValue();
                     Boolean var207 = (Boolean)var206;
                     boolean var208 = var207;
                     SelfTrap var213 = this;
                     Config var214 = var213.p;
                     Object var215 = var214.getValue();
                     Boolean var216 = (Boolean)var215;
                     boolean var217 = var216;
                     SelfTrap var219 = this;
                     Config var220 = var219.o;
                     Object var221 = var220.getValue();
                     Double var222 = (Double)var221;
                     double var223 = var222;
                     boolean var190 = var189.method2075(var196, var208, var217, var223);
                     var18 = var190;
                     break label54;
                  }

                  boolean var183 = var2;
                  if (!var183) {
                     break label61;
                  }
               }
            } else {
               boolean var35 = var2;
               if (!var35) {
                  break label61;
               }
            }

            Helper126 var62 = var16;
            SelfTrap var89 = this;
            Config var90 = var89.r;
            Object var91 = var90.getValue();
            Double var92 = (Double)var91;
            double var93 = var92;
            SelfTrap var118 = this;
            Config var119 = var118.s;
            Object var120 = var119.getValue();
            Boolean var121 = (Boolean)var120;
            boolean var122 = var121;
            SelfTrap var137 = this;
            Config var138 = var137.p;
            Object var139 = var138.getValue();
            Boolean var140 = (Boolean)var139;
            boolean var141 = var140;
            SelfTrap var152 = this;
            Config var153 = var152.o;
            Object var154 = var153.getValue();
            Double var155 = (Double)var154;
            double var156 = var155;
            boolean var63 = var62.method2075(var93, var122, var141, var156);
            var18 = var63;
            break label54;
         }

         Helper126 var36 = var16;
         double var79 = this.r.getValue();
         boolean var110 = this.s.getValue();
         boolean var131 = this.p.getValue();
         double var149 = this.o.getValue();
         var18 = var36.method2071(var79, var110, var131, var149);
      }

      if (this.q.getValue() && Helper126.isFlag84()) {
         Iterator var20;
         if (!MINECRAFTCLIENT.world.getBlockState(var1).isReplaceable()) {
            if (var17 == null) {
               return var18;
            }

            BlockPos var95 = var1;
            int var96 = var95.getX();
            byte var111 = 1;
            int var97 = var96 - var111;
            double var98 = var97;
            BlockPos var132 = var1;
            int var133 = var132.getY();
            byte var151 = 1;
            int var134 = var133 - var151;
            double var135 = var134;
            BlockPos var8 = var1;
            int var158 = var8.getZ();
            byte var9 = 1;
            int var159 = var158 - var9;
            double var160 = var159;
            BlockPos var10 = var1;
            int var162 = var10.getX();
            byte var11 = 1;
            int var163 = var162 + var11;
            double var164 = var163;
            BlockPos var12 = var1;
            int var166 = var12.getY();
            byte var13 = 1;
            int var167 = var166 + var13;
            double var168 = var167;
            BlockPos var14 = var1;
            int var170 = var14.getZ();
            byte var15 = 1;
            int var171 = var170 + var15;
            double var172 = var171;
            Box var49 = new Box(var98, var135, var160, var164, var168, var172);
            Box var19 = var49;
            MinecraftClient var50 = MINECRAFTCLIENT;
            ClientWorld var51 = var50.world;
            Object var82 = null;
            Box var100 = var19;
            Predicate<Entity> var112 = SelfTrap::method576;
            List var52 = var51.getOtherEntities((Entity)var82, var100, var112);
            Iterator var53 = var52.iterator();
            var20 = var53;
         } else {
            BlockPos var197 = var1;
            int var198 = var197.getX();
            byte var202 = 1;
            int var199 = var198 - var202;
            double var200 = var199;
            BlockPos var209 = var1;
            int var210 = var209.getY();
            byte var218 = 1;
            int var211 = var210 - var218;
            double var212 = var211;
            BlockPos var174 = var1;
            int var224 = var174.getZ();
            byte var175 = 1;
            int var225 = var224 - var175;
            double var226 = var225;
            BlockPos var176 = var1;
            int var227 = var176.getX();
            byte var177 = 1;
            int var228 = var227 + var177;
            double var229 = var228;
            BlockPos var178 = var1;
            int var230 = var178.getY();
            byte var179 = 1;
            int var231 = var230 + var179;
            double var232 = var231;
            BlockPos var180 = var1;
            int var233 = var180.getZ();
            byte var181 = 1;
            int var234 = var233 + var181;
            double var235 = var234;
            Box var184 = new Box(var200, var212, var226, var229, var232, var235);
            Box var182 = var184;
            MinecraftClient var185 = MINECRAFTCLIENT;
            ClientWorld var186 = var185.world;
            Object var191 = null;
            Box var201 = var182;
            Predicate<Entity> var203 = SelfTrap::method576;
            List var187 = var186.getOtherEntities((Entity)var191, var201, var203);
            Iterator var188 = var187.iterator();
            var20 = var188;
         }

         while (var20.hasNext()) {
            Entity var59 = (Entity)var20.next();
            double var87 = this.o.getValue();
            boolean var117 = this.s.getValue();
            boolean var60 = Helper144.method1200(var59, var87, var117);
         }

         return var18;
      } else {
         return var18;
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Packet var4 = var1.getPacket417();
            if (var4 instanceof BundleS2CPacket) {
               for (Packet var3 : ((BundleS2CPacket)var4).getPackets()) {
                  this.setValue612(var3);
               }
            } else {
               Packet var44 = var4;
               this.setValue612(var44);
            }

            if (var4 instanceof DeathMessageS2CPacket var45) {
               ClientWorld var31 = MINECRAFTCLIENT.world;
               int var41 = var45.playerId();
               Entity var32 = var31.getEntityById(var41);
               ClientPlayerEntity var43 = MINECRAFTCLIENT.player;
               if (var32 == var43 && this.a.getValue()) {
                  this.execute53();
               }
            }
         }
      }
   }

   private void setValue612(Packet<?> var1) {
      Object var6 = this.config6.getValue();
      VANILLASEQUENTIALEnum var3 = VANILLASEQUENTIALEnum.SEQUENTIAL;
      if (var6 == var3) {
         MINECRAFTCLIENT.execute(() -> this.setValue613(var1));
      }
   }

   private void execute60() {
      SelfTrap var70;
      int var155;
      label145: {
         label144: {
            label143: {
               label158: {
                  List<BlockPos> var211;
                  label141: {
                     label148: {
                        label139: {
                           Iterator var213;
                           label138: {
                              BlockPos var6;
                              label137: {
                                 label149: {
                                    this.execute61();
                                    if (this.config12.getValue()) {
                                       if (!MINECRAFTCLIENT.player.isCrawling()) {
                                          MinecraftClient var2 = MINECRAFTCLIENT;
                                          ClientPlayerEntity var174 = var2.player;
                                          double var175 = var174.getX();
                                          MinecraftClient var4 = MINECRAFTCLIENT;
                                          ClientPlayerEntity var191 = var4.player;
                                          Box var192 = var191.getBoundingBox();
                                          double var193 = var192.getLengthY();
                                          MinecraftClient var5 = MINECRAFTCLIENT;
                                          ClientPlayerEntity var204 = var5.player;
                                          double var205 = var204.getY();
                                          double var195 = var193 + var205;
                                          MinecraftClient var207 = MINECRAFTCLIENT;
                                          ClientPlayerEntity var208 = var207.player;
                                          double var209 = var208.getZ();
                                          Mutable var30 = new Mutable(var175, var195, var209);
                                          BlockPos var31 = var30.up();
                                          var6 = var31;
                                          Set var32 = SET1;
                                          BlockPos var139 = var6;
                                          boolean var33 = var32.add(var139);
                                          SelfTrap var34 = this;
                                          boolean var35 = var34.isFlag764();
                                          if (!var35) {
                                             break label139;
                                          }
                                          break label137;
                                       }

                                       SelfTrap var22 = this;
                                       Config var23 = var22.z;
                                       Object var24 = var23.getValue();
                                       Boolean var25 = (Boolean)var24;
                                       boolean var26 = var25;
                                       if (!var26) {
                                          break label149;
                                       }
                                    } else {
                                       SelfTrap var233 = this;
                                       Config var234 = var233.z;
                                       Object var235 = var234.getValue();
                                       Boolean var236 = (Boolean)var235;
                                       boolean var237 = var236;
                                       if (!var237) {
                                          break label149;
                                       }
                                    }

                                    if (!MINECRAFTCLIENT.player.isCrawling()) {
                                       MinecraftClient var101 = MINECRAFTCLIENT;
                                       ClientPlayerEntity var102 = var101.player;
                                       Vec3d var103 = var102.getPos();
                                       List var104 = Helper149.method599(var103);
                                       var211 = var104;
                                       List var105 = var211;
                                       Iterator var106 = var105.iterator();
                                       var213 = var106;
                                       break label138;
                                    }

                                    MinecraftClient var230 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var259 = var230.player;
                                    double var260 = var259.getX();
                                    MinecraftClient var231 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var261 = var231.player;
                                    Box var262 = var261.getBoundingBox();
                                    double var263 = var262.getLengthY();
                                    MinecraftClient var232 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var265 = var232.player;
                                    double var266 = var265.getY();
                                    double var264 = var263 + var266;
                                    MinecraftClient var267 = MINECRAFTCLIENT;
                                    ClientPlayerEntity var268 = var267.player;
                                    double var269 = var268.getZ();
                                    Mutable var238 = new Mutable(var260, var264, var269);
                                    BlockPos var239 = var238.up();
                                    var6 = var239;
                                    Set var240 = SET1;
                                    BlockPos var256 = var6;
                                    boolean var241 = var240.add(var256);
                                    SelfTrap var242 = this;
                                    boolean var243 = var242.isFlag764();
                                    if (!var243) {
                                       break label139;
                                    }
                                    break label137;
                                 }

                                 MinecraftClient var250 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var251 = var250.player;
                                 Vec3d var252 = var251.getPos();
                                 List var253 = Helper149.method599(var252);
                                 var211 = var253;
                                 List var254 = var211;
                                 Iterator var255 = var254.iterator();
                                 var213 = var255;
                                 break label138;
                              }

                              BlockPos var140 = var6;
                              this.setValue974(var140);
                              break label139;
                           }

                           while (true) {
                              if (!var213.hasNext()) {
                                 break label148;
                              }

                              BlockPos var215 = (BlockPos)var213.next();
                              if (this.config10.getValue()) {
                                 Direction[] var217 = Helper137.ARRAY1;
                                 int var223 = var217.length;
                                 byte var225 = 0;

                                 while (true) {
                                    byte var121 = var225;
                                    int var165 = var223;
                                    if (var121 >= var165) {
                                       BlockPos var218 = var215.down();
                                       List var131 = var211;
                                       BlockPos var170 = var218;
                                       if (!var131.contains(var170)) {
                                          BlockPos var171 = var218;
                                          Set var183 = SET2;
                                          this.method1217(var171, var183, false, false);
                                       }
                                       break;
                                    }

                                    Direction[] var122 = var217;
                                    byte var166 = var225;
                                    Direction var227 = var122[var166];
                                    BlockPos var124 = var215;
                                    Direction var167 = var227;
                                    BlockPos var229 = var124.offset(var167);
                                    List var126 = var211;
                                    BlockPos var168 = var229;
                                    if (!var126.contains(var168)) {
                                       BlockPos var169 = var229;
                                       Set var182 = SET1;
                                       this.method1217(var169, var182, true, false);
                                    }

                                    var225 += 1;
                                 }
                              } else {
                                 BlockPos var219 = var215.down();
                                 List var136 = var211;
                                 BlockPos var172 = var219;
                                 if (!var136.contains(var172)) {
                                    BlockPos var173 = var219;
                                    Set var184 = SET2;
                                    this.method1217(var173, var184, false, false);
                                 }
                              }
                           }
                        }

                        var211 = Helper149.method599(MINECRAFTCLIENT.player.getPos());
                        Iterator var7 = var211.iterator();

                        label105:
                        while (true) {
                           if (!var7.hasNext()) {
                              SelfTrap var45 = this;
                              Config var46 = var45.config11;
                              Object var47 = var46.getValue();
                              Boolean var48 = (Boolean)var47;
                              boolean var49 = var48;
                              if (!var49) {
                                 break label158;
                              }
                              break label141;
                           }

                           BlockPos var216 = (BlockPos)var7.next();
                           if (this.config10.getValue()) {
                              Direction[] var221 = Helper137.ARRAY1;
                              int var224 = var221.length;
                              byte var226 = 0;

                              while (true) {
                                 byte var88 = var226;
                                 int var158 = var224;
                                 if (var88 >= var158) {
                                    BlockPos var222 = var216.down();
                                    List var98 = var211;
                                    BlockPos var163 = var222;
                                    if (!var98.contains(var163)) {
                                       BlockPos var164 = var222;
                                       Set var181 = SET2;
                                       this.method1217(var164, var181, false, false);
                                    }
                                    break label105;
                                 }

                                 Direction[] var89 = var221;
                                 byte var159 = var226;
                                 Direction var228 = var89[var159];
                                 BlockPos var91 = var216;
                                 Direction var160 = var228;
                                 BlockPos var13 = var91.offset(var160);
                                 List var93 = var211;
                                 BlockPos var161 = var13;
                                 if (!var93.contains(var161)) {
                                    BlockPos var162 = var13;
                                    Set var180 = SET1;
                                    this.method1217(var162, var180, true, false);
                                 }

                                 var226 += 1;
                              }
                           }

                           BlockPos var220 = var216.down();
                           List var81 = var211;
                           BlockPos var156 = var220;
                           if (!var81.contains(var156)) {
                              BlockPos var157 = var220;
                              Set var179 = SET2;
                              this.method1217(var157, var179, false, false);
                           }
                        }
                     }

                     SelfTrap var244 = this;
                     Config var245 = var244.config11;
                     Object var246 = var245.getValue();
                     Boolean var247 = (Boolean)var246;
                     boolean var248 = var247;
                     if (!var248) {
                        break label158;
                     }
                  }

                  for (BlockPos var214 : var211) {
                     Direction[] var8 = Helper137.ARRAY1;
                     int var9 = var8.length;
                     int var10 = 0;

                     while (true) {
                        int var61 = var10;
                        int var141 = var9;
                        if (var61 >= var141) {
                           break;
                        }

                        Direction[] var62 = var8;
                        int var142 = var10;
                        Direction var11 = var62[var142];
                        BlockPos var64 = var214;
                        Direction var143 = var11;
                        BlockPos var12 = var64.offset(var143);
                        List var66 = var211;
                        BlockPos var144 = var12;
                        if (!var66.contains(var144)) {
                           BlockPos var146 = var12.up();
                           Set var177 = SET1;
                           this.method1217(var146, var177, false, true);
                        }

                        var10++;
                     }
                  }

                  SelfTrap var69 = this;
                  var69.execute62();
                  var70 = this;
                  SelfTrap var147 = this;
                  int var148 = var147.intVal14;
                  if (var148 > 0) {
                     break label144;
                  }
                  break label143;
               }

               SelfTrap var249 = this;
               var249.execute62();
               var70 = this;
               SelfTrap var257 = this;
               int var258 = var257.intVal14;
               if (var258 > 0) {
                  break label144;
               }
            }

            var155 = this.j.getValue();
            break label145;
         }

         var155 = this.intVal14 - 1;
      }

      var70.intVal14 = var155;
   }

   private void execute61() {
      SET1.clear();
      SET.clear();
      SET2.clear();
      if (this.intVal14 <= 0) {
         LIST.clear();
      }
   }

   private void method1217(BlockPos var1, Set<BlockPos> var2, boolean var3, boolean var4) {
      boolean var7 = var2.add(var1);
      if (var3) {
         Object var11 = this.h.getValue();
         AlwaysMiningEnum var31 = AlwaysMiningEnum.Always;
         if (var11 != var31) {
            if (Managers.manager16.method708(var1)) {
               Object var16 = this.h.getValue();
               AlwaysMiningEnum var33 = AlwaysMiningEnum.Mining;
               if (var16 == var33) {
                  SelfTrap var17 = this;
                  BlockPos var34 = var1;
                  var17.setValue943(var34);
               }
            }
         } else {
            SelfTrap var40 = this;
            BlockPos var42 = var1;
            var40.setValue943(var42);
         }
      } else if (var4) {
         Object var24 = this.g.getValue();
         AlwaysMiningEnum var36 = AlwaysMiningEnum.Always;
         if (var24 != var36) {
            if (Managers.manager16.method708(var1)) {
               Object var29 = this.g.getValue();
               AlwaysMiningEnum var38 = AlwaysMiningEnum.Mining;
               if (var29 == var38) {
                  SelfTrap var30 = this;
                  BlockPos var39 = var1;
                  var30.setValue943(var39);
               }
            }
         } else {
            SelfTrap var41 = this;
            BlockPos var43 = var1;
            var41.setValue943(var43);
         }
      }

      if (this.isFlag764()) {
         this.setValue974(var1);
      }
   }

   private void setValue943(BlockPos var1) {
      Direction[] var7 = Helper137.ARRAY1;
      int var8 = var7.length;
      int var9 = 0;

      while (true) {
         int var14 = var9;
         int var3 = var8;
         if (var14 >= var3) {
            BlockPos var23 = var1.up();
            Set var25 = SET1;
            this.method1217(var23, var25, false, false);
            return;
         }

         Direction[] var15 = var7;
         int var19 = var9;
         Direction var4 = var15[var19];
         BlockPos var21 = var1.offset(var4);
         Set var24 = SET1;
         this.method1217(var21, var24, false, false);
         var9++;
      }
   }

   private boolean isFlag764() {
      boolean var8;
      if (this.intVal14 <= 0 && this.k.getValue() > 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   private void setValue974(BlockPos var1) {
      Block var8 = MINECRAFTCLIENT.world.getBlockState(var1).getBlock();
      Block var17 = Blocks.BEDROCK;
      if (var8 != var17) {
         double var22 = this.r.getValue();
         if (Helper144.method2182(var1, var22) == null) {
            double var28 = this.r.getValue();
            int var35 = this.k.getValue();
            List var5 = Helper144.method2185(var1, var28, var35);
            List var30 = var5;
            if (this.method1142(var30)) {
               List var15 = LIST;
               List var31 = var5;
               boolean var16 = var15.add(var31);
            }
         }
      }
   }

   private boolean method1142(List<Data37> var1) {
      boolean var9;
      if (!var1.isEmpty()) {
         if (Helper138.method696(((Data37)var1.getLast()).blockPos())) {
            var9 = true;
         } else {
            var9 = false;
         }
      } else {
         var9 = false;
      }

      return var9;
   }

   private void execute62() {
      if (!LIST.isEmpty()) {
         if (this.i.getValue()) {
            for (List<Data37> var5 : LIST) {
               Set<BlockPos> var19 = SET;
               Stream<BlockPos> var26 = var5.stream().map(Data37::blockPos);
               Collector<BlockPos, ?, HashSet<BlockPos>> var33 = Collectors.toCollection(HashSet::new);
               Collection<BlockPos> var28 = var26.collect(var33);
               boolean var20 = var19.addAll(var28);
            }
         } else {
            Stream<List<Data37>> var22 = LIST.stream();
            Comparator<List<Data37>> var30 = Comparator.comparingInt(List::size);
            var22.min(var30).ifPresent(SelfTrap::setValue604);
         }
      }
   }

   static void setValue604(List<Data37> var0) {
      Set<BlockPos> var1 = SET;
      Stream<BlockPos> var6 = var0.stream().map(Data37::blockPos);
      Collector<BlockPos, ?, HashSet<BlockPos>> var10 = Collectors.toCollection(HashSet::new);
      Collection<BlockPos> var8 = var6.collect(var10);
      boolean var4 = var1.addAll(var8);
   }

   void setValue613(Packet<?> var1) {
      if (var1 instanceof BlockUpdateS2CPacket var6 && this.config9.getValue()) {
         BlockPos var7 = var6.getPos();
         Set var20 = SET1;
         BlockPos var3 = var7;
         if (var20.contains(var3) && var6.getState().isReplaceable()) {
            BlockPos var71 = var7;
            boolean var26 = this.method709(var71, true);
         }
      }

      if (var1 instanceof ExplosionS2CPacket var88 && this.config7.getValue()) {
         double var37 = var88.getX();
         double var78 = var88.getY();
         double var83 = var88.getZ();
         BlockPos var90 = BlockPos.ofFloored(var37, var78, var83);
         Set var40 = SET1;
         BlockPos var72 = var90;
         if (var40.contains(var72)) {
            BlockPos var73 = var90;
            boolean var43 = this.method438(var73);
         }
      }

      if (var1 instanceof EntitySpawnS2CPacket var89) {
         EntityType var49 = var89.getEntityType();
         EntityType var74 = EntityType.END_CRYSTAL;
         if (var49.equals(var74)) {
            if (!this.config8.getValue()) {
               return;
            }

            double var57 = var89.getX();
            double var81 = var89.getY();
            double var86 = var89.getZ();
            BlockPos var91 = BlockPos.ofFloored(var57, var81, var86);

            for (BlockPos var9 : SET1) {
               BlockPos var67 = var9;
               BlockPos var75 = var91;
               if (var67.equals(var75)) {
                  BlockPos var76 = var9;
                  if (this.method438(var76)) {
                     break;
                  }
               }
            }
         }
      }
   }

   static boolean method576(Entity var0) {
      if (var0 instanceof EndCrystalEntity) {
         ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
         Vec3d var11 = var0.getPos();
         double var7 = ErrorInHashHelper3.method2152(var6, var11, true);
         double var13 = Helper149.method363();
         if (var7 < var13) {
            return true;
         }
      }

      return false;
   }

   boolean method603(BlockPos var1) {
      if (this.y.getValue()) {
         BlockPos var20 = Helper149.method2209(MINECRAFTCLIENT.player, false).down();
         if (!var1.equals(var20)) {
            SelfTrap var23 = this;
            BlockPos var24 = var1;
            return var23.method438(var24);
         }

         if (Managers.manager16.method711(var1)) {
            return false;
         }
      }

      SelfTrap var18 = this;
      BlockPos var22 = var1;
      return var18.method438(var22);
   }

   boolean method696(BlockPos var1) {
      if (this.y.getValue()) {
         BlockPos var20 = Helper149.method2209(MINECRAFTCLIENT.player, false).down();
         if (var1.equals(var20) && Managers.manager16.method711(var1)) {
            return false;
         }

         SelfTrap var23 = this;
         BlockPos var24 = var1;
         return var23.method438(var24);
      } else {
         SelfTrap var18 = this;
         BlockPos var22 = var1;
         return var18.method438(var22);
      }
   }

   static {
      ArrayList var0 = new ArrayList();
      LIST = var0;
      LinkedHashSet var1 = new LinkedHashSet();
      SET = var1;
      LinkedHashSet var2 = new LinkedHashSet();
      SET1 = var2;
      LinkedHashSet var3 = new LinkedHashSet();
      SET2 = var3;
   }
}
