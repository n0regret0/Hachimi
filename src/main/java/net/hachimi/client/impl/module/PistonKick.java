package net.hachimi.client.impl.module;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper100;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FacingBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;

public class PistonKick extends BlockPlacer {
   private static PistonKick pistonKickModule;
   private final Vec3d[] array;
   public final Config<Integer> config2;
   public final Config<Boolean> config6;
   public final Config<Float> config7;
   public final Config<Boolean> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Double> config11;
   public final Config<Double> config12;
   public final Config<ScreenHotbarEnum> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> z;
   public final Config<Boolean> y;
   public final Config<Boolean> x;
   public final Config<Boolean> w;
   private final Helper100 v;

   public PistonKick() {
      super("PistonKick", "Use pistons to push enemies out of their comfort zone", COMBATMISCEnum.COMBAT);
      Vec3d[] var30 = new Vec3d[4];
      Vec3d var84 = method1163(0.3, 0.3);
      var30[0] = var84;
      Vec3d var87 = method1163(0.3, -0.3);
      var30[1] = var87;
      Vec3d var90 = method1163(-0.3, 0.3);
      var30[2] = var90;
      Vec3d var93 = method1163(-0.3, -0.3);
      var30[3] = var93;
      this.array = var30;
      Integer var172 = 0;
      Integer var227 = 2;
      Integer var253 = 20;
      NumberConfig var62 = new NumberConfig<>("Delay", "Delay between place", var172, var227, var253);
      Config var32 = this.register(var62);
      this.config2 = var32;
      Boolean var176 = false;
      BooleanConfig var63 = new BooleanConfig("1.12", "Use 1.12 placement", var176);
      Config var34 = this.register(var63);
      this.config6 = var34;
      Float var180 = 0.0F;
      Float var231 = 6.0F;
      Float var255 = 12.0F;
      NumberConfig var64 = new NumberConfig<>("TargetRange", "Range of target", var180, var231, var255);
      Config var36 = this.register(var64);
      this.config7 = var36;
      Boolean var184 = true;
      BooleanConfig var65 = new BooleanConfig("InAirTarget", "Regard people in the air as targets", var184);
      Config var38 = this.register(var65);
      this.config8 = var38;
      Boolean var188 = true;
      BooleanConfig var66 = new BooleanConfig("Rotate", "Rotate before placing and breaking", var188);
      Config var40 = this.register(var66);
      this.config9 = var40;
      Boolean var192 = false;
      BooleanConfig var67 = new BooleanConfig("BreakCrystal", "Break crystal before place", var192);
      Config var42 = this.register(var67);
      this.config10 = var42;
      Double var197 = 0.0;
      Double var238 = 4.5;
      Double var258 = 8.0;
      NumberConfig var68 = new NumberConfig<>("PlaceRange", "Interact block reach", var197, var238, var258);
      Config var44 = this.register(var68);
      this.config11 = var44;
      Double var202 = 0.0;
      Double var242 = 3.0;
      Double var261 = 8.0;
      NumberConfig var69 = new NumberConfig<>("BreakRange", "Break crystal reach", var202, var242, var261);
      Config var46 = this.register(var69);
      this.config12 = var46;
      ScreenHotbarEnum var205 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var244 = ScreenHotbarEnum.values();
      EnumConfig var70 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var205, var244);
      Config var48 = this.register(var70);
      this.config13 = var48;
      Boolean var209 = false;
      BooleanConfig var71 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var209);
      Config var50 = this.register(var71);
      this.config14 = var50;
      Boolean var213 = true;
      BooleanConfig var72 = new BooleanConfig("OutOfBlock", "Push the enemy out of the burrow", var213);
      Config var52 = this.register(var72);
      this.z = var52;
      Boolean var217 = true;
      Config<Boolean> var249 = this.z;
      Object var262 = Objects.requireNonNull(var249);
      BooleanConfig var73 = new BooleanConfig("Consecutive", "Allow multiple pushes", var217, var249::getValue);
      Config var54 = this.register(var73);
      this.y = var54;
      Boolean var221 = false;
      BooleanConfig var74 = new BooleanConfig("Merge", "Push enemies from multiple squares into one square", var221);
      Config var56 = this.register(var74);
      this.x = var56;
      Boolean var225 = false;
      BooleanConfig var75 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var225);
      Config var58 = this.register(var75);
      this.w = var58;
      Helper100 var59 = new Helper100();
      this.v = var59;
      pistonKickModule = this;
   }

   public static PistonKick getPistonKickModule1208() {
      return pistonKickModule;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Blink var15 = Blink.getBlinkModule1255();
            boolean var56;
            if (var15 != null) {
               if (var15.isFlag84()) {
                  var56 = true;
               } else {
                  var56 = false;
               }
            } else {
               var56 = false;
            }

            boolean var16 = var56;
            Helper100 var58 = this.v;
            Number var353 = this.config2.getValue();
            if (var58.method1912(var353) && !var16) {
               Iterator var17;
               if (!this.config1.getValue()) {
                  if (this.isFlag415()) {
                     return;
                  }

                  MinecraftClient var68 = MINECRAFTCLIENT;
                  ClientWorld var69 = var68.world;
                  List var70 = var69.getPlayers();
                  Iterator var71 = var70.iterator();
                  var17 = var71;
               } else {
                  MinecraftClient var699 = MINECRAFTCLIENT;
                  ClientWorld var700 = var699.world;
                  List var701 = var700.getPlayers();
                  Iterator var702 = var701.iterator();
                  var17 = var702;
               }

               while (true) {
                  AbstractClientPlayerEntity var18;
                  while (true) {
                     while (true) {
                        if (!var17.hasNext()) {
                           return;
                        }

                        var18 = (AbstractClientPlayerEntity)var17.next();
                        if (!var18.getAbilities().creativeMode) {
                           AbstractClientPlayerEntity var80 = var18;
                           ClientPlayerEntity var355 = MINECRAFTCLIENT.player;
                           if (var80 != var355) {
                              if (this.w.getValue()) {
                                 if (!Helper149.method917(var18)) {
                                    AbstractClientPlayerEntity var703 = var18;
                                    boolean var704 = var703.isAlive();
                                    if (var704) {
                                       break;
                                    }
                                 }
                              } else {
                                 AbstractClientPlayerEntity var88 = var18;
                                 boolean var89 = var88.isAlive();
                                 if (var89) {
                                    break;
                                 }
                              }
                           }
                        }
                     }

                     MsgManager var90 = Managers.msgManager;
                     String var358 = var18.getName().getString();
                     if (!var90.method56(var358)) {
                        AbstractClientPlayerEntity var92 = var18;
                        ClientPlayerEntity var360 = MINECRAFTCLIENT.player;
                        double var93 = var92.squaredDistanceTo(var360);
                        float var425 = this.config7.getValue();
                        float var533 = this.config7.getValue();
                        double var427 = var425 * var533;
                        if (!(var93 > var427)) {
                           boolean var20;
                           label323: {
                              label282: {
                                 label324: {
                                    if (!this.config8.getValue()) {
                                       if (!var18.isOnGround()) {
                                          continue;
                                       }

                                       AbstractClientPlayerEntity var103 = var18;
                                       Box var104 = var103.getBoundingBox();
                                       double var361 = 0.07;
                                       Box var105 = var104.contract(var361);
                                       Box var19 = var105;
                                       AbstractClientPlayerEntity var106 = var18;
                                       Box var363 = var19;
                                       boolean var107 = Helper138.method922(var106, var363);
                                       var20 = var107;
                                       boolean var108 = var20;
                                       if (!var108) {
                                          break label324;
                                       }
                                    } else {
                                       AbstractClientPlayerEntity var705 = var18;
                                       Box var706 = var705.getBoundingBox();
                                       double var717 = 0.07;
                                       Box var707 = var706.contract(var717);
                                       Box var698 = var707;
                                       AbstractClientPlayerEntity var708 = var18;
                                       Box var718 = var698;
                                       boolean var709 = Helper138.method922(var708, var718);
                                       var20 = var709;
                                       boolean var710 = var20;
                                       if (!var710) {
                                          break label324;
                                       }
                                    }

                                    if (this.z.getValue()) {
                                       Vec3d[] var21 = this.array;
                                       int var22 = var21.length;
                                       int var23 = 0;

                                       while (true) {
                                          int var119 = var23;
                                          int var364 = var22;
                                          if (var119 >= var364) {
                                             break;
                                          }

                                          Vec3d[] var120 = var21;
                                          int var365 = var23;
                                          Vec3d var24 = var120[var365];
                                          Vec3d var123 = var18.getPos();
                                          Vec3d var366 = var24;
                                          Vec3d var25 = var123.add(var366);
                                          double var430 = var25.x;
                                          double var564 = var25.y;
                                          double var604 = var25.z;
                                          Mutable var125 = new Mutable(var430, var564, var604);
                                          Mutable var26 = var125;
                                          Direction[] var27 = Helper137.ARRAY1;
                                          int var28 = var27.length;
                                          int var29 = 0;

                                          while (true) {
                                             int var130 = var29;
                                             int var367 = var28;
                                             if (var130 >= var367) {
                                                var23++;
                                                break;
                                             }

                                             Direction[] var131 = var27;
                                             int var368 = var29;
                                             Direction var30 = var131[var368];
                                             Axis var134 = var30.getAxis();
                                             Axis var369 = Axis.X;
                                             double var349;
                                             if (var134 != var369) {
                                                var349 = var18.getX();
                                             } else {
                                                double var167 = var26.getX() + 0.5;
                                                double var454 = var30.getOffsetX() * 0.8;
                                                var349 = var167 + var454;
                                             }

                                             double var31 = var349;
                                             Axis var137 = var30.getAxis();
                                             Axis var370 = Axis.Z;
                                             double var161;
                                             if (var137 != var370) {
                                                var161 = var18.getZ();
                                             } else {
                                                double var159 = var26.getZ() + 0.5;
                                                double var446 = var30.getOffsetZ() * 0.8;
                                                var161 = var159 + var446;
                                             }

                                             double var33 = var161;
                                             Box var139;
                                             double var434 = var31 - 0.3;
                                             double var569 = var18.getY();
                                             double var608 = var33 - 0.3;
                                             double var627 = var31 + 0.3;
                                             double var638 = var18.getY();
                                             double var650;
                                             if (!var18.isCrawling()) {
                                                var650 = 1.8;
                                             } else {
                                                var650 = 0.6;
                                             }

                                             double var640 = var638 + var650;
                                             double var654 = var33 + 0.3;
                                             var139 = new Box(var434, var569, var608, var627, var640, var654);
                                             Box var35 = var139;
                                             ClientPlayerEntity var141 = MINECRAFTCLIENT.player;
                                             Box var371 = var35;
                                             if (!Helper138.method922(var141, var371)) {
                                                Direction var36 = var30.getOpposite();
                                                Mutable var372 = var26;
                                                Direction var436 = var36;
                                                BlockPos var373 = var372.offset(var436);
                                                Direction var437 = var30;
                                                boolean var538 = this.config10.getValue();
                                                if (this.method1209(var373, var437, var538)) {
                                                   this.v.execute1919();
                                                   return;
                                                }

                                                if (!var18.isCrawling()) {
                                                   Mutable var374 = var26;
                                                   Direction var438 = var36;
                                                   BlockPos var376 = var374.offset(var438).up();
                                                   Direction var439 = var30;
                                                   boolean var543 = this.config10.getValue();
                                                   if (this.method1209(var376, var439, var543)) {
                                                      this.v.execute1919();
                                                      return;
                                                   }
                                                }

                                                var29++;
                                             } else {
                                                var29++;
                                             }
                                          }
                                       }
                                    }

                                    boolean var169 = var20;
                                    if (!var169) {
                                       break label323;
                                    }
                                    break label282;
                                 }

                                 boolean var711 = var20;
                                 if (!var711) {
                                    break label323;
                                 }
                              }

                              if (this.z.getValue() && this.y.getValue()) {
                                 Vec3d[] var666 = this.array;
                                 int var668 = var666.length;
                                 byte var670 = 0;

                                 while (true) {
                                    byte var185 = var670;
                                    int var377 = var668;
                                    if (var185 >= var377) {
                                       break;
                                    }

                                    Vec3d[] var186 = var666;
                                    byte var378 = var670;
                                    Vec3d var672 = var186[var378];
                                    Vec3d var189 = var18.getPos();
                                    Vec3d var379 = var672;
                                    Vec3d var674 = var189.add(var379);
                                    double var457 = var674.x;
                                    double var576 = var674.y;
                                    double var611 = var674.z;
                                    Mutable var191 = new Mutable(var457, var576, var611);
                                    Mutable var676 = var191;
                                    Direction[] var678 = Helper137.ARRAY1;
                                    int var680 = var678.length;
                                    byte var682 = 0;

                                    while (true) {
                                       byte var196 = var682;
                                       int var380 = var680;
                                       if (var196 >= var380) {
                                          var670 += 1;
                                          break;
                                       }

                                       Direction[] var197 = var678;
                                       byte var381 = var682;
                                       Direction var684 = var197[var381];
                                       Axis var200 = var684.getAxis();
                                       Axis var382 = Axis.X;
                                       double var277;
                                       if (var200 != var382) {
                                          var277 = var18.getX();
                                       } else {
                                          double var275 = var676.getX() + 0.5;
                                          double var502 = var684.getOffsetX() * 0.8;
                                          var277 = var275 + var502;
                                       }

                                       double var686 = var277;
                                       Axis var203 = var684.getAxis();
                                       Axis var383 = Axis.Z;
                                       double var347;
                                       if (var203 != var383) {
                                          var347 = var18.getZ();
                                       } else {
                                          double var269 = var676.getZ() + 0.5;
                                          double var494 = var684.getOffsetZ() * 0.8;
                                          var347 = var269 + var494;
                                       }

                                       double var690 = var347;
                                       double var459 = var686;
                                       double var580 = var676.getY();
                                       double var613 = var690;
                                       Mutable var205 = new Mutable(var459, var580, var613);
                                       Mutable var694 = var205;
                                       Mutable var461 = var694;
                                       Box var206 = new Box(var461);
                                       Box var207 = var206;
                                       Box var386 = var18.getBoundingBox().contract(0.07);
                                       if (var207.intersects(var386)) {
                                          ClientWorld var210 = MINECRAFTCLIENT.world;
                                          Mutable var387 = var694;
                                          PistonBehavior var212 = var210.getBlockState(var387).getPistonBehavior();
                                          PistonBehavior var388 = PistonBehavior.DESTROY;
                                          boolean var343;
                                          if (var212 != var388) {
                                             ClientWorld var214 = MINECRAFTCLIENT.world;
                                             Mutable var389 = var694;
                                             if (var214.isAir(var389)) {
                                                var343 = true;
                                             } else {
                                                var343 = false;
                                             }
                                          } else {
                                             var343 = true;
                                          }

                                          boolean var37 = var343;
                                          ClientWorld var217 = MINECRAFTCLIENT.world;
                                          BlockPos var391 = var694.up();
                                          PistonBehavior var219 = var217.getBlockState(var391).getPistonBehavior();
                                          PistonBehavior var392 = PistonBehavior.DESTROY;
                                          boolean var344;
                                          if (var219 != var392) {
                                             ClientWorld var221 = MINECRAFTCLIENT.world;
                                             BlockPos var394 = var694.up();
                                             if (var221.isAir(var394)) {
                                                var344 = true;
                                             } else {
                                                var344 = false;
                                             }
                                          } else {
                                             var344 = true;
                                          }

                                          label246: {
                                             boolean var38 = var344;
                                             Direction[] var39;
                                             int var40;
                                             int var41;
                                             if (!var37) {
                                                if (!var38) {
                                                   break label246;
                                                }

                                                Direction[] var225 = Helper137.ARRAY1;
                                                var39 = var225;
                                                Direction[] var226 = var39;
                                                int var227 = var226.length;
                                                var40 = var227;
                                                byte var228 = 0;
                                                var41 = var228;
                                             } else {
                                                Direction[] var712 = Helper137.ARRAY1;
                                                var39 = var712;
                                                Direction[] var713 = var39;
                                                int var714 = var713.length;
                                                var40 = var714;
                                                byte var715 = 0;
                                                var41 = var715;
                                             }

                                             while (true) {
                                                int var229 = var41;
                                                int var395 = var40;
                                                if (var229 >= var395) {
                                                   break;
                                                }

                                                Direction[] var230 = var39;
                                                int var396 = var41;
                                                Direction var42 = var230[var396];
                                                Direction var232 = var42;
                                                Direction var398 = var684.getOpposite();
                                                if (var232 != var398) {
                                                   Axis var234 = var42.getAxis();
                                                   Axis var399 = Axis.X;
                                                   double var345;
                                                   if (var234 != var399) {
                                                      var345 = var686;
                                                   } else {
                                                      double var239 = var694.getX() + 0.5;
                                                      double var470 = var42.getOffsetX() * 0.8;
                                                      var345 = var239 + var470;
                                                   }

                                                   double var43 = var345;
                                                   Axis var242 = var42.getAxis();
                                                   Axis var400 = Axis.Z;
                                                   double var341;
                                                   if (var242 != var400) {
                                                      var341 = var690;
                                                   } else {
                                                      double var247 = var694.getZ() + 0.5;
                                                      double var478 = var42.getOffsetZ() * 0.8;
                                                      var341 = var247 + var478;
                                                   }

                                                   double var45 = var341;
                                                   Box var249;
                                                   double var482 = var43 - 0.3;
                                                   double var589 = var18.getY();
                                                   double var617 = var45 - 0.3;
                                                   double var633 = var43 + 0.3;
                                                   double var645 = var18.getY();
                                                   double var658;
                                                   if (!var18.isCrawling()) {
                                                      var658 = 1.8;
                                                   } else {
                                                      var658 = 0.6;
                                                   }

                                                   double var647 = var645 + var658;
                                                   double var662 = var45 + 0.3;
                                                   var249 = new Box(var482, var589, var617, var633, var647, var662);
                                                   Box var47 = var249;
                                                   ClientPlayerEntity var251 = MINECRAFTCLIENT.player;
                                                   Box var401 = var47;
                                                   if (!Helper138.method922(var251, var401)) {
                                                      Direction var48 = var684.getOpposite();
                                                      Mutable var402 = var676;
                                                      Direction var484 = var48;
                                                      BlockPos var403 = var402.offset(var484);
                                                      Direction var485 = var684;
                                                      boolean var548 = this.config10.getValue();
                                                      if (this.method1209(var403, var485, var548)) {
                                                         this.v.execute1919();
                                                         return;
                                                      }

                                                      if (!var18.isCrawling()) {
                                                         Mutable var404 = var676;
                                                         Direction var486 = var48;
                                                         BlockPos var406 = var404.offset(var486).up();
                                                         Direction var487 = var684;
                                                         boolean var553 = this.config10.getValue();
                                                         if (this.method1209(var406, var487, var553)) {
                                                            this.v.execute1919();
                                                            return;
                                                         }
                                                      }
                                                      break;
                                                   }

                                                   var41++;
                                                } else {
                                                   var41++;
                                                }
                                             }
                                          }

                                          var682 += 1;
                                       } else {
                                          var682 += 1;
                                       }
                                    }
                                 }
                              }

                              boolean var279 = var20;
                              if (var279) {
                                 break;
                              }
                              continue;
                           }

                           boolean var716 = var20;
                           if (var716) {
                              break;
                           }
                        }
                     }
                  }

                  if (this.x.getValue()) {
                     Vec3d[] var667 = this.array;
                     int var669 = var667.length;
                     byte var671 = 0;

                     while (true) {
                        byte var290 = var671;
                        int var407 = var669;
                        if (var290 >= var407) {
                           break;
                        }

                        Vec3d[] var291 = var667;
                        byte var408 = var671;
                        Vec3d var673 = var291[var408];
                        Vec3d var294 = var18.getPos();
                        Vec3d var409 = var673;
                        Vec3d var675 = var294.add(var409);
                        double var505 = var675.x;
                        double var596 = var675.y;
                        double var620 = var675.z;
                        Mutable var296 = new Mutable(var505, var596, var620);
                        Mutable var677 = var296;
                        Direction[] var679 = Helper137.ARRAY1;
                        int var681 = var679.length;
                        byte var683 = 0;

                        while (true) {
                           byte var301 = var683;
                           int var410 = var681;
                           if (var301 >= var410) {
                              var671 += 1;
                              break;
                           }

                           Direction[] var302 = var679;
                           byte var411 = var683;
                           Direction var685 = var302[var411];
                           Axis var305 = var685.getAxis();
                           Axis var412 = Axis.X;
                           double var337;
                           if (var305 != var412) {
                              var337 = var18.getX();
                           } else {
                              double var335 = var677.getX() + 0.5;
                              double var528 = var685.getOffsetX() * 0.8;
                              var337 = var335 + var528;
                           }

                           double var688 = var337;
                           Axis var308 = var685.getAxis();
                           Axis var413 = Axis.Z;
                           double var339;
                           if (var308 != var413) {
                              var339 = var18.getZ();
                           } else {
                              double var329 = var677.getZ() + 0.5;
                              double var520 = var685.getOffsetZ() * 0.8;
                              var339 = var329 + var520;
                           }

                           double var692 = var339;
                           double var598 = var688;
                           double var623 = var18.getY();
                           double var635 = var692;
                           Mutable var507 = new Mutable(var598, var623, var635);
                           Box var310 = new Box(var507);
                           Box var311 = var310;
                           Box var416 = var18.getBoundingBox().contract(0.07);
                           if (var311.intersects(var416)) {
                              Direction var697 = var685.getOpposite();
                              Mutable var417 = var677;
                              Direction var510 = var697;
                              BlockPos var418 = var417.offset(var510);
                              Direction var511 = var685;
                              boolean var558 = this.config10.getValue();
                              if (this.method1209(var418, var511, var558)) {
                                 this.v.execute1919();
                                 return;
                              }

                              if (var18.isCrawling()) {
                                 var683 += 1;
                                 continue;
                              }

                              Mutable var419 = var677;
                              Direction var512 = var697;
                              BlockPos var421 = var419.offset(var512).up();
                              Direction var513 = var685;
                              boolean var563 = this.config10.getValue();
                              if (this.method1209(var421, var513, var563)) {
                                 this.v.execute1919();
                                 return;
                              }
                           }

                           var683 += 1;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method1209(BlockPos var1, Direction var2, boolean var3) {
      BlockPos var10 = var1.offset(var2);
      ClientWorld var24 = MINECRAFTCLIENT.world;
      BlockPos var250 = var10;
      PistonBehavior var26 = var24.getBlockState(var250).getPistonBehavior();
      PistonBehavior var251 = PistonBehavior.DESTROY;
      Direction[] var11;
      int var12;
      int var13;
      if (var26 != var251) {
         ClientWorld var28 = MINECRAFTCLIENT.world;
         BlockPos var252 = var10;
         if (!var28.isAir(var252)) {
            return false;
         }

         Direction[] var31 = Helper137.ARRAY;
         var11 = var31;
         Direction[] var32 = var11;
         int var33 = var32.length;
         var12 = var33;
         byte var34 = 0;
         var13 = var34;
      } else {
         Direction[] var499 = Helper137.ARRAY;
         var11 = var499;
         Direction[] var500 = var11;
         int var501 = var500.length;
         var12 = var501;
         byte var502 = 0;
         var13 = var502;
      }

      while (true) {
         int var35 = var13;
         int var253 = var12;
         if (var35 >= var253) {
            BlockState var482 = MINECRAFTCLIENT.world.getBlockState(var1);
            if (var482.getBlock() instanceof PistonBlock) {
               BlockState var233 = var482;
               DirectionProperty var366 = FacingBlock.FACING;
               if (var233.get(var366) == var2) {
                  Direction[] var485 = Helper137.ARRAY;
                  int var487 = var485.length;
                  byte var489 = 0;

                  while (true) {
                     byte var239 = var489;
                     int var368 = var487;
                     if (var239 >= var368) {
                        return false;
                     }

                     Direction[] var240 = var485;
                     byte var369 = var489;
                     Direction var491 = var240[var369];
                     if (var491 != var2) {
                        Direction var413 = var491;
                        BlockPos var383 = var1.offset(var413);
                        Item var414 = Items.REDSTONE_BLOCK;
                        boolean var441 = this.config14.getValue();
                        ScreenHotbarEnum var475 = this.config13.getValue();
                        Helper126 var243 = new Helper126(var383, var414, var441, var475);
                        double var375 = this.config11.getValue();
                        boolean var419 = this.config9.getValue();
                        double var480 = this.config12.getValue();
                        if (var243.method2071(var375, var419, var3, var480)) {
                           return true;
                        }

                        var489 += 1;
                     } else {
                        var489 += 1;
                     }
                  }
               }

               return false;
            }

            boolean var232;
            Helper126 var484;
            label250: {
               label249: {
                  label300: {
                     if (this.config6.getValue()) {
                        ClientPlayerEntity var294 = MINECRAFTCLIENT.player;
                        Direction var483 = Helper137.method2137(var1, var294);
                        Direction var121 = var483;
                        Direction var295 = Direction.UP;
                        if (var121 == var295) {
                           return false;
                        }

                        Direction var122 = var483;
                        Direction var296 = Direction.DOWN;
                        if (var122 == var296) {
                           return false;
                        }

                        BlockPos var378 = var1;
                        Predicate<ItemStack> var386 = PistonKick::method499;
                        PistonKick var425 = this;
                        Config var426 = var425.config14;
                        Object var427 = var426.getValue();
                        Boolean var428 = (Boolean)var427;
                        boolean var429 = var428;
                        PistonKick var452 = this;
                        Config var453 = var452.config13;
                        Object var454 = var453.getValue();
                        ScreenHotbarEnum var455 = (ScreenHotbarEnum)var454;
                        Helper126 var124 = new Helper126(var378, var386, var429, var455);
                        var484 = var124;
                        Helper126 var125 = var484;
                        PistonKick var297 = this;
                        Config var298 = var297.config11;
                        Object var299 = var298.getValue();
                        Double var300 = (Double)var299;
                        double var301 = var300;
                        boolean var387 = var3;
                        boolean var126 = var125.method2067(var301, var387);
                        Helper126 var127 = var484;
                        boolean var128 = var127.flag4;
                        if (!var128) {
                           break label300;
                        }
                     } else {
                        BlockPos var539 = var1;
                        Predicate<ItemStack> var541 = PistonKick::method499;
                        PistonKick var547 = this;
                        Config var548 = var547.config14;
                        Object var549 = var548.getValue();
                        Boolean var550 = (Boolean)var549;
                        boolean var551 = var550;
                        PistonKick var555 = this;
                        Config var556 = var555.config13;
                        Object var557 = var556.getValue();
                        ScreenHotbarEnum var558 = (ScreenHotbarEnum)var557;
                        Helper126 var516 = new Helper126(var539, var541, var551, var558);
                        var484 = var516;
                        Helper126 var517 = var484;
                        PistonKick var533 = this;
                        Config var534 = var533.config11;
                        Object var535 = var534.getValue();
                        Double var536 = (Double)var535;
                        double var537 = var536;
                        boolean var542 = var3;
                        boolean var518 = var517.method2067(var537, var542);
                        Helper126 var519 = var484;
                        boolean var520 = var519.flag4;
                        if (!var520) {
                           break label300;
                        }
                     }

                     if (!var484.flag5) {
                        var232 = false;
                        break label250;
                     }

                     if (!var3) {
                        if (var484.flag6) {
                           Helper126 var134 = var484;
                           Helper112 var135 = var134.helper112;
                           boolean var136 = var135.isFlag84();
                           if (var136) {
                              break label249;
                           }
                        }
                     } else {
                        Helper126 var521 = var484;
                        Helper112 var522 = var521.helper112;
                        boolean var523 = var522.isFlag84();
                        if (var523) {
                           break label249;
                        }
                     }
                  }

                  var232 = false;
                  break label250;
               }

               var232 = true;
            }

            if (!var232) {
               return false;
            }

            boolean var248;
            if (var484.direction == null) {
               if (var484.direction3 != null) {
                  var248 = true;
               } else {
                  var248 = false;
               }
            } else {
               var248 = true;
            }

            boolean var488 = var248;
            Direction[] var490 = Helper137.ARRAY;
            int var493 = var490.length;
            byte var494 = 0;

            while (true) {
               byte var146 = var494;
               int var303 = var493;
               if (var146 >= var303) {
                  return false;
               }

               Direction[] var147 = var490;
               byte var304 = var494;
               Direction var495 = var147[var304];
               if (var495 != var2) {
                  Direction var306 = var495;
                  BlockPos var19 = var1.offset(var306);
                  BlockPos var379 = var19;
                  Item var388 = Items.REDSTONE_BLOCK;
                  boolean var434 = this.config14.getValue();
                  ScreenHotbarEnum var459 = this.config13.getValue();
                  Helper126 var152 = new Helper126(var379, var388, var434, var459);
                  Helper126 var20 = var152;
                  Helper126 var153 = var20;
                  double var311 = this.config11.getValue();
                  boolean var247;
                  if (var153.method2067(var311, var3)) {
                     if (!var488) {
                        Direction var365 = var495;
                        if (Helper144.method1485(var1, var365)) {
                           var247 = true;
                        } else {
                           var247 = false;
                        }
                     } else {
                        var247 = true;
                     }
                  } else {
                     label224: {
                        label223:
                        if (var20.flag4 && var20.flag5) {
                           if (!var3) {
                              if (!var20.flag6) {
                                 break label223;
                              }

                              Helper126 var162 = var20;
                              Helper112 var163 = var162.helper112;
                              boolean var164 = var163.isFlag84();
                              if (!var164) {
                                 break label223;
                              }
                           } else {
                              Helper126 var524 = var20;
                              Helper112 var525 = var524.helper112;
                              boolean var526 = var525.isFlag84();
                              if (!var526) {
                                 break label223;
                              }
                           }

                           BlockPos var166 = var20.blockPos;
                           Direction var314 = var495.getOpposite();
                           if (Helper144.method1485(var166, var314) && var488) {
                              var247 = true;
                              break label224;
                           }
                        }

                        var247 = false;
                     }
                  }

                  if (var247) {
                     if (!var488) {
                        Helper126 var171 = var20;
                        double var319 = this.config11.getValue();
                        boolean var394 = this.config9.getValue();
                        double var464 = this.config12.getValue();
                        boolean var172 = var171.method2071(var319, var394, var3, var464);
                        Helper126 var173 = var484;
                        double var325 = this.config11.getValue();
                        if (!var173.method2067(var325, var3)) {
                           return true;
                        }

                        if (this.config9.getValue()) {
                           if (var484.direction3 != null) {
                              Direction var339 = var484.direction3;
                              BlockPos var201 = var1.offset(var339);
                              Direction var342 = var484.direction3.getOpposite();
                              Helper110.method1961(var201, var342);
                           } else if (var484.direction != null) {
                              Direction var328 = var484.direction;
                              Helper110.method1961(var1, var328);
                           }
                        }

                        this.setValue1204(var2);
                        Helper126 var186 = var484;
                        double var400 = this.config12.getValue();
                        var186.method2073(false, var3, var400);
                        if (this.config9.getValue()) {
                           if (var484.direction3 != null) {
                              Direction var334 = var484.direction3;
                              BlockPos var199 = var1.offset(var334);
                              Direction var337 = var484.direction3.getOpposite();
                              Helper110.method1961(var199, var337);
                           } else if (var484.direction != null) {
                              Direction var332 = var484.direction;
                              Helper110.method1961(var1, var332);
                           }
                        }
                     } else {
                        if (this.config9.getValue()) {
                           if (var484.direction3 != null) {
                              Direction var361 = var484.direction3;
                              BlockPos var226 = var1.offset(var361);
                              Direction var364 = var484.direction3.getOpposite();
                              Helper110.method1961(var226, var364);
                           } else {
                              Direction var344 = var484.direction;
                              Helper110.method1961(var1, var344);
                           }
                        }

                        this.setValue1204(var2);
                        Helper126 var212 = var484;
                        double var406 = this.config12.getValue();
                        var212.method2073(false, var3, var406);
                        if (this.config9.getValue()) {
                           if (var484.direction3 != null) {
                              Direction var356 = var484.direction3;
                              BlockPos var224 = var1.offset(var356);
                              Direction var359 = var484.direction3.getOpposite();
                              Helper110.method1961(var224, var359);
                           } else {
                              Direction var348 = var484.direction;
                              Helper110.method1961(var1, var348);
                           }
                        }

                        Helper126 var221 = var20;
                        double var353 = this.config11.getValue();
                        boolean var412 = this.config9.getValue();
                        double var470 = this.config12.getValue();
                        boolean var222 = var221.method2071(var353, var412, var3, var470);
                     }

                     return true;
                  }

                  var494 += 1;
               } else {
                  var494 += 1;
               }
            }
         }

         Direction[] var36 = var11;
         int var254 = var13;
         Direction var14 = var36[var254];
         label283:
         if (var14 != var2) {
            ClientWorld var40 = MINECRAFTCLIENT.world;
            Direction var6 = var14;
            BlockPos var257 = var1.offset(var6);
            Block var15 = var40.getBlockState(var257).getBlock();
            Block var43 = var15;
            Block var258 = Blocks.REDSTONE_BLOCK;
            if (var43 != var258) {
               Block var44 = var15;
               Block var259 = Blocks.REDSTONE_TORCH;
               if (var44 != var259) {
                  break label283;
               }

               MinecraftClient var45 = MINECRAFTCLIENT;
               ClientWorld var46 = var45.world;
               BlockPos var260 = var1;
               BlockState var47 = var46.getBlockState(var260);
               Block var48 = var47.getBlock();
               boolean var49 = var48 instanceof PistonBlock;
               if (var49) {
                  return false;
               }
            } else {
               MinecraftClient var503 = MINECRAFTCLIENT;
               ClientWorld var504 = var503.world;
               BlockPos var527 = var1;
               BlockState var505 = var504.getBlockState(var527);
               Block var506 = var505.getBlock();
               boolean var507 = var506 instanceof PistonBlock;
               if (var507) {
                  return false;
               }
            }

            boolean var249;
            Helper126 var492;
            label277: {
               label276: {
                  label275: {
                     label274: {
                        if (this.config6.getValue()) {
                           ClientPlayerEntity var262 = MINECRAFTCLIENT.player;
                           Direction var16 = Helper137.method2137(var1, var262);
                           Direction var58 = var16;
                           Direction var263 = Direction.UP;
                           if (var58 == var263) {
                              return false;
                           }

                           Direction var59 = var16;
                           Direction var264 = Direction.DOWN;
                           if (var59 == var264) {
                              return false;
                           }

                           BlockPos var377 = var1;
                           Predicate<ItemStack> var7 = PistonKick::method499;
                           PistonKick var8 = this;
                           Config var420 = var8.config14;
                           Object var421 = var420.getValue();
                           Boolean var422 = (Boolean)var421;
                           boolean var423 = var422;
                           PistonKick var9 = this;
                           Config var443 = var9.config13;
                           Object var444 = var443.getValue();
                           ScreenHotbarEnum var445 = (ScreenHotbarEnum)var444;
                           Helper126 var60 = new Helper126(var377, var7, var423, var445);
                           var492 = var60;
                           Helper126 var61 = var492;
                           PistonKick var265 = this;
                           Config var266 = var265.config11;
                           Object var267 = var266.getValue();
                           Double var268 = (Double)var267;
                           double var269 = var268;
                           boolean var384 = var3;
                           boolean var62 = var61.method2067(var269, var384);
                           Helper126 var63 = var492;
                           boolean var64 = var63.flag4;
                           if (!var64) {
                              break label274;
                           }
                        } else {
                           BlockPos var538 = var1;
                           Predicate<ItemStack> var496 = PistonKick::method499;
                           PistonKick var497 = this;
                           Config var543 = var497.config14;
                           Object var544 = var543.getValue();
                           Boolean var545 = (Boolean)var544;
                           boolean var546 = var545;
                           PistonKick var498 = this;
                           Config var552 = var498.config13;
                           Object var553 = var552.getValue();
                           ScreenHotbarEnum var554 = (ScreenHotbarEnum)var553;
                           Helper126 var508 = new Helper126(var538, var496, var546, var554);
                           var492 = var508;
                           Helper126 var509 = var492;
                           PistonKick var528 = this;
                           Config var529 = var528.config11;
                           Object var530 = var529.getValue();
                           Double var531 = (Double)var530;
                           double var532 = var531;
                           boolean var540 = var3;
                           boolean var510 = var509.method2067(var532, var540);
                           Helper126 var511 = var492;
                           boolean var512 = var511.flag4;
                           if (!var512) {
                              break label274;
                           }
                        }

                        if (var492.flag5) {
                           if (var3) {
                              Helper126 var513 = var492;
                              Helper112 var514 = var513.helper112;
                              boolean var515 = var514.isFlag84();
                              if (var515) {
                                 break label276;
                              }
                              break label275;
                           }

                           if (var492.flag6) {
                              Helper126 var70 = var492;
                              Helper112 var71 = var70.helper112;
                              boolean var72 = var71.isFlag84();
                              if (var72) {
                                 break label276;
                              }
                              break label275;
                           }
                        }
                     }

                     var249 = false;
                     break label277;
                  }

                  var249 = false;
                  break label277;
               }

               var249 = true;
            }

            if (!var249) {
               return false;
            }

            boolean var105;
            if (var492.direction == null) {
               if (var492.direction3 != null) {
                  var105 = true;
               } else {
                  var105 = false;
               }
            } else {
               var105 = true;
            }

            if (var105) {
               if (this.config9.getValue()) {
                  if (var492.direction3 != null) {
                     Direction var272 = var492.direction3;
                     BlockPos var87 = var1.offset(var272);
                     Direction var275 = var492.direction3.getOpposite();
                     Helper110.method1961(var87, var275);
                  } else {
                     Direction var291 = var492.direction;
                     Helper110.method1961(var1, var291);
                  }
               }

               this.setValue1204(var2);
               Helper126 var89 = var492;
               double var281 = this.config11.getValue();
               double var450 = this.config12.getValue();
               boolean var90 = var89.method2071(var281, false, var3, var450);
               if (this.config9.getValue()) {
                  if (var492.direction3 != null) {
                     Direction var284 = var492.direction3;
                     BlockPos var99 = var1.offset(var284);
                     Direction var287 = var492.direction3.getOpposite();
                     Helper110.method1961(var99, var287);
                  } else if (var492.direction != null) {
                     Direction var289 = var492.direction;
                     Helper110.method1961(var1, var289);
                  }
               }

               return true;
            }

            var13++;
            continue;
         }

         var13++;
      }
   }

   private void setValue1204(Direction var1) {
      Direction var4 = var1.getOpposite();
      Direction var6 = var4;
      Direction var3 = Direction.EAST;
      if (var6 == var3) {
         Helper110.method755(-90.0F, 5.0F);
      } else {
         Direction var8 = var4;
         Direction var15 = Direction.WEST;
         if (var8 == var15) {
            Helper110.method755(90.0F, 5.0F);
         } else {
            Direction var9 = var4;
            Direction var16 = Direction.NORTH;
            if (var9 == var16) {
               Helper110.method755(180.0F, 5.0F);
            } else {
               Direction var11 = var4;
               Direction var18 = Direction.SOUTH;
               if (var11 == var18) {
                  Helper110.method755(0.0F, 5.0F);
               }
            }
         }
      }
   }

   static boolean method499(ItemStack var0) {
      Item var2 = var0.getItem();
      boolean var12;
      if (var2 instanceof BlockItem) {
         if (((BlockItem)var2).getBlock() instanceof PistonBlock) {
            var12 = true;
         } else {
            var12 = false;
         }
      } else {
         var12 = false;
      }

      return var12;
   }

   private static Vec3d method1163(double var0, double var2) {
      return new Vec3d(var0, 0.0, var2);
   }
}
