package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager16;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper125;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper138;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper49;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BlockState;
import net.minecraft.block.ScaffoldingBlock;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFrameItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class AntiPhase extends BlockPlacer {
   private static AntiPhase antiPhaseModule;
   private final List<Entity> list;
   public final Config<ScreenHotbarEnum> config2;
   public final Config<LowestDistanceHighestDistanceEnum3> config6;
   public final Config<Integer> config7;
   public final Config<Float> config8;
   public final Config<Double> config9;
   public final Config<Double> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> z;
   public final Config<Boolean> y;
   public final Config<Boolean> x;
   public final Config<Boolean> w;
   public final Config<Boolean> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Boolean> s;
   public final Config<Boolean> r;
   public final Config<Integer> q;
   private final Interface31 p;

   public AntiPhase() {
      super("AntiPhase", "", COMBATMISCEnum.COMBAT);
      ArrayList var34 = new ArrayList();
      this.list = var34;
      ScreenHotbarEnum var182 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var245 = ScreenHotbarEnum.values();
      EnumConfig var77 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var182, var245);
      Config var36 = this.register(var77);
      this.config2 = var36;
      LowestDistanceHighestDistanceEnum3 var185 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var247 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var78 = new EnumConfig<>("SortPriority", "How to filter targets within range", var185, var247);
      Config var38 = this.register(var78);
      this.config6 = var38;
      Integer var189 = 1;
      Integer var250 = 1;
      Integer var275 = 10;
      NumberConfig var79 = new NumberConfig<>("MaxTargets", "How many entities to target at once", var189, var250, var275);
      Config var40 = this.register(var79);
      this.config7 = var40;
      Float var192 = 0.0F;
      Float var252 = 5.0F;
      Float var277 = 7.0F;
      NumberConfig var80 = new NumberConfig<>("TargetRange", "", var192, var252, var277);
      Config var42 = this.register(var80);
      this.config8 = var42;
      Double var197 = 0.0;
      Double var256 = 4.5;
      Double var280 = 8.0;
      NumberConfig var81 = new NumberConfig<>("PlaceRange", "Interact block reach", var197, var256, var280);
      Config var44 = this.register(var81);
      this.config9 = var44;
      Double var202 = 0.0;
      Double var260 = 3.0;
      Double var283 = 8.0;
      NumberConfig var82 = new NumberConfig<>("EntityRange", "Interact entity reach", var202, var260, var283);
      Config var46 = this.register(var82);
      this.config10 = var46;
      Boolean var205 = true;
      BooleanConfig var83 = new BooleanConfig("Ladder", "", var205);
      Config var48 = this.register(var83);
      this.config11 = var48;
      Boolean var208 = true;
      Config<Boolean> var262 = this.config11;
      Object var284 = Objects.requireNonNull(var262);
      BooleanConfig var84 = new BooleanConfig("OnlyHard", "", var208, var262::getValue);
      Config var50 = this.register(var84);
      this.config12 = var50;
      Boolean var211 = true;
      BooleanConfig var85 = new BooleanConfig("ItemFrame", "", var211);
      Config var52 = this.register(var85);
      this.config13 = var52;
      Boolean var214 = false;
      Config<Boolean> var265 = this.config13;
      Object var285 = Objects.requireNonNull(var265);
      BooleanConfig var86 = new BooleanConfig("Fill", "", var214, var265::getValue);
      Config var54 = this.register(var86);
      this.config14 = var54;
      Boolean var217 = false;
      Config<Boolean> var268 = this.config13;
      Object var286 = Objects.requireNonNull(var268);
      BooleanConfig var87 = new BooleanConfig("Always", "", var217, var268::getValue);
      Config var56 = this.register(var87);
      this.z = var56;
      Boolean var220 = true;
      BooleanConfig var88 = new BooleanConfig("Paint", "", var220);
      Config var58 = this.register(var88);
      this.y = var58;
      Boolean var223 = true;
      BooleanConfig var89 = new BooleanConfig("Scaffolding", "", var223);
      Config var60 = this.register(var89);
      this.x = var60;
      Boolean var226 = true;
      BooleanConfig var90 = new BooleanConfig("Fire", "", var226);
      Config var62 = this.register(var90);
      this.w = var62;
      Boolean var229 = true;
      Config<Boolean> var271 = this.w;
      Object var287 = Objects.requireNonNull(var271);
      BooleanConfig var91 = new BooleanConfig("DetectMining", "", var229, var271::getValue);
      Config var64 = this.register(var91);
      this.v = var64;
      Boolean var232 = true;
      BooleanConfig var92 = new BooleanConfig("Rotate", "", var232);
      Config var66 = this.register(var92);
      this.u = var66;
      Boolean var235 = true;
      BooleanConfig var93 = new BooleanConfig("CollideSkip", "", var235);
      Config var68 = this.register(var93);
      this.t = var68;
      Boolean var238 = true;
      BooleanConfig var94 = new BooleanConfig("CrawlingSkip", "", var238);
      Config var70 = this.register(var94);
      this.s = var70;
      Boolean var241 = false;
      BooleanConfig var95 = new BooleanConfig("InAirSkip", "", var241);
      Config var72 = this.register(var95);
      this.r = var72;
      Integer var244 = 0;
      Integer var274 = 100;
      Integer var289 = 2000;
      NumberConfig var96 = new NumberConfig<>("Delay", "", var244, var274, var289);
      Config var74 = this.register(var96);
      this.q = var74;
      Helper98 var75 = new Helper98();
      this.p = var75;
      antiPhaseModule = this;
   }

   public static AntiPhase getAntiPhaseModule929() {
      return antiPhaseModule;
   }

   private static Box method930(Direction var0, BlockPos var1) {
      double var27 = var0.getOffsetX() * 0.5;
      double var53 = var1.getX();
      double var18 = var27 + var53 + 0.5;
      double var20 = var1.getY();
      double var41 = var0.getOffsetZ() * 0.5;
      double var61 = var1.getZ();
      double var22 = var41 + var61 + 0.5;
      int[] var47 = Helper49.ARRAY;
      int var50 = var0.ordinal();

      return switch (var47[var50]) {
         case 1 -> {
            double var69 = var18;
            double var75 = var20;
            double var81 = var22;
            double var93 = var18 + 0.1875;
            double var113 = var20 + 1.0;
            double var135 = var22 + 1.0;
            yield new Box(var69, var75, var81, var93, var113, var135);
         }
         case 2 -> {
            double var67 = var18;
            double var73 = var20;
            double var79 = var22;
            double var89 = var18 - 0.1875;
            double var107 = var20 + 1.0;
            double var129 = var22 + 1.0;
            yield new Box(var67, var73, var79, var89, var107, var129);
         }
         case 3 -> {
            double var65 = var18;
            double var6 = var20;
            double var8 = var22;
            double var85 = var18 + 1.0;
            double var101 = var20 + 1.0;
            double var123 = var22 + 0.1875;
            yield new Box(var65, var6, var8, var85, var101, var123);
         }
         case 4 -> {
            double var71 = var18;
            double var77 = var20;
            double var83 = var22;
            double var97 = var18 + 1.0;
            double var119 = var20 + 1.0;
            double var141 = var22 - 0.1875;
            yield new Box(var71, var77, var83, var97, var119, var141);
         }
         default -> null;
      };
   }

   public static boolean method180(Box var0) {
      ClientWorld var7 = MINECRAFTCLIENT.world;
      Object var2 = null;

      for (Entity var6 : var7.getOtherEntities((Entity)var2, var0, AntiPhase::method938)) {
         if (var6.isAlive()
            && !(var6 instanceof ItemEntity)
            && !(var6 instanceof ExperienceOrbEntity)
            && !(var6 instanceof ExperienceBottleEntity)
            && !(var6 instanceof ArrowEntity)
            && !(var6 instanceof ItemFrameEntity)) {
            Box var32 = var6.getBoundingBox();
            if (var0.intersects(var32)) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      this.list.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            Iterator var12;
            label288: {
               label294: {
                  Blink var11;
                  if (!this.config1.getValue()) {
                     if (MINECRAFTCLIENT.player.isUsingItem()) {
                        return;
                     }

                     Blink var32 = Blink.getBlinkModule1255();
                     var11 = var32;
                     Blink var33 = var11;
                     if (var33 == null) {
                        break label294;
                     }
                  } else {
                     Blink var696 = Blink.getBlinkModule1255();
                     var11 = var696;
                     Blink var697 = var11;
                     if (var697 == null) {
                        break label294;
                     }
                  }

                  if (var11.isFlag84()) {
                     return;
                  }

                  AntiPhase var36 = this;
                  List var37 = var36.list;
                  var37.clear();
                  AntiPhase var38 = this;
                  List var39 = var38.list;
                  AntiPhase var3 = this;
                  Predicate<Entity> var373 = var3::method576;
                  AntiPhase var4 = this;
                  Config var467 = var4.config6;
                  Object var468 = var467.getValue();
                  Comparator var469 = (Comparator)var468;
                  AntiPhase var5 = this;
                  Config var525 = var5.config7;
                  Object var526 = var525.getValue();
                  Integer var527 = (Integer)var526;
                  int var528 = var527;
                  ErrorInHashHelper.method1861(var39, var373, var469, var528);
                  AntiPhase var40 = this;
                  List var41 = var40.list;
                  Iterator var42 = var41.iterator();
                  var12 = var42;
                  break label288;
               }

               AntiPhase var698 = this;
               List var699 = var698.list;
               var699.clear();
               AntiPhase var700 = this;
               List var701 = var700.list;
               AntiPhase var692 = this;
               Predicate<Entity> var740 = var692::method576;
               AntiPhase var693 = this;
               Config var751 = var693.config6;
               Object var752 = var751.getValue();
               Comparator var753 = (Comparator)var752;
               AntiPhase var694 = this;
               Config var758 = var694.config7;
               Object var759 = var758.getValue();
               Integer var760 = (Integer)var759;
               int var761 = var760;
               ErrorInHashHelper.method1861(var701, var740, var753, var761);
               AntiPhase var702 = this;
               List var703 = var702.list;
               Iterator var704 = var703.iterator();
               var12 = var704;
            }

            while (true) {
               Entity var13;
               while (true) {
                  if (!var12.hasNext()) {
                     return;
                  }

                  label223: {
                     label222: {
                        label299: {
                           var13 = (Entity)var12.next();
                           if (this.s.getValue()) {
                              if (var13.isCrawling()) {
                                 continue;
                              }

                              AntiPhase var55 = this;
                              Config var56 = var55.r;
                              Object var57 = var56.getValue();
                              Boolean var58 = (Boolean)var57;
                              boolean var59 = var58;
                              if (!var59) {
                                 break label299;
                              }
                           } else {
                              AntiPhase var705 = this;
                              Config var706 = var705.r;
                              Object var707 = var706.getValue();
                              Boolean var708 = (Boolean)var707;
                              boolean var709 = var708;
                              if (!var709) {
                                 break label299;
                              }
                           }

                           if (!var13.isOnGround()) {
                              continue;
                           }

                           AntiPhase var62 = this;
                           Config var63 = var62.t;
                           Object var64 = var63.getValue();
                           Boolean var65 = (Boolean)var64;
                           boolean var66 = var65;
                           if (var66) {
                              break label223;
                           }
                           break label222;
                        }

                        AntiPhase var710 = this;
                        Config var711 = var710.t;
                        Object var712 = var711.getValue();
                        Boolean var713 = (Boolean)var712;
                        boolean var714 = var713;
                        if (var714) {
                           break label223;
                        }
                     }

                     AntiPhase var69 = this;
                     Interface31 var70 = var69.p;
                     AntiPhase var376 = this;
                     Config var377 = var376.q;
                     Object var378 = var377.getValue();
                     Number var379 = (Number)var378;
                     boolean var71 = var70.method1912(var379);
                     if (!var71) {
                        continue;
                     }
                     break;
                  }

                  Entity var67 = var13;
                  Box var375 = var13.getBoundingBox();
                  if (!Helper138.method922(var67, var375)) {
                     AntiPhase var715 = this;
                     Interface31 var716 = var715.p;
                     AntiPhase var741 = this;
                     Config var742 = var741.q;
                     Object var743 = var742.getValue();
                     Number var744 = (Number)var743;
                     boolean var717 = var716.method1912(var744);
                     if (!var717) {
                        continue;
                     }
                     break;
                  }
               }

               BlockPos var14 = var13.getBlockPos();
               if (this.x.getValue()) {
                  ClientWorld var80 = MINECRAFTCLIENT.world;
                  BlockPos var380 = var14;
                  if (var80.getBlockState(var380).isReplaceable()) {
                     Item var470 = Items.SCAFFOLDING;
                     ScreenHotbarEnum var532 = this.config2.getValue();
                     Helper112 var83 = new Helper112(var470, var532);
                     Helper112 var15 = var83.getHelper1121969();
                     if (var15.isFlag84()) {
                        Direction var16 = Helper144.method2182(var14, 6.0);
                        Direction var17 = null;
                        boolean var18 = false;
                        if (var16 != null) {
                           var18 = true;
                        } else {
                           label248: {
                              BlockPos var685 = var14.down();
                              BlockPos var463 = var685;
                              Direction var352 = this.method932(var463);
                              var17 = var352;
                              if (var352 != null) {
                                 ClientWorld var354 = MINECRAFTCLIENT.world;
                                 BlockPos var464 = var685;
                                 if (var354.getBlockState(var464).getBlock() instanceof ScaffoldingBlock && !MINECRAFTCLIENT.player.isSneaking()) {
                                    var18 = true;
                                    break label248;
                                 }
                              }

                              if (MINECRAFTCLIENT.player.isSneaking()) {
                                 BlockPos var465 = var685;
                                 Direction var366 = this.method931(var465);
                                 var17 = var366;
                                 if (var366 != null) {
                                    ClientWorld var368 = MINECRAFTCLIENT.world;
                                    BlockPos var466 = var685;
                                    if (var368.getBlockState(var466).getBlock() instanceof ScaffoldingBlock) {
                                       var18 = true;
                                    }
                                 }
                              }
                           }
                        }

                        if (var18) {
                           Vec3d var684;
                           if (var16 != null) {
                              BlockPos var342 = var14;
                              Direction var456 = var16;
                              Vec3d var690 = var342.offset(var456).toCenterPos();
                              Direction var691 = var16.getOpposite();
                              Vec3d var347 = var690;
                              double var461 = var691.getOffsetX() * 0.5;
                              double var595 = var691.getOffsetY() * 0.5;
                              double var653 = var691.getOffsetZ() * 0.5;
                              var684 = var347.add(var461, var595, var653);
                           } else {
                              Vec3d var98 = var14.down().toCenterPos();
                              double var387 = var17.getOffsetX() * 0.5;
                              double var539 = var17.getOffsetY() * 0.5;
                              double var625 = var17.getOffsetZ() * 0.5;
                              var684 = var98.add(var387, var539, var625);
                           }

                           Vec3d var102 = MINECRAFTCLIENT.player.getEyePos();
                           Vec3d var389 = var684;
                           double var103 = var102.distanceTo(var389);
                           double var475 = this.config9.getValue();
                           if (var103 <= var475) {
                              int var686 = Managers.manager6.method77();
                              Helper112 var108 = var15;
                              int var390 = var686;
                              var108.setValue83(var390);
                              ClientWorld var110 = MINECRAFTCLIENT.world;
                              BlockPos var392 = var14.down();
                              if (var110.getBlockState(var392).getBlock() instanceof ScaffoldingBlock && var17 != null) {
                                 BlockPos var341 = var14.down();
                                 Direction var455 = var17;
                                 Hand var524 = Hand.MAIN_HAND;
                                 boolean var620 = this.u.getValue();
                                 Helper144.method2178(var341, var455, var524, true, var620);
                              } else {
                                 BlockPos var115 = var14;
                                 Hand var393 = Hand.MAIN_HAND;
                                 boolean var481 = this.u.getValue();
                                 Helper144.method2175(var115, var393, var481);
                              }

                              Helper112 var116 = var15;
                              int var394 = var686;
                              var116.setValue199(var394);
                              this.p.execute1919();
                           }
                        }
                     }
                  }
               }

               if (this.config13.getValue()) {
                  ClientWorld var125 = MINECRAFTCLIENT.world;
                  BlockPos var395 = var14;
                  if (var125.isAir(var395)) {
                     ItemFrameEntity var661;
                     label263: {
                        BlockPos var541 = var14;
                        Box var396 = new Box(var541);
                        var661 = this.method934(var396);
                        Helper112 var665;
                        if (!this.z.getValue()) {
                           if (var661 != null) {
                              break label263;
                           }

                           Predicate<ItemStack> var482 = AntiPhase::method499;
                           AntiPhase var542 = this;
                           Config var543 = var542.config2;
                           Object var544 = var543.getValue();
                           ScreenHotbarEnum var545 = (ScreenHotbarEnum)var544;
                           Helper112 var135 = new Helper112(var482, var545);
                           Helper112 var136 = var135.getHelper1121969();
                           var665 = var136;
                           Helper112 var137 = var665;
                           boolean var138 = var137.isFlag84();
                           if (!var138) {
                              break label263;
                           }
                        } else {
                           Predicate<ItemStack> var754 = AntiPhase::method499;
                           AntiPhase var762 = this;
                           Config var763 = var762.config2;
                           Object var764 = var763.getValue();
                           ScreenHotbarEnum var765 = (ScreenHotbarEnum)var764;
                           Helper112 var718 = new Helper112(var754, var765);
                           Helper112 var719 = var718.getHelper1121969();
                           var665 = var719;
                           Helper112 var720 = var665;
                           boolean var721 = var720.isFlag84();
                           if (!var721) {
                              break label263;
                           }
                        }

                        BlockPos var670 = var14.down();
                        Vec3d var675 = var670.toBottomCenterPos().add(0.0, 1.0, 0.0);
                        Vec3d var146 = MINECRAFTCLIENT.player.getEyePos();
                        Vec3d var399 = var675;
                        double var147 = var146.distanceTo(var399);
                        double var487 = this.config9.getValue();
                        if (var147 <= var487) {
                           ClientWorld var151 = MINECRAFTCLIENT.world;
                           BlockPos var400 = var670;
                           BlockState var680 = var151.getBlockState(var400);
                           BlockPos var153 = var670;
                           Direction var401 = Direction.UP;
                           if (Helper144.method1485(var153, var401) && !var680.isReplaceable()) {
                              BlockState var157 = var680;
                              BlockPos var402 = var670;
                              if (Helper144.method2101(var157, var402)) {
                                 if (MINECRAFTCLIENT.player.isSneaking()) {
                                    Manager6 var162 = Managers.manager6;
                                    int var163 = var162.method77();
                                    int var687 = var163;
                                    Helper112 var164 = var665;
                                    int var403 = var687;
                                    var164.setValue83(var403);
                                    BlockPos var165 = var670;
                                    Direction var404 = Direction.UP;
                                    Hand var489 = Hand.MAIN_HAND;
                                    boolean var548 = true;
                                    AntiPhase var6 = this;
                                    Config var597 = var6.u;
                                    Object var598 = var597.getValue();
                                    Boolean var599 = (Boolean)var598;
                                    boolean var600 = var599;
                                    Helper144.method2178(var165, var404, var489, var548, var600);
                                    Helper112 var166 = var665;
                                    int var405 = var687;
                                    var166.setValue199(var405);
                                    AntiPhase var167 = this;
                                    Interface31 var168 = var167.p;
                                    var168.execute1919();
                                 }
                              } else {
                                 Manager6 var722 = Managers.manager6;
                                 int var723 = var722.method77();
                                 int var782 = var723;
                                 Helper112 var724 = var665;
                                 int var745 = var782;
                                 var724.setValue83(var745);
                                 BlockPos var725 = var670;
                                 Direction var746 = Direction.UP;
                                 Hand var755 = Hand.MAIN_HAND;
                                 boolean var766 = true;
                                 AntiPhase var695 = this;
                                 Config var772 = var695.u;
                                 Object var773 = var772.getValue();
                                 Boolean var774 = (Boolean)var773;
                                 boolean var775 = var774;
                                 Helper144.method2178(var725, var746, var755, var766, var775);
                                 Helper112 var726 = var665;
                                 int var747 = var782;
                                 var726.setValue199(var747);
                                 AntiPhase var727 = this;
                                 Interface31 var728 = var727.p;
                                 var728.execute1919();
                              }
                           }
                        }
                     }

                     if (this.config14.getValue() && var661 != null && var661.getHeldItemStack().isEmpty()) {
                        Vec3d var180 = MINECRAFTCLIENT.player.getEyePos();
                        Box var407 = var661.getBoundingBox();
                        Vec3d var666 = Helper137.method1126(var180, var407);
                        Vec3d var184 = MINECRAFTCLIENT.player.getEyePos();
                        Vec3d var408 = var666;
                        double var185 = var184.distanceTo(var408);
                        double var494 = this.config10.getValue();
                        if (var185 <= var494) {
                           Item var496 = Items.OBSIDIAN;
                           ScreenHotbarEnum var552 = this.config2.getValue();
                           Helper112 var188 = new Helper112(var496, var552);
                           Helper112 var671 = var188.getHelper1121969();
                           if (var671.isFlag84()) {
                              int var676 = Managers.manager6.method77();
                              Helper112 var194 = var671;
                              int var409 = var676;
                              var194.setValue83(var409);
                              if (this.u.getValue()) {
                                 Helper110.setValue1445(var666);
                              }

                              if (MINECRAFTCLIENT.getNetworkHandler() != null) {
                                 ClientPlayNetworkHandler var204 = MINECRAFTCLIENT.getNetworkHandler();
                                 ItemFrameEntity var410 = var661;
                                 boolean var499 = MINECRAFTCLIENT.player.isSneaking();
                                 Hand var553 = Hand.MAIN_HAND;
                                 PlayerInteractEntityC2SPacket var411 = PlayerInteractEntityC2SPacket.interact(var410, var499, var553);
                                 var204.sendPacket(var411);
                              }

                              Helper112 var205 = var671;
                              int var412 = var676;
                              var205.setValue199(var412);
                              if (this.u.getValue()) {
                                 Helper110.execute52();
                              }

                              this.p.execute1919();
                           }
                        }
                     }
                  }
               }

               if (this.y.getValue()) {
                  ClientWorld var219 = MINECRAFTCLIENT.world;
                  BlockPos var413 = var14;
                  if (var219.isAir(var413)) {
                     BlockPos var554 = var14;
                     Box var414 = new Box(var554);
                     if (this.method933(var414) == null) {
                        Item var500 = Items.PAINTING;
                        ScreenHotbarEnum var558 = this.config2.getValue();
                        Helper112 var223 = new Helper112(var500, var558);
                        Helper112 var662 = var223.getHelper1121969();
                        if (var662.isFlag84()) {
                           Vec3d var416 = var13.getPos();
                           Direction var667 = this.method935(var416);
                           if (var667 != null) {
                              BlockPos var230 = var14;
                              Direction var417 = var667;
                              BlockPos var672 = var230.offset(var417);
                              Direction var677 = var667.getOpposite();
                              Vec3d var235 = var672.toCenterPos();
                              double var422 = var677.getOffsetX() * 0.5;
                              double var565 = var677.getOffsetY() * 0.5;
                              double var635 = var677.getOffsetZ() * 0.5;
                              Vec3d var681 = var235.add(var422, var565, var635);
                              Vec3d var239 = MINECRAFTCLIENT.player.getEyePos();
                              Vec3d var424 = var681;
                              double var240 = var239.distanceTo(var424);
                              double var505 = this.config9.getValue();
                              if (var240 <= var505) {
                                 int var688 = Managers.manager6.method77();
                                 Helper112 var245 = var662;
                                 int var425 = var688;
                                 var245.setValue83(var425);
                                 BlockPos var246 = var672;
                                 Direction var426 = var677;
                                 Hand var507 = Hand.MAIN_HAND;
                                 boolean var605 = this.u.getValue();
                                 Helper144.method2178(var246, var426, var507, true, var605);
                                 Helper112 var247 = var662;
                                 int var427 = var688;
                                 var247.setValue199(var427);
                                 this.p.execute1919();
                              }
                           }
                        }
                     }
                  }
               }

               if (this.w.getValue()) {
                  ClientWorld var256 = MINECRAFTCLIENT.world;
                  BlockPos var428 = var14;
                  label274:
                  if (var256.isAir(var428)) {
                     Helper112 var663;
                     if (this.v.getValue()) {
                        Manager16 var263 = Managers.manager16;
                        BlockPos var429 = var14;
                        if (var263.method708(var429)) {
                           break label274;
                        }

                        Item var508 = Items.FLINT_AND_STEEL;
                        AntiPhase var568 = this;
                        Config var569 = var568.config2;
                        Object var570 = var569.getValue();
                        ScreenHotbarEnum var571 = (ScreenHotbarEnum)var570;
                        Helper112 var265 = new Helper112(var508, var571);
                        Helper112 var266 = var265.getHelper1121969();
                        var663 = var266;
                        Helper112 var267 = var663;
                        boolean var268 = var267.isFlag84();
                        if (!var268) {
                           break label274;
                        }
                     } else {
                        Item var756 = Items.FLINT_AND_STEEL;
                        AntiPhase var767 = this;
                        Config var768 = var767.config2;
                        Object var769 = var768.getValue();
                        ScreenHotbarEnum var770 = (ScreenHotbarEnum)var769;
                        Helper112 var729 = new Helper112(var756, var770);
                        Helper112 var730 = var729.getHelper1121969();
                        var663 = var730;
                        Helper112 var731 = var663;
                        boolean var732 = var731.isFlag84();
                        if (!var732) {
                           break label274;
                        }
                     }

                     BlockPos var668 = var14.down();
                     Vec3d var673 = var668.toBottomCenterPos().add(0.0, 1.0, 0.0);
                     Vec3d var276 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var432 = var673;
                     double var277 = var276.distanceTo(var432);
                     double var513 = this.config9.getValue();
                     if (var277 <= var513) {
                        ClientWorld var281 = MINECRAFTCLIENT.world;
                        BlockPos var433 = var668;
                        BlockState var678 = var281.getBlockState(var433);
                        BlockPos var283 = var668;
                        Direction var434 = Direction.UP;
                        if (Helper144.method1485(var283, var434) && !var678.isReplaceable()) {
                           BlockState var287 = var678;
                           BlockPos var435 = var668;
                           if (Helper144.method2101(var287, var435)) {
                              if (MINECRAFTCLIENT.player.isSneaking()) {
                                 Manager6 var292 = Managers.manager6;
                                 int var293 = var292.method77();
                                 int var682 = var293;
                                 Helper112 var294 = var663;
                                 int var436 = var682;
                                 var294.setValue83(var436);
                                 BlockPos var295 = var668;
                                 Direction var437 = Direction.UP;
                                 Hand var515 = Hand.MAIN_HAND;
                                 boolean var574 = true;
                                 AntiPhase var606 = this;
                                 Config var607 = var606.u;
                                 Object var608 = var607.getValue();
                                 Boolean var609 = (Boolean)var608;
                                 boolean var610 = var609;
                                 Helper144.method2178(var295, var437, var515, var574, var610);
                                 Helper112 var296 = var663;
                                 int var438 = var682;
                                 var296.setValue199(var438);
                                 AntiPhase var297 = this;
                                 Interface31 var298 = var297.p;
                                 var298.execute1919();
                              }
                           } else {
                              Manager6 var733 = Managers.manager6;
                              int var734 = var733.method77();
                              int var781 = var734;
                              Helper112 var735 = var663;
                              int var748 = var781;
                              var735.setValue83(var748);
                              BlockPos var736 = var668;
                              Direction var749 = Direction.UP;
                              Hand var757 = Hand.MAIN_HAND;
                              boolean var771 = true;
                              AntiPhase var776 = this;
                              Config var777 = var776.u;
                              Object var778 = var777.getValue();
                              Boolean var779 = (Boolean)var778;
                              boolean var780 = var779;
                              Helper144.method2178(var736, var749, var757, var771, var780);
                              Helper112 var737 = var663;
                              int var750 = var781;
                              var737.setValue199(var750);
                              AntiPhase var738 = this;
                              Interface31 var739 = var738.p;
                              var739.execute1919();
                           }
                        }
                     }
                  }
               }

               if (this.config11.getValue()) {
                  Item var516 = Items.LADDER;
                  ScreenHotbarEnum var578 = this.config2.getValue();
                  Helper112 var304 = new Helper112(var516, var578);
                  Helper112 var664 = var304.getHelper1121969();
                  if (var664.isFlag84()) {
                     ClientWorld var309 = MINECRAFTCLIENT.world;
                     BlockPos var439 = var14;
                     if (var309.getBlockState(var439).isReplaceable()) {
                        Vec3d var441 = var13.getPos();
                        Direction var669 = this.method935(var441);
                        if (var669 != null) {
                           BlockPos var315 = var14;
                           Direction var442 = var669;
                           BlockPos var674 = var315.offset(var442);
                           Direction var679 = var669.getOpposite();
                           Vec3d var320 = var674.toCenterPos();
                           double var447 = var679.getOffsetX() * 0.5;
                           double var585 = var679.getOffsetY() * 0.5;
                           double var645 = var679.getOffsetZ() * 0.5;
                           Vec3d var683 = var320.add(var447, var585, var645);
                           Vec3d var324 = MINECRAFTCLIENT.player.getEyePos();
                           Vec3d var449 = var683;
                           double var325 = var324.distanceTo(var449);
                           double var521 = this.config9.getValue();
                           if (var325 <= var521) {
                              CopyOnWriteArrayList var328 = Helper144.COPYONWRITEARRAYLIST;
                              BlockPos var450 = var14;
                              boolean var329 = var328.add(var450);
                              PlaceEcho var689 = PlaceEcho.getPlaceEchoModule1726();
                              if (var689 != null) {
                                 PlaceEcho var332 = var689;
                                 BlockPos var451 = var14;
                                 var332.setValue943(var451);
                              }

                              int var20 = Managers.manager6.method77();
                              Helper112 var335 = var664;
                              int var452 = var20;
                              var335.setValue83(var452);
                              BlockPos var336 = var674;
                              Direction var453 = var679;
                              Hand var523 = Hand.MAIN_HAND;
                              boolean var615 = this.u.getValue();
                              Helper144.method2178(var336, var453, var523, true, var615);
                              Helper112 var337 = var664;
                              int var454 = var20;
                              var337.setValue199(var454);
                              this.p.execute1919();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Direction method931(BlockPos var1) {
      Direction var3 = Direction.UP;
      Direction var5;
      if (Helper144.method1485(var1, var3)) {
         var5 = Direction.UP;
      } else {
         var5 = null;
      }

      return var5;
   }

   private Direction method932(BlockPos var1) {
      Direction[] var4 = Direction.values();
      int var5 = var4.length;
      int var6 = 0;

      while (true) {
         int var11 = var6;
         int var3 = var5;
         if (var11 >= var3) {
            return null;
         }

         Direction[] var12 = var4;
         int var19 = var6;
         Direction var7 = var12[var19];
         Direction var14 = var7;
         Direction var20 = Direction.UP;
         if (var14 != var20) {
            Direction var21 = var7;
            if (Helper144.method1485(var1, var21)) {
               return var7;
            }

            var6++;
         } else {
            var6++;
         }
      }
   }

   private PaintingEntity method933(Box var1) {
      ClientWorld var8 = MINECRAFTCLIENT.world;
      Object var3 = null;

      for (Entity var7 : var8.getOtherEntities((Entity)var3, var1, AntiPhase::method937)) {
         if (!var7.isRemoved()) {
            Direction var19 = var7.getFacing();
            Direction var23 = Direction.UP;
            if (var19 == var23) {
               return (PaintingEntity)var7;
            }
         }
      }

      return null;
   }

   private ItemFrameEntity method934(Box var1) {
      ClientWorld var8 = MINECRAFTCLIENT.world;
      Object var3 = null;

      for (Entity var7 : var8.getOtherEntities((Entity)var3, var1, AntiPhase::method936)) {
         if (!var7.isRemoved()) {
            Direction var20 = var7.getFacing();
            Direction var23 = Direction.UP;
            if (var20 == var23) {
               return (ItemFrameEntity)var7;
            }
         }
      }

      return null;
   }

   boolean method576(Entity var1) {
      ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
      if (!var1.equals(var37)) {
         Entity var39 = MINECRAFTCLIENT.cameraEntity;
         if (var1.equals(var39)) {
            return false;
         }

         if (var1 instanceof LivingEntity) {
            if (((LivingEntity)var1).isDead()) {
               return false;
            }

            Entity var15 = var1;
            boolean var16 = var15.isAlive();
            if (!var16) {
               return false;
            }
         } else {
            Entity var51 = var1;
            boolean var52 = var51.isAlive();
            if (!var52) {
               return false;
            }
         }

         Vec3d var20 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var41 = var1.getPos();
         double var21 = var20.distanceTo(var41);
         double var48 = this.config8.getValue().floatValue();
         if (var21 > var48) {
            return false;
         } else if (!(var1 instanceof PlayerEntity var50)) {
            return false;
         } else {
            if (var50.isCreative()) {
               return false;
            }

            MsgManager var31 = Managers.msgManager;
            Text var43 = var50.getName();
            boolean var33;
            if (!var31.method567(var43)) {
               var33 = true;
            } else {
               var33 = false;
            }

            return var33;
         }
      } else {
         return false;
      }
   }

   private Direction method935(Vec3d var1) {
      double var93 = var1.getX();
      double var98 = var1.getY();
      double var105 = var1.getZ();
      Mutable var2 = new Mutable(var93, var98, var105);
      Mutable var9 = var2;
      Vec3d var10 = var9.toBottomCenterPos();
      double var11 = 1.7976931348623157E308;
      Direction var13 = null;
      Direction[] var14 = Direction.values();
      int var15 = var14.length;
      int var16 = 0;

      while (true) {
         int var31 = var16;
         int var75 = var15;
         if (var31 >= var75) {
            return var13;
         }

         Direction[] var32 = var14;
         int var76 = var16;
         Direction var17 = var32[var76];
         Direction var34 = var17;
         Direction var77 = Direction.UP;
         if (var34 != var77) {
            Direction var35 = var17;
            Direction var78 = Direction.DOWN;
            if (var35 != var78) {
               Mutable var36 = var9;
               Direction var79 = var17;
               BlockPos var18 = var36.offset(var79);
               BlockPos var38 = var18;
               Direction var81 = var17.getOpposite();
               label40:
               if (Helper144.method1485(var38, var81)) {
                  if (this.config12.getValue()) {
                     ClientWorld var71 = MINECRAFTCLIENT.world;
                     BlockPos var92 = var18;
                     if (!Helper125.method940(var71.getBlockState(var92))) {
                        break label40;
                     }
                  } else {
                     ClientWorld var46 = MINECRAFTCLIENT.world;
                     BlockPos var82 = var18;
                     BlockState var19 = var46.getBlockState(var82);
                     if (var19.isReplaceable()) {
                        break label40;
                     }

                     BlockState var50 = var19;
                     BlockPos var83 = var18;
                     if (Helper144.method2101(var50, var83) && !MINECRAFTCLIENT.player.isSneaking()) {
                        break label40;
                     }
                  }

                  Direction var55 = var17;
                  Mutable var84 = var9;
                  Box var108 = method930(var55, var84);
                  if (var108 != null && !method180(var108)) {
                     Vec3d var60 = var10;
                     double var89 = var17.getOffsetX() * 0.4F;
                     double var103 = var17.getOffsetZ() * 0.4F;
                     double var20 = var60.add(var89, 0.0, var103).distanceTo(var1);
                     double var64 = var20;
                     double var96 = var11;
                     if (var64 < var96) {
                        var11 = var20;
                        var13 = var17;
                     }
                  }
               }
            }
         }

         var16++;
      }
   }

   static boolean method936(Entity var0) {
      return var0 instanceof ItemFrameEntity;
   }

   static boolean method937(Entity var0) {
      return var0 instanceof PaintingEntity;
   }

   static boolean method499(ItemStack var0) {
      return var0.getItem() instanceof ItemFrameItem;
   }

   static boolean method938(Entity var0) {
      boolean var3;
      if (!var0.isSpectator()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
