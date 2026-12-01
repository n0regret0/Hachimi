package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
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
import net.hachimi.client.api.enums.AlwaysMiningEnum2;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.NeverOnActivateEnum2;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.VANILLASEQUENTIALEnum2;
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

public class Surround extends BlockPlacer {
   private static final List<List<Data37>> LIST;
   private static final Set<BlockPos> SET;
   private static final Set<BlockPos> SET1;
   private static final Set<BlockPos> SET2;
   private static Surround surroundModule;
   public final Config<VANILLASEQUENTIALEnum2> config6;
   public final Config<Boolean> config7;
   public final Config<Boolean> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> z;
   public final Config<List<Block>> y;
   public final Config<Integer> x;
   public final Config<Integer> w;
   public final Config<ScreenHotbarEnum> v;
   public final Config<NeverOnActivateEnum2> u;
   public final Config<Boolean> t;
   public final Config<Double> s;
   public final Config<Boolean> r;
   public final Config<Boolean> q;
   public final Config<Double> p;
   public final Config<Boolean> o;
   public final Config<Double> n;
   public final Config<Boolean> m;
   public final Config<Integer> l;
   public final Config<Integer> k;
   public final Config<Boolean> j;
   public final Config<AlwaysMiningEnum2> i;
   public final Config<Boolean> h;
   public final Config<Boolean> g;
   public final Config<Boolean> f;
   public final Config<Boolean> e;
   public final Config<Boolean> d;
   public final Config<Boolean> c;
   private int b;
   private int a;
   private int intVal13;

   public Surround() {
      super("Surround", "Surrounds you in blocks to prevent massive crystal damage", COMBATMISCEnum.COMBAT, 950);
      VANILLASEQUENTIALEnum2 var297 = VANILLASEQUENTIALEnum2.VANILLA;
      VANILLASEQUENTIALEnum2[] var418 = VANILLASEQUENTIALEnum2.values();
      EnumConfig var108 = new EnumConfig<>("Timing", "Timing for replacing blocks", var297, var418);
      Config var45 = this.register(var108);
      this.config6 = var45;
      Boolean var301 = false;
      BooleanConfig var109 = new BooleanConfig("Explosions", "Pre places before explosions", var301, () -> {
         Object var4 = this.config6.getValue();
         VANILLASEQUENTIALEnum2 var2 = VANILLASEQUENTIALEnum2.SEQUENTIAL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var47 = this.register(var109);
      this.config7 = var47;
      Boolean var305 = false;
      BooleanConfig var110 = new BooleanConfig("Spawn", "Pre places before end crystal spawn", var305, () -> {
         Object var4 = this.config6.getValue();
         VANILLASEQUENTIALEnum2 var2 = VANILLASEQUENTIALEnum2.SEQUENTIAL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var49 = this.register(var110);
      this.config8 = var49;
      Boolean var309 = false;
      BooleanConfig var111 = new BooleanConfig("Broke", "Pre places when block broke", var309, () -> {
         Object var4 = this.config6.getValue();
         VANILLASEQUENTIALEnum2 var2 = VANILLASEQUENTIALEnum2.SEQUENTIAL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var51 = this.register(var111);
      this.config9 = var51;
      Boolean var313 = true;
      BooleanConfig var112 = new BooleanConfig("Surround", "Surround your self", var313);
      Config var53 = this.register(var112);
      this.config10 = var53;
      Boolean var317 = false;
      BooleanConfig var113 = new BooleanConfig("StandHead", "Trap your head when you standing", var317);
      Config var55 = this.register(var113);
      this.config11 = var55;
      Boolean var321 = false;
      BooleanConfig var114 = new BooleanConfig("CrawlHead", "Trap your head when you crawling", var321);
      Config var57 = this.register(var114);
      this.config12 = var57;
      Boolean var325 = false;
      BooleanConfig var115 = new BooleanConfig("MineDownward", "Allow you to mine down", var325);
      Config var59 = this.register(var115);
      this.z = var59;
      Block[] var329 = new Block[2];
      Block var10 = Blocks.OBSIDIAN;
      var329[0] = var10;
      Block var495 = Blocks.ENDER_CHEST;
      var329[1] = var495;
      BlockListConfig var116 = new BlockListConfig("Blocks", "What blocks to use for surround", var329);
      Config var61 = this.register(var116);
      this.y = var61;
      Integer var333 = 0;
      Integer var435 = 2;
      Integer var479 = 20;
      NumberConfig var117 = new NumberConfig<>("Delay", "Delay, in ticks, between placements", var333, var435, var479);
      Config var63 = this.register(var117);
      this.x = var63;
      Integer var337 = 1;
      Integer var438 = 1;
      Integer var481 = 8;
      NumberConfig var118 = new NumberConfig<>("BPT", "in places, number of blocks", var337, var438, var481);
      Config var65 = this.register(var118);
      this.w = var65;
      ScreenHotbarEnum var340 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var440 = ScreenHotbarEnum.values();
      EnumConfig var119 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var340, var440);
      Config var67 = this.register(var119);
      this.v = var67;
      NeverOnActivateEnum2 var343 = NeverOnActivateEnum2.Never;
      NeverOnActivateEnum2[] var442 = NeverOnActivateEnum2.values();
      EnumConfig var120 = new EnumConfig<>("Center", "Teleports you to the center of the block", var343, var442);
      Config var69 = this.register(var120);
      this.u = var69;
      Boolean var347 = true;
      BooleanConfig var121 = new BooleanConfig("Rotate", "Automatically faces towards the obsidian being placed", var347);
      Config var71 = this.register(var121);
      this.t = var71;
      Double var352 = 0.0;
      Double var447 = 4.5;
      Double var484 = 6.0;
      NumberConfig var122 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var352, var447, var484);
      Config var73 = this.register(var122);
      this.s = var73;
      Boolean var356 = true;
      BooleanConfig var123 = new BooleanConfig("Protect", "Attempts to break crystals around surround positions to prevent surround break", var356);
      Config var75 = this.register(var123);
      this.r = var75;
      Boolean var360 = true;
      BooleanConfig var124 = new BooleanConfig("BreakCrystal", "Break crystals when placing blocks", var360);
      Config var77 = this.register(var124);
      this.q = var77;
      Double var365 = 0.0;
      Double var453 = 3.0;
      Double var487 = 6.0;
      NumberConfig var125 = new NumberConfig<>("BreakRange", "The distance of your entity reach", var365, var453, var487);
      Config var79 = this.register(var125);
      this.p = var79;
      Boolean var369 = true;
      BooleanConfig var126 = new BooleanConfig("AssumeBreak", "Assuming it has been broken", var369);
      Config var81 = this.register(var126);
      this.o = var81;
      Double var374 = 0.0;
      Double var458 = 0.7;
      Double var490 = 2.0;
      NumberConfig var127 = new NumberConfig<>("BreakTime", "Break time", var374, var458, var490, () -> this.o.getValue());
      Config var83 = this.register(var127);
      this.n = var83;
      Boolean var378 = false;
      BooleanConfig var128 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var378);
      Config var85 = this.register(var128);
      this.m = var85;
      Integer var382 = 0;
      Integer var462 = 2;
      Integer var492 = 8;
      NumberConfig var129 = new NumberConfig<>("Support", "The maximum number of blocks for helper can place", var382, var462, var492);
      Config var87 = this.register(var129);
      this.l = var87;
      Integer var386 = 0;
      Integer var465 = 3;
      Integer var494 = 20;
      NumberConfig var130 = new NumberConfig<>("CalcDelay", "Delay, in ticks, between support calculations", var386, var465, var494, () -> {
         boolean var6;
         if (this.l.getValue() > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var89 = this.register(var130);
      this.k = var89;
      Boolean var390 = true;
      BooleanConfig var131 = new BooleanConfig("Multi", "Allow multiple assignblocks", var390, () -> {
         boolean var6;
         if (this.l.getValue() > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var91 = this.register(var131);
      this.j = var91;
      AlwaysMiningEnum2 var393 = AlwaysMiningEnum2.Disable;
      AlwaysMiningEnum2[] var470 = AlwaysMiningEnum2.values();
      EnumConfig var132 = new EnumConfig<>("Extend", "Extends surround (Mining: if the block is being mined)", var393, var470);
      Config var93 = this.register(var132);
      this.i = var93;
      Boolean var397 = false;
      BooleanConfig var133 = new BooleanConfig("GroundOnly", "Works only when you are standing on blocks", var397);
      Config var95 = this.register(var133);
      this.h = var95;
      Boolean var401 = false;
      BooleanConfig var134 = new BooleanConfig("PauseOnFlying", "Pauses the current process while you are flying", var401);
      Config var97 = this.register(var134);
      this.g = var97;
      Boolean var405 = false;
      BooleanConfig var135 = new BooleanConfig("PauseInFluid", "Pauses the current process while you are swimming", var405);
      Config var99 = this.register(var135);
      this.f = var99;
      Boolean var409 = false;
      BooleanConfig var136 = new BooleanConfig("DisableOnYDiff", "Automatically disables when your y level changes", var409);
      Config var101 = this.register(var136);
      this.e = var101;
      Boolean var413 = true;
      BooleanConfig var137 = new BooleanConfig("DisableOnJump", "Automatically disables when you jumping", var413);
      Config var103 = this.register(var137);
      this.d = var103;
      Boolean var417 = true;
      BooleanConfig var138 = new BooleanConfig("DisableOnDeath", "Toggles off when you die", var417);
      Config var105 = this.register(var138);
      this.c = var105;
      surroundModule = this;
   }

   public static Surround getSurroundModule1220() {
      return surroundModule;
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         Object var6 = this.u.getValue();
         NeverOnActivateEnum2 var2 = NeverOnActivateEnum2.OnActivate;
         if (var6 == var2) {
            Helper149.execute52();
         }
      }

      this.b = 0;
      this.a = 0;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label132: {
               label125: {
                  label133: {
                     label123: {
                        label134: {
                           SelfTrap var5 = SelfTrap.getSelfTrapModule1216();
                           if (var5 != null) {
                              if (var5.isFlag84()) {
                                 return;
                              }

                              Surround var14 = this;
                              var14.execute60();
                              Surround var15 = this;
                              Config var16 = var15.e;
                              Object var17 = var16.getValue();
                              Boolean var18 = (Boolean)var17;
                              boolean var19 = var18;
                              if (!var19) {
                                 break label134;
                              }
                           } else {
                              Surround var118 = this;
                              var118.execute60();
                              Surround var119 = this;
                              Config var120 = var119.e;
                              Object var121 = var120.getValue();
                              Boolean var122 = (Boolean)var121;
                              boolean var123 = var122;
                              if (!var123) {
                                 break label134;
                              }
                           }

                           double var22 = MINECRAFTCLIENT.player.prevY;
                           double var114 = MINECRAFTCLIENT.player.getY();
                           if (var22 < var114) {
                              this.execute53();
                              return;
                           }

                           Surround var26 = this;
                           Config var27 = var26.d;
                           Object var28 = var27.getValue();
                           Boolean var29 = (Boolean)var28;
                           boolean var30 = var29;
                           if (!var30) {
                              break label133;
                           }
                           break label123;
                        }

                        Surround var124 = this;
                        Config var125 = var124.d;
                        Object var126 = var125.getValue();
                        Boolean var127 = (Boolean)var126;
                        boolean var128 = var127;
                        if (!var128) {
                           break label133;
                        }
                     }

                     if (MINECRAFTCLIENT.player.input.jumping) {
                        this.execute53();
                        return;
                     }

                     Surround var35 = this;
                     int var36 = var35.b;
                     if (var36 > 0) {
                        break label132;
                     }
                     break label125;
                  }

                  Surround var129 = this;
                  int var130 = var129.b;
                  if (var130 > 0) {
                     break label132;
                  }
               }

               label104: {
                  label103: {
                     label135: {
                        Blink var117;
                        label101: {
                           label136: {
                              label99: {
                                 label137: {
                                    label97: {
                                       label138: {
                                          if (this.h.getValue()) {
                                             if (!MINECRAFTCLIENT.player.isOnGround()) {
                                                BlockPos var6 = MINECRAFTCLIENT.player.getBlockPos();
                                                ClientWorld var49 = MINECRAFTCLIENT.world;
                                                BlockPos var3 = var6;
                                                if (!(var49.getBlockState(var3).getBlock() instanceof LadderBlock)) {
                                                   return;
                                                }
                                             }

                                             Surround var53 = this;
                                             Config var54 = var53.g;
                                             Object var55 = var54.getValue();
                                             Boolean var56 = (Boolean)var55;
                                             boolean var57 = var56;
                                             if (!var57) {
                                                break label138;
                                             }
                                          } else {
                                             Surround var131 = this;
                                             Config var132 = var131.g;
                                             Object var133 = var132.getValue();
                                             Boolean var134 = (Boolean)var133;
                                             boolean var135 = var134;
                                             if (!var135) {
                                                break label138;
                                             }
                                          }

                                          if (MINECRAFTCLIENT.player.isFallFlying()) {
                                             return;
                                          }

                                          Surround var61 = this;
                                          Config var62 = var61.f;
                                          Object var63 = var62.getValue();
                                          Boolean var64 = (Boolean)var63;
                                          boolean var65 = var64;
                                          if (!var65) {
                                             break label137;
                                          }
                                          break label97;
                                       }

                                       Surround var136 = this;
                                       Config var137 = var136.f;
                                       Object var138 = var137.getValue();
                                       Boolean var139 = (Boolean)var138;
                                       boolean var140 = var139;
                                       if (!var140) {
                                          break label137;
                                       }
                                    }

                                    if (MINECRAFTCLIENT.player.isInFluid()) {
                                       return;
                                    }

                                    Surround var69 = this;
                                    Config var70 = var69.config1;
                                    Object var71 = var70.getValue();
                                    Boolean var72 = (Boolean)var71;
                                    boolean var73 = var72;
                                    if (var73) {
                                       break label136;
                                    }
                                    break label99;
                                 }

                                 Surround var141 = this;
                                 Config var142 = var141.config1;
                                 Object var143 = var142.getValue();
                                 Boolean var144 = (Boolean)var143;
                                 boolean var145 = var144;
                                 if (var145) {
                                    break label136;
                                 }
                              }

                              if (MINECRAFTCLIENT.player.isUsingItem()) {
                                 return;
                              }

                              Blink var77 = Blink.getBlinkModule1255();
                              var117 = var77;
                              Blink var78 = var117;
                              if (var78 == null) {
                                 break label135;
                              }
                              break label101;
                           }

                           Blink var146 = Blink.getBlinkModule1255();
                           var117 = var146;
                           Blink var147 = var117;
                           if (var147 == null) {
                              break label135;
                           }
                        }

                        if (var117.isFlag84()) {
                           return;
                        }

                        Surround var81 = this;
                        Config var82 = var81.u;
                        Object var83 = var82.getValue();
                        NeverOnActivateEnum2 var99 = NeverOnActivateEnum2.Always;
                        if (var83 != var99) {
                           break label104;
                        }
                        break label103;
                     }

                     Surround var148 = this;
                     Config var149 = var148.u;
                     Object var150 = var149.getValue();
                     NeverOnActivateEnum2 var151 = NeverOnActivateEnum2.Always;
                     if (var150 != var151) {
                        break label104;
                     }
                  }

                  Helper149.execute52();
               }

               this.intVal13 = 0;
               boolean var86 = SET2.removeIf(this::method696);
               boolean var88 = SET1.removeIf(this::method438);
               if (!SET.isEmpty()) {
                  boolean var92 = SET.removeIf(this::method438);
                  boolean var94 = SET2.removeIf(this::method603);
                  boolean var96 = SET1.removeIf(this::method438);
               }

               return;
            }

            int var112 = this.b - 1;
            this.b = var112;
         }
      }
   }

   boolean method438(BlockPos var1) {
      int var5 = this.intVal13;
      int var16 = this.w.getValue();
      if (var5 >= var16) {
         return false;
      } else if (this.method709(var1, false)) {
         int var19 = this.intVal13 + 1;
         this.intVal13 = var19;
         int var24 = this.x.getValue();
         this.b = var24;
         return true;
      } else {
         return false;
      }
   }

   private boolean method709(BlockPos var1, boolean var2) {
      Helper42 var17;
      boolean var173;
      label53: {
         Helper126 var16;
         label60: {
            List var102 = this.y.getValue();
            boolean var125 = this.m.getValue();
            ScreenHotbarEnum var143 = this.v.getValue();
            Helper126 var3 = new Helper126(var1, var102, var125, var143);
            var16 = var3;
            var17 = Managers.manager16.method707(var1);
            if (this.o.getValue() && var17 != null) {
               Helper44 var30 = var17.helper44;
               long var72 = (long)(this.n.getValue() * 1000.0);
               if (!var30.method722(var72) && !var17.flag1) {
                  boolean var183 = var2;
                  if (!var183) {
                     break label60;
                  }
               }
            } else {
               boolean var34 = var2;
               if (!var34) {
                  break label60;
               }
            }

            Helper126 var61 = var16;
            double var92 = this.s.getValue();
            boolean var121 = this.t.getValue();
            boolean var140 = this.q.getValue();
            double var155 = this.p.getValue();
            var173 = var61.method2075(var92, var121, var140, var155);
            break label53;
         }

         Helper126 var35 = var16;
         double var78 = this.s.getValue();
         boolean var109 = this.t.getValue();
         boolean var130 = this.q.getValue();
         double var148 = this.p.getValue();
         var173 = var35.method2071(var78, var109, var130, var148);
      }

      if (this.r.getValue() && Helper126.isFlag84()) {
         Iterator var19;
         if (!MINECRAFTCLIENT.world.getBlockState(var1).isReplaceable()) {
            if (var17 == null) {
               return var173;
            }

            BlockPos var94 = var1;
            int var95 = var94.getX();
            byte var110 = 1;
            int var96 = var95 - var110;
            double var97 = var96;
            BlockPos var131 = var1;
            int var132 = var131.getY();
            byte var150 = 1;
            int var133 = var132 - var150;
            double var134 = var133;
            BlockPos var8 = var1;
            int var157 = var8.getZ();
            byte var9 = 1;
            int var158 = var157 - var9;
            double var159 = var158;
            BlockPos var10 = var1;
            int var161 = var10.getX();
            byte var11 = 1;
            int var162 = var161 + var11;
            double var163 = var162;
            BlockPos var12 = var1;
            int var165 = var12.getY();
            byte var13 = 1;
            int var166 = var165 + var13;
            double var167 = var166;
            BlockPos var14 = var1;
            int var169 = var14.getZ();
            byte var15 = 1;
            int var170 = var169 + var15;
            double var171 = var170;
            Box var48 = new Box(var97, var134, var159, var163, var167, var171);
            Box var18 = var48;
            MinecraftClient var49 = MINECRAFTCLIENT;
            ClientWorld var50 = var49.world;
            Object var81 = null;
            Box var99 = var18;
            Predicate<Entity> var111 = Surround::method576;
            List var51 = var50.getOtherEntities((Entity)var81, var99, var111);
            Iterator var52 = var51.iterator();
            var19 = var52;
         } else {
            BlockPos var190 = var1;
            int var191 = var190.getX();
            byte var195 = 1;
            int var192 = var191 - var195;
            double var193 = var192;
            BlockPos var197 = var1;
            int var198 = var197.getY();
            byte var201 = 1;
            int var199 = var198 - var201;
            double var200 = var199;
            BlockPos var174 = var1;
            int var202 = var174.getZ();
            byte var175 = 1;
            int var203 = var202 - var175;
            double var204 = var203;
            BlockPos var176 = var1;
            int var205 = var176.getX();
            byte var177 = 1;
            int var206 = var205 + var177;
            double var207 = var206;
            BlockPos var178 = var1;
            int var208 = var178.getY();
            byte var179 = 1;
            int var209 = var208 + var179;
            double var210 = var209;
            BlockPos var180 = var1;
            int var211 = var180.getZ();
            byte var181 = 1;
            int var212 = var211 + var181;
            double var213 = var212;
            Box var184 = new Box(var193, var200, var204, var207, var210, var213);
            Box var182 = var184;
            MinecraftClient var185 = MINECRAFTCLIENT;
            ClientWorld var186 = var185.world;
            Object var189 = null;
            Box var194 = var182;
            Predicate<Entity> var196 = Surround::method576;
            List var187 = var186.getOtherEntities((Entity)var189, var194, var196);
            Iterator var188 = var187.iterator();
            var19 = var188;
         }

         while (var19.hasNext()) {
            Entity var58 = (Entity)var19.next();
            double var86 = this.p.getValue();
            boolean var116 = this.t.getValue();
            boolean var59 = Helper144.method1200(var58, var86, var116);
         }

         return var173;
      } else {
         return var173;
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Packet var4 = var1.getPacket417();
            if (var4 instanceof BundleS2CPacket) {
               for (Packet var43 : ((BundleS2CPacket)var4).getPackets()) {
                  this.setValue612(var43);
               }
            } else {
               Packet var44 = var4;
               this.setValue612(var44);
            }

            if (var4 instanceof DeathMessageS2CPacket var45) {
               ClientWorld var27 = MINECRAFTCLIENT.world;
               int var40 = var45.playerId();
               Entity var28 = var27.getEntityById(var40);
               ClientPlayerEntity var42 = MINECRAFTCLIENT.player;
               if (var28 == var42 && this.c.getValue()) {
                  this.execute53();
               }
            }
         }
      }
   }

   private void setValue612(Packet<?> var1) {
      Object var6 = this.config6.getValue();
      VANILLASEQUENTIALEnum2 var3 = VANILLASEQUENTIALEnum2.SEQUENTIAL;
      if (var6 == var3) {
         MINECRAFTCLIENT.execute(() -> this.setValue613(var1));
      }
   }

   private void execute60() {
      List<BlockPos> var172;
      label107: {
         label110: {
            label105: {
               BlockPos var173;
               label111: {
                  this.execute61();
                  if (this.config11.getValue()) {
                     if (!MINECRAFTCLIENT.player.isCrawling()) {
                        MinecraftClient var147 = MINECRAFTCLIENT;
                        ClientPlayerEntity var148 = var147.player;
                        double var149 = var148.getX();
                        MinecraftClient var5 = MINECRAFTCLIENT;
                        ClientPlayerEntity var159 = var5.player;
                        Box var160 = var159.getBoundingBox();
                        double var161 = var160.getLengthY();
                        MinecraftClient var6 = MINECRAFTCLIENT;
                        ClientPlayerEntity var165 = var6.player;
                        double var166 = var165.getY();
                        double var163 = var161 + var166;
                        MinecraftClient var168 = MINECRAFTCLIENT;
                        ClientPlayerEntity var169 = var168.player;
                        double var170 = var169.getZ();
                        Mutable var71 = new Mutable(var149, var163, var170);
                        BlockPos var72 = var71.up();
                        var173 = var72;
                        Set var73 = SET1;
                        BlockPos var132 = var173;
                        boolean var74 = var73.add(var132);
                        Surround var75 = this;
                        boolean var76 = var75.isFlag764();
                        if (!var76) {
                           break label105;
                        }
                        break label111;
                     }

                     Surround var23 = this;
                     Config var24 = var23.config12;
                     Object var25 = var24.getValue();
                     Boolean var26 = (Boolean)var25;
                     boolean var27 = var26;
                     if (!var27) {
                        break label110;
                     }
                  } else {
                     Surround var186 = this;
                     Config var187 = var186.config12;
                     Object var188 = var187.getValue();
                     Boolean var189 = (Boolean)var188;
                     boolean var190 = var189;
                     if (!var190) {
                        break label110;
                     }
                  }

                  if (!MINECRAFTCLIENT.player.isCrawling()) {
                     break label110;
                  }

                  MinecraftClient var198 = MINECRAFTCLIENT;
                  ClientPlayerEntity var199 = var198.player;
                  double var200 = var199.getX();
                  MinecraftClient var184 = MINECRAFTCLIENT;
                  ClientPlayerEntity var201 = var184.player;
                  Box var202 = var201.getBoundingBox();
                  double var203 = var202.getLengthY();
                  MinecraftClient var185 = MINECRAFTCLIENT;
                  ClientPlayerEntity var205 = var185.player;
                  double var206 = var205.getY();
                  double var204 = var203 + var206;
                  MinecraftClient var207 = MINECRAFTCLIENT;
                  ClientPlayerEntity var208 = var207.player;
                  double var209 = var208.getZ();
                  Mutable var191 = new Mutable(var200, var204, var209);
                  BlockPos var192 = var191.up();
                  var173 = var192;
                  Set var193 = SET1;
                  BlockPos var197 = var173;
                  boolean var194 = var193.add(var197);
                  Surround var195 = this;
                  boolean var196 = var195.isFlag764();
                  if (!var196) {
                     break label105;
                  }
               }

               BlockPos var133 = var173;
               this.setValue974(var133);
            }

            var172 = Helper149.method599(MINECRAFTCLIENT.player.getPos());
            Iterator var174 = var172.iterator();

            while (true) {
               if (!var174.hasNext()) {
                  break label107;
               }

               BlockPos var177 = (BlockPos)var174.next();
               if (this.config10.getValue()) {
                  Direction[] var179 = Helper137.ARRAY1;
                  int var181 = var179.length;
                  byte var182 = 0;

                  while (true) {
                     byte var103 = var182;
                     int var136 = var181;
                     if (var103 >= var136) {
                        BlockPos var180 = var177.down();
                        List var106 = var172;
                        BlockPos var137 = var180;
                        if (!var106.contains(var137)) {
                           BlockPos var138 = var180;
                           Set var152 = SET2;
                           this.method1221(var138, var152, false);
                        }
                        break label107;
                     }

                     Direction[] var109 = var179;
                     byte var139 = var182;
                     Direction var183 = var109[var139];
                     BlockPos var111 = var177;
                     Direction var140 = var183;
                     BlockPos var14 = var111.offset(var140);
                     List var113 = var172;
                     BlockPos var141 = var14;
                     if (!var113.contains(var141)) {
                        BlockPos var142 = var14;
                        Set var153 = SET1;
                        this.method1221(var142, var153, true);
                     }

                     var182 += 1;
                  }
               }

               BlockPos var178 = var177.down();
               List var96 = var172;
               BlockPos var134 = var178;
               if (!var96.contains(var134)) {
                  BlockPos var135 = var178;
                  Set var151 = SET2;
                  this.method1221(var135, var151, false);
               }
            }
         }

         var172 = Helper149.method599(MINECRAFTCLIENT.player.getPos());
      }

      for (BlockPos var8 : var172) {
         if (this.config10.getValue()) {
            Direction[] var9 = Helper137.ARRAY1;
            int var10 = var9.length;
            int var11 = 0;

            while (true) {
               int var53 = var11;
               int var123 = var10;
               if (var53 >= var123) {
                  BlockPos var175 = var8.down();
                  List var63 = var172;
                  BlockPos var128 = var175;
                  if (!var63.contains(var128)) {
                     BlockPos var129 = var175;
                     Set var145 = SET2;
                     this.method1221(var129, var145, false);
                  }
                  break;
               }

               Direction[] var54 = var9;
               int var124 = var11;
               Direction var12 = var54[var124];
               BlockPos var56 = var8;
               Direction var125 = var12;
               BlockPos var13 = var56.offset(var125);
               List var58 = var172;
               BlockPos var126 = var13;
               if (!var58.contains(var126)) {
                  BlockPos var127 = var13;
                  Set var144 = SET1;
                  this.method1221(var127, var144, true);
               }

               var11++;
            }
         } else {
            BlockPos var176 = var8.down();
            List var68 = var172;
            BlockPos var130 = var176;
            if (!var68.contains(var130)) {
               BlockPos var131 = var176;
               Set var146 = SET2;
               this.method1221(var131, var146, false);
            }
         }
      }

      this.execute62();
      Surround var40 = this;
      int var143;
      if (this.a > 0) {
         var143 = this.a - 1;
      } else {
         var143 = this.k.getValue();
      }

      var40.a = var143;
   }

   private void execute61() {
      SET1.clear();
      SET.clear();
      SET2.clear();
      if (this.a <= 0) {
         LIST.clear();
      }
   }

   private void method1221(BlockPos var1, Set<BlockPos> var2, boolean var3) {
      boolean var6 = var2.add(var1);
      if (var3) {
         Object var10 = this.i.getValue();
         AlwaysMiningEnum2 var20 = AlwaysMiningEnum2.Always;
         if (var10 != var20) {
            if (Managers.manager16.method708(var1)) {
               Object var15 = this.i.getValue();
               AlwaysMiningEnum2 var22 = AlwaysMiningEnum2.Mining;
               if (var15 == var22) {
                  Surround var16 = this;
                  BlockPos var23 = var1;
                  var16.setValue943(var23);
               }
            }
         } else {
            Surround var24 = this;
            BlockPos var25 = var1;
            var24.setValue943(var25);
         }
      }

      if (this.isFlag764()) {
         this.setValue974(var1);
      }
   }

   private void setValue943(BlockPos var1) {
      Direction[] var6 = Helper137.ARRAY1;
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         int var13 = var8;
         int var3 = var7;
         if (var13 >= var3) {
            BlockPos var22 = var1.up();
            Set var24 = SET1;
            this.method1221(var22, var24, false);
            return;
         }

         Direction[] var14 = var6;
         int var18 = var8;
         Direction var4 = var14[var18];
         BlockPos var20 = var1.offset(var4);
         Set var23 = SET1;
         this.method1221(var20, var23, false);
         var8++;
      }
   }

   private boolean isFlag764() {
      boolean var8;
      if (this.a <= 0) {
         if (this.l.getValue() > 0) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   private void setValue974(BlockPos var1) {
      Block var8 = MINECRAFTCLIENT.world.getBlockState(var1).getBlock();
      Block var17 = Blocks.BEDROCK;
      if (var8 != var17) {
         double var22 = this.s.getValue();
         if (Helper144.method2182(var1, var22) == null) {
            double var28 = this.s.getValue();
            int var35 = this.l.getValue();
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
         if (this.j.getValue()) {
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
            var22.min(var30).ifPresent(Surround::setValue604);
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
         if (var49.equals(var74) && this.config8.getValue()) {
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
      if (this.z.getValue()) {
         BlockPos var20 = Helper149.method2209(MINECRAFTCLIENT.player, false).down();
         if (var1.equals(var20)) {
            if (Managers.manager16.method711(var1)) {
               return false;
            }

            Surround var23 = this;
            BlockPos var24 = var1;
            return var23.method438(var24);
         }
      }

      Surround var18 = this;
      BlockPos var22 = var1;
      return var18.method438(var22);
   }

   boolean method696(BlockPos var1) {
      if (this.z.getValue()) {
         BlockPos var20 = Helper149.method2209(MINECRAFTCLIENT.player, false).down();
         if (!var1.equals(var20)) {
            Surround var23 = this;
            BlockPos var24 = var1;
            return var23.method438(var24);
         }

         if (Managers.manager16.method711(var1)) {
            return false;
         }
      }

      Surround var18 = this;
      BlockPos var22 = var1;
      return var18.method438(var22);
   }

   static {
      ArrayList var0 = new ArrayList();
      LIST = var0;
      HashSet var1 = new HashSet();
      SET = var1;
      HashSet var2 = new HashSet();
      SET1 = var2;
      HashSet var3 = new HashSet();
      SET2 = var3;
   }
}
