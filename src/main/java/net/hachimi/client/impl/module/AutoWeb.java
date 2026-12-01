package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.AllOnGroundEnum;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper140;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class AutoWeb extends BlockPlacer {
   private static final Set<BlockPos> SET;
   private static final Set<BlockPos> SET1;
   private static final Set<BlockPos> SET2;
   private static AutoWeb autoWebModule;
   private final List<Entity> list;
   private final Vec3d[] array;
   public final Config<AllOnGroundEnum> config6;
   public final Config<Double> config7;
   public final Config<LowestDistanceHighestDistanceEnum3> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> z;
   public final Config<Boolean> y;
   public final Config<Integer> x;
   public final Config<Integer> w;
   public final Config<Integer> v;
   public final Config<ScreenHotbarEnum> u;
   public final Config<Boolean> t;
   public final Config<Double> s;
   public final Config<Boolean> r;
   public final Config<Integer> q;
   public final Config<Boolean> p;
   public final Config<Boolean> o;
   public final Config<Boolean> n;
   public final Config<Boolean> m;
   private int l;

   public AutoWeb() {
      super("AutoWeb", "Automatically traps nearby entities in webs", COMBATMISCEnum.COMBAT);
      ArrayList var36 = new ArrayList();
      this.list = var36;
      Vec3d[] var38 = new Vec3d[4];
      Vec3d var109 = method1163(0.3, 0.3);
      var38[0] = var109;
      Vec3d var112 = method1163(0.3, -0.3);
      var38[1] = var112;
      Vec3d var115 = method1163(-0.3, 0.3);
      var38[2] = var115;
      Vec3d var118 = method1163(-0.3, -0.3);
      var38[3] = var118;
      this.array = var38;
      AllOnGroundEnum var226 = AllOnGroundEnum.All;
      AllOnGroundEnum[] var303 = AllOnGroundEnum.values();
      EnumConfig var81 = new EnumConfig<>("Target", "Target selector", var226, var303);
      Config var40 = this.register(var81);
      this.config6 = var40;
      Double var231 = 0.0;
      Double var307 = 5.0;
      Double var339 = 8.0;
      NumberConfig var82 = new NumberConfig<>("TargetRange", "The maximum range the entity can be to attack it", var231, var307, var339);
      Config var42 = this.register(var82);
      this.config7 = var42;
      LowestDistanceHighestDistanceEnum3 var234 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var309 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var83 = new EnumConfig<>("Sort", "How to filter targets within range", var234, var309);
      Config var44 = this.register(var83);
      this.config8 = var44;
      Boolean var238 = true;
      BooleanConfig var84 = new BooleanConfig("Feet", "Trap the enemy's feet", var238);
      Config var46 = this.register(var84);
      this.config9 = var46;
      Boolean var242 = true;
      BooleanConfig var85 = new BooleanConfig("Face", "Trap the enemy's face", var242);
      Config var48 = this.register(var85);
      this.config10 = var48;
      Boolean var246 = true;
      BooleanConfig var86 = new BooleanConfig("Head", "Trap the enemy's head", var246);
      Config var50 = this.register(var86);
      this.config11 = var50;
      Boolean var250 = true;
      BooleanConfig var87 = new BooleanConfig("HeadGroundOnly", "Only players on the ground", var250);
      Config var52 = this.register(var87);
      this.z = var52;
      Boolean var254 = false;
      BooleanConfig var88 = new BooleanConfig("Down", "Place webs beneath the enemy", var254);
      Config var54 = this.register(var88);
      this.y = var54;
      Integer var258 = 0;
      Integer var317 = 2;
      Integer var341 = 20;
      NumberConfig var89 = new NumberConfig<>("Delay", "Delay, in ticks, between placements", var258, var317, var341);
      Config var56 = this.register(var89);
      this.x = var56;
      Integer var262 = 1;
      Integer var320 = 1;
      Integer var343 = 8;
      NumberConfig var90 = new NumberConfig<>("BPT", "in places, number of blocks", var262, var320, var343);
      Config var58 = this.register(var90);
      this.w = var58;
      Integer var266 = 1;
      Integer var323 = 1;
      Integer var345 = 8;
      NumberConfig var91 = new NumberConfig<>("MaxPlacements", "Maximum placement of webs", var266, var323, var345);
      Config var60 = this.register(var91);
      this.v = var60;
      ScreenHotbarEnum var269 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var325 = ScreenHotbarEnum.values();
      EnumConfig var92 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var269, var325);
      Config var62 = this.register(var92);
      this.u = var62;
      Boolean var273 = true;
      BooleanConfig var93 = new BooleanConfig("Rotate", "Automatically faces towards the obsidian being placed", var273);
      Config var64 = this.register(var93);
      this.t = var64;
      Double var278 = 0.0;
      Double var330 = 4.5;
      Double var348 = 6.0;
      NumberConfig var94 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var278, var330, var348);
      Config var66 = this.register(var94);
      this.s = var66;
      Boolean var282 = false;
      BooleanConfig var95 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var282);
      Config var68 = this.register(var95);
      this.r = var68;
      Integer var286 = 0;
      Integer var334 = 0;
      Integer var350 = 10;
      NumberConfig var96 = new NumberConfig<>(
         "ExtrapolationTicks", "Accounts for motion when calculating enemy positions, not fully accurate.", var286, var334, var350
      );
      Config var70 = this.register(var96);
      this.q = var70;
      Boolean var290 = false;
      BooleanConfig var97 = new BooleanConfig("GroundOnly", "Works only when you are standing on blocks", var290);
      Config var72 = this.register(var97);
      this.p = var72;
      Boolean var294 = false;
      BooleanConfig var98 = new BooleanConfig("PauseOnFlying", "Pauses the current process while you are flying", var294);
      Config var74 = this.register(var98);
      this.o = var74;
      Boolean var298 = false;
      BooleanConfig var99 = new BooleanConfig("PauseInFluid", "Pauses the current process while you are swimming", var298);
      Config var76 = this.register(var99);
      this.n = var76;
      Boolean var302 = true;
      BooleanConfig var100 = new BooleanConfig("DisableOnDeath", "Toggles off when you die", var302);
      Config var78 = this.register(var100);
      this.m = var78;
      autoWebModule = this;
   }

   public static AutoWeb getAutoWebModule1162() {
      return autoWebModule;
   }

   @Override
   public void execute54() {
      this.l = 0;
   }

   @Override
   public void onDisable() {
      this.list.clear();
      SET.clear();
      SET1.clear();
      SET2.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            SET.clear();
            SET1.clear();
            SET2.clear();
            this.list.clear();
            if (this.l > 0) {
               int var225 = this.l - 1;
               this.l = var225;
            } else {
               label233: {
                  label242: {
                     Blink var365;
                     label231: {
                        label243: {
                           label229: {
                              label244: {
                                 label227: {
                                    label255: {
                                       int var230 = this.x.getValue();
                                       this.l = var230;
                                       if (this.p.getValue() && !MINECRAFTCLIENT.player.isOnGround()) {
                                          BlockPos var14 = MINECRAFTCLIENT.player.getBlockPos();
                                          ClientWorld var49 = MINECRAFTCLIENT.world;
                                          BlockPos var231 = var14;
                                          if (!(var49.getBlockState(var231).getBlock() instanceof LadderBlock)) {
                                             return;
                                          }

                                          AutoWeb var387 = this;
                                          Config var388 = var387.o;
                                          Object var389 = var388.getValue();
                                          Boolean var390 = (Boolean)var389;
                                          boolean var391 = var390;
                                          if (!var391) {
                                             break label255;
                                          }
                                       } else {
                                          AutoWeb var53 = this;
                                          Config var54 = var53.o;
                                          Object var55 = var54.getValue();
                                          Boolean var56 = (Boolean)var55;
                                          boolean var57 = var56;
                                          if (!var57) {
                                             break label255;
                                          }
                                       }

                                       if (MINECRAFTCLIENT.player.isFallFlying()) {
                                          return;
                                       }

                                       AutoWeb var61 = this;
                                       Config var62 = var61.n;
                                       Object var63 = var62.getValue();
                                       Boolean var64 = (Boolean)var63;
                                       boolean var65 = var64;
                                       if (!var65) {
                                          break label244;
                                       }
                                       break label227;
                                    }

                                    AutoWeb var392 = this;
                                    Config var393 = var392.n;
                                    Object var394 = var393.getValue();
                                    Boolean var395 = (Boolean)var394;
                                    boolean var396 = var395;
                                    if (!var396) {
                                       break label244;
                                    }
                                 }

                                 if (MINECRAFTCLIENT.player.isInFluid()) {
                                    return;
                                 }

                                 AutoWeb var69 = this;
                                 Config var70 = var69.config1;
                                 Object var71 = var70.getValue();
                                 Boolean var72 = (Boolean)var71;
                                 boolean var73 = var72;
                                 if (var73) {
                                    break label243;
                                 }
                                 break label229;
                              }

                              AutoWeb var397 = this;
                              Config var398 = var397.config1;
                              Object var399 = var398.getValue();
                              Boolean var400 = (Boolean)var399;
                              boolean var401 = var400;
                              if (var401) {
                                 break label243;
                              }
                           }

                           if (MINECRAFTCLIENT.player.isUsingItem()) {
                              return;
                           }

                           Blink var77 = Blink.getBlinkModule1255();
                           var365 = var77;
                           Blink var78 = var365;
                           if (var78 == null) {
                              break label242;
                           }
                           break label231;
                        }

                        Blink var402 = Blink.getBlinkModule1255();
                        var365 = var402;
                        Blink var403 = var365;
                        if (var403 == null) {
                           break label242;
                        }
                     }

                     if (var365.isFlag84()) {
                        return;
                     }

                     AutoWeb var81 = this;
                     List var82 = var81.list;
                     AutoWeb var232 = this;
                     Predicate<Entity> var233 = var232::method576;
                     AutoWeb var285 = this;
                     Config var286 = var285.config8;
                     Object var287 = var286.getValue();
                     Comparator var288 = (Comparator)var287;
                     byte var4 = 1;
                     ErrorInHashHelper.method1861(var82, var233, var288, var4);
                     AutoWeb var83 = this;
                     List var84 = var83.list;
                     boolean var85 = var84.isEmpty();
                     if (var85) {
                        return;
                     }
                     break label233;
                  }

                  AutoWeb var404 = this;
                  List var405 = var404.list;
                  AutoWeb var417 = this;
                  Predicate<Entity> var418 = var417::method576;
                  AutoWeb var421 = this;
                  Config var422 = var421.config8;
                  Object var423 = var422.getValue();
                  Comparator var424 = (Comparator)var423;
                  byte var386 = 1;
                  ErrorInHashHelper.method1861(var405, var418, var424, var386);
                  AutoWeb var406 = this;
                  List var407 = var406.list;
                  boolean var408 = var407.isEmpty();
                  if (var408) {
                     return;
                  }
               }

               Entity var15 = this.list.getFirst();
               int var16 = 0;
               Vec3d[] var17 = this.array;
               int var18 = var17.length;
               int var19 = 0;

               while (true) {
                  int var96 = var19;
                  int var234 = var18;
                  if (var96 >= var234) {
                     label188: {
                        label262: {
                           if (!SET2.isEmpty()) {
                              boolean var366 = true;
                              Iterator var369 = SET2.iterator();

                              label250: {
                                 while (true) {
                                    if (var369.hasNext()) {
                                       BlockPos var375 = (BlockPos)var369.next();
                                       ClientWorld var108 = MINECRAFTCLIENT.world;
                                       BlockPos var235 = var375;
                                       BlockState var110 = var108.getBlockState(var235);
                                       Block var236 = Blocks.COBWEB;
                                       if (!var110.isOf(var236)) {
                                          continue;
                                       }

                                       var366 = false;
                                       boolean var409 = var366;
                                       if (!var409) {
                                          break label250;
                                       }
                                       break;
                                    }

                                    boolean var113 = var366;
                                    if (!var113) {
                                       break label250;
                                    }
                                    break;
                                 }

                                 for (BlockPos var376 : SET2) {
                                    BlockPos var289 = var376;
                                    Item var296 = Items.COBWEB;
                                    boolean var320 = this.r.getValue();
                                    ScreenHotbarEnum var344 = this.u.getValue();
                                    Helper126 var121 = new Helper126(var289, var296, var320, var344);
                                    Helper126 var122 = var121;
                                    double var241 = this.s.getValue();
                                    boolean var301 = this.t.getValue();
                                    if (var122.method2071(var241, var301, false, 3.0)) {
                                       var16++;
                                       break;
                                    }
                                 }
                              }

                              Set var124 = SET1;
                              boolean var125 = var124.isEmpty();
                              if (var125) {
                                 break label262;
                              }
                           } else {
                              Set var410 = SET1;
                              boolean var411 = var410.isEmpty();
                              if (var411) {
                                 break label262;
                              }
                           }

                           boolean var367 = true;
                           Iterator var371 = SET1.iterator();

                           while (true) {
                              if (var371.hasNext()) {
                                 BlockPos var377 = (BlockPos)var371.next();
                                 ClientWorld var135 = MINECRAFTCLIENT.world;
                                 BlockPos var243 = var377;
                                 BlockState var137 = var135.getBlockState(var243);
                                 Block var244 = Blocks.COBWEB;
                                 if (!var137.isOf(var244)) {
                                    continue;
                                 }

                                 var367 = false;
                                 boolean var412 = var367;
                                 if (!var412) {
                                    break label262;
                                 }
                                 break;
                              }

                              boolean var140 = var367;
                              if (!var140) {
                                 break label262;
                              }
                              break;
                           }

                           Iterator var372 = SET1.iterator();

                           Helper126 var149;
                           double var249;
                           boolean var307;
                           do {
                              if (!var372.hasNext()) {
                                 Set var151 = SET;
                                 boolean var152 = var151.isEmpty();
                                 if (var152) {
                                    return;
                                 }
                                 break label188;
                              }

                              BlockPos var378 = (BlockPos)var372.next();
                              BlockPos var290 = var378;
                              Item var302 = Items.COBWEB;
                              boolean var326 = this.r.getValue();
                              ScreenHotbarEnum var350 = this.u.getValue();
                              Helper126 var148 = new Helper126(var290, var302, var326, var350);
                              var149 = var148;
                              var249 = this.s.getValue();
                              var307 = this.t.getValue();
                           } while (!var149.method2071(var249, var307, false, 3.0));

                           var16++;
                        }

                        Set var413 = SET;
                        boolean var414 = var413.isEmpty();
                        if (var414) {
                           return;
                        }
                     }

                     byte var368 = 0;

                     for (BlockPos var380 : SET) {
                        ClientWorld var174 = MINECRAFTCLIENT.world;
                        BlockPos var267 = var380;
                        BlockState var175 = var174.getBlockState(var267);
                        Block var268 = Blocks.COBWEB;
                        if (var175.isOf(var268)) {
                           var368 += 1;
                        }
                     }

                     byte var158 = var368;
                     int var255 = this.v.getValue();
                     if (var158 >= var255) {
                        return;
                     }

                     for (BlockPos var379 : SET) {
                        BlockPos var291 = var379;
                        Item var308 = Items.COBWEB;
                        boolean var332 = this.r.getValue();
                        ScreenHotbarEnum var356 = this.u.getValue();
                        Helper126 var166 = new Helper126(var291, var308, var332, var356);
                        Helper126 var167 = var166;
                        double var260 = this.s.getValue();
                        boolean var313 = this.t.getValue();
                        if (var167.method2071(var260, var313, false, 3.0)) {
                           int var169 = ++var16;
                           int var266 = this.w.getValue();
                           if (var169 >= var266) {
                              return;
                           }
                        }
                     }

                     return;
                  }

                  Vec3d[] var177 = var17;
                  int var269 = var19;
                  Vec3d var385 = var177[var269];
                  Vec3d var180 = var15.getPos();
                  Vec3d var270 = var385;
                  Vec3d var21 = var180.add(var270);
                  Entity var182 = var15;
                  int var275 = this.q.getValue();
                  Vec3d var22 = Helper140.method2147(var182, var275);
                  Vec3d var184 = var21;
                  Vec3d var276 = var22;
                  Vec3d var23 = var184.add(var276);
                  double var293 = var23.x;
                  double var335 = var23.y;
                  double var361 = var23.z;
                  Mutable var186 = new Mutable(var293, var335, var361);
                  Mutable var24 = var186;
                  if (this.y.getValue()) {
                     Entity var192 = var15;
                     Vec3d var316 = var15.getPos().add(-0.3, 0.0, -0.3);
                     Vec3d var341 = var15.getPos().add(0.3, -0.5, 0.3);
                     Box var277 = new Box(var316, var341);
                     if (!Helper138.method922(var192, var277)) {
                        Set var194 = SET1;
                        BlockPos var279 = var24.down();
                        boolean var195 = var194.add(var279);
                     }
                  }

                  if (this.config9.getValue()) {
                     Set var201 = SET;
                     Mutable var280 = var24;
                     boolean var202 = var201.add(var280);
                  }

                  if (this.config10.getValue()) {
                     Set var208 = SET;
                     BlockPos var282 = var24.up();
                     boolean var209 = var208.add(var282);
                  }

                  if (this.config11.getValue()) {
                     if (this.z.getValue()) {
                        if (var15.isOnGround()) {
                           Set var222 = SET2;
                           Mutable var283 = var24;
                           byte var295 = 2;
                           BlockPos var284 = var283.up(var295);
                           boolean var223 = var222.add(var284);
                        }
                     } else {
                        Set var415 = SET2;
                        Mutable var419 = var24;
                        byte var425 = 2;
                        BlockPos var420 = var419.up(var425);
                        boolean var416 = var415.add(var420);
                     }
                  }

                  var19++;
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && var1.getPacket417() instanceof DeathMessageS2CPacket var4) {
         ClientWorld var16 = MINECRAFTCLIENT.world;
         int var24 = var4.playerId();
         Entity var17 = var16.getEntityById(var24);
         ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
         if (var17 == var26 && this.m.getValue()) {
            this.execute53();
         }
      }
   }

   boolean method576(Entity var1) {
      if (!(var1 instanceof PlayerEntity var5)) {
         return false;
      } else {
         ClientPlayerEntity var45 = MINECRAFTCLIENT.player;
         if (!var1.equals(var45)) {
            Entity var47 = MINECRAFTCLIENT.cameraEntity;
            if (var1.equals(var47)) {
               return false;
            }

            if (!var5.isDead()) {
               if (!var1.isAlive()) {
                  return false;
               }

               label53: {
                  label67: {
                     Object var19 = this.config6.getValue();
                     AllOnGroundEnum var48 = AllOnGroundEnum.OnGround;
                     if (var19 == var48) {
                        if (!var1.isOnGround()) {
                           return false;
                        }

                        AutoWeb var23 = this;
                        Config var24 = var23.config6;
                        Object var25 = var24.getValue();
                        AllOnGroundEnum var49 = AllOnGroundEnum.InAir;
                        if (var25 != var49) {
                           break label67;
                        }
                     } else {
                        AutoWeb var59 = this;
                        Config var60 = var59.config6;
                        Object var61 = var60.getValue();
                        AllOnGroundEnum var67 = AllOnGroundEnum.InAir;
                        if (var61 != var67) {
                           break label67;
                        }
                     }

                     if (var1.isOnGround()) {
                        return false;
                     }

                     MinecraftClient var29 = MINECRAFTCLIENT;
                     ClientPlayerEntity var30 = var29.player;
                     Entity var50 = var1;
                     float var31 = var30.distanceTo(var50);
                     double var32 = var31;
                     AutoWeb var4 = this;
                     Config var53 = var4.config7;
                     Object var54 = var53.getValue();
                     Double var55 = (Double)var54;
                     double var56 = var55;
                     double var73;
                     int var34 = (var73 = var32 - var56) == 0.0 ? 0 : (var73 < 0.0 ? -1 : 1);
                     if (var34 > 0) {
                        return false;
                     }
                     break label53;
                  }

                  MinecraftClient var62 = MINECRAFTCLIENT;
                  ClientPlayerEntity var63 = var62.player;
                  Entity var68 = var1;
                  float var64 = var63.distanceTo(var68);
                  double var65 = var64;
                  AutoWeb var58 = this;
                  Config var69 = var58.config7;
                  Object var70 = var69.getValue();
                  Double var71 = (Double)var70;
                  double var72 = var71;
                  double var74;
                  int var66 = (var74 = var65 - var72) == 0.0 ? 0 : (var74 < 0.0 ? -1 : 1);
                  if (var66 > 0) {
                     return false;
                  }
               }

               if (var5.isCreative()) {
                  return false;
               }

               MsgManager var39 = Managers.msgManager;
               Text var52 = var5.getName();
               boolean var41;
               if (!var39.method567(var52)) {
                  var41 = true;
               } else {
                  var41 = false;
               }

               return var41;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private static Vec3d method1163(double var0, double var2) {
      return new Vec3d(var0, 0.3, var2);
   }

   public boolean isFlag764() {
      boolean var7;
      if (!SET.isEmpty() || !SET1.isEmpty()) {
         var7 = true;
      } else if (!SET2.isEmpty()) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   static {
      HashSet var0 = new HashSet();
      SET = var0;
      HashSet var1 = new HashSet();
      SET1 = var1;
      HashSet var2 = new HashSet();
      SET2 = var2;
   }
}
