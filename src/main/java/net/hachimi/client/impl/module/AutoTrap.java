package net.hachimi.client.impl.module;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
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
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum2;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.TrapTrapCrawlingEnum;
import net.hachimi.client.api.model.Data37;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper140;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper42;
import net.hachimi.client.util.Helper44;
import net.hachimi.client.util.Helper89;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ElytraItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.GameMode;

public class AutoTrap extends Toggle {
   private static final List<List<Data37>> LIST;
   private static final Set<BlockPos> SET;
   private static final Set<BlockPos> SET1;
   private static final Set<BlockPos> SET2;
   private static final Set<BlockPos> SET3;
   private static AutoTrap autoTrapModule;
   public final Config<Boolean> config6;
   public final Config<Integer> config7;
   public final Config<Integer> config8;
   public final Config<List<Block>> config9;
   public final Config<ScreenHotbarEnum> config10;
   public final Config<Boolean> config11;
   public final Config<Double> config12;
   public final Config<Boolean> config13;
   public final Config<Double> config14;
   public final Config<Boolean> config15;
   public final Config<Double> config16;
   public final Config<Boolean> config17;
   public final Config<Boolean> z;
   public final Config<Integer> y;
   public final Config<Integer> x;
   public final Config<Boolean> w;
   public final Config<Boolean> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Boolean> s;
   public final Config<Boolean> r;
   public final Config<Boolean> q;
   public final Config<LowestDistanceHighestDistanceEnum2> p;
   public final Config<TrapTrapCrawlingEnum> o;
   public final Config<Boolean> n;
   public final Config<Double> m;
   public final Config<Double> l;
   private static final Set<BlockPos> k;
   private final Set<BlockPos> j;
   private PlayerEntity i;
   private int h;
   private int g;
   private int f;

   public AutoTrap() {
      super("AutoTrap", "Fully traps enemies with blocks", COMBATMISCEnum.COMBAT, 900);
      Boolean var265 = true;
      BooleanConfig var98 = new BooleanConfig("Multitask", "Allows placing while eating", var265);
      Config var42 = this.register(var98);
      this.config6 = var42;
      Integer var269 = 0;
      Integer var374 = 2;
      Integer var426 = 20;
      NumberConfig var99 = new NumberConfig<>("Delay", "Delay, in ticks, between placements", var269, var374, var426);
      Config var44 = this.register(var99);
      this.config7 = var44;
      Integer var273 = 1;
      Integer var377 = 4;
      Integer var428 = 8;
      NumberConfig var100 = new NumberConfig<>("BPT", "in places, number of blocks", var273, var377, var428);
      Config var46 = this.register(var100);
      this.config8 = var46;
      Block[] var277 = new Block[1];
      Block var10 = Blocks.OBSIDIAN;
      var277[0] = var10;
      BlockListConfig var101 = new BlockListConfig("Blocks", "What blocks to use for trap", var277);
      Config var48 = this.register(var101);
      this.config9 = var48;
      ScreenHotbarEnum var280 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var380 = ScreenHotbarEnum.values();
      EnumConfig var102 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var280, var380);
      Config var50 = this.register(var102);
      this.config10 = var50;
      Boolean var284 = false;
      BooleanConfig var103 = new BooleanConfig("Rotate", "Rotates to block before placing", var284);
      Config var52 = this.register(var103);
      this.config11 = var52;
      Double var289 = 0.0;
      Double var385 = 4.5;
      Double var432 = 6.0;
      NumberConfig var104 = new NumberConfig<>("PlaceRange", "The distance of your block reach", var289, var385, var432);
      Config var54 = this.register(var104);
      this.config12 = var54;
      Boolean var293 = true;
      BooleanConfig var105 = new BooleanConfig("BreakCrystal", "Break crystals when placing blocks", var293);
      Config var56 = this.register(var105);
      this.config13 = var56;
      Double var298 = 0.0;
      Double var390 = 3.0;
      Double var435 = 6.0;
      NumberConfig var106 = new NumberConfig<>("BreakRange", "The distance of your entity reach", var298, var390, var435);
      Config var58 = this.register(var106);
      this.config14 = var58;
      Boolean var302 = true;
      BooleanConfig var107 = new BooleanConfig("AssumeBreak", "Assuming it has been broken", var302);
      Config var60 = this.register(var107);
      this.config15 = var60;
      Double var307 = 0.0;
      Double var395 = 0.7;
      Double var438 = 2.0;
      NumberConfig var108 = new NumberConfig<>("BreakTime", "Break time", var307, var395, var438, () -> this.config15.getValue());
      Config var62 = this.register(var108);
      this.config16 = var62;
      Boolean var311 = false;
      BooleanConfig var109 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var311);
      Config var64 = this.register(var109);
      this.config17 = var64;
      Boolean var315 = true;
      BooleanConfig var110 = new BooleanConfig("Protect", "Attempts to break crystals around surround positions to prevent surround break", var315);
      Config var66 = this.register(var110);
      this.z = var66;
      Integer var319 = 0;
      Integer var400 = 2;
      Integer var440 = 8;
      NumberConfig var111 = new NumberConfig<>("Support", "The maximum number of blocks for helper can place", var319, var400, var440);
      Config var68 = this.register(var111);
      this.y = var68;
      Integer var323 = 0;
      Integer var403 = 3;
      Integer var442 = 20;
      NumberConfig var112 = new NumberConfig<>("CalcDelay", "Delay, in ticks, between support calculations", var323, var403, var442, () -> {
         boolean var6;
         if (this.y.getValue() > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var70 = this.register(var112);
      this.x = var70;
      Boolean var327 = true;
      BooleanConfig var113 = new BooleanConfig("Multi", "Allow multiple assignblocks", var327, () -> {
         boolean var6;
         if (this.y.getValue() > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var72 = this.register(var113);
      this.w = var72;
      Boolean var331 = true;
      BooleanConfig var114 = new BooleanConfig("StandHead", "Place a block at targets head", var331);
      Config var74 = this.register(var114);
      this.v = var74;
      Boolean var335 = true;
      BooleanConfig var115 = new BooleanConfig("CrawlHead", "Place a block at targets head", var335);
      Config var76 = this.register(var115);
      this.u = var76;
      Boolean var339 = true;
      BooleanConfig var116 = new BooleanConfig("Feet", "Place a block at targets feet", var339);
      Config var78 = this.register(var116);
      this.t = var78;
      Boolean var343 = true;
      BooleanConfig var117 = new BooleanConfig("Chest", "Place a block at targets chest", var343);
      Config var80 = this.register(var117);
      this.s = var80;
      Boolean var347 = false;
      BooleanConfig var118 = new BooleanConfig("AntiStep", "Prevents target from stepping out of the trap", var347);
      Config var82 = this.register(var118);
      this.r = var82;
      Boolean var351 = false;
      BooleanConfig var119 = new BooleanConfig("Floor", "Place a block at targets floor", var351);
      Config var84 = this.register(var119);
      this.q = var84;
      LowestDistanceHighestDistanceEnum2 var354 = LowestDistanceHighestDistanceEnum2.LowestHealth;
      LowestDistanceHighestDistanceEnum2[] var414 = LowestDistanceHighestDistanceEnum2.values();
      EnumConfig var120 = new EnumConfig<>("TargetPriority", "How to select the player to target", var354, var414);
      Config var86 = this.register(var120);
      this.p = var86;
      TrapTrapCrawlingEnum var357 = TrapTrapCrawlingEnum.Trap;
      TrapTrapCrawlingEnum[] var416 = TrapTrapCrawlingEnum.values();
      EnumConfig var121 = new EnumConfig<>("PosMode", "Target pose detection mode", var357, var416);
      Config var88 = this.register(var121);
      this.o = var88;
      Boolean var361 = true;
      BooleanConfig var122 = new BooleanConfig("Prediction", "Places blocks where the player will be in the future", var361);
      Config var90 = this.register(var122);
      this.n = var90;
      Double var366 = 0.0;
      Double var421 = 0.18;
      Double var445 = 2.0;
      NumberConfig var123 = new NumberConfig<>(
         "PredictionAmount", "Seconds of movement to predict, around 1.5x your ping", var366, var421, var445, () -> this.n.getValue()
      );
      Config var92 = this.register(var123);
      this.m = var92;
      Double var371 = 0.0;
      Double var425 = 1.6;
      Double var448 = 4.0;
      NumberConfig var124 = new NumberConfig<>(
         "ElytraPrediction", "How aggressively to lead elytra targets to block their forward flight path", var371, var425, var448, () -> this.n.getValue()
      );
      Config var94 = this.register(var124);
      this.l = var94;
      HashSet var95 = new HashSet();
      this.j = var95;
      autoTrapModule = this;
   }

   public static AutoTrap getAutoTrapModule1139() {
      return autoTrapModule;
   }

   @Override
   public void onDisable() {
      this.f = 0;
      this.execute59();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label52: {
               PlayerEntity var7;
               label45: {
                  label53: {
                     Blink var6 = Blink.getBlinkModule1255();
                     if (var6 != null) {
                        if (var6.isFlag84()) {
                           return;
                        }

                        AutoTrap var16 = this;
                        Config var17 = var16.config6;
                        Object var18 = var17.getValue();
                        Boolean var19 = (Boolean)var18;
                        boolean var20 = var19;
                        if (var20) {
                           break label53;
                        }
                     } else {
                        AutoTrap var86 = this;
                        Config var87 = var86.config6;
                        Object var88 = var87.getValue();
                        Boolean var89 = (Boolean)var88;
                        boolean var90 = var89;
                        if (var90) {
                           break label53;
                        }
                     }

                     if (MINECRAFTCLIENT.player.isUsingItem()) {
                        return;
                     }

                     AutoTrap var24 = this;
                     PlayerEntity var25 = var24.getPlayerEntity1144();
                     var7 = var25;
                     PlayerEntity var26 = var7;
                     if (var26 == null) {
                        break label52;
                     }
                     break label45;
                  }

                  AutoTrap var91 = this;
                  PlayerEntity var92 = var91.getPlayerEntity1144();
                  var7 = var92;
                  PlayerEntity var93 = var7;
                  if (var93 == null) {
                     break label52;
                  }
               }

               PlayerEntity var3 = var7;
               Vec3d var8 = this.method923(var3);
               Box var55 = var7.getBoundingBox();
               Vec3d var4 = var8;
               Vec3d var84 = var7.getPos();
               Vec3d var81 = var4.subtract(var84);
               Box var56 = var55.offset(var81);
               PlayerEntity var82 = var7;
               Vec3d var85 = var8;
               this.method1140(var56, var82, var85);
               if (this.f > 0) {
                  int var58 = this.f - 1;
                  this.f = var58;
                  return;
               }

               int var63 = this.config7.getValue();
               this.f = var63;
               this.h = 0;
               boolean var36 = k.removeIf(this::method438);
               boolean var38 = SET2.removeIf(this::method438);
               boolean var40 = SET3.removeIf(this::method438);
               boolean var42 = SET1.removeIf(this::method438);
               if (!SET.isEmpty()) {
                  boolean var46 = SET.removeIf(this::method438);
                  boolean var48 = SET2.removeIf(this::method438);
                  boolean var50 = SET3.removeIf(this::method438);
                  boolean var52 = SET1.removeIf(this::method438);
               }

               return;
            }

            this.execute59();
         }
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
               Packet var27 = var4;
               this.setValue612(var27);
            }
         }
      }
   }

   private void setValue612(Packet<?> var1) {
      if (var1 instanceof BlockUpdateS2CPacket var5) {
         BlockState var6 = var5.getState();
         BlockPos var7 = var5.getPos();
         Set var15 = SET3;
         BlockPos var3 = var7;
         if (!var15.contains(var3)) {
            Set var17 = SET1;
            BlockPos var23 = var7;
            if (!var17.contains(var23)) {
               return;
            }

            BlockState var19 = var6;
            boolean var20 = var19.isReplaceable();
            if (!var20) {
               return;
            }
         } else {
            BlockState var25 = var6;
            boolean var26 = var25.isReplaceable();
            if (!var26) {
               return;
            }
         }

         BlockPos var24 = var7;
         boolean var22 = this.method709(var24, true);
      }
   }

   boolean method438(BlockPos var1) {
      int var5 = this.h;
      int var15 = this.config8.getValue();
      if (var5 >= var15) {
         return false;
      } else if (this.method709(var1, false)) {
         int var18 = this.h + 1;
         this.h = var18;
         return true;
      } else {
         return false;
      }
   }

   private boolean method709(BlockPos var1, boolean var2) {
      Helper42 var17;
      boolean var18;
      label50: {
         Helper126 var16;
         label54: {
            List var103 = this.config9.getValue();
            boolean var126 = this.config17.getValue();
            ScreenHotbarEnum var144 = this.config10.getValue();
            Helper126 var3 = new Helper126(var1, var103, var126, var144);
            var16 = var3;
            var17 = Managers.manager16.method707(var1);
            if (this.config15.getValue() && var17 != null) {
               Helper44 var31 = var17.helper44;
               long var73 = (long)(this.config16.getValue() * 1000.0);
               if (var31.method722(var73)) {
                  Helper126 var189 = var16;
                  AutoTrap var192 = this;
                  Config var193 = var192.config12;
                  Object var194 = var193.getValue();
                  Double var195 = (Double)var194;
                  double var196 = var195;
                  AutoTrap var204 = this;
                  Config var205 = var204.config11;
                  Object var206 = var205.getValue();
                  Boolean var207 = (Boolean)var206;
                  boolean var208 = var207;
                  AutoTrap var213 = this;
                  Config var214 = var213.config13;
                  Object var215 = var214.getValue();
                  Boolean var216 = (Boolean)var215;
                  boolean var217 = var216;
                  AutoTrap var219 = this;
                  Config var220 = var219.config14;
                  Object var221 = var220.getValue();
                  Double var222 = (Double)var221;
                  double var223 = var222;
                  boolean var190 = var189.method2075(var196, var208, var217, var223);
                  var18 = var190;
                  break label50;
               }

               if (!var17.flag1) {
                  boolean var183 = var2;
                  if (!var183) {
                     break label54;
                  }
               }
            } else {
               boolean var35 = var2;
               if (!var35) {
                  break label54;
               }
            }

            Helper126 var62 = var16;
            AutoTrap var89 = this;
            Config var90 = var89.config12;
            Object var91 = var90.getValue();
            Double var92 = (Double)var91;
            double var93 = var92;
            AutoTrap var118 = this;
            Config var119 = var118.config11;
            Object var120 = var119.getValue();
            Boolean var121 = (Boolean)var120;
            boolean var122 = var121;
            AutoTrap var137 = this;
            Config var138 = var137.config13;
            Object var139 = var138.getValue();
            Boolean var140 = (Boolean)var139;
            boolean var141 = var140;
            AutoTrap var152 = this;
            Config var153 = var152.config14;
            Object var154 = var153.getValue();
            Double var155 = (Double)var154;
            double var156 = var155;
            boolean var63 = var62.method2075(var93, var122, var141, var156);
            var18 = var63;
            break label50;
         }

         Helper126 var36 = var16;
         double var79 = this.config12.getValue();
         boolean var110 = this.config11.getValue();
         boolean var131 = this.config13.getValue();
         double var149 = this.config14.getValue();
         var18 = var36.method2071(var79, var110, var131, var149);
      }

      if (this.z.getValue()) {
         if (!Helper126.isFlag84()) {
            return var18;
         }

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
            Predicate<Entity> var112 = AutoTrap::method937;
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
            Predicate<Entity> var203 = AutoTrap::method937;
            List var187 = var186.getOtherEntities((Entity)var191, var201, var203);
            Iterator var188 = var187.iterator();
            var20 = var188;
         }

         while (var20.hasNext()) {
            Entity var60 = (Entity)var20.next();
            double var87 = this.config14.getValue();
            boolean var117 = this.config11.getValue();
            boolean var61 = Helper144.method1200(var60, var87, var117);
         }
      }

      return var18;
   }

   private PlayerEntity getPlayerEntity580() {
      Stream var8 = Lists.newArrayList(MINECRAFTCLIENT.world.getEntities()).stream().filter(AutoTrap::method936).filter(this::method576);
      Comparator var15 = Comparator.comparingDouble(AutoTrap::method648);
      Optional var9 = var8.min(var15);
      Object var16 = null;
      return (PlayerEntity)var9.orElse(var16);
   }

   private void method1140(Box var1, PlayerEntity var2, Vec3d var3) {
      List<BlockPos> var118;
      label125: {
         label124: {
            this.execute59();
            this.j.clear();
            if (!this.method1146(var2)) {
               if (!this.method1147(var2)) {
                  List<BlockPos> var10 = Helper149.method599(var3);

                  label109:
                  for (BlockPos var12 : var10) {
                     label88: {
                        BlockPos var13;
                        label87: {
                           label130: {
                              if (this.v.getValue()) {
                                 if (!var2.isCrawling()) {
                                    BlockPos var6 = var12;
                                    int var162 = var6.getX();
                                    double var163 = var162;
                                    Box var8 = var1;
                                    double var176 = var8.getLengthY();
                                    BlockPos var9 = var12;
                                    int var180 = var9.getY();
                                    double var181 = var180;
                                    double var178 = var176 + var181;
                                    BlockPos var183 = var12;
                                    int var184 = var183.getZ();
                                    double var185 = var184;
                                    Mutable var47 = new Mutable(var163, var178, var185);
                                    BlockPos var48 = var47.up();
                                    var13 = var48;
                                    AutoTrap var49 = this;
                                    BlockPos var120 = var13;
                                    Set var165 = SET2;
                                    var49.method1141(var120, var165);
                                    AutoTrap var50 = this;
                                    Config var51 = var50.r;
                                    Object var52 = var51.getValue();
                                    Boolean var53 = (Boolean)var52;
                                    boolean var54 = var53;
                                    if (!var54) {
                                       break label87;
                                    }
                                    break label130;
                                 }

                                 AutoTrap var40 = this;
                                 Config var41 = var40.u;
                                 Object var42 = var41.getValue();
                                 Boolean var43 = (Boolean)var42;
                                 boolean var44 = var43;
                                 if (!var44) {
                                    break label88;
                                 }
                              } else {
                                 AutoTrap var199 = this;
                                 Config var200 = var199.u;
                                 Object var201 = var200.getValue();
                                 Boolean var202 = (Boolean)var201;
                                 boolean var203 = var202;
                                 if (!var203) {
                                    break label88;
                                 }
                              }

                              if (!var2.isCrawling()) {
                                 break label88;
                              }

                              BlockPos var196 = var12;
                              int var221 = var196.getX();
                              double var222 = var221;
                              Box var197 = var1;
                              double var224 = var197.getLengthY();
                              BlockPos var198 = var12;
                              int var226 = var198.getY();
                              double var227 = var226;
                              double var225 = var224 + var227;
                              BlockPos var228 = var12;
                              int var229 = var228.getZ();
                              double var230 = var229;
                              Mutable var204 = new Mutable(var222, var225, var230);
                              BlockPos var205 = var204.up();
                              var13 = var205;
                              AutoTrap var206 = this;
                              BlockPos var219 = var13;
                              Set var223 = SET2;
                              var206.method1141(var219, var223);
                              AutoTrap var207 = this;
                              Config var208 = var207.r;
                              Object var209 = var208.getValue();
                              Boolean var210 = (Boolean)var209;
                              boolean var211 = var210;
                              if (!var211) {
                                 break label87;
                              }
                           }

                           BlockPos var122 = var13.up();
                           Set var166 = SET2;
                           this.method1141(var122, var166);
                        }

                        if (this.isFlag87()) {
                           BlockPos var123 = var13;
                           this.setValue943(var123);
                        }
                     }

                     if (this.q.getValue()) {
                        List var64 = var10;
                        BlockPos var125 = var12.down();
                        if (!var64.contains(var125)) {
                           BlockPos var127 = var12.down();
                           Set var167 = SET3;
                           this.method1141(var127, var167);
                        }
                     }

                     label94:
                     if (!this.t.getValue()) {
                        AutoTrap var212 = this;
                        Config var213 = var212.s;
                        Object var214 = var213.getValue();
                        Boolean var215 = (Boolean)var214;
                        boolean var216 = var215;
                        if (var216) {
                           break label94;
                        }
                        continue;
                     } else {
                        Direction[] var190 = Helper137.ARRAY1;
                        int var14 = var190.length;
                        int var15 = 0;

                        while (true) {
                           int var76 = var15;
                           int var128 = var14;
                           if (var76 >= var128) {
                              AutoTrap var84 = this;
                              Config var85 = var84.s;
                              Object var86 = var85.getValue();
                              Boolean var87 = (Boolean)var86;
                              boolean var88 = var87;
                              if (var88) {
                                 break;
                              }
                              continue label109;
                           }

                           Direction[] var77 = var190;
                           int var129 = var15;
                           Direction var16 = var77[var129];
                           BlockPos var79 = var12;
                           Direction var130 = var16;
                           BlockPos var17 = var79.offset(var130);
                           List var81 = var10;
                           BlockPos var131 = var17;
                           if (!var81.contains(var131)) {
                              BlockPos var132 = var17;
                              Set var168 = SET1;
                              this.method1141(var132, var168);
                           }

                           var15++;
                        }
                     }

                     Direction[] var191 = Helper137.ARRAY1;
                     int var192 = var191.length;
                     byte var193 = 0;

                     while (true) {
                        byte var93 = var193;
                        int var133 = var192;
                        if (var93 >= var133) {
                           break;
                        }

                        Direction[] var94 = var191;
                        byte var134 = var193;
                        Direction var194 = var94[var134];
                        BlockPos var96 = var12;
                        Direction var135 = var194;
                        BlockPos var195 = var96.offset(var135);
                        List var98 = var10;
                        BlockPos var136 = var195;
                        if (!var98.contains(var136)) {
                           BlockPos var138 = var195.up();
                           Set var169 = SET1;
                           this.method1141(var138, var169);
                        }

                        var193 += 1;
                     }
                  }

                  this.execute60();
                  AutoTrap var102 = this;
                  int var145;
                  if (this.g > 0) {
                     var145 = this.g - 1;
                  } else {
                     var145 = this.x.getValue();
                  }

                  var102.g = var145;
                  return;
               }

               AutoTrap var103 = this;
               PlayerEntity var148 = var2;
               boolean var104 = var103.method1146(var148);
               if (var104) {
                  break label124;
               }
            } else {
               AutoTrap var217 = this;
               PlayerEntity var220 = var2;
               boolean var218 = var217.method1146(var220);
               if (var218) {
                  break label124;
               }
            }

            var118 = this.method1158(var3, var2);
            break label125;
         }

         var118 = this.method1155(var3, var2);
      }

      List<BlockPos> var187 = var118;
      List<BlockPos> var150 = var187;
      this.method1161(var150, var3, var2);

      for (BlockPos var160 : var187) {
         Set var174 = k;
         this.method1141(var160, var174);
      }

      this.execute60();
      AutoTrap var112 = this;
      int var155;
      if (this.g > 0) {
         var155 = this.g - 1;
      } else {
         var155 = this.x.getValue();
      }

      var112.g = var155;
   }

   private void method1141(BlockPos var1, Set<BlockPos> var2) {
      boolean var5 = var2.add(var1);
      if (this.isFlag87()) {
         this.setValue943(var1);
      }
   }

   private void setValue943(BlockPos var1) {
      Block var8 = MINECRAFTCLIENT.world.getBlockState(var1).getBlock();
      Block var17 = Blocks.BEDROCK;
      if (var8 != var17) {
         double var22 = this.config12.getValue();
         if (Helper144.method2182(var1, var22) == null) {
            double var28 = this.config12.getValue();
            int var35 = this.y.getValue();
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

   private boolean isFlag87() {
      boolean var8;
      if (this.g <= 0) {
         if (this.y.getValue() > 0) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   private void execute59() {
      SET1.clear();
      k.clear();
      SET.clear();
      SET3.clear();
      SET2.clear();
      if (this.g <= 0) {
         LIST.clear();
      }
   }

   private void execute60() {
      if (!LIST.isEmpty()) {
         if (this.w.getValue()) {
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
            var22.min(var30).ifPresent(AutoTrap::setValue604);
         }
      }
   }

   public boolean isFlag415() {
      boolean var11;
      if (!SET.isEmpty() || !k.isEmpty() || !SET1.isEmpty() || !SET3.isEmpty()) {
         var11 = true;
      } else if (!SET2.isEmpty()) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }

   public boolean isFlag764() {
      return this.isFlag415();
   }

   static void setValue604(List<Data37> var0) {
      Set<BlockPos> var1 = SET;
      Stream<BlockPos> var6 = var0.stream().map(Data37::blockPos);
      Collector<BlockPos, ?, HashSet<BlockPos>> var10 = Collectors.toCollection(HashSet::new);
      Collection<BlockPos> var8 = var6.collect(var10);
      boolean var4 = var1.addAll(var8);
   }

   static double method648(Entity var0) {
      return MINECRAFTCLIENT.player.squaredDistanceTo(var0);
   }

   boolean method576(Entity var1) {
      double var6 = MINECRAFTCLIENT.player.squaredDistanceTo(var1);
      double var12 = ((NumberConfig)this.config12).getValueSq();
      boolean var9;
      if (var6 <= var12) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   static boolean method936(Entity var0) {
      boolean var10;
      if (var0 instanceof PlayerEntity) {
         if (var0.isAlive() && MINECRAFTCLIENT.player != var0) {
            MsgManager var8 = Managers.msgManager;
            Text var12 = var0.getName();
            if (!var8.method567(var12)) {
               var10 = true;
               return var10;
            }
         }

         var10 = false;
      } else {
         var10 = false;
      }

      return var10;
   }

   static boolean method937(Entity var0) {
      boolean var10;
      if (var0 instanceof EndCrystalEntity) {
         ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
         Vec3d var11 = var0.getPos();
         double var7 = ErrorInHashHelper3.method2152(var6, var11, false);
         double var13 = Helper149.method363();
         if (var7 < var13) {
            var10 = true;
         } else {
            var10 = false;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   private boolean method566(PlayerEntity var1) {
      boolean var15;
      if (var1 != null && this.method576(var1) && var1.isAlive() && !var1.isDead() && !(var1.getHealth() <= 0.0F)) {
         MsgManager var13 = Managers.msgManager;
         Text var18 = var1.getName();
         if (var13.method567(var18)) {
            var15 = true;
         } else {
            var15 = false;
         }
      } else {
         var15 = true;
      }

      return var15;
   }

   private boolean method1143(PlayerEntity var1) {
      if (var1 != null) {
         ClientPlayerEntity var16 = MINECRAFTCLIENT.player;
         if (var1 != var16 && !this.method566(var1)) {
            if (!this.method1145(var1)) {
               return false;
            }

            if (var1 instanceof Helper89) {
               return true;
            }

            GameMode var13 = ErrorInHashHelper.method1866(var1);
            GameMode var19 = GameMode.SURVIVAL;
            boolean var15;
            if (var13 == var19) {
               var15 = true;
            } else {
               var15 = false;
            }

            return var15;
         }
      }

      return false;
   }

   private PlayerEntity getPlayerEntity1144() {
      PlayerEntity var4;
      Iterator var5;
      if (this.i != null) {
         PlayerEntity var34 = this.i;
         if (!this.method566(var34)) {
            return this.i;
         }

         AutoTrap var12 = this;
         Object var35 = null;
         var12.i = (PlayerEntity)var35;
         Object var13 = null;
         var4 = (PlayerEntity)var13;
         MinecraftClient var14 = MINECRAFTCLIENT;
         ClientWorld var15 = var14.world;
         List var16 = var15.getPlayers();
         Iterator var17 = var16.iterator();
         var5 = var17;
      } else {
         AutoTrap var39 = this;
         Object var46 = null;
         var39.i = (PlayerEntity)var46;
         Object var40 = null;
         var4 = (PlayerEntity)var40;
         MinecraftClient var41 = MINECRAFTCLIENT;
         ClientWorld var42 = var41.world;
         List var43 = var42.getPlayers();
         Iterator var44 = var43.iterator();
         var5 = var44;
      }

      while (var5.hasNext()) {
         PlayerEntity var6 = (PlayerEntity)var5.next();
         PlayerEntity var36 = var6;
         if (this.method1143(var36)) {
            if (var4 != null) {
               LowestDistanceHighestDistanceEnum2 var29 = this.p.getValue();
               PlayerEntity var37 = var6;
               PlayerEntity var3 = var4;
               if (var29.compare(var37, var3) < 0) {
                  PlayerEntity var31 = var6;
                  var4 = var31;
               }
            } else {
               PlayerEntity var45 = var6;
               var4 = var45;
            }
         }
      }

      PlayerEntity var38 = var4;
      this.i = var38;
      return var4;
   }

   private boolean method1145(PlayerEntity var1) {
      return switch ((TrapTrapCrawlingEnum)this.o.getValue()) {
         case Trap -> true;
         case TrapCrawling -> this.method1149(var1);
         case TrapElytraing -> this.method1148(var1);
         case OnlyCrawling -> {
            if (!this.method1149(var1)) {
               if (this.method1148(var1)) {
                  yield true;
               } else {
                  yield false;
               }
            } else {
               yield true;
            }
         }
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var14 = new MatchException((String)var4, (Throwable)var5);
            throw var14;
         }
      };
   }

   private boolean method1146(PlayerEntity var1) {
      if (var1 == null) {
         return false;
      }

      return switch ((TrapTrapCrawlingEnum)this.o.getValue()) {
         case Trap, TrapElytraing -> {
            AutoTrap var15 = this;
            PlayerEntity var16 = var1;
            yield var15.method1148(var16);
         }
         case TrapCrawling -> false;
         case OnlyCrawling -> {
            AutoTrap var11 = this;
            PlayerEntity var14 = var1;
            yield var11.method1148(var14);
         }
         default -> {
            Object var3 = null;
            Object var4 = null;
            MatchException var10 = new MatchException((String)var3, (Throwable)var4);
            throw var10;
         }
      };
   }

   private boolean method1147(PlayerEntity var1) {
      if (var1 == null) {
         return false;
      }

      return switch ((TrapTrapCrawlingEnum)this.o.getValue()) {
         case Trap -> {
            AutoTrap var15 = this;
            PlayerEntity var16 = var1;
            yield var15.method1149(var16);
         }
         case TrapCrawling, OnlyCrawling -> {
            AutoTrap var13 = this;
            PlayerEntity var14 = var1;
            yield var13.method1149(var14);
         }
         case TrapElytraing -> false;
         default -> {
            Object var3 = null;
            Object var4 = null;
            MatchException var12 = new MatchException((String)var3, (Throwable)var4);
            throw var12;
         }
      };
   }

   private boolean method1148(PlayerEntity var1) {
      boolean var10;
      if (var1 != null) {
         if (!var1.isFallFlying()) {
            EquipmentSlot var3 = EquipmentSlot.CHEST;
            if (var1.getEquippedStack(var3).getItem() instanceof ElytraItem) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = true;
         }
      } else {
         var10 = false;
      }

      return var10;
   }

   private boolean method1149(PlayerEntity var1) {
      if (var1 == null) {
         return false;
      }

      if (var1.isSwimming()) {
         return true;
      }

      if (!var1.isCrawling()) {
         return false;
      }

      Box var6 = var1.getBoundingBox();
      EntityPose var14 = var1.getPose();
      EntityPose var3 = EntityPose.SWIMMING;
      boolean var19;
      if (var14 != var3) {
         if (var6.getLengthY() < 1.0) {
            var19 = true;
         } else {
            var19 = false;
         }
      } else {
         var19 = true;
      }

      return var19;
   }

   private Vec3d method923(PlayerEntity var1) {
      if (!this.n.getValue()) {
         return var1.getPos();
      } else if (this.method1146(var1)) {
         double var25 = this.m.getValue();
         double var36 = this.l.getValue();
         return this.method1151(var1, var25, var36, 6.0);
      } else {
         double var31 = this.m.getValue();
         return this.method1150(var1, var31, 0.08, 0.12);
      }
   }

   private Vec3d method1150(PlayerEntity var1, double var2, double var4, double var6) {
      double var15 = Math.max(0.0, var2);
      if (!var1.isOnGround()) {
         double var22 = var15;
         double var42 = Math.max(0.0, var4);
         var15 = var22 + var42;
      }

      if (var1.hurtTime > 0) {
         double var28 = var15;
         double var46 = Math.max(0.0, var6);
         var15 = var28 + var46;
      }

      int var54 = (int)Math.ceil(var15 * 20.0);
      int var37 = Math.max(1, var54);
      int var17 = Math.min(40, var37);
      Vec3d var35 = var1.getPos();
      int var55 = var17;
      Vec3d var39 = Helper140.method2147(var1, var55);
      return var35.add(var39);
   }

   private Vec3d method1151(PlayerEntity var1, double var2, double var4, double var6) {
      int var63 = (int)Math.ceil(Math.max(0.0, var2) * 20.0);
      int var19 = Math.max(1, var63);
      Vec3d var20 = var1.getPos();
      Vec3d var21 = var1.getVelocity();
      int var22 = 0;

      while (true) {
         int var33 = var22;
         int var64 = var19;
         if (var33 >= var64) {
            Vec3d var11 = var21;
            Vec3d var97 = this.method1152(var1, var11);
            double var23 = var21.length();
            if (!(var97.lengthSquared() < 1.0E-4)) {
               if (var23 < 1.0E-4) {
                  return var20;
               }

               double var75 = var23;
               double var93 = var19 * 0.75;
               double var85 = Math.max(2.0, var93);
               double var77 = var75 * var85;
               double var89 = Math.max(0.0, var4);
               double var79 = var77 * var89;
               double var25 = Math.min(var6, var79);
               Vec3d var50 = var20;
               Vec3d var66 = var97;
               double var81 = var25;
               Vec3d var67 = var66.multiply(var81);
               return var50.add(var67);
            } else {
               return var20;
            }
         }

         Vec3d var53 = var20;
         Vec3d var68 = var21;
         var20 = var53.add(var68);
         var21 = var21.multiply(0.99);
         var22++;
      }
   }

   private Vec3d method1152(PlayerEntity var1, Vec3d var2) {
      Vec3d var13;
      if (var2.lengthSquared() > 1.0E-4) {
         var13 = var2.normalize();
      } else {
         var13 = Vec3d.ZERO;
      }

      Vec3d var7 = var13;
      Vec3d var8 = var1.getRotationVec(1.0F);
      if (var7.lengthSquared() < 1.0E-4) {
         Vec3d var38;
         if (var8.lengthSquared() > 1.0E-4) {
            var38 = var8.normalize();
         } else {
            var38 = Vec3d.ZERO;
         }

         return var38;
      } else {
         if (var8.lengthSquared() < 1.0E-4) {
            return var7;
         }

         Vec3d var25 = var7.multiply(0.75);
         Vec3d var44 = var8.multiply(0.25);
         Vec3d var9 = var25.add(var44);
         Vec3d var40;
         if (var9.lengthSquared() > 1.0E-4) {
            var40 = var9.normalize();
         } else {
            var40 = var7;
         }

         return var40;
      }
   }

   private static Vec3d method1019(Vec3d var0) {
      double var6 = var0.x;
      double var8 = var0.z;
      return new Vec3d(var6, 0.0, var8);
   }

   private Vec3d method1153(PlayerEntity var1, Vec3d var2) {
      Vec3d var10 = method1019(var2);
      if (var10.lengthSquared() > 1.0E-4) {
         return var10.normalize();
      }

      Vec3d var50 = method1019(var1.getVelocity());
      if (var50.lengthSquared() > 1.0E-4) {
         return var50.normalize();
      }

      Vec3d var51 = method1019(var1.getRotationVec(1.0F));
      if (var51.lengthSquared() > 1.0E-4) {
         return var51.normalize();
      }

      double var44 = var1.getHorizontalFacing().getOffsetX();
      double var48 = var1.getHorizontalFacing().getOffsetZ();
      return new Vec3d(var44, 0.0, var48);
   }

   private void method1154(List<BlockPos> var1, BlockPos var2) {
      if (this.j.add(var2)) {
         if (Helper138.method696(var2)) {
            Vec3d var14 = Vec3d.ofCenter(var2);
            if (this.method1017(var14)) {
               boolean var12 = var1.add(var2);
            }
         }
      }
   }

   private boolean method1017(Vec3d var1) {
      double var8 = this.config12.getValue();
      Vec3d var10 = MINECRAFTCLIENT.player.getEyePos();
      double var21 = var10.squaredDistanceTo(var1);
      double var4 = var8;
      double var6 = var8;
      double var37 = var4 * var6;
      if (var21 <= var37) {
         return true;
      }

      Vec3d var25 = var10;
      Vec3d var35 = MINECRAFTCLIENT.player.getVelocity().multiply(4.0);
      double var28 = var25.add(var35).squaredDistanceTo(var1);
      double var41 = var8;
      double var45 = var8;
      double var43 = var41 * var45;
      boolean var31;
      if (var28 <= var43) {
         var31 = true;
      } else {
         var31 = false;
      }

      return var31;
   }

   private List<BlockPos> method1155(Vec3d var1, PlayerEntity var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var7 = var3;
      Vec3d var34 = var2.getVelocity();
      Vec3d var8 = this.method1153(var2, var34);
      if (var8.lengthSquared() < 1.0E-4) {
         return var7;
      } else {
         double var19 = var8.x;
         double var38 = var8.y;
         double var43 = var8.z;
         Direction var9 = Direction.getFacing(var19, var38, var43);
         BlockPos var10 = BlockPos.ofFloored(var1);
         if (!var9.getAxis().isVertical()) {
            ArrayList var32 = var7;
            BlockPos var40 = var10;
            Direction var5 = var9;
            double var46 = var8.y;
            this.method1156(var32, var40, var5, var46);
            return var7;
         } else {
            ArrayList var33 = var7;
            BlockPos var41 = var10;
            Direction var42 = var9;
            this.method1157(var33, var41, var42);
            return var7;
         }
      }
   }

   private void method1156(List<BlockPos> var1, BlockPos var2, Direction var3, double var4) {
      Direction var10 = var3.rotateYCounterclockwise();
      Direction var11 = var3.rotateYClockwise();
      BlockPos var36 = var2.offset(var3);
      this.method1154(var1, var36);
      Direction var57 = var10;
      BlockPos var38 = var2.offset(var57);
      this.method1154(var1, var38);
      Direction var58 = var11;
      BlockPos var40 = var2.offset(var58);
      this.method1154(var1, var40);
      if (var4 > 0.25) {
         BlockPos var53 = var2.up();
         this.method1154(var1, var53);
         BlockPos var56 = var2.offset(var3).up();
         this.method1154(var1, var56);
      } else if (var4 < -0.25) {
         BlockPos var48 = var2.down();
         this.method1154(var1, var48);
         BlockPos var51 = var2.offset(var3).down();
         this.method1154(var1, var51);
      } else {
         BlockPos var46 = var2.up();
         this.method1154(var1, var46);
      }
   }

   private void method1157(List<BlockPos> var1, BlockPos var2, Direction var3) {
      Direction var5 = Direction.UP;
      Direction var14;
      if (var3 == var5) {
         var14 = Direction.UP;
      } else {
         var14 = Direction.DOWN;
      }

      Direction var7 = var14;
      BlockPos var20 = var2.offset(var7);
      this.method1154(var1, var20);
      BlockPos var22 = var2.north();
      this.method1154(var1, var22);
      BlockPos var24 = var2.south();
      this.method1154(var1, var24);
      BlockPos var26 = var2.east();
      this.method1154(var1, var26);
      BlockPos var28 = var2.west();
      this.method1154(var1, var28);
   }

   private List<BlockPos> method1158(Vec3d var1, PlayerEntity var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var15 = var3;
      Box var27 = var2.getBoundingBox();
      Vec3d var81 = var2.getPos();
      Vec3d var63 = var1.subtract(var81);
      Box var16 = var27.offset(var63).expand(0.05, 0.1, 0.05);
      double var83 = var16.minX;
      double var107 = var1.y;
      double var125 = var16.minZ;
      double var127 = var16.maxX;
      double var131 = var1.y + 0.1;
      double var134 = var16.maxZ;
      Box var30 = new Box(var83, var107, var125, var127, var131, var134);
      Box var17 = var30;
      int var36 = (int)Math.floor(var17.minX);
      int var71 = (int)Math.floor(var17.minY);
      int var90 = (int)Math.floor(var17.minZ);
      int var102 = (int)Math.floor(var17.maxX);
      int var114 = (int)Math.floor(var17.maxY);
      int var122 = (int)Math.floor(var17.maxZ);
      Iterator var18 = BlockPos.iterate(var36, var71, var90, var102, var114, var122).iterator();

      while (var18.hasNext()) {
         BlockPos var20 = ((BlockPos)var18.next()).toImmutable();

         for (int var21 = -1; var21 < 3; var21++) {
            int var49 = var20.getY();
            int var73 = var21;
            int var50 = var49 + var73;
            int var75 = var2.getBlockY();
            if (var50 == var75) {
               Direction[] var22 = Helper137.ARRAY1;
               int var23 = var22.length;
               int var24 = 0;

               while (true) {
                  int var55 = var24;
                  int var76 = var23;
                  if (var55 >= var76) {
                     break;
                  }

                  Direction[] var56 = var22;
                  int var77 = var24;
                  Direction var25 = var56[var77];
                  ArrayList var78 = var15;
                  BlockPos var91 = var20;
                  int var115 = var21;
                  BlockPos var92 = var91.add(0, var115, 0);
                  Direction var104 = var25;
                  BlockPos var93 = var92.offset(var104);
                  this.method1154(var78, var93);
                  var24++;
               }
            } else {
               ArrayList var79 = var15;
               BlockPos var94 = var20;
               int var116 = var21;
               BlockPos var95 = var94.add(0, var116, 0);
               this.method1154(var79, var95);
            }
         }
      }

      ArrayList var80 = var15;
      this.method1160(var80, var1, var2);
      return var15;
   }

   private Direction method1159(PlayerEntity var1) {
      Vec3d var4 = Vec3d.ZERO;
      Vec3d var6 = this.method1153(var1, var4);
      if (var6.lengthSquared() > 1.0E-4) {
         double var20 = var6.x;
         double var33 = var6.z;
         return Direction.getFacing(var20, 0.0, var33);
      } else {
         Vec3d var7 = var1.getRotationVec(1.0F);
         double var16 = var7.x;
         double var30 = var7.z;
         return Direction.getFacing(var16, 0.0, var30);
      }
   }

   private void method1160(List<BlockPos> var1, Vec3d var2, PlayerEntity var3) {
      Direction var9 = this.method1159(var3);
      Direction var10 = var9.getOpposite();
      Direction var11 = var9.rotateYCounterclockwise();
      Direction var12 = var9.rotateYClockwise();
      BlockPos var13 = BlockPos.ofFloored(var2);
      BlockPos var6 = var13;
      Direction var7 = var9;
      BlockPos var39 = var6.offset(var7);
      Direction var58 = var11;
      BlockPos var40 = var39.offset(var58);
      this.method1154(var1, var40);
      BlockPos var41 = var13;
      Direction var59 = var9;
      BlockPos var42 = var41.offset(var59);
      Direction var60 = var12;
      BlockPos var43 = var42.offset(var60);
      this.method1154(var1, var43);
      BlockPos var44 = var13;
      Direction var61 = var10;
      BlockPos var45 = var44.offset(var61);
      Direction var62 = var11;
      BlockPos var46 = var45.offset(var62);
      this.method1154(var1, var46);
      BlockPos var47 = var13;
      Direction var63 = var10;
      BlockPos var48 = var47.offset(var63);
      Direction var64 = var12;
      BlockPos var49 = var48.offset(var64);
      this.method1154(var1, var49);
      BlockPos var50 = var13;
      Direction var65 = var9;
      BlockPos var51 = var50.offset(var65, 2);
      this.method1154(var1, var51);
      BlockPos var52 = var13;
      Direction var66 = var10;
      BlockPos var53 = var52.offset(var66, 2);
      this.method1154(var1, var53);
      BlockPos var54 = var13;
      Direction var67 = var11;
      BlockPos var55 = var54.offset(var67, 2);
      this.method1154(var1, var55);
      BlockPos var56 = var13;
      Direction var68 = var12;
      BlockPos var57 = var56.offset(var68, 2);
      this.method1154(var1, var57);
   }

   private void method1161(List<BlockPos> var1, Vec3d var2, PlayerEntity var3) {
      Vec3d var8 = var2;
      if (this.method1146(var3)) {
         Vec3d var21 = var3.getVelocity();
         Vec3d var17 = this.method1153(var3, var21);
         var8 = var2.add(var17);
      }

      Vec3d var8Final = var8;
      Comparator<BlockPos> var20 = Comparator.comparingDouble(var1x -> Vec3d.ofCenter(var1x).squaredDistanceTo(var8Final));
      var1.sort(var20);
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
      LinkedHashSet var4 = new LinkedHashSet();
      SET3 = var4;
      LinkedHashSet var5 = new LinkedHashSet();
      k = var5;
   }
}
