package net.hachimi.client.impl.module.hud;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.stream.Stream;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.KMHBPSEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.MOVEHIDEEnum2;
import net.hachimi.client.api.enums.NORMALOLDEnum;
import net.hachimi.client.api.enums.OFFGRADIENTEnum3;
import net.hachimi.client.api.enums.UPDOWNEnum;
import net.hachimi.client.api.module.Hud;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.ChatScreenFillEvent;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.InGameHudRenderEvent;
import net.hachimi.client.impl.event.InGameHudRenderHeldItemTooltipEvent;
import net.hachimi.client.impl.event.InGameHudRenderStatusEffectOverlayEvent;
import net.hachimi.client.impl.event.LivingEntityAddStatusEffectEvent;
import net.hachimi.client.impl.event.LivingEntityRemoveStatusEffectEvent;
import net.hachimi.client.impl.event.MinecraftClient2SetScreenEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.impl.module.FastLatency;
import net.hachimi.client.impl.module.Settings;
import net.hachimi.client.impl.module.Timer;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.CompareToHelper2;
import net.hachimi.client.util.ErrorInHashHelper2;
import net.hachimi.client.util.Helper104;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper134;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringHelper;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Direction.AxisDirection;
import net.minecraft.world.World;

public class HUDLegacy extends Hud {
   private static final Identifier IDENTIFIER = Identifier.of("hachimiclient", "textures/logo.png");
   private static HUDLegacy hUDLegacyModule;
   private final DecimalFormat decimalFormat;
   private final Animation animation1;
   private final ErrorInHashHelper2 errorInHashHelper2;
   private final Map<CompareToHelper2, Animation> z;
   private final Interface31 y;
   private final Animation x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Float> u;
   Config<Boolean> t;
   Config<Boolean> s;
   Config<Boolean> r;
   Config<Boolean> q;
   Config<Boolean> p;
   Config<Boolean> o;
   Config<MOVEHIDEEnum2> n;
   Config<MOVEHIDEEnum2> m;
   Config<Boolean> l;
   Config<Integer> k;
   Config<Integer> j;
   Config<Boolean> i;
   Config<NORMALOLDEnum> h;
   Config<Boolean> g;
   Config<Boolean> f;
   Config<Boolean> e;
   Config<Boolean> d;
   Config<Boolean> c;
   Config<KMHBPSEnum> b;
   Config<Boolean> a;
   Config<Boolean> config13;
   Config<Boolean> config14;
   Config<Boolean> config15;
   Config<UPDOWNEnum> config16;
   Config<OFFGRADIENTEnum3> config17;
   Config<Color> config18;
   Config<Float> config19;
   Config<Integer> config20;
   Config<Integer> config21;
   Config<Float> config22;
   private long longVal;
   private float floatVal;
   private float floatVal23;
   private float floatVal24;
   private float floatVal25;
   private boolean flag;

   public HUDLegacy() {
      super("HUDLegacy", "Displays the HUD (heads up display) screen.");
      DecimalFormat var52 = new DecimalFormat("0.0#");
      this.decimalFormat = var52;
      LINEARSINEINEnum var233 = LINEARSINEINEnum.CUBIC_OUT;
      Animation var53 = new Animation(false, 200.0F, var233);
      this.animation1 = var53;
      ErrorInHashHelper2 var54 = new ErrorInHashHelper2();
      this.errorInHashHelper2 = var54;
      ConcurrentSkipListMap var55 = new ConcurrentSkipListMap();
      this.z = var55;
      Helper98 var56 = new Helper98();
      this.y = var56;
      LINEARSINEINEnum var234 = LINEARSINEINEnum.LINEAR;
      Animation var57 = new Animation(false, 300.0F, var234);
      this.x = var57;
      Boolean var332 = true;
      BooleanConfig var126 = new BooleanConfig("Watermark", "Displays client name and version watermark", var332);
      Config var59 = this.register(var126);
      this.w = var59;
      Boolean var336 = true;
      BooleanConfig var127 = new BooleanConfig("Logo", "Replace watermark with logo", var336, () -> this.w.getValue());
      Config var61 = this.register(var127);
      this.v = var61;
      Float var339 = 0.1F;
      Float var454 = 1.0F;
      Float var509 = 3.0F;
      NumberConfig var128 = new NumberConfig<>("Scale", "", var339, var454, var509, () -> {
         boolean var11;
         if (this.w.getValue()) {
            if (this.v.getValue()) {
               var11 = true;
            } else {
               var11 = false;
            }
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var63 = this.register(var128);
      this.u = var63;
      Boolean var343 = true;
      BooleanConfig var129 = new BooleanConfig("ServerStatus", "Displays warning for server connection status", var343);
      Config var65 = this.register(var129);
      this.t = var65;
      Boolean var347 = true;
      BooleanConfig var130 = new BooleanConfig("Direction", "Displays facing direction", var347);
      Config var67 = this.register(var130);
      this.s = var67;
      Boolean var351 = false;
      BooleanConfig var131 = new BooleanConfig("Rotation", "Displays player yaw and pitch", var351, () -> this.s.getValue());
      Config var69 = this.register(var131);
      this.r = var69;
      Boolean var355 = true;
      BooleanConfig var132 = new BooleanConfig("Armor", "Displays player equipped armor and durability", var355);
      Config var71 = this.register(var132);
      this.q = var71;
      Boolean var359 = false;
      BooleanConfig var133 = new BooleanConfig("ArmorDurability", "Displays player equipped armor durability", var359, () -> this.q.getValue());
      Config var73 = this.register(var133);
      this.p = var73;
      Boolean var363 = false;
      BooleanConfig var134 = new BooleanConfig("Totems", "Displays player totems", var363);
      Config var75 = this.register(var134);
      this.o = var75;
      MOVEHIDEEnum2 var366 = MOVEHIDEEnum2.HIDE;
      MOVEHIDEEnum2[] var466 = MOVEHIDEEnum2.values();
      EnumConfig var135 = new EnumConfig<>("PotionHud", "Renders the Minecraft potion Hud", var366, var466);
      Config var77 = this.register(var135);
      this.n = var77;
      MOVEHIDEEnum2 var369 = MOVEHIDEEnum2.HIDE;
      MOVEHIDEEnum2[] var468 = MOVEHIDEEnum2.values();
      EnumConfig var136 = new EnumConfig<>("ItemName", "Renders the Minecraft item name display", var369, var468);
      Config var79 = this.register(var136);
      this.m = var79;
      Boolean var372 = false;
      BooleanConfig var137 = new BooleanConfig("DynamicY", "", var372, () -> {
         Object var4 = this.m.getValue();
         MOVEHIDEEnum2 var2 = MOVEHIDEEnum2.MOVE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var81 = this.register(var137);
      this.l = var81;
      Integer var375 = -200;
      Integer var472 = 0;
      Integer var511 = 200;
      NumberConfig var138 = new NumberConfig<>("YOffset", "", var375, var472, var511, () -> {
         Object var4 = this.m.getValue();
         MOVEHIDEEnum2 var2 = MOVEHIDEEnum2.MOVE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var83 = this.register(var138);
      this.k = var83;
      Integer var378 = -200;
      Integer var474 = 0;
      Integer var513 = 200;
      NumberConfig var139 = new NumberConfig<>("XOffset", "", var378, var474, var513, () -> {
         Object var4 = this.m.getValue();
         MOVEHIDEEnum2 var2 = MOVEHIDEEnum2.MOVE;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var85 = this.register(var139);
      this.j = var85;
      Boolean var382 = true;
      BooleanConfig var140 = new BooleanConfig("PotionEffects", "Displays active potion effects", var382);
      Config var87 = this.register(var140);
      this.i = var87;
      NORMALOLDEnum var385 = NORMALOLDEnum.NORMAL;
      NORMALOLDEnum[] var477 = NORMALOLDEnum.values();
      EnumConfig var141 = new EnumConfig<>("PotionColors", "Displays active potion colors", var385, var477, () -> this.i.getValue());
      Config var89 = this.register(var141);
      this.h = var89;
      Boolean var389 = false;
      BooleanConfig var142 = new BooleanConfig("Durability", "Displays the current held items durability", var389);
      Config var91 = this.register(var142);
      this.g = var91;
      Boolean var393 = true;
      BooleanConfig var143 = new BooleanConfig("Coords", "Displays world coordinates", var393);
      Config var93 = this.register(var143);
      this.f = var93;
      Boolean var397 = true;
      BooleanConfig var144 = new BooleanConfig("NetherCoords", "Displays nether coordinates", var397, () -> this.f.getValue());
      Config var95 = this.register(var144);
      this.e = var95;
      Boolean var401 = false;
      BooleanConfig var145 = new BooleanConfig("ServerBrand", "Displays the current server brand", var401);
      Config var97 = this.register(var145);
      this.d = var97;
      Boolean var405 = false;
      BooleanConfig var146 = new BooleanConfig("Chests", "Displays the amount of chests in your render distance", var405);
      Config var99 = this.register(var146);
      this.c = var99;
      KMHBPSEnum var408 = KMHBPSEnum.K_M_H;
      KMHBPSEnum[] var486 = KMHBPSEnum.values();
      EnumConfig var147 = new EnumConfig<>("Speed", "Displays the current movement speed of the player", var408, var486);
      Config var101 = this.register(var147);
      this.b = var101;
      Boolean var412 = true;
      BooleanConfig var148 = new BooleanConfig("Ping", "Display server response time in ms", var412);
      Config var103 = this.register(var148);
      this.a = var103;
      Boolean var416 = true;
      BooleanConfig var149 = new BooleanConfig("TPS", "Displays server ticks per second", var416);
      Config var105 = this.register(var149);
      this.config13 = var105;
      Boolean var420 = false;
      BooleanConfig var150 = new BooleanConfig("Packets", "Displays outbound packets per second", var420);
      Config var107 = this.register(var150);
      this.config14 = var107;
      Boolean var424 = true;
      BooleanConfig var151 = new BooleanConfig("FPS", "Displays game FPS", var424);
      Config var109 = this.register(var151);
      this.config15 = var109;
      UPDOWNEnum var427 = UPDOWNEnum.UP;
      UPDOWNEnum[] var492 = UPDOWNEnum.values();
      EnumConfig var152 = new EnumConfig<>("Rendering", "The rendering mode of the HUD", var427, var492);
      Config var111 = this.register(var152);
      this.config16 = var111;
      OFFGRADIENTEnum3 var430 = OFFGRADIENTEnum3.OFF;
      OFFGRADIENTEnum3[] var494 = OFFGRADIENTEnum3.values();
      EnumConfig var153 = new EnumConfig<>("Rainbow", "The rendering mode for rainbow", var430, var494);
      Config var113 = this.register(var153);
      this.config17 = var113;
      Color var433 = Color.WHITE;
      ColorConfig var154 = new ColorConfig("GradientColor", "The color of the rainbow gradient", var433, false, false, () -> {
         Object var4 = this.config17.getValue();
         OFFGRADIENTEnum3 var2 = OFFGRADIENTEnum3.GRADIENT;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var115 = this.register(var154);
      this.config18 = var115;
      Float var437 = 0.1F;
      Float var499 = 50.0F;
      Float var518 = 100.0F;
      NumberConfig var155 = new NumberConfig<>("Rainbow-Speed", "The speed for the rainbow color cycling", var437, var499, var518, () -> {
         Object var4 = this.config17.getValue();
         OFFGRADIENTEnum3 var2 = OFFGRADIENTEnum3.OFF;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var117 = this.register(var155);
      this.config19 = var117;
      Integer var441 = 0;
      Integer var502 = 35;
      Integer var520 = 100;
      NumberConfig var156 = new NumberConfig<>("Rainbow-Saturation", "The saturation of rainbow colors", var441, var502, var520, () -> {
         Object var4 = this.config17.getValue();
         OFFGRADIENTEnum3 var2 = OFFGRADIENTEnum3.OFF;
         boolean var9;
         if (var4 != var2) {
            Object var7 = this.config17.getValue();
            OFFGRADIENTEnum3 var10 = OFFGRADIENTEnum3.GRADIENT;
            if (var7 != var10) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var119 = this.register(var156);
      this.config20 = var119;
      Integer var445 = 0;
      Integer var505 = 100;
      Integer var522 = 100;
      NumberConfig var157 = new NumberConfig<>("Rainbow-Brightness", "The brightness of rainbow colors", var445, var505, var522, () -> {
         Object var4 = this.config17.getValue();
         OFFGRADIENTEnum3 var2 = OFFGRADIENTEnum3.OFF;
         if (var4 != var2) {
            Object var7 = this.config17.getValue();
            OFFGRADIENTEnum3 var10 = OFFGRADIENTEnum3.GRADIENT;
            if (var7 != var10) {
               boolean var11 = true;
               return var11;
            }
         }

         boolean var9 = false;
         return var9;
      });
      Config var121 = this.register(var157);
      this.config21 = var121;
      Float var449 = 0.1F;
      Float var508 = 40.0F;
      Float var524 = 100.0F;
      NumberConfig var158 = new NumberConfig<>("Rainbow-Difference", "The difference offset for rainbow colors", var449, var508, var524, () -> {
         Object var4 = this.config17.getValue();
         OFFGRADIENTEnum3 var2 = OFFGRADIENTEnum3.OFF;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var123 = this.register(var158);
      this.config22 = var123;
      hUDLegacyModule = this;
   }

   public static HUDLegacy getHUDLegacyModule873() {
      return hUDLegacyModule;
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      LivingEntity var4 = var1.getLivingEntity372();
      ClientPlayerEntity var7 = MINECRAFTCLIENT.player;
      if (var4 == var7) {
         this.z.clear();
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.z.clear();
   }

   @EventListener
   public void onChatScreenFillEvent(ChatScreenFillEvent var1) {
      var1.cancel();
      float var8 = (float)this.animation1.method2029();
      var1.setValue358(var8);
   }

   @EventListener
   public void onInGameHudRenderEvent(InGameHudRenderEvent var1) {
      this.errorInHashHelper2.execute1903();
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            for (Entry var1472 : this.z.entrySet()) {
               CompareToHelper2 var1475 = (CompareToHelper2)var1472.getKey();
               Animation var1476 = (Animation)var1472.getValue();
               var1475.execute891();
               ClientPlayerEntity var606 = MINECRAFTCLIENT.player;
               RegistryEntry var863 = var1475.getRegistryEntry893();
               if (var606.getStatusEffect(var863) == null && var1476.method2029() < 0.009999999776482582) {
                  Map var613 = this.z;
                  CompareToHelper2 var864 = var1475;
                  Object var614 = var613.remove(var864);
               }
            }

            if (!MINECRAFTCLIENT.options.hudHidden) {
               DrawContext var1471 = var1.getDrawContext386();
               Window var14 = MINECRAFTCLIENT.getWindow();
               if (this.t.getValue()) {
                  Animation var53 = this.x;
                  Interface31 var618 = this.y;
                  Integer var866 = 1000;
                  boolean var619 = var618.method1912(var866);
                  var53.setValue2027(var619);
                  Object[] var622 = new Object[1];
                  DecimalFormat var6 = DECIMALFORMAT;
                  double var1317 = this.y.method1914() / 1000.0;
                  String var1162 = var6.format(var1317);
                  var622[0] = var1162;
                  String var15 = String.format("§fServer not responding §7(§r%s.s§7)", var622);
                  int var16 = Helper12.method71(var15);
                  float var67 = MathHelper.clamp(((float)this.y.method1914() - 1000.0F) / 5000.0F, 0.0F, 1.0F);
                  Color var626 = Color.RED;
                  Color var869 = Color.GREEN;
                  Color var18 = Helper116.method1981(var67, var626, var869);
                  double var872 = this.x.method2029();
                  int var19 = (int)(255.0 * var872);
                  DrawContext var627 = var1471;
                  String var874 = var15;
                  float var1030 = var14.getScaledWidth() / 2.0F;
                  float var1166 = var16 / 2.0F;
                  float var1031 = var1030 - var1166;
                  int var1321 = var18.getRGB();
                  float var1386 = var19;
                  int var1322 = Helper116.method1987(var1321, var1386);
                  this.method195(var627, var874, var1031, 4.0F, var1322);
               }

               this.longVal = 0L;
               this.floatVal = 2.0F;
               float var632 = this.floatVal;
               this.floatVal23 = var632;
               int var634 = var14.getScaledHeight();
               int var875 = Helper12.method76();
               float var636 = var634 - var875;
               this.floatVal24 = var636;
               float var638 = this.floatVal24;
               this.floatVal25 = var638;
               HUDLegacy var80 = this;
               Object var641 = this.config16.getValue();
               UPDOWNEnum var876 = UPDOWNEnum.UP;
               boolean var865;
               if (var641 == var876) {
                  var865 = true;
               } else {
                  var865 = false;
               }

               var80.flag = var865;
               float var642 = this.floatVal24;
               double var1170 = this.animation1.method2029();
               float var881 = (float)(14.0 * var1170);
               float var643 = var642 - var881;
               this.floatVal24 = var643;
               float var644 = this.floatVal25;
               double var1174 = this.animation1.method2029();
               float var886 = (float)(14.0 * var1174);
               float var645 = var644 - var886;
               this.floatVal25 = var645;
               Object var85 = this.n.getValue();
               MOVEHIDEEnum2 var646 = MOVEHIDEEnum2.MOVE;
               if (var85 == var646 && !MINECRAFTCLIENT.player.getStatusEffects().isEmpty()) {
                  float var648 = this.floatVal23 + 27.0F;
                  this.floatVal23 = var648;
               }

               Stream<Module> var93 = Managers.manager2.getList530().stream();
               Class<Toggle> var649 = Toggle.class;
               Object var888 = Objects.requireNonNull(var649);
               Stream<Module> var94 = var93.filter(var649::isInstance);
               Class<Toggle> var651 = Toggle.class;
               Object var889 = Objects.requireNonNull(var651);
               long var1473 = var94.map(var651::cast).filter(HUDLegacy::method880).count();
               if (this.w.getValue()) {
                  if (this.v.getValue()) {
                     long var654 = var1473;
                     long var1033 = this.longVal;
                     long var656 = var654 - var1033;
                     int var1477 = this.method803(var656);
                     float var115 = (var1477 >> 16 & 0xFF) / 255.0F;
                     float var665 = (var1477 >> 8 & 0xFF) / 255.0F;
                     float var896 = (var1477 & 0xFF) / 255.0F;
                     RenderSystem.setShaderColor(var115, var665, var896, 1.0F);
                     RenderSystem.enableBlend();
                     float var1495 = this.u.getValue();
                     float var666 = var1495;
                     int var1507 = (int)(75.0F * var666);
                     float var667 = var1495;
                     int var20 = (int)(27.0F * var667);
                     DrawContext var127 = var1471;
                     Identifier var668 = IDENTIFIER;
                     int var1040 = (int)this.floatVal;
                     int var1387 = var1507;
                     int var1454 = var20;
                     int var11 = var1507;
                     int var12 = var20;
                     var127.drawTexture(var668, 2, var1040, 0.0F, 0.0F, var1387, var1454, var11, var12);
                     RenderSystem.disableBlend();
                     RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                  } else {
                     DrawContext var861 = var1471;
                     Object[] var1160 = new Object[]{"Hachimi", "2.0"};
                     String var1024 = String.format("%s §f%s", var1160);
                     float var1308 = this.floatVal;
                     long var1450 = var1473;
                     long var1469 = this.longVal;
                     long var1452 = var1450 - var1469;
                     int var1385 = this.method803(var1452);
                     this.method195(var861, var1024, 2.0F, var1308, var1385);
                  }

                  float var670 = this.floatVal;
                  float var900 = Helper12.method76();
                  float var671 = var670 + var900;
                  this.floatVal = var671;
               }

               if (this.f.getValue()) {
                  double var1478 = MINECRAFTCLIENT.player.getX();
                  double var1508 = MINECRAFTCLIENT.player.getY();
                  double var21 = MINECRAFTCLIENT.player.getZ();
                  String var616;
                  if (this.e.getValue()) {
                     var616 = "§7[§f%s, %s§7]";
                  } else {
                     var616 = "";
                  }

                  String var23 = "XYZ §f%s, %s, %s " + var616;
                  RegistryKey var155 = MINECRAFTCLIENT.world.getRegistryKey();
                  RegistryKey var672 = World.NETHER;
                  boolean var156;
                  if (var155 == var672) {
                     var156 = true;
                  } else {
                     var156 = false;
                  }

                  boolean var24 = var156;
                  String var615;
                  if (var24) {
                     DecimalFormat var158 = DECIMALFORMAT;
                     double var675 = var1478 * 8.0;
                     var615 = var158.format(var675);
                  } else {
                     DecimalFormat var592 = DECIMALFORMAT;
                     double var858 = var1478 / 8.0;
                     var615 = var592.format(var858);
                  }

                  String var25 = var615;
                  String var161;
                  if (var24) {
                     DecimalFormat var591 = DECIMALFORMAT;
                     double var854 = var21 * 8.0;
                     var161 = var591.format(var854);
                  } else {
                     DecimalFormat var160 = DECIMALFORMAT;
                     double var679 = var21 / 8.0;
                     var161 = var160.format(var679);
                  }

                  String var26 = var161;
                  DrawContext var681 = var1471;
                  String var901 = var23;
                  Object[] var1047 = new Object[5];
                  DecimalFormat var1388 = DECIMALFORMAT;
                  double var1455 = var1478;
                  String var1389 = var1388.format(var1455);
                  var1047[0] = var1389;
                  DecimalFormat var1390 = DECIMALFORMAT;
                  double var1457 = var1508;
                  String var1391 = var1390.format(var1457);
                  var1047[1] = var1391;
                  DecimalFormat var1392 = DECIMALFORMAT;
                  double var1459 = var21;
                  String var1393 = var1392.format(var1459);
                  var1047[2] = var1393;
                  String var1394 = var25;
                  var1047[3] = var1394;
                  String var1395 = var26;
                  var1047[4] = var1395;
                  String var902 = String.format(var901, var1047);
                  float var1178 = this.floatVal24;
                  long var1397 = this.longVal;
                  int var1330 = this.method803(var1397);
                  this.method195(var681, var902, 2.0F, var1178, var1330);
                  float var682 = this.floatVal24;
                  float var904 = Helper12.method76();
                  float var683 = var682 - var904;
                  this.floatVal24 = var683;
               }

               if (this.s.getValue()) {
                  Direction var1480 = MINECRAFTCLIENT.player.getHorizontalFacing();
                  String var1496 = TWOBTWOTHelper.method2063(var1480);
                  String var1510 = TWOBTWOTHelper.method2064(var1480.getAxis());
                  Object[] var686 = new Object[1];
                  Integer var1183 = (int)MathHelper.wrapDegrees(Managers.manager8.method366());
                  var686[0] = var1183;
                  String var1524 = String.format(", %s", var686);
                  AxisDirection var181 = var1480.getDirection();
                  AxisDirection var687 = AxisDirection.POSITIVE;
                  String var590;
                  if (var181 == var687) {
                     var590 = "+";
                  } else {
                     var590 = "-";
                  }

                  String var1531 = var590;
                  HUDLegacy var183 = this;
                  DrawContext var689 = var1471;
                  String var908 = "%s §7[§f%s%s%s§7]";
                  Object[] var1052 = new Object[4];
                  String var1399 = var1496;
                  var1052[0] = var1399;
                  String var1400 = var1510;
                  var1052[1] = var1400;
                  String var1401 = var1531;
                  var1052[2] = var1401;
                  byte var1334 = 3;
                  String var1445;
                  if (this.r.getValue()) {
                     var1445 = var1524;
                  } else {
                     var1445 = "";
                  }

                  var1052[var1334] = var1445;
                  String var909 = String.format(var908, var1052);
                  float var1186 = this.floatVal24;
                  long var1408 = this.longVal;
                  int var1336 = this.method803(var1408);
                  var183.method195(var689, var909, 2.0F, var1186, var1336);
               }

               label374: {
                  if (this.i.getValue()) {
                     for (Entry var1497 : this.z.entrySet()) {
                        CompareToHelper2 var1511 = (CompareToHelper2)var1497.getKey();
                        Animation var1525 = (Animation)var1497.getValue();
                        StatusEffect var1532 = var1511.getRegistryEntry893().value();
                        StatusEffect var208 = var1532;
                        Object var691 = StatusEffects.NIGHT_VISION.value();
                        if (var208 != var691) {
                           String var1540;
                           String var1544;
                           if (var1511.method895() == -1) {
                              var1540 = "Inf";
                              var1544 = "";
                           } else {
                              int var251 = MathHelper.floor(var1511.method895());
                              float var723 = MINECRAFTCLIENT.world.getTickManager().getTickRate();
                              var1540 = StringHelper.formatTicks(var251, var723);
                              String var259;
                              if (var1511.method894() + 1 > 1) {
                                 var259 = var1511.method894() + 1 + " ";
                              } else {
                                 var259 = "";
                              }

                              var1544 = var259;
                           }

                           Object[] var696 = new Object[3];
                           String var1189 = var1532.getName().getString();
                           var696[0] = var1189;
                           String var1190 = var1544;
                           var696[1] = var1190;
                           String var1191 = var1540;
                           var696[2] = var1191;
                           String var1545 = String.format("%s %s§f%s", var696);
                           float var221 = Helper12.method71(var1545) + 1.0F;
                           float var701 = (float)var1525.method2029();
                           float var1554 = var221 * var701;
                           double var913 = var1525.method2029();
                           int var27 = (int)(255.0 * var913);
                           int var243;
                           switch ((NORMALOLDEnum)this.h.getValue()) {
                              case NORMAL:
                                 int var245 = var1532.getColor();
                                 int var719 = var27;
                                 var243 = Helper116.method1984(var245, var719);
                                 break;
                              case OLD:
                                 String var704 = var1511.getRegistryEntry893().getIdAsString();
                                 StatusEffect var915 = var1532;
                                 int var234 = this.method809(var704, var915);
                                 int var705 = var27;
                                 var243 = Helper116.method1984(var234, var705);
                                 break;
                              case OFF:
                                 long var716 = this.longVal;
                                 int var242 = this.method803(var716);
                                 int var718 = var27;
                                 var243 = Helper116.method1984(var242, var718);
                                 break;
                              default:
                                 Object var921 = null;
                                 Object var1063 = null;
                                 MatchException var246 = new MatchException((String)var921, (Throwable)var1063);
                                 throw var246;
                           }

                           int var28 = var243;
                           HUDLegacy var235 = this;
                           DrawContext var706 = var1471;
                           String var916 = var1545;
                           float var1059 = var14.getScaledWidth();
                           float var1192 = var1554;
                           float var1060 = var1059 - var1192;
                           float var1311;
                           if (this.flag) {
                              var1311 = this.floatVal25;
                           } else {
                              var1311 = this.floatVal23;
                           }

                           int var1337 = var28;
                           float var1413 = (float)var1525.method2029();
                           int var1338 = Helper116.method1987(var1337, var1413);
                           var235.method195(var706, var916, var1060, var1311, var1338);
                           if (this.flag) {
                              float var707 = this.floatVal25;
                              float var918 = Helper12.method76();
                              float var708 = var707 - var918;
                              this.floatVal25 = var708;
                           } else {
                              float var713 = this.floatVal23;
                              float var920 = Helper12.method76();
                              float var714 = var713 + var920;
                              this.floatVal23 = var714;
                           }

                           long var711 = this.longVal + 1L;
                           this.longVal = var711;
                        }
                     }

                     HUDLegacy var260 = this;
                     Config var261 = var260.d;
                     Object var262 = var261.getValue();
                     Boolean var263 = (Boolean)var262;
                     boolean var264 = var263;
                     if (!var264) {
                        break label374;
                     }
                  } else {
                     HUDLegacy var1557 = this;
                     Config var1558 = var1557.d;
                     Object var1559 = var1558.getValue();
                     Boolean var1560 = (Boolean)var1559;
                     boolean var1561 = var1560;
                     if (!var1561) {
                        break label374;
                     }
                  }

                  String var1482 = MINECRAFTCLIENT.player.networkHandler.getBrand();
                  int var1498 = Helper12.method71(var1482);
                  HUDLegacy var271 = this;
                  DrawContext var727 = var1471;
                  String var922 = var1482;
                  int var1065 = var14.getScaledWidth();
                  int var1197 = var1498;
                  float var1068 = var1065 - var1197 - 1.0F;
                  float var1202;
                  if (this.flag) {
                     var1202 = this.floatVal25;
                  } else {
                     var1202 = this.floatVal23;
                  }

                  long var1415 = this.longVal;
                  int var1340 = this.method803(var1415);
                  var271.method195(var727, var922, var1068, var1202, var1340);
                  if (this.flag) {
                     float var728 = this.floatVal25;
                     float var924 = Helper12.method76();
                     float var729 = var728 - var924;
                     this.floatVal25 = var729;
                  } else {
                     float var849 = this.floatVal23;
                     float var1019 = Helper12.method76();
                     float var850 = var849 + var1019;
                     this.floatVal23 = var850;
                  }

                  long var732 = this.longVal + 1L;
                  this.longVal = var732;
               }

               Object var278 = this.b.getValue();
               KMHBPSEnum var734 = KMHBPSEnum.OFF;
               if (var278 != var734) {
                  double var281 = MINECRAFTCLIENT.player.getX();
                  double var927 = MINECRAFTCLIENT.player.prevX;
                  double var1483 = var281 - var927;
                  double var287 = MINECRAFTCLIENT.player.getZ();
                  double var931 = MINECRAFTCLIENT.player.prevZ;
                  double var1512 = var287 - var931;
                  float var587;
                  if (Timer.getTimerModule1346() != null) {
                     if (Timer.getTimerModule1346().isFlag84()) {
                        var587 = Timer.getTimerModule1346().method137();
                     } else {
                        var587 = 1.0F;
                     }
                  } else {
                     var587 = 1.0F;
                  }

                  float var1533 = var587;
                  Object var297 = this.b.getValue();
                  KMHBPSEnum var735 = KMHBPSEnum.K_M_H;
                  double var1541;
                  if (var297 == var735) {
                     double var298 = var1483;
                     double var933 = var1483;
                     double var300 = var298 * var933;
                     double var935 = var1512;
                     double var1203 = var1512;
                     double var937 = var935 * var1203;
                     double var310 = Math.sqrt(var300 + var937) / 1000.0 / 1.388888888888889E-5;
                     double var944 = var1533;
                     var1541 = var310 * var944;
                  } else {
                     double var1493 = var1483 * 20.0;
                     double var1521 = var1512 * 20.0;
                     double var575 = var1493;
                     double var1009 = var1493;
                     double var577 = var575 * var1009;
                     double var1011 = var1521;
                     double var1303 = var1521;
                     double var1013 = var1011 * var1303;
                     double var583 = Math.abs(Math.sqrt(var577 + var1013));
                     double var1016 = var1533;
                     var1541 = var583 * var1016;
                  }

                  Object var316 = this.b.getValue();
                  KMHBPSEnum var736 = KMHBPSEnum.K_M_H;
                  String var566;
                  if (var316 == var736) {
                     var566 = "km/h";
                  } else {
                     var566 = "b/s";
                  }

                  String var1549 = var566;
                  Object[] var740 = new Object[2];
                  DecimalFormat var1206 = this.decimalFormat;
                  double var1341 = var1541;
                  String var1207 = var1206.format(var1341);
                  var740[0] = var1207;
                  String var1208 = var1549;
                  var740[1] = var1208;
                  String var1552 = String.format("Speed §f%s%s", var740);
                  int var1555 = Helper12.method71(var1552);
                  HUDLegacy var323 = this;
                  DrawContext var741 = var1471;
                  String var948 = var1552;
                  int var1074 = var14.getScaledWidth();
                  int var1209 = var1555;
                  float var1077 = var1074 - var1209 - 1.0F;
                  float var1214;
                  if (this.flag) {
                     var1214 = this.floatVal25;
                  } else {
                     var1214 = this.floatVal23;
                  }

                  long var1418 = this.longVal;
                  int var1344 = this.method803(var1418);
                  var323.method195(var741, var948, var1077, var1214, var1344);
                  if (this.flag) {
                     float var846 = this.floatVal25;
                     float var1003 = Helper12.method76();
                     float var847 = var846 - var1003;
                     this.floatVal25 = var847;
                  } else {
                     float var742 = this.floatVal23;
                     float var950 = Helper12.method76();
                     float var743 = var742 + var950;
                     this.floatVal23 = var743;
                  }

                  long var746 = this.longVal + 1L;
                  this.longVal = var746;
               }

               if (this.g.getValue() && MINECRAFTCLIENT.player.getMainHandStack().isDamageable()) {
                  int var1485 = MINECRAFTCLIENT.player.getMainHandStack().getMaxDamage();
                  int var1499 = MINECRAFTCLIENT.player.getMainHandStack().getDamage();
                  int var345 = var1485;
                  int var748 = var1499;
                  String var1514 = String.valueOf(var345 - var748);
                  int var1526 = Helper12.method71("Durability ");
                  int var1534 = Helper12.method71(var1514);
                  int var353 = var1485;
                  int var750 = var1499;
                  float var355 = var353 - var750;
                  float var752 = var1485;
                  Color var1537 = Helper116.method1980(var355 / var752 * 120.0F, 100.0F, 50.0F, 1.0F);
                  HUDLegacy var359 = this;
                  DrawContext var755 = var1471;
                  String var954 = "Durability ";
                  int var1083 = var14.getScaledWidth();
                  int var1216 = var1526;
                  int var1084 = var1083 - var1216;
                  int var1217 = var1534;
                  float var1087 = var1084 - var1217 - 1.0F;
                  float var1310;
                  if (this.flag) {
                     var1310 = this.floatVal25;
                  } else {
                     var1310 = this.floatVal23;
                  }

                  long var1421 = this.longVal;
                  int var1346 = this.method803(var1421);
                  var359.method195(var755, var954, var1087, var1310, var1346);
                  HUDLegacy var360 = this;
                  DrawContext var756 = var1471;
                  String var955 = var1514;
                  int var1089 = var14.getScaledWidth();
                  int var1222 = var1534;
                  float var1092 = var1089 - var1222 - 1.0F;
                  float var1300;
                  if (this.flag) {
                     var1300 = this.floatVal25;
                  } else {
                     var1300 = this.floatVal23;
                  }

                  int var1348 = var1537.getRGB();
                  var360.method195(var756, var955, var1092, var1300, var1348);
                  if (this.flag) {
                     float var757 = this.floatVal25;
                     float var957 = Helper12.method76();
                     float var758 = var757 - var957;
                     this.floatVal25 = var758;
                  } else {
                     float var844 = this.floatVal23;
                     float var1001 = Helper12.method76();
                     float var845 = var844 + var1001;
                     this.floatVal23 = var845;
                  }

                  long var761 = this.longVal + 1L;
                  this.longVal = var761;
               }

               if (this.a.getValue()) {
                  int var617;
                  if (FastLatency.getFastLatencyModule1265() != null) {
                     if (FastLatency.getFastLatencyModule1265().isFlag84()) {
                        var617 = (int)FastLatency.getFastLatencyModule1265().method808();
                     } else {
                        SingleplayerManager var562 = Managers.singleplayerManager;
                        var617 = var562.method76();
                     }
                  } else {
                     SingleplayerManager var1567 = Managers.singleplayerManager;
                     var617 = var1567.method76();
                  }

                  int var1486 = var617;
                  Object[] var765 = new Object[1];
                  Integer var1228 = var1486;
                  var765[0] = var1228;
                  String var1500 = String.format("Ping §f%dms", var765);
                  int var1515 = Helper12.method71(var1500);
                  HUDLegacy var381 = this;
                  DrawContext var766 = var1471;
                  String var959 = var1500;
                  int var1097 = var14.getScaledWidth();
                  int var1229 = var1515;
                  float var1100 = var1097 - var1229 - 1.0F;
                  float var1309;
                  if (this.flag) {
                     var1309 = this.floatVal25;
                  } else {
                     var1309 = this.floatVal23;
                  }

                  long var1424 = this.longVal;
                  int var1350 = this.method803(var1424);
                  var381.method195(var766, var959, var1100, var1309, var1350);
                  if (this.flag) {
                     float var842 = this.floatVal25;
                     float var999 = Helper12.method76();
                     float var843 = var842 - var999;
                     this.floatVal25 = var843;
                  } else {
                     float var767 = this.floatVal23;
                     float var961 = Helper12.method76();
                     float var768 = var767 + var961;
                     this.floatVal23 = var768;
                  }

                  long var771 = this.longVal + 1L;
                  this.longVal = var771;
               }

               if (this.config14.getValue()) {
                  Object[] var775 = new Object[2];
                  Integer var1236 = Managers.singleplayerManager.method77();
                  var775[0] = var1236;
                  Integer var1239 = Managers.singleplayerManager.method396();
                  var775[1] = var1239;
                  String var1487 = String.format("Packets §f%s->%s", var775);
                  int var1501 = Helper12.method71(var1487);
                  HUDLegacy var396 = this;
                  DrawContext var776 = var1471;
                  String var963 = var1487;
                  int var1106 = var14.getScaledWidth();
                  int var1240 = var1501;
                  float var1109 = var1106 - var1240 - 1.0F;
                  float var1245;
                  if (this.flag) {
                     var1245 = this.floatVal25;
                  } else {
                     var1245 = this.floatVal23;
                  }

                  long var1427 = this.longVal;
                  int var1352 = this.method803(var1427);
                  var396.method195(var776, var963, var1109, var1245, var1352);
                  if (this.flag) {
                     float var840 = this.floatVal25;
                     float var997 = Helper12.method76();
                     float var841 = var840 - var997;
                     this.floatVal25 = var841;
                  } else {
                     float var777 = this.floatVal23;
                     float var965 = Helper12.method76();
                     float var778 = var777 + var965;
                     this.floatVal23 = var778;
                  }

                  long var781 = this.longVal + 1L;
                  this.longVal = var781;
               }

               if (this.config13.getValue()) {
                  float var1488 = Managers.manager4.method366();
                  float var1502 = Managers.manager4.method363();
                  String var411 = "TPS §f%s §7[§f%s§7]";
                  Object[] var785 = new Object[2];
                  byte var1112 = 0;
                  DecimalFormat var1247 = this.decimalFormat;
                  double var1354 = var1488;
                  String var1248 = var1247.format(var1354);
                  String var1381;
                  if (Managers.manager4.isFlag84()) {
                     var1381 = "";
                  } else {
                     var1381 = "*";
                  }

                  String var1249 = var1248 + var1381;
                  var785[var1112] = var1249;
                  DecimalFormat var1251 = this.decimalFormat;
                  double var1360 = var1502;
                  String var1252 = var1251.format(var1360);
                  var785[1] = var1252;
                  String var1516 = String.format(var411, var785);
                  int var1527 = Helper12.method71(var1516);
                  HUDLegacy var415 = this;
                  DrawContext var786 = var1471;
                  String var967 = var1516;
                  int var1115 = var14.getScaledWidth();
                  int var1253 = var1527;
                  float var1118 = var1115 - var1253 - 1.0F;
                  float var1258;
                  if (this.flag) {
                     var1258 = this.floatVal25;
                  } else {
                     var1258 = this.floatVal23;
                  }

                  long var1431 = this.longVal;
                  int var1363 = this.method803(var1431);
                  var415.method195(var786, var967, var1118, var1258, var1363);
                  if (this.flag) {
                     float var838 = this.floatVal25;
                     float var995 = Helper12.method76();
                     float var839 = var838 - var995;
                     this.floatVal25 = var839;
                  } else {
                     float var787 = this.floatVal23;
                     float var969 = Helper12.method76();
                     float var788 = var787 + var969;
                     this.floatVal23 = var788;
                  }

                  long var791 = this.longVal + 1L;
                  this.longVal = var791;
               }

               if (this.c.getValue()) {
                  byte var1489 = 0;
                  byte var1503 = 0;

                  for (BlockEntity var1530 : Helper134.getList522()) {
                     if (var1530 instanceof ChestBlockEntity) {
                        BlockState var1536 = var1530.getCachedState();
                        BlockState var555 = var1536;
                        EnumProperty var835 = ChestBlock.CHEST_TYPE;
                        if (var555.contains(var835)) {
                           BlockState var557 = var1536;
                           EnumProperty var836 = ChestBlock.CHEST_TYPE;
                           Comparable var558 = var557.get(var836);
                           ChestType var837 = ChestType.SINGLE;
                           if (var558 == var837) {
                              var1489 += 1;
                           } else {
                              var1503 += 1;
                           }
                        }
                     }
                  }

                  Object[] var795 = new Object[1];
                  byte var1259 = var1489;
                  int var1365 = var1503 / 2;
                  Integer var1261 = var1259 + var1365;
                  var795[0] = var1261;
                  String var1518 = String.format("Chests §f%d", var795);
                  int var1528 = Helper12.method71(var1518);
                  HUDLegacy var436 = this;
                  DrawContext var796 = var1471;
                  String var971 = var1518;
                  int var1123 = var14.getScaledWidth();
                  int var1262 = var1528;
                  float var1126 = var1123 - var1262 - 1.0F;
                  float var1295;
                  if (this.flag) {
                     var1295 = this.floatVal25;
                  } else {
                     var1295 = this.floatVal23;
                  }

                  long var1435 = this.longVal;
                  int var1367 = this.method803(var1435);
                  var436.method195(var796, var971, var1126, var1295, var1367);
                  if (this.flag) {
                     float var797 = this.floatVal25;
                     float var973 = Helper12.method76();
                     float var798 = var797 - var973;
                     this.floatVal25 = var798;
                  } else {
                     float var833 = this.floatVal23;
                     float var993 = Helper12.method76();
                     float var834 = var833 + var993;
                     this.floatVal23 = var834;
                  }

                  long var801 = this.longVal + 1L;
                  this.longVal = var801;
               }

               if (this.config15.getValue()) {
                  Object[] var805 = new Object[1];
                  Integer var1270 = this.errorInHashHelper2.method1904();
                  var805[0] = var1270;
                  String var1490 = String.format("FPS §f%d", var805);
                  int var1504 = Helper12.method71(var1490);
                  HUDLegacy var451 = this;
                  DrawContext var806 = var1471;
                  String var975 = var1490;
                  int var1131 = var14.getScaledWidth();
                  int var1271 = var1504;
                  float var1134 = var1131 - var1271 - 1.0F;
                  float var1293;
                  if (this.flag) {
                     var1293 = this.floatVal25;
                  } else {
                     var1293 = this.floatVal23;
                  }

                  long var1438 = this.longVal;
                  int var1369 = this.method803(var1438);
                  var451.method195(var806, var975, var1134, var1293, var1369);
                  long var809 = this.longVal + 1L;
                  this.longVal = var809;
               }

               if (this.q.getValue()) {
                  Entity var1491 = MINECRAFTCLIENT.player.getVehicle();
                  int var1505 = var14.getScaledWidth() / 2 + 11;
                  int var1519 = var14.getScaledHeight();
                  int var1529 = MINECRAFTCLIENT.player.getMaxAir();
                  int var472 = MINECRAFTCLIENT.player.getAir();
                  int var813 = var1529;
                  int var1535 = Math.min(var472, var813);
                  ClientPlayerEntity var475 = MINECRAFTCLIENT.player;
                  TagKey var814 = FluidTags.WATER;
                  int var1523;
                  if (!var475.isSubmergedIn(var814)) {
                     int var477 = var1535;
                     int var815 = var1529;
                     if (var477 < var815) {
                        var1523 = var1519 + -65;
                     } else if (var1491 instanceof LivingEntity var1538) {
                        int var482 = var1519;
                        int var985 = (int)Math.ceil((var1538.getMaxHealth() - 1.0F) / 20.0F) * 10;
                        int var817 = 45 + var985;
                        var1523 = var482 - var817;
                     } else if (MINECRAFTCLIENT.player.isCreative()) {
                        var1523 = var1519 + -45;
                     } else {
                        var1523 = var1519 + -55;
                     }
                  } else {
                     var1523 = var1519 + -65;
                  }

                  for (byte var1539 = 3; var1539 >= 0; var1539 += -1) {
                     DefaultedList var489 = MINECRAFTCLIENT.player.getInventory().armor;
                     byte var818 = var1539;
                     ItemStack var1543 = (ItemStack)var489.get(var818);
                     int var1550 = var1543.getMaxDamage();
                     int var1553 = var1543.getDamage();
                     DrawContext var496 = var1471;
                     ItemStack var819 = var1543;
                     int var986 = var1505;
                     int var1140 = var1523;
                     var496.drawItem(var819, var986, var1140);
                     DrawContext var497 = var1471;
                     TextRenderer var821 = MINECRAFTCLIENT.textRenderer;
                     ItemStack var987 = var1543;
                     int var1141 = var1505;
                     int var1276 = var1523;
                     var497.drawItemInSlot(var821, var987, var1141, var1276);
                     if (this.p.getValue() && !var1543.isEmpty() && var1543.isDamageable()) {
                        int var507 = var1550;
                        int var822 = var1553;
                        float var509 = var507 - var822;
                        float var824 = var1550;
                        String var1556 = String.valueOf((int)Math.floor(var509 / var824 * 100.0F));
                        DrawContext var826 = var1471;
                        String var988 = var1556;
                        float var1144 = var1505 + 8.0F;
                        float var1281 = Helper12.method71(var1556) / 2.0F;
                        float var1145 = var1144 - var1281;
                        float var1284 = var1523 - 8.0F;
                        int var1372 = var1550;
                        int var1440 = var1553;
                        float var1374 = var1372 - var1440;
                        float var1442 = var1550;
                        int var1378 = Helper116.method1980(var1374 / var1442 * 120.0F, 100.0F, 50.0F, 1.0F).getRGB();
                        this.method195(var826, var988, var1145, var1284, var1378);
                     }

                     var1505 += 20;
                  }

                  HUDLegacy var519 = this;
                  Config var520 = var519.o;
                  Object var521 = var520.getValue();
                  Boolean var522 = (Boolean)var521;
                  boolean var523 = var522;
                  if (!var523) {
                     return;
                  }
               } else {
                  HUDLegacy var1562 = this;
                  Config var1563 = var1562.o;
                  Object var1564 = var1563.getValue();
                  Boolean var1565 = (Boolean)var1564;
                  boolean var1566 = var1565;
                  if (!var1566) {
                     return;
                  }
               }

               if (!MINECRAFTCLIENT.player.isCreative() && !MINECRAFTCLIENT.player.isSpectator()) {
                  int var1492 = var14.getScaledWidth() / 2 - 8;
                  int var1506 = var14.getScaledHeight() - 55;
                  DrawContext var537 = var1471;
                  Item var1146 = Items.TOTEM_OF_UNDYING;
                  ItemStack var830 = new ItemStack(var1146);
                  int var989 = var1492;
                  int var1148 = var1506 - 1;
                  var537.drawItem(var830, var989, var1148);
                  String var1520 = String.valueOf(Helper104.method906(Items.TOTEM_OF_UNDYING));
                  var1471.getMatrices().translate(0.0F, 0.0F, 200.0F);
                  DrawContext var832 = var1471;
                  String var991 = var1520;
                  int var1151 = var1492 + 17;
                  int var1288 = Helper12.method71(var1520);
                  float var1153 = var1151 - var1288;
                  float var1291 = var1506 + 9;
                  this.method195(var832, var991, var1153, var1291, -1);
               }
            }
         }
      }
   }

   @EventListener
   public void onLivingEntityAddStatusEffectEvent(LivingEntityAddStatusEffectEvent var1) {
      StatusEffectInstance var8 = var1.getStatusEffectInstance378();
      RegistryEntry var30 = var8.getEffectType();
      int var34 = var8.getAmplifier();
      int var36 = var8.getDuration();
      CompareToHelper2 var12 = new CompareToHelper2(var30, var34, var36);
      CompareToHelper2 var9 = var12;
      if (this.z.keySet().removeIf(var1x -> method879(var9, var1x))) {
         Map var18 = this.z;
         CompareToHelper2 var27 = var9;
         LINEARSINEINEnum var7 = LINEARSINEINEnum.SINE_IN_OUT;
         Animation var31 = new Animation(true, 250.0F, var7);
         Object var19 = var18.put(var27, var31);
      } else {
         LINEARSINEINEnum var38 = LINEARSINEINEnum.SINE_IN_OUT;
         Animation var20 = new Animation(false, 250.0F, var38);
         Animation var10 = var20;
         var10.setValue2027(true);
         Map var23 = this.z;
         CompareToHelper2 var29 = var9;
         Animation var33 = var10;
         Object var24 = var23.put(var29, var33);
      }
   }

   @EventListener
   public void onLivingEntityRemoveStatusEffectEvent(LivingEntityRemoveStatusEffectEvent var1) {
      for (CompareToHelper2 var5 : this.z.keySet()) {
         RegistryEntry var15 = var5.getRegistryEntry893();
         RegistryEntry var20 = var1.getRegistryEntry379();
         if (var15 == var20) {
            Map var17 = this.z;
            CompareToHelper2 var21 = var5;
            ((Animation)var17.get(var21)).setValue2027(false);
            return;
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      this.y.execute1919();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         if (MINECRAFTCLIENT.world != null) {
            if (MINECRAFTCLIENT.isPaused()) {
               HUDLegacy var9 = this;
               Interface31 var10 = var9.y;
               var10.execute1919();
            }
         } else {
            HUDLegacy var11 = this;
            Interface31 var12 = var11.y;
            var12.execute1919();
         }
      }
   }

   @EventListener
   public void onMinecraftClient2SetScreenEvent(MinecraftClient2SetScreenEvent var1) {
      if (var1.getScreen353() == null && this.animation1.isFlag2028()) {
         this.animation1.setValue2027(false);
      } else if (var1.getScreen353() instanceof ChatScreen) {
         this.animation1.setValue2027(true);
      }
   }

   @EventListener
   public void onInGameHudRenderStatusEffectOverlayEvent(InGameHudRenderStatusEffectOverlayEvent var1) {
      Object var5 = this.n.getValue();
      MOVEHIDEEnum2 var3 = MOVEHIDEEnum2.HIDE;
      if (var5 == var3) {
         var1.cancel();
      }
   }

   @EventListener
   public void onInGameHudRenderHeldItemTooltipEvent(InGameHudRenderHeldItemTooltipEvent var1) {
      Object var8 = this.m.getValue();
      MOVEHIDEEnum2 var3 = MOVEHIDEEnum2.KEEP;
      if (var8 != var3) {
         var1.cancel();
      }

      Object var12 = this.m.getValue();
      MOVEHIDEEnum2 var45 = MOVEHIDEEnum2.MOVE;
      if (var12 == var45) {
         Window var4 = MINECRAFTCLIENT.getWindow();
         int var18 = var4.getScaledWidth() / 2 - 90;
         int var52 = this.j.getValue();
         int var5 = var18 + var52;
         int var23 = var4.getScaledHeight() - 9 - 59;
         int var59 = this.k.getValue();
         int var6 = var23 - var59;
         if (this.l.getValue()) {
            if (!MINECRAFTCLIENT.player.getInventory().armor.isEmpty()) {
               if (MINECRAFTCLIENT.player.getAbsorptionAmount() > 0.0F) {
                  var6 += -9;
               }

               var6 += -9;
            } else if (MINECRAFTCLIENT.player.getAbsorptionAmount() > 0.0F) {
               var6 += -9;
            }
         }

         int var61 = var5;
         var1.setValue83(var61);
         int var62 = var6;
         var1.setValue199(var62);
      }
   }

   public int method803(long var1) {
      return switch ((OFFGRADIENTEnum3)this.config17.getValue()) {
         case OFF -> Settings.getSettingsModule836().getInteger841();
         case GRADIENT -> {
            float var49 = this.config19.getValue();
            float var7 = Math.max(100.0F - var49, 0.1F);
            float var55 = this.config22.getValue();
            float var8 = Math.max(100.0F - var55, 0.1F);
            float var23 = (float)var1;
            float var57 = var8;
            double var25 = var23 * var57;
            double var66 = System.currentTimeMillis();
            double var76 = var7;
            double var68 = var66 / var76;
            float var38 = (float)MathHelper.clamp(Math.abs(Math.sin(Math.toRadians(var25 + var68))), 0.0, 1.0);
            Color var59 = Settings.getSettingsModule836().getColor368();
            Color var75 = this.config18.getValue();
            yield Helper116.method1981(var38, var59, var75).getRGB();
         }
         case HUE -> this.method877(var1);
         case STATIC -> this.method877(1L);
         default -> {
            Object var4 = null;
            Object var5 = null;
            MatchException var14 = new MatchException((String)var4, (Throwable)var5);
            throw var14;
         }
      };
   }

   private String method876(Module var1) {
      String var8 = var1.getModuleData();
      String var11 = var1.getName();
      String var16;
      if (var8 != null) {
         if (var8.equals("ARRAYLIST_INFO")) {
            var16 = "";
         } else {
            var16 = var8;
         }
      } else {
         var16 = "";
      }

      String var13 = this.method387(var16);
      return var11 + var13;
   }

   private String method387(String var1) {
      String var5;
      if (!var1.isEmpty()) {
         var5 = " §7[§f" + var1 + "§7]";
      } else {
         var5 = "";
      }

      return var5;
   }

   public int method809(String var1, StatusEffect var2) {
      return switch (var1.replace("minecraft:", "")) {
         case "speed" -> 8171462;
         case "slowness" -> 5926017;
         case "haste" -> 14270531;
         case "mining_fatigue" -> 4866583;
         case "strength" -> 9643043;
         case "instant_health" -> 16262179;
         case "instant_damage" -> 4393481;
         case "jump_boost" -> 2293580;
         case "nausea" -> 5578058;
         case "regeneration" -> 13458603;
         case "resistance" -> 10044730;
         case "fire_resistance" -> 14981690;
         case "water_breathing" -> 3035801;
         case "invisibility" -> 8356754;
         case "blindness" -> 2039587;
         case "night_vision" -> 2039713;
         case "hunger" -> 5797459;
         case "weakness" -> 4738376;
         case "poison" -> 5149489;
         case "wither" -> 3484199;
         case "health_boost" -> 16284963;
         case "absorption" -> 2445989;
         case "saturation" -> 16262179;
         case "glowing" -> 9740385;
         case "levitation" -> 13565951;
         case "luck" -> 3381504;
         case "unluck" -> 12624973;
         default -> var2.getColor();
      };
   }

   private int method877(long var1) {
      double var11 = System.currentTimeMillis();
      double var35 = this.config19.getValue() / 10.0F;
      double var13 = var11 * var35;
      double var41 = var1 * 500L;
      double var15 = var13 + var41;
      float var64 = this.config22.getValue() / 100.0F;
      double var45 = 30000.0F / var64;
      double var17 = var15 % var45;
      float var70 = this.config22.getValue() / 20.0F;
      double var49 = 30000.0F / var70;
      float var22 = (float)(var17 / var49);
      float var29 = this.config20.getValue().intValue() / 100.0F;
      float var58 = this.config21.getValue().intValue() / 100.0F;
      return Color.HSBtoRGB(var22, var29, var58);
   }

   public int method878(long var1) {
      float[] var9 = new float[3];
      Color var10 = Settings.getSettingsModule836().getColor368();
      int var17 = var10.getRed();
      int var39 = var10.getGreen();
      int var49 = var10.getBlue();
      float[] var6 = var9;
      float[] var18 = Color.RGBtoHSB(var17, var39, var49, var6);
      double var21 = System.currentTimeMillis();
      double var56 = this.config19.getValue() / 10.0F;
      double var23 = var21 * var56;
      double var62 = var1 * 500L;
      double var25 = var23 + var62;
      float var82 = this.config22.getValue() / 100.0F;
      double var66 = 30000.0F / var82;
      double var27 = var25 % var66;
      float var88 = this.config22.getValue() / 20.0F;
      double var70 = 30000.0F / var88;
      float var11 = (float)(var27 / var70);
      float var33 = var9[2];
      float var44 = Math.abs(var11 % 1.0F - 0.55F);
      float var12 = var33 * var44 + 0.4F;
      float var37 = var9[0];
      float var48 = var9[1];
      float var75 = var12;
      return Color.HSBtoRGB(var37, var48, var75);
   }

   @Override
   public void execute59() {
   }

   @Override
   public void setValue869(DrawContext var1) {
   }

   @Override
   public float method366() {
      return 0.0F;
   }

   @Override
   public float method429() {
      return 0.0F;
   }

   static boolean method879(CompareToHelper2 var0, CompareToHelper2 var1) {
      RegistryEntry var4 = var0.getRegistryEntry893();
      RegistryEntry var6 = var1.getRegistryEntry893();
      boolean var5;
      if (var4 == var6) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   static boolean method880(Toggle var0) {
      boolean var3;
      if (!var0.isHidden()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
