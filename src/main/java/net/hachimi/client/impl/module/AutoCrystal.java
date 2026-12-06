package net.hachimi.client.impl.module;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.awt.Color;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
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
import net.hachimi.client.api.enums.FULLSEMIEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.NATIVEPROTOCOLEnum;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;
import net.hachimi.client.api.enums.NONEPLACEEnum;
import net.hachimi.client.api.enums.NORMALSILENTEnum;
import net.hachimi.client.api.enums.NORMALSTRICTEnum;
import net.hachimi.client.api.enums.NoneBypassEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.PLACEBREAKEnum;
import net.hachimi.client.api.enums.SLIDERFADEEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.model.Data14;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientEvent22;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.ClientWorldAddEntityEvent;
import net.hachimi.client.impl.event.MinecraftClient2RunEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager13;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.AddFirstHelper;
import net.hachimi.client.util.ErrorInHashHelper2;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper100;
import net.hachimi.client.util.Helper103;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper53;
import net.hachimi.client.util.Helper54;
import net.hachimi.client.util.Helper88;
import net.hachimi.client.util.Helper91;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.PredictHelper;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.EndCrystalItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;

public class AutoCrystal extends BlockPlacer {
   private static final Box BOX;
   private static AutoCrystal autoCrystalModule;
   public final Interface31 interface31;
   public final Map<BlockPos, Animation> map;
   private final Helper98 helper98;
   private final Interface31 interface311;
   private final Interface31 interface312;
   private final Interface31 interface313;
   private final Deque<Long> deque;
   private final Map<Integer, Long> map4;
   private final Map<BlockPos, Long> map5;
   private final ErrorInHashHelper2 errorInHashHelper2;
   private final Map<Integer, Integer> z;
   private final ExecutorService y;
   public BlockPos x;
   public double w;
   public double v;
   public float u;
   Config<PLACEBREAKEnum> t;
   Config<Boolean> s;
   Config<Float> r;
   Config<Float> q;
   Config<Float> p;
   Config<NORMALSILENTEnum> o;
   Config<ScreenHotbarEnum> n;
   Config<NATIVEPROTOCOLEnum> m;
   Config<NORMALSTRICTEnum> l;
   Config<Boolean> k;
   Config<Float> j;
   Config<Float> i;
   Config<NormalPacketEnum6> h;
   Config<Boolean> g;
   Config<Float> f;
   Config<Boolean> e;
   Config<Float> d;
   Config<Float> c;
   Config<Integer> b;
   Config<Float> a;
   Config<Boolean> config6;
   Config<Float> config7;
   Config<Float> config8;
   Config<Integer> config9;
   Config<Float> config10;
   Config<Float> config11;
   Config<NormalPacketEnum6> config12;
   Config<NONEPLACEEnum> config13;
   Config<FULLSEMIEnum> config14;
   Config<Integer> config15;
   Config<Boolean> config16;
   Config<Boolean> config17;
   Config<Float> config18;
   Config<NoneBypassEnum> config19;
   Config<Boolean> config20;
   Config<Boolean> config21;
   Config<Boolean> config22;
   Config<Boolean> config23;
   Config<Float> config24;
   Config<Double> config25;
   Config<Boolean> config26;
   Config<Boolean> config27;
   Config<Float> config28;
   Config<Boolean> config29;
   Config<Float> config30;
   Config<Boolean> config31;
   Config<Float> config32;
   Config<Float> config33;
   Config<Float> config34;
   Config<Boolean> config35;
   Config<Float> config36;
   Config<Boolean> config37;
   Config<Boolean> config38;
   Config<Boolean> config39;
   Config<Float> config40;
   Config<Boolean> config41;
   Config<Boolean> config42;
   Config<Boolean> config43;
   Config<Boolean> config44;
   Config<Boolean> config45;
   Config<Boolean> config46;
   Config<Integer> config47;
   Config<Boolean> config48;
   Config<Boolean> config49;
   Config<Boolean> config50;
   Config<Boolean> config51;
   Config<Boolean> config52;
   Config<Boolean> config53;
   Config<Boolean> config54;
   Config<Boolean> config55;
   Config<Integer> config56;
   Config<Float> config57;
   Config<ScreenHotbarEnum> config58;
   public Config<SLIDERFADEEnum> config59;
   public Config<LinesSidesEnum> config60;
   public Config<Color> config61;
   public Config<Color> config62;
   Config<Float> config63;
   public Config<Boolean> config64;
   public Config<Double> config65;
   public Config<Double> config66;
   public Config<Double> config67;
   public Config<Integer> config68;
   public Config<Boolean> config69;
   public Config<Boolean> config70;
   public Config<Boolean> config71;
   Config<Boolean> config72;
   Config<Boolean> config73;
   Config<Boolean> config74;
   Config<Boolean> config75;
   Config<Boolean> config76;
   Helper112 helper112;
   private Data14 data14;
   private Data14 data1477;
   private Vec3d vec3d;
   private boolean flag;
   private boolean flag78;

   public AutoCrystal() {
      super("AutoCrystal", "Attacks entities with end crystals", COMBATMISCEnum.COMBAT, 750);
      Helper98 var120 = new Helper98();
      this.interface31 = var120;
      HashMap var121 = new HashMap();
      this.map = var121;
      Helper98 var122 = new Helper98();
      this.helper98 = var122;
      Helper98 var123 = new Helper98();
      this.interface311 = var123;
      Helper98 var124 = new Helper98();
      this.interface312 = var124;
      Helper100 var125 = new Helper100();
      this.interface313 = var125;
      AddFirstHelper var126 = new AddFirstHelper(20);
      this.deque = var126;
      ConcurrentHashMap var127 = new ConcurrentHashMap();
      Map var128 = Collections.synchronizedMap(var127);
      this.map4 = var128;
      ConcurrentHashMap var129 = new ConcurrentHashMap();
      Map var130 = Collections.synchronizedMap(var129);
      this.map5 = var130;
      ErrorInHashHelper2 var131 = new ErrorInHashHelper2();
      this.errorInHashHelper2 = var131;
      ConcurrentHashMap var132 = new ConcurrentHashMap();
      this.z = var132;
      ExecutorService var133 = Executors.newSingleThreadExecutor();
      this.y = var133;
      PLACEBREAKEnum var872 = PLACEBREAKEnum.PLACE;
      PLACEBREAKEnum[] var1225 = PLACEBREAKEnum.values();
      EnumConfig var322 = new EnumConfig<>("Page", "The pages", var872, var1225);
      Config var135 = this.register(var322);
      this.t = var135;
      Boolean var876 = true;
      BooleanConfig var323 = new BooleanConfig(
         "Place",
         "Places crystals to damage enemies. Place settings will only function if this setting is enabled",
         var876,
         () -> this.t.getValue().isFlag1091()
      );
      Config var137 = this.register(var323);
      this.s = var137;
      Float var880 = 0.0F;
      Float var1231 = 100.0F;
      Float var1488 = 1000.0F;
      NumberConfig var324 = new NumberConfig<>("PlaceDelay", "Delay to place crystals", var880, var1231, var1488, () -> this.t.getValue().isFlag1091());
      Config var139 = this.register(var324);
      this.r = var139;
      Float var884 = 0.1F;
      Float var1234 = 4.0F;
      Float var1490 = 6.0F;
      NumberConfig var325 = new NumberConfig<>("PlaceRange", "Range to place crystals", var884, var1234, var1490, () -> this.t.getValue().isFlag1091());
      Config var141 = this.register(var325);
      this.q = var141;
      Float var888 = 0.1F;
      Float var1237 = 4.0F;
      Float var1492 = 6.0F;
      NumberConfig var326 = new NumberConfig<>(
         "PlaceWallRange", "Range to place crystals through walls", var888, var1237, var1492, () -> this.t.getValue().isFlag1091()
      );
      Config var143 = this.register(var326);
      this.p = var143;
      NORMALSILENTEnum var891 = NORMALSILENTEnum.OFF;
      NORMALSILENTEnum[] var1239 = NORMALSILENTEnum.values();
      EnumConfig var327 = new EnumConfig<>(
         "Swap", "Swaps to an end crystal before placing if the player is not holding one", var891, var1239, () -> this.t.getValue().isFlag1091()
      );
      Config var145 = this.register(var327);
      this.o = var145;
      ScreenHotbarEnum var894 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var1241 = ScreenHotbarEnum.values();
      EnumConfig var328 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var894, var1241, () -> {
         Object var4 = this.o.getValue();
         NORMALSILENTEnum var2 = NORMALSILENTEnum.OFF;
         boolean var10;
         if (var4 != var2) {
            if (this.t.getValue().isFlag1091()) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var147 = this.register(var328);
      this.n = var147;
      NATIVEPROTOCOLEnum var897 = NATIVEPROTOCOLEnum.NATIVE;
      NATIVEPROTOCOLEnum[] var1243 = NATIVEPROTOCOLEnum.values();
      EnumConfig var329 = new EnumConfig<>("Placements", "Version standard for placing end crystals", var897, var1243, () -> this.t.getValue().isFlag1091());
      Config var149 = this.register(var329);
      this.m = var149;
      NORMALSTRICTEnum var900 = NORMALSTRICTEnum.NONE;
      NORMALSTRICTEnum[] var1245 = NORMALSTRICTEnum.values();
      EnumConfig var330 = new EnumConfig<>("Sequential", "Places a crystal after spawn", var900, var1245, () -> this.t.getValue().isFlag1091());
      Config var151 = this.register(var330);
      this.l = var151;
      Boolean var904 = false;
      BooleanConfig var331 = new BooleanConfig("ForcePlace", "Allow min damage", var904, () -> this.t.getValue().isFlag1091());
      Config var153 = this.register(var331);
      this.k = var153;
      Float var908 = 0.1F;
      Float var1251 = 4.0F;
      Float var1502 = 36.0F;
      NumberConfig var332 = new NumberConfig<>("MinHealth", "If target's health lower than this", var908, var1251, var1502, () -> {
         boolean var12;
         if (this.k.getValue()) {
            if (this.t.getValue().isFlag1091()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var155 = this.register(var332);
      this.j = var155;
      Float var912 = 0.1F;
      Float var1254 = 2.0F;
      Float var1504 = 36.0F;
      NumberConfig var333 = new NumberConfig<>("ForceDamage", "Turned to this", var912, var1254, var1504, () -> {
         boolean var12;
         if (this.k.getValue()) {
            if (this.t.getValue().isFlag1091()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var157 = this.register(var333);
      this.i = var157;
      NormalPacketEnum6 var915 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var1256 = NormalPacketEnum6.values();
      EnumConfig var334 = new EnumConfig<>("PlaceSwing", "Swing side for place crystal", var915, var1256, () -> this.t.getValue().isFlag1091());
      Config var159 = this.register(var334);
      this.h = var159;
      Boolean var919 = false;
      BooleanConfig var335 = new BooleanConfig("Instant", "Instantly attacks crystals when they spawn", var919, () -> this.t.getValue().isFlag1092());
      Config var161 = this.register(var335);
      this.g = var161;
      Float var923 = 0.0F;
      Float var1262 = 50.0F;
      Float var1508 = 1000.0F;
      NumberConfig var336 = new NumberConfig<>("InstantDelay", "Delay to break crystals", var923, var1262, var1508, () -> this.t.getValue().isFlag1092());
      Config var163 = this.register(var336);
      this.f = var163;
      Boolean var927 = true;
      BooleanConfig var337 = new BooleanConfig("Inhibit", "Prevents excessive attacks", var927, () -> this.t.getValue().isFlag1092());
      Config var165 = this.register(var337);
      this.e = var165;
      Float var931 = 0.0F;
      Float var1268 = 50.0F;
      Float var1510 = 1000.0F;
      NumberConfig var338 = new NumberConfig<>("BreakDelay", "Delay to break crystals", var931, var1268, var1510, () -> this.t.getValue().isFlag1092());
      Config var167 = this.register(var338);
      this.d = var167;
      Float var935 = 0.0F;
      Float var1271 = 0.0F;
      Float var1512 = 5.0F;
      NumberConfig var339 = new NumberConfig<>("AttackDelay", "Added delays", var935, var1271, var1512, () -> this.t.getValue().isFlag1092());
      Config var169 = this.register(var339);
      this.c = var169;
      Integer var939 = 0;
      Integer var1274 = 0;
      Integer var1514 = 3;
      NumberConfig var340 = new NumberConfig<>("AttackFactor", "Factor of attack delay", var939, var1274, var1514, () -> {
         boolean var13;
         if (this.c.getValue() > 0.0F && this.t.getValue().isFlag1092()) {
            var13 = true;
         } else {
            var13 = false;
         }

         return var13;
      });
      Config var171 = this.register(var340);
      this.b = var171;
      Float var943 = 0.5F;
      Float var1277 = 1.5F;
      Float var1516 = 20.0F;
      NumberConfig var341 = new NumberConfig<>(
         "AttackLimit", "The number of attacks before considering a crystal unbreakable", var943, var1277, var1516, () -> this.t.getValue().isFlag1092()
      );
      Config var173 = this.register(var341);
      this.a = var173;
      Boolean var947 = false;
      BooleanConfig var342 = new BooleanConfig("Timeout", "Uses attack latency to calculate break delays", var947, () -> this.t.getValue().isFlag1092());
      Config var175 = this.register(var342);
      this.config6 = var175;
      Float var951 = 0.0F;
      Float var1283 = 3.0F;
      Float var1518 = 10.0F;
      NumberConfig var343 = new NumberConfig<>(
         "BreakTimeout", "Time after waiting for the average break time before considering a crystal attack failed", var951, var1283, var1518, () -> {
            boolean var12;
            if (this.config6.getValue() && this.t.getValue().isFlag1092()) {
               var12 = true;
            } else {
               var12 = false;
            }

            return var12;
         }
      );
      Config var177 = this.register(var343);
      this.config7 = var177;
      Float var955 = 0.0F;
      Float var1286 = 5.0F;
      Float var1520 = 20.0F;
      NumberConfig var344 = new NumberConfig<>("MinTimeout", "Minimum time before considering a crystal break/place failed", var955, var1286, var1520, () -> {
         boolean var11;
         if (this.config6.getValue() && this.t.getValue().isFlag1092()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var179 = this.register(var344);
      this.config8 = var179;
      Integer var959 = 0;
      Integer var1289 = 0;
      Integer var1522 = 10;
      NumberConfig var345 = new NumberConfig<>(
         "TicksExisted", "Minimum ticks alive to consider crystals for attack", var959, var1289, var1522, () -> this.t.getValue().isFlag1092()
      );
      Config var181 = this.register(var345);
      this.config9 = var181;
      Float var963 = 0.1F;
      Float var1292 = 4.0F;
      Float var1524 = 6.0F;
      NumberConfig var346 = new NumberConfig<>("BreakRange", "Range to break crystals", var963, var1292, var1524, () -> this.t.getValue().isFlag1092());
      Config var183 = this.register(var346);
      this.config10 = var183;
      Float var967 = 0.1F;
      Float var1295 = 4.0F;
      Float var1526 = 6.0F;
      NumberConfig var347 = new NumberConfig<>(
         "BreakWallRange", "Range to break crystals through walls", var967, var1295, var1526, () -> this.t.getValue().isFlag1092()
      );
      Config var185 = this.register(var347);
      this.config11 = var185;
      NormalPacketEnum6 var970 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var1297 = NormalPacketEnum6.values();
      EnumConfig var348 = new EnumConfig<>("BreakSwing", "Swing side for attack crystal", var970, var1297, () -> this.t.getValue().isFlag1092());
      Config var187 = this.register(var348);
      this.config12 = var187;
      NONEPLACEEnum var973 = NONEPLACEEnum.NORMAL;
      NONEPLACEEnum[] var1299 = NONEPLACEEnum.values();
      EnumConfig var349 = new EnumConfig<>("Rotate", "Rotate before placing and breaking", var973, var1299, () -> this.t.getValue().isFlag1093());
      Config var189 = this.register(var349);
      this.config13 = var189;
      FULLSEMIEnum var976 = FULLSEMIEnum.OFF;
      FULLSEMIEnum[] var1301 = FULLSEMIEnum.values();
      EnumConfig var350 = new EnumConfig<>("YawStep", "Rotates yaw over multiple ticks to prevent certain rotation flags in NCP", var976, var1301, () -> {
         label27: {
            if (!this.config13.getValue().isFlag84()) {
               Object var9 = this.config13.getValue();
               NONEPLACEEnum var2 = NONEPLACEEnum.GRIM;
               if (var9 != var2) {
                  boolean var15 = false;
                  return var15;
               }

               AutoCrystal var10 = this;
               Config var11 = var10.t;
               Object var12 = var11.getValue();
               PLACEBREAKEnum var13 = (PLACEBREAKEnum)var12;
               boolean var14 = var13.isFlag1093();
               if (var14) {
                  break label27;
               }
            } else {
               AutoCrystal var16 = this;
               Config var17 = var16.t;
               Object var18 = var17.getValue();
               PLACEBREAKEnum var19 = (PLACEBREAKEnum)var18;
               boolean var20 = var19.isFlag1093();
               if (var20) {
                  break label27;
               }
            }

            boolean var21 = false;
            return var21;
         }

         boolean var22 = true;
         return var22;
      });
      Config var191 = this.register(var350);
      this.config14 = var191;
      Integer var980 = 1;
      Integer var1304 = 180;
      Integer var1534 = 180;
      NONEDEFAULTEnum var1612 = NONEDEFAULTEnum.DEGREES;
      NumberConfig var351 = new NumberConfig<>("YawStep-Limit", "Maximum yaw rotation in degrees for one tick", var980, var1304, var1534, var1612, () -> {
         label22: {
            if (!this.config13.getValue().isFlag84()) {
               Object var9 = this.config13.getValue();
               NONEPLACEEnum var2 = NONEPLACEEnum.GRIM;
               if (var9 != var2) {
                  boolean var18 = false;
                  return var18;
               }

               AutoCrystal var10 = this;
               Config var11 = var10.config14;
               Object var12 = var11.getValue();
               FULLSEMIEnum var20 = FULLSEMIEnum.OFF;
               if (var12 == var20) {
                  break label22;
               }
            } else {
               AutoCrystal var21 = this;
               Config var22 = var21.config14;
               Object var23 = var22.getValue();
               FULLSEMIEnum var24 = FULLSEMIEnum.OFF;
               if (var23 == var24) {
                  break label22;
               }
            }

            if (this.t.getValue().isFlag1093()) {
               boolean var25 = true;
               return var25;
            }
         }

         boolean var26 = false;
         return var26;
      });
      Config var193 = this.register(var351);
      this.config15 = var193;
      Boolean var984 = false;
      BooleanConfig var352 = new BooleanConfig("WhileUsing", "Allows actions while using items", var984, () -> this.t.getValue().isFlag1094());
      Config var195 = this.register(var352);
      this.config16 = var195;
      Boolean var988 = true;
      BooleanConfig var353 = new BooleanConfig("WhileMining", "Allows attacking while mining blocks", var988, () -> this.t.getValue().isFlag1094());
      Config var197 = this.register(var353);
      this.config17 = var197;
      Float var992 = 0.0F;
      Float var1313 = 0.0F;
      Float var1536 = 10.0F;
      NumberConfig var354 = new NumberConfig<>(
         "SwapPenalty", "Delay for attacking after swapping items which prevents NCP flags", var992, var1313, var1536, () -> this.t.getValue().isFlag1094()
      );
      Config var199 = this.register(var354);
      this.config18 = var199;
      NoneBypassEnum var995 = NoneBypassEnum.None;
      NoneBypassEnum[] var1315 = NoneBypassEnum.values();
      EnumConfig var355 = new EnumConfig<>("ShieldMode", "How to consider shields", var995, var1315, () -> this.t.getValue().isFlag1094());
      Config var201 = this.register(var355);
      this.config19 = var201;
      Boolean var999 = false;
      BooleanConfig var356 = new BooleanConfig("SurroundFucker", "That seems to be effective, right?", var999, () -> this.t.getValue().isFlag1094());
      Config var203 = this.register(var356);
      this.config20 = var203;
      Boolean var1003 = false;
      BooleanConfig var357 = new BooleanConfig(
         "AntiSurround",
         "Places on mining blocks that when broken, can be placed on to damage enemies. Instantly destroys items spawned from breaking block and allows faster placing",
         var1003,
         () -> this.t.getValue().isFlag1094()
      );
      Config var205 = this.register(var357);
      this.config21 = var205;
      Boolean var1007 = false;
      BooleanConfig var358 = new BooleanConfig("PrePlacement", "Places on surrounding blocks to block place", var1007, () -> this.t.getValue().isFlag1094());
      Config var207 = this.register(var358);
      this.config22 = var207;
      Boolean var1011 = false;
      BooleanConfig var359 = new BooleanConfig("CevBomber", "Places on mining blocks", var1011, () -> this.t.getValue().isFlag1094());
      Config var209 = this.register(var359);
      this.config23 = var209;
      Float var1015 = 1.0F;
      Float var1330 = 8.0F;
      Float var1540 = 10.0F;
      NumberConfig var360 = new NumberConfig<>("CevDamage", "Minimum damage", var1015, var1330, var1540, () -> this.t.getValue().isFlag1094());
      Config var211 = this.register(var360);
      this.config24 = var211;
      Double var1020 = 0.0;
      Double var1334 = 80.0;
      Double var1543 = 100.0;
      NumberConfig var361 = new NumberConfig<>("MiningProgress", "The progress of mining", var1020, var1334, var1543, () -> this.t.getValue().isFlag1094());
      Config var213 = this.register(var361);
      this.config25 = var213;
      Boolean var1024 = false;
      BooleanConfig var362 = new BooleanConfig("ResetCrystal", "Attack blocker crystal", var1024, () -> this.t.getValue().isFlag1094());
      Config var215 = this.register(var362);
      this.config26 = var215;
      Boolean var1028 = true;
      BooleanConfig var363 = new BooleanConfig("ArmorBreaker", "Attempts to break enemy armor with crystals", var1028, () -> this.t.getValue().isFlag1094());
      Config var217 = this.register(var363);
      this.config27 = var217;
      Float var1032 = 1.0F;
      Float var1343 = 5.0F;
      Float var1545 = 20.0F;
      NONEDEFAULTEnum var1619 = NONEDEFAULTEnum.PERCENT;
      NumberConfig var364 = new NumberConfig<>(
         "ArmorScale", "Armor damage scale before attempting to break enemy armor with crystals", var1032, var1343, var1545, var1619, () -> {
            boolean var11;
            if (this.config27.getValue()) {
               if (this.t.getValue().isFlag1094()) {
                  var11 = true;
               } else {
                  var11 = false;
               }
            } else {
               var11 = false;
            }

            return var11;
         }
      );
      Config var219 = this.register(var364);
      this.config28 = var219;
      Boolean var1036 = true;
      BooleanConfig var365 = new BooleanConfig("Asynchronous", "Performs calculations on separate threads", var1036, () -> this.t.getValue().isFlag1095());
      Config var221 = this.register(var365);
      this.config29 = var221;
      Float var1040 = 1.0F;
      Float var1349 = 10.0F;
      Float var1547 = 13.0F;
      NumberConfig var366 = new NumberConfig<>(
         "EnemyRange", "Range to search for potential enemies", var1040, var1349, var1547, () -> this.t.getValue().isFlag1095()
      );
      Config var223 = this.register(var366);
      this.config30 = var223;
      Boolean var1044 = false;
      BooleanConfig var367 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var1044, () -> this.t.getValue().isFlag1095());
      Config var225 = this.register(var367);
      this.config31 = var225;
      Float var1048 = 1.0F;
      Float var1355 = 4.0F;
      Float var1549 = 10.0F;
      NumberConfig var368 = new NumberConfig<>(
         "MinDamage",
         "Minimum damage required to consider attacking or placing an end crystal",
         var1048,
         var1355,
         var1549,
         () -> this.t.getValue().isFlag1095()
      );
      Config var227 = this.register(var368);
      this.config32 = var227;
      Float var1052 = 4.0F;
      Float var1358 = 12.0F;
      Float var1551 = 20.0F;
      NumberConfig var369 = new NumberConfig<>("MaxLocalDamage", "The maximum player damage", var1052, var1358, var1551, () -> this.t.getValue().isFlag1095());
      Config var229 = this.register(var369);
      this.config33 = var229;
      Float var1056 = 0.1F;
      Float var1361 = 1.2F;
      Float var1553 = 2.0F;
      NumberConfig var370 = new NumberConfig<>("DamageRatio", "Max self damage ratio", var1056, var1361, var1553, () -> this.t.getValue().isFlag1095());
      Config var231 = this.register(var370);
      this.config34 = var231;
      Boolean var1060 = false;
      BooleanConfig var371 = new BooleanConfig(
         "Instant-Calc",
         "Calculates a crystal when it spawns and attacks if it meets MINIMUM requirements, this will result in non-ideal crystal attacks",
         var1060,
         () -> this.t.getValue().isFlag1095()
      );
      Config var233 = this.register(var371);
      this.config35 = var233;
      Float var1064 = 1.0F;
      Float var1367 = 6.0F;
      Float var1555 = 10.0F;
      NumberConfig var372 = new NumberConfig<>(
         "InstantDamage", "Minimum damage to attack crystals instantly", var1064, var1367, var1555, () -> this.t.getValue().isFlag1095()
      );
      Config var235 = this.register(var372);
      this.config36 = var235;
      Boolean var1068 = true;
      BooleanConfig var373 = new BooleanConfig(
         "InstantMax",
         "Attacks crystals instantly if they exceed the previous max attack damage (Note: This is still not a perfect check because the next tick could have better damages)",
         var1068,
         () -> this.t.getValue().isFlag1095()
      );
      Config var237 = this.register(var373);
      this.config37 = var237;
      Boolean var1072 = false;
      BooleanConfig var374 = new BooleanConfig("IgnoreItem", "Attempts to replace crystals in surrounds", var1072, () -> this.t.getValue().isFlag1095());
      Config var239 = this.register(var374);
      this.config38 = var239;
      Boolean var1076 = false;
      BooleanConfig var375 = new BooleanConfig("AssumeBestArmor", "Assumes Prot 0 armor is max armor", var1076, () -> this.t.getValue().isFlag1095());
      Config var241 = this.register(var375);
      this.config39 = var241;
      Float var1080 = 0.0F;
      Float var1379 = 1.5F;
      Float var1557 = 4.0F;
      NumberConfig var376 = new NumberConfig<>(
         "LethalMultiplier",
         "If we can kill an enemy with this many crystals, disregard damage values",
         var1080,
         var1379,
         var1557,
         () -> this.t.getValue().isFlag1095()
      );
      Config var243 = this.register(var376);
      this.config40 = var243;
      Boolean var1084 = false;
      BooleanConfig var377 = new BooleanConfig(
         "Lethal-Totem", "Predicts totems and places crystals to instantly double pop and kill the target", var1084, () -> this.t.getValue().isFlag1095()
      );
      Config var245 = this.register(var377);
      this.config41 = var245;
      Boolean var1088 = false;
      BooleanConfig var378 = new BooleanConfig(
         "Lethal-DamageTick", "Places lethal crystals only on ticks where they damage entities", var1088, () -> this.t.getValue().isFlag1095()
      );
      Config var247 = this.register(var378);
      this.config42 = var247;
      Boolean var1092 = true;
      BooleanConfig var379 = new BooleanConfig(
         "Safety", "Accounts for total player safety when attacking and placing crystals", var1092, () -> this.t.getValue().isFlag1095()
      );
      Config var249 = this.register(var379);
      this.config43 = var249;
      Boolean var1096 = false;
      BooleanConfig var380 = new BooleanConfig(
         "SafetyOverride", "Overrides the safety checks if the crystal will kill an enemy", var1096, () -> this.t.getValue().isFlag1095()
      );
      Config var251 = this.register(var380);
      this.config44 = var251;
      Boolean var1100 = false;
      BooleanConfig var381 = new BooleanConfig(
         "BlockDestruction", "Accounts for explosion block destruction when calculating damages", var1100, () -> this.t.getValue().isFlag1095()
      );
      Config var253 = this.register(var381);
      this.config45 = var253;
      Boolean var1104 = false;
      BooleanConfig var382 = new BooleanConfig(
         "SelfExtrapolate", "Accounts for motion when calculating self damage", var1104, () -> this.t.getValue().isFlag1095()
      );
      Config var255 = this.register(var382);
      this.config46 = var255;
      Integer var1108 = 0;
      Integer var1400 = 0;
      Integer var1559 = 10;
      NumberConfig var383 = new NumberConfig<>(
         "ExtrapolationTicks",
         "Accounts for motion when calculating enemy positions, not fully accurate",
         var1108,
         var1400,
         var1559,
         () -> this.t.getValue().isFlag1095()
      );
      Config var257 = this.register(var383);
      this.config47 = var257;
      Boolean var1112 = true;
      BooleanConfig var384 = new BooleanConfig("Players", "Target players", var1112, () -> this.t.getValue().isFlag1095());
      Config var259 = this.register(var384);
      this.config48 = var259;
      Boolean var1116 = false;
      BooleanConfig var385 = new BooleanConfig("Monsters", "Target monsters", var1116, () -> this.t.getValue().isFlag1095());
      Config var261 = this.register(var385);
      this.config49 = var261;
      Boolean var1120 = false;
      BooleanConfig var386 = new BooleanConfig("Neutrals", "Target neutrals", var1120, () -> this.t.getValue().isFlag1095());
      Config var263 = this.register(var386);
      this.config50 = var263;
      Boolean var1124 = false;
      BooleanConfig var387 = new BooleanConfig("Animals", "Target animals", var1124, () -> this.t.getValue().isFlag1095());
      Config var265 = this.register(var387);
      this.config51 = var265;
      Boolean var1128 = false;
      BooleanConfig var388 = new BooleanConfig("Shulkers", "Target shulker boxes", var1128, () -> this.t.getValue().isFlag1095());
      Config var267 = this.register(var388);
      this.config52 = var267;
      Boolean var1132 = false;
      BooleanConfig var389 = new BooleanConfig("Support", "Auto place of crystal base(obsidian)", var1132, () -> this.t.getValue().isFlag1096());
      Config var269 = this.register(var389);
      this.config53 = var269;
      Boolean var1136 = false;
      BooleanConfig var390 = new BooleanConfig("Base-Rotate", "Place block with rotation", var1136, () -> this.t.getValue().isFlag1096());
      Config var271 = this.register(var390);
      this.config54 = var271;
      Boolean var1140 = false;
      BooleanConfig var391 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var1140, () -> this.t.getValue().isFlag1096());
      Config var273 = this.register(var391);
      this.config55 = var273;
      Integer var1144 = 1;
      Integer var1427 = 4;
      Integer var1561 = 20;
      NumberConfig var392 = new NumberConfig<>("Base-Delay", "Delay to place base", var1144, var1427, var1561, () -> this.t.getValue().isFlag1096());
      Config var275 = this.register(var392);
      this.config56 = var275;
      Float var1148 = 0.0F;
      Float var1430 = 6.0F;
      Float var1563 = 36.0F;
      NumberConfig var393 = new NumberConfig<>(
         "MaxOverride", "Base can be placed when the crystal damage is below the set value", var1148, var1430, var1563, () -> this.t.getValue().isFlag1096()
      );
      Config var277 = this.register(var393);
      this.config57 = var277;
      ScreenHotbarEnum var1151 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var1432 = ScreenHotbarEnum.values();
      EnumConfig var394 = new EnumConfig<>("Base-SwapAction", "Decide which swap mode to use", var1151, var1432, () -> this.t.getValue().isFlag1096());
      Config var279 = this.register(var394);
      this.config58 = var279;
      SLIDERFADEEnum var1154 = SLIDERFADEEnum.FADE;
      SLIDERFADEEnum[] var1434 = SLIDERFADEEnum.values();
      EnumConfig var395 = new EnumConfig<>("Render", "Renders the current placement", var1154, var1434, () -> this.t.getValue().isFlag1097());
      Config var281 = this.register(var395);
      this.config59 = var281;
      LinesSidesEnum var1157 = LinesSidesEnum.Both;
      LinesSidesEnum[] var1436 = LinesSidesEnum.values();
      EnumConfig var396 = new EnumConfig<>("BoxMode", "Box rendering mode", var1157, var1436, () -> {
         boolean var11;
         if (this.config59.getValue().isFlag1104()) {
            if (this.t.getValue().isFlag1097()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var283 = this.register(var396);
      this.config60 = var283;
      Color var1161 = method840(100);
      ColorConfig var397 = new ColorConfig("Line", "The box color", var1161, () -> {
         boolean var12;
         if (this.config59.getValue().isFlag1104()) {
            if (this.t.getValue().isFlag1097()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var285 = this.register(var397);
      this.config61 = var285;
      Color var1165 = method840(70);
      ColorConfig var398 = new ColorConfig("Side", "The fill color", var1165, () -> {
         boolean var12;
         if (this.config59.getValue().isFlag1104()) {
            if (this.t.getValue().isFlag1097()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var287 = this.register(var398);
      this.config62 = var287;
      Float var1169 = 0.1F;
      Float var1445 = 1.0F;
      Float var1571 = 5.0F;
      NumberConfig var399 = new NumberConfig<>("Width", "The line width of the highlight", var1169, var1445, var1571, () -> {
         boolean var12;
         if (this.config59.getValue().isFlag1104() && this.t.getValue().isFlag1097()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var289 = this.register(var399);
      this.config63 = var289;
      Boolean var1173 = false;
      BooleanConfig var400 = new BooleanConfig("Shrink", "Shrink", var1173, () -> {
         boolean var12;
         if (this.config59.getValue().isFlag1105()) {
            if (this.t.getValue().isFlag1097()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var291 = this.register(var400);
      this.config64 = var291;
      Double var1178 = 0.1;
      Double var1452 = 0.5;
      Double var1574 = 1.0;
      NumberConfig var401 = new NumberConfig<>("SliderSpeed", "Slider speed", var1178, var1452, var1574, () -> {
         boolean var12;
         if (this.config59.getValue().isFlag1105()) {
            if (this.t.getValue().isFlag1097()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var293 = this.register(var401);
      this.config65 = var293;
      Double var1183 = 0.1;
      Double var1456 = 0.2;
      Double var1577 = 1.0;
      NumberConfig var402 = new NumberConfig<>("StartFade", "Time of waiting for fade", var1183, var1456, var1577, () -> {
         boolean var11;
         if (this.config59.getValue().isFlag1105()) {
            if (this.t.getValue().isFlag1097()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var295 = this.register(var402);
      this.config66 = var295;
      Double var1188 = 0.1;
      Double var1460 = 0.3;
      Double var1580 = 1.0;
      NumberConfig var403 = new NumberConfig<>("FadeSpeed", "Fade speed", var1188, var1460, var1580, () -> {
         boolean var11;
         if (this.config59.getValue().isFlag1105()) {
            if (this.t.getValue().isFlag1097()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var297 = this.register(var403);
      this.config67 = var297;
      Integer var1192 = 0;
      Integer var1463 = 250;
      Integer var1582 = 1000;
      NumberConfig var404 = new NumberConfig<>("Fade-Time", "Timer for the fade", var1192, var1463, var1582, () -> {
         boolean var12;
         if (this.config59.getValue().isFlag1106()) {
            if (this.t.getValue().isFlag1097()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var299 = this.register(var404);
      this.config68 = var299;
      Boolean var1196 = false;
      BooleanConfig var405 = new BooleanConfig("RenderDamage", "Renders damage", var1196, () -> {
         boolean var11;
         if (this.config59.getValue().isFlag1104()) {
            if (this.t.getValue().isFlag1097()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var301 = this.register(var405);
      this.config69 = var301;
      Boolean var1200 = true;
      BooleanConfig var406 = new BooleanConfig("TargetDamage", "Target's damage", var1200, () -> {
         boolean var17;
         if (this.config59.getValue().isFlag1104() && this.config69.getValue() && this.t.getValue().isFlag1097()) {
            var17 = true;
         } else {
            var17 = false;
         }

         return var17;
      });
      Config var303 = this.register(var406);
      this.config70 = var303;
      Boolean var1204 = false;
      BooleanConfig var407 = new BooleanConfig("SelfDamage", "My damage", var1204, () -> {
         boolean var17;
         if (this.config59.getValue().isFlag1104()) {
            if (this.config69.getValue() && this.t.getValue().isFlag1097()) {
               var17 = true;
            } else {
               var17 = false;
            }
         } else {
            var17 = false;
         }

         return var17;
      });
      Config var305 = this.register(var407);
      this.config71 = var305;
      Boolean var1208 = true;
      BooleanConfig var408 = new BooleanConfig("TargetName", "Displayed content", var1208, () -> this.t.getValue().isFlag1097());
      Config var307 = this.register(var408);
      this.config72 = var307;
      Boolean var1212 = true;
      BooleanConfig var409 = new BooleanConfig("Damage", "Displayed content", var1212, () -> this.t.getValue().isFlag1097());
      Config var309 = this.register(var409);
      this.config73 = var309;
      Boolean var1216 = false;
      BooleanConfig var410 = new BooleanConfig("BreakMs", "Displayed content", var1216, () -> this.t.getValue().isFlag1097());
      Config var311 = this.register(var410);
      this.config74 = var311;
      Boolean var1220 = true;
      BooleanConfig var411 = new BooleanConfig("Suffix", ":)", var1220, () -> this.t.getValue().isFlag1097());
      Config var313 = this.register(var411);
      this.config75 = var313;
      Boolean var1224 = false;
      BooleanConfig var412 = new BooleanConfig("CPS", "crystal per second", var1224, () -> this.t.getValue().isFlag1097());
      Config var315 = this.register(var412);
      this.config76 = var315;
      Object var316 = null;
      this.helper112 = (Helper112)var316;
      Config var318 = this.config1;
      this.unregister(var318);
      EventBus var117 = EventBus.INSTANCE;
      Helper53 var319 = new Helper53();
      var117.subscribe(var319);
      autoCrystalModule = this;
   }

   public static AutoCrystal getAutoCrystalModule1001() {
      return autoCrystalModule;
   }

   @Override
   public String getModuleData() {
      Entity var4 = this.getEntity350();
      if (var4 == null) {
         return super.getModuleData();
      }

      StringBuilder var11 = new StringBuilder();
      StringBuilder var5 = var11;
      if (this.config72.getValue()) {
         StringBuilder var17 = var5;
         String var63 = var4.getName().getString();
         StringBuilder var18 = var17.append(var63);
      }

      if (this.config73.getValue()) {
         if (!var5.isEmpty()) {
            StringBuilder var27 = var5.append(", ");
         }

         StringBuilder var28 = var5;
         double var69 = Helper91.method1879(this.w, 1);
         StringBuilder var29 = var28.append(var69);
      }

      if (this.config74.getValue()) {
         if (!var5.isEmpty()) {
            StringBuilder var38 = var5.append(", ");
         }

         Helper98 var40 = this.helper98;
         Float var79 = this.d.getValue() + 2000.0F;
         Serializable var60;
         if (var40.method1912(var79)) {
            var60 = 0;
         } else {
            int var59 = this.method77();
            String var92;
            if (this.config75.getValue()) {
               var92 = "ms";
            } else {
               var92 = "";
            }

            var60 = var59 + var92;
         }

         Serializable var6 = var60;
         StringBuilder var43 = var5;
         Serializable var80 = var6;
         StringBuilder var44 = var43.append(var80);
      }

      if (this.config76.getValue()) {
         if (!var5.isEmpty()) {
            StringBuilder var53 = var5.append(", ");
         }

         StringBuilder var54 = var5;
         int var85 = this.errorInHashHelper2.method1904();
         StringBuilder var55 = var54.append(var85);
      }

      return var5.toString();
   }

   public Entity getEntity350() {
      Data14 var2 = this.data1477;
      if (this.data14 != null) {
         return this.data14.q();
      }

      Entity var11;
      if (var2 != null) {
         var11 = var2.q();
      } else {
         var11 = null;
      }

      return var11;
   }

   public Entity getEntity384() {
      return this.getEntity350();
   }

   @Override
   public void onDisable() {
      Object var2 = null;
      this.x = (BlockPos)var2;
      Object var18 = null;
      this.data14 = (Data14)var18;
      Object var19 = null;
      this.data1477 = (Data14)var19;
      Object var20 = null;
      this.vec3d = (Vec3d)var20;
      Object var21 = null;
      this.helper112 = (Helper112)var21;
      this.u = 0.0F;
      this.map4.clear();
      this.z.clear();
      this.map5.clear();
      this.deque.clear();
      this.map.clear();
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.onDisable();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !MINECRAFTCLIENT.player.isSpectator()) {
         StageEvent.EventStage var11 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var11 == var3 && this.config29.getValue()) {
            Future var19 = this.y.submit(() -> {
               if (MINECRAFTCLIENT.player != null) {
                  if (MINECRAFTCLIENT.world != null) {
                     ArrayList var5 = Lists.newArrayList(MINECRAFTCLIENT.world.getEntities());
                     if (!this.s.getValue() || !this.isFlag767()) {
                        AutoCrystal var28 = this;
                        Object var29 = null;
                        var28.data1477 = (Data14)var29;
                     } else if (isFlag768()) {
                        Vec3d var26 = this.getVec3d349();
                        List var25 = this.method599(var26);
                        ArrayList var27 = var5;
                        Data14 var23 = this.method1021(var25, var27);
                        this.data1477 = var23;
                     } else {
                        AutoCrystal var22 = this;
                        Object var24 = null;
                        var22.data1477 = (Data14)var24;
                     }
                  }
               }
            });
         }
      }
   }

   @EventListener
   public void onClientEvent22(ClientEvent22 var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.POST;
      if (var4 == var3) {
         if (this.config20.getValue()) {
            BlockPos var12 = var1.getBlockPos406();
            this.setValue943(var12);
         }
      }
   }

   private void setValue943(BlockPos var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (this.config20.getValue()) {
            Item var4 = Items.END_CRYSTAL;
            ScreenHotbarEnum var234 = this.n.getValue();
            Helper112 var3 = new Helper112(var4, var234);
            Helper112 var140 = var3.getHelper1121968();
            this.helper112 = var140;
            if (this.helper112.isFlag84()) {
               Vec3d var7 = var1.toBottomCenterPos();
               BlockPos var8 = var1.down();
               BlockPos var141 = var8;
               if (this.method603(var141)) {
                  BlockPos var142 = var8;
                  if (this.method438(var142)) {
                     BlockPos var9 = var8.up();
                     Object var42 = this.m.getValue();
                     NATIVEPROTOCOLEnum var143 = NATIVEPROTOCOLEnum.PROTOCOL;
                     Iterator var11;
                     if (var42 == var143) {
                        ClientWorld var44 = MINECRAFTCLIENT.world;
                        BlockPos var145 = var9.up();
                        if (!var44.isAir(var145)) {
                           return;
                        }

                        BlockPos var176 = var8;
                        BlockPos var177 = var176.up();
                        Vec3d var178 = var177.toBottomCenterPos();
                        BlockPos var209 = var8;
                        byte var235 = 3;
                        BlockPos var210 = var209.up(var235);
                        Vec3d var211 = var210.toBottomCenterPos();
                        Box var46 = new Box(var178, var211);
                        Box var10 = var46;
                        MinecraftClient var47 = MINECRAFTCLIENT;
                        ClientWorld var48 = var47.world;
                        Object var146 = null;
                        Box var179 = var10;
                        List var49 = var48.getOtherEntities((Entity)var146, var179);
                        Iterator var50 = var49.iterator();
                        var11 = var50;
                     } else {
                        BlockPos var292 = var8;
                        BlockPos var293 = var292.up();
                        Vec3d var294 = var293.toBottomCenterPos();
                        BlockPos var303 = var8;
                        byte var306 = 3;
                        BlockPos var304 = var303.up(var306);
                        Vec3d var305 = var304.toBottomCenterPos();
                        Box var276 = new Box(var294, var305);
                        Box var275 = var276;
                        MinecraftClient var277 = MINECRAFTCLIENT;
                        ClientWorld var278 = var277.world;
                        Object var288 = null;
                        Box var295 = var275;
                        List var279 = var278.getOtherEntities((Entity)var288, var295);
                        Iterator var280 = var279.iterator();
                        var11 = var280;
                     }

                     while (var11.hasNext()) {
                        Entity var12 = (Entity)var11.next();
                        if (var12.isAlive() && !(var12 instanceof ItemEntity)) {
                           if (!(var12 instanceof EndCrystalEntity var271)) {
                              return;
                           }

                           Map var120 = this.z;
                           Integer var164 = var271.getId();
                           Integer var272 = (Integer)var120.get(var164);
                           AutoCrystal var123 = this;
                           ClientPlayerEntity var166 = MINECRAFTCLIENT.player;
                           Vec3d var207 = var271.getPos();
                           boolean var231 = this.config45.getValue();
                           int var262;
                           if (this.config46.getValue()) {
                              var262 = this.config47.getValue();
                           } else {
                              var262 = 0;
                           }

                           double var273 = var123.method1011(var166, var207, var231, var262, false);
                           if (this.config43.getValue()) {
                              double var167 = var273;
                              if (this.method1028(var167)) {
                                 return;
                              }

                              AutoCrystal var133 = this;
                              EndCrystalEntity var169 = var271;
                              boolean var134 = var133.method1018(var169);
                              if (!var134) {
                                 return;
                              }
                           } else {
                              AutoCrystal var286 = this;
                              EndCrystalEntity var291 = var271;
                              boolean var287 = var286.method1018(var291);
                              if (!var287) {
                                 return;
                              }
                           }

                           if (var272 != null) {
                              float var138 = var272.intValue();
                              float var175 = this.a.getValue() * 10.0F;
                              if (var138 > var175) {
                                 return;
                              }
                           }
                        }
                     }

                     Vec3d var147 = var7;
                     if (this.method1017(var147)) {
                        AutoCrystal var55 = this;
                        ClientPlayerEntity var149 = MINECRAFTCLIENT.player;
                        BlockPos var180 = var8;
                        boolean var216 = this.config45.getValue();
                        int var245;
                        if (this.config46.getValue()) {
                           var245 = this.config47.getValue();
                        } else {
                           var245 = 0;
                        }

                        double var150 = var55.method1013(var149, var180, var216, var245, false);
                        if (!this.method1028(var150)) {
                           Iterator var13 = MINECRAFTCLIENT.world.getEntities().iterator();

                           Entity var14;
                           while (true) {
                              while (true) {
                                 if (!var13.hasNext()) {
                                    return;
                                 }

                                 var14 = (Entity)var13.next();
                                 if (var14 instanceof LivingEntity var15 && var14.isAlive()) {
                                    Entity var75 = var14;
                                    ClientPlayerEntity var153 = MINECRAFTCLIENT.player;
                                    if (var75 != var153) {
                                       Entity var154 = var14;
                                       if (this.method576(var154)) {
                                          MsgManager var78 = Managers.msgManager;
                                          Text var156 = var14.getName();
                                          if (!var78.method567(var156)) {
                                             if (this.config31.getValue()) {
                                                if (!Helper149.method917(var15)) {
                                                   Vec3d var281 = var7;
                                                   Entity var289 = var14;
                                                   Vec3d var290 = var289.getPos();
                                                   double var282 = var281.squaredDistanceTo(var290);
                                                   double var296 = 144.0;
                                                   double var307;
                                                   int var283 = (var307 = var282 - var296) == 0.0 ? 0 : (var307 < 0.0 ? -1 : 1);
                                                   if (var283 > 0) {
                                                      continue;
                                                   }
                                                   break;
                                                }
                                             } else {
                                                Vec3d var87 = var7;
                                                Entity var157 = var14;
                                                Vec3d var158 = var157.getPos();
                                                double var88 = var87.squaredDistanceTo(var158);
                                                double var181 = 144.0;
                                                double var308;
                                                int var90 = (var308 = var88 - var181) == 0.0 ? 0 : (var308 < 0.0 ? -1 : 1);
                                                if (var90 > 0) {
                                                   continue;
                                                }
                                                break;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              ClientPlayerEntity var92 = MINECRAFTCLIENT.player;
                              Entity var159 = var14;
                              double var93 = var92.squaredDistanceTo(var159);
                              float var187 = this.config30.getValue();
                              float var221 = this.config30.getValue();
                              double var189 = var187 * var221;
                              if (!(var93 > var189)) {
                                 Entity var160 = var14;
                                 BlockPos var191 = var8;
                                 boolean var226 = this.config45.getValue();
                                 int var250 = this.config47.getValue();
                                 boolean var267 = this.config39.getValue();
                                 double var16 = this.method1013(var160, var191, var226, var250, var267);
                                 if (this.data1477 != null) {
                                    double var101 = var16;
                                    double var196 = this.data1477.p() - 1.0;
                                    if (!(var101 <= var196)) {
                                       double var284 = var16;
                                       AutoCrystal var297 = this;
                                       Config var298 = var297.config32;
                                       Object var299 = var298.getValue();
                                       Float var300 = (Float)var299;
                                       float var301 = var300;
                                       double var302 = var301;
                                       double var309;
                                       int var285 = (var309 = var284 - var302) == 0.0 ? 0 : (var309 < 0.0 ? -1 : 1);
                                       if (var285 <= 0) {
                                          continue;
                                       }
                                       break;
                                    }
                                 } else {
                                    double var104 = var16;
                                    AutoCrystal var198 = this;
                                    Config var199 = var198.config32;
                                    Object var200 = var199.getValue();
                                    Float var201 = (Float)var200;
                                    float var202 = var201;
                                    double var203 = var202;
                                    double var310;
                                    int var106 = (var310 = var104 - var203) == 0.0 ? 0 : (var310 < 0.0 ? -1 : 1);
                                    if (var106 <= 0) {
                                       continue;
                                    }
                                    break;
                                 }
                              }
                           }

                           LivingEntity var161 = (LivingEntity)var14;
                           BlockPos var205 = var8;
                           this.method1036(var161, var205);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!MINECRAFTCLIENT.player.isSpectator()) {
            Item var4 = Items.END_CRYSTAL;
            ScreenHotbarEnum var467 = this.n.getValue();
            Helper112 var3 = new Helper112(var4, var467);
            Helper112 var263 = var3.getHelper1121968();
            this.helper112 = var263;
            Object var264 = null;
            this.x = (BlockPos)var264;
            ArrayList var12 = Lists.newArrayList(MINECRAFTCLIENT.world.getEntities());
            ArrayList var418 = var12;
            Data14 var266 = this.method1016(var418);
            this.data14 = var266;
            if (!this.config29.getValue()) {
               if (this.s.getValue() && this.isFlag767() && isFlag768()) {
                  Vec3d var451 = this.getVec3d349();
                  List var420 = this.method599(var451);
                  ArrayList var452 = var12;
                  Data14 var268 = this.method1021(var420, var452);
                  this.data1477 = var268;
               } else {
                  Object var417 = null;
                  this.data1477 = (Data14)var417;
               }
            }

            Data14 var13;
            var13 = this.data1477;
            label236:
            if (this.data14 == null && var13 != null) {
               EndCrystalEntity var14;
               label233: {
                  if (var13.m()) {
                     if (!this.config26.getValue()) {
                        break label236;
                     }

                     AutoCrystal var61 = this;
                     Data14 var269 = var13;
                     BlockPos var270 = var269.n();
                     BlockPos var271 = var270.up();
                     EndCrystalEntity var62 = var61.method1034(var271);
                     var14 = var62;
                     EndCrystalEntity var63 = var14;
                     if (var63 != null) {
                        break label233;
                     }
                  } else {
                     AutoCrystal var502 = this;
                     Data14 var529 = var13;
                     BlockPos var530 = var529.n();
                     BlockPos var531 = var530.up();
                     EndCrystalEntity var503 = var502.method1034(var531);
                     var14 = var503;
                     EndCrystalEntity var504 = var14;
                     if (var504 != null) {
                        break label233;
                     }
                  }

                  BlockPos var274 = var13.n().up(2);
                  var14 = this.method1034(var274);
               }

               if (var14 != null) {
                  BlockPos var68 = var14.getBlockPos();
                  BlockPos var277 = var13.n().up();
                  if (!var68.equals(var277)) {
                     AutoCrystal var70 = this;
                     ClientPlayerEntity var279 = MINECRAFTCLIENT.player;
                     Vec3d var423 = var14.getPos();
                     boolean var457 = this.config45.getValue();
                     int var479;
                     if (this.config46.getValue()) {
                        var479 = this.config47.getValue();
                     } else {
                        var479 = 0;
                     }

                     double var15 = var70.method1011(var279, var423, var457, var479, false);
                     if (this.config43.getValue()) {
                        double var280 = var15;
                        if (!this.method1028(var280)) {
                           AutoCrystal var80 = this;
                           EndCrystalEntity var458 = var14;
                           Data14 var473 = var13;
                           Entity var474 = var473.q();
                           Data14 var480 = var13;
                           double var481 = var480.p();
                           double var7 = var15;
                           EndCrystalEntity var9 = var14;
                           BlockPos var485 = var9.getBlockPos();
                           BlockPos var486 = var485.down();
                           boolean var10 = false;
                           Object var11 = null;
                           Data14 var282 = new Data14(var458, var474, var481, var7, var486, var10, (Helper126)var11);
                           var80.data14 = var282;
                        }
                     } else {
                        AutoCrystal var505 = this;
                        EndCrystalEntity var540 = var14;
                        Data14 var541 = var13;
                        Entity var542 = var541.q();
                        Data14 var543 = var13;
                        double var544 = var543.p();
                        double var498 = var15;
                        EndCrystalEntity var499 = var14;
                        BlockPos var545 = var499.getBlockPos();
                        BlockPos var546 = var545.down();
                        boolean var500 = false;
                        Object var501 = null;
                        Data14 var532 = new Data14(var540, var542, var544, var498, var546, var500, (Helper126)var501);
                        var505.data14 = var532;
                     }
                  }
               }
            }

            if (this.e.getValue() && this.data14 != null) {
               Map var89 = this.map4;
               Integer var288 = ((EndCrystalEntity)this.data14.r()).getId();
               if (var89.containsKey(var288)) {
                  float var488;
                  if (this.c.getValue() > 0.0F) {
                     float var449 = this.b.getValue().intValue();
                     float var415 = Math.max(1.0F, var449);
                     float var493 = 50.0F / var415;
                     float var259 = this.c.getValue();
                     float var416 = var493;
                     var488 = var259 * var416;
                  } else {
                     var488 = this.d.getValue();
                  }

                  Helper98 var103 = this.helper98;
                  Float var292 = var488 + 100.0F;
                  var103.setValue1916(var292);
                  Map var105 = this.map4;
                  Integer var298 = ((EndCrystalEntity)this.data14.r()).getId();
                  Object var106 = var105.remove(var298);
               }
            }

            float var487 = this.method363();
            if (this.config6.getValue()) {
               float var119 = this.config8.getValue() * 50.0F;
               float var302 = this.method77();
               float var430 = this.config7.getValue() * 50.0F;
               float var303 = var302 + var430;
               var487 = Math.max(var119, var303);
            }

            AutoCrystal var121;
            boolean var413;
            label221: {
               var121 = this;
               if (this.data14 != null && this.c.getValue() <= 0.0F) {
                  Helper98 var313 = this.helper98;
                  Float var433 = var487;
                  if (var313.method1912(var433)) {
                     var413 = true;
                     break label221;
                  }
               }

               var413 = false;
            }

            var121.flag = var413;
            if (this.data14 != null && this.config13.getValue().isFlag87()) {
               EndCrystalEntity var489 = (EndCrystalEntity)this.data14.r();
               Box var316 = var489.getBoundingBox();
               Vec3d var17 = this.method1020(var316);
               if (var17 == null) {
                  var17 = var489.getPos().add(0.0, 0.5, 0.0);
               }

               Vec3d var319 = var17;
               this.vec3d = var319;
            } else if (var13 != null && this.config13.getValue().isFlag86()) {
               BlockPos var244 = (BlockPos)var13.r();
               double var408 = this.q.getValue().floatValue();
               Direction var492 = Helper144.method2180(var244, var408);
               BlockPos var411 = var13.n();
               Direction var443 = var492;
               Vec3d var496 = this.method1022(var411, var443);
               if (var496 == null) {
                  var496 = var13.n().toCenterPos();
               }

               Vec3d var412 = var496;
               this.vec3d = var412;
            }

            if (!this.getBoolean814()) {
               label209:
               if (this.config13.getValue().isFlag84() && this.vec3d != null) {
                  float[] var490;
                  label250: {
                     float var18;
                     float var19;
                     float var494;
                     label251: {
                        label203: {
                           label252: {
                              if (var13 != null) {
                                 if (!this.isFlag767()) {
                                    break label209;
                                 }

                                 AutoCrystal var152 = this;
                                 Vec3d var153 = var152.getVec3d349();
                                 AutoCrystal var320 = this;
                                 Vec3d var321 = var320.vec3d;
                                 float[] var154 = Helper110.method1953(var153, var321);
                                 var490 = var154;
                                 AutoCrystal var155 = this;
                                 Config var156 = var155.config14;
                                 Object var157 = var156.getValue();
                                 FULLSEMIEnum var322 = FULLSEMIEnum.FULL;
                                 if (var157 == var322) {
                                    break label252;
                                 }
                              } else {
                                 AutoCrystal var506 = this;
                                 Vec3d var507 = var506.getVec3d349();
                                 AutoCrystal var533 = this;
                                 Vec3d var534 = var533.vec3d;
                                 float[] var508 = Helper110.method1953(var507, var534);
                                 var490 = var508;
                                 AutoCrystal var509 = this;
                                 Config var510 = var509.config14;
                                 Object var511 = var510.getValue();
                                 FULLSEMIEnum var535 = FULLSEMIEnum.FULL;
                                 if (var511 == var535) {
                                    break label252;
                                 }
                              }

                              Object var160 = this.config14.getValue();
                              FULLSEMIEnum var323 = FULLSEMIEnum.SEMI;
                              if (var160 != var323 || !this.flag) {
                                 this.flag78 = true;
                                 Object var402 = null;
                                 this.vec3d = (Vec3d)var402;
                                 break label250;
                              }

                              Manager8 var163 = Managers.manager8;
                              float var164 = var163.method366();
                              var494 = var164;
                              float var165 = var494;
                              float[] var324 = var490;
                              byte var434 = 0;
                              float var325 = var324[var434];
                              float var166 = var165 - var325;
                              var18 = var166;
                              float var167 = var18;
                              float var168 = Math.abs(var167);
                              var19 = var168;
                              float var169 = var19;
                              float var326 = 180.0F;
                              float var547;
                              int var170 = (var547 = var169 - var326) == 0.0F ? 0 : (var547 < 0.0F ? -1 : 1);
                              if (var170 <= 0) {
                                 break label251;
                              }
                              break label203;
                           }

                           Manager8 var512 = Managers.manager8;
                           float var513 = var512.method366();
                           var494 = var513;
                           float var514 = var494;
                           float[] var536 = var490;
                           byte var539 = 0;
                           float var537 = var536[var539];
                           float var515 = var514 - var537;
                           var18 = var515;
                           float var516 = var18;
                           float var517 = Math.abs(var516);
                           var19 = var517;
                           float var518 = var19;
                           float var538 = 180.0F;
                           float var548;
                           int var519 = (var548 = var518 - var538) == 0.0F ? 0 : (var548 < 0.0F ? -1 : 1);
                           if (var519 <= 0) {
                              break label251;
                           }
                        }

                        float var171 = var18;
                        float var400;
                        if (var18 > 0.0F) {
                           var400 = -360.0F;
                        } else {
                           var400 = 360.0F;
                        }

                        var18 = var171 + var400;
                     }

                     byte var262;
                     if (var18 > 0.0F) {
                        var262 = -1;
                     } else {
                        var262 = 1;
                     }

                     byte var175 = var262;
                     int var334 = this.config15.getValue();
                     float var21 = var175 * var334;
                     float var178 = var19;
                     float var340 = this.config15.getValue().intValue();
                     float var497;
                     if (var178 <= var340) {
                        var497 = var490[0];
                        this.flag78 = true;
                        Object var343 = null;
                        this.vec3d = (Vec3d)var343;
                     } else {
                        float var231 = var494;
                        float var398 = var21;
                        var497 = var231 + var398;
                        this.flag78 = false;
                     }

                     float[] var184 = var490;
                     float var436 = var497;
                     var184[0] = var436;
                  }

                  float var346 = var490[0];
                  float var439 = var490[1];
                  this.method682(var346, var439);
               }

               Hand var491;
               label182: {
                  label181: {
                     if (!this.isFlag87()) {
                        if (this.flag78) {
                           AutoCrystal var195 = this;
                           Hand var196 = var195.getHand380();
                           var491 = var196;
                           AutoCrystal var197 = this;
                           Data14 var198 = var197.data14;
                           if (var198 == null) {
                              break label182;
                           }
                           break label181;
                        }

                        AutoCrystal var190 = this;
                        Config var191 = var190.config13;
                        Object var192 = var191.getValue();
                        NONEPLACEEnum var193 = (NONEPLACEEnum)var192;
                        boolean var194 = var193.isFlag84();
                        if (var194) {
                           return;
                        }
                     } else {
                        AutoCrystal var520 = this;
                        Config var521 = var520.config13;
                        Object var522 = var521.getValue();
                        NONEPLACEEnum var523 = (NONEPLACEEnum)var522;
                        boolean var524 = var523.isFlag84();
                        if (var524) {
                           return;
                        }
                     }

                     AutoCrystal var525 = this;
                     Hand var526 = var525.getHand380();
                     var491 = var526;
                     AutoCrystal var527 = this;
                     Data14 var528 = var527.data14;
                     if (var528 == null) {
                        break label182;
                     }
                  }

                  BlockPos var349 = this.data14.n();
                  this.x = var349;
                  double var352 = this.data14.p();
                  this.w = var352;
                  double var356 = this.data14.o();
                  this.v = var356;
                  float var361 = (float)this.w;
                  this.u = var361;
                  if (this.flag) {
                     EndCrystalEntity var365 = (EndCrystalEntity)this.data14.r();
                     Hand var440 = var491;
                     this.method1005(var365, var440);
                     this.helper98.execute1919();
                  }
               }

               Interface31 var209 = this.interface311;
               Number var369 = this.r.getValue();
               boolean var495 = var209.method1912(var369);
               if (var13 != null) {
                  if (var495) {
                     BlockPos var372 = (BlockPos)var13.r();
                     if (!this.method603(var372)) {
                        if (var13.l() == null) {
                           return;
                        }

                        Interface31 var218 = this.interface313;
                        Number var376 = this.config56.getValue();
                        if (!var218.method1912(var376)) {
                           return;
                        }

                        Helper126 var221 = var13.l();
                        boolean var381 = this.config54.getValue();
                        var221.method2073(var381, false, 3.0);
                        this.interface313.execute1919();
                     }

                     BlockPos var384 = (BlockPos)var13.r();
                     this.x = var384;
                     double var386 = var13.p();
                     this.w = var386;
                     double var389 = var13.o();
                     this.v = var389;
                     float var394 = (float)this.w;
                     this.u = var394;
                     BlockPos var397 = (BlockPos)var13.r();
                     Hand var442 = var491;
                     this.method1008(var397, var442);
                     this.interface311.execute1919();
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2RunEvent(MinecraftClient2RunEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Hand var5 = this.getHand380();
         if (this.c.getValue() > 0.0F) {
            float var43 = this.b.getValue().intValue();
            float var27 = Math.max(1.0F, var43);
            float var6 = 50.0F / var27;
            if (this.data14 != null) {
               Helper98 var21 = this.helper98;
               float var32 = this.c.getValue();
               float var44 = var6;
               Float var34 = var32 * var44;
               if (var21.method1912(var34)) {
                  EndCrystalEntity var38 = (EndCrystalEntity)this.data14.r();
                  Hand var45 = var5;
                  this.method1005(var38, var45);
                  this.helper98.execute1919();
               }
            }
         }
      }
   }

   @EventListener(priority = 2147483647)
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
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

   private void setValue612(Packet<?> var1) {
      label76: {
         label80: {
            if (var1 instanceof ExplosionS2CPacket var8) {
               for (Entity var174 : Lists.newArrayList(MINECRAFTCLIENT.world.getEntities())) {
                  if (var174 instanceof EndCrystalEntity) {
                     Entity var88 = var174;
                     double var133 = var8.getX();
                     double var159 = var8.getY();
                     double var167 = var8.getZ();
                     if (var88.squaredDistanceTo(var133, var159, var167) < 144.0) {
                        Entity var176 = var174;
                        MINECRAFTCLIENT.executeSync(() -> setValue983(var176));
                        Map var95 = this.z;
                        Integer var139 = var174.getId();
                        Object var96 = var95.remove(var139);
                        Map var98 = this.map4;
                        Integer var142 = var174.getId();
                        Long var177 = (Long)var98.remove(var142);
                        if (var177 != null) {
                           Deque var103 = this.deque;
                           long var143 = System.currentTimeMillis();
                           long var162 = var177;
                           Long var147 = var143 - var162;
                           boolean var104 = var103.add(var147);
                        }
                     }
                  }
               }

               Packet var23 = var1;
               boolean var24 = var23 instanceof PlaySoundS2CPacket;
               if (!var24) {
                  break label80;
               }
            } else {
               Packet var178 = var1;
               boolean var179 = var178 instanceof PlaySoundS2CPacket;
               if (!var179) {
                  break label80;
               }
            }

            PlaySoundS2CPacket var169 = (PlaySoundS2CPacket)var1;
            Object var29 = var169.getSound().value();
            Object var105 = SoundEvents.ENTITY_GENERIC_EXPLODE.value();
            if (var29 != var105) {
               Packet var61 = var1;
               boolean var62 = var61 instanceof EntitiesDestroyS2CPacket;
               if (!var62) {
                  return;
               }
               break label76;
            }

            SoundCategory var31 = var169.getCategory();
            SoundCategory var106 = SoundCategory.BLOCKS;
            if (var31 == var106) {
               for (Entity var10 : Lists.newArrayList(MINECRAFTCLIENT.world.getEntities())) {
                  if (var10 instanceof EndCrystalEntity) {
                     Entity var44 = var10;
                     double var108 = var169.getX();
                     double var150 = var169.getY();
                     double var164 = var169.getZ();
                     if (var44.squaredDistanceTo(var108, var150, var164) < 144.0) {
                        Entity var11 = var10;
                        MINECRAFTCLIENT.executeSync(() -> setValue983(var11));
                        Map var51 = this.z;
                        Integer var114 = var10.getId();
                        Object var52 = var51.remove(var114);
                        Map var54 = this.map4;
                        Integer var117 = var10.getId();
                        Long var12 = (Long)var54.remove(var117);
                        if (var12 != null) {
                           Deque var59 = this.deque;
                           long var118 = System.currentTimeMillis();
                           long var153 = var12;
                           Long var122 = var118 - var153;
                           boolean var60 = var59.add(var122);
                        }
                     }
                  }
               }
            }
         }

         Packet var180 = var1;
         boolean var181 = var180 instanceof EntitiesDestroyS2CPacket;
         if (!var181) {
            return;
         }
      }

      IntListIterator var172 = ((EntitiesDestroyS2CPacket)var1).getEntityIds().iterator();

      while (var172.hasNext()) {
         int var173 = var172.nextInt();
         Map var73 = this.z;
         Integer var124 = var173;
         Object var74 = var73.remove(var124);
         Map var76 = this.map4;
         Integer var126 = var173;
         Long var175 = (Long)var76.remove(var126);
         if (var175 != null) {
            Deque var81 = this.deque;
            long var127 = System.currentTimeMillis();
            long var156 = var175;
            Long var131 = var127 - var156;
            boolean var82 = var81.add(var131);
         }
      }
   }

   @EventListener
   public void onClientWorldAddEntityEvent(ClientWorldAddEntityEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getEntity350() instanceof EndCrystalEntity var17) {
               Vec3d var18 = var17.getPos();
               BlockPos var19 = BlockPos.ofFloored(var18.add(0.0, -1.0, 0.0));
               Map var42 = this.map5;
               BlockPos var158 = var19;
               Long var20 = (Long)var42.remove(var158);
               AutoCrystal var45 = this;
               boolean var186;
               if (var20 != null) {
                  var186 = true;
               } else {
                  var186 = false;
               }

               var45.flag = var186;
               if (this.flag) {
                  this.errorInHashHelper2.execute1903();
               }

               Helper98 var51 = this.helper98;
               Number var163 = this.f.getValue();
               if (var51.method1912(var163)) {
                  if (this.g.getValue()) {
                     if (this.flag) {
                        if (this.getEntity350() != null) {
                           Hand var21 = this.getHand380();
                           EndCrystalEntity var164 = var17;
                           Hand var5 = var21;
                           this.method1006(var164, var5);
                           this.helper98.execute1919();
                           Object var69 = this.l.getValue();
                           NORMALSTRICTEnum var165 = NORMALSTRICTEnum.NORMAL;
                           if (var69 == var165) {
                              Hand var166 = var21;
                              this.setValue759(var166);
                           }

                           return;
                        }

                        AutoCrystal var71 = this;
                        Config var72 = var71.config35;
                        Object var73 = var72.getValue();
                        Boolean var74 = (Boolean)var73;
                        boolean var75 = var74;
                        if (!var75) {
                           return;
                        }
                     } else {
                        AutoCrystal var259 = this;
                        Config var260 = var259.config35;
                        Object var261 = var260.getValue();
                        Boolean var262 = (Boolean)var261;
                        boolean var263 = var262;
                        if (!var263) {
                           return;
                        }
                     }

                     Vec3d var167 = var18;
                     if (this.method1017(var167)) {
                        AutoCrystal var78 = this;
                        ClientPlayerEntity var169 = MINECRAFTCLIENT.player;
                        Vec3d var187 = var18;
                        boolean var217 = this.config45.getValue();
                        int var237;
                        if (this.config46.getValue()) {
                           var237 = this.config47.getValue();
                        } else {
                           var237 = 0;
                        }

                        double var253 = var78.method1011(var169, var187, var217, var237, false);
                        double var170 = var253;
                        if (!this.method1028(var170)) {
                           for (Entity var23 : MINECRAFTCLIENT.world.getEntities()) {
                              if (var23 != null && var23.isAlive()) {
                                 Entity var95 = var23;
                                 ClientPlayerEntity var173 = MINECRAFTCLIENT.player;
                                 if (var95 != var173) {
                                    Entity var174 = var23;
                                    if (this.method576(var174)) {
                                       MsgManager var98 = Managers.msgManager;
                                       Text var176 = var23.getName();
                                       if (!var98.method567(var176)) {
                                          if (var23 instanceof LivingEntity var24) {
                                             if (this.config31.getValue() && Helper149.method917(var24)) {
                                                continue;
                                             }

                                             Vec3d var111 = var18;
                                             Entity var177 = var23;
                                             Vec3d var178 = var177.getPos();
                                             double var112 = var111.squaredDistanceTo(var178);
                                             double var188 = 144.0;
                                             double var272;
                                             int var114 = (var272 = var112 - var188) == 0.0 ? 0 : (var272 < 0.0 ? -1 : 1);
                                             if (var114 > 0) {
                                                continue;
                                             }
                                          } else {
                                             Vec3d var264 = var18;
                                             Entity var269 = var23;
                                             Vec3d var270 = var269.getPos();
                                             double var265 = var264.squaredDistanceTo(var270);
                                             double var271 = 144.0;
                                             double var273;
                                             int var266 = (var273 = var265 - var271) == 0.0 ? 0 : (var273 < 0.0 ? -1 : 1);
                                             if (var266 > 0) {
                                                continue;
                                             }
                                          }

                                          ClientPlayerEntity var116 = MINECRAFTCLIENT.player;
                                          Entity var179 = var23;
                                          double var117 = var116.squaredDistanceTo(var179);
                                          float var194 = this.config30.getValue();
                                          float var222 = this.config30.getValue();
                                          double var196 = var194 * var222;
                                          if (!(var117 > var196)) {
                                             Entity var180 = var23;
                                             Vec3d var198 = var18;
                                             boolean var227 = this.config45.getValue();
                                             int var242 = this.config47.getValue();
                                             boolean var250 = this.config39.getValue();
                                             double var255 = this.method1011(var180, var198, var227, var242, var250);
                                             EndCrystalEntity var199 = var17;
                                             Entity var228 = var23;
                                             double var243 = var255;
                                             double var11 = var253;
                                             BlockPos var252 = var17.getBlockPos().down();
                                             Object var15 = null;
                                             Data14 var123 = new Data14(var199, var228, var243, var11, var252, false, (Helper126)var15);
                                             Data14 var25 = var123;
                                             double var124 = var255;
                                             double var205 = this.config36.getValue().floatValue();
                                             boolean var257;
                                             if (var124 > var205) {
                                                var257 = true;
                                             } else {
                                                label116: {
                                                   boolean var157;
                                                   label115: {
                                                      label114: {
                                                         if (this.data14 != null) {
                                                            double var129 = var255;
                                                            double var209 = this.data14.p();
                                                            if (var129 >= var209 && this.config37.getValue()) {
                                                               var257 = true;
                                                               break label116;
                                                            }

                                                            Entity var150 = var23;
                                                            boolean var151 = var150 instanceof LivingEntity;
                                                            if (!var151) {
                                                               break label114;
                                                            }
                                                         } else {
                                                            Entity var267 = var23;
                                                            boolean var268 = var267 instanceof LivingEntity;
                                                            if (!var268) {
                                                               break label114;
                                                            }
                                                         }

                                                         LivingEntity var258 = (LivingEntity)var23;
                                                         Data14 var185 = var25;
                                                         LivingEntity var212 = var258;
                                                         if (this.method1030(var185, var212)) {
                                                            var157 = true;
                                                            break label115;
                                                         }
                                                      }

                                                      var157 = false;
                                                   }

                                                   var257 = var157;
                                                }
                                             }

                                             boolean var181 = var257;
                                             this.flag = var181;
                                             if (this.flag) {
                                                Hand var26 = this.getHand380();
                                                EndCrystalEntity var182 = var17;
                                                Hand var211 = var26;
                                                this.method1006(var182, var211);
                                                this.helper98.execute1919();
                                                Object var148 = this.l.getValue();
                                                NORMALSTRICTEnum var183 = NORMALSTRICTEnum.NORMAL;
                                                if (var148 == var183) {
                                                   Hand var184 = var26;
                                                   this.setValue759(var184);
                                                }

                                                return;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (var1.getPacket417() instanceof UpdateSelectedSlotC2SPacket) {
            this.interface312.execute1919();
         } else if (var1.getPacket417() instanceof PlayerActionC2SPacket var4) {
            Action var17 = var4.getAction();
            Action var3 = Action.STOP_DESTROY_BLOCK;
            if (var17 == var3 && this.config20.getValue()) {
               BlockPos var27 = var4.getPos();
               this.setValue943(var27);
            }
         }
      }
   }

   public boolean isFlag764() {
      boolean var3;
      if (this.data14 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isFlag765() {
      boolean var5;
      if (this.data1477 != null) {
         if (this.isFlag767()) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   public void method1005(EndCrystalEntity var1, Hand var2) {
      if (!this.method1032(var2) && isFlag768()) {
         this.method1006(var1, var2);
         Object var11 = this.l.getValue();
         NORMALSTRICTEnum var14 = NORMALSTRICTEnum.STRICT;
         if (var11 == var14) {
            this.setValue759(var2);
         }
      }
   }

   private void method1006(EndCrystalEntity var1, Hand var2) {
      if (this.config13.getValue().isFlag415()) {
         Box var23 = var1.getBoundingBox();
         Vec3d var10 = this.method1020(var23);
         if (var10 == null) {
            var10 = var1.getPos().add(0.0, 0.5, 0.0);
         }

         Helper110.setValue362(var10);
      }

      int var27 = var1.getId();
      this.method1007(var27, var2);
   }

   private void method1007(int var1, Hand var2) {
      ItemStack var12 = Managers.manager6.getItemStack631();
      AntiCheat var13 = AntiCheat.getAntiCheatModule756();
      boolean var64;
      if (var13 != null) {
         if (var13.isFlag415()) {
            var64 = true;
         } else {
            var64 = false;
         }
      } else {
         var64 = false;
      }

      if (!var64 && var12.getItem() instanceof SwordItem) {
         ItemStack var28 = var12;
         RegistryKey var4 = Enchantments.KNOCKBACK;
         if (Helper103.method1935(var28, var4) > 0) {
            ClientPlayerEntity var31 = MINECRAFTCLIENT.player;
            Vec3d var68 = MINECRAFTCLIENT.player.getVelocity().multiply(0.6, 1.0, 0.6);
            var31.setVelocity(var68);
         }
      }

      this.interface31.execute1919();
      Hand var63;
      if (var2 != null) {
         var63 = var2;
      } else {
         var63 = Hand.MAIN_HAND;
      }

      Hand var15 = var63;
      EndCrystalEntity var16 = method1090(MINECRAFTCLIENT.world);
      var16.setId(var1);
      EndCrystalEntity var39 = var16;
      boolean var72 = MINECRAFTCLIENT.player.isSneaking();
      PlayerInteractEntityC2SPacket var17 = PlayerInteractEntityC2SPacket.attack(var39, var72);
      SingleplayerManager var41 = Managers.singleplayerManager;
      PlayerInteractEntityC2SPacket var73 = var17;
      var41.setValue612(var73);
      Sprint.flag = true;
      NormalPacketEnum6 var46 = this.config12.getValue();
      Hand var74 = var15;
      var46.swing(var74);
      Map var48 = this.map4;
      Integer var76 = var1;
      Long var85 = System.currentTimeMillis();
      Object var49 = var48.put(var76, var85);
      Map var51 = this.z;
      Integer var78 = var1;
      Integer var18 = (Integer)var51.get(var78);
      if (var18 != null) {
         Map var56 = this.z;
         Integer var80 = var1;
         Integer var89 = var18 + 1;
         Object var57 = var56.replace(var80, var89);
      } else {
         Map var61 = this.z;
         Integer var82 = var1;
         Integer var91 = 1;
         Object var62 = var61.put(var82, var91);
      }

      Managers.manager9.execute52();
      Helper144.flag = true;
   }

   private void setValue759(Hand var1) {
      Data14 var5 = this.data1477;
      if (var5 != null && var5.l() == null) {
         FastLatency var7 = FastLatency.getFastLatencyModule1265();
         int var6;
         if (var7 != null && var7.isFlag84()) {
            var6 = (int)var7.method808();
         } else {
            var6 = Managers.singleplayerManager.method76();
         }

         if (Managers.singleplayerManager.isFlag87()) {
            if (var6 >= 50) {
               AutoCrystal var23 = this;
               Data14 var26 = var5;
               BlockPos var27 = var26.n();
               Hand var4 = var1;
               var23.method1008(var27, var4);
            }
         } else {
            AutoCrystal var29 = this;
            Data14 var30 = var5;
            BlockPos var31 = var30.n();
            Hand var28 = var1;
            var29.method1008(var31, var28);
         }
      }
   }

   private void method1008(BlockPos var1, Hand var2) {
      label24: {
         if (!this.isFlag87()) {
            if (this.flag78) {
               boolean var14 = isFlag768();
               if (!var14) {
                  return;
               }
               break label24;
            }

            AutoCrystal var9 = this;
            Config var10 = var9.config13;
            Object var11 = var10.getValue();
            NONEPLACEEnum var12 = (NONEPLACEEnum)var11;
            boolean var13 = var12.isFlag84();
            if (var13) {
               return;
            }
         } else {
            AutoCrystal var15 = this;
            Config var16 = var15.config13;
            Object var17 = var16.getValue();
            NONEPLACEEnum var18 = (NONEPLACEEnum)var17;
            boolean var19 = var18.isFlag84();
            if (var19) {
               return;
            }
         }

         boolean var20 = isFlag768();
         if (!var20) {
            return;
         }
      }

      this.method1009(var1, var2);
   }

   public void method1009(BlockPos var1, Hand var2) {
      if (!this.getBoolean814()) {
         double var67 = this.q.getValue().floatValue();
         Direction var6 = Helper144.method2180(var1, var67);
         if (var6 != null) {
            Direction var5 = var6;
            Vec3d var7 = this.method1022(var1, var5);
            if (var7 == null) {
               var7 = var1.toCenterPos();
            }

            Vec3d var21 = var7;
            Direction var70 = var6;
            BlockHitResult var8 = method1088(var21, var70, var1);
            if (this.getHand380() != null) {
               BlockHitResult var71 = var8;
               this.method1010(var71, var2);
               Map var27 = this.map5;
               Long var95 = System.currentTimeMillis();
               Object var28 = var27.put(var1, var95);
            } else {
               Helper112 var9;
               label58: {
                  label57: {
                     NORMALSILENTEnum var76 = this.o.getValue();
                     if (this.method1014(var76)) {
                        Hand var77 = Hand.OFF_HAND;
                        if (var2 != var77) {
                           if (this.getHand380() == null) {
                              AutoCrystal var102 = this;
                              Helper112 var103 = var102.helper112;
                              var9 = var103;
                              Helper112 var104 = var9;
                              if (var104 == null) {
                                 return;
                              }
                              break label58;
                           }

                           AutoCrystal var100 = this;
                           AutoCrystal var105 = this;
                           Config var106 = var105.n;
                           Object var107 = var106.getValue();
                           ScreenHotbarEnum var108 = (ScreenHotbarEnum)var107;
                           boolean var101 = var100.method1015(var108);
                           if (!var101) {
                              return;
                           }
                           break label57;
                        }
                     }

                     AutoCrystal var34 = this;
                     AutoCrystal var78 = this;
                     Config var79 = var78.n;
                     Object var80 = var79.getValue();
                     ScreenHotbarEnum var81 = (ScreenHotbarEnum)var80;
                     boolean var35 = var34.method1015(var81);
                     if (!var35) {
                        return;
                     }
                  }

                  AutoCrystal var36 = this;
                  Helper112 var37 = var36.helper112;
                  var9 = var37;
                  Helper112 var38 = var9;
                  if (var38 == null) {
                     return;
                  }
               }

               if (!var9.getHelper1121968().isFlag84()) {
                  return;
               }

               int var10 = Managers.manager6.method77();
               Helper112 var44 = var9;
               int var82 = var10;
               var44.setValue83(var82);
               Object var47 = this.o.getValue();
               NORMALSILENTEnum var83 = NORMALSILENTEnum.NORMAL;
               if (var47 == var83) {
                  Object var50 = this.n.getValue();
                  ScreenHotbarEnum var84 = ScreenHotbarEnum.Hotbar;
                  if (var50 == var84) {
                     PlayerInventory var54 = MINECRAFTCLIENT.player.getInventory();
                     int var86 = var9.method76();
                     var54.selectedSlot = var86;
                  }
               }

               BlockHitResult var87 = var8;
               Hand var96 = Hand.MAIN_HAND;
               this.method1010(var87, var96);
               Map var57 = this.map5;
               Long var99 = System.currentTimeMillis();
               Object var58 = var57.put(var1, var99);
               Object var61 = this.o.getValue();
               NORMALSILENTEnum var89 = NORMALSILENTEnum.SILENT;
               if (var61 == var89) {
                  Helper112 var62 = var9;
                  int var90 = var10;
                  var62.setValue199(var90);
               }

               return;
            }
         }
      }
   }

   private void method1010(BlockHitResult var1, Hand var2) {
      if (var2 != null) {
         this.interface31.execute1919();
         if (this.config13.getValue().isFlag415()) {
            Helper110.setValue362(var1.getPos());
         }

         SingleplayerManager var21 = Managers.singleplayerManager;
         PredictHelper var4 = new PredictHelper(this, var2, var1);
         var21.setValue614(var4);
         this.h.getValue().swing(var2);
      }
   }

   private double method1011(Entity var1, Vec3d var2, boolean var3, int var4, boolean var5) {
      return ErrorInHashHelper3.method1011(var1, var2, var3, var4, var5);
   }

   private double method1012(Entity var1, BlockPos var2, boolean var3, int var4, boolean var5) {
      Vec3d var14 = this.method1033(var2);
      return ErrorInHashHelper3.method2154(var1, var14, var3, var4, var5, var2);
   }

   private double method1013(Entity var1, BlockPos var2, boolean var3, int var4, boolean var5) {
      Vec3d var14 = this.method1033(var2);
      Helper54 var9 = new Helper54(this, var2);
      return ErrorInHashHelper3.method2157(var1, var14, var3, var9, var4, var5);
   }

   private boolean method1014(NORMALSILENTEnum var1) {
      NORMALSILENTEnum var3 = NORMALSILENTEnum.OFF;
      if (var1 == var3) {
         return false;
      }

      MainHand var4 = MainHand.getMainHandModule1189();
      boolean var14;
      if (var4 != null) {
         if (var4.isFlag87()) {
            var14 = true;
         } else {
            var14 = false;
         }
      } else {
         var14 = false;
      }

      boolean var5 = var14;
      NORMALSILENTEnum var15 = NORMALSILENTEnum.SILENT;
      boolean var13;
      if (var1 != var15) {
         if (!var5) {
            var13 = true;
         } else {
            var13 = false;
         }
      } else {
         var13 = true;
      }

      return var13;
   }

   private boolean method1015(ScreenHotbarEnum var1) {
      ScreenHotbarEnum var3 = ScreenHotbarEnum.Screen;
      boolean var5;
      if (var1 != var3) {
         ScreenHotbarEnum var6 = ScreenHotbarEnum.Pick;
         if (var1 == var6) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = true;
      }

      return var5;
   }

   private Data14 method1016(List<Entity> var1) {
      if (var1.isEmpty()) {
         return null;
      }

      Data14 var13 = null;
      Iterator var14 = var1.iterator();

      while (true) {
         Entity var15;
         double var19;
         boolean var21;
         Iterator var22;
         while (true) {
            while (true) {
               if (!var14.hasNext()) {
                  Data14 var36;
                  if (var13 != null) {
                     Data14 var3 = var13;
                     if (!this.method1026(var3)) {
                        var36 = var13;
                     } else {
                        var36 = null;
                     }
                  } else {
                     var36 = null;
                  }

                  return var36;
               }

               var15 = (Entity)var14.next();
               if (var15 instanceof EndCrystalEntity var16 && var15.isAlive()) {
                  boolean var136;
                  label90: {
                     Map var47 = this.map4;
                     Integer var139 = var15.getId();
                     Long var17 = (Long)var47.get(var139);
                     if (var17 != null) {
                        long var52 = var17;
                        long var163 = this.method77();
                        if (var52 < var163) {
                           var136 = true;
                           break label90;
                        }
                     }

                     var136 = false;
                  }

                  boolean var18 = var136;
                  int var56 = var16.age;
                  int var144 = this.config9.getValue();
                  if (var56 >= var144) {
                     if (var18) {
                        if (!this.e.getValue()) {
                           AutoCrystal var237 = this;
                           EndCrystalEntity var251 = var16;
                           boolean var238 = var237.method1018(var251);
                           if (!var238) {
                              continue;
                           }
                           break;
                        }
                     } else {
                        AutoCrystal var63 = this;
                        EndCrystalEntity var145 = var16;
                        boolean var64 = var63.method1018(var145);
                        if (!var64) {
                           continue;
                        }
                        break;
                     }
                  }
               }
            }

            AutoCrystal var65 = this;
            ClientPlayerEntity var147 = MINECRAFTCLIENT.player;
            Vec3d var166 = var15.getPos();
            boolean var190 = this.config45.getValue();
            int var220;
            if (this.config46.getValue()) {
               var220 = this.config47.getValue();
            } else {
               var220 = 0;
            }

            var19 = var65.method1011(var147, var166, var190, var220, false);
            double var148 = var19;
            var21 = this.method1028(var148);
            if (var21) {
               if (!this.config44.getValue()) {
                  continue;
               }

               List var239 = var1;
               Iterator var240 = var239.iterator();
               var22 = var240;
               break;
            }

            List var76 = var1;
            Iterator var77 = var76.iterator();
            var22 = var77;
            break;
         }

         while (var22.hasNext()) {
            Entity var23 = (Entity)var22.next();
            if (var23 != null && var23.isAlive()) {
               Entity var86 = var23;
               ClientPlayerEntity var151 = MINECRAFTCLIENT.player;
               if (var86 != var151) {
                  Entity var152 = var23;
                  if (this.method576(var152)) {
                     MsgManager var89 = Managers.msgManager;
                     Text var154 = var23.getName();
                     if (!var89.method567(var154)) {
                        label144: {
                           if (var23 instanceof LivingEntity var24) {
                              if (!this.config31.getValue()) {
                                 Entity var241 = var15;
                                 Entity var252 = var23;
                                 double var242 = var241.squaredDistanceTo(var252);
                                 double var254 = 144.0;
                                 double var277;
                                 int var243 = (var277 = var242 - var254) == 0.0 ? 0 : (var277 < 0.0 ? -1 : 1);
                                 if (var243 > 0) {
                                    continue;
                                 }
                                 break label144;
                              }

                              if (Helper149.method917(var24)) {
                                 continue;
                              }
                           }

                           Entity var102 = var15;
                           Entity var155 = var23;
                           double var103 = var102.squaredDistanceTo(var155);
                           double var167 = 144.0;
                           double var278;
                           int var105 = (var278 = var103 - var167) == 0.0 ? 0 : (var278 < 0.0 ? -1 : 1);
                           if (var105 > 0) {
                              continue;
                           }
                        }

                        ClientPlayerEntity var107 = MINECRAFTCLIENT.player;
                        Entity var156 = var23;
                        double var108 = var107.squaredDistanceTo(var156);
                        float var173 = this.config30.getValue();
                        float var195 = this.config30.getValue();
                        double var175 = var173 * var195;
                        if (!(var108 > var175)) {
                           Data14 var232;
                           label137: {
                              double var230;
                              label136: {
                                 label161: {
                                    if (var23 instanceof PlayerEntity var157) {
                                       Vec3d var178 = var15.getPos();
                                       if (this.method1024(var157, var178)) {
                                          continue;
                                       }

                                       AutoCrystal var117 = this;
                                       Entity var158 = var23;
                                       Entity var179 = var15;
                                       Vec3d var180 = var179.getPos();
                                       AutoCrystal var196 = this;
                                       Config var197 = var196.config45;
                                       Object var198 = var197.getValue();
                                       Boolean var199 = (Boolean)var198;
                                       boolean var200 = var199;
                                       AutoCrystal var212 = this;
                                       Config var213 = var212.config47;
                                       Object var214 = var213.getValue();
                                       Integer var215 = (Integer)var214;
                                       int var216 = var215;
                                       AutoCrystal var221 = this;
                                       Config var222 = var221.config39;
                                       Object var223 = var222.getValue();
                                       Boolean var224 = (Boolean)var223;
                                       boolean var225 = var224;
                                       double var118 = var117.method1011(var158, var180, var200, var216, var225);
                                       var230 = var118;
                                       Entity var120 = var23;
                                       boolean var121 = var120 instanceof LivingEntity;
                                       if (!var121) {
                                          break label161;
                                       }
                                    } else {
                                       AutoCrystal var244 = this;
                                       Entity var253 = var23;
                                       Entity var255 = var15;
                                       Vec3d var256 = var255.getPos();
                                       AutoCrystal var258 = this;
                                       Config var259 = var258.config45;
                                       Object var260 = var259.getValue();
                                       Boolean var261 = (Boolean)var260;
                                       boolean var262 = var261;
                                       AutoCrystal var264 = this;
                                       Config var265 = var264.config47;
                                       Object var266 = var265.getValue();
                                       Integer var267 = (Integer)var266;
                                       int var268 = var267;
                                       AutoCrystal var270 = this;
                                       Config var271 = var270.config39;
                                       Object var272 = var271.getValue();
                                       Boolean var273 = (Boolean)var272;
                                       boolean var274 = var273;
                                       double var245 = var244.method1011(var253, var256, var262, var268, var274);
                                       var230 = var245;
                                       Entity var246 = var23;
                                       boolean var247 = var246 instanceof LivingEntity;
                                       if (!var247) {
                                          break label161;
                                       }
                                    }

                                    LivingEntity var25 = (LivingEntity)var23;
                                    boolean var159 = var21;
                                    double var181 = var230;
                                    LivingEntity var217 = var25;
                                    boolean var26 = this.method1025(var159, var181, var217);
                                    double var160 = var230;
                                    double var201 = var19;
                                    boolean var226 = var26;
                                    if (this.method1023(var160, var201, var226) || var26) {
                                       continue;
                                    }

                                    EndCrystalEntity var183 = (EndCrystalEntity)var15;
                                    Entity var203 = var23;
                                    double var218 = var230;
                                    double var8 = var19;
                                    EndCrystalEntity var10 = (EndCrystalEntity)var15;
                                    BlockPos var227 = var10.getBlockPos();
                                    BlockPos var228 = var227.down();
                                    boolean var11 = false;
                                    Object var12 = null;
                                    Data14 var129 = new Data14(var183, var203, var218, var8, var228, var11, (Helper126)var12);
                                    var232 = var129;
                                    Data14 var130 = var13;
                                    if (var130 == null) {
                                       break label137;
                                    }
                                    break label136;
                                 }

                                 EndCrystalEntity var257 = (EndCrystalEntity)var15;
                                 Entity var263 = var23;
                                 double var269 = var230;
                                 double var233 = var19;
                                 EndCrystalEntity var234 = (EndCrystalEntity)var15;
                                 BlockPos var275 = var234.getBlockPos();
                                 BlockPos var276 = var275.down();
                                 boolean var235 = false;
                                 Object var236 = null;
                                 Data14 var248 = new Data14(var257, var263, var269, var233, var276, var235, (Helper126)var236);
                                 var232 = var248;
                                 Data14 var249 = var13;
                                 if (var249 == null) {
                                    break label137;
                                 }
                              }

                              double var131 = var230;
                              double var185 = var13.p();
                              if (var131 > var185) {
                                 Data14 var134 = var232;
                                 var13 = var134;
                              }
                              continue;
                           }

                           Data14 var250 = var232;
                           var13 = var250;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method1017(Vec3d var1) {
      Vec3d var5 = this.method1019(var1);
      Vec3d var10 = this.getVec3d349();
      Vec3d var23 = var5;
      double var6 = var10.distanceTo(var23);
      if (Helper149.method1017(var5)) {
         double var19 = var6;
         double var35 = this.config10.getValue().floatValue();
         boolean var22;
         if (var19 <= var35) {
            var22 = true;
         } else {
            var22 = false;
         }

         return var22;
      } else {
         double var15 = var6;
         double var28 = this.config11.getValue().floatValue();
         boolean var18;
         if (var15 <= var28) {
            var18 = true;
         } else {
            var18 = false;
         }

         return var18;
      }
   }

   private boolean method1018(EndCrystalEntity var1) {
      Box var23 = var1.getBoundingBox();
      Vec3d var5 = this.method1020(var23);
      Vec3d var10 = this.getVec3d349();
      Vec3d var24 = var5;
      double var6 = var10.distanceTo(var24);
      if (Helper149.method576(var1)) {
         double var19 = var6;
         double var36 = this.config10.getValue().floatValue();
         boolean var22;
         if (var19 <= var36) {
            var22 = true;
         } else {
            var22 = false;
         }

         return var22;
      } else {
         double var15 = var6;
         double var29 = this.config11.getValue().floatValue();
         boolean var18;
         if (var15 <= var29) {
            var18 = true;
         } else {
            var18 = false;
         }

         return var18;
      }
   }

   public Vec3d method1019(Vec3d var1) {
      Box var4 = BOX.offset(var1);
      Vec3d var7 = this.getVec3d349();
      Box var9 = var4;
      return Helper137.method1126(var7, var9);
   }

   public Vec3d method1020(Box var1) {
      double var26 = var1.minX + 0.5;
      double var36 = var1.minY;
      double var40 = var1.minZ + 0.5;
      double var45 = var1.maxX - 0.5;
      double var48 = var1.minY;
      double var52 = var1.maxZ - 0.5;
      Box var2 = new Box(var26, var36, var40, var45, var48, var52);
      Vec3d var14 = Helper137.method1020(var2);
      Vec3d var17 = this.getVec3d349();
      Vec3d var23 = var14;
      double var18 = var17.distanceTo(var23);
      double var33 = this.config10.getValue().floatValue();
      Vec3d var22;
      if (var18 <= var33) {
         var22 = var14;
      } else {
         var22 = Helper137.method1020(var1);
      }

      return var22;
   }

   private Data14 method1021(List<BlockPos> var1, List<Entity> var2) {
      if (var1.isEmpty()) {
         return null;
      }

      if (var2.isEmpty()) {
         return null;
      }

      ArrayList<Data14> var49 = new ArrayList<>();
      ArrayList<Data14> var13 = var49;
      Data14 var14 = null;
      Iterator var15 = var1.iterator();

      label312:
      while (true) {
         BlockPos var16;
         boolean var18;
         Helper126 var19;
         double var20;
         boolean var22;
         Iterator var23;
         while (true) {
            while (true) {
               if (!var15.hasNext()) {
                  if (var14 != null) {
                     Data14 var362 = var14;
                     if (!this.method1026(var362)) {
                        return var14;
                     }

                     AutoCrystal var285 = this;
                     Config var286 = var285.config21;
                     Object var287 = var286.getValue();
                     Boolean var288 = (Boolean)var287;
                     boolean var289 = var288;
                     if (!var289) {
                        return null;
                     }
                  } else {
                     AutoCrystal var558 = this;
                     Config var559 = var558.config21;
                     Object var560 = var559.getValue();
                     Boolean var561 = (Boolean)var560;
                     boolean var562 = var561;
                     if (!var562) {
                        return null;
                     }
                  }

                  Stream<Data14> var292 = var13.stream().filter(Data14::m);
                  Comparator<Data14> var365 = Comparator.comparingDouble(AutoCrystal::method1037);
                  Optional<Data14> var294 = var292.min(var365);
                  Data14 var366 = null;
                  return var294.orElse(var366);
               }

               var16 = (BlockPos)var15.next();
               BlockPos var300 = var16;
               if (this.method696(var300)) {
                  BlockPos var301 = var16;
                  boolean var17 = this.method603(var301);
                  var18 = false;
                  var19 = null;
                  if (var17) {
                     break;
                  }

                  if (this.config53.getValue()) {
                     Interface31 var71 = this.interface313;
                     Number var305 = this.config56.getValue();
                     if (var71.method1912(var305)) {
                        BlockPos var4 = var16;
                        Item var5 = Items.OBSIDIAN;
                        boolean var468 = this.config55.getValue();
                        ScreenHotbarEnum var502 = this.config58.getValue();
                        Helper126 var73 = new Helper126(var4, var5, var468, var502);
                        var19 = var73;
                        Helper126 var74 = var19;
                        double var311 = this.q.getValue().floatValue();
                        if (var74.method2067(var311, false)) {
                           var18 = true;
                           break;
                        }
                     }
                  }
               }
            }

            AutoCrystal var77 = this;
            ClientPlayerEntity var314 = MINECRAFTCLIENT.player;
            BlockPos var367 = var16;
            boolean var445 = this.config45.getValue();
            int var499;
            if (this.config46.getValue()) {
               var499 = this.config47.getValue();
            } else {
               var499 = 0;
            }

            var20 = var77.method1012(var314, var367, var445, var499, false);
            double var315 = var20;
            var22 = this.method1028(var315);
            if (var22) {
               if (!this.config44.getValue()) {
                  continue;
               }

               List var536 = var2;
               Iterator var537 = var536.iterator();
               var23 = var537;
               break;
            }

            List var88 = var2;
            Iterator var89 = var88.iterator();
            var23 = var89;
            break;
         }

         while (true) {
            Entity var24;
            boolean var521;
            double var524;
            while (true) {
               while (true) {
                  if (!var23.hasNext()) {
                     continue label312;
                  }

                  var24 = (Entity)var23.next();
                  if (var24 != null && var24.isAlive()) {
                     Entity var98 = var24;
                     ClientPlayerEntity var318 = MINECRAFTCLIENT.player;
                     if (var98 != var318) {
                        Entity var319 = var24;
                        if (this.method576(var319)) {
                           MsgManager var101 = Managers.msgManager;
                           Text var321 = var24.getName();
                           if (!var101.method567(var321)) {
                              if (var24 instanceof LivingEntity var25) {
                                 if (!this.config31.getValue() || !Helper149.method917(var25)) {
                                    BlockPos var538 = var16;
                                    Entity var563 = var24;
                                    Vec3d var564 = var563.getPos();
                                    double var539 = var538.getSquaredDistance(var564);
                                    double var567 = 144.0;
                                    double var589;
                                    int var540 = (var589 = var539 - var567) == 0.0 ? 0 : (var589 < 0.0 ? -1 : 1);
                                    if (var540 <= 0) {
                                       break;
                                    }
                                 }
                              } else {
                                 BlockPos var114 = var16;
                                 Entity var322 = var24;
                                 Vec3d var323 = var322.getPos();
                                 double var115 = var114.getSquaredDistance(var323);
                                 double var368 = 144.0;
                                 double var590;
                                 int var117 = (var590 = var115 - var368) == 0.0 ? 0 : (var590 < 0.0 ? -1 : 1);
                                 if (var117 > 0) {
                                    continue;
                                 }
                                 break;
                              }
                           }
                        }
                     }
                  }
               }

               ClientPlayerEntity var119 = MINECRAFTCLIENT.player;
               Entity var324 = var24;
               double var120 = var119.squaredDistanceTo(var324);
               float var374 = this.config30.getValue();
               float var450 = this.config30.getValue();
               double var376 = var374 * var450;
               if (!(var120 > var376)) {
                  var521 = false;
                  if (this.config22.getValue() && var24 instanceof PlayerEntity var26) {
                     ClientWorld var134 = MINECRAFTCLIENT.world;
                     BlockPos var326 = var26.getBlockPos();
                     if (!Helper137.method1212(var134.getBlockState(var326).getBlock())) {
                        PlayerEntity var138 = var26;
                        BlockPos var328 = var16.up();
                        if (Helper149.method2210(var138, var328, false, false)) {
                           BlockPos var330 = var16.up();
                           if (this.method1034(var330) == null) {
                              var521 = true;
                           }
                        }
                     }
                  }

                  label301: {
                     label320: {
                        label299: {
                           label321: {
                              label297: {
                                 if (this.config21.getValue() && var24 instanceof PlayerEntity var522) {
                                    ClientWorld var153 = MINECRAFTCLIENT.world;
                                    BlockPos var332 = var522.getBlockPos();
                                    if (!Helper137.method1212(var153.getBlockState(var332).getBlock())) {
                                       HashSet var157 = new HashSet();
                                       HashSet var27 = var157;
                                       SpeedMine var28 = SpeedMine.getSpeedMineModule1560();
                                       if (var28 != null && var28.isFlag84()) {
                                          BlockPos var29 = var28.getBlockPos1574();
                                          BlockPos var30 = var28.getBlockPos1573();
                                          BlockPos var167;
                                          if (var29 != null) {
                                             var167 = var29;
                                          } else {
                                             var167 = var30;
                                          }

                                          BlockPos var31 = var167;
                                          if (var31 != null) {
                                             HashSet var169 = var27;
                                             BlockPos var333 = var31;
                                             boolean var170 = var169.add(var333);
                                          }
                                       }

                                       float var528 = this.method137();
                                       Iterator var530 = var27.iterator();

                                       label292:
                                       while (true) {
                                          BlockPos var531;
                                          while (true) {
                                             if (!var530.hasNext()) {
                                                break label292;
                                             }

                                             var531 = (BlockPos)var530.next();
                                             PlayerEntity var180 = var522;
                                             BlockPos var334 = var531;
                                             boolean var32 = Helper149.method2210(var180, var334, true, true);
                                             BlockPos var182 = var16;
                                             BlockPos var335 = var531;
                                             if (var182.equals(var335)) {
                                                if (var32 && this.config23.getValue()) {
                                                   PlayerEntity var190 = var522;
                                                   BlockPos var380 = var531;
                                                   Vec3d var337 = this.method1033(var380);
                                                   boolean var385 = this.config45.getValue();
                                                   Set var454 = Set.of(var531);
                                                   int var482 = this.config47.getValue();
                                                   boolean var508 = this.config39.getValue();
                                                   double var193 = ErrorInHashHelper3.method2157(var190, var337, var385, var454, var482, var508);
                                                   double var391 = this.config24.getValue().floatValue();
                                                   if (!(var193 < var391)) {
                                                      BlockPos var339 = var531.up();
                                                      if (this.method1034(var339) == null) {
                                                         double var199 = var528;
                                                         double var399 = this.config25.getValue() / 100.0;
                                                         if (!(var199 < var399)) {
                                                            PlayerEntity var340 = var522;
                                                            BlockPos var401 = var531;
                                                            this.method1036(var340, var401);
                                                            Entity var203 = var24;
                                                            boolean var204 = var203 instanceof PlayerEntity;
                                                            if (!var204) {
                                                               break label321;
                                                            }
                                                            break label297;
                                                         }
                                                      }
                                                   }
                                                }

                                                PlayerEntity var550 = var522;
                                                BlockPos var566 = var531;
                                                boolean var570 = false;
                                                boolean var577 = false;
                                                boolean var551 = Helper149.method2210(var550, var566, var570, var577);
                                                if (var551) {
                                                   break;
                                                }
                                             } else {
                                                PlayerEntity var241 = var522;
                                                BlockPos var347 = var531;
                                                boolean var423 = false;
                                                boolean var464 = false;
                                                boolean var242 = Helper149.method2210(var241, var347, var423, var464);
                                                if (!var242) {
                                                   continue;
                                                }
                                                break;
                                             }
                                          }

                                          Direction[] var35 = Helper137.ARRAY;
                                          int var36 = var35.length;
                                          int var37 = 0;

                                          while (true) {
                                             int var248 = var37;
                                             int var348 = var36;
                                             if (var248 >= var348) {
                                                break;
                                             }

                                             BlockPos var40;
                                             Direction[] var41;
                                             int var42;
                                             int var43;
                                             label275: {
                                                Direction[] var249 = var35;
                                                int var349 = var37;
                                                Direction var38 = var249[var349];
                                                BlockPos var251 = var531;
                                                Direction var350 = var38;
                                                BlockPos var39 = var251.offset(var350);
                                                BlockPos var253 = var16;
                                                BlockPos var352 = var39.down();
                                                if (var253.equals(var352)) {
                                                   double var256 = var528;
                                                   double var430 = this.config25.getValue() / 100.0;
                                                   if (!(var256 < var430)) {
                                                      BlockPos var354 = var16.up();
                                                      if (this.method1034(var354) == null) {
                                                         var521 = true;
                                                         break;
                                                      }

                                                      BlockPos var552 = var531;
                                                      BlockPos var553 = var552.down();
                                                      var40 = var553;
                                                      Direction[] var554 = Helper137.ARRAY1;
                                                      var41 = var554;
                                                      Direction[] var555 = var41;
                                                      int var556 = var555.length;
                                                      var42 = var556;
                                                      byte var557 = 0;
                                                      var43 = var557;
                                                      break label275;
                                                   }
                                                }

                                                BlockPos var262 = var531;
                                                BlockPos var263 = var262.down();
                                                var40 = var263;
                                                Direction[] var264 = Helper137.ARRAY1;
                                                var41 = var264;
                                                Direction[] var265 = var41;
                                                int var266 = var265.length;
                                                var42 = var266;
                                                byte var267 = 0;
                                                var43 = var267;
                                             }

                                             while (true) {
                                                int var268 = var43;
                                                int var355 = var42;
                                                if (var268 >= var355) {
                                                   var37++;
                                                   break;
                                                }

                                                Direction[] var269 = var41;
                                                int var356 = var43;
                                                Direction var44 = var269[var356];
                                                BlockPos var271 = var40;
                                                Direction var357 = var44;
                                                BlockPos var45 = var271.offset(var357);
                                                BlockPos var273 = var16;
                                                BlockPos var359 = var45.down();
                                                if (var273.equals(var359)) {
                                                   double var276 = var528;
                                                   double var438 = this.config25.getValue() / 100.0;
                                                   if (!(var276 < var438)) {
                                                      BlockPos var361 = var16.up();
                                                      if (this.method1034(var361) == null) {
                                                         var521 = true;
                                                         var37++;
                                                         break;
                                                      }
                                                   }

                                                   var43++;
                                                } else {
                                                   var43++;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }

                                 Entity var541 = var24;
                                 boolean var542 = var541 instanceof PlayerEntity;
                                 if (!var542) {
                                    break label321;
                                 }
                              }

                              PlayerEntity var341 = (PlayerEntity)var24;
                              Vec3d var404 = var16.up().toBottomCenterPos();
                              if (this.method1024(var341, var404)) {
                                 continue;
                              }

                              AutoCrystal var209 = this;
                              Entity var342 = var24;
                              BlockPos var405 = var16;
                              AutoCrystal var455 = this;
                              Config var456 = var455.config45;
                              Object var457 = var456.getValue();
                              Boolean var458 = (Boolean)var457;
                              boolean var459 = var458;
                              AutoCrystal var485 = this;
                              Config var486 = var485.config47;
                              Object var487 = var486.getValue();
                              Integer var488 = (Integer)var487;
                              int var489 = var488;
                              AutoCrystal var509 = this;
                              Config var510 = var509.config39;
                              Object var511 = var510.getValue();
                              Boolean var512 = (Boolean)var511;
                              boolean var513 = var512;
                              double var210 = var209.method1012(var342, var405, var459, var489, var513);
                              var524 = var210;
                              Entity var212 = var24;
                              boolean var213 = var212 instanceof LivingEntity;
                              if (!var213) {
                                 break label320;
                              }
                              break label299;
                           }

                           AutoCrystal var543 = this;
                           Entity var565 = var24;
                           BlockPos var568 = var16;
                           AutoCrystal var571 = this;
                           Config var572 = var571.config45;
                           Object var573 = var572.getValue();
                           Boolean var574 = (Boolean)var573;
                           boolean var575 = var574;
                           AutoCrystal var578 = this;
                           Config var579 = var578.config47;
                           Object var580 = var579.getValue();
                           Integer var581 = (Integer)var580;
                           int var582 = var581;
                           AutoCrystal var584 = this;
                           Config var585 = var584.config39;
                           Object var586 = var585.getValue();
                           Boolean var587 = (Boolean)var586;
                           boolean var588 = var587;
                           double var544 = var543.method1012(var565, var568, var575, var582, var588);
                           var524 = var544;
                           Entity var545 = var24;
                           boolean var546 = var545 instanceof LivingEntity;
                           if (!var546) {
                              break label320;
                           }
                        }

                        LivingEntity var526 = (LivingEntity)var24;
                        boolean var343 = var22;
                        double var406 = var524;
                        LivingEntity var490 = var526;
                        boolean var529 = this.method1025(var343, var406, var490);
                        if (var529) {
                           continue;
                        }

                        if (var521) {
                           boolean var222 = var18;
                           if (!var222) {
                              break;
                           }
                           break label301;
                        }

                        double var344 = var524;
                        double var460 = var20;
                        boolean var514 = var529;
                        if (this.method1023(var344, var460, var514)) {
                           continue;
                        }
                     }

                     boolean var547 = var18;
                     if (!var547) {
                        break;
                     }
                  }

                  if (var14 != null) {
                     double var224 = var524;
                     double var409 = var14.p();
                     if (var224 > var409) {
                        BlockPos var411 = var16;
                        Entity var462 = var24;
                        double var491 = var524;
                        double var8 = var20;
                        BlockPos var10 = var16;
                        boolean var11 = var521;
                        Helper126 var12 = var19;
                        Data14 var227 = new Data14(var411, var462, var491, var8, var10, var11, var12);
                        var14 = var227;
                     }
                  } else {
                     BlockPos var569 = var16;
                     Entity var576 = var24;
                     double var583 = var524;
                     double var532 = var20;
                     BlockPos var533 = var16;
                     boolean var534 = var521;
                     Helper126 var535 = var19;
                     Data14 var548 = new Data14(var569, var576, var583, var532, var533, var534, var535);
                     var14 = var548;
                  }
               }
            }

            BlockPos var412 = var16;
            Entity var463 = var24;
            double var493 = var524;
            double var515 = var20;
            BlockPos var517 = var16;
            boolean var518 = var521;
            Object var519 = null;
            Data14 var228 = new Data14(var412, var463, var493, var515, var517, var518, (Helper126)var519);
            Data14 var527 = var228;
            ArrayList var229 = var13;
            Data14 var346 = var527;
            boolean var230 = var229.add(var346);
            if (var14 != null) {
               double var232 = var524;
               double var414 = var14.p();
               if (!(var232 > var414)) {
                  if (var14.l() != null) {
                     double var237 = var524;
                     double var421 = this.config57.getValue().floatValue();
                     if (var237 > var421) {
                        Data14 var549 = var527;
                        var14 = var549;
                     }
                  }
                  continue;
               }
            }

            Data14 var240 = var527;
            var14 = var240;
         }
      }
   }

   private float method137() {
      SpeedMine var3 = SpeedMine.getSpeedMineModule1560();
      if (var3 != null) {
         if (!var3.isFlag84()) {
            return 0.0F;
         }

         float var4 = var3.method366();
         if (var4 >= 0.0F) {
            return var4;
         }

         float var19 = var3.method363();
         return Math.max(0.0F, var19);
      } else {
         return 0.0F;
      }
   }

   private boolean method438(BlockPos var1) {
      Vec3d var32 = var1.up().toBottomCenterPos();
      if (!this.method1017(var32)) {
         return false;
      }

      double var38 = this.q.getValue().floatValue();
      Direction var5 = Helper144.method2180(var1, var38);
      if (var5 == null) {
         return false;
      }

      Direction var40 = var5;
      Vec3d var6 = Helper144.method2183(var1, var40);
      Vec3d var18 = this.getVec3d349();
      Vec3d var41 = var6;
      double var7 = var18.distanceTo(var41);
      if (Helper149.method1017(var6)) {
         double var26 = var7;
         double var53 = this.q.getValue().floatValue();
         boolean var29;
         if (var26 <= var53) {
            var29 = true;
         } else {
            var29 = false;
         }

         return var29;
      } else {
         double var23 = var7;
         double var46 = this.p.getValue().floatValue();
         boolean var30;
         if (var23 <= var46) {
            var30 = true;
         } else {
            var30 = false;
         }

         return var30;
      }
   }

   private Vec3d method1022(BlockPos var1, Direction var2) {
      Vec3d var6;
      if (var2 == null) {
         var6 = null;
      } else {
         var6 = Helper144.method2183(var1, var2);
      }

      return var6;
   }

   private boolean method1023(double var1, double var3, boolean var5) {
      if (!var5) {
         if (this.config44.getValue()) {
            return false;
         }

         double var14 = var1;
         double var7 = var3;
         double var16 = var14 / var7;
         AutoCrystal var21 = this;
         Config var22 = var21.config34;
         Object var23 = var22.getValue();
         Float var24 = (Float)var23;
         float var25 = var24;
         double var26 = var25;
         double var38;
         int var18 = (var38 = var16 - var26) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
         if (var18 < 0) {
            return true;
         }
      } else {
         double var29 = var1;
         double var28 = var3;
         double var30 = var29 / var28;
         AutoCrystal var32 = this;
         Config var33 = var32.config34;
         Object var34 = var33.getValue();
         Float var35 = (Float)var34;
         float var36 = var35;
         double var37 = var36;
         double var39;
         int var31 = (var39 = var30 - var37) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
         if (var31 < 0) {
            return true;
         }
      }

      return false;
   }

   private boolean method1024(PlayerEntity var1, Vec3d var2) {
      Object var7 = this.config19.getValue();
      NoneBypassEnum var4 = NoneBypassEnum.None;
      if (var7 == var4) {
         return false;
      }

      DamageSource var16 = MINECRAFTCLIENT.world.getDamageSources().badRespawnPoint(var2);
      return var1.blockedByShield(var16);
   }

   private boolean method1025(boolean var1, double var2, LivingEntity var4) {
      PistonCrystal var10 = PistonCrystal.getPistonCrystalModule1199();
      boolean var19;
      if (var10 != null) {
         if (var10.isFlag84()) {
            var19 = true;
         } else {
            var19 = false;
         }
      } else {
         var19 = false;
      }

      boolean var11 = var19;
      if (this.k.getValue()) {
         float var26 = Helper88.method989(var4);
         float var67 = this.j.getValue();
         if (var26 > var67) {
            return false;
         }

         if (!var11) {
            if (this.config27.getValue()) {
               for (ItemStack var13 : var4.getArmorItems()) {
                  int var14 = var13.getDamage();
                  int var15 = var13.getMaxDamage();
                  int var56 = var15;
                  int var68 = var14;
                  float var58 = var56 - var68;
                  float var70 = var15;
                  float var60 = var58 / var70 * 100.0F;
                  float var76 = this.config28.getValue();
                  if (var60 > var76) {
                     return false;
                  }
               }

               AutoCrystal var39 = this;
               Config var40 = var39.config44;
               Object var41 = var40.getValue();
               Boolean var42 = (Boolean)var41;
               boolean var43 = var42;
               if (!var43) {
                  return false;
               }
            } else {
               AutoCrystal var82 = this;
               Config var83 = var82.config44;
               Object var84 = var83.getValue();
               Boolean var85 = (Boolean)var84;
               boolean var86 = var85;
               if (!var86) {
                  return false;
               }
            }

            if (var1) {
               double var80 = Helper88.method989(var4) + 0.5;
               if (var2 < var80) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   private boolean method1026(Data14 var1) {
      double var5 = this.config32.getValue().floatValue();
      if (var1.q() instanceof LivingEntity var8) {
         LivingEntity var3 = var8;
         var5 = this.method1027(var3);
         LivingEntity var4 = var8;
         if (this.method1030(var1, var4)) {
            var5 = 1.5;
         }
      }

      double var29 = var1.p();
      double var34 = var5;
      boolean var32;
      if (var29 < var34) {
         var32 = true;
      } else {
         var32 = false;
      }

      return var32;
   }

   private double method1027(LivingEntity var1) {
      PistonCrystal var4 = PistonCrystal.getPistonCrystalModule1199();
      boolean var61;
      if (var4 != null) {
         if (var4.isFlag84()) {
            var61 = true;
         } else {
            var61 = false;
         }
      } else {
         var61 = false;
      }

      label47: {
         label40: {
            boolean var5 = var61;
            if (this.k.getValue()) {
               float var19 = Helper88.method989(var1);
               float var65 = this.j.getValue();
               if (!(var19 <= var65)) {
                  AutoCrystal var75 = this;
                  Config var76 = var75.config27;
                  Object var77 = var76.getValue();
                  Boolean var78 = (Boolean)var77;
                  boolean var79 = var78;
                  if (!var79) {
                     break label47;
                  }
                  break label40;
               }

               if (!var5) {
                  return this.i.getValue().floatValue();
               }
            }

            AutoCrystal var29 = this;
            Config var30 = var29.config27;
            Object var31 = var30.getValue();
            Boolean var32 = (Boolean)var31;
            boolean var33 = var32;
            if (!var33) {
               break label47;
            }
         }

         for (ItemStack var7 : var1.getArmorItems()) {
            int var8 = var7.getDamage();
            int var9 = var7.getMaxDamage();
            int var46 = var9;
            int var66 = var8;
            float var48 = var46 - var66;
            float var68 = var9;
            float var50 = var48 / var68 * 100.0F;
            float var74 = this.config28.getValue();
            if (var50 < var74) {
               return 1.5;
            }
         }

         AutoCrystal var54 = this;
         Config var55 = var54.config32;
         Object var56 = var55.getValue();
         Float var57 = (Float)var56;
         float var58 = var57;
         return var58;
      }

      AutoCrystal var80 = this;
      Config var81 = var80.config32;
      Object var82 = var81.getValue();
      Float var83 = (Float)var82;
      float var84 = var83;
      return var84;
   }

   private boolean method1028(double var1) {
      if (MINECRAFTCLIENT.player.isCreative()) {
         return false;
      }

      float var12 = MINECRAFTCLIENT.player.getHealth();
      float var29 = MINECRAFTCLIENT.player.getAbsorptionAmount();
      float var7 = var12 + var29;
      if (this.config43.getValue()) {
         double var31 = var7 - 0.5F;
         if (var1 >= var31) {
            return true;
         }

         double var23 = var1;
         AutoCrystal var33 = this;
         Config var34 = var33.config33;
         Object var35 = var34.getValue();
         Float var36 = (Float)var35;
         float var37 = var36;
         double var38 = var37;
         double var48;
         int var25 = (var48 = var23 - var38) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
         if (var25 > 0) {
            return true;
         }
      } else {
         double var40 = var1;
         AutoCrystal var42 = this;
         Config var43 = var42.config33;
         Object var44 = var43.getValue();
         Float var45 = (Float)var44;
         float var46 = var45;
         double var47 = var46;
         double var49;
         int var41 = (var49 = var40 - var47) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
         if (var41 > 0) {
            return true;
         }
      }

      return false;
   }

   private boolean method1029(double var1, LivingEntity var3) {
      if (var3 instanceof PlayerEntity var8) {
         float var9 = Helper88.method989(var8);
         if (var9 <= 2.0F && var9 - var1 < 0.5) {
            Manager13 var25 = Managers.manager13;
            PlayerEntity var38 = var8;
            long var10 = var25.method583(var38);
            if (var10 != -1L) {
               long var31 = System.currentTimeMillis();
               long var43 = var10;
               boolean var37;
               if (var31 - var43 <= 500L) {
                  var37 = true;
               } else {
                  var37 = false;
               }

               return var37;
            }
         }
      }

      return false;
   }

   private boolean method1030(Data14 var1, LivingEntity var2) {
      double var7 = var1.p();
      return this.method1031(var7, var2);
   }

   private boolean method1031(double var1, LivingEntity var3) {
      label46: {
         label50: {
            if (this.config42.getValue()) {
               Helper98 var16 = this.helper98;
               Integer var58 = 500;
               if (var16.method1912(var58)) {
                  return true;
               }

               AutoCrystal var18 = this;
               Config var19 = var18.config41;
               Object var20 = var19.getValue();
               Boolean var21 = (Boolean)var20;
               boolean var22 = var21;
               if (!var22) {
                  break label50;
               }
            } else {
               AutoCrystal var83 = this;
               Config var84 = var83.config41;
               Object var85 = var84.getValue();
               Boolean var86 = (Boolean)var85;
               boolean var87 = var86;
               if (!var87) {
                  break label50;
               }
            }

            if (this.method1029(var1, var3)) {
               return true;
            }

            LivingEntity var26 = var3;
            float var27 = var26.getHealth();
            LivingEntity var61 = var3;
            float var62 = var61.getAbsorptionAmount();
            float var28 = var27 + var62;
            float var8 = var28;
            double var29 = var1;
            float var6 = 1.0F;
            AutoCrystal var73 = this;
            Config var74 = var73.config40;
            Object var75 = var74.getValue();
            Float var76 = (Float)var75;
            float var77 = var76;
            float var66 = var6 + var77;
            double var67 = var66;
            double var31 = var29 * var67;
            float var69 = var8;
            float var78 = 0.5F;
            float var70 = var69 + var78;
            double var71 = var70;
            double var107;
            int var33 = (var107 = var31 - var71) == 0.0 ? 0 : (var107 < 0.0 ? -1 : 1);
            if (var33 >= 0) {
               return true;
            }
            break label46;
         }

         LivingEntity var88 = var3;
         float var89 = var88.getHealth();
         LivingEntity var94 = var3;
         float var95 = var94.getAbsorptionAmount();
         float var90 = var89 + var95;
         float var82 = var90;
         double var91 = var1;
         float var81 = 1.0F;
         AutoCrystal var101 = this;
         Config var102 = var101.config40;
         Object var103 = var102.getValue();
         Float var104 = (Float)var103;
         float var105 = var104;
         float var96 = var81 + var105;
         double var97 = var96;
         double var92 = var91 * var97;
         float var98 = var82;
         float var106 = 0.5F;
         float var99 = var98 + var106;
         double var100 = var99;
         double var108;
         int var93 = (var108 = var92 - var100) == 0.0 ? 0 : (var108 < 0.0 ? -1 : 1);
         if (var93 >= 0) {
            return true;
         }
      }

      if (this.config52.getValue() && var3 instanceof PlayerEntity) {
         Vec3d var80 = var3.getPos();

         for (BlockPos var10 : this.method1035(3.0, var80)) {
            ClientWorld var50 = MINECRAFTCLIENT.world;
            BlockPos var65 = var10;
            if (var50.getBlockState(var65).getBlock() instanceof ShulkerBoxBlock) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean method1032(Hand var1) {
      Interface31 var5 = this.interface312;
      Float var17 = this.config18.getValue() * 25.0F;
      if (!var5.method1912(var17)) {
         return true;
      }

      Hand var18 = Hand.MAIN_HAND;
      boolean var11;
      if (var1 == var18) {
         if (this.getBoolean814()) {
            var11 = true;
         } else {
            var11 = false;
         }
      } else {
         var11 = false;
      }

      return var11;
   }

   private boolean getBoolean814() {
      Blink var2 = Blink.getBlinkModule1255();
      boolean var24;
      if (var2 != null) {
         if (var2.isFlag84()) {
            var24 = true;
         } else {
            var24 = false;
         }
      } else {
         var24 = false;
      }

      boolean var3 = var24;
      if (!this.config16.getValue()) {
         if (this.isFlag415()) {
            return true;
         }

         AutoCrystal var14 = this;
         Config var15 = var14.config17;
         Object var16 = var15.getValue();
         Boolean var17 = (Boolean)var16;
         boolean var18 = var17;
         if (var18) {
            return var3;
         }
      } else {
         AutoCrystal var25 = this;
         Config var26 = var25.config17;
         Object var27 = var26.getValue();
         Boolean var28 = (Boolean)var27;
         boolean var29 = var28;
         if (var29) {
            return var3;
         }
      }

      return !MINECRAFTCLIENT.interactionManager.isBreakingBlock() ? var3 : true;
   }

   public boolean isFlag767() {
      if (!this.getBoolean814()) {
         NORMALSILENTEnum var17 = this.o.getValue();
         if (!this.method1014(var17)) {
            AutoCrystal var18 = this;
            Hand var19 = var18.getHand380();
            if (var19 != null) {
               return true;
            }

            return false;
         }

         if (this.helper112 != null && this.helper112.isFlag84()) {
            return true;
         }
      }

      AutoCrystal var12 = this;
      Hand var13 = var12.getHand380();
      return var13 != null;
   }

   private Vec3d method1033(BlockPos var1) {
      return var1.up().toBottomCenterPos();
   }

   private boolean method576(Entity var1) {
      label73: {
         label46: {
            label54: {
               if (var1 instanceof PlayerEntity) {
                  if (this.config48.getValue()) {
                     return true;
                  }

                  Entity var9 = var1;
                  boolean var10 = Helper88.method576(var9);
                  if (!var10) {
                     break label54;
                  }
               } else {
                  Entity var31 = var1;
                  boolean var32 = Helper88.method576(var31);
                  if (!var32) {
                     break label54;
                  }
               }

               if (this.config49.getValue()) {
                  return true;
               }

               Entity var16 = var1;
               boolean var17 = Helper88.method937(var16);
               if (!var17) {
                  break label73;
               }
               break label46;
            }

            Entity var33 = var1;
            boolean var34 = Helper88.method937(var33);
            if (!var34) {
               break label73;
            }
         }

         if (this.config50.getValue()) {
            return true;
         }

         Entity var23 = var1;
         boolean var24 = Helper88.method938(var23);
         if (!var24) {
            return false;
         }

         return this.config51.getValue();
      }

      Entity var35 = var1;
      boolean var36 = Helper88.method938(var35);
      return !var36 ? false : this.config51.getValue();
   }

   public boolean method603(BlockPos var1) {
      BlockState var4 = MINECRAFTCLIENT.world.getBlockState(var1);
      BlockState var7 = var4;
      Block var12 = Blocks.OBSIDIAN;
      boolean var11;
      if (!var7.isOf(var12)) {
         BlockState var9 = var4;
         Block var13 = Blocks.BEDROCK;
         if (var9.isOf(var13)) {
            var11 = true;
         } else {
            var11 = false;
         }
      } else {
         var11 = true;
      }

      return var11;
   }

   public boolean method696(BlockPos var1) {
      boolean var7;
      if (this.method708(var1)) {
         if (this.method438(var1)) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = false;
      }

      return var7;
   }

   public boolean method708(BlockPos var1) {
      label52: {
         label56: {
            BlockPos var5 = var1.up();
            ClientWorld var10 = MINECRAFTCLIENT.world;
            BlockPos var3 = var5;
            BlockState var6 = var10.getBlockState(var3);
            Object var14 = this.m.getValue();
            NATIVEPROTOCOLEnum var41 = NATIVEPROTOCOLEnum.PROTOCOL;
            EndCrystalEntity var53;
            if (var14 == var41) {
               ClientWorld var17 = MINECRAFTCLIENT.world;
               BlockPos var43 = var5.up();
               if (!var17.isAir(var43)) {
                  return false;
               }

               AutoCrystal var20 = this;
               BlockPos var44 = var5;
               EndCrystalEntity var21 = var20.method1034(var44);
               var53 = var21;
               MinecraftClient var22 = MINECRAFTCLIENT;
               ClientWorld var23 = var22.world;
               BlockPos var45 = var5;
               boolean var24 = var23.isAir(var45);
               if (var24) {
                  break label56;
               }
            } else {
               AutoCrystal var54 = this;
               BlockPos var62 = var5;
               EndCrystalEntity var55 = var54.method1034(var62);
               var53 = var55;
               MinecraftClient var56 = MINECRAFTCLIENT;
               ClientWorld var57 = var56.world;
               BlockPos var63 = var5;
               boolean var58 = var57.isAir(var63);
               if (var58) {
                  break label56;
               }
            }

            BlockState var25 = var6;
            Block var46 = Blocks.FIRE;
            if (!var25.isOf(var46)) {
               return false;
            }

            label42: {
               BlockState var28 = var6;
               Block var47 = Blocks.FIRE;
               if (var28.isOf(var47)) {
                  if (var53 == null) {
                     return false;
                  }

                  EndCrystalEntity var31 = var53;
                  if (var31 == null) {
                     break label42;
                  }
               } else {
                  EndCrystalEntity var59 = var53;
                  if (var59 == null) {
                     break label42;
                  }
               }

               BlockPos var33 = var53.getBlockPos();
               BlockPos var48 = var5;
               if (!var33.equals(var48)) {
                  return false;
               }
            }

            AutoCrystal var35 = this;
            BlockPos var49 = var1;
            BlockPos var50 = var49.up();
            boolean var36 = var35.method711(var50);
            if (!var36) {
               return false;
            }
            break label52;
         }

         AutoCrystal var60 = this;
         BlockPos var64 = var1;
         BlockPos var65 = var64.up();
         boolean var61 = var60.method711(var65);
         if (!var61) {
            return false;
         }
      }

      BlockPos var52 = var1.up(2);
      return this.method711(var52);
   }

   private boolean method711(BlockPos var1) {
      Box var2 = new Box(var1);
      Box var7 = var2;
      ClientWorld var18 = MINECRAFTCLIENT.world;
      Object var83 = null;
      Box var99 = var7;

      for (Entity var10 : var18.getOtherEntities((Entity)var83, var99)) {
         if (var10.isAlive()) {
            if (var10 instanceof ItemEntity && this.config38.getValue()) {
               if (var10.age <= 10) {
                  continue;
               }

               Entity var102 = var10;
               boolean var103 = var102 instanceof EndCrystalEntity;
               if (!var103) {
                  return false;
               }
            } else {
               Entity var39 = var10;
               boolean var40 = var39 instanceof EndCrystalEntity;
               if (!var40) {
                  return false;
               }
            }

            EndCrystalEntity var11 = (EndCrystalEntity)var10;
            Map var45 = this.z;
            Integer var87 = var11.getId();
            Integer var12 = (Integer)var45.get(var87);
            boolean var13 = this.config45.getValue();
            int var82;
            if (this.config46.getValue()) {
               var82 = this.config47.getValue();
            } else {
               var82 = 0;
            }

            int var14 = var82;
            ClientPlayerEntity var89 = MINECRAFTCLIENT.player;
            Vec3d var101 = var11.getPos();
            boolean var4 = var13;
            int var5 = var14;
            double var15 = this.method1011(var89, var101, var4, var5, false);
            if (this.config43.getValue()) {
               double var90 = var15;
               if (this.method1028(var90)) {
                  return false;
               }

               AutoCrystal var69 = this;
               EndCrystalEntity var92 = var11;
               boolean var70 = var69.method1018(var92);
               if (!var70) {
                  return false;
               }
            } else {
               AutoCrystal var104 = this;
               EndCrystalEntity var106 = var11;
               boolean var105 = var104.method1018(var106);
               if (!var105) {
                  return false;
               }
            }

            if (var12 != null) {
               float var75 = var12.intValue();
               float var98 = this.a.getValue() * 10.0F;
               if (var75 > var98) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private EndCrystalEntity method1034(BlockPos var1) {
      Box var2 = new Box(var1);
      Box var4 = var2;
      ClientWorld var6 = MINECRAFTCLIENT.world;
      Object var13 = null;
      Box var18 = var4;
      Stream var9 = var6.getOtherEntities((Entity)var13, var18).stream().filter(AutoCrystal::method936);
      Comparator var16 = Comparator.comparingDouble(AutoCrystal::method648);
      Optional var10 = var9.min(var16);
      Object var17 = null;
      return (EndCrystalEntity)var10.orElse(var17);
   }

   private List<BlockPos> method599(Vec3d var1) {
      double var18 = Math.ceil(this.q.getValue() + 1.0F);
      return this.method1035(var18, var1);
   }

   private List<BlockPos> method1035(double var1, Vec3d var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var15 = var4;

      for (double var16 = -var1; var16 <= var1; var16++) {
         for (double var18 = -var1; var18 <= var1; var18++) {
            for (double var20 = -var1; var20 <= var1; var20++) {
               double var72 = var3.getX();
               double var9 = var16;
               int var76 = (int)(var72 + var9);
               double var77 = var3.getY();
               double var11 = var18;
               int var81 = (int)(var77 + var11);
               double var83 = var3.getZ();
               double var13 = var20;
               int var87 = (int)(var83 + var13);
               Vec3i var65 = new Vec3i(var76, var81, var87);
               BlockPos var45 = new BlockPos(var65);
               BlockPos var22 = var45;
               ArrayList var46 = var15;
               BlockPos var60 = var22;
               boolean var47 = var46.add(var60);
            }
         }
      }

      return var15;
   }

   private Hand getHand380() {
      ItemStack var2 = MINECRAFTCLIENT.player.getOffHandStack();
      ItemStack var3 = Managers.manager6.getItemStack631();
      if (var2.getItem() instanceof EndCrystalItem) {
         return Hand.OFF_HAND;
      }

      Hand var15;
      if (var3.getItem() instanceof EndCrystalItem) {
         var15 = Hand.MAIN_HAND;
      } else {
         var15 = null;
      }

      return var15;
   }

   public float method363() {
      return this.d.getValue();
   }

   public int method77() {
      if (this.deque.isEmpty()) {
         return 0;
      }

      float var3 = 0.0F;
      ArrayList<Long> var4 = Lists.newArrayList(this.deque);
      if (!var4.isEmpty()) {
         for (Long var6 : var4) {
            float var22 = var3;
            float var31 = (float)var6.longValue();
            var3 = var22 + var31;
         }

         float var24 = var3;
         float var34 = var4.size();
         var3 = var24 / var34;
      }

      return (int)var3;
   }

   public void method1036(LivingEntity var1, BlockPos var2) {
      if (var1 != null && !var1.isDead() && this.method438(var2) && this.method603(var2)) {
         Vec3d var9 = this.method1033(var2);
         boolean var10 = this.config45.getValue();
         Set var11 = Set.of(var2);
         int var38;
         if (this.config46.getValue()) {
            var38 = this.config47.getValue();
         } else {
            var38 = 0;
         }

         int var12 = var38;
         ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
         Vec3d var66 = var9;
         boolean var5 = var10;
         Set var6 = var11;
         int var7 = var12;
         double var67 = ErrorInHashHelper3.method2157(var40, var66, var5, var6, var7, false);
         if (!this.method1028(var67)) {
            Hand var15 = this.getHand380();
            double var74 = this.q.getValue().floatValue();
            Direction var80 = Helper144.method2180(var2, var74);
            Vec3d var17 = this.method1022(var2, var80);
            if (var17 == null) {
               var17 = var2.toCenterPos();
            }

            Helper110.setValue362(var17);
            Hand var81 = var15;
            this.method1009(var2, var81);
            Map var57 = this.map;
            Animation var87 = method1089(this.config68.getValue().floatValue());
            Object var58 = var57.put(var2, var87);
            this.x = var2;
         }
      }
   }

   public boolean method709(BlockPos var1, boolean var2) {
      if (MINECRAFTCLIENT.player == null || MINECRAFTCLIENT.world == null) {
         return false;
      }

      if (var1 == null) {
         return false;
      }

      BlockPos var6;
      if (!var2) {
         if (!this.isFlag84()) {
            return false;
         }

         BlockPos var15 = var1;
         BlockPos var16 = var15.down();
         var6 = var16;
         AutoCrystal var17 = this;
         BlockPos var4 = var6;
         boolean var18 = var17.method603(var4);
         if (!var18) {
            return false;
         }
      } else {
         BlockPos var29 = var1;
         BlockPos var30 = var29.down();
         var6 = var30;
         AutoCrystal var31 = this;
         BlockPos var28 = var6;
         boolean var32 = var31.method603(var28);
         if (!var32) {
            return false;
         }
      }

      BlockPos var25 = var6;
      if (!this.method438(var25)) {
         return false;
      }

      BlockPos var26 = var6;
      Hand var27 = this.getHand380();
      this.method1009(var26, var27);
      return true;
   }

   public void setValue974(BlockPos var1) {
      if (var1 != null) {
         Map var7 = this.map5;
         BlockPos var9 = var1.down();
         Long var10 = System.currentTimeMillis();
         Object var8 = var7.put(var9, var10);
      }
   }

   private Vec3d getVec3d349() {
      return MINECRAFTCLIENT.player.getEyePos();
   }

   private static boolean isFlag768() {
      AntiWeakness var1 = AntiWeakness.getAntiWeaknessModule978();
      boolean var5;
      if (var1 != null) {
         if (var1.isFlag87()) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = true;
      }

      return var5;
   }

   static double method648(Entity var0) {
      return MINECRAFTCLIENT.player.distanceTo(var0);
   }

   static boolean method936(Entity var0) {
      return var0 instanceof EndCrystalEntity;
   }

   static double method1037(Data14 var0) {
      ClientPlayerEntity var3 = MINECRAFTCLIENT.player;
      Vec3d var7 = var0.n().toCenterPos();
      return var3.squaredDistanceTo(var7);
   }

   public static Packet<?> method1038(Hand var0, BlockHitResult var1, int var2) {
      return new PlayerInteractBlockC2SPacket(var0, var1, var2);
   }

   static void setValue983(Entity var0) {
      if (MINECRAFTCLIENT.world != null) {
         ClientWorld var6 = MINECRAFTCLIENT.world;
         int var7 = var0.getId();
         RemovalReason var3 = RemovalReason.DISCARDED;
         var6.removeEntity(var7, var3);
      }
   }

   private static BlockHitResult method1088(Vec3d var0, Direction var1, BlockPos var2) {
      return new BlockHitResult(var0, var1, var2, false);
   }

   private static Color method840(int var0) {
      return new Color(255, 255, 255, var0);
   }

   private static Animation method1089(float var0) {
      return new Animation(true, var0);
   }

   private static EndCrystalEntity method1090(World var0) {
      return new EndCrystalEntity(var0, 0.0, 0.0, 0.0);
   }

   static {
      Box var0 = new Box(-1.0, 0.0, -1.0, 1.0, 2.0, 1.0);
      BOX = var0;
   }
}
