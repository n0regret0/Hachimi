package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface28;
import net.hachimi.client.api.Interface29;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.AllWhitelistEnum3;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DamagePacketEnum;
import net.hachimi.client.api.enums.DisablerNewDisablerEnum;
import net.hachimi.client.api.enums.LINEARSINEINEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.NoneNormalEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.AbstractBlockAbstractBlockStateOnGetEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerAttackEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.ClientPlayerInteractionManagerAccessor;
import net.hachimi.client.util.Helper10;
import net.hachimi.client.util.Helper103;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper68;
import net.hachimi.client.util.Helper98;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public class SpeedMine extends Toggle {
   public static final Helper98 HELPER98;
   public static final List<BlockPos> LIST;
   private static SpeedMine speedMineModule;
   public ItemStack itemStack;
   public boolean flag;
   public boolean flag1;
   public Runnable runnable;
   public Helper68 helper68;
   public Helper68 helper682;
   private long longVal;
   public long longVal3;
   public boolean flag4;
   private final CopyOnWriteArrayList<Interface28> copyOnWriteArrayList;
   private final CopyOnWriteArrayList<Interface29> copyOnWriteArrayList5;
   private boolean flag6;
   private BlockPos blockPos;
   private boolean flag7;
   private BlockPos blockPos8;
   private BlockPos z;
   private int y;
   public final Config<Boolean> x;
   public final Config<DamagePacketEnum> w;
   public final Config<Float> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Boolean> s;
   public final Config<Double> r;
   public final Config<NormalPacketEnum6> q;
   public final Config<Integer> p;
   public final Config<AllWhitelistEnum3> o;
   public final Config<List<Block>> n;
   public final Config<List<Block>> m;
   public final Config<ScreenHotbarEnum> l;
   public final Config<Boolean> k;
   public final Config<Boolean> j;
   public final Config<Integer> i;
   public final Config<Boolean> h;
   public final Config<Integer> g;
   public final Config<Boolean> f;
   public final Config<Integer> e;
   public final Config<Boolean> d;
   public final Config<Boolean> c;
   public final Config<Boolean> b;
   public final Config<Boolean> a;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<DisablerNewDisablerEnum> config11;
   public final Config<NoneNormalEnum> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> config15;
   public final Config<Boolean> config16;
   public final Config<Boolean> config17;
   public final Config<Boolean> config18;
   public final Config<ToJsonHelper> config19;
   public final Config<ToJsonHelper> config20;
   public final Config<ToJsonHelper> config21;
   public final Config<Double> config22;
   public final Config<Boolean> config23;
   public final Config<ScreenHotbarEnum> config24;
   public final Config<Boolean> config25;
   public final Config<LinesSidesEnum> config26;
   public final Config<Color> config27;
   public final Config<Color> config28;
   public final Config<Color> config29;
   public final Config<Color> config30;
   public final Config<LINEARSINEINEnum> config31;
   public final Config<Boolean> config32;
   public final Config<Boolean> config33;

   public void setValue1556(Interface28 var1) {
      boolean var5 = this.copyOnWriteArrayList.addIfAbsent(var1);
   }

   public void setValue1557(Interface28 var1) {
      boolean var5 = this.copyOnWriteArrayList.remove(var1);
   }

   public void setValue1558(Interface29 var1) {
      boolean var5 = this.copyOnWriteArrayList5.addIfAbsent(var1);
   }

   public void setValue1559(Interface29 var1) {
      boolean var5 = this.copyOnWriteArrayList5.remove(var1);
   }

   private void setValue943(BlockPos var1) {
      Iterator var4 = this.copyOnWriteArrayList.iterator();

      while (var4.hasNext()) {
         ((Interface28)var4.next()).setValue1589(var1);
      }
   }

   public void setValue974(BlockPos var1) {
      Iterator var4 = this.copyOnWriteArrayList5.iterator();

      while (var4.hasNext()) {
         ((Interface29)var4.next()).setValue1590(var1);
      }
   }

   public SpeedMine() {
      super("SpeedMine", "Allows you to quickly mine blocks", COMBATMISCEnum.PLAYER, 9999);
      this.flag = false;
      this.flag1 = false;
      CopyOnWriteArrayList var78 = new CopyOnWriteArrayList();
      this.copyOnWriteArrayList = var78;
      CopyOnWriteArrayList var79 = new CopyOnWriteArrayList();
      this.copyOnWriteArrayList5 = var79;
      this.flag6 = false;
      Object var81 = null;
      this.blockPos = (BlockPos)var81;
      this.flag7 = false;
      Object var83 = null;
      this.blockPos8 = (BlockPos)var83;
      Object var84 = null;
      this.z = (BlockPos)var84;
      this.y = 0;
      Boolean var502 = false;
      BooleanConfig var188 = new BooleanConfig("Multitask", "Allows actions while using items", var502);
      Config var87 = this.register(var188);
      this.x = var87;
      DamagePacketEnum var505 = DamagePacketEnum.Packet;
      DamagePacketEnum[] var691 = DamagePacketEnum.values();
      EnumConfig var189 = new EnumConfig<>("Mode", "Mode", var505, var691);
      Config var89 = this.register(var189);
      this.w = var89;
      Float var509 = 0.0F;
      Float var694 = 0.99F;
      Float var828 = 2.0F;
      NumberConfig var190 = new NumberConfig<>("Speed", "Multiplier for mining progress required", var509, var694, var828);
      Config var91 = this.register(var190);
      this.v = var91;
      Boolean var513 = false;
      BooleanConfig var191 = new BooleanConfig("NoDelay", "Allow you to mine without delay", var513, this::isFlag770);
      Config var93 = this.register(var191);
      this.u = var93;
      Boolean var517 = false;
      BooleanConfig var192 = new BooleanConfig("NoReset", "Switch items during mining will not reset the progress", var517, this::isFlag770);
      Config var95 = this.register(var192);
      this.t = var95;
      Boolean var521 = false;
      BooleanConfig var193 = new BooleanConfig("NoAbort", "Never cancel mining", var521, this::isFlag770);
      Config var97 = this.register(var193);
      this.s = var97;
      Double var526 = 0.0;
      Double var707 = 5.0;
      Double var831 = 6.0;
      NumberConfig var194 = new NumberConfig<>("Range", "Interact reach", var526, var707, var831, this::isFlag771);
      Config var99 = this.register(var194);
      this.r = var99;
      NormalPacketEnum6 var529 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var709 = NormalPacketEnum6.values();
      EnumConfig var195 = new EnumConfig<>("Swing", "Swing side for interact block", var529, var709, this::isFlag771);
      Config var101 = this.register(var195);
      this.q = var101;
      Integer var533 = 0;
      Integer var712 = 8;
      Integer var835 = 10;
      NumberConfig var196 = new NumberConfig<>("Priority", "Priority of your mining", var533, var712, var835, this::isFlag771);
      Config var103 = this.register(var196);
      this.p = var103;
      AllWhitelistEnum3 var536 = AllWhitelistEnum3.All;
      AllWhitelistEnum3[] var714 = AllWhitelistEnum3.values();
      EnumConfig var197 = new EnumConfig<>("Selection", "How to use the blocks setting", var536, var714, this::isFlag771);
      Config var105 = this.register(var197);
      this.o = var105;
      Block[] var717 = new Block[2];
      Block var11 = Blocks.OBSIDIAN;
      var717[0] = var11;
      Block var891 = Blocks.ENDER_CHEST;
      var717[1] = var891;
      BlockListConfig var198 = new BlockListConfig("Whitelist", "Valid block whitelist", this::isFlag771, var717);
      Config var107 = this.register(var198);
      this.n = var107;
      Block[] var720 = new Block[1];
      Block var892 = Blocks.FIRE;
      var720[0] = var892;
      BlockListConfig var199 = new BlockListConfig("Blacklist", "Valid block blacklist", this::isFlag771, var720);
      Config var109 = this.register(var199);
      this.m = var109;
      ScreenHotbarEnum var547 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var722 = ScreenHotbarEnum.values();
      EnumConfig var200 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var547, var722, this::isFlag771);
      Config var111 = this.register(var200);
      this.l = var111;
      Boolean var551 = false;
      BooleanConfig var201 = new BooleanConfig("Hold", "Applicable to 1.21+ server", var551, this::isFlag771);
      Config var113 = this.register(var201);
      this.k = var113;
      Boolean var555 = false;
      BooleanConfig var202 = new BooleanConfig("Manual", "Manual switch tool", var555, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var11x;
         if (var4 == var2) {
            if (this.k.getValue()) {
               var11x = true;
            } else {
               var11x = false;
            }
         } else {
            var11x = false;
         }

         return var11x;
      });
      Config var115 = this.register(var202);
      this.j = var115;
      Integer var559 = 0;
      Integer var731 = 2;
      Integer var841 = 60;
      NumberConfig var203 = new NumberConfig<>("HoldTicks", "The max number of ticks to hold a pickaxe for the packet mine", var559, var731, var841, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var16;
         if (var4 != var2 || this.j.getValue()) {
            var16 = false;
         } else if (this.k.getValue()) {
            var16 = true;
         } else {
            var16 = false;
         }

         return var16;
      });
      Config var117 = this.register(var203);
      this.i = var117;
      Boolean var563 = false;
      BooleanConfig var204 = new BooleanConfig("InstantMine", "Vanilla exploit allows you to rebreak broken block", var563, this::isFlag771);
      Config var119 = this.register(var204);
      this.h = var119;
      Integer var567 = 0;
      Integer var737 = 10;
      Integer var843 = 60;
      NumberConfig var205 = new NumberConfig<>(
         "RetryTicks", "The max number of ticks to hold a pickaxe for the instant mine", var567, var737, var843, this::isFlag771
      );
      Config var121 = this.register(var205);
      this.g = var121;
      Boolean var571 = true;
      BooleanConfig var206 = new BooleanConfig("DoubleBreak", "Vanilla exploit allows you to have two mining progressions", var571, this::isFlag771);
      Config var123 = this.register(var206);
      this.f = var123;
      Integer var575 = 0;
      Integer var743 = 10;
      Integer var845 = 60;
      NumberConfig var207 = new NumberConfig<>(
         "MiningTicks", "The max number of ticks to hold a pickaxe for the packet mine", var575, var743, var845, this::isFlag771
      );
      Config var125 = this.register(var207);
      this.e = var125;
      Boolean var579 = true;
      BooleanConfig var208 = new BooleanConfig("AutoSwitch", "Allow extra mine auto switch", var579, this::isFlag771);
      Config var127 = this.register(var208);
      this.d = var127;
      Boolean var583 = true;
      BooleanConfig var209 = new BooleanConfig("StartRotate", "Automatically faces towards the block when start mining", var583, this::isFlag771);
      Config var129 = this.register(var209);
      this.c = var129;
      Boolean var587 = false;
      BooleanConfig var210 = new BooleanConfig("EndRotate", "Automatically faces towards the block when end mining", var587, this::isFlag771);
      Config var131 = this.register(var210);
      this.b = var131;
      Boolean var591 = true;
      BooleanConfig var211 = new BooleanConfig("MineAir", "Allow mine air", var591, this::isFlag771);
      Config var133 = this.register(var211);
      this.a = var133;
      Boolean var595 = false;
      BooleanConfig var212 = new BooleanConfig("CheckGround", "Does mining calculation detect on ground", var595, this::isFlag771);
      Config var135 = this.register(var212);
      this.config9 = var135;
      Boolean var599 = true;
      BooleanConfig var213 = new BooleanConfig("CheckFly", "Does mining calculation detect flying", var599, this::isFlag771);
      Config var137 = this.register(var213);
      this.config10 = var137;
      DisablerNewDisablerEnum var602 = DisablerNewDisablerEnum.None;
      DisablerNewDisablerEnum[] var763 = DisablerNewDisablerEnum.values();
      EnumConfig var214 = new EnumConfig<>("Grim", "Bypasses Grim's fastbreak check", var602, var763);
      Config var139 = this.register(var214);
      this.config11 = var139;
      NoneNormalEnum var605 = NoneNormalEnum.None;
      NoneNormalEnum[] var765 = NoneNormalEnum.values();
      EnumConfig var215 = new EnumConfig<>("Desync", "Break block desync server", var605, var765, this::isFlag771);
      Config var141 = this.register(var215);
      this.config12 = var141;
      Boolean var609 = false;
      BooleanConfig var216 = new BooleanConfig("NoCollision", "Assume block has broken", var609, this::isFlag771);
      Config var143 = this.register(var216);
      this.config13 = var143;
      Boolean var613 = false;
      BooleanConfig var217 = new BooleanConfig("IgnoreBroken", "When blocks broke will not become crosshairtarget", var613, this::isFlag771);
      Config var145 = this.register(var217);
      this.config14 = var145;
      Boolean var617 = false;
      BooleanConfig var218 = new BooleanConfig("StrictCheck", "Prohibit sending packets during the pause period", var617, this::isFlag771);
      Config var147 = this.register(var218);
      this.config15 = var147;
      Boolean var621 = false;
      BooleanConfig var219 = new BooleanConfig("OnlyOnGround", "Works only when you are standing on blocks", var621, this::isFlag771);
      Config var149 = this.register(var219);
      this.config16 = var149;
      Boolean var625 = false;
      BooleanConfig var220 = new BooleanConfig("PauseOnFlying", "Pauses the current process while you are flying", var625, this::isFlag771);
      Config var151 = this.register(var220);
      this.config17 = var151;
      Boolean var629 = false;
      BooleanConfig var221 = new BooleanConfig("PauseInFluid", "Pauses the current process while you are swimming", var629, this::isFlag771);
      Config var153 = this.register(var221);
      this.config18 = var153;
      ToJsonHelper var635 = method1191(this.getId() + "-pause", () -> {
         boolean var4;
         if (!this.flag4) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.flag4 = var4;
      });
      MacroConfig var222 = new MacroConfig("Pause", "Pause the mining", var635, this::isFlag771);
      Config var155 = this.register(var222);
      this.config19 = var155;
      ToJsonHelper var641 = method1191(this.getId() + "-cancel", this::execute59);
      MacroConfig var223 = new MacroConfig("Cancel", "Cancel mine", var641, this::isFlag771);
      Config var157 = this.register(var223);
      this.config20 = var157;
      ToJsonHelper var647 = method1191(this.getId() + "-enderchest", () -> {});
      MacroConfig var224 = new MacroConfig("EnderChest", "Place ender chest on mine", var647, this::isFlag771);
      Config var159 = this.register(var224);
      this.config21 = var159;
      Double var652 = 0.0;
      Double var801 = 4.5;
      Double var850 = 8.0;
      NumberConfig var225 = new NumberConfig<>("PlaceRange", "Interact block reach", var652, var801, var850, this::isFlag771);
      Config var161 = this.register(var225);
      this.config22 = var161;
      Boolean var656 = true;
      BooleanConfig var226 = new BooleanConfig("PlaceRotate", "Look at placement", var656, this::isFlag771);
      Config var163 = this.register(var226);
      this.config23 = var163;
      ScreenHotbarEnum var659 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var806 = ScreenHotbarEnum.values();
      EnumConfig var227 = new EnumConfig<>("PlaceSwap", "Decide which swap mode to use", var659, var806, this::isFlag771);
      Config var165 = this.register(var227);
      this.config24 = var165;
      Boolean var663 = true;
      BooleanConfig var228 = new BooleanConfig("Render", "Renders a block overlay where the block will be breaked", var663, this::isFlag771);
      Config var167 = this.register(var228);
      this.config25 = var167;
      LinesSidesEnum var666 = LinesSidesEnum.Both;
      LinesSidesEnum[] var811 = LinesSidesEnum.values();
      EnumConfig var229 = new EnumConfig<>("BoxMode", "Box rendering mode", var666, var811, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var169 = this.register(var229);
      this.config26 = var169;
      Color var669 = new Color(255, 0, 0, 80);
      ColorConfig var230 = new ColorConfig("StartSide", "The side color", var669, true, false, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var171 = this.register(var230);
      this.config27 = var171;
      Color var672 = new Color(0, 255, 0, 80);
      ColorConfig var231 = new ColorConfig("EndSide", "The side color", var672, true, false, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var173 = this.register(var231);
      this.config28 = var173;
      Color var675 = new Color(255, 0, 0, 80);
      ColorConfig var232 = new ColorConfig("StartLine", "The line color", var675, true, false, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var175 = this.register(var232);
      this.config29 = var175;
      Color var678 = new Color(0, 255, 0, 80);
      ColorConfig var233 = new ColorConfig("EndLine", "The line color", var678, true, false, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var177 = this.register(var233);
      this.config30 = var177;
      LINEARSINEINEnum var681 = LINEARSINEINEnum.CIRC_OUT;
      LINEARSINEINEnum[] var821 = LINEARSINEINEnum.values();
      EnumConfig var234 = new EnumConfig<>("Easing", "Which type of curve animation to implement", var681, var821, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var179 = this.register(var234);
      this.config31 = var179;
      Boolean var685 = true;
      BooleanConfig var235 = new BooleanConfig("BlockOutline", "Draw the outline of the block", var685, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var181 = this.register(var235);
      this.config32 = var181;
      Boolean var689 = true;
      BooleanConfig var236 = new BooleanConfig("BoxAnimation", "Renders a block overlay with animation", var689, () -> {
         Object var4 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Packet;
         boolean var10;
         if (var4 == var2 && this.config25.getValue()) {
            var10 = true;
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var183 = this.register(var236);
      this.config33 = var183;
      speedMineModule = this;
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var74 = Managers.errorInHashManager;
         ToJsonHelper[] var185 = new ToJsonHelper[3];
         ToJsonHelper var345 = this.config19.getValue();
         var185[0] = var345;
         ToJsonHelper var349 = this.config20.getValue();
         var185[1] = var349;
         ToJsonHelper var353 = this.config21.getValue();
         var185[2] = var353;
         var74.setValue560(var185);
      }
   }

   public static SpeedMine getSpeedMineModule1560() {
      return speedMineModule;
   }

   public void execute59() {
      if (this.isFlag84()) {
         if (this.runnable != null && !this.flag1) {
            this.flag = true;
            this.runnable.run();
            this.flag = false;
         }

         Object var14 = null;
         this.helper682 = (Helper68)var14;
      }
   }

   @Override
   public void onDisable() {
      LIST.clear();
      if (MINECRAFTCLIENT.player != null && this.runnable != null) {
         this.flag = true;
         this.runnable.run();
      }

      Object var15 = null;
      this.helper682 = (Helper68)var15;
      Object var16 = null;
      this.runnable = (Runnable)var16;
      Object var17 = null;
      this.helper68 = (Helper68)var17;
      this.flag = false;
      this.flag1 = false;
   }

   @Override
   public String getModuleData() {
      String var9;
      if (this.helper682 != null) {
         var9 = (int)(this.helper682.floatVal2 * 100.0F) + "%";
      } else {
         var9 = super.getModuleData();
      }

      return var9;
   }

   public boolean isFlag87() {
      boolean var3;
      if (this.runnable != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && this.config25.getValue()) {
         if (this.isFlag771()) {
            Helper10.execute142();
            LINEARSINEINEnum var6 = this.config31.getValue();
            if (this.helper682 != null) {
               LINEARSINEINEnum var4 = var6;
               Helper68 var41 = this.helper682;
               this.method1561(var1, var4, var41);
            }

            if (this.helper68 != null && !this.helper68.flag) {
               if (this.helper682 != null) {
                  BlockPos var33 = this.helper682.blockPos;
                  BlockPos var38 = this.helper68.blockPos;
                  if (!var33.equals(var38)) {
                     SpeedMine var35 = this;
                     GameRendererRenderWorldEvent2 var39 = var1;
                     LINEARSINEINEnum var40 = var6;
                     SpeedMine var42 = this;
                     Helper68 var43 = var42.helper68;
                     var35.method1561(var39, var40, var43);
                  }
               } else {
                  SpeedMine var44 = this;
                  GameRendererRenderWorldEvent2 var45 = var1;
                  LINEARSINEINEnum var46 = var6;
                  SpeedMine var47 = this;
                  Helper68 var48 = var47.helper68;
                  var44.method1561(var45, var46, var48);
               }
            }

            Helper10.execute143();
         }
      }
   }

   private void method1561(GameRendererRenderWorldEvent2 var1, LINEARSINEINEnum var2, Helper68 var3) {
      float var115 = var3.floatVal1;
      float var150 = var3.floatVal2;
      float var183 = var3.floatVal1;
      float var151 = var150 - var183;
      float var185 = var1.method137();
      float var152 = var151 * var185;
      double var118 = MathHelper.clamp(var115 + var152, 0.0F, 1.0F);
      double var18 = var2.ease(var118);
      Box var193;
      if (this.config33.getValue()) {
         ClientWorld var39 = MINECRAFTCLIENT.world;
         BlockPos var121 = var3.blockPos;
         BlockState var41 = var39.getBlockState(var121);
         ClientWorld var123 = MINECRAFTCLIENT.world;
         BlockPos var155 = var3.blockPos;
         VoxelShape var21 = var41.getOutlineShape(var123, var155);
         if (var21.isEmpty()) {
            BlockPos var180 = var3.blockPos;
            Box var113 = new Box(var180);
            var193 = var113;
         } else {
            Box var52;
            if (this.config32.getValue()) {
               Box var51 = var21.getBoundingBox();
               BlockPos var125 = var3.blockPos;
               var52 = var51.offset(var125);
            } else {
               BlockPos var178 = var3.blockPos;
               var52 = new Box(var178);
            }

            Box var22 = var52;
            Vec3d var23 = var22.getCenter();
            double var58 = var22.getLengthX() / 2.0;
            double var158 = var18;
            double var24 = var58 * var158;
            double var65 = var22.getLengthY() / 2.0;
            double var162 = var18;
            double var27 = var65 * var162;
            double var72 = var22.getLengthZ() / 2.0;
            double var166 = var18;
            double var29 = var72 * var166;
            Vec3d var168 = var23;
            double var187 = var24;
            double var10 = var27;
            double var14 = var29;
            Vec3d var169 = var168.subtract(var187, var10, var14);
            Vec3d var189 = var23;
            double var8 = var24;
            double var12 = var27;
            double var16 = var29;
            Vec3d var190 = var189.add(var8, var12, var16);
            Box var76 = new Box(var169, var190);
            var193 = var76;
         }
      } else {
         BlockPos var182 = var3.blockPos;
         Box var114 = new Box(var182);
         var193 = var114;
      }

      Color var80 = this.config27.getValue();
      int var130 = this.config27.getValue().getAlpha();
      Color var194 = method1568(var80, var130);
      Color var85 = this.config28.getValue();
      int var135 = this.config28.getValue().getAlpha();
      Color var195 = method1568(var85, var135);
      Color var87 = var194;
      Color var136 = var195;
      double var170 = var18;
      Color var196 = method1569(var87, var136, var170);
      Color var92 = this.config29.getValue();
      int var141 = this.config29.getValue().getAlpha();
      Color var197 = method1568(var92, var141);
      Color var97 = this.config30.getValue();
      int var146 = this.config30.getValue().getAlpha();
      Color var198 = method1568(var97, var146);
      Color var99 = var197;
      Color var147 = var198;
      double var172 = var18;
      Color var26 = method1569(var99, var147, var172);
      LinesSidesEnum var199 = this.config26.getValue();
      if (var199.isFlag2024()) {
         MatrixStack var108 = var1.getMatrixStack135();
         Box var148 = var193;
         int var175 = var196.getRGB();
         Helper12.method156(var108, var148, var175);
      }

      if (var199.isFlag2023()) {
         MatrixStack var112 = var1.getMatrixStack135();
         Box var149 = var193;
         int var192 = var26.getRGB();
         Helper12.method170(var112, var149, 1.0F, var192);
      }
   }

   @EventListener
   public void onClientPlayerInteractionManagerAttackEvent(ClientPlayerInteractionManagerAttackEvent var1) {
      Object var6 = this.w.getValue();
      DamagePacketEnum var3 = DamagePacketEnum.Packet;
      if (var6 == var3) {
         BlockPos var11 = var1.getBlockPos406();
         int var15 = this.p.getValue();
         boolean var8 = this.method1564(var11, var15);
         var1.cancel();
      }
   }

   @EventListener
   public void onAbstractBlockAbstractBlockStateOnGetEvent(AbstractBlockAbstractBlockStateOnGetEvent var1) {
      BlockPos var4 = var1.getBlockPos406();
      if (this.isFlag84() && this.isFlag415() && this.helper682 != null) {
         BlockPos var12 = var4;
         BlockPos var19 = this.helper682.blockPos;
         if (var12.equals(var19) && this.helper682.intVal7 > 0) {
            var1.execute51();
         }
      }
   }

   public float method137() {
      float var5;
      if (this.helper682 != null) {
         var5 = this.helper682.floatVal2;
      } else {
         var5 = 0.0F;
      }

      return var5;
   }

   public BlockPos getBlockPos406() {
      BlockPos var3;
      if (this.helper682 != null) {
         var3 = this.helper682.blockPos;
      } else {
         var3 = null;
      }

      return var3;
   }

   public boolean method1563(BlockPos var1, int var2) {
      if (this.helper68 == null || !this.f.getValue()) {
         SpeedMine var21 = this;
         BlockPos var22 = var1;
         int var20 = var2;
         return var21.method1564(var22, var20);
      }

      if (this.helper68.blockPos.equals(var1)) {
         return false;
      }

      SpeedMine var17 = this;
      BlockPos var19 = var1;
      int var5 = var2;
      return var17.method1564(var19, var5);
   }

   public boolean method1564(BlockPos var1, int var2) {
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player == null) {
            return false;
         }

         if (method603(var1)) {
            return false;
         }

         Block var117 = MINECRAFTCLIENT.world.getBlockState(var1).getBlock();
         if (!this.method1212(var117)) {
            return false;
         }

         Direction var114;
         Direction var153;
         label114: {
            label113: {
               label112: {
                  label123: {
                     Object var24 = this.w.getValue();
                     DamagePacketEnum var118 = DamagePacketEnum.Packet;
                     AntiCheat var152;
                     if (var24 == var118) {
                        if (this.isFlag84()) {
                           label96: {
                              label95: {
                                 label125: {
                                    if (this.helper682 != null) {
                                       if (this.helper682.blockPos.equals(var1)) {
                                          return true;
                                       }

                                       SpeedMine var34 = this;
                                       Helper68 var35 = var34.helper682;
                                       if (var35 == null) {
                                          break label125;
                                       }
                                    } else {
                                       SpeedMine var157 = this;
                                       Helper68 var158 = var157.helper682;
                                       if (var158 == null) {
                                          break label125;
                                       }
                                    }

                                    if (!this.helper682.blockPos.equals(var1)) {
                                       if (this.helper682.flag || this.helper682.intVal <= var2) {
                                          break label125;
                                       }

                                       MinecraftClient var46 = MINECRAFTCLIENT;
                                       ClientPlayerEntity var47 = var46.player;
                                       Vec3d var48 = var47.getEyePos();
                                       Vec3d var10 = var48;
                                       SpeedMine var49 = this;
                                       Helper68 var50 = var49.helper682;
                                       BlockPos var51 = var50.blockPos;
                                       SpeedMine var122 = this;
                                       Helper68 var123 = var122.helper682;
                                       BlockPos var124 = var123.blockPos;
                                       Direction var125 = Helper144.method932(var124);
                                       Vec3d var52 = Helper144.method2183(var51, var125);
                                       Vec3d var11 = var52;
                                       Vec3d var53 = var10;
                                       Vec3d var126 = var11;
                                       double var54 = var53.distanceTo(var126);
                                       SpeedMine var139 = this;
                                       Config var140 = var139.r;
                                       Object var141 = var140.getValue();
                                       Double var142 = (Double)var141;
                                       double var143 = var142;
                                       double var186;
                                       int var56 = (var186 = var54 - var143) == 0.0 ? 0 : (var186 < 0.0 ? -1 : 1);
                                       if (var56 <= 0) {
                                          return false;
                                       }
                                    } else {
                                       MinecraftClient var159 = MINECRAFTCLIENT;
                                       ClientPlayerEntity var160 = var159.player;
                                       Vec3d var161 = var160.getEyePos();
                                       Vec3d var155 = var161;
                                       SpeedMine var162 = this;
                                       Helper68 var163 = var162.helper682;
                                       BlockPos var164 = var163.blockPos;
                                       SpeedMine var176 = this;
                                       Helper68 var177 = var176.helper682;
                                       BlockPos var178 = var177.blockPos;
                                       Direction var179 = Helper144.method932(var178);
                                       Vec3d var165 = Helper144.method2183(var164, var179);
                                       Vec3d var156 = var165;
                                       Vec3d var166 = var155;
                                       Vec3d var180 = var156;
                                       double var167 = var166.distanceTo(var180);
                                       SpeedMine var181 = this;
                                       Config var182 = var181.r;
                                       Object var183 = var182.getValue();
                                       Double var184 = (Double)var183;
                                       double var185 = var184;
                                       double var187;
                                       int var168 = (var187 = var167 - var185) == 0.0 ? 0 : (var187 < 0.0 ? -1 : 1);
                                       if (var168 <= 0) {
                                          return false;
                                       }
                                    }

                                    SpeedMine var58 = this;
                                    Runnable var59 = var58.runnable;
                                    if (var59 == null) {
                                       break label96;
                                    }
                                    break label95;
                                 }

                                 SpeedMine var169 = this;
                                 Runnable var170 = var169.runnable;
                                 if (var170 == null) {
                                    break label96;
                                 }
                              }

                              if (!this.flag1) {
                                 this.flag = true;
                                 this.runnable.run();
                                 this.flag = false;
                              }
                           }

                           float var151 = this.v.getValue();
                           Helper68 var129 = new Helper68(this, var1, var2, var151);
                           this.helper682 = var129;
                           if (this.helper68 != null) {
                              this.helper682.execute1592();
                           } else {
                              this.helper682.execute1592();
                              if (this.helper68 != null) {
                                 this.helper68.execute1594();
                                 if (this.helper68.isFlag1596()) {
                                    Object var130 = null;
                                    this.helper68 = (Helper68)var130;
                                    if (this.flag1 && this.runnable != null) {
                                       this.flag = true;
                                       this.runnable.run();
                                       this.flag = false;
                                    }
                                 }
                              }
                           }

                           return true;
                        }

                        AntiCheat var90 = AntiCheat.getAntiCheatModule756();
                        var152 = var90;
                        AntiCheat var91 = var152;
                        if (var91 == null) {
                           break label123;
                        }
                     } else {
                        AntiCheat var171 = AntiCheat.getAntiCheatModule756();
                        var152 = var171;
                        AntiCheat var172 = var152;
                        if (var172 == null) {
                           break label123;
                        }
                     }

                     if (var152.isFlag790()) {
                        return false;
                     }

                     BlockPos var95 = var1;
                     Direction var96 = Helper144.method932(var95);
                     var153 = var96;
                     Direction var97 = var153;
                     if (var97 != null) {
                        break label113;
                     }
                     break label112;
                  }

                  BlockPos var173 = var1;
                  Direction var174 = Helper144.method932(var173);
                  var153 = var174;
                  Direction var175 = var153;
                  if (var175 != null) {
                     break label113;
                  }
               }

               var114 = Direction.UP;
               break label114;
            }

            var114 = var153;
         }

         Direction var12 = var114;
         ClientPlayerInteractionManager var99 = MINECRAFTCLIENT.interactionManager;
         Direction var145 = var12;
         boolean var100 = var99.attackBlock(var1, var145);
         Object var103 = this.config11.getValue();
         DisablerNewDisablerEnum var134 = DisablerNewDisablerEnum.Disabler;
         if (var103 == var134) {
            Direction var13 = var153;
            SingleplayerManager var106 = Managers.singleplayerManager;
            Direction var146 = var13;
            var106.setValue614(var2x -> method1567(var1, var146, var2x));
         }

         Direction var154 = var153;
         SingleplayerManager var109 = Managers.singleplayerManager;
         Direction var147 = var154;
         var109.setValue614(var2x -> method1566(var1, var147, var2x));
         return true;
      } else {
         return false;
      }
   }

   @EventListener(priority = 100)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var9 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var9 == var3) {
         if (!LIST.isEmpty()) {
            Helper98 var12 = HELPER98;
            Integer var76 = 125;
            if (var12.method1912(var76)) {
               LIST.clear();
            } else {
               boolean var15 = LIST.removeIf(SpeedMine::method438);
            }
         }

         if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
            if (this.config21.getValue().isFlag87() && this.helper682 != null) {
               BlockPos var8 = this.helper682.blockPos;
               BlockPos var4 = var8;
               Item var5 = Items.ENDER_CHEST;
               ScreenHotbarEnum var110 = this.config24.getValue();
               Helper126 var33 = new Helper126(var4, var5, false, var110);
               double var85 = this.config22.getValue();
               boolean var106 = this.config23.getValue();
               boolean var34 = var33.method2075(var85, var106, false, 0.0);
            }

            Object var37 = this.w.getValue();
            DamagePacketEnum var87 = DamagePacketEnum.Packet;
            if (var37 == var87) {
               if (this.runnable != null) {
                  this.runnable.run();
               }

               if (this.helper682 != null) {
                  this.helper682.execute1592();
               }

               if (this.helper68 != null) {
                  this.helper68.execute1594();
                  if (this.helper68.isFlag1596()) {
                     Object var98 = null;
                     this.helper68 = (Helper68)var98;
                     if (this.flag1 && this.runnable != null) {
                        this.flag = true;
                        this.runnable.run();
                        this.flag = false;
                     }
                  }
               }
            } else {
               ClientPlayerInteractionManagerAccessor var113 = (ClientPlayerInteractionManagerAccessor)(Object)MINECRAFTCLIENT.interactionManager;
               float var42 = var113.hookGetCurrentBreakingProgress();
               float var92 = this.v.getValue();
               if (var42 >= var92) {
                  var113.hookSetCurrentBreakingProgress(1.0F);
               }
            }

            ItemStack var95 = Managers.manager6.getItemStack631();
            this.itemStack = var95;
            this.execute60();
            if (this.y > 0) {
               int var97 = this.y - 1;
               this.y = var97;
            }
         } else {
            Object var78 = null;
            this.runnable = (Runnable)var78;
            Object var79 = null;
            this.helper68 = (Helper68)var79;
            Object var80 = null;
            this.helper682 = (Helper68)var80;
         }
      }
   }

   private void execute60() {
      boolean var50;
      if (this.helper682 != null) {
         ClientWorld var9 = MINECRAFTCLIENT.world;
         BlockPos var53 = this.helper682.blockPos;
         if (var9.isAir(var53)) {
            var50 = true;
         } else {
            var50 = false;
         }
      } else {
         var50 = false;
      }

      boolean var3 = var50;
      BlockPos var15;
      if (this.helper682 != null) {
         var15 = this.helper682.blockPos;
      } else {
         var15 = null;
      }

      BlockPos var4 = var15;
      boolean var51;
      if (this.helper68 != null) {
         ClientWorld var19 = MINECRAFTCLIENT.world;
         BlockPos var56 = this.helper68.blockPos;
         if (var19.isAir(var56)) {
            var51 = true;
         } else {
            var51 = false;
         }
      } else {
         var51 = false;
      }

      boolean var5 = var51;
      BlockPos var25;
      if (this.helper68 != null) {
         var25 = this.helper68.blockPos;
      } else {
         var25 = null;
      }

      BlockPos var6 = var25;
      if (var4 != null && this.blockPos != null) {
         BlockPos var30 = this.blockPos;
         BlockPos var57 = var4;
         if (var30.equals(var57) && !this.flag6 && var3) {
            BlockPos var58 = var4;
            this.setValue943(var58);
         }
      }

      if (var6 != null && this.blockPos8 != null) {
         BlockPos var40 = this.blockPos8;
         BlockPos var59 = var6;
         if (var40.equals(var59) && !this.flag7 && var5) {
            BlockPos var60 = var6;
            this.setValue943(var60);
         }
      }

      boolean var61 = var3;
      this.flag6 = var61;
      BlockPos var62 = var4;
      this.blockPos = var62;
      boolean var63 = var5;
      this.flag7 = var63;
      BlockPos var64 = var6;
      this.blockPos8 = var64;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof PlayerActionC2SPacket var5) {
         Action var12 = var5.getAction();
         Action var3 = Action.START_DESTROY_BLOCK;
         if (var12 != var3) {
            Action var14 = var5.getAction();
            Action var38 = Action.STOP_DESTROY_BLOCK;
            if (var14 == var38) {
               long var39 = System.currentTimeMillis();
               this.longVal = var39;
               Object var18 = this.config11.getValue();
               DisablerNewDisablerEnum var41 = DisablerNewDisablerEnum.Time;
               if (var18 != var41) {
                  long var43 = this.longVal;
                  this.longVal3 = var43;
               }
            }
         } else {
            long var45 = System.currentTimeMillis();
            this.longVal3 = var45;
            if (var5.getPos().getY() != -999) {
               Object var26 = this.config11.getValue();
               DisablerNewDisablerEnum var48 = DisablerNewDisablerEnum.Disabler;
               if (var26 == var48) {
                  Object var29 = this.w.getValue();
                  DamagePacketEnum var49 = DamagePacketEnum.Damage;
                  if (var29 == var49) {
                     Managers.singleplayerManager.setValue614(var1x -> method1565(var5, var1x));
                  }
               }

               Object var33 = this.config11.getValue();
               DisablerNewDisablerEnum var52 = DisablerNewDisablerEnum.NewDisabler;
               if (var33 == var52) {
                  Object var36 = this.w.getValue();
                  DamagePacketEnum var53 = DamagePacketEnum.Damage;
                  if (var36 == var53) {
                     Managers.singleplayerManager.setValue614(var0 -> {
                        Action var2 = Action.START_DESTROY_BLOCK;
                        BlockPos var3x = method1538();
                        Direction var4 = Direction.UP;
                        return new PlayerActionC2SPacket(var2, var3x, var4, var0);
                     });
                  }
               }
            }
         }
      }
   }

   public ItemStack getItemStack370() {
      return Managers.manager6.getItemStack631();
   }

   public boolean method1212(Block var1) {
      Object var5 = this.o.getValue();
      AllWhitelistEnum3 var3 = AllWhitelistEnum3.Blacklist;
      if (var5 == var3) {
         boolean var20;
         if (!this.m.getValue().contains(var1)) {
            var20 = true;
         } else {
            var20 = false;
         }

         return var20;
      } else {
         Object var8 = this.o.getValue();
         AllWhitelistEnum3 var21 = AllWhitelistEnum3.Whitelist;
         boolean var14;
         if (var8 == var21) {
            if (this.n.getValue().contains(var1)) {
               var14 = true;
            } else {
               var14 = false;
            }
         } else {
            var14 = true;
         }

         return var14;
      }
   }

   public boolean isFlag415() {
      return this.config13.getValue();
   }

   public boolean isFlag764() {
      long var1 = System.currentTimeMillis();
      long var13 = this.longVal;
      boolean var12;
      if (var1 - var13 <= 280L && this.config11.getValue().isFlag1587()) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   public boolean isFlag765() {
      boolean var8;
      if (this.isFlag84()) {
         if (this.config14.getValue()) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = false;
      }

      return var8;
   }

   public boolean getBoolean814() {
      boolean var6;
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.isUsingItem()) {
         var6 = true;
      } else {
         var6 = false;
      }

      return var6;
   }

   public boolean isFlag767() {
      if (this.isFlag84()) {
         if (!this.t.getValue()) {
            return false;
         }

         Object var11 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Damage;
         if (var11 == var2) {
            return true;
         }
      }

      return false;
   }

   public boolean isFlag768() {
      boolean var12;
      if (this.isFlag84()) {
         if (this.u.getValue()) {
            Object var11 = this.w.getValue();
            DamagePacketEnum var2 = DamagePacketEnum.Damage;
            if (var11 == var2) {
               var12 = true;
               return var12;
            }
         }

         var12 = false;
      } else {
         var12 = false;
      }

      return var12;
   }

   public boolean isFlag769() {
      if (this.isFlag84() && this.s.getValue() && !MINECRAFTCLIENT.options.useKey.isPressed()) {
         Object var15 = this.w.getValue();
         DamagePacketEnum var2 = DamagePacketEnum.Damage;
         if (var15 == var2) {
            return true;
         }
      }

      return false;
   }

   public boolean isFlag770() {
      Object var4 = this.w.getValue();
      DamagePacketEnum var2 = DamagePacketEnum.Damage;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public boolean isFlag771() {
      Object var4 = this.w.getValue();
      DamagePacketEnum var2 = DamagePacketEnum.Packet;
      boolean var5;
      if (var4 == var2) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private static ToJsonHelper method1191(String var0, Runnable var1) {
      return new ToJsonHelper(var0, -1, var1);
   }

   static boolean method438(BlockPos var0) {
      boolean var7;
      if (MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.world.isAir(var0)) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = true;
      }

      return var7;
   }

   static Packet<ServerPlayPacketListener> method1565(PlayerActionC2SPacket var0, int var1) {
      Action var3 = Action.STOP_DESTROY_BLOCK;
      BlockPos var7 = var0.getPos();
      Direction var8 = var0.getDirection();
      return new PlayerActionC2SPacket(var3, var7, var8, var1);
   }

   static Packet<ServerPlayPacketListener> method1566(BlockPos var0, Direction var1, int var2) {
      Action var4 = Action.START_DESTROY_BLOCK;
      return new PlayerActionC2SPacket(var4, var0, var1, var2);
   }

   static Packet<ServerPlayPacketListener> method1567(BlockPos var0, Direction var1, int var2) {
      Action var4 = Action.STOP_DESTROY_BLOCK;
      return new PlayerActionC2SPacket(var4, var0, var1, var2);
   }

   public static BlockPos method1538() {
      return new BlockPos(0, -999, 0);
   }

   public static boolean method1532(Block var0) {
      boolean var10;
      if (!(var0 instanceof AirBlock)) {
         if (var0.getHardness() != -1.0F) {
            if (var0.getHardness() == 100.0F) {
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

   public static boolean method603(BlockPos var0) {
      boolean var9;
      if (MINECRAFTCLIENT.world != null) {
         if (method1532(MINECRAFTCLIENT.world.getBlockState(var0).getBlock())) {
            var9 = true;
         } else {
            var9 = false;
         }
      } else {
         var9 = false;
      }

      return var9;
   }

   public static boolean method940(BlockState var0) {
      return method1532(var0.getBlock());
   }

   private static Color method1568(Color var0, int var1) {
      int var16 = Math.clamp(var1, 0, 255);
      int var12 = var0.getRed();
      int var14 = var0.getGreen();
      int var15 = var0.getBlue();
      int var6 = var16;
      return new Color(var12, var14, var15, var6);
   }

   private static Color method1569(Color var0, Color var1, double var2) {
      double var109 = Math.clamp(var2, 0.0, 1.0);
      double var22 = var0.getRed();
      int var57 = var1.getRed();
      int var86 = var0.getRed();
      double var59 = var57 - var86;
      double var96 = var109;
      double var61 = var59 * var96;
      int var14 = Math.min((int)(var22 + var61), 255);
      double var30 = var0.getGreen();
      int var64 = var1.getGreen();
      int var88 = var0.getGreen();
      double var66 = var64 - var88;
      double var98 = var109;
      double var68 = var66 * var98;
      int var15 = Math.min((int)(var30 + var68), 255);
      double var38 = var0.getBlue();
      int var71 = var1.getBlue();
      int var90 = var0.getBlue();
      double var73 = var71 - var90;
      double var100 = var109;
      double var75 = var73 * var100;
      int var16 = Math.min((int)(var38 + var75), 255);
      double var46 = var0.getAlpha();
      int var78 = var1.getAlpha();
      int var92 = var0.getAlpha();
      double var80 = var78 - var92;
      double var102 = var109;
      double var82 = var80 * var102;
      int var17 = Math.min((int)(var46 + var82), 255);
      int var93 = var14;
      int var85 = Math.max(0, var93);
      int var104 = var15;
      int var95 = Math.max(0, var104);
      int var12 = var16;
      int var106 = Math.max(0, var12);
      int var13 = var17;
      int var108 = Math.max(0, var13);
      return new Color(var85, var95, var106, var108);
   }

   public static float method1570(PlayerEntity var0, ItemStack var1, BlockState var2, boolean var3, boolean var4, boolean var5) {
      if (SpearFix.method499(var1)) {
         return 0.0F;
      }

      Item var10 = var1.getItem();
      if (var0.isCreative()) {
         float var105;
         if (!(var10 instanceof SwordItem)) {
            Item var102 = var10;
            Item var123 = Items.TRIDENT;
            if (var102 != var123) {
               Item var103 = var10;
               Item var124 = Items.DEBUG_STICK;
               if (var103 != var124) {
                  Item var104 = var10;
                  Item var125 = Items.MACE;
                  if (var104 != var125) {
                     var105 = 1.0F;
                     return var105;
                  }
               }
            }

            var105 = 0.0F;
         } else {
            var105 = 0.0F;
         }

         return var105;
      } else {
         float var11 = var2.getBlock().getHardness();
         if (var11 == -1.0F) {
            return 0.0F;
         }

         float var12 = method1571(var2, var1);
         if (StatusEffectUtil.hasHaste(var0)) {
            float var34 = var12;
            float var129 = (StatusEffectUtil.getHasteAmplifier(var0) + 1) * 0.2F;
            float var109 = 1.0F + var129;
            var12 = var34 * var109;
         }

         RegistryEntry var110 = StatusEffects.MINING_FATIGUE;
         if (var0.hasStatusEffect(var110)) {
            RegistryEntry var111 = StatusEffects.MINING_FATIGUE;
            switch (var0.getStatusEffect(var111).getAmplifier()) {
               case 0:
                  var12 *= 0.3F;
                  break;
               case 1:
                  var12 *= 0.09F;
                  break;
               case 2:
                  var12 *= 0.0027F;
                  break;
               default:
                  var12 *= 8.1E-4F;
            }
         }

         label93:
         if (var5) {
            boolean var13 = false;
            Iterator var14 = var0.getArmorItems().iterator();

            label90:
            while (true) {
               if (var14.hasNext()) {
                  ComponentMap var55 = ((ItemStack)var14.next()).getComponents();
                  ComponentType<ItemEnchantmentsComponent> var113 = DataComponentTypes.ENCHANTMENTS;
                  ItemEnchantmentsComponent var17 = var55.get(var113);
                  if (var17 == null) {
                     continue;
                  }

                  Iterator var18 = var17.getEnchantments().iterator();

                  while (true) {
                     if (!var18.hasNext()) {
                        continue label90;
                     }

                     RegistryEntry var19 = (RegistryEntry)var18.next();
                     if (var19.getKey().isPresent()) {
                        RegistryKey var73 = (RegistryKey)var19.getKey().get();
                        RegistryKey var114 = Enchantments.AQUA_AFFINITY;
                        if (var73.equals(var114)) {
                           var13 = true;
                           boolean var133 = var13;
                           if (var133) {
                              break label93;
                           }
                           break label90;
                        }
                     }
                  }
               }

               boolean var76 = var13;
               if (var76) {
                  break label93;
               }
               break;
            }

            var12 /= 5.0F;
         }

         if (var3) {
            if (!var0.isOnGround() && var4) {
               float var83 = var12;
               float var116 = 5.0F;
               float var84 = var83 / var116;
               var12 = var84;
            }
         } else {
            float var134 = var12;
            float var136 = 5.0F;
            float var135 = var134 / var136;
            var12 = var135;
         }

         float var92;
         if (var2.isToolRequired()) {
            if (!var1.isSuitableFor(var2)) {
               var92 = 100.0F;
            } else {
               var92 = 30.0F;
            }
         } else {
            var92 = 30.0F;
         }

         float var131 = var92;
         float var89 = var12;
         float var118 = var11;
         float var90 = var89 / var118;
         float var119 = var131;
         return var90 / var119;
      }
   }

   public static float method1571(BlockState var0, ItemStack var1) {
      if (SpearFix.method499(var1)) {
         return 0.0F;
      }

      float var5 = var1.getMiningSpeedMultiplier(var0);
      if (var5 > 1.0F && var1.isSuitableFor(var0)) {
         RegistryKey var23 = Enchantments.EFFICIENCY;
         int var6 = Helper103.method1935(var1, var23);
         if (var6 > 0) {
            float var18 = var5;
            int var24 = var6;
            int var4 = var6;
            float var27 = var24 * var4 + 1;
            var5 = var18 + var27;
         }
      }

      return var5;
   }

   public void method1572(BlockPos var1, Direction var2) {
      int var10 = this.p.getValue();
      boolean var6 = this.method1564(var1, var10);
   }

   public boolean method696(BlockPos var1) {
      if (var1 == null) {
         return false;
      }

      int var11 = this.p.getValue();
      return this.method1563(var1, var11);
   }

   public boolean method708(BlockPos var1) {
      if (var1 == null) {
         return false;
      }

      if (this.helper682 != null) {
         if (this.helper682.blockPos.equals(var1)) {
            return true;
         }

         SpeedMine var10 = this;
         Helper68 var11 = var10.helper68;
         if (var11 == null) {
            return false;
         }
      } else {
         SpeedMine var21 = this;
         Helper68 var22 = var21.helper68;
         if (var22 == null) {
            return false;
         }
      }

      return !this.helper68.flag && this.helper68.blockPos.equals(var1);
   }

   public boolean isFlag772() {
      boolean var8;
      if (this.helper682 == null) {
         if (this.helper68 != null && !this.helper68.flag) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = true;
      }

      return var8;
   }

   public BlockPos getBlockPos1573() {
      BlockPos var5;
      if (this.helper682 != null) {
         var5 = this.helper682.blockPos;
      } else {
         var5 = null;
      }

      return var5;
   }

   public BlockPos getBlockPos1574() {
      BlockPos var8;
      if (this.helper68 != null && !this.helper68.flag) {
         var8 = this.helper68.blockPos;
      } else {
         var8 = null;
      }

      return var8;
   }

   public Helper68 getHelper681575() {
      return this.helper682;
   }

   public float method363() {
      if (this.helper682 != null) {
         if (MINECRAFTCLIENT.world != null) {
            ClientWorld var7 = MINECRAFTCLIENT.world;
            BlockPos var14 = this.helper682.blockPos;
            if (var7.isAir(var14)) {
               return -1.0F;
            }

            SpeedMine var15 = this;
            Helper68 var16 = var15.helper682;
            return var16.floatVal2;
         } else {
            SpeedMine var9 = this;
            Helper68 var10 = var9.helper682;
            return var10.floatVal2;
         }
      } else {
         return -1.0F;
      }
   }

   public float method366() {
      if (this.helper68 == null || this.helper68.flag) {
         return -1.0F;
      }

      if (MINECRAFTCLIENT.world != null) {
         ClientWorld var10 = MINECRAFTCLIENT.world;
         BlockPos var17 = this.helper68.blockPos;
         if (var10.isAir(var17)) {
            return -1.0F;
         }

         SpeedMine var18 = this;
         Helper68 var19 = var18.helper68;
         return var19.floatVal2;
      } else {
         SpeedMine var13 = this;
         Helper68 var14 = var13.helper68;
         return var14.floatVal2;
      }
   }

   public float method429() {
      if (this.helper682 != null && MINECRAFTCLIENT.world != null) {
         ClientWorld var7 = MINECRAFTCLIENT.world;
         BlockPos var12 = this.helper682.blockPos;
         return var7.isAir(var12) ? 1.0F : -1.0F;
      } else {
         return -1.0F;
      }
   }

   public BlockPos getBlockPos1576() {
      return this.getBlockPos1574();
   }

   public float method687() {
      return this.method366();
   }

   public boolean isFlag773() {
      boolean var8;
      if (this.helper682 == null || this.helper68 == null) {
         var8 = true;
      } else if (this.helper68.flag) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public boolean isFlag775() {
      boolean var9;
      if (this.helper682 != null) {
         if (MINECRAFTCLIENT.world != null) {
            ClientWorld var7 = MINECRAFTCLIENT.world;
            BlockPos var11 = this.helper682.blockPos;
            if (var7.isAir(var11)) {
               var9 = true;
               return var9;
            }
         }

         var9 = false;
      } else {
         var9 = true;
      }

      return var9;
   }

   public boolean isFlag777() {
      if (!this.f.getValue()) {
         return false;
      }

      boolean var18;
      if (this.helper68 == null || this.helper68.flag) {
         var18 = true;
      } else if (MINECRAFTCLIENT.world != null) {
         ClientWorld var16 = MINECRAFTCLIENT.world;
         BlockPos var20 = this.helper68.blockPos;
         if (var16.isAir(var20)) {
            var18 = true;
         } else {
            var18 = false;
         }
      } else {
         var18 = false;
      }

      return var18;
   }

   public BlockPos getBlockPos1577() {
      if (this.helper682 != null && this.h.getValue()) {
         if (MINECRAFTCLIENT.world == null) {
            return null;
         }

         ClientWorld var12 = MINECRAFTCLIENT.world;
         BlockPos var19 = this.helper682.blockPos;
         if (var12.isAir(var19)) {
            return this.helper682.blockPos;
         }
      }

      return null;
   }

   public boolean method711(BlockPos var1) {
      if (var1 != null) {
         if (MINECRAFTCLIENT.player == null) {
            return false;
         }

         double var14 = this.r.getValue();
         ClientPlayerEntity var25 = MINECRAFTCLIENT.player;
         double var34 = var1.getX() + 0.5;
         double var42 = var1.getY() + 0.5;
         double var48 = var1.getZ() + 0.5;
         double var26 = var25.squaredDistanceTo(var34, var42, var48);
         double var4 = var14;
         double var8 = var14;
         double var36 = var4 * var8;
         boolean var29;
         if (var26 <= var36) {
            var29 = true;
         } else {
            var29 = false;
         }

         return var29;
      } else {
         return false;
      }
   }

   public float method856() {
      return this.r.getValue().floatValue();
   }

   public float method857() {
      return this.config22.getValue().floatValue();
   }

   public Config<DamagePacketEnum> getConfig1578() {
      return this.w;
   }

   public void method1579(BlockPos var1, int var2) {
      BlockPos var8;
      if (var1 != null) {
         var8 = var1.toImmutable();
      } else {
         var8 = null;
      }

      this.z = var8;
      this.y = var2;
   }

   public boolean method1580(BlockPos var1) {
      boolean var8;
      if (this.y > 0) {
         if (var1 != null) {
            BlockPos var9 = this.z;
            if (var1.equals(var9)) {
               var8 = true;
               return var8;
            }
         }

         var8 = false;
      } else {
         var8 = false;
      }

      return var8;
   }

   public float method1581(BlockState var1, ClientWorld var2, BlockPos var3) {
      if (MINECRAFTCLIENT.player == null) {
         return 0.0F;
      }

      float var10 = 1.0F;
      ItemStack var11 = MINECRAFTCLIENT.player.getMainHandStack();

      for (int var12 = 0; var12 < 9; var12++) {
         PlayerInventory var28 = MINECRAFTCLIENT.player.getInventory();
         int var37 = var12;
         ItemStack var13 = var28.getStack(var37);
         ItemStack var38 = var13;
         float var14 = method1571(var1, var38);
         float var32 = var14;
         float var39 = var10;
         if (var32 > var39) {
            var10 = var14;
            var11 = var13;
         }
      }

      ClientPlayerEntity var24 = MINECRAFTCLIENT.player;
      ItemStack var36 = var11;
      return method1570(var24, var36, var1, true, false, false);
   }

   public boolean isFlag778() {
      AutoMine var2 = AutoMine.getAutoMineModule1127();
      boolean var8;
      if (var2 != null && var2.isFlag84() && this.isFlag84()) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public static boolean method1582(BlockPos var0) {
      if (var0 == null) {
         return false;
      }

      SpeedMine var3 = getSpeedMineModule1560();
      if (var3 != null) {
         if (!var3.isFlag84()) {
            return false;
         }

         BlockPos var4 = var3.getBlockPos1577();
         boolean var16;
         if (var4 != null) {
            if (var4.equals(var0)) {
               var16 = true;
            } else {
               var16 = false;
            }
         } else {
            var16 = false;
         }

         return var16;
      } else {
         return false;
      }
   }

   public boolean method1583(BlockPos var1) {
      boolean var10;
      if (this.method708(var1) && this.h.getValue()) {
         var10 = true;
      } else {
         var10 = false;
      }

      return var10;
   }

   public void setValue975(BlockPos var1) {
      if (this.helper682 != null && this.helper682.blockPos.equals(var1) && MINECRAFTCLIENT.world != null && MINECRAFTCLIENT.world.isAir(var1)) {
         Object var16 = null;
         this.helper682 = (Helper68)var16;
      }
   }

   public void execute948() {
      if (this.helper682 != null && MINECRAFTCLIENT.world != null) {
         ClientWorld var7 = MINECRAFTCLIENT.world;
         BlockPos var11 = this.helper682.blockPos;
         if (var7.isAir(var11)) {
            Object var12 = null;
            this.helper682 = (Helper68)var12;
         }
      }
   }

   public boolean isFlag779() {
      return this.isFlag87();
   }

   public boolean method1584(BlockPos var1, int var2) {
      return this.method1564(var1, var2);
   }

   static {
      Helper98 var7 = new Helper98();
      HELPER98 = var7;
      ArrayList var8 = new ArrayList();
      LIST = var8;
   }
}
