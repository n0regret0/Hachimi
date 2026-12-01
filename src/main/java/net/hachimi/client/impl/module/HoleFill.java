package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.PLAINSMARTEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.HoleTrackerManager;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.AbstractBlockAccessor;
import net.hachimi.client.util.Helper125;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper142;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class HoleFill extends BlockPlacer {
   private static HoleFill holeFillModule;
   public final Config<List<Block>> config2;
   public final Config<ScreenHotbarEnum> config6;
   public final Config<Boolean> config7;
   public final Config<PLAINSMARTEnum> config8;
   public final Config<Float> config9;
   public final Config<Float> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Integer> config15;
   public final Config<Float> z;
   public final Config<Boolean> y;
   public final Config<Boolean> x;
   public final Config<Integer> w;
   public final Config<Integer> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Float> s;
   public final Config<Boolean> r;
   public final Config<Boolean> q;
   public final Config<Boolean> p;
   public final Config<Boolean> o;
   public final Config<Boolean> n;
   public final Config<Color> m;
   public final Config<Color> l;
   public final Config<Boolean> k;
   public final Config<Float> j;
   private final Interface31 i;
   private final Map<BlockPos, Long> h;
   private int g;
   private double f;

   public HoleFill() {
      super("HoleFill", "Blocks safe holes nearby with obsidian.", COMBATMISCEnum.COMBAT, 150);
      Block[] var282 = new Block[2];
      Block var10 = Blocks.OBSIDIAN;
      var282[0] = var10;
      Block var467 = Blocks.ENDER_CHEST;
      var282[1] = var467;
      BlockListConfig var110 = new BlockListConfig("Blocks", "Blocks to use for filling holes", var282);
      Config var48 = this.register(var110);
      this.config2 = var48;
      ScreenHotbarEnum var285 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var388 = ScreenHotbarEnum.values();
      EnumConfig var111 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var285, var388);
      Config var50 = this.register(var111);
      this.config6 = var50;
      Boolean var289 = false;
      BooleanConfig var112 = new BooleanConfig("Sequential", "Immediately refills when block updates occur", var289);
      Config var52 = this.register(var112);
      this.config7 = var52;
      PLAINSMARTEnum var292 = PLAINSMARTEnum.PLAIN;
      PLAINSMARTEnum[] var391 = PLAINSMARTEnum.values();
      EnumConfig var113 = new EnumConfig<>("Mode", "PLAIN = fill all holes in range. SMART = only holes near a target.", var292, var391);
      Config var54 = this.register(var113);
      this.config8 = var54;
      Float var296 = 1.0F;
      Float var394 = 4.0F;
      Float var448 = 6.5F;
      NumberConfig var114 = new NumberConfig<>("Range", "Block placement reach", var296, var394, var448);
      Config var56 = this.register(var114);
      this.config9 = var56;
      Float var300 = 1.0F;
      Float var397 = 3.0F;
      Float var450 = 6.0F;
      NumberConfig var115 = new NumberConfig<>("VerticalRange", "Max vertical offset from player eye to consider holes", var300, var397, var450);
      Config var58 = this.register(var115);
      this.config10 = var58;
      Boolean var304 = false;
      BooleanConfig var116 = new BooleanConfig("Doubles", "Fill double (2x1) holes as well as single holes", var304);
      Config var60 = this.register(var116);
      this.config11 = var60;
      Boolean var308 = false;
      BooleanConfig var117 = new BooleanConfig("OnlySafe", "Only fill when player is currently in a safe hole", var308);
      Config var62 = this.register(var117);
      this.config12 = var62;
      Boolean var312 = true;
      BooleanConfig var118 = new BooleanConfig("Self", "Allow filling own hole when non-collidable blocks are selected", var312, this::isFlag764);
      Config var64 = this.register(var118);
      this.config13 = var64;
      Boolean var316 = true;
      BooleanConfig var119 = new BooleanConfig("Extrapolation", "Predict target position forward", var316);
      Config var66 = this.register(var119);
      this.config14 = var66;
      Integer var320 = 0;
      Integer var406 = 4;
      Integer var452 = 8;
      NumberConfig var120 = new NumberConfig<>("Ticks", "Extrapolation ticks (0 = Auto)", var320, var406, var452, () -> this.config14.getValue());
      Config var68 = this.register(var120);
      this.config15 = var68;
      Float var324 = 0.5F;
      Float var409 = 1.5F;
      Float var454 = 4.0F;
      NumberConfig var121 = new NumberConfig<>("SmartRange", "Max horizontal distance from target for SMART mode", var324, var409, var454, () -> {
         Object var4 = this.config8.getValue();
         PLAINSMARTEnum var2 = PLAINSMARTEnum.SMART;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var70 = this.register(var121);
      this.z = var70;
      Boolean var328 = false;
      BooleanConfig var122 = new BooleanConfig("SelfSafety", "Skip holes too close when player is outside a hole", var328, () -> {
         Object var4 = this.config8.getValue();
         PLAINSMARTEnum var2 = PLAINSMARTEnum.SMART;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var72 = this.register(var122);
      this.y = var72;
      Boolean var332 = false;
      BooleanConfig var123 = new BooleanConfig("IgnoreNakeds", "Skip targets with no armor when in SMART mode", var332, () -> {
         Object var4 = this.config8.getValue();
         PLAINSMARTEnum var2 = PLAINSMARTEnum.SMART;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var74 = this.register(var123);
      this.x = var74;
      Integer var336 = 0;
      Integer var418 = 50;
      Integer var456 = 250;
      NumberConfig var124 = new NumberConfig<>("Delay", "Delay in ms between placement cycles", var336, var418, var456);
      Config var76 = this.register(var124);
      this.w = var76;
      Integer var340 = 1;
      Integer var421 = 8;
      Integer var458 = 9;
      NumberConfig var125 = new NumberConfig<>("BPT", "Blocks per placement cycle", var340, var421, var458);
      Config var78 = this.register(var125);
      this.v = var78;
      Boolean var344 = false;
      BooleanConfig var126 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var344);
      Config var80 = this.register(var126);
      this.u = var80;
      Boolean var348 = true;
      BooleanConfig var127 = new BooleanConfig("BreakCrystal", "Break crystals when placing blocks", var348);
      Config var82 = this.register(var127);
      this.t = var82;
      Float var352 = 0.0F;
      Float var426 = 3.0F;
      Float var460 = 6.0F;
      NumberConfig var128 = new NumberConfig<>("BreakRange", "The distance of your entity reach", var352, var426, var460);
      Config var84 = this.register(var128);
      this.s = var84;
      Boolean var356 = false;
      BooleanConfig var129 = new BooleanConfig("Rotate", "Rotates to block before placing", var356);
      Config var86 = this.register(var129);
      this.r = var86;
      Boolean var360 = false;
      BooleanConfig var130 = new BooleanConfig("AutoDisable", "Auto-disable conditions", var360);
      Config var88 = this.register(var130);
      this.q = var88;
      Boolean var364 = false;
      BooleanConfig var131 = new BooleanConfig("Jump", "Disables when jumping", var364, () -> this.q.getValue());
      Config var90 = this.register(var131);
      this.p = var90;
      Boolean var368 = false;
      BooleanConfig var132 = new BooleanConfig("RubberBand", "Disables on setback/rubberband", var368, () -> this.q.getValue());
      Config var92 = this.register(var132);
      this.o = var92;
      Boolean var372 = false;
      BooleanConfig var133 = new BooleanConfig("Render", "Renders placed hole fill boxes", var372);
      Config var94 = this.register(var133);
      this.n = var94;
      Color var375 = new Color(189, 153, 255, 40);
      ColorConfig var134 = new ColorConfig("Fill", "Box fill color", var375, true, false, () -> this.n.getValue());
      Config var96 = this.register(var134);
      this.m = var96;
      Color var378 = new Color(189, 153, 255, 140);
      ColorConfig var135 = new ColorConfig("Outline", "Box outline color", var378, true, false, () -> this.n.getValue());
      Config var98 = this.register(var135);
      this.l = var98;
      Boolean var382 = true;
      BooleanConfig var136 = new BooleanConfig("Fade", "Fades rendered boxes over time", var382, () -> this.n.getValue());
      Config var100 = this.register(var136);
      this.k = var100;
      Float var386 = 0.1F;
      Float var445 = 1.0F;
      Float var466 = 2.0F;
      NumberConfig var137 = new NumberConfig<>("FadeTime", "Fade duration in seconds", var386, var445, var466, () -> {
         boolean var12;
         if (this.n.getValue()) {
            if (this.k.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var102 = this.register(var137);
      this.j = var102;
      Helper98 var103 = new Helper98();
      this.i = var103;
      ConcurrentHashMap var104 = new ConcurrentHashMap();
      this.h = var104;
      this.g = 0;
      this.f = 0.0;
      holeFillModule = this;
   }

   public static HoleFill getHoleFillModule1183() {
      return holeFillModule;
   }

   @Override
   public String getModuleData() {
      return String.valueOf(this.g);
   }

   @Override
   public void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         double var9 = MINECRAFTCLIENT.player.getY();
         this.f = var9;
      }

      this.g = 0;
      this.h.clear();
   }

   @Override
   public void onDisable() {
      this.g = 0;
      this.h.clear();
   }

   private boolean isFlag764() {
      Iterator var2 = this.config2.getValue().iterator();

      while (var2.hasNext()) {
         if (!((AbstractBlockAccessor)(Object)((Block)var2.next())).isCollidable()) {
            return true;
         }
      }

      return false;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label34: {
               if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var7) {
                  double var46 = var7.getY();
                  this.f = var46;
                  double var51 = var7.getX();
                  double var55 = var7.getY();
                  double var57 = var7.getZ();
                  Vec3d var19 = new Vec3d(var51, var55, var57);
                  Vec3d var59 = var19;
                  Vec3d var22 = MINECRAFTCLIENT.player.getPos();
                  Vec3d var48 = var59;
                  if (!(var22.squaredDistanceTo(var48) >= 1.0)) {
                     HoleFill var60 = this;
                     Config var61 = var60.config7;
                     Object var62 = var61.getValue();
                     Boolean var63 = (Boolean)var62;
                     boolean var64 = var63;
                     if (!var64) {
                        return;
                     }
                     break label34;
                  }

                  if (this.q.getValue() && this.o.getValue()) {
                     this.execute53();
                     return;
                  }
               }

               HoleFill var37 = this;
               Config var38 = var37.config7;
               Object var39 = var38.getValue();
               Boolean var40 = (Boolean)var39;
               boolean var41 = var40;
               if (!var41) {
                  return;
               }
            }

            if (var1.getPacket417() instanceof BlockUpdateS2CPacket) {
               MINECRAFTCLIENT.execute(this::execute60);
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (MINECRAFTCLIENT.player.isOnGround()) {
               double var46 = MINECRAFTCLIENT.player.getY();
               this.f = var46;
            }

            label35: {
               if (this.q.getValue()) {
                  if (!this.p.getValue()) {
                     HoleFill var59 = this;
                     var59.execute60();
                     return;
                  }

                  double var28 = MINECRAFTCLIENT.player.getY();
                  double var48 = this.f;
                  double var7 = var28 - var48;
                  double var34 = MINECRAFTCLIENT.player.getY();
                  double var53 = this.f + 0.1;
                  if (var34 > var53) {
                     if (var7 >= 0.4) {
                        HoleFill var43 = this;
                        var43.execute53();
                        return;
                     }

                     MinecraftClient var40 = MINECRAFTCLIENT;
                     ClientPlayerEntity var41 = var40.player;
                     boolean var42 = var41.isSleeping();
                     if (var42) {
                        break label35;
                     }
                  } else {
                     MinecraftClient var55 = MINECRAFTCLIENT;
                     ClientPlayerEntity var56 = var55.player;
                     boolean var57 = var56.isSleeping();
                     if (var57) {
                        break label35;
                     }
                  }
               }

               HoleFill var44 = this;
               var44.execute60();
               return;
            }

            HoleFill var58 = this;
            var58.execute53();
         }
      }
   }

   private void execute60() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.config1.getValue()) {
               if (this.isFlag415()) {
                  return;
               }

               boolean var23 = Blink.isFlag415();
               if (var23) {
                  return;
               }
            } else {
               boolean var118 = Blink.isFlag415();
               if (var118) {
                  return;
               }
            }

            if (!MINECRAFTCLIENT.player.isSpectator() && MINECRAFTCLIENT.player.isAlive()) {
               if (!MINECRAFTCLIENT.player.isSleeping()) {
                  if (this.config12.getValue()) {
                     if (!Managers.holeTrackerManager.isFlag84()) {
                        return;
                     }

                     HoleFill var40 = this;
                     Interface31 var41 = var40.i;
                     HoleFill var2 = this;
                     Config var74 = var2.w;
                     Object var75 = var74.getValue();
                     Number var76 = (Number)var75;
                     boolean var42 = var41.method1912(var76);
                     if (!var42) {
                        return;
                     }
                  } else {
                     HoleFill var119 = this;
                     Interface31 var120 = var119.i;
                     HoleFill var117 = this;
                     Config var122 = var117.w;
                     Object var123 = var122.getValue();
                     Number var124 = (Number)var123;
                     boolean var121 = var120.method1912(var124);
                     if (!var121) {
                        return;
                     }
                  }

                  List<BlockPos> var7 = this.getList522();
                  if (!var7.isEmpty()) {
                     int var8 = 0;
                     int var9 = this.v.getValue();

                     for (BlockPos var11 : var7) {
                        int var60 = var8;
                        int var77 = var9;
                        if (var60 >= var77) {
                           return;
                        }

                        BlockPos var3 = var11;
                        List var92 = this.config2.getValue();
                        boolean var101 = this.u.getValue();
                        ScreenHotbarEnum var109 = this.config6.getValue();
                        Helper126 var61 = new Helper126(var3, var92, var101, var109);
                        Helper126 var62 = var61;
                        double var83 = this.config9.getValue().floatValue();
                        boolean var97 = this.r.getValue();
                        boolean var106 = this.t.getValue();
                        double var115 = this.s.getValue().floatValue();
                        if (var62.method2071(var83, var97, var106, var115)) {
                           var8++;
                           this.i.execute1919();
                           if (this.n.getValue()) {
                              Map var72 = this.h;
                              BlockPos var86 = var11.toImmutable();
                              Long var89 = System.currentTimeMillis();
                              Object var73 = var72.put(var86, var89);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public List<BlockPos> getList522() {
      ArrayList<BlockPos> var1 = new ArrayList<>();
      ArrayList<BlockPos> var2 = var1;
      BlockPos var3 = HoleTrackerManager.getBlockPos406();
      Iterator var4 = Managers.holeTrackerManager.getList522().iterator();

      while (true) {
         boolean var7;
         BlockPos var8;
         BlockPos var9;
         Direction[] var10;
         int var11;
         int var12;
         while (true) {
            if (!var4.hasNext()) {
               int var100 = var2.size();
               this.g = var100;
               Vec3d var104 = MINECRAFTCLIENT.player.getEyePos();
               ArrayList<BlockPos> var86 = var2;
               Comparator<BlockPos> var103 = Comparator.comparingDouble(var1x -> {
                  Vec3d var6 = var1x.toCenterPos();
                  return var104.distanceTo(var6);
               });
               var86.sort(var103);
               return var2;
            }

            Helper142 var5 = (Helper142)var4.next();
            if (!var5.isFlag2170()) {
               Object var31 = this.config8.getValue();
               PLAINSMARTEnum var88 = PLAINSMARTEnum.PLAIN;
               boolean var33;
               if (var31 == var88) {
                  Helper142 var89 = var5;
                  var33 = this.method1184(var89);
               } else {
                  Helper142 var98 = var5;
                  var33 = this.method1185(var98);
               }

               if (var33) {
                  if (this.config13.getValue()) {
                     if (this.isFlag764()) {
                        boolean var45 = true;
                        var7 = var45;
                        Helper142 var46 = var5;
                        BlockPos var47 = var46.getBlockPos2168();
                        var8 = var47;
                        BlockPos var48 = var8;
                        BlockPos var49 = var48.up();
                        var9 = var49;
                        Direction[] var50 = Direction.values();
                        var10 = var50;
                        Direction[] var51 = var10;
                        int var52 = var51.length;
                        var11 = var52;
                        byte var53 = 0;
                        var12 = var53;
                        break;
                     }

                     Helper142 var42 = var5;
                     BlockPos var43 = var42.getBlockPos2168();
                     BlockPos var90 = var3;
                     boolean var44 = var43.equals(var90);
                     if (var44) {
                        continue;
                     }
                  } else {
                     Helper142 var106 = var5;
                     BlockPos var107 = var106.getBlockPos2168();
                     BlockPos var119 = var3;
                     boolean var108 = var107.equals(var119);
                     if (var108) {
                        continue;
                     }
                  }

                  boolean var109 = true;
                  var7 = var109;
                  Helper142 var110 = var5;
                  BlockPos var111 = var110.getBlockPos2168();
                  var8 = var111;
                  BlockPos var112 = var8;
                  BlockPos var113 = var112.up();
                  var9 = var113;
                  Direction[] var114 = Direction.values();
                  var10 = var114;
                  Direction[] var115 = var10;
                  int var116 = var115.length;
                  var11 = var116;
                  byte var117 = 0;
                  var12 = var117;
                  break;
               }
            }
         }

         ArrayList var78;
         BlockPos var97;
         label76: {
            while (true) {
               int var54 = var12;
               int var91 = var11;
               if (var54 < var91) {
                  Direction[] var55 = var10;
                  int var92 = var12;
                  Direction var13 = var55[var92];
                  if (var13.getAxis().isVertical()) {
                     var12++;
                     continue;
                  }

                  BlockPos var60 = var9;
                  Direction var93 = var13;
                  BlockPos var14 = var60.offset(var93);
                  ClientWorld var63 = MINECRAFTCLIENT.world;
                  BlockPos var94 = var14;
                  BlockState var15 = var63.getBlockState(var94);
                  boolean var80;
                  if (!Helper125.method2066(var15.getBlock())) {
                     if (Helper125.method1532(var15.getBlock())) {
                        var80 = true;
                     } else {
                        var80 = false;
                     }
                  } else {
                     var80 = true;
                  }

                  boolean var16 = var80;
                  ClientWorld var72 = MINECRAFTCLIENT.world;
                  BlockPos var95 = var9;
                  if (var72.getBlockState(var95).isReplaceable()) {
                     if (var16) {
                        var12++;
                        continue;
                     }

                     boolean var77 = false;
                     var7 = var77;
                  } else {
                     boolean var118 = false;
                     var7 = var118;
                  }

                  var78 = var2;
                  boolean var96 = var7;
                  if (var96) {
                     break;
                  }
               } else {
                  var78 = var2;
                  boolean var120 = var7;
                  if (var120) {
                     break;
                  }
               }

               var97 = var8;
               break label76;
            }

            var97 = var9;
         }

         boolean var79 = var78.add(var97);
      }
   }

   protected boolean method1184(Helper142 var1) {
      Vec3d var8;
      Vec3d var9;
      label45: {
         label44: {
            label50: {
               SpeedMine var6 = SpeedMine.getSpeedMineModule1560();
               Box var7;
               if (var6 != null) {
                  if (var6.isFlag84()) {
                     SpeedMine var15 = var6;
                     BlockPos var64 = var1.getBlockPos2168();
                     if (var15.method708(var64)) {
                        return false;
                     }
                  }

                  Helper142 var17 = var1;
                  Box var18 = var17.getBox2169();
                  var7 = var18;
                  Box var19 = var7;
                  double var20 = var19.getLengthX();
                  double var4 = 1.0;
                  double var22 = var20 - var4;
                  double var24 = Math.abs(var22);
                  double var66 = 1.0E-4;
                  double var119;
                  int var26 = (var119 = var24 - var66) == 0.0 ? 0 : (var119 < 0.0 ? -1 : 1);
                  if (var26 > 0) {
                     break label50;
                  }
               } else {
                  Helper142 var90 = var1;
                  Box var91 = var90.getBox2169();
                  var7 = var91;
                  Box var92 = var7;
                  double var93 = var92.getLengthX();
                  double var89 = 1.0;
                  double var94 = var93 - var89;
                  double var95 = Math.abs(var94);
                  double var112 = 1.0E-4;
                  double var120;
                  int var96 = (var120 = var95 - var112) == 0.0 ? 0 : (var120 < 0.0 ? -1 : 1);
                  if (var96 > 0) {
                     break label50;
                  }
               }

               if (!(Math.abs(var7.getLengthZ() - 1.0) > 1.0E-4)) {
                  MinecraftClient var40 = MINECRAFTCLIENT;
                  ClientPlayerEntity var41 = var40.player;
                  Vec3d var42 = var41.getEyePos();
                  var8 = var42;
                  Helper142 var43 = var1;
                  BlockPos var44 = var43.getBlockPos2168();
                  Vec3d var45 = var44.toCenterPos();
                  var9 = var45;
                  Vec3d var46 = var8;
                  Vec3d var65 = var9;
                  double var47 = var46.distanceTo(var65);
                  HoleFill var72 = this;
                  Config var73 = var72.config9;
                  Object var74 = var73.getValue();
                  Float var75 = (Float)var74;
                  float var76 = var75;
                  double var77 = var76;
                  double var121;
                  int var49 = (var121 = var47 - var77) == 0.0 ? 0 : (var121 < 0.0 ? -1 : 1);
                  if (var49 > 0) {
                     return false;
                  }
                  break label45;
               }

               HoleFill var35 = this;
               Config var36 = var35.config11;
               Object var37 = var36.getValue();
               Boolean var38 = (Boolean)var37;
               boolean var39 = var38;
               if (!var39) {
                  return false;
               }
               break label44;
            }

            HoleFill var97 = this;
            Config var98 = var97.config11;
            Object var99 = var98.getValue();
            Boolean var100 = (Boolean)var99;
            boolean var101 = var100;
            if (!var101) {
               return false;
            }
         }

         MinecraftClient var102 = MINECRAFTCLIENT;
         ClientPlayerEntity var103 = var102.player;
         Vec3d var104 = var103.getEyePos();
         var8 = var104;
         Helper142 var105 = var1;
         BlockPos var106 = var105.getBlockPos2168();
         Vec3d var107 = var106.toCenterPos();
         var9 = var107;
         Vec3d var108 = var8;
         Vec3d var111 = var9;
         double var109 = var108.distanceTo(var111);
         HoleFill var113 = this;
         Config var114 = var113.config9;
         Object var115 = var114.getValue();
         Float var116 = (Float)var115;
         float var117 = var116;
         double var118 = var117;
         double var122;
         int var110 = (var122 = var109 - var118) == 0.0 ? 0 : (var122 < 0.0 ? -1 : 1);
         if (var110 > 0) {
            return false;
         }
      }

      double var52 = var8.y;
      double var80 = var9.y;
      double var58 = Math.abs(var52 - var80);
      double var87 = this.config10.getValue().floatValue();
      boolean var61;
      if (var58 <= var87) {
         var61 = true;
      } else {
         var61 = false;
      }

      return var61;
   }

   protected boolean method1185(Helper142 var1) {
      Iterator var9 = MINECRAFTCLIENT.world.getPlayers().iterator();

      while (true) {
         PlayerEntity var10;
         while (true) {
            if (!var9.hasNext()) {
               return false;
            }

            label55: {
               var10 = (PlayerEntity)var9.next();
               if (this.y.getValue()) {
                  if (!this.method1187(var1)) {
                     continue;
                  }

                  HoleFill var37 = this;
                  Config var38 = var37.x;
                  Object var39 = var38.getValue();
                  Boolean var40 = (Boolean)var39;
                  boolean var41 = var40;
                  if (var41) {
                     break label55;
                  }
               } else {
                  HoleFill var144 = this;
                  Config var145 = var144.x;
                  Object var146 = var145.getValue();
                  Boolean var147 = (Boolean)var146;
                  boolean var148 = var147;
                  if (var148) {
                     break label55;
                  }
               }

               PlayerEntity var44 = var10;
               boolean var45 = var44.isDead();
               if (!var45) {
                  break;
               }
               continue;
            }

            PlayerEntity var99 = var10;
            if (this.method566(var99)) {
               PlayerEntity var149 = var10;
               boolean var150 = var149.isDead();
               if (!var150) {
                  break;
               }
            }
         }

         if (var10.isAlive()) {
            PlayerEntity var48 = var10;
            ClientPlayerEntity var101 = MINECRAFTCLIENT.player;
            if (var48 != var101) {
               MsgManager var49 = Managers.msgManager;
               String var104 = var10.getName().getString();
               if (!var49.method56(var104)) {
                  BlockPos var11 = BlockPos.ofFloored(var10.getPos());
                  HoleTrackerManager var54 = Managers.holeTrackerManager;
                  BlockPos var105 = var11;
                  if (!var54.method438(var105) && this.method1184(var1)) {
                     if (!this.config14.getValue()) {
                        Box var143 = var10.getBoundingBox();
                        PlayerEntity var140 = var10;
                        Box var142 = var143;
                        if (!this.method1186(var1, var140, var142)) {
                           return true;
                        }
                     } else {
                        byte var63 = 2;
                        int var116;
                        if (this.config15.getValue() == 0) {
                           var116 = 4;
                        } else {
                           var116 = this.config15.getValue();
                        }

                        for (int var13 = Math.max(var63, var116); var13 > 1; var13 += -1) {
                           double var68 = var10.getX();
                           double var122 = var10.prevX;
                           double var70 = var68 - var122;
                           double var125 = var13;
                           double var14 = var70 * var125;
                           double var75 = var10.getY();
                           double var128 = var10.prevY;
                           double var77 = var75 - var128;
                           double var131 = var13;
                           double var16 = var77 * var131;
                           double var82 = var10.getZ();
                           double var134 = var10.prevZ;
                           double var84 = var82 - var134;
                           double var137 = var13;
                           double var18 = var84 * var137;
                           Box var89 = var10.getBoundingBox();
                           double var118 = var14;
                           double var5 = var16;
                           double var7 = var18;
                           Box var20 = var89.offset(var118, var5, var7);
                           PlayerEntity var139 = var10;
                           Box var141 = var20;
                           if (!this.method1186(var1, var139, var141)) {
                              return true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method1186(Helper142 var1, PlayerEntity var2, Box var3) {
      boolean var20 = true;
      double var36 = var2.getX();
      double var114 = var2.prevX;
      double var21 = var36 - var114;
      double var41 = var2.getZ();
      double var117 = var2.prevZ;
      double var23 = var41 - var117;
      double var45 = var21;
      double var119 = var21;
      double var47 = var45 * var119;
      double var121 = var23;
      double var10 = var23;
      double var123 = var121 * var10;
      if (var47 + var123 > 1.0E-4) {
         Vec3d var25 = var1.getBlockPos2168().toCenterPos();
         Vec3d var26 = var2.getPos();
         Vec3d var57 = var26;
         double var106 = var21 * 10000.0;
         double var177 = var23 * 10000.0;
         Vec3d var58 = var57.add(var106, 0.0, var177);
         Vec3d var108 = var25;
         double var59 = var58.squaredDistanceTo(var108);
         Vec3d var127 = var26;
         double var164 = -var21 * 10000.0;
         double var193 = -var23 * 10000.0;
         Vec3d var128 = var127.add(var164, 0.0, var193);
         Vec3d var166 = var25;
         double var129 = var128.squaredDistanceTo(var166);
         boolean var62;
         if (var59 < var129) {
            var62 = true;
         } else {
            var62 = false;
         }

         var20 = var62;
      }

      double var132 = var3.minX;
      double var168 = var3.maxX;
      double var136 = (var132 + var168) * 0.5;
      double var173 = var3.minY;
      double var183 = var3.minZ;
      double var195 = var3.maxZ;
      double var187 = (var183 + var195) * 0.5;
      Vec3d var63 = new Vec3d(var136, var173, var187);
      Vec3d var199 = var63;
      Vec3d var200 = var1.getBlockPos2168().toCenterPos();
      double var68 = var200.x;
      double var139 = var199.x;
      double var27 = var68 - var139;
      double var73 = var200.z;
      double var142 = var199.z;
      double var29 = var73 - var142;
      double var77 = var27;
      double var144 = var27;
      double var79 = var77 * var144;
      double var146 = var29;
      double var175 = var29;
      double var148 = var146 * var175;
      float var86 = (float)Math.sqrt(var79 + var148);
      float var113 = this.z.getValue();
      if (var86 <= var113) {
         int var32 = var1.getBlockPos2168().getY();
         double var92 = var199.y;
         double var151 = var32;
         if (var92 > var151) {
            double var96 = var3.minY;
            double var154 = var32;
            if (var96 - var154 <= 4.0) {
               if (var20) {
                  return false;
               }

               return true;
            }
         }
      }

      return true;
   }

   private boolean method1187(Helper142 var1) {
      BlockPos var6 = BlockPos.ofFloored(MINECRAFTCLIENT.player.getPos());
      HoleTrackerManager var12 = Managers.holeTrackerManager;
      BlockPos var3 = var6;
      if (!var12.method438(var3)) {
         Vec3d var16 = MINECRAFTCLIENT.player.getPos();
         Vec3d var26 = var1.getBlockPos2168().toCenterPos();
         boolean var22;
         if (var16.distanceTo(var26) >= 2.0) {
            var22 = true;
         } else {
            var22 = false;
         }

         return var22;
      } else {
         return true;
      }
   }

   private boolean method566(PlayerEntity var1) {
      Iterator var3 = var1.getArmorItems().iterator();

      while (var3.hasNext()) {
         if (!((ItemStack)var3.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   @EventListener
   public void onClientEvent(ClientEvent var1) {
      if (this.n.getValue()) {
         if (!this.h.isEmpty()) {
            long var11 = System.currentTimeMillis();
            long var13 = (long)(this.j.getValue() * 1000.0F);
            Color var15 = this.m.getValue();
            Color var16 = this.l.getValue();
            Set<Map.Entry<BlockPos, Long>> var44 = this.h.entrySet();
            long var4 = var11;
            long var6 = var13;
            Color var8 = var15;
            Color var9 = var16;
            boolean var45 = var44.removeIf(var8x -> {
               long var50 = (Long)var8x.getValue();
               long var18 = var4 - var50;
               if (var18 > var6) {
                  return true;
               }

               float var41;
               if (this.k.getValue()) {
                  float var42 = (float)var18;
                  float var56 = (float)var6;
                  float var43 = var42 / var56;
                  var41 = MathHelper.clamp(1.0F - var43, 0.0F, 1.0F);
               } else {
                  var41 = 1.0F;
               }

               float var20 = var41;
               int var59 = var8.getRed();
               int var63 = var8.getGreen();
               int var67 = var8.getBlue();
               float var72 = var8.getAlpha();
               float var17 = var20;
               int var74 = Math.round(var72 * var17);
               Color var36 = new Color(var59, var63, var67, var74);
               Color var21 = var36;
               int var61 = var9.getRed();
               int var65 = var9.getGreen();
               int var69 = var9.getBlue();
               float var77 = var9.getAlpha();
               float var80 = var20;
               int var79 = Math.round(var77 * var80);
               Color var37 = new Color(var61, var65, var69, var79);
               Color var22 = var37;
               Helper6 var39 = var1.helper6;
               BlockPos var47 = (BlockPos)var8x.getKey();
               Color var62 = var21;
               Color var66 = var22;
               LinesSidesEnum var70 = LinesSidesEnum.Both;
               var39.method118(var47, var62, var66, var70);
               return false;
            });
         }
      }
   }
}
