package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.NORMALSILENTEnum2;
import net.hachimi.client.api.enums.SPHERESELECTEnum;
import net.hachimi.client.api.enums.WHITELISTBLACKLISTEnum3;
import net.hachimi.client.api.model.Data26;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.api.render.Animation;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerAttackEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.EqualsHelper2;
import net.hachimi.client.util.Helper103;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper116;
import net.hachimi.client.util.Helper117;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper144;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class Nuker extends BlockPlacer {
   private final Queue<BlockPos> queue;
   private final Queue<EqualsHelper2> queue1;
   Config<WHITELISTBLACKLISTEnum3> config2;
   Config<List<Block>> config6;
   Config<List<Block>> config7;
   Config<SPHERESELECTEnum> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Float> config11;
   Config<Boolean> config12;
   Config<Integer> config13;
   Config<Float> config14;
   Config<NORMALSILENTEnum2> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Boolean> u;
   Config<Color> t;
   Config<Color> s;
   Config<Boolean> r;
   Config<Integer> q;
   Config<Boolean> p;
   private EqualsHelper2 o;
   private EqualsHelper2 n;
   private boolean m;
   private boolean l;
   private boolean k;
   private int j;
   private Data26 i;
   private Data26 h;

   public Nuker() {
      super("Nuker", "Clears nearby blocks", COMBATMISCEnum.PLAYER);
      LinkedList var37 = new LinkedList();
      this.queue = var37;
      ArrayDeque var38 = new ArrayDeque();
      this.queue1 = var38;
      WHITELISTBLACKLISTEnum3 var227 = WHITELISTBLACKLISTEnum3.ALL;
      WHITELISTBLACKLISTEnum3[] var298 = WHITELISTBLACKLISTEnum3.values();
      EnumConfig var85 = new EnumConfig<>("Selection", "The selection of blocks to use for scaffold", var227, var298);
      Config var40 = this.register(var85);
      this.config2 = var40;
      Block[] var231 = new Block[2];
      Block var10 = Blocks.OBSIDIAN;
      var231[0] = var10;
      Block var342 = Blocks.CRYING_OBSIDIAN;
      var231[1] = var342;
      BlockListConfig var86 = new BlockListConfig("Whitelist", "Valid block whitelist", var231);
      Config var42 = this.register(var86);
      this.config6 = var42;
      Block[] var235 = new Block[0];
      BlockListConfig var87 = new BlockListConfig("Blacklist", "Valid block blacklist", var235);
      Config var44 = this.register(var87);
      this.config7 = var44;
      SPHERESELECTEnum var238 = SPHERESELECTEnum.SPHERE;
      SPHERESELECTEnum[] var302 = SPHERESELECTEnum.values();
      EnumConfig var88 = new EnumConfig<>("Mode", "The nuker selection mode", var238, var302);
      Config var46 = this.register(var88);
      this.config8 = var46;
      Boolean var242 = false;
      BooleanConfig var89 = new BooleanConfig("Flatten", "Only clears above the player y-level", var242, () -> {
         Object var4 = this.config8.getValue();
         SPHERESELECTEnum var2 = SPHERESELECTEnum.SPHERE;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var48 = this.register(var89);
      this.config9 = var48;
      Boolean var246 = false;
      BooleanConfig var90 = new BooleanConfig("StrictDirection", "Only mines on visible faces", var246);
      Config var50 = this.register(var90);
      this.config10 = var50;
      Float var250 = 0.0F;
      Float var309 = 4.0F;
      Float var335 = 6.0F;
      NumberConfig var91 = new NumberConfig<>("Range", "The range to mine blocks", var250, var309, var335);
      Config var52 = this.register(var91);
      this.config11 = var52;
      Boolean var254 = false;
      BooleanConfig var92 = new BooleanConfig("DoubleBreak", "Allows you to mine two blocks at once", var254);
      Config var54 = this.register(var92);
      this.config12 = var54;
      Integer var258 = 5;
      Integer var313 = 20;
      Integer var337 = 60;
      NumberConfig var93 = new NumberConfig<>(
         "MiningTicks", "The max number of ticks to hold a pickaxe for the packet mine", var258, var313, var337, () -> this.config12.getValue()
      );
      Config var56 = this.register(var93);
      this.config13 = var56;
      Float var262 = 0.1F;
      Float var316 = 1.0F;
      Float var339 = 1.0F;
      NumberConfig var94 = new NumberConfig<>("Speed", "The speed to mine blocks", var262, var316, var339);
      Config var58 = this.register(var94);
      this.config14 = var58;
      NORMALSILENTEnum2 var265 = NORMALSILENTEnum2.SILENT;
      NORMALSILENTEnum2[] var318 = NORMALSILENTEnum2.values();
      EnumConfig var95 = new EnumConfig<>("AutoSwap", "Swaps to the best tool once the mining is complete", var265, var318);
      Config var60 = this.register(var95);
      this.z = var60;
      Boolean var269 = false;
      BooleanConfig var96 = new BooleanConfig("SwapBefore", "Swaps before mining", var269, () -> {
         Object var4 = this.z.getValue();
         NORMALSILENTEnum2 var2 = NORMALSILENTEnum2.OFF;
         boolean var6;
         if (var4 != var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var62 = this.register(var96);
      this.y = var62;
      Boolean var273 = true;
      BooleanConfig var97 = new BooleanConfig("Rotate", "Rotates when mining the block", var273);
      Config var64 = this.register(var97);
      this.x = var64;
      Boolean var277 = false;
      BooleanConfig var98 = new BooleanConfig("SwitchReset", "Resets mining after switching items", var277);
      Config var66 = this.register(var98);
      this.w = var66;
      Boolean var281 = false;
      BooleanConfig var99 = new BooleanConfig("Grim", "Uses grim block breaking speeds", var281);
      Config var68 = this.register(var99);
      this.v = var68;
      Boolean var285 = false;
      BooleanConfig var100 = new BooleanConfig("GrimV3", "Allows mining on new grim servers", var285, () -> this.v.getValue());
      Config var70 = this.register(var100);
      this.u = var70;
      Color var154 = Color.RED;
      ColorConfig var103 = method1535("MineColor", "The mine render color", var154);
      Config var72 = this.register(var103);
      this.t = var72;
      Color var157 = Color.GREEN;
      ColorConfig var106 = method1535("DoneColor", "The done render color", var157);
      Config var74 = this.register(var106);
      this.s = var74;
      Boolean var289 = false;
      BooleanConfig var107 = new BooleanConfig("Debug-Ticks", "Shows the mining ticks", var289);
      Config var76 = this.register(var107);
      this.r = var76;
      Integer var293 = 0;
      Integer var331 = 250;
      Integer var341 = 1000;
      NumberConfig var108 = new NumberConfig<>("Fade-Time", "Time to fade", var293, var331, var341);
      Config var78 = this.register(var108);
      this.q = var78;
      Boolean var297 = false;
      BooleanConfig var109 = new BooleanConfig("SmoothColor", "Interpolates from start to done color", var297);
      Config var80 = this.register(var109);
      this.p = var80;
      EqualsHelper2 var118 = EqualsHelper2.getEqualsHelper21527();
      Animation var165 = method1089(200.0F);
      Data26 var81 = new Data26(var118, var165);
      this.i = var81;
      EqualsHelper2 var119 = EqualsHelper2.getEqualsHelper21527();
      Animation var167 = method1089(200.0F);
      Data26 var82 = new Data26(var119, var167);
      this.h = var82;
   }

   @Override
   public void onDisable() {
      this.queue1.clear();
      Object var2 = null;
      this.o = (EqualsHelper2)var2;
      if (this.n != null) {
         EqualsHelper2 var20 = this.n;
         this.setValue1529(var20);
         Object var21 = null;
         this.n = (EqualsHelper2)var21;
      }

      EqualsHelper2 var3 = EqualsHelper2.getEqualsHelper21527();
      Animation var28 = method1089(200.0F);
      Data26 var22 = new Data26(var3, var28);
      this.i = var22;
      EqualsHelper2 var27 = EqualsHelper2.getEqualsHelper21527();
      Animation var30 = method1089(200.0F);
      Data26 var23 = new Data26(var27, var30);
      this.h = var23;
      this.j = 0;
      this.k = false;
      if (this.m) {
         Managers.manager6.execute53();
         this.m = false;
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      AntiCheat var6 = AntiCheat.getAntiCheatModule756();
      if (var6 != null) {
         if (var6.isFlag790()) {
            return;
         }

         MinecraftClient var15 = MINECRAFTCLIENT;
         ClientPlayerEntity var16 = var15.player;
         if (var16 == null) {
            return;
         }
      } else {
         MinecraftClient var288 = MINECRAFTCLIENT;
         ClientPlayerEntity var289 = var288.player;
         if (var289 == null) {
            return;
         }
      }

      if (MINECRAFTCLIENT.world != null) {
         if (!MINECRAFTCLIENT.player.isCreative() && !MINECRAFTCLIENT.player.isSpectator()) {
            StageEvent.EventStage var26 = var1.getStage();
            StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
            if (var26 == var3) {
               if (this.isFlag764()) {
                  if (this.l) {
                     this.l = false;
                  }

                  if (this.k) {
                     this.k = false;
                  }
               }

               int var199 = this.j - 1;
               this.j = var199;
               if (this.o != null) {
                  int var40 = this.o.method76();
                  int var204 = this.config13.getValue();
                  if (var40 > var204) {
                     this.i.animation().setValue2027(false);
                     if (this.m) {
                        Managers.manager6.execute53();
                        this.m = false;
                     }

                     Queue var49 = this.queue;
                     BlockPos var209 = this.o.getBlockPos406();
                     boolean var50 = var49.remove(var209);
                     Object var210 = null;
                     this.o = (EqualsHelper2)var210;
                     if (!this.isFlag764()) {
                        this.k = true;
                     }
                  }
               }

               if (this.o != null) {
                  BlockState var212 = this.o.getBlockState377();
                  ClientWorld var269 = MINECRAFTCLIENT.world;
                  BlockPos var278 = this.o.getBlockPos406();
                  float var8 = this.method1523(var212, var269, var278);
                  EqualsHelper2 var63 = this.o;
                  float var213 = var8;
                  var63.setValue358(var213);
                  int var9 = this.o.method77();
                  float var10 = this.o.method137();
                  float var195;
                  if (this.y.getValue()) {
                     var195 = var8;
                  } else {
                     var195 = 0.0F;
                  }

                  float var11 = var195;
                  float var75 = var10;
                  float var214 = var11;
                  if (var75 + var214 >= 1.0F) {
                     BlockState var218 = this.o.getBlockState377();
                     if (this.method1533(var218) && var9 != -1 && !this.isFlag415()) {
                        this.o.execute52();
                        Manager6 var85 = Managers.manager6;
                        int var220 = var9;
                        var85.setValue83(var220);
                        this.m = true;
                     }
                  }
               }

               label152:
               if (this.m) {
                  label158: {
                     if (this.o != null) {
                        BlockState var224 = this.o.getBlockState377();
                        if (this.method1533(var224)) {
                           break label152;
                        }

                        Manager6 var93 = Managers.manager6;
                        var93.execute53();
                        Nuker var94 = this;
                        boolean var225 = false;
                        var94.m = var225;
                        Nuker var95 = this;
                        Data26 var96 = var95.i;
                        Animation var97 = var96.animation();
                        boolean var226 = false;
                        var97.setValue2027(var226);
                        Nuker var98 = this;
                        EqualsHelper2 var99 = var98.o;
                        if (var99 == null) {
                           break label158;
                        }
                     } else {
                        Manager6 var290 = Managers.manager6;
                        var290.execute53();
                        Nuker var291 = this;
                        boolean var311 = false;
                        var291.m = var311;
                        Nuker var292 = this;
                        Data26 var293 = var292.i;
                        Animation var294 = var293.animation();
                        boolean var312 = false;
                        var294.setValue2027(var312);
                        Nuker var295 = this;
                        EqualsHelper2 var296 = var295.o;
                        if (var296 == null) {
                           break label158;
                        }
                     }

                     Queue var101 = this.queue;
                     BlockPos var229 = this.o.getBlockPos406();
                     boolean var102 = var101.remove(var229);
                  }

                  Object var230 = null;
                  this.o = (EqualsHelper2)var230;
                  if (!this.isFlag764()) {
                     this.k = true;
                  }
               }

               if (this.n != null) {
                  Vec3d var282 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var286 = this.n.getBlockPos406().toCenterPos();
                  Vec3d var116 = var282;
                  Vec3d var232 = var286;
                  double var117 = var116.squaredDistanceTo(var232);
                  double var273 = ((NumberConfig)this.config11).getValueSq();
                  if (!(var117 > var273)) {
                     int var122 = this.n.method76();
                     int var237 = this.config13.getValue();
                     if (var122 > var237) {
                        Nuker var123 = this;
                        Nuker var238 = this;
                        EqualsHelper2 var239 = var238.n;
                        var123.setValue1529(var239);
                        Nuker var124 = this;
                        Data26 var125 = var124.h;
                        Animation var126 = var125.animation();
                        boolean var240 = false;
                        var126.setValue2027(var240);
                        Nuker var127 = this;
                        Queue var128 = var127.queue;
                        Nuker var241 = this;
                        EqualsHelper2 var242 = var241.n;
                        BlockPos var243 = var242.getBlockPos406();
                        boolean var129 = var128.remove(var243);
                        Nuker var130 = this;
                        Object var244 = null;
                        var130.n = (EqualsHelper2)var244;
                     }
                  } else {
                     Nuker var297 = this;
                     Nuker var313 = this;
                     EqualsHelper2 var314 = var313.n;
                     var297.setValue1529(var314);
                     Nuker var298 = this;
                     Data26 var299 = var298.h;
                     Animation var300 = var299.animation();
                     boolean var315 = false;
                     var300.setValue2027(var315);
                     Nuker var301 = this;
                     Queue var302 = var301.queue;
                     Nuker var316 = this;
                     EqualsHelper2 var317 = var316.n;
                     BlockPos var318 = var317.getBlockPos406();
                     boolean var303 = var302.remove(var318);
                     Nuker var304 = this;
                     Object var319 = null;
                     var304.n = (EqualsHelper2)var319;
                  }
               }

               if (this.n != null) {
                  BlockState var245 = this.n.getBlockState377();
                  ClientWorld var276 = MINECRAFTCLIENT.world;
                  BlockPos var281 = this.n.getBlockPos406();
                  float var287 = this.method1523(var245, var276, var281);
                  EqualsHelper2 var139 = this.n;
                  float var246 = var287;
                  var139.setValue358(var246);
                  float var142 = this.n.method137();
                  float var251 = this.config14.getValue();
                  if (var142 >= var251) {
                     BlockState var254 = this.n.getBlockState377();
                     if (this.method1533(var254)) {
                        if (this.isFlag415() && !this.config1.getValue()) {
                           Object var155 = this.z.getValue();
                           NORMALSILENTEnum2 var255 = NORMALSILENTEnum2.OFF;
                           if (var155 == var255) {
                              Nuker var305 = this;
                              Nuker var320 = this;
                              EqualsHelper2 var321 = var320.n;
                              var305.setValue1530(var321);
                              Nuker var306 = this;
                              EqualsHelper2 var307 = var306.n;
                              var307.execute52();
                           }
                        } else {
                           Nuker var156 = this;
                           Nuker var256 = this;
                           EqualsHelper2 var257 = var256.n;
                           var156.setValue1530(var257);
                           Nuker var157 = this;
                           EqualsHelper2 var158 = var157.n;
                           var158.execute52();
                        }
                     } else {
                        EqualsHelper2 var262 = this.n;
                        this.setValue1529(var262);
                        this.h.animation().setValue2027(false);
                        Queue var192 = this.queue;
                        BlockPos var266 = this.n.getBlockPos406();
                        boolean var193 = var192.remove(var266);
                        Object var267 = null;
                        this.n = (EqualsHelper2)var267;
                     }
                  }
               }

               if (!this.queue1.isEmpty() && this.j <= 0) {
                  EqualsHelper2 var284 = this.queue1.poll();
                  if (var284 != null) {
                     EqualsHelper2 var258 = var284;
                     this.setValue1528(var258);
                     this.j = 5;
                  }
               }

               if (this.queue1.isEmpty()) {
                  EqualsHelper2 var285 = this.getEqualsHelper21527();
                  if (var285 != null) {
                     if (this.o == null) {
                        if (this.config12.getValue()) {
                           Nuker var186 = this;
                           EqualsHelper2 var260 = var285;
                           var186.setValue1525(var260);
                           return;
                        }

                        Nuker var184 = this;
                        boolean var185 = var184.isFlag764();
                        if (!var185) {
                           return;
                        }
                     } else {
                        Nuker var308 = this;
                        boolean var309 = var308.isFlag764();
                        if (!var309) {
                           return;
                        }
                     }

                     Nuker var310 = this;
                     EqualsHelper2 var322 = var285;
                     var310.setValue1525(var322);
                  }
               }
            }
         }
      }
   }

   public float method1523(BlockState var1, BlockView var2, BlockPos var3) {
      Object var11 = this.z.getValue();
      NORMALSILENTEnum2 var5 = NORMALSILENTEnum2.OFF;
      if (var11 == var5) {
         ClientPlayerEntity var27 = MINECRAFTCLIENT.player;
         ClientWorld var35 = MINECRAFTCLIENT.world;
         return var1.calcBlockBreakingDelta(var27, var35, var3);
      }

      float var8 = var1.getHardness(var2, var3);
      if (var8 == -1.0F) {
         return 0.0F;
      }

      byte var25;
      if (this.method940(var1)) {
         var25 = 30;
      } else {
         var25 = 100;
      }

      byte var9 = var25;
      float var22 = this.method1524(var1);
      float var32 = var8;
      float var23 = var22 / var32;
      float var34 = var9;
      return var23 / var34;
   }

   private float method1524(BlockState var1) {
      int var6 = EqualsHelper2.method1488(var1);
      PlayerInventory var13 = MINECRAFTCLIENT.player.getInventory();
      int var3 = var6;
      float var7 = var13.getStack(var3).getMiningSpeedMultiplier(var1);
      if (var7 > 1.0F) {
         PlayerInventory var20 = MINECRAFTCLIENT.player.getInventory();
         int var47 = var6;
         ItemStack var8 = var20.getStack(var47);
         ItemStack var22 = var8;
         RegistryKey var48 = Enchantments.EFFICIENCY;
         int var9 = Helper103.method1935(var22, var48);
         if (var9 > 0 && !var8.isEmpty()) {
            float var27 = var7;
            int var49 = var9;
            int var4 = var9;
            float var52 = var49 * var4 + 1;
            var7 = var27 + var52;
         }
      }

      if (StatusEffectUtil.hasHaste(MINECRAFTCLIENT.player)) {
         float var32 = var7;
         float var68 = (StatusEffectUtil.getHasteAmplifier(MINECRAFTCLIENT.player) + 1) * 0.2F;
         float var54 = 1.0F + var68;
         var7 = var32 * var54;
      }

      ClientPlayerEntity var35 = MINECRAFTCLIENT.player;
      RegistryEntry var55 = StatusEffects.MINING_FATIGUE;
      if (var35.hasStatusEffect(var55)) {
         float var37 = var7;
         ClientPlayerEntity var57 = MINECRAFTCLIENT.player;
         RegistryEntry var69 = StatusEffects.MINING_FATIGUE;

         var7 = var37 * switch (var57.getStatusEffect(var69).getAmplifier()) {
            case 0 -> 0.3F;
            case 1 -> 0.09F;
            case 2 -> 0.0027F;
            default -> 8.1E-4F;
         };
      }

      if (!MINECRAFTCLIENT.player.isOnGround()) {
         var7 /= 5.0F;
      }

      return var7;
   }

   private boolean method940(BlockState var1) {
      if (var1.isToolRequired()) {
         int var4 = EqualsHelper2.method1488(var1);
         PlayerInventory var10 = MINECRAFTCLIENT.player.getInventory();
         int var3 = var4;
         return var10.getStack(var3).isSuitableFor(var1);
      } else {
         return true;
      }
   }

   @EventListener
   public void onClientPlayerInteractionManagerAttackEvent(ClientPlayerInteractionManagerAttackEvent var1) {
      if (MINECRAFTCLIENT.player != null && !MINECRAFTCLIENT.player.isCreative() && !MINECRAFTCLIENT.player.isSpectator()) {
         var1.cancel();
         if (var1.getBlockState377().getBlock().getHardness() != -1.0F) {
            BlockState var41 = var1.getBlockState377();
            if (this.method1533(var41)) {
               BlockPos var5 = var1.getBlockPos406();
               Queue var26 = this.queue;
               BlockPos var42 = var5;
               if (!var26.contains(var42)) {
                  Vec3d var6 = MINECRAFTCLIENT.player.getEyePos();
                  Vec3d var7 = var5.toCenterPos();
                  Vec3d var33 = var6;
                  Vec3d var43 = var7;
                  double var34 = var33.squaredDistanceTo(var43);
                  double var47 = ((NumberConfig)this.config11).getValueSq();
                  if (var34 > var47) {
                     return;
                  }

                  Queue var38 = this.queue;
                  BlockPos var44 = var5;
                  boolean var39 = var38.add(var44);
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof UpdateSelectedSlotC2SPacket && this.w.getValue() && this.n != null) {
         this.n.method682(0.0F, 0.0F);
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof BlockUpdateS2CPacket var5) {
         BlockState var28 = var5.getState();
         if (!this.method1533(var28) && this.o != null) {
            BlockPos var17 = this.o.getBlockPos406();
            BlockPos var30 = var5.getPos();
            if (var17.equals(var30)) {
               this.i.animation().setValue2027(false);
               if (this.m) {
                  Managers.manager6.execute53();
                  this.m = false;
               }

               Object var33 = null;
               this.o = (EqualsHelper2)var33;
               Nuker var27 = this;
               boolean var36;
               if (!this.isFlag764()) {
                  var36 = true;
               } else {
                  var36 = false;
               }

               var27.k = var36;
            }
         }
      }
   }

   private List<BlockPos> method599(Vec3d var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var14 = var2;
      double var15 = Math.ceil(this.config11.getValue().floatValue());
      double var17 = -var15;

      while (true) {
         double var38 = var17;
         double var3 = var15;
         if (!(var38 <= var3)) {
            return var14;
         }

         double var74;
         if (this.config9.getValue()) {
            var74 = 0.0;
         } else {
            var74 = -var15;
         }

         double var21 = var74;

         while (true) {
            double var50 = var21;
            double var78 = var15;
            if (!(var50 <= var78)) {
               var17++;
               break;
            }

            double var23 = -var15;

            while (true) {
               double var61 = var23;
               double var82 = var15;
               if (!(var61 <= var82)) {
                  var21++;
                  break;
               }

               ArrayList var68 = var14;
               double var88 = var1.getX();
               double var8 = var17;
               int var92 = (int)(var88 + var8);
               double var93 = var1.getY();
               double var10 = var21;
               int var97 = (int)(var93 + var10);
               double var99 = var1.getZ();
               double var12 = var23;
               int var103 = (int)(var99 + var12);
               Vec3i var5 = new Vec3i(var92, var97, var103);
               BlockPos var77 = new BlockPos(var5);
               boolean var69 = var68.add(var77);
               var23++;
            }
         }
      }
   }

   public void setValue1525(EqualsHelper2 var1) {
      BlockState var41 = var1.getBlockState377();
      if (this.method1533(var41)) {
         BlockPos var43 = var1.getBlockPos406();
         if (!this.method438(var43)) {
            if (!this.config12.getValue()) {
               this.n = var1;
               boolean var17 = this.queue1.offer(var1);
            } else {
               if (this.l) {
                  if (!this.isFlag764()) {
                     return;
                  }

                  Nuker var22 = this;
                  boolean var23 = var22.k;
                  if (var23) {
                     return;
                  }
               } else {
                  Nuker var62 = this;
                  boolean var63 = var62.k;
                  if (var63) {
                     return;
                  }
               }

               if (!this.isFlag764() && !this.l) {
                  if (this.o != null) {
                     this.n = var1;
                     boolean var39 = this.queue1.offer(var1);
                     this.l = true;
                     return;
                  }

                  EqualsHelper2 var48 = this.n.getEqualsHelper22095();
                  this.o = var48;
                  EqualsHelper2 var55 = this.o;
                  Animation var61 = method1089(this.q.getValue().intValue());
                  Data26 var49 = new Data26(var55, var61);
                  this.i = var49;
               }

               this.n = var1;
               boolean var35 = this.queue1.offer(var1);
            }
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !MINECRAFTCLIENT.player.isCreative()) {
         if (!MINECRAFTCLIENT.player.isSpectator()) {
            Color var49;
            if (Settings.getSettingsModule836() != null) {
               var49 = Settings.getSettingsModule836().method840(160);
            } else {
               var49 = new Color(181, 156, 255, 160);
            }

            Color var7 = var49;

            for (BlockPos var9 : this.queue) {
               MatrixStack var29 = var1.getMatrixStack135();
               BlockPos var63 = var9;
               Box var50 = new Box(var63);
               Color var54 = Color.WHITE;
               Color var64 = var7;
               boolean var68 = LinesSidesEnum.Lines.isFlag2023();
               boolean var70 = LinesSidesEnum.Lines.isFlag2024();
               Helper117.method157(var29, var50, var54, var64, var68, var70);
            }

            if (this.h != null && this.h.animation().method2029() > 0.009999999776482582) {
               Data26 var58 = this.h;
               this.method1526(var1, var58, true);
            }

            if (this.i != null && this.i.animation().method2029() > 0.009999999776482582) {
               Data26 var62 = this.i;
               this.method1526(var1, var62, false);
            }
         }
      }
   }

   public void method1526(GameRendererRenderWorldEvent2 var1, Data26 var2, boolean var3) {
      EqualsHelper2 var11 = var2.getEqualsHelper21536();
      Animation var12 = var2.animation();
      double var195 = var12.method2029();
      int var13 = (int)(40.0 * var195);
      double var198 = var12.method2029();
      int var14 = (int)(100.0 * var198);
      ColorConfig var15 = (ColorConfig)this.t;
      ColorConfig var16 = (ColorConfig)this.s;
      Color var251;
      Color var252;
      if (this.p.getValue()) {
         BlockState var150 = var11.getBlockState377();
         Color var149;
         if (!this.method1533(var150)) {
            ColorConfig var133 = var16;
            int var187 = var13;
            var149 = var133.getValue(var187);
         } else {
            float var57 = Math.min(var11.method137(), 1.0F);
            ColorConfig var152 = var16;
            int var200 = var13;
            Color var153 = var152.getValue(var200);
            ColorConfig var201 = var15;
            int var7 = var13;
            Color var202 = var201.getValue(var7);
            var149 = Helper116.method1981(var57, var153, var202);
         }

         var251 = var149;
         BlockState var155 = var11.getBlockState377();
         Color var61;
         if (!this.method1533(var155)) {
            ColorConfig var60 = var16;
            int var156 = var14;
            var61 = var60.getValue(var156);
         } else {
            float var132 = Math.min(var11.method137(), 1.0F);
            ColorConfig var185 = var16;
            int var227 = var14;
            Color var186 = var185.getValue(var227);
            ColorConfig var228 = var15;
            int var239 = var14;
            Color var229 = var228.getValue(var239);
            var61 = Helper116.method1981(var132, var186, var229);
         }

         var252 = var61;
      } else {
         boolean var148;
         if (!(var11.method137() >= 0.95F)) {
            BlockState var190 = var11.getBlockState377();
            if (!this.method1533(var190)) {
               var148 = true;
            } else {
               var148 = false;
            }
         } else {
            var148 = true;
         }

         boolean var253 = var148;
         Color var141;
         if (var253) {
            ColorConfig var140 = var16;
            int var191 = var13;
            var141 = var140.getValue(var191);
         } else {
            ColorConfig var146 = var15;
            int var194 = var13;
            var141 = var146.getValue(var194);
         }

         var251 = var141;
         Color var145;
         if (var253) {
            ColorConfig var144 = var16;
            int var193 = var14;
            var145 = var144.getValue(var193);
         } else {
            ColorConfig var143 = var15;
            int var192 = var14;
            var145 = var143.getValue(var192);
         }

         var252 = var145;
      }

      BlockPos var17;
      VoxelShape var18;
      label79: {
         var17 = var11.getBlockPos406();
         var18 = VoxelShapes.fullCube();
         if (var3) {
            float var67 = var11.method137();
            float var161 = this.config14.getValue();
            if (!(var67 < var161)) {
               break label79;
            }

            EqualsHelper2 var69 = var11;
            BlockState var70 = var69.getBlockState377();
            MinecraftClient var162 = MINECRAFTCLIENT;
            ClientWorld var163 = var162.world;
            BlockPos var203 = var17;
            VoxelShape var71 = var70.getOutlineShape(var163, var203);
            var18 = var71;
            VoxelShape var72 = var18;
            boolean var73 = var72.isEmpty();
            if (!var73) {
               break label79;
            }
         } else {
            EqualsHelper2 var255 = var11;
            BlockState var256 = var255.getBlockState377();
            MinecraftClient var263 = MINECRAFTCLIENT;
            ClientWorld var264 = var263.world;
            BlockPos var267 = var17;
            VoxelShape var257 = var256.getOutlineShape(var264, var267);
            var18 = var257;
            VoxelShape var258 = var18;
            boolean var259 = var258.isEmpty();
            if (!var259) {
               break label79;
            }
         }

         var18 = VoxelShapes.fullCube();
      }

      Box var19 = var18.getBoundingBox();
      Box var77 = var19;
      BlockPos var164 = var17;
      Vec3d var20 = var77.offset(var164).getCenter();
      float var147;
      if (var3) {
         var147 = this.config14.getValue();
      } else {
         var147 = 1.0F;
      }

      float var254;
      label70: {
         float var21;
         label69: {
            var21 = var147;
            if (var3) {
               float var83 = var11.method137();
               float var169 = this.config14.getValue();
               if (!(var83 < var169)) {
                  float var125 = 1.0F;
                  var254 = var125;
                  break label70;
               }

               Nuker var85 = this;
               EqualsHelper2 var170 = var11;
               BlockState var171 = var170.getBlockState377();
               boolean var86 = var85.method1533(var171);
               if (var86) {
                  break label69;
               }
            } else {
               Nuker var260 = this;
               EqualsHelper2 var265 = var11;
               BlockState var266 = var265.getBlockState377();
               boolean var261 = var260.method1533(var266);
               if (var261) {
                  break label69;
               }
            }

            float var262 = 1.0F;
            var254 = var262;
            break label70;
         }

         float var88 = var11.method137();
         float var173 = var11.method137();
         float var205 = var11.method363();
         float var174 = var173 - var205;
         float var207 = var1.method137();
         float var175 = var174 * var207;
         float var89 = var88 + var175;
         float var176 = var21;
         var254 = MathHelper.clamp(var89 / var176, 0.0F, 1.0F);
      }

      double var93 = var19.maxX;
      double var210 = var19.minX;
      double var22 = (var93 - var210) / 2.0;
      double var100 = var19.maxY;
      double var215 = var19.minY;
      double var24 = (var100 - var215) / 2.0;
      double var107 = var19.maxZ;
      double var220 = var19.minZ;
      double var26 = (var107 - var220) / 2.0;
      Vec3d var224 = var20;
      Vec3d var230 = var20;
      Box var113 = new Box(var224, var230);
      double var178 = var22;
      double var232 = var254;
      double var180 = var178 * var232;
      double var234 = var24;
      double var241 = var254;
      double var236 = var234 * var241;
      double var243 = var26;
      double var249 = var254;
      double var245 = var243 * var249;
      Box var28 = var113.expand(var180, var236, var245);
      MatrixStack var116 = var1.getMatrixStack135();
      Box var182 = var28;
      Color var225 = var251;
      Color var238 = var252;
      boolean var240 = LinesSidesEnum.Both.isFlag2023();
      boolean var248 = LinesSidesEnum.Both.isFlag2024();
      Helper117.method157(var116, var182, var225, var238, var240, var248);
      if (this.r.getValue()) {
         String var124 = String.valueOf(var11.method76());
         Vec3d var183 = var20;
         Helper12.method176(var124, var183, -1);
      }
   }

   public EqualsHelper2 getEqualsHelper21527() {
      Object var17 = this.config8.getValue();
      SPHERESELECTEnum var2 = SPHERESELECTEnum.SPHERE;
      if (var17 == var2) {
         Vec3d var131 = MINECRAFTCLIENT.player.getPos();
         Iterator var5 = this.method599(var131).iterator();

         BlockPos var11;
         int var12;
         double var13;
         while (true) {
            if (!var5.hasNext()) {
               return null;
            }

            BlockPos var6 = (BlockPos)var5.next();
            ClientWorld var27 = MINECRAFTCLIENT.world;
            BlockPos var132 = var6;
            BlockState var7 = var27.getBlockState(var132);
            BlockState var133 = var7;
            if (this.method1533(var133)) {
               Block var135 = var7.getBlock();
               if (this.method1212(var135)) {
                  BlockPos var136 = var6;
                  if (!this.method438(var136)) {
                     Vec3d var37 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var138 = var6.toCenterPos();
                     double var8 = var37.squaredDistanceTo(var138);
                     double var40 = var8;
                     double var153 = ((NumberConfig)this.config11).getValueSq();
                     if (var40 <= var153) {
                        int var10 = var6.getY();
                        if (var10 <= -128) {
                           if (var10 != -128 || !(var8 < 1.7976931348623157E308)) {
                              continue;
                           }

                           BlockPos var176 = var6;
                           var11 = var176;
                           int var177 = var10;
                           var12 = var177;
                           double var178 = var8;
                           var13 = var178;
                           break;
                        }

                        BlockPos var50 = var6;
                        var11 = var50;
                        int var51 = var10;
                        var12 = var51;
                        double var52 = var8;
                        var13 = var52;
                        break;
                     }
                  }
               }
            }
         }

         while (var5.hasNext()) {
            BlockPos var170 = (BlockPos)var5.next();
            ClientWorld var60 = MINECRAFTCLIENT.world;
            BlockPos var141 = var170;
            BlockState var172 = var60.getBlockState(var141);
            BlockState var142 = var172;
            if (this.method1533(var142)) {
               Block var144 = var172.getBlock();
               if (this.method1212(var144)) {
                  BlockPos var145 = var170;
                  if (!this.method438(var145)) {
                     Vec3d var70 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var147 = var170.toCenterPos();
                     double var173 = var70.squaredDistanceTo(var147);
                     double var73 = var173;
                     double var160 = ((NumberConfig)this.config11).getValueSq();
                     if (var73 <= var160) {
                        int var175 = var170.getY();
                        int var78 = var175;
                        int var148 = var12;
                        if (var78 <= var148) {
                           int var79 = var175;
                           int var149 = var12;
                           if (var79 == var149) {
                              double var80 = var173;
                              double var162 = var13;
                              if (var80 < var162) {
                                 BlockPos var83 = var170;
                                 var11 = var83;
                                 int var84 = var175;
                                 var12 = var84;
                                 double var85 = var173;
                                 var13 = var85;
                              }
                           }
                        } else {
                           BlockPos var179 = var170;
                           var11 = var179;
                           int var180 = var175;
                           var12 = var180;
                           double var181 = var173;
                           var13 = var181;
                        }
                     }
                  }
               }
            }
         }

         if (var11 != null) {
            Direction var95;
            if (this.config10.getValue()) {
               var95 = Helper144.method932(var11);
            } else {
               var95 = Direction.UP;
            }

            Direction var15 = var95;
            BlockPos var164 = var11;
            Direction var4 = var15;
            return new EqualsHelper2(var164, var4);
         } else {
            return null;
         }
      } else {
         if (this.queue.isEmpty()) {
            return null;
         }

         BlockPos var169;
         label117: {
            if (this.o != null) {
               if (this.n != null) {
                  return null;
               }

               Nuker var165 = this;
               Queue var166 = var165.queue;
               LinkedList var106 = new LinkedList(var166);
               Object var107 = var106.poll();
               BlockPos var108 = (BlockPos)var107;
               var169 = var108;
               Nuker var109 = this;
               EqualsHelper2 var110 = var109.n;
               if (var110 == null) {
                  break label117;
               }
            } else {
               Nuker var187 = this;
               Queue var188 = var187.queue;
               LinkedList var182 = new LinkedList(var188);
               Object var183 = var182.poll();
               BlockPos var184 = (BlockPos)var183;
               var169 = var184;
               Nuker var185 = this;
               EqualsHelper2 var186 = var185.n;
               if (var186 == null) {
                  break label117;
               }
            }

            BlockPos var113 = this.n.getBlockPos406();
            BlockPos var150 = var169;
            if (var113.equals(var150)) {
               var169 = this.queue.poll();
            }
         }

         if (var169 != null) {
            Direction var127;
            if (this.config10.getValue()) {
               var127 = Helper144.method932(var169);
            } else {
               var127 = Direction.UP;
            }

            Direction var171 = var127;
            BlockPos var167 = var169;
            Direction var168 = var171;
            return new EqualsHelper2(var167, var168);
         } else {
            return null;
         }
      }
   }

   public void setValue1528(EqualsHelper2 var1) {
      if (this.config12.getValue()) {
         if (this.u.getValue()) {
            SingleplayerManager var16 = Managers.singleplayerManager;
            Action var4 = Action.STOP_DESTROY_BLOCK;
            BlockPos var73 = var1.getBlockPos406();
            Direction var103 = var1.getDirection407();
            PlayerActionC2SPacket var3 = new PlayerActionC2SPacket(var4, var73, var103);
            var16.setValue612(var3);
            SingleplayerManager var17 = Managers.singleplayerManager;
            Action var57 = Action.START_DESTROY_BLOCK;
            BlockPos var75 = var1.getBlockPos406();
            Direction var105 = var1.getDirection407();
            PlayerActionC2SPacket var39 = new PlayerActionC2SPacket(var57, var75, var105);
            var17.setValue612(var39);
            SingleplayerManager var18 = Managers.singleplayerManager;
            Action var58 = Action.ABORT_DESTROY_BLOCK;
            BlockPos var77 = var1.getBlockPos406();
            Direction var107 = var1.getDirection407();
            PlayerActionC2SPacket var40 = new PlayerActionC2SPacket(var58, var77, var107);
            var18.setValue612(var40);
            SingleplayerManager var19 = Managers.singleplayerManager;
            Action var59 = Action.STOP_DESTROY_BLOCK;
            BlockPos var79 = var1.getBlockPos406();
            Direction var109 = var1.getDirection407();
            PlayerActionC2SPacket var41 = new PlayerActionC2SPacket(var59, var79, var109);
            var19.setValue612(var41);
            SingleplayerManager var20 = Managers.singleplayerManager;
            Hand var60 = Hand.MAIN_HAND;
            HandSwingC2SPacket var42 = new HandSwingC2SPacket(var60);
            var20.setValue612(var42);
            SingleplayerManager var21 = Managers.singleplayerManager;
            Hand var61 = Hand.MAIN_HAND;
            HandSwingC2SPacket var43 = new HandSwingC2SPacket(var61);
            var21.setValue612(var43);
            SingleplayerManager var22 = Managers.singleplayerManager;
            Hand var62 = Hand.MAIN_HAND;
            HandSwingC2SPacket var44 = new HandSwingC2SPacket(var62);
            var22.setValue612(var44);
         } else {
            SingleplayerManager var24 = Managers.singleplayerManager;
            Action var64 = Action.STOP_DESTROY_BLOCK;
            BlockPos var88 = var1.getBlockPos406();
            Direction var111 = var1.getDirection407();
            PlayerActionC2SPacket var46 = new PlayerActionC2SPacket(var64, var88, var111);
            var24.setValue612(var46);
            SingleplayerManager var25 = Managers.singleplayerManager;
            Action var65 = Action.START_DESTROY_BLOCK;
            BlockPos var90 = var1.getBlockPos406();
            Direction var113 = var1.getDirection407();
            PlayerActionC2SPacket var47 = new PlayerActionC2SPacket(var65, var90, var113);
            var25.setValue612(var47);
            SingleplayerManager var26 = Managers.singleplayerManager;
            Action var66 = Action.STOP_DESTROY_BLOCK;
            BlockPos var92 = var1.getBlockPos406();
            Direction var115 = var1.getDirection407();
            PlayerActionC2SPacket var48 = new PlayerActionC2SPacket(var66, var92, var115);
            var26.setValue612(var48);
            SingleplayerManager var27 = Managers.singleplayerManager;
            Action var67 = Action.STOP_DESTROY_BLOCK;
            BlockPos var94 = var1.getBlockPos406();
            Direction var117 = var1.getDirection407();
            PlayerActionC2SPacket var49 = new PlayerActionC2SPacket(var67, var94, var117);
            var27.setValue612(var49);
            SingleplayerManager var28 = Managers.singleplayerManager;
            Action var68 = Action.START_DESTROY_BLOCK;
            BlockPos var96 = var1.getBlockPos406();
            Direction var119 = var1.getDirection407();
            PlayerActionC2SPacket var50 = new PlayerActionC2SPacket(var68, var96, var119);
            var28.setValue612(var50);
            SingleplayerManager var29 = Managers.singleplayerManager;
            Action var69 = Action.STOP_DESTROY_BLOCK;
            BlockPos var98 = var1.getBlockPos406();
            Direction var121 = var1.getDirection407();
            PlayerActionC2SPacket var51 = new PlayerActionC2SPacket(var69, var98, var121);
            var29.setValue612(var51);
            SingleplayerManager var30 = Managers.singleplayerManager;
            Hand var70 = Hand.MAIN_HAND;
            HandSwingC2SPacket var52 = new HandSwingC2SPacket(var70);
            var30.setValue612(var52);
         }
      } else {
         SingleplayerManager var31 = Managers.singleplayerManager;
         Action var71 = Action.START_DESTROY_BLOCK;
         BlockPos var100 = var1.getBlockPos406();
         Direction var123 = var1.getDirection407();
         PlayerActionC2SPacket var53 = new PlayerActionC2SPacket(var71, var100, var123);
         var31.setValue612(var53);
         if (!this.v.getValue()) {
            Managers.singleplayerManager.setValue614(var1x -> method1534(var1, var1x));
            SingleplayerManager var38 = Managers.singleplayerManager;
            Action var72 = Action.STOP_DESTROY_BLOCK;
            BlockPos var102 = var1.getBlockPos406();
            Direction var125 = var1.getDirection407();
            PlayerActionC2SPacket var56 = new PlayerActionC2SPacket(var72, var102, var125);
            var38.setValue612(var56);
         }
      }

      Animation var86 = method1089(this.q.getValue().intValue());
      Data26 var45 = new Data26(var1, var86);
      this.h = var45;
   }

   public void setValue1529(EqualsHelper2 var1) {
      SingleplayerManager var2 = Managers.singleplayerManager;
      Action var4 = Action.ABORT_DESTROY_BLOCK;
      BlockPos var7 = var1.getBlockPos406();
      Direction var8 = var1.getDirection407();
      PlayerActionC2SPacket var3 = new PlayerActionC2SPacket(var4, var7, var8);
      var2.setValue612(var3);
   }

   public void setValue1530(EqualsHelper2 var1) {
      if (this.x.getValue()) {
         float[] var6 = Helper110.method1962(var1.getBlockPos406().toCenterPos());
         if (this.v.getValue()) {
            float var21 = var6[0];
            float var37 = var6[1];
            Helper110.method755(var21, var37);
         } else {
            float var46 = var6[0];
            float var49 = var6[1];
            this.method682(var46, var49);
         }
      }

      label24: {
         int var50 = var1.method77();
         if (var50 != -1) {
            int var25 = var50;
            int var40 = Managers.manager6.method77();
            if (var25 != var40) {
               int var41 = var50;
               this.setValue199(var41);
               this.setValue1531(var1);
               int var43 = var50;
               this.setValue624(var43);
               break label24;
            }
         }

         this.setValue1531(var1);
      }

      if (this.x.getValue()) {
         Helper110.execute52();
      }
   }

   private void setValue1531(EqualsHelper2 var1) {
      SingleplayerManager var2 = Managers.singleplayerManager;
      Action var4 = Action.STOP_DESTROY_BLOCK;
      BlockPos var10 = var1.getBlockPos406();
      Direction var13 = var1.getDirection407();
      PlayerActionC2SPacket var3 = new PlayerActionC2SPacket(var4, var10, var13);
      var2.setValue612(var3);
      SingleplayerManager var7 = Managers.singleplayerManager;
      Action var9 = Action.ABORT_DESTROY_BLOCK;
      BlockPos var12 = var1.getBlockPos406();
      Direction var15 = var1.getDirection407();
      PlayerActionC2SPacket var8 = new PlayerActionC2SPacket(var9, var12, var15);
      var7.setValue612(var8);
   }

   public boolean isFlag764() {
      boolean var10;
      if (this.n != null) {
         float var6 = this.n.method137();
         float var14 = this.config14.getValue();
         if (var6 >= var14) {
            BlockState var17 = this.n.getBlockState377();
            if (!this.method1533(var17)) {
               var10 = true;
               return var10;
            }
         }

         var10 = false;
      } else {
         var10 = true;
      }

      return var10;
   }

   private void setValue199(int var1) {
      switch ((NORMALSILENTEnum2)this.z.getValue()) {
         case NORMAL:
            Managers.manager6.setValue624(var1);
            break;
         case SILENT:
            Managers.manager6.setValue83(var1);
            return;
         case SILENT_ALT:
            Managers.manager6.setValue199(var1);
      }
   }

   private void setValue624(int var1) {
      switch ((NORMALSILENTEnum2)this.z.getValue()) {
         case SILENT:
            Managers.manager6.execute53();
            break;
         case SILENT_ALT:
            Managers.manager6.setValue199(var1);
            break;
         default:
            return;
      }
   }

   private boolean method438(BlockPos var1) {
      if (this.n != null) {
         if (this.n.getBlockPos406().equals(var1)) {
            return true;
         }

         Nuker var9 = this;
         EqualsHelper2 var10 = var9.o;
         if (var10 == null) {
            return false;
         }
      } else {
         Nuker var16 = this;
         EqualsHelper2 var17 = var16.o;
         if (var17 == null) {
            return false;
         }
      }

      boolean var15;
      if (this.o.getBlockPos406().equals(var1)) {
         var15 = true;
      } else {
         var15 = false;
      }

      return var15;
   }

   private boolean method1212(Block var1) {
      if (method1532(var1)) {
         return false;
      }

      return switch ((WHITELISTBLACKLISTEnum3)this.config2.getValue()) {
         case WHITELIST -> ((BlockListConfig)this.config6).contains(var1);
         case BLACKLIST -> {
            if (!((BlockListConfig)this.config7).contains(var1)) {
               yield true;
            } else {
               yield false;
            }
         }
         case ALL -> true;
         default -> {
            Object var3 = null;
            Object var4 = null;
            MatchException var12 = new MatchException((String)var3, (Throwable)var4);
            throw var12;
         }
      };
   }

   private static boolean method1532(Block var0) {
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

   public boolean method1533(BlockState var1) {
      boolean var7;
      if (!var1.isAir()) {
         if (var1.getFluidState().isEmpty()) {
            var7 = true;
         } else {
            var7 = false;
         }
      } else {
         var7 = false;
      }

      return var7;
   }

   static Packet<ServerPlayPacketListener> method1534(EqualsHelper2 var0, int var1) {
      Action var3 = Action.ABORT_DESTROY_BLOCK;
      BlockPos var7 = var0.getBlockPos406();
      Direction var8 = var0.getDirection407();
      return new PlayerActionC2SPacket(var3, var7, var8, var1);
   }

   private static Animation method1089(float var0) {
      return new Animation(true, var0);
   }

   private static ColorConfig method1535(String var0, String var1, Color var2) {
      return new ColorConfig(var0, var1, var2, false, false);
   }
}
