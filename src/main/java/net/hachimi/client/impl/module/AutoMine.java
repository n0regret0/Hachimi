package net.hachimi.client.impl.module;

import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.hachimi.client.api.Interface28;
import net.hachimi.client.api.Interface29;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.AllBlacklistEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper135;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper42;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class AutoMine extends BlockPlacer {
   public static AutoMine autoMineModule;
   Config<AllBlacklistEnum> config2;
   Config<List<Block>> config6;
   Config<List<Block>> config7;
   Config<Float> config8;
   Config<Float> config9;
   Config<LowestDistanceHighestDistanceEnum3> config10;
   Config<Boolean> config11;
   Config<Boolean> config12;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<Boolean> z;
   Config<Integer> y;
   private static final long x = 100L;
   private static final long w = 1000L;
   private static final boolean v = true;
   private Entity u;
   private BlockPos t;
   private final List<Entity> s;
   private final List<BlockPos> r;
   private long q;
   private final Long2LongOpenHashMap p;
   private final Interface28 o;
   private final Interface29 n;

   public AutoMine() {
      super("AutoMine", "Auto mine target blocks", COMBATMISCEnum.COMBAT);
      AllBlacklistEnum var153 = AllBlacklistEnum.All;
      AllBlacklistEnum[] var201 = AllBlacklistEnum.values();
      EnumConfig var73 = new EnumConfig<>("Selection", "How to use the blocks setting", var153, var201);
      Config var35 = this.register(var73);
      this.config2 = var35;
      Block[] var157 = new Block[9];
      Block var10 = Blocks.OBSIDIAN;
      var157[0] = var10;
      Block var236 = Blocks.CRYING_OBSIDIAN;
      var157[1] = var236;
      Block var237 = Blocks.ANCIENT_DEBRIS;
      var157[2] = var237;
      Block var238 = Blocks.NETHERITE_BLOCK;
      var157[3] = var238;
      Block var239 = Blocks.RESPAWN_ANCHOR;
      var157[4] = var239;
      Block var240 = Blocks.ANVIL;
      var157[5] = var240;
      Block var241 = Blocks.ENCHANTING_TABLE;
      var157[6] = var241;
      Block var242 = Blocks.ENDER_CHEST;
      var157[7] = var242;
      Block var243 = Blocks.BEACON;
      var157[8] = var243;
      BlockListConfig var74 = new BlockListConfig("Whitelist", "Valid block whitelist", var157);
      Config var37 = this.register(var74);
      this.config6 = var37;
      Block[] var161 = new Block[1];
      Block var244 = Blocks.COBWEB;
      var161[0] = var244;
      BlockListConfig var75 = new BlockListConfig("Blacklist", "Valid block blacklist", var161);
      Config var39 = this.register(var75);
      this.config7 = var39;
      Float var165 = 0.0F;
      Float var206 = 5.0F;
      Float var231 = 8.0F;
      NumberConfig var76 = new NumberConfig<>("TargetRange", "Max range to target entity", var165, var206, var231);
      Config var41 = this.register(var76);
      this.config8 = var41;
      Float var169 = 0.0F;
      Float var209 = 4.0F;
      Float var233 = 6.0F;
      NumberConfig var77 = new NumberConfig<>("MineRange", "Max range to break a block", var169, var209, var233);
      Config var43 = this.register(var77);
      this.config9 = var43;
      LowestDistanceHighestDistanceEnum3 var172 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var211 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var78 = new EnumConfig<>("Sort", "How to filter targets within range", var172, var211);
      Config var45 = this.register(var78);
      this.config10 = var45;
      Boolean var176 = false;
      BooleanConfig var79 = new BooleanConfig("Wait", "Waiting for mining to finish", var176);
      Config var47 = this.register(var79);
      this.config11 = var47;
      Boolean var180 = true;
      BooleanConfig var80 = new BooleanConfig("Burrow", "Auto mine enemy's burrow", var180);
      Config var49 = this.register(var80);
      this.config12 = var49;
      Boolean var184 = false;
      BooleanConfig var81 = new BooleanConfig("Face", "Auto mine enemy's face", var184);
      Config var51 = this.register(var81);
      this.config13 = var51;
      Boolean var188 = true;
      BooleanConfig var82 = new BooleanConfig("Surround", "Auto mine enemy's surround", var188);
      Config var53 = this.register(var82);
      this.config14 = var53;
      Boolean var192 = false;
      BooleanConfig var83 = new BooleanConfig("CheckSelf", "Skip your surround block", var192);
      Config var55 = this.register(var83);
      this.config15 = var55;
      Boolean var196 = false;
      BooleanConfig var84 = new BooleanConfig("FriendSync", "Skip target block when friends mine", var196);
      Config var57 = this.register(var84);
      this.z = var57;
      Integer var200 = 0;
      Integer var220 = 5;
      Integer var235 = 10;
      NumberConfig var85 = new NumberConfig<>("Priority", "Priority of mining", var200, var220, var235);
      Config var59 = this.register(var85);
      this.y = var59;
      Object var60 = null;
      this.u = (Entity)var60;
      Object var61 = null;
      this.t = (BlockPos)var61;
      ArrayList var62 = new ArrayList();
      this.s = var62;
      ArrayList var63 = new ArrayList();
      this.r = var63;
      this.q = 0L;
      Long2LongOpenHashMap var66 = new Long2LongOpenHashMap();
      this.p = var66;
      this.o = var1 -> {
         if (MINECRAFTCLIENT.player != null) {
            if (MINECRAFTCLIENT.world != null && this.u instanceof PlayerEntity var21) {
               AutoCrystal var197 = AutoCrystal.getAutoCrystalModule1001();
               if (var197 != null) {
                  Direction[] var23 = Helper137.ARRAY1;
                  int var24 = var23.length;
                  int var25 = 0;

                  while (true) {
                     int var49x = var25;
                     int var3 = var24;
                     if (var49x >= var3) {
                        Direction[] var198 = Helper137.ARRAY1;
                        int var200x = var198.length;
                        byte var201x = 0;

                        while (true) {
                           byte var54 = var201x;
                           int var122 = var200x;
                           if (var54 >= var122) {
                              if (this.config13.getValue()) {
                                 BlockPos var140 = var21.getBlockPos().up(2);
                                 if (var1.equals(var140)) {
                                    AutoCrystal var110 = var197;
                                    BlockPos var143 = var21.getBlockPos().up();
                                    boolean var111 = var110.method709(var143, true);
                                 }
                              }

                              return;
                           }

                           Direction[] var55x = var198;
                           byte var123 = var201x;
                           Direction var26 = var55x[var123];
                           BlockPos var58 = var21.getBlockPos();
                           Direction var124 = var26;
                           BlockPos var27 = var58.offset(var124);
                           BlockPos var125 = var27;
                           if (!var1.equals(var125)) {
                              var201x += 1;
                           } else {
                              long var62x = System.currentTimeMillis();
                              long var149 = this.q;
                              if (var62x - var149 < 100L) {
                                 return;
                              }

                              Box var28 = Box.of(Vec3d.ofCenter(var27), 5.0, 6.0, 5.0);
                              BlockPos var153x = var27;
                              Box var70 = new Box(var153x);
                              Box var29 = var70;

                              for (BlockPos var31 : setValue974(var28)) {
                                 ClientWorld var80x = MINECRAFTCLIENT.world;
                                 BlockPos var128 = var31;
                                 if (var80x.getBlockState(var128).isAir()) {
                                    ClientWorld var84x = MINECRAFTCLIENT.world;
                                    BlockPos var130 = var31.down();
                                    BlockState var32 = var84x.getBlockState(var130);
                                    BlockState var86 = var32;
                                    Block var131 = Blocks.OBSIDIAN;
                                    if (!var86.isOf(var131)) {
                                       BlockState var88 = var32;
                                       Block var132 = Blocks.BEDROCK;
                                       if (!var88.isOf(var132)) {
                                          continue;
                                       }

                                       MinecraftClient var90 = MINECRAFTCLIENT;
                                       ClientWorld var91 = var90.world;
                                       Object var133 = null;
                                       BlockPos var7 = var31;
                                       Box var154 = new Box(var7);
                                       double var165x = 0.0;
                                       double var174 = 1.0;
                                       double var11 = 0.0;
                                       Box var155 = var154.stretch(var165x, var174, var11);
                                       Predicate<Entity> var167 = var0 -> {
                                          boolean var5;
                                          if (!var0.isSpectator() && !(var0 instanceof EndCrystalEntity)) {
                                             var5 = true;
                                          } else {
                                             var5 = false;
                                          }

                                          return var5;
                                       };
                                       List var92 = var91.getOtherEntities((Entity)var133, var155, var167);
                                       boolean var93 = var92.isEmpty();
                                       if (!var93) {
                                          continue;
                                       }
                                    } else {
                                       MinecraftClient var206x = MINECRAFTCLIENT;
                                       ClientWorld var207 = var206x.world;
                                       Object var210 = null;
                                       BlockPos var204 = var31;
                                       Box var211x = new Box(var204);
                                       double var213 = 0.0;
                                       double var215 = 1.0;
                                       double var205 = 0.0;
                                       Box var212 = var211x.stretch(var213, var215, var205);
                                       Predicate<Entity> var214 = var0 -> {
                                          boolean var5;
                                          if (!var0.isSpectator() && !(var0 instanceof EndCrystalEntity)) {
                                             var5 = true;
                                          } else {
                                             var5 = false;
                                          }

                                          return var5;
                                       };
                                       List var208 = var207.getOtherEntities((Entity)var210, var212, var214);
                                       boolean var209x = var208.isEmpty();
                                       if (!var209x) {
                                          continue;
                                       }
                                    }

                                    double var160 = var31.getX() - 0.5;
                                    double var172x = var31.getY();
                                    double var179 = var31.getZ() - 0.5;
                                    double var185 = var31.getX() + 1.5;
                                    double var190 = var31.getY() + 2;
                                    double var195 = var31.getZ() + 1.5;
                                    Box var94 = new Box(var160, var172x, var179, var185, var190, var195);
                                    Box var95 = var94;
                                    Box var134 = var29;
                                    if (var95.intersects(var134)) {
                                       AutoCrystal var97 = var197;
                                       BlockPos var136 = var31.toImmutable();
                                       if (var97.method709(var136, true)) {
                                          long var137 = System.currentTimeMillis();
                                          this.q = var137;
                                       }

                                       return;
                                    }
                                 }
                              }

                              var201x += 1;
                           }
                        }
                     }

                     Direction[] var112 = var23;
                     int var144 = var25;
                     Direction var202 = var112[var144];
                     BlockPos var115 = var21.getBlockPos();
                     Direction var145 = var202;
                     BlockPos var203 = var115.offset(var145);
                     if (var203.equals(var1)) {
                        AutoCrystal var119 = var197;
                        BlockPos var147 = var203;
                        if (var119.method709(var147, true)) {
                           AutoCrystal var121 = var197;
                           BlockPos var148 = var203;
                           var121.setValue974(var148);
                        }
                     }

                     var25++;
                  }
               }
            }
         }
      };
      this.n = var1 -> {
         if (MINECRAFTCLIENT.player != null) {
            if (MINECRAFTCLIENT.world != null && this.u instanceof PlayerEntity var21) {
               AutoCrystal var157x = AutoCrystal.getAutoCrystalModule1001();
               if (var157x != null) {
                  Direction[] var23 = Helper137.ARRAY1;
                  int var24 = var23.length;
                  int var25 = 0;

                  while (true) {
                     int var49x = var25;
                     int var3 = var24;
                     if (var49x >= var3) {
                        return;
                     }

                     Direction[] var50 = var23;
                     int var95 = var25;
                     Direction var26 = var50[var95];
                     BlockPos var53x = var21.getBlockPos();
                     Direction var96 = var26;
                     BlockPos var27 = var53x.offset(var96);
                     BlockPos var97 = var27;
                     if (!var1.equals(var97)) {
                        var25++;
                     } else {
                        long var57x = System.currentTimeMillis();
                        long var111 = this.q;
                        if (var57x - var111 < 100L) {
                           return;
                        }

                        Box var28 = Box.of(Vec3d.ofCenter(var27), 2.5, 3.0, 2.5);
                        BlockPos var115 = var27;
                        Box var65 = new Box(var115);
                        Box var29 = var65;

                        for (BlockPos var31 : setValue974(var28)) {
                           ClientWorld var75x = MINECRAFTCLIENT.world;
                           BlockPos var100 = var31;
                           if (var75x.getBlockState(var100).isAir()) {
                              ClientWorld var79x = MINECRAFTCLIENT.world;
                              BlockPos var102 = var31.down();
                              BlockState var32 = var79x.getBlockState(var102);
                              BlockState var81x = var32;
                              Block var103 = Blocks.OBSIDIAN;
                              if (!var81x.isOf(var103)) {
                                 BlockState var83x = var32;
                                 Block var104 = Blocks.BEDROCK;
                                 if (!var83x.isOf(var104)) {
                                    continue;
                                 }

                                 MinecraftClient var85x = MINECRAFTCLIENT;
                                 ClientWorld var86 = var85x.world;
                                 Object var105 = null;
                                 BlockPos var7 = var31;
                                 Box var116 = new Box(var7);
                                 double var125 = 0.0;
                                 double var134 = 1.0;
                                 double var11 = 0.0;
                                 Box var117 = var116.stretch(var125, var134, var11);
                                 Predicate<Entity> var127 = var0 -> {
                                    boolean var5;
                                    if (!var0.isSpectator() && !(var0 instanceof EndCrystalEntity)) {
                                       var5 = true;
                                    } else {
                                       var5 = false;
                                    }

                                    return var5;
                                 };
                                 List var87 = var86.getOtherEntities((Entity)var105, var117, var127);
                                 boolean var88 = var87.isEmpty();
                                 if (!var88) {
                                    continue;
                                 }
                              } else {
                                 MinecraftClient var160 = MINECRAFTCLIENT;
                                 ClientWorld var161x = var160.world;
                                 Object var164 = null;
                                 BlockPos var158 = var31;
                                 Box var165x = new Box(var158);
                                 double var167 = 0.0;
                                 double var169x = 1.0;
                                 double var159 = 0.0;
                                 Box var166 = var165x.stretch(var167, var169x, var159);
                                 Predicate<Entity> var168 = var0 -> {
                                    boolean var5;
                                    if (!var0.isSpectator() && !(var0 instanceof EndCrystalEntity)) {
                                       var5 = true;
                                    } else {
                                       var5 = false;
                                    }

                                    return var5;
                                 };
                                 List var162 = var161x.getOtherEntities((Entity)var164, var166, var168);
                                 boolean var163 = var162.isEmpty();
                                 if (!var163) {
                                    continue;
                                 }
                              }

                              double var122 = var31.getX() - 0.5;
                              double var132 = var31.getY();
                              double var139 = var31.getZ() - 0.5;
                              double var145 = var31.getX() + 1.5;
                              double var150 = var31.getY() + 2;
                              double var155 = var31.getZ() + 1.5;
                              Box var89 = new Box(var122, var132, var139, var145, var150, var155);
                              Box var90 = var89;
                              Box var106 = var29;
                              if (var90.intersects(var106)) {
                                 AutoCrystal var92 = var157x;
                                 BlockPos var108 = var31.toImmutable();
                                 if (var92.method709(var108, true)) {
                                    long var109 = System.currentTimeMillis();
                                    this.q = var109;
                                 }

                                 return;
                              }
                           }
                        }

                        var25++;
                     }
                  }
               }
            }
         }
      };
      autoMineModule = this;
   }

   public static AutoMine getAutoMineModule1127() {
      return autoMineModule;
   }

   public PlayerEntity getPlayerEntity580() {
      return this.u instanceof PlayerEntity var7 ? var7 : null;
   }

   public Entity getEntity350() {
      return this.u;
   }

   @Override
   public void execute54() {
      Object var2 = null;
      this.u = (Entity)var2;
      Object var16 = null;
      this.t = (BlockPos)var16;
      this.r.clear();
      this.s.clear();
      this.p.clear();
      this.q = 0L;
      SpeedMine var3 = SpeedMine.getSpeedMineModule1560();
      if (var3 != null) {
         SpeedMine var14 = var3;
         Interface28 var20 = this.o;
         var14.setValue1556(var20);
         SpeedMine var15 = var3;
         Interface29 var22 = this.n;
         var15.setValue1558(var22);
      }
   }

   @Override
   public void onDisable() {
      SpeedMine var3 = SpeedMine.getSpeedMineModule1560();
      if (var3 != null) {
         SpeedMine var5 = var3;
         Interface28 var15 = this.o;
         var5.setValue1557(var15);
         SpeedMine var6 = var3;
         Interface29 var17 = this.n;
         var6.setValue1559(var17);
      }

      Object var18 = null;
      this.u = (Entity)var18;
      Object var19 = null;
      this.t = (BlockPos)var19;
      this.r.clear();
      this.s.clear();
      this.p.clear();
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof BlockBreakingProgressS2CPacket var6) {
         if (MINECRAFTCLIENT.player != null) {
            int var18 = var6.getEntityId();
            int var36 = MINECRAFTCLIENT.player.getId();
            if (var18 != var36) {
               int var42 = var6.getProgress();
               long var8 = var6.getPos().asLong();
               if (var42 >= 0) {
                  if (var42 <= 9) {
                     Long2LongOpenHashMap var32 = this.p;
                     long var40 = var8;
                     long var4 = System.currentTimeMillis();
                     long var33 = var32.put(var40, var4);
                  } else {
                     AutoMine var27 = this;
                     Long2LongOpenHashMap var28 = var27.p;
                     long var38 = var8;
                     long var29 = var28.remove(var38);
                  }
               } else {
                  AutoMine var43 = this;
                  Long2LongOpenHashMap var44 = var43.p;
                  long var46 = var8;
                  long var45 = var44.remove(var46);
               }
            }
         }
      }
   }

   private boolean method438(BlockPos var1) {
      Long2LongOpenHashMap var8 = this.p;
      long var20 = var1.asLong();
      long var6 = var8.get(var20);
      boolean var19;
      if (var6 != 0L) {
         long var14 = System.currentTimeMillis();
         long var22 = var6;
         if (var14 - var22 < 1000L) {
            var19 = true;
         } else {
            var19 = false;
         }
      } else {
         var19 = false;
      }

      return var19;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.isFlag765()) {
               SpeedMine var6 = SpeedMine.getSpeedMineModule1560();
               if (var6 != null) {
                  List var24 = this.s;
                  Comparator var257 = this.config10.getValue();
                  ErrorInHashHelper.method1861(var24, var1x -> {
                     if (var1x instanceof PlayerEntity var4) {
                        ClientPlayerEntity var31 = MINECRAFTCLIENT.player;
                        if (var1x.equals(var31)) {
                           return false;
                        }

                        Entity var33 = MINECRAFTCLIENT.cameraEntity;
                        if (var1x.equals(var33)) {
                           return false;
                        }

                        if (!var4.isDead()) {
                           if (!var4.isAlive()) {
                              return false;
                           }

                           float var18 = MINECRAFTCLIENT.player.distanceTo(var1x);
                           float var39 = this.config8.getValue();
                           if (var18 > var39) {
                              return false;
                           }

                           if (var4.isCreative()) {
                              return false;
                           }

                           MsgManager var23 = Managers.msgManager;
                           String var42 = var4.getName().getString();
                           boolean var30;
                           if (!var23.method56(var42)) {
                              var30 = true;
                           } else {
                              var30 = false;
                           }

                           return var30;
                        } else {
                           return false;
                        }
                     } else {
                        return false;
                     }
                  }, var257, 1);
                  if (!this.s.isEmpty()) {
                     label218: {
                        label206: {
                           label219: {
                              label204: {
                                 label220: {
                                    label202: {
                                       label221: {
                                          label200: {
                                             Entity var212 = this.s.get(0);
                                             this.u = var212;
                                             if (this.config11.getValue()) {
                                                if (var6.getBlockPos1574() == null) {
                                                   AutoMine var283 = this;
                                                   Config var284 = var283.config1;
                                                   Object var285 = var284.getValue();
                                                   Boolean var286 = (Boolean)var285;
                                                   boolean var287 = var286;
                                                   if (var287) {
                                                      break label221;
                                                   }
                                                   break label200;
                                                }

                                                if (var6.getBlockPos1573() != null) {
                                                   BlockPos var40 = var6.getBlockPos1574();
                                                   BlockPos var214 = var6.getBlockPos1573();
                                                   if (!var40.equals(var214)) {
                                                      ClientWorld var43 = MINECRAFTCLIENT.world;
                                                      BlockPos var216 = var6.getBlockPos1573();
                                                      if (!var43.isAir(var216)) {
                                                         return;
                                                      }
                                                   }
                                                }
                                             }

                                             AutoMine var45 = this;
                                             Config var46 = var45.config1;
                                             Object var47 = var46.getValue();
                                             Boolean var48 = (Boolean)var47;
                                             boolean var49 = var48;
                                             if (var49) {
                                                break label221;
                                             }
                                          }

                                          if (MINECRAFTCLIENT.player.isUsingItem()) {
                                             return;
                                          }

                                          AutoMine var53 = this;
                                          Config var54 = var53.config12;
                                          Object var55 = var54.getValue();
                                          Boolean var56 = (Boolean)var55;
                                          boolean var57 = var56;
                                          if (!var57) {
                                             break label220;
                                          }
                                          break label202;
                                       }

                                       AutoMine var288 = this;
                                       Config var289 = var288.config12;
                                       Object var290 = var289.getValue();
                                       Boolean var291 = (Boolean)var290;
                                       boolean var292 = var291;
                                       if (!var292) {
                                          break label220;
                                       }
                                    }

                                    for (BlockPos var282 : method599(this.u.getPos())) {
                                       BlockPos var253 = var282;
                                       if (this.method603(var253)) {
                                          SpeedMine var254 = var6;
                                          BlockPos var272 = var282;
                                          if (this.method1129(var254, var272)) {
                                             return;
                                          }
                                       }
                                    }

                                    AutoMine var65 = this;
                                    Config var66 = var65.config13;
                                    Object var67 = var66.getValue();
                                    Boolean var68 = (Boolean)var67;
                                    boolean var69 = var68;
                                    if (!var69) {
                                       break label219;
                                    }
                                    break label204;
                                 }

                                 AutoMine var293 = this;
                                 Config var294 = var293.config13;
                                 Object var295 = var294.getValue();
                                 Boolean var296 = (Boolean)var295;
                                 boolean var297 = var296;
                                 if (!var297) {
                                    break label219;
                                 }
                              }

                              for (BlockPos var281 : method1128(this.u.getPos())) {
                                 BlockPos var251 = var281;
                                 if (this.method603(var251)) {
                                    SpeedMine var252 = var6;
                                    BlockPos var271 = var281;
                                    if (this.method1129(var252, var271)) {
                                       return;
                                    }
                                 }
                              }

                              AutoMine var77 = this;
                              Config var78 = var77.config14;
                              Object var79 = var78.getValue();
                              Boolean var80 = (Boolean)var79;
                              boolean var81 = var80;
                              if (!var81) {
                                 break label218;
                              }
                              break label206;
                           }

                           AutoMine var298 = this;
                           Config var299 = var298.config14;
                           Object var300 = var299.getValue();
                           Boolean var301 = (Boolean)var300;
                           boolean var302 = var301;
                           if (!var302) {
                              break label218;
                           }
                        }

                        if (!this.u.isOnGround()) {
                           double var87 = this.u.prevY;
                           double var261 = this.u.getY();
                           if (var87 != var261) {
                              break label218;
                           }

                           AutoMine var90 = this;
                           AutoMine var217 = this;
                           Entity var218 = var217.u;
                           BlockPos var219 = var218.getBlockPos();
                           boolean var91 = var90.method696(var219);
                           if (!var91) {
                              break label218;
                           }
                        } else {
                           AutoMine var303 = this;
                           AutoMine var316 = this;
                           Entity var317 = var316.u;
                           BlockPos var318 = var317.getBlockPos();
                           boolean var304 = var303.method696(var318);
                           if (!var304) {
                              break label218;
                           }
                        }

                        this.r.clear();
                        List<BlockPos> var274 = Helper149.method599(this.u.getPos());

                        for (BlockPos var10 : var274) {
                           Direction[] var11 = Helper137.ARRAY1;
                           int var12 = var11.length;
                           int var13 = 0;

                           while (true) {
                              int var157 = var13;
                              int var239 = var12;
                              if (var157 >= var239) {
                                 break;
                              }

                              Direction[] var158 = var11;
                              int var240 = var13;
                              Direction var14 = var158[var240];
                              BlockPos var160 = var10;
                              Direction var241 = var14;
                              BlockPos var15 = var160.offset(var241);
                              if (!this.config15.getValue()) {
                                 List var184 = var274;
                                 BlockPos var248 = var15;
                                 if (!var184.contains(var248)) {
                                    BlockPos var249 = var15;
                                    if (this.method709(var249, false)) {
                                       List var189 = this.r;
                                       BlockPos var250 = var15;
                                       boolean var190 = var189.add(var250);
                                    }
                                 }
                              } else {
                                 label151: {
                                    List var167 = var274;
                                    BlockPos var242 = var15;
                                    if (!var167.contains(var242)) {
                                       BlockPos var243 = var15;
                                       if (this.method709(var243, true)) {
                                          List var172 = this.r;
                                          BlockPos var244 = var15;
                                          boolean var173 = var172.add(var244);
                                          break label151;
                                       }
                                    }

                                    if (this.r.isEmpty()) {
                                       List var177 = var274;
                                       BlockPos var245 = var15;
                                       if (!var177.contains(var245)) {
                                          BlockPos var246 = var15;
                                          if (this.method709(var246, false)) {
                                             List var182 = this.r;
                                             BlockPos var247 = var15;
                                             boolean var183 = var182.add(var247);
                                          }
                                       }
                                    }
                                 }
                              }

                              var13++;
                           }
                        }

                        label141:
                        if (!this.r.isEmpty()) {
                           BlockPos var276;
                           label139: {
                              label138: {
                                 label224: {
                                    List<BlockPos> var106 = this.r;
                                    Comparator<BlockPos> var222 = Comparator.comparingDouble(var1x -> {
                                       Vec3d var9x = MINECRAFTCLIENT.player.getPos();
                                       Vec3d var18 = Vec3d.ofCenter(var1x);
                                       double var6x = var9x.squaredDistanceTo(var18);
                                       double var16;
                                       if (this.method438(var1x)) {
                                          var16 = var6x - 1000000.0;
                                       } else {
                                          var16 = var6x;
                                       }

                                       return var16;
                                    });
                                    var106.sort(var222);
                                    if (this.t != null) {
                                       List var110 = this.r;
                                       BlockPos var224 = this.t;
                                       if (var110.contains(var224)) {
                                          SpeedMine var225 = var6;
                                          BlockPos var264 = this.t;
                                          boolean var113 = this.method1130(var225, var264);
                                          Object var226 = null;
                                          this.t = (BlockPos)var226;
                                          return;
                                       }

                                       SpeedMine var115 = var6;
                                       BlockPos var116 = var115.getBlockPos1574();
                                       if (var116 == null) {
                                          break label224;
                                       }
                                    } else {
                                       SpeedMine var305 = var6;
                                       BlockPos var306 = var305.getBlockPos1574();
                                       if (var306 == null) {
                                          break label224;
                                       }
                                    }

                                    List var118 = this.r;
                                    BlockPos var228 = var6.getBlockPos1574();
                                    if (var118.contains(var228)) {
                                       return;
                                    }

                                    AutoMine var120 = this;
                                    List<BlockPos> var121 = var120.r;
                                    AutoMine var229 = this;
                                    ToDoubleFunction<BlockPos> var230 = var1x -> this.method706(var1x);
                                    Comparator<BlockPos> var231 = Comparator.comparingDouble(var230);
                                    var121.sort(var231);
                                    AutoMine var122 = this;
                                    List<BlockPos> var123 = var122.r;
                                    byte var232 = 0;
                                    Object var124 = var123.get(var232);
                                    BlockPos var125 = (BlockPos)var124;
                                    var276 = var125;
                                    AutoMine var126 = this;
                                    List var127 = var126.r;
                                    int var128 = var127.size();
                                    byte var233 = 2;
                                    if (var128 < var233) {
                                       break label139;
                                    }
                                    break label138;
                                 }

                                 AutoMine var307 = this;
                                 List<BlockPos> var308 = var307.r;
                                 AutoMine var319 = this;
                                 ToDoubleFunction<BlockPos> var320 = var1x -> this.method706(var1x);
                                 Comparator<BlockPos> var321 = Comparator.comparingDouble(var320);
                                 var308.sort(var321);
                                 AutoMine var309 = this;
                                 List<BlockPos> var310 = var309.r;
                                 byte var322 = 0;
                                 Object var311 = var310.get(var322);
                                 BlockPos var312 = (BlockPos)var311;
                                 var276 = var312;
                                 AutoMine var313 = this;
                                 List var314 = var313.r;
                                 int var315 = var314.size();
                                 byte var323 = 2;
                                 if (var315 < var323) {
                                    break label139;
                                 }
                              }

                              if (var6.getBlockPos1573() == null) {
                                 BlockPos var9 = this.r.get(1);
                                 SpeedMine var235 = var6;
                                 BlockPos var265 = var9;
                                 boolean var136 = this.method1130(var235, var265);
                                 BlockPos var236 = var276;
                                 this.t = var236;
                                 break label141;
                              }
                           }

                           SpeedMine var238 = var6;
                           BlockPos var267 = var276;
                           boolean var148 = this.method1130(var238, var267);
                        }
                     }

                     if (this.getBoolean814() && this.u instanceof PlayerEntity var275) {
                        SpeedMine var237 = var6;
                        PlayerEntity var266 = var275;
                        this.method1131(var237, var266);
                     }
                  } else {
                     Object var208 = null;
                     this.u = (Entity)var208;
                  }
               }
            }
         }
      }
   }

   private static List<BlockPos> method599(Vec3d var0) {
      double var21 = var0.getX() + 0.25;
      double var40 = var0.getY();
      double var59 = var0.getZ() + 0.25;
      Mutable var1 = new Mutable(var21, var40, var59);
      Mutable var9 = var1;
      double var26 = var0.getX() - 0.25;
      double var45 = var0.getY();
      double var64 = var0.getZ() - 0.25;
      Mutable var13 = new Mutable(var26, var45, var64);
      Mutable var10 = var13;
      double var31 = var0.getX() + 0.25;
      double var50 = var0.getY();
      double var69 = var0.getZ() - 0.25;
      Mutable var14 = new Mutable(var31, var50, var69);
      Mutable var11 = var14;
      double var36 = var0.getX() - 0.25;
      double var55 = var0.getY();
      double var74 = var0.getZ() + 0.25;
      Mutable var15 = new Mutable(var36, var55, var74);
      Mutable var12 = var15;
      Mutable var16 = var9;
      Mutable var18 = var10;
      Mutable var38 = var11;
      Mutable var3 = var12;
      return List.of(var16, var18, var38, var3);
   }

   private static List<BlockPos> method1128(Vec3d var0) {
      double var18 = var0.getX() - 0.25;
      double var23 = var0.getY() + 1.5;
      double var28 = var0.getZ() - 0.25;
      double var33 = var0.getX() + 0.25;
      double var38 = var0.getY() + 1.5;
      double var43 = var0.getZ() + 0.25;
      Box var1 = new Box(var18, var23, var28, var33, var38, var43);
      return Helper137.method2079(var1);
   }

   private double method706(BlockPos var1) {
      Vec3d var7 = MINECRAFTCLIENT.player.getPos();
      return var1.getSquaredDistance(var7);
   }

   private boolean method709(BlockPos var1, boolean var2) {
      ClientWorld var20 = MINECRAFTCLIENT.world;
      BlockPos var66 = var1.down();
      Block var15 = var20.getBlockState(var66).getBlock();
      Block var23 = var15;
      Block var67 = Blocks.BEDROCK;
      Block var16;
      if (var23 != var67) {
         Block var24 = var15;
         Block var68 = Blocks.OBSIDIAN;
         if (var24 != var68) {
            return false;
         }

         MinecraftClient var25 = MINECRAFTCLIENT;
         ClientWorld var26 = var25.world;
         BlockPos var69 = var1;
         BlockState var27 = var26.getBlockState(var69);
         Block var28 = var27.getBlock();
         var16 = var28;
         MinecraftClient var29 = MINECRAFTCLIENT;
         ClientPlayerEntity var30 = var29.player;
         Vec3d var31 = var30.getEyePos();
         Vec3d var17 = var31;
         BlockPos var32 = var1;
         Vec3d var33 = var32.toCenterPos();
         Vec3d var18 = var33;
         Vec3d var34 = var17;
         Vec3d var70 = var18;
         double var35 = var34.distanceTo(var70);
         AutoMine var5 = this;
         Config var78 = var5.config9;
         Object var79 = var78.getValue();
         Float var80 = (Float)var79;
         float var81 = var80;
         double var82 = var81;
         double var156;
         int var37 = (var156 = var35 - var82) == 0.0 ? 0 : (var156 < 0.0 ? -1 : 1);
         if (var37 > 0) {
            return false;
         }
      } else {
         MinecraftClient var119 = MINECRAFTCLIENT;
         ClientWorld var120 = var119.world;
         BlockPos var133 = var1;
         BlockState var121 = var120.getBlockState(var133);
         Block var122 = var121.getBlock();
         var16 = var122;
         MinecraftClient var123 = MINECRAFTCLIENT;
         ClientPlayerEntity var124 = var123.player;
         Vec3d var125 = var124.getEyePos();
         Vec3d var117 = var125;
         BlockPos var126 = var1;
         Vec3d var127 = var126.toCenterPos();
         Vec3d var118 = var127;
         Vec3d var128 = var117;
         Vec3d var134 = var118;
         double var129 = var128.distanceTo(var134);
         AutoMine var107 = this;
         Config var136 = var107.config9;
         Object var137 = var136.getValue();
         Float var138 = (Float)var137;
         float var139 = var138;
         double var140 = var139;
         double var157;
         int var130 = (var157 = var129 - var140) == 0.0 ? 0 : (var157 < 0.0 ? -1 : 1);
         if (var130 > 0) {
            return false;
         }
      }

      boolean var64;
      label50: {
         if (!(var16 instanceof AirBlock)) {
            BlockState var43 = MINECRAFTCLIENT.world.getBlockState(var1);
            Block var72 = Blocks.FIRE;
            if (!var43.isOf(var72)) {
               BlockState var47 = MINECRAFTCLIENT.world.getBlockState(var1);
               Block var74 = Blocks.SOUL_FIRE;
               if (var47.isOf(var74)) {
                  var64 = true;
               } else {
                  var64 = false;
               }
               break label50;
            }
         }

         var64 = true;
      }

      if (!var64) {
         if (!this.method603(var1)) {
            return false;
         }

         AutoMine var53 = this;
         BlockPos var6 = var1;
         int var85 = var6.getX();
         double var86 = var85;
         BlockPos var7 = var1;
         int var89 = var7.getY();
         double var90 = var89;
         BlockPos var8 = var1;
         int var92 = var8.getZ();
         double var93 = var92;
         BlockPos var9 = var1;
         int var95 = var9.getX();
         byte var10 = 1;
         int var96 = var95 + var10;
         double var97 = var96;
         BlockPos var11 = var1;
         int var99 = var11.getY();
         byte var12 = 2;
         int var100 = var99 + var12;
         double var101 = var100;
         BlockPos var13 = var1;
         int var103 = var13.getZ();
         byte var14 = 1;
         int var104 = var103 + var14;
         double var105 = var104;
         Box var76 = new Box(var86, var90, var93, var97, var101, var105);
         boolean var54 = var53.method180(var76);
         if (var54) {
            return false;
         }
      } else {
         AutoMine var131 = this;
         BlockPos var108 = var1;
         int var141 = var108.getX();
         double var142 = var141;
         BlockPos var109 = var1;
         int var143 = var109.getY();
         double var144 = var143;
         BlockPos var110 = var1;
         int var145 = var110.getZ();
         double var146 = var145;
         BlockPos var111 = var1;
         int var147 = var111.getX();
         byte var112 = 1;
         int var148 = var147 + var112;
         double var149 = var148;
         BlockPos var113 = var1;
         int var150 = var113.getY();
         byte var114 = 2;
         int var151 = var150 + var114;
         double var152 = var151;
         BlockPos var115 = var1;
         int var153 = var115.getZ();
         byte var116 = 1;
         int var154 = var153 + var116;
         double var155 = var154;
         Box var135 = new Box(var142, var144, var146, var149, var152, var155);
         boolean var132 = var131.method180(var135);
         if (var132) {
            return false;
         }
      }

      return !var2 || !Helper149.method2210(MINECRAFTCLIENT.player, var1, true, true) ? true : this.isFlag764();
   }

   private boolean isFlag764() {
      BlockPos var3 = Helper149.method2209(MINECRAFTCLIENT.player, false);
      ClientWorld var9 = MINECRAFTCLIENT.world;
      BlockPos var21 = var3;
      if (var9.isAir(var21)) {
         return true;
      }

      SpeedMine var4 = SpeedMine.getSpeedMineModule1560();
      if (var4 != null) {
         BlockPos var5 = var4.getBlockPos1577();
         if (var5 != null) {
            BlockPos var17 = var5;
            BlockPos var22 = var3;
            if (var17.equals(var22)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean method180(Box var1) {
      ClientWorld var6 = MINECRAFTCLIENT.world;
      Object var3 = null;
      boolean var9;
      if (!var6.getOtherEntities((Entity)var3, var1, var0 -> method936(var0)).isEmpty()) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public boolean method603(BlockPos var1) {
      Block var4 = MINECRAFTCLIENT.world.getBlockState(var1).getBlock();
      if (var4 instanceof AirBlock) {
         return false;
      }

      if (!var4.getDefaultState().getFluidState().isEmpty()) {
         return false;
      }

      AllBlacklistEnum var5 = this.config2.getValue();
      AllBlacklistEnum var25 = var5;
      AllBlacklistEnum var65 = AllBlacklistEnum.Blacklist;
      if (var25 == var65) {
         List var62 = this.config7.getValue();
         Block var72 = var4;
         boolean var64;
         if (!var62.contains(var72)) {
            var64 = true;
         } else {
            var64 = false;
         }

         return var64;
      } else {
         AllBlacklistEnum var26 = var5;
         AllBlacklistEnum var66 = AllBlacklistEnum.Whitelist;
         if (var26 == var66) {
            List var30 = this.config6.getValue();
            Block var67 = var4;
            return var30.contains(var67);
         }

         if (this.z.getValue()) {
            for (Helper42 var7 : Managers.manager16.concurrentHashMap.values()) {
               if (var7.getEntity713() instanceof PlayerEntity var9 && var7.blockPos.equals(var1)) {
                  MsgManager var55 = Managers.msgManager;
                  String var71 = var9.getName().getString();
                  if (var55.method56(var71)) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            return true;
         }
      }
   }

   private static boolean method936(Entity var0) {
      boolean var7;
      if (var0.isSpectator() || var0 instanceof ItemEntity) {
         var7 = false;
      } else if (!(var0 instanceof EndCrystalEntity)) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   private boolean method1129(SpeedMine var1, BlockPos var2) {
      BlockPos var6 = var1.getBlockPos1573();
      if (var6 != null) {
         if (var6.equals(var2)) {
            return false;
         }

         AutoMine var16 = this;
         SpeedMine var17 = var1;
         BlockPos var15 = var2;
         return var16.method1130(var17, var15);
      } else {
         AutoMine var11 = this;
         SpeedMine var14 = var1;
         BlockPos var5 = var2;
         return var11.method1130(var14, var5);
      }
   }

   private boolean method1130(SpeedMine var1, BlockPos var2) {
      return var1.method696(var2);
   }

   private boolean method696(BlockPos var1) {
      ClientWorld var6 = MINECRAFTCLIENT.world;
      BlockPos var13 = var1.down();
      Block var5 = var6.getBlockState(var13).getBlock();
      boolean var12;
      if (!Manager16.method438(var1)) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   private boolean isFlag765() {
      if (Managers.manager2 == null) {
         return false;
      }

      Module var5 = Managers.manager2.method527("BackTrack");
      boolean var12;
      if (var5 != null && var5.isFlag84()) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   private boolean getBoolean814() {
      if (this.u == null) {
         return false;
      }

      Box var16 = this.u.getBoundingBox();
      double var48 = this.u.getHeight() / 2.0;
      Box var9 = var16.contract(0.0, var48, 0.0);
      int var21 = MathHelper.floor(var9.minX);
      int var38 = MathHelper.floor(var9.minY);
      int var43 = MathHelper.floor(var9.minZ);
      int var53 = MathHelper.floor(var9.maxX);
      int var56 = MathHelper.floor(var9.maxY);
      int var62 = MathHelper.floor(var9.maxZ);

      for (BlockPos var11 : BlockPos.iterate(var21, var38, var43, var53, var56, var62)) {
         ClientWorld var31 = MINECRAFTCLIENT.world;
         BlockPos var39 = var11;
         BlockState var32 = var31.getBlockState(var39);
         Block var40 = Blocks.BEDROCK;
         if (var32.isOf(var40)) {
            return true;
         }
      }

      return false;
   }

   private void method1131(SpeedMine var1, PlayerEntity var2) {
      boolean var11 = var2.isCrawling();
      Box var27 = var2.getBoundingBox();
      double var140 = var2.getHeight() / 2.0;
      Box var12 = var27.contract(0.0, var140, 0.0);
      int var32 = MathHelper.floor(var12.minX);
      int var109 = MathHelper.floor(var12.minY);
      int var136 = MathHelper.floor(var12.minZ);
      int var145 = MathHelper.floor(var12.maxX);
      int var148 = MathHelper.floor(var12.maxY);
      int var154 = MathHelper.floor(var12.maxZ);
      Iterator var13 = BlockPos.iterate(var32, var109, var136, var145, var148, var154).iterator();

      while (var13.hasNext()) {
         BlockPos var15 = ((BlockPos)var13.next()).toImmutable();
         BlockPos var105;
         if (var11) {
            var105 = var15;
         } else {
            var105 = var15.up();
         }

         label97: {
            label96: {
               label105: {
                  BlockPos var16 = var105;
                  BlockPos var17 = var16.up();
                  BlockPos var110 = var16;
                  if (this.method603(var110)) {
                     BlockPos var111 = var16;
                     if (var1.method696(var111)) {
                        return;
                     }

                     MinecraftClient var50 = MINECRAFTCLIENT;
                     ClientWorld var51 = var50.world;
                     BlockPos var112 = var15;
                     BlockPos var113 = var112.down();
                     BlockState var52 = var51.getBlockState(var113);
                     Block var114 = Blocks.BEDROCK;
                     boolean var53 = var52.isOf(var114);
                     if (var53) {
                        break label105;
                     }
                  } else {
                     BlockPos var132 = var17;
                     if (this.method603(var132)) {
                        BlockPos var133 = var17;
                        if (var1.method696(var133)) {
                           return;
                        }
                     }

                     MinecraftClient var160 = MINECRAFTCLIENT;
                     ClientWorld var161 = var160.world;
                     BlockPos var168 = var15;
                     BlockPos var169 = var168.down();
                     BlockState var162 = var161.getBlockState(var169);
                     Block var170 = Blocks.BEDROCK;
                     boolean var163 = var162.isOf(var170);
                     if (var163) {
                        break label105;
                     }
                  }

                  BlockPos var18 = var15.down();
                  boolean var19 = false;
                  Direction[] var20 = Helper137.ARRAY1;
                  int var21 = var20.length;
                  int var22 = 0;

                  while (true) {
                     int var61 = var22;
                     int var115 = var21;
                     if (var61 >= var115) {
                        if (!var19) {
                           BlockPos var122 = var18;
                           if (this.method603(var122)) {
                              BlockPos var123 = var18;
                              if (var1.method696(var123)) {
                                 return;
                              }
                           }
                        }

                        AutoMine var82 = this;
                        BlockPos var124 = var15;
                        boolean var83 = var82.method708(var124);
                        if (var83) {
                           break label97;
                        }
                        break label96;
                     }

                     Direction[] var62 = var20;
                     int var116 = var22;
                     Direction var23 = var62[var116];
                     BlockPos var64 = var18;
                     Direction var117 = var23;
                     BlockPos var24 = var64.offset(var117);
                     BlockPos var118 = var24;
                     label76:
                     if (this.method603(var118)) {
                        if (Helper135.method708(var24)) {
                           ClientWorld var71 = MINECRAFTCLIENT.world;
                           BlockPos var120 = var24.up();
                           if (var71.getBlockState(var120).isAir()) {
                              break label76;
                           }

                           SpeedMine var74 = var1;
                           BlockPos var121 = var24;
                           boolean var75 = var74.method696(var121);
                           if (var75) {
                              return;
                           }
                        } else {
                           SpeedMine var164 = var1;
                           BlockPos var171 = var24;
                           boolean var165 = var164.method696(var171);
                           if (var165) {
                              return;
                           }
                        }

                        var19 = true;
                     }

                     var22++;
                  }
               }

               AutoMine var166 = this;
               BlockPos var172 = var15;
               boolean var167 = var166.method708(var172);
               if (var167) {
                  break label97;
               }
            }

            BlockPos var125 = var15;
            boolean var85 = var1.method696(var125);
         }

         Direction[] var155 = Helper137.ARRAY1;
         int var156 = var155.length;
         byte var157 = 0;

         while (true) {
            byte var90 = var157;
            int var126 = var156;
            if (var90 >= var126) {
               break;
            }

            Direction[] var91 = var155;
            byte var127 = var157;
            Direction var158 = var91[var127];
            BlockPos var93 = var15;
            Direction var128 = var158;
            BlockPos var159 = var93.offset(var128);
            BlockPos var129 = var159;
            if (!this.method708(var129)) {
               BlockPos var130 = var159;
               if (this.method603(var130)) {
                  BlockPos var131 = var159;
                  boolean var100 = var1.method696(var131);
               }
            }

            var157 += 1;
         }
      }
   }

   public double method1132(BlockPos var1) {
      if (!(this.u instanceof PlayerEntity var8)) {
         return 0.0;
      } else {
         if (AutoCrystal.getAutoCrystalModule1001() == null) {
            return 0.0;
         }

         PlayerEntity var5 = var8;
         double var10 = this.method1133(var1, true, var5);
         Direction[] var12 = Helper137.ARRAY1;
         int var13 = var12.length;
         int var14 = 0;

         while (true) {
            int var32 = var14;
            int var59 = var13;
            if (var32 >= var59) {
               if (var10 <= 0.0) {
                  return 0.0;
               }

               double var81 = var10 * 5.0;
               double var40 = var10;
               float var66 = var8.getHealth();
               float var76 = var8.getAbsorptionAmount();
               double var68 = var66 + var76;
               if (var40 >= var68) {
                  var81 += 200.0;
               }

               return var81;
            }

            Direction[] var51 = var12;
            int var60 = var14;
            Direction var15 = var51[var60];
            double var53 = var10;
            Direction var6 = var15;
            BlockPos var78 = var1.offset(var6);
            PlayerEntity var7 = var8;
            double var73 = this.method1133(var78, false, var7);
            var10 = Math.max(var53, var73);
            var14++;
         }
      }
   }

   private double method1133(BlockPos var1, boolean var2, PlayerEntity var3) {
      label26: {
         ClientWorld var14 = MINECRAFTCLIENT.world;
         BlockPos var35 = var1.down();
         BlockState var12 = var14.getBlockState(var35);
         BlockState var16 = var12;
         Block var36 = Blocks.OBSIDIAN;
         if (!var16.isOf(var36)) {
            BlockState var18 = var12;
            Block var37 = Blocks.BEDROCK;
            if (!var18.isOf(var37)) {
               return 0.0;
            }

            boolean var20 = var2;
            if (var20) {
               break label26;
            }
         } else {
            boolean var59 = var2;
            if (var59) {
               break label26;
            }
         }

         BlockState var13 = MINECRAFTCLIENT.world.getBlockState(var1);
         if (var13.isAir()) {
            PlayerEntity var28 = var3;
            BlockPos var6 = var1;
            int var41 = var6.getX();
            double var42 = var41;
            double var7 = 0.5;
            double var44 = var42 + var7;
            BlockPos var46 = var1;
            int var47 = var46.getY();
            double var48 = var47;
            BlockPos var9 = var1;
            int var50 = var9.getZ();
            double var51 = var50;
            double var10 = 0.5;
            double var53 = var51 + var10;
            Vec3d var39 = new Vec3d(var44, var48, var53);
            boolean var40 = false;
            return ErrorInHashHelper3.method2152(var28, var39, var40);
         }

         if (!var13.isReplaceable()) {
            return 0.0;
         }
      }

      PlayerEntity var60 = var3;
      BlockPos var55 = var1;
      int var63 = var55.getX();
      double var64 = var63;
      double var56 = 0.5;
      double var65 = var64 + var56;
      BlockPos var66 = var1;
      int var67 = var66.getY();
      double var68 = var67;
      BlockPos var57 = var1;
      int var69 = var57.getZ();
      double var70 = var69;
      double var58 = 0.5;
      double var71 = var70 + var58;
      Vec3d var61 = new Vec3d(var65, var68, var71);
      boolean var62 = false;
      return ErrorInHashHelper3.method2152(var60, var61, var62);
   }

   private boolean method708(BlockPos var1) {
      if (this.u == null) {
         return false;
      }

      Box var18 = this.u.getBoundingBox().contract(0.01, 0.1, 0.01);
      double var19 = this.u.getY();
      double var35 = var18.minX;
      double var8 = var19;
      double var37 = var18.minZ;
      double var39 = var18.maxX;
      double var41 = var19 + 0.1;
      double var44 = var18.maxZ;
      Box var30 = new Box(var35, var8, var37, var39, var41, var44);
      Vec3d var34 = Vec3d.ofCenter(var1);
      return var30.contains(var34);
   }

   private static Iterable<BlockPos> setValue974(Box var0) {
      int var9 = MathHelper.floor(var0.minX);
      int var15 = MathHelper.floor(var0.minY);
      int var19 = MathHelper.floor(var0.minZ);
      int var22 = MathHelper.floor(var0.maxX);
      int var25 = MathHelper.floor(var0.maxY);
      int var28 = MathHelper.floor(var0.maxZ);
      return BlockPos.stream(var9, var15, var19, var22, var25, var28).map(BlockPos::toImmutable).toList();
   }

   public Entity getEntity384() {
      return this.u;
   }

   public Set<BlockPos> getSet63() {
      LinkedHashSet var1 = new LinkedHashSet();
      LinkedHashSet var2 = var1;
      SpeedMine var3 = SpeedMine.getSpeedMineModule1560();
      if (var3 != null) {
         BlockPos var4 = var3.getBlockPos1573();
         if (var4 != null) {
            LinkedHashSet var11 = var2;
            BlockPos var23 = var4;
            boolean var12 = var11.add(var23);
         }

         BlockPos var5 = var3.getBlockPos1574();
         if (var5 != null) {
            LinkedHashSet var16 = var2;
            BlockPos var24 = var5;
            boolean var17 = var16.add(var24);
         }
      }

      if (this.t != null) {
         LinkedHashSet var20 = var2;
         BlockPos var26 = this.t;
         boolean var21 = var20.add(var26);
      }

      return var2;
   }

   @Override
   public String getModuleData() {
      String var6;
      if (this.u != null) {
         var6 = this.u.getName().getString();
      } else {
         var6 = null;
      }

      return var6;
   }
}
