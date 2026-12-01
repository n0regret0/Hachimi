package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Stream;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.model.Data13;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper52;
import net.hachimi.client.util.Helper88;
import net.hachimi.client.util.Helper91;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AutoAnchor extends BlockPlacer {
   private static AutoAnchor autoAnchorModule;
   public final Config<Float> config2;
   public final Config<Boolean> config6;
   public final Config<Boolean> config7;
   public final Config<ScreenHotbarEnum> config8;
   public final Config<ScreenHotbarEnum> config9;
   public final Config<Double> config10;
   public final Config<Boolean> config11;
   public final Config<Double> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> config15;
   public final Config<Boolean> z;
   public final Config<Boolean> y;
   public final Config<Boolean> x;
   public final Config<Boolean> w;
   public final Config<Float> v;
   public final Config<Boolean> u;
   public final Config<Float> t;
   public final Config<Float> s;
   public final Config<Float> r;
   public final Config<Boolean> q;
   public final Config<Boolean> p;
   public final Config<Boolean> o;
   public final Config<Boolean> n;
   public final Config<Integer> m;
   public final Config<Boolean> l;
   public final Config<Boolean> k;
   public final Config<LinesSidesEnum> j;
   public final Config<Color> i;
   public final Config<Color> h;
   public final Config<Float> g;
   public final Config<Boolean> f;
   public final Config<Double> e;
   public final Config<Double> d;
   public final Config<Double> c;
   public final Config<Boolean> b;
   public final Config<Boolean> a;
   public final Config<Boolean> config16;
   public final Interface31 interface31;
   public final Interface31 interface3117;
   private final ExecutorService executorService;
   public BlockPos blockPos;
   public double doubleVal;
   public double doubleVal18;
   public Data13 data13;

   public AutoAnchor() {
      super("AutoAnchor", "Automatically places and explodes respawn anchors", COMBATMISCEnum.COMBAT);
      Float var370 = 1.0F;
      Float var520 = 10.0F;
      Float var598 = 13.0F;
      NumberConfig var139 = new NumberConfig<>("EnemyRange", "Range to search for potential enemies", var370, var520, var598);
      Config var58 = this.register(var139);
      this.config2 = var58;
      Boolean var374 = false;
      BooleanConfig var140 = new BooleanConfig("Rotate", "Rotate before placing and exploding", var374);
      Config var60 = this.register(var140);
      this.config6 = var60;
      Boolean var378 = false;
      BooleanConfig var141 = new BooleanConfig("AirPlace", "Place respawn anchors in the air", var378);
      Config var62 = this.register(var141);
      this.config7 = var62;
      ScreenHotbarEnum var381 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var524 = ScreenHotbarEnum.values();
      EnumConfig var142 = new EnumConfig<>("PlaceSwitch", "Switch mode when placing respawn anchors", var381, var524);
      Config var64 = this.register(var142);
      this.config8 = var64;
      ScreenHotbarEnum var384 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var526 = ScreenHotbarEnum.values();
      EnumConfig var143 = new EnumConfig<>("ExplodeSwitch", "Switch mode when charging and exploding respawn anchors", var384, var526);
      Config var66 = this.register(var143);
      this.config9 = var66;
      Double var389 = 0.0;
      Double var530 = 4.5;
      Double var601 = 6.0;
      NumberConfig var144 = new NumberConfig<>("PlaceRange", "Range to place and interact with respawn anchors", var389, var530, var601);
      Config var68 = this.register(var144);
      this.config10 = var68;
      Boolean var393 = true;
      BooleanConfig var145 = new BooleanConfig("BreakCrystal", "Attack crystals blocking respawn anchor placement", var393);
      Config var70 = this.register(var145);
      this.config11 = var70;
      Double var398 = 0.0;
      Double var535 = 3.0;
      Double var604 = 6.0;
      NumberConfig var146 = new NumberConfig<>("BreakRange", "Range to break blocking crystals", var398, var535, var604);
      Config var72 = this.register(var146);
      this.config12 = var72;
      Boolean var402 = true;
      BooleanConfig var147 = new BooleanConfig("Players", "Target players", var402);
      Config var74 = this.register(var147);
      this.config13 = var74;
      Boolean var406 = false;
      BooleanConfig var148 = new BooleanConfig("Monsters", "Target monsters", var406);
      Config var76 = this.register(var148);
      this.config14 = var76;
      Boolean var410 = false;
      BooleanConfig var149 = new BooleanConfig("Neutrals", "Target neutral mobs", var410);
      Config var78 = this.register(var149);
      this.config15 = var78;
      Boolean var414 = false;
      BooleanConfig var150 = new BooleanConfig("Animals", "Target passive animals", var414);
      Config var80 = this.register(var150);
      this.z = var80;
      Boolean var418 = true;
      BooleanConfig var151 = new BooleanConfig("Place", "Place respawn anchors", var418);
      Config var82 = this.register(var151);
      this.y = var82;
      Boolean var422 = true;
      BooleanConfig var152 = new BooleanConfig("SpamPlace", "Immediately re-place a new respawn anchor after exploding", var422);
      Config var84 = this.register(var152);
      this.x = var84;
      Boolean var426 = true;
      BooleanConfig var153 = new BooleanConfig("DetectMining", "Allow anchor placement on surround blocks that are nearly broken", var426);
      Config var86 = this.register(var153);
      this.w = var86;
      Float var430 = 0.1F;
      Float var545 = 18.0F;
      Float var606 = 1000.0F;
      NumberConfig var154 = new NumberConfig<>("PlaceDelay", "Place speed in anchors per second", var430, var545, var606, () -> this.y.getValue());
      Config var88 = this.register(var154);
      this.v = var88;
      Boolean var434 = false;
      BooleanConfig var155 = new BooleanConfig("AssumeBestArmor", "Assume targets have max protection armor", var434);
      Config var90 = this.register(var155);
      this.u = var90;
      Float var438 = 1.0F;
      Float var549 = 4.0F;
      Float var608 = 10.0F;
      NumberConfig var156 = new NumberConfig<>("MinDamage", "Minimum damage required to place or explode an anchor", var438, var549, var608);
      Config var92 = this.register(var156);
      this.t = var92;
      Float var442 = 4.0F;
      Float var552 = 12.0F;
      Float var610 = 20.0F;
      NumberConfig var157 = new NumberConfig<>("MaxLocalDamage", "Maximum allowed self damage", var442, var552, var610);
      Config var94 = this.register(var157);
      this.s = var94;
      Float var446 = 0.1F;
      Float var555 = 1.2F;
      Float var612 = 2.0F;
      NumberConfig var158 = new NumberConfig<>("DamageRatio", "Minimum target-to-self damage ratio", var446, var555, var612);
      Config var96 = this.register(var158);
      this.r = var96;
      Boolean var450 = true;
      BooleanConfig var159 = new BooleanConfig("Asynchronous", "Calculate anchor positions on a background thread", var450);
      Config var98 = this.register(var159);
      this.q = var98;
      Boolean var454 = true;
      BooleanConfig var160 = new BooleanConfig("Safety", "Prevent anchor explosions from popping or killing you", var454);
      Config var100 = this.register(var160);
      this.p = var100;
      Boolean var458 = false;
      BooleanConfig var161 = new BooleanConfig("BlockDestruction", "Ignore terrain blocks when calculating explosion damage", var458);
      Config var102 = this.register(var161);
      this.o = var102;
      Boolean var462 = false;
      BooleanConfig var162 = new BooleanConfig("SelfExtrapolate", "Extrapolate your own position for self-damage calculation", var462);
      Config var104 = this.register(var162);
      this.n = var104;
      Integer var466 = 0;
      Integer var562 = 0;
      Integer var614 = 10;
      NumberConfig var163 = new NumberConfig<>("ExtrapolationTicks", "Number of ticks ahead to predict target movement", var466, var562, var614);
      Config var106 = this.register(var163);
      this.m = var106;
      Boolean var470 = false;
      BooleanConfig var164 = new BooleanConfig("IgnoreNakeds", "Ignore players wearing no armor", var470);
      Config var108 = this.register(var164);
      this.l = var108;
      Boolean var474 = true;
      BooleanConfig var165 = new BooleanConfig("Render", "Render the active respawn anchor placement box", var474);
      Config var110 = this.register(var165);
      this.k = var110;
      LinesSidesEnum var477 = LinesSidesEnum.Both;
      LinesSidesEnum[] var566 = LinesSidesEnum.values();
      EnumConfig var166 = new EnumConfig<>("BoxMode", "Box rendering mode", var477, var566, () -> this.k.getValue());
      Config var112 = this.register(var166);
      this.j = var112;
      Color var480 = new Color(255, 255, 255, 100);
      ColorConfig var167 = new ColorConfig("Line", "The line color", var480, true, () -> this.k.getValue());
      Config var114 = this.register(var167);
      this.i = var114;
      Color var483 = new Color(255, 255, 255, 70);
      ColorConfig var168 = new ColorConfig("Side", "The side color", var483, true, () -> this.k.getValue());
      Config var116 = this.register(var168);
      this.h = var116;
      Float var487 = 0.1F;
      Float var573 = 1.0F;
      Float var624 = 5.0F;
      NumberConfig var169 = new NumberConfig<>("Width", "The line width", var487, var573, var624, () -> this.k.getValue());
      Config var118 = this.register(var169);
      this.g = var118;
      Boolean var491 = false;
      BooleanConfig var170 = new BooleanConfig("Shrink", "Shrink the box as it fades", var491, () -> this.k.getValue());
      Config var120 = this.register(var170);
      this.f = var120;
      Double var496 = 0.1;
      Double var580 = 0.5;
      Double var627 = 1.0;
      NumberConfig var171 = new NumberConfig<>("SliderSpeed", "Speed of box position interpolation", var496, var580, var627, () -> this.k.getValue());
      Config var122 = this.register(var171);
      this.e = var122;
      Double var501 = 0.1;
      Double var584 = 0.2;
      Double var630 = 1.0;
      NumberConfig var172 = new NumberConfig<>("StartFade", "Delay in seconds before the box starts fading", var501, var584, var630, () -> this.k.getValue());
      Config var124 = this.register(var172);
      this.d = var124;
      Double var506 = 0.1;
      Double var588 = 0.3;
      Double var633 = 1.0;
      NumberConfig var173 = new NumberConfig<>("FadeSpeed", "Speed of box fade animation", var506, var588, var633, () -> this.k.getValue());
      Config var126 = this.register(var173);
      this.c = var126;
      Boolean var510 = false;
      BooleanConfig var174 = new BooleanConfig("RenderDamage", "Render damage values on the anchor box", var510, () -> this.k.getValue());
      Config var128 = this.register(var174);
      this.b = var128;
      Boolean var514 = true;
      BooleanConfig var175 = new BooleanConfig("TargetDamage", "Display target damage value", var514, () -> this.k.getValue());
      Config var130 = this.register(var175);
      this.a = var130;
      Boolean var518 = false;
      BooleanConfig var176 = new BooleanConfig("SelfDamage", "Display self damage value", var518, () -> this.k.getValue());
      Config var132 = this.register(var176);
      this.config16 = var132;
      Helper98 var133 = new Helper98();
      this.interface31 = var133;
      Helper98 var134 = new Helper98();
      this.interface3117 = var134;
      ExecutorService var135 = Executors.newSingleThreadExecutor();
      this.executorService = var135;
      autoAnchorModule = this;
      EventBus var55 = EventBus.INSTANCE;
      Helper52 var136 = new Helper52();
      var55.subscribe(var136);
   }

   public static AutoAnchor getAutoAnchorModule995() {
      return autoAnchorModule;
   }

   public String getString89() {
      if (this.data13 != null) {
         Interface31 var8 = this.interface3117;
         Long var27 = (long)(this.d.getValue() * 1000.0);
         return !var8.method1912(var27) ? Helper91.method1879(this.data13.t(), 1) + "" : null;
      } else {
         return null;
      }
   }

   public void execute60() {
      Object var2 = null;
      this.blockPos = (BlockPos)var2;
      Object var4 = null;
      this.data13 = (Data13)var4;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Blink var8 = Blink.getBlinkModule1255();
            boolean var24;
            if (var8 != null && var8.isFlag84()) {
               var24 = true;
            } else {
               var24 = false;
            }

            boolean var9 = var24;
            if (!MINECRAFTCLIENT.world.getDimension().respawnAnchorWorks() && !this.isFlag415() && !var9) {
               if (this.q.getValue()) {
                  Future var40 = this.executorService.submit(this::execute61);
               } else {
                  this.execute61();
               }

               if (this.data13 == null) {
                  Object var120 = null;
                  this.blockPos = (BlockPos)var120;
                  return;
               }

               BlockPos var123 = this.data13.getBlockPos997();
               this.blockPos = var123;
               BlockPos var10 = this.data13.getBlockPos997();
               ClientWorld var49 = MINECRAFTCLIENT.world;
               BlockPos var124 = var10;
               BlockState var11 = var49.getBlockState(var124);
               double var127 = this.data13.t();
               this.doubleVal = var127;
               double var131 = this.data13.s();
               this.doubleVal18 = var131;
               if (this.y.getValue()) {
                  Block var59 = var11.getBlock();
                  Block var133 = Blocks.RESPAWN_ANCHOR;
                  if (var59 != var133) {
                     Interface31 var61 = this.interface31;
                     float var170 = this.v.getValue() * 50.0F;
                     Long var138 = (long)(1000.0F - var170);
                     if (var61.method1912(var138)) {
                        Helper126 var65 = this.data13.v();
                        double var143 = this.config10.getValue();
                        boolean var180 = this.config6.getValue();
                        boolean var200 = this.config11.getValue();
                        double var224 = this.config12.getValue();
                        if (var65.method2075(var143, var180, var200, var224)) {
                           this.interface3117.execute1919();
                           this.interface31.execute1919();
                           return;
                        }
                     }

                     return;
                  }

                  BlockState var71 = var11;
                  Block var72 = var71.getBlock();
                  Block var145 = Blocks.RESPAWN_ANCHOR;
                  if (var72 != var145) {
                     return;
                  }
               } else {
                  BlockState var238 = var11;
                  Block var239 = var238.getBlock();
                  Block var240 = Blocks.RESPAWN_ANCHOR;
                  if (var239 != var240) {
                     return;
                  }
               }

               BlockState var73 = var11;
               IntProperty var146 = RespawnAnchorBlock.CHARGES;
               int var12 = var73.get(var146);
               BlockPos var77 = var10;
               double var151 = this.config10.getValue();
               Direction var13 = Helper144.method2180(var77, var151);
               if (var13 != null) {
                  if (var12 == 0) {
                     Item var171 = Items.GLOWSTONE;
                     ScreenHotbarEnum var184 = this.config9.getValue();
                     Helper112 var81 = new Helper112(var171, var184);
                     Helper112 var14 = var81.getHelper1121968();
                     if (!var14.isFlag84()) {
                        return;
                     }

                     int var15 = Helper126.method76();
                     Helper112 var86 = var14;
                     int var153 = var15;
                     var86.setValue83(var153);
                     BlockPos var87 = var10;
                     Direction var154 = var13;
                     Hand var172 = Hand.MAIN_HAND;
                     boolean var205 = this.config6.getValue();
                     Helper144.method2179(var87, var154, var172, true, var205);
                     Helper112 var88 = var14;
                     int var155 = var15;
                     var88.setValue199(var155);
                     this.interface3117.execute1919();
                  } else {
                     ScreenHotbarEnum var189 = this.config9.getValue();
                     Helper112 var91 = new Helper112(var0 -> {
                        Item var3x = var0.getItem();
                        Item var2 = Items.GLOWSTONE;
                        boolean var5;
                        if (!var3x.equals(var2)) {
                           var5 = true;
                        } else {
                           var5 = false;
                        }

                        return var5;
                     }, var189);
                     Helper112 var236 = var91.getHelper1121968();
                     if (!var236.isFlag84()) {
                        return;
                     }

                     int var237 = Helper126.method76();
                     Helper112 var96 = var236;
                     int var156 = var237;
                     var96.setValue83(var156);
                     BlockPos var97 = var10;
                     Direction var157 = var13;
                     Hand var174 = Hand.MAIN_HAND;
                     boolean var210 = this.config6.getValue();
                     Helper144.method2179(var97, var157, var174, true, var210);
                     if (this.y.getValue() && this.x.getValue()) {
                        BlockPos var175 = var10;
                        Item var191 = Items.RESPAWN_ANCHOR;
                        boolean var215 = this.config7.getValue();
                        ScreenHotbarEnum var229 = this.config8.getValue();
                        Helper126 var108 = new Helper126(var175, var191, var215, var229);
                        Helper126 var16 = var108;
                        var16.flag7 = true;
                        Helper126 var110 = var16;
                        double var163 = this.config10.getValue();
                        boolean var196 = this.config6.getValue();
                        boolean var220 = this.config11.getValue();
                        double var234 = this.config12.getValue();
                        if (var110.method2075(var163, var196, var220, var234)) {
                           this.interface31.execute1919();
                        }
                     }

                     Helper112 var114 = var236;
                     int var165 = var237;
                     var114.setValue199(var165);
                     this.interface3117.execute1919();
                  }
               }
            } else {
               Object var3 = null;
               this.blockPos = (BlockPos)var3;
            }
         }
      }
   }

   private void execute61() {
      Data13 var3 = this.getData13996();
      this.data13 = var3;
   }

   private Data13 getData13996() {
      if (MINECRAFTCLIENT.world == null) {
         return null;
      }

      if (MINECRAFTCLIENT.player == null) {
         return null;
      }

      HashSet var38 = new HashSet();
      HashSet var12 = var38;
      int var13 = (int)Math.ceil(this.config10.getValue() + 1.0);
      BlockPos var14 = BlockPos.ofFloored(MINECRAFTCLIENT.player.getEyePos());
      Iterator var15 = MINECRAFTCLIENT.world.getEntities().iterator();

      while (true) {
         Entity var16;
         while (true) {
            if (!var15.hasNext()) {
               Stream var61 = var12.stream();
               Comparator var176 = Comparator.comparingDouble(Data13::t).thenComparing(Data13::u);
               Optional var62 = var61.max(var176);
               Object var177 = null;
               return (Data13)var62.orElse(var177);
            }

            var16 = (Entity)var15.next();
            if (var16 != null && var16.isAlive()) {
               Entity var71 = var16;
               ClientPlayerEntity var179 = MINECRAFTCLIENT.player;
               if (!var71.equals(var179)) {
                  Entity var180 = var16;
                  if (this.method576(var180)) {
                     label119: {
                        if (var16 instanceof PlayerEntity var17) {
                           MsgManager var79 = Managers.msgManager;
                           String var183 = var17.getName().getString();
                           if (var79.method56(var183)) {
                              continue;
                           }

                           AutoAnchor var81 = this;
                           Config var82 = var81.l;
                           Object var83 = var82.getValue();
                           Boolean var84 = (Boolean)var83;
                           boolean var85 = var84;
                           if (!var85) {
                              break label119;
                           }
                        } else {
                           AutoAnchor var304 = this;
                           Config var305 = var304.l;
                           Object var306 = var305.getValue();
                           Boolean var307 = (Boolean)var306;
                           boolean var308 = var307;
                           if (!var308) {
                              break label119;
                           }
                        }

                        if (var16 instanceof PlayerEntity) {
                           if (Helper149.method917((PlayerEntity)var16)) {
                              continue;
                           }

                           MinecraftClient var92 = MINECRAFTCLIENT;
                           ClientPlayerEntity var93 = var92.player;
                           Entity var184 = var16;
                           double var94 = var93.squaredDistanceTo(var184);
                           AutoAnchor var209 = this;
                           Config var210 = var209.config2;
                           Object var211 = var210.getValue();
                           Float var212 = (Float)var211;
                           float var213 = var212;
                           AutoAnchor var4 = this;
                           Config var256 = var4.config2;
                           Object var257 = var256.getValue();
                           Float var258 = (Float)var257;
                           float var259 = var258;
                           float var214 = var213 * var259;
                           double var215 = var214;
                           double var377;
                           int var96 = (var377 = var94 - var215) == 0.0 ? 0 : (var377 < 0.0 ? -1 : 1);
                           if (var96 <= 0) {
                              break;
                           }
                           continue;
                        }
                     }

                     MinecraftClient var309 = MINECRAFTCLIENT;
                     ClientPlayerEntity var310 = var309.player;
                     Entity var320 = var16;
                     double var311 = var310.squaredDistanceTo(var320);
                     AutoAnchor var327 = this;
                     Config var328 = var327.config2;
                     Object var329 = var328.getValue();
                     Float var330 = (Float)var329;
                     float var331 = var330;
                     AutoAnchor var303 = this;
                     Config var346 = var303.config2;
                     Object var347 = var346.getValue();
                     Float var348 = (Float)var347;
                     float var349 = var348;
                     float var332 = var331 * var349;
                     double var333 = var332;
                     double var378;
                     int var312 = (var378 = var311 - var333) == 0.0 ? 0 : (var378 < 0.0 ? -1 : 1);
                     if (var312 <= 0) {
                        break;
                     }
                  }
               }
            }
         }

         int var19 = -var13;

         while (true) {
            int var99 = var19;
            int var185 = var13;
            if (var99 > var185) {
               break;
            }

            int var20 = -var13;

            while (true) {
               int var102 = var20;
               int var186 = var13;
               if (var102 > var186) {
                  var19++;
                  break;
               }

               int var21 = -var13;

               while (true) {
                  int var105 = var21;
                  int var187 = var13;
                  if (var105 > var187) {
                     var20++;
                     break;
                  }

                  BlockPos var106 = var14;
                  int var188 = var19;
                  int var217 = var20;
                  int var260 = var21;
                  BlockPos var22 = var106.add(var188, var217, var260);
                  ClientWorld var109 = MINECRAFTCLIENT.world;
                  BlockPos var189 = var22;
                  BlockState var23 = var109.getBlockState(var189);
                  Helper126 var24 = null;
                  boolean var25 = false;
                  boolean var26 = false;
                  Block var115 = var23.getBlock();
                  Block var190 = Blocks.RESPAWN_ANCHOR;
                  if (var115 == var190) {
                     BlockPos var116 = var22;
                     double var195 = this.config10.getValue();
                     if (Helper144.method2180(var116, var195) != null) {
                        var25 = true;
                     }
                  } else {
                     label157:
                     if (this.y.getValue()) {
                        if (!var23.isReplaceable()) {
                           BlockPos var201 = var22;
                           boolean var168 = this.method438(var201);
                           var26 = var168;
                           if (!var168) {
                              break label157;
                           }

                           BlockPos var255 = var22;
                           Item var265 = Items.RESPAWN_ANCHOR;
                           AutoAnchor var273 = this;
                           Config var274 = var273.config7;
                           Object var275 = var274.getValue();
                           Boolean var276 = (Boolean)var275;
                           boolean var277 = var276;
                           AutoAnchor var293 = this;
                           Config var294 = var293.config8;
                           Object var295 = var294.getValue();
                           ScreenHotbarEnum var296 = (ScreenHotbarEnum)var295;
                           Helper126 var169 = new Helper126(var255, var265, var277, var296);
                           var24 = var169;
                           Helper126 var170 = var24;
                           AutoAnchor var202 = this;
                           Config var203 = var202.config10;
                           Object var204 = var203.getValue();
                           Double var205 = (Double)var204;
                           double var206 = var205;
                           AutoAnchor var266 = this;
                           Config var267 = var266.config11;
                           Object var268 = var267.getValue();
                           Boolean var269 = (Boolean)var268;
                           boolean var270 = var269;
                           boolean var171 = var170.method2069(var206, var270);
                           if (!var171) {
                              break label157;
                           }
                        } else {
                           BlockPos var345 = var22;
                           Item var351 = Items.RESPAWN_ANCHOR;
                           AutoAnchor var358 = this;
                           Config var359 = var358.config7;
                           Object var360 = var359.getValue();
                           Boolean var361 = (Boolean)var360;
                           boolean var362 = var361;
                           AutoAnchor var368 = this;
                           Config var369 = var368.config8;
                           Object var370 = var369.getValue();
                           ScreenHotbarEnum var371 = (ScreenHotbarEnum)var370;
                           Helper126 var317 = new Helper126(var345, var351, var362, var371);
                           var24 = var317;
                           Helper126 var318 = var24;
                           AutoAnchor var322 = this;
                           Config var323 = var322.config10;
                           Object var324 = var323.getValue();
                           Double var325 = (Double)var324;
                           double var326 = var325;
                           AutoAnchor var352 = this;
                           Config var353 = var352.config11;
                           Object var354 = var353.getValue();
                           Boolean var355 = (Boolean)var354;
                           boolean var356 = var355;
                           boolean var319 = var318.method2069(var326, var356);
                           if (!var319) {
                              break label157;
                           }
                        }

                        var25 = true;
                     }
                  }

                  if (var25) {
                     Set var121;
                     if (var26) {
                        var121 = Set.of(var22);
                     } else {
                        var121 = Set.of();
                     }

                     Set var27 = var121;
                     Vec3d var28 = var22.toCenterPos();
                     ClientPlayerEntity var125 = MINECRAFTCLIENT.player;
                     Vec3d var197 = var28;
                     boolean var222 = this.o.getValue();
                     float var261 = 10.0F;
                     Set var5 = var27;
                     int var286;
                     if (this.n.getValue()) {
                        var286 = this.m.getValue();
                     } else {
                        var286 = 0;
                     }

                     double var29 = ErrorInHashHelper3.method2158(var125, var197, var222, var261, var5, var286, false);
                     double var128 = var29;
                     double var228 = this.s.getValue().floatValue();
                     label146:
                     if (!(var128 > var228)) {
                        double var31;
                        if (this.p.getValue()) {
                           double var136 = var29;
                           double var231 = Helper149.method363();
                           if (var136 > var231) {
                              break label146;
                           }

                           Entity var139 = var16;
                           Vec3d var198 = var28;
                           AutoAnchor var233 = this;
                           Config var234 = var233.o;
                           Object var235 = var234.getValue();
                           Boolean var236 = (Boolean)var235;
                           boolean var237 = var236;
                           float var262 = 10.0F;
                           Set var271 = var27;
                           AutoAnchor var287 = this;
                           Config var288 = var287.m;
                           Object var289 = var288.getValue();
                           Integer var290 = (Integer)var289;
                           int var291 = var290;
                           AutoAnchor var297 = this;
                           Config var298 = var297.u;
                           Object var299 = var298.getValue();
                           Boolean var300 = (Boolean)var299;
                           boolean var301 = var300;
                           double var140 = ErrorInHashHelper3.method2158(var139, var198, var237, var262, var271, var291, var301);
                           var31 = var140;
                           double var142 = var31;
                           AutoAnchor var238 = this;
                           Config var239 = var238.t;
                           Object var240 = var239.getValue();
                           Float var241 = (Float)var240;
                           float var242 = var241;
                           double var243 = var242;
                           double var379;
                           int var144 = (var379 = var142 - var243) == 0.0 ? 0 : (var379 < 0.0 ? -1 : 1);
                           if (var144 < 0) {
                              break label146;
                           }
                        } else {
                           Entity var313 = var16;
                           Vec3d var321 = var28;
                           AutoAnchor var334 = this;
                           Config var335 = var334.o;
                           Object var336 = var335.getValue();
                           Boolean var337 = (Boolean)var336;
                           boolean var338 = var337;
                           float var350 = 10.0F;
                           Set var357 = var27;
                           AutoAnchor var363 = this;
                           Config var364 = var363.m;
                           Object var365 = var364.getValue();
                           Integer var366 = (Integer)var365;
                           int var367 = var366;
                           AutoAnchor var372 = this;
                           Config var373 = var372.u;
                           Object var374 = var373.getValue();
                           Boolean var375 = (Boolean)var374;
                           boolean var376 = var375;
                           double var314 = ErrorInHashHelper3.method2158(var313, var321, var338, var350, var357, var367, var376);
                           var31 = var314;
                           double var315 = var31;
                           AutoAnchor var339 = this;
                           Config var340 = var339.t;
                           Object var341 = var340.getValue();
                           Float var342 = (Float)var341;
                           float var343 = var342;
                           double var344 = var343;
                           double var380;
                           int var316 = (var380 = var315 - var344) == 0.0 ? 0 : (var380 < 0.0 ? -1 : 1);
                           if (var316 < 0) {
                              break label146;
                           }
                        }

                        double var145 = var31;
                        double var245 = var29;
                        double var147 = var145 / var245;
                        double var252 = this.r.getValue().floatValue();
                        if (!(var147 < var252)) {
                           boolean var158;
                           label136: {
                              if (var16 instanceof PlayerEntity var154) {
                                 BlockPos var199 = var22;
                                 if (Helper149.method2210(var154, var199, true, true)) {
                                    var158 = true;
                                    break label136;
                                 }
                              }

                              var158 = false;
                           }

                           boolean var33 = var158;
                           HashSet var156 = var12;
                           Entity var264 = var16;
                           BlockPos var272 = var22;
                           Helper126 var292 = var24;
                           boolean var302 = var33;
                           double var8 = var31;
                           double var10 = var29;
                           Data13 var200 = new Data13(var264, var272, var292, var302, var8, var10);
                           boolean var157 = var156.add(var200);
                        }
                     }
                  }

                  var21++;
               }
            }
         }
      }
   }

   private boolean method438(BlockPos var1) {
      if (this.w.getValue()) {
         if (Manager16.method438(var1)) {
            return false;
         }

         boolean var15;
         if (Managers.manager16.method708(var1)) {
            if (Managers.manager16.method603(var1)) {
               var15 = true;
            } else {
               var15 = false;
            }
         } else {
            var15 = false;
         }

         return var15;
      } else {
         return false;
      }
   }

   private boolean method576(Entity var1) {
      if (!(var1 instanceof LivingEntity)) {
         return false;
      }

      label51: {
         label58: {
            label49: {
               label59: {
                  if (this.config13.getValue()) {
                     if (var1 instanceof PlayerEntity) {
                        return true;
                     }

                     AutoAnchor var12 = this;
                     Config var13 = var12.config14;
                     Object var14 = var13.getValue();
                     Boolean var15 = (Boolean)var14;
                     boolean var16 = var15;
                     if (!var16) {
                        break label59;
                     }
                  } else {
                     AutoAnchor var34 = this;
                     Config var35 = var34.config14;
                     Object var36 = var35.getValue();
                     Boolean var37 = (Boolean)var36;
                     boolean var38 = var37;
                     if (!var38) {
                        break label59;
                     }
                  }

                  if (Helper88.method576(var1)) {
                     return true;
                  }

                  AutoAnchor var19 = this;
                  Config var20 = var19.config15;
                  Object var21 = var20.getValue();
                  Boolean var22 = (Boolean)var21;
                  boolean var23 = var22;
                  if (!var23) {
                     break label58;
                  }
                  break label49;
               }

               AutoAnchor var39 = this;
               Config var40 = var39.config15;
               Object var41 = var40.getValue();
               Boolean var42 = (Boolean)var41;
               boolean var43 = var42;
               if (!var43) {
                  break label58;
               }
            }

            if (Helper88.method937(var1)) {
               return true;
            }

            AutoAnchor var26 = this;
            Config var27 = var26.z;
            Object var28 = var27.getValue();
            Boolean var29 = (Boolean)var28;
            boolean var30 = var29;
            if (!var30) {
               return false;
            }
            break label51;
         }

         AutoAnchor var44 = this;
         Config var45 = var44.z;
         Object var46 = var45.getValue();
         Boolean var47 = (Boolean)var46;
         boolean var48 = var47;
         if (!var48) {
            return false;
         }
      }

      boolean var33;
      if (Helper88.method938(var1)) {
         var33 = true;
      } else {
         var33 = false;
      }

      return var33;
   }
}
