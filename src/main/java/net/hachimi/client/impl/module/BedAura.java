package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.CURRENTAVERAGEEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.model.Data15;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.manager.Manager4;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper117;
import net.hachimi.client.util.Helper134;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper40;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.enums.BedPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BedItem;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.World;

public class BedAura extends BlockPlacer {
   private static BedAura bedAuraModule;
   private final Config<Boolean> config2;
   private final Config<Integer> config6;
   private final Config<Float> config7;
   private final Config<Boolean> config8;
   private final Config<Boolean> config9;
   private final Config<Boolean> config10;
   private final Config<Boolean> config11;
   private final Config<ScreenHotbarEnum> config12;
   private final Config<Boolean> config13;
   private final Config<Integer> config14;
   private final Config<Float> config15;
   private final Config<Boolean> z;
   private final Config<Boolean> y;
   private final Config<Boolean> x;
   private final Config<Integer> w;
   private final Config<Boolean> v;
   private final Config<Integer> u;
   private final Config<Boolean> t;
   private final Config<Float> s;
   private final Config<Float> r;
   private final Config<Boolean> q;
   private static final long p = 1000L;
   private Box o;
   private long n;
   private final Config<Boolean> m;
   private final Config<Color> l;
   private final Config<Color> k;
   private PlayerEntity j;
   private Data15 i;
   private BlockPos h;
   private long g;
   private long f;

   public BedAura() {
      super("BedAura", "Blows enemies up using beds. Nether/End only.", COMBATMISCEnum.COMBAT, 720);
      Boolean var243 = true;
      BooleanConfig var95 = new BooleanConfig("Place", "Enable bed placing", var243);
      Config var42 = this.register(var95);
      this.config2 = var42;
      Integer var247 = 1;
      Integer var335 = 1;
      Integer var383 = 20;
      NumberConfig var96 = new NumberConfig<>("PlaceDelay", "Ticks between placements", var247, var335, var383, () -> this.config2.getValue());
      Config var44 = this.register(var96);
      this.config6 = var44;
      Float var251 = 0.1F;
      Float var338 = 4.0F;
      Float var385 = 6.0F;
      NumberConfig var97 = new NumberConfig<>("PlaceRange", "Reach for placing", var251, var338, var385, () -> this.config2.getValue());
      Config var46 = this.register(var97);
      this.config7 = var46;
      Boolean var255 = true;
      BooleanConfig var98 = new BooleanConfig("Rotate", "Silent rotate when interacting", var255);
      Config var48 = this.register(var98);
      this.config8 = var48;
      Boolean var259 = false;
      BooleanConfig var99 = new BooleanConfig("LiquidPlace", "Allow placing in liquid", var259, () -> this.config2.getValue());
      Config var50 = this.register(var99);
      this.config9 = var50;
      Boolean var263 = false;
      BooleanConfig var100 = new BooleanConfig("AirPlace", "Allow placing against air", var263, () -> this.config2.getValue());
      Config var52 = this.register(var100);
      this.config10 = var52;
      Boolean var267 = false;
      BooleanConfig var101 = new BooleanConfig("StrictDir", "Only interact on visible faces", var267, () -> this.config2.getValue());
      Config var54 = this.register(var101);
      this.config11 = var54;
      ScreenHotbarEnum var270 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var350 = ScreenHotbarEnum.values();
      EnumConfig var102 = new EnumConfig<>("SwapAction", "Swap mode", var270, var350);
      Config var56 = this.register(var102);
      this.config12 = var56;
      Boolean var274 = true;
      BooleanConfig var103 = new BooleanConfig("Break", "Enable bed detonation", var274);
      Config var58 = this.register(var103);
      this.config13 = var58;
      Integer var278 = 1;
      Integer var354 = 1;
      Integer var387 = 20;
      NumberConfig var104 = new NumberConfig<>("BreakDelay", "Ticks between detonations", var278, var354, var387, () -> this.config13.getValue());
      Config var60 = this.register(var104);
      this.config14 = var60;
      Float var282 = 0.1F;
      Float var357 = 4.0F;
      Float var389 = 6.0F;
      NumberConfig var105 = new NumberConfig<>("BreakRange", "Reach for detonating", var282, var357, var389, () -> this.config13.getValue());
      Config var62 = this.register(var105);
      this.config15 = var62;
      Boolean var286 = true;
      BooleanConfig var106 = new BooleanConfig("Instant", "Detonate immediately after placing", var286);
      Config var64 = this.register(var106);
      this.z = var64;
      Boolean var290 = false;
      BooleanConfig var107 = new BooleanConfig("TPSSync", "Factor server TPS into timing", var290);
      Config var66 = this.register(var107);
      this.y = var66;
      Boolean var294 = false;
      BooleanConfig var108 = new BooleanConfig("Extrapolation", "Predict target position ahead", var294);
      Config var68 = this.register(var108);
      this.x = var68;
      Integer var298 = 1;
      Integer var363 = 3;
      Integer var391 = 8;
      NumberConfig var109 = new NumberConfig<>("Ticks", "Ticks ahead to predict", var298, var363, var391, () -> this.x.getValue());
      Config var70 = this.register(var109);
      this.w = var70;
      Boolean var302 = false;
      BooleanConfig var110 = new BooleanConfig("Refill", "Auto-move beds from inventory to hotbar", var302);
      Config var72 = this.register(var110);
      this.v = var72;
      Integer var306 = 1;
      Integer var367 = 1;
      Integer var393 = 9;
      NumberConfig var111 = new NumberConfig<>("RefillSlot", "Hotbar slot to keep stocked (1-9)", var306, var367, var393, () -> this.v.getValue());
      Config var74 = this.register(var111);
      this.u = var74;
      Boolean var310 = false;
      BooleanConfig var112 = new BooleanConfig("Targeting", "Enable damage-based filtering", var310);
      Config var76 = this.register(var112);
      this.t = var76;
      Float var314 = 0.0F;
      Float var371 = 6.0F;
      Float var395 = 12.0F;
      NumberConfig var113 = new NumberConfig<>("MinDamage", "Min damage to target", var314, var371, var395, () -> this.t.getValue());
      Config var78 = this.register(var113);
      this.s = var78;
      Float var318 = 0.0F;
      Float var374 = 10.0F;
      Float var397 = 20.0F;
      NumberConfig var114 = new NumberConfig<>("MaxSelfDmg", "Max self damage allowed", var318, var374, var397, () -> this.t.getValue());
      Config var80 = this.register(var114);
      this.r = var80;
      Boolean var322 = true;
      BooleanConfig var115 = new BooleanConfig("AntiSuicide", "Don't detonate if fatal to self", var322, () -> this.t.getValue());
      Config var82 = this.register(var115);
      this.q = var82;
      Boolean var326 = true;
      BooleanConfig var116 = new BooleanConfig("Render", "Render bed placement box", var326);
      Config var84 = this.register(var116);
      this.m = var84;
      Color var329 = new Color(0, 118, 255, 60);
      ColorConfig var117 = new ColorConfig("FillColor", "Fill color", var329, true, false, () -> this.m.getValue());
      Config var86 = this.register(var117);
      this.l = var86;
      Color var332 = new Color(0, 118, 255, 200);
      ColorConfig var118 = new ColorConfig("OutlineColor", "Outline color", var332, true, false, () -> this.m.getValue());
      Config var88 = this.register(var118);
      this.k = var88;
      this.g = 0L;
      this.f = 0L;
      bedAuraModule = this;
   }

   public static BedAura getBedAuraModule1165() {
      return bedAuraModule;
   }

   @Override
   public void onDisable() {
      Object var2 = null;
      this.j = (PlayerEntity)var2;
      Object var5 = null;
      this.i = (Data15)var5;
      Object var6 = null;
      this.h = (BlockPos)var6;
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (this.m.getValue()) {
         if (this.o != null) {
            long var14 = System.currentTimeMillis();
            long var22 = this.n;
            if (var14 > var22) {
               Object var21 = null;
               this.o = (Box)var21;
            } else {
               MatrixStack var18 = var1.getMatrixStack135();
               Box var20 = this.o;
               Color var27 = this.l.getValue();
               Color var30 = this.k.getValue();
               boolean var31 = LinesSidesEnum.Both.isFlag2023();
               boolean var32 = LinesSidesEnum.Both.isFlag2024();
               Helper117.method157(var18, var20, var27, var30, var31, var32);
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (this.isFlag764()) {
               PlayerEntity var42 = this.getPlayerEntity580();
               this.j = var42;
               if (this.j == null) {
                  Object var43 = null;
                  this.i = (Data15)var43;
                  Object var44 = null;
                  this.h = (BlockPos)var44;
               } else {
                  PlayerEntity var59 = this.j;
                  Data15 var46 = this.method1168(var59);
                  this.i = var46;
                  PlayerEntity var61 = this.j;
                  BlockPos var48 = this.method1167(var61);
                  this.h = var48;
                  if (this.i != null) {
                     if (this.v.getValue()) {
                        this.execute60();
                     }

                     if (this.config13.getValue()) {
                        long var50 = this.f;
                        int var65 = this.config14.getValue();
                        if (this.method1172(var50, var65)) {
                           BlockPos var53 = this.h;
                           this.setValue943(var53);
                        }
                     }

                     if (this.config2.getValue()) {
                        long var55 = this.g;
                        int var70 = this.config6.getValue();
                        if (this.method1172(var55, var70)) {
                           Data15 var58 = this.i;
                           this.setValue1166(var58);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void setValue1166(Data15 var1) {
      if (var1 != null) {
         ScreenHotbarEnum var68 = this.config12.getValue();
         Helper112 var9 = new Helper112(var0 -> var0.getItem() instanceof BedItem, var68);
         Helper112 var6 = var9.getHelper1121968();
         if (var6.isFlag84()) {
            int var8;
            label31: {
               ClientWorld var14 = MINECRAFTCLIENT.world;
               BlockPos var45 = var1.k();
               BlockState var7 = var14.getBlockState(var45);
               if (!var7.isAir()) {
                  if (!var7.isReplaceable()) {
                     return;
                  }

                  Manager6 var20 = Managers.manager6;
                  int var21 = var20.method77();
                  var8 = var21;
                  Helper112 var22 = var6;
                  int var46 = var8;
                  var22.setValue83(var46);
                  BedAura var23 = this;
                  BedAura var47 = this;
                  Data15 var61 = var1;
                  Runnable var48 = () -> {
                     if (this.config8.getValue()) {
                        float[] var8x = Helper110.method1962(var61.g().getPos());
                        Manager8 var17 = Managers.manager8;
                        float var24x = var8x[0];
                        float var26x = var8x[1];
                        Helper40 var3 = new Helper40(500, var24x, var26x);
                        var17.setValue681(var3);
                     }

                     Managers.singleplayerManager.setValue614(var1xx -> {
                        Hand var3x = Hand.MAIN_HAND;
                        BlockHitResult var6x = var61.g();
                        return new PlayerInteractBlockC2SPacket(var3x, var6x, var1xx);
                     });
                     SingleplayerManager var19 = Managers.singleplayerManager;
                     Hand var23x = Hand.MAIN_HAND;
                     HandSwingC2SPacket var22x = new HandSwingC2SPacket(var23x);
                     var19.setValue612(var22x);
                  };
                  var23.setValue154(var48);
                  BedAura var24 = this;
                  Config var25 = var24.z;
                  Object var26 = var25.getValue();
                  Boolean var27 = (Boolean)var26;
                  boolean var28 = var27;
                  if (!var28) {
                     break label31;
                  }
               } else {
                  Manager6 var74 = Managers.manager6;
                  int var75 = var74.method77();
                  var8 = var75;
                  Helper112 var76 = var6;
                  int var83 = var8;
                  var76.setValue83(var83);
                  BedAura var77 = this;
                  BedAura var84 = this;
                  Data15 var86 = var1;
                  Runnable var85 = () -> {
                     if (this.config8.getValue()) {
                        float[] var8x = Helper110.method1962(var86.g().getPos());
                        Manager8 var17 = Managers.manager8;
                        float var24x = var8x[0];
                        float var26x = var8x[1];
                        Helper40 var3 = new Helper40(500, var24x, var26x);
                        var17.setValue681(var3);
                     }

                     Managers.singleplayerManager.setValue614(var1xx -> {
                        Hand var3x = Hand.MAIN_HAND;
                        BlockHitResult var6x = var86.g();
                        return new PlayerInteractBlockC2SPacket(var3x, var6x, var1xx);
                     });
                     SingleplayerManager var19 = Managers.singleplayerManager;
                     Hand var23x = Hand.MAIN_HAND;
                     HandSwingC2SPacket var22x = new HandSwingC2SPacket(var23x);
                     var19.setValue612(var22x);
                  };
                  var77.setValue154(var85);
                  BedAura var78 = this;
                  Config var79 = var78.z;
                  Object var80 = var79.getValue();
                  Boolean var81 = (Boolean)var80;
                  boolean var82 = var81;
                  if (!var82) {
                     break label31;
                  }
               }

               if (this.config13.getValue()) {
                  this.setValue1170(() -> {
                     BlockPos var23x = var1.j();
                     Direction var9x = this.method932(var23x);
                     Vec3d var33 = Vec3d.ofCenter(var1.j());
                     Direction var5 = var9x;
                     BlockPos var36 = var1.j();
                     BlockHitResult var12 = new BlockHitResult(var33, var5, var36, false);
                     BlockHitResult var10 = var12;
                     if (this.config8.getValue()) {
                        Manager8 var18 = Managers.manager8;
                        float var40 = Helper110.method1962(var10.getPos())[0];
                        float var45x = Helper110.method1962(var10.getPos())[1];
                        Helper40 var24x = new Helper40(500, var40, var45x);
                        var18.setValue681(var24x);
                     }

                     Managers.singleplayerManager.setValue614(var1xx -> {
                        Hand var3 = Hand.MAIN_HAND;
                        return new PlayerInteractBlockC2SPacket(var3, var10, var1xx);
                     });
                     SingleplayerManager var20x = Managers.singleplayerManager;
                     Hand var35x = Hand.MAIN_HAND;
                     HandSwingC2SPacket var27x = new HandSwingC2SPacket(var35x);
                     var20x.setValue612(var27x);
                     BlockPos var29 = var1.j();
                     this.setValue974(var29);
                     BlockPos var31 = var1.k();
                     this.setValue974(var31);
                  });
               }
            }

            Helper112 var35 = var6;
            int var51 = var8;
            var35.setValue199(var51);
            long var52 = System.currentTimeMillis();
            this.g = var52;
            if (this.m.getValue()) {
               BlockPos var70 = var1.k();
               Box var54 = new Box(var70);
               BlockPos var73 = var1.j();
               Box var63 = new Box(var73);
               Box var56 = var54.union(var63).expand(0.002);
               this.o = var56;
               long var59 = System.currentTimeMillis() + 1000L;
               this.n = var59;
            }
         }
      }
   }

   private void setValue943(BlockPos var1) {
      if (var1 != null) {
         Direction var8 = this.method932(var1);
         Vec3d var48 = Vec3d.ofCenter(var1);
         Direction var5 = var8;
         BlockHitResult var16 = new BlockHitResult(var48, var5, var1, false);
         BlockHitResult var49 = var16;
         this.setValue1170(() -> {
            if (this.config8.getValue()) {
               Manager8 var12x = Managers.manager8;
               float var21 = Helper110.method1962(var49.getPos())[0];
               float var25 = Helper110.method1962(var49.getPos())[1];
               Helper40 var3 = new Helper40(500, var21, var25);
               var12x.setValue681(var3);
            }

            Managers.singleplayerManager.setValue614(var1xx -> {
               Hand var3x = Hand.MAIN_HAND;
               return new PlayerInteractBlockC2SPacket(var3x, var49, var1xx);
            });
            SingleplayerManager var14 = Managers.singleplayerManager;
            Hand var18 = Hand.MAIN_HAND;
            HandSwingC2SPacket var17 = new HandSwingC2SPacket(var18);
            var14.setValue612(var17);
         });

         for (Direction var40 : Type.HORIZONTAL) {
            BlockPos var12 = var1.offset(var40);
            ClientWorld var28 = MINECRAFTCLIENT.world;
            BlockPos var41 = var12;
            BlockState var13 = var28.getBlockState(var41);
            if (var13.getBlock() instanceof BedBlock) {
               BlockState var33 = var13;
               EnumProperty var42 = BedBlock.PART;
               Comparable var34 = var33.get(var42);
               BedPart var43 = BedPart.FOOT;
               if (var34 == var43) {
                  BlockPos var44 = var12;
                  this.setValue974(var44);
                  BedAura var36 = this;
                  BlockPos var45 = var1;
                  var36.setValue974(var45);
                  BedAura var37 = this;
                  long var46 = System.currentTimeMillis();
                  var37.f = var46;
                  return;
               }
            }
         }

         BedAura var50 = this;
         BlockPos var52 = var1;
         var50.setValue974(var52);
         BedAura var51 = this;
         long var53 = System.currentTimeMillis();
         var51.f = var53;
      }
   }

   private BlockPos method1167(PlayerEntity var1) {
      Vec3d var5 = MINECRAFTCLIENT.player.getEyePos();
      float var6 = this.config15.getValue();
      float var29;
      if (this.t.getValue()) {
         var29 = this.s.getValue();
      } else {
         var29 = 0.0F;
      }

      float var7 = var29;
      float var89;
      if (this.t.getValue()) {
         var89 = this.r.getValue();
      } else {
         var89 = 3.4028235E38F;
      }

      float var8 = var89;
      float var9 = 0.0F;
      BlockPos var10 = null;

      for (BlockEntity var12 : Helper134.getList522()) {
         BlockState var13 = var12.getCachedState();
         if (var13.getBlock() instanceof BedBlock) {
            BlockState var54 = var13;
            EnumProperty var3 = BedBlock.PART;
            Comparable var55 = var54.get(var3);
            BedPart var94 = BedPart.HEAD;
            if (var55 == var94) {
               Vec3d var14 = Vec3d.ofCenter(var12.getPos());
               Vec3d var59 = var14;
               Vec3d var95 = var5;
               double var60 = var59.distanceTo(var95);
               double var105 = var6;
               if (!(var60 > var105)) {
                  float var15;
                  label51: {
                     Vec3d var96 = var14;
                     var15 = this.method1171(var96, var1);
                     Vec3d var97 = var14;
                     ClientPlayerEntity var109 = MINECRAFTCLIENT.player;
                     float var16 = this.method1171(var97, var109);
                     if (this.t.getValue()) {
                        if (this.q.getValue()) {
                           float var77 = var16;
                           float var100 = MINECRAFTCLIENT.player.getHealth();
                           float var112 = MINECRAFTCLIENT.player.getAbsorptionAmount();
                           float var101 = var100 + var112;
                           if (var77 >= var101) {
                              continue;
                           }

                           float var79 = var16;
                           float var102 = var8;
                           float var120;
                           int var80 = (var120 = var79 - var102) == 0.0F ? 0 : (var120 < 0.0F ? -1 : 1);
                           if (var80 > 0) {
                              continue;
                           }
                        } else {
                           float var113 = var16;
                           float var119 = var8;
                           float var121;
                           int var114 = (var121 = var113 - var119) == 0.0F ? 0 : (var121 < 0.0F ? -1 : 1);
                           if (var114 > 0) {
                              continue;
                           }
                        }

                        float var81 = var15;
                        float var103 = var7;
                        if (var81 < var103) {
                           continue;
                        }

                        BlockPos var83 = var10;
                        if (var83 == null) {
                           break label51;
                        }
                     } else {
                        BlockPos var115 = var10;
                        if (var115 == null) {
                           break label51;
                        }
                     }

                     float var84 = var15;
                     float var104 = var9;
                     if (var84 > var104) {
                        BlockEntity var86 = var12;
                        BlockPos var87 = var86.getPos();
                        var10 = var87;
                        float var88 = var15;
                        var9 = var88;
                     }
                     continue;
                  }

                  BlockEntity var116 = var12;
                  BlockPos var117 = var116.getPos();
                  var10 = var117;
                  float var118 = var15;
                  var9 = var118;
               }
            }
         }
      }

      return var10;
   }

   private Data15 method1168(PlayerEntity var1) {
      Vec3d var7 = var1.getPos();
      Data15 var8 = null;

      for (float var9 = -2.0F; var9 <= 2.0F; var9++) {
         for (float var10 = 0.0F; var10 < 3.0F; var10++) {
            for (float var11 = -2.0F; var11 <= 2.0F; var11++) {
               double var27 = var7.x;
               double var54 = var9;
               double var29 = var27 + var54;
               double var57 = var7.y;
               double var62 = var10;
               double var59 = var57 + var62;
               double var65 = var7.z;
               double var69 = var11;
               double var67 = var65 + var69;
               BlockPos var61 = BlockPos.ofFloored(var29, var59, var67);
               Data15 var13 = this.method1169(var1, var61);
               if (var13 != null) {
                  if (var8 != null) {
                     float var37 = var13.i();
                     float var50 = var8.i();
                     if (var37 > var50) {
                        Data15 var39 = var13;
                        var8 = var39;
                     }
                  } else {
                     Data15 var71 = var13;
                     var8 = var71;
                  }
               }
            }
         }
      }

      return var8;
   }

   private Data15 method1169(PlayerEntity var1, BlockPos var2) {
      BlockPos var11;
      Direction var12;
      Vec3d var13;
      Iterator var14;
      label93: {
         BlockState var10 = MINECRAFTCLIENT.world.getBlockState(var2);
         if (!var10.isAir()) {
            if (var10.isReplaceable()) {
               Object var186 = null;
               var11 = (BlockPos)var186;
               Object var187 = null;
               var12 = (Direction)var187;
               Object var188 = null;
               var13 = (Vec3d)var188;
               Type var189 = Type.HORIZONTAL;
               Iterator var190 = var189.iterator();
               var14 = var190;
               break label93;
            }

            if (!(var10.getBlock() instanceof BedBlock)) {
               return null;
            }

            BlockState var31 = var10;
            EnumProperty var126 = BedBlock.PART;
            Comparable var32 = var31.get(var126);
            BedPart var127 = BedPart.HEAD;
            if (var32 != var127) {
               return null;
            }
         }

         Object var34 = null;
         var11 = (BlockPos)var34;
         Object var35 = null;
         var12 = (Direction)var35;
         Object var36 = null;
         var13 = (Vec3d)var36;
         Type var37 = Type.HORIZONTAL;
         Iterator var38 = var37.iterator();
         var14 = var38;
      }

      while (true) {
         if (var14.hasNext()) {
            Direction var128 = (Direction)var14.next();
            BlockPos var16 = var2.offset(var128);
            ClientWorld var47 = MINECRAFTCLIENT.world;
            BlockPos var129 = var16;
            BlockState var17 = var47.getBlockState(var129);
            boolean var125;
            if (!var17.isAir()) {
               if (var17.isReplaceable()) {
                  var125 = true;
               } else {
                  var125 = false;
               }
            } else {
               var125 = true;
            }

            boolean var18 = var125;
            boolean var58;
            if (var17.getBlock() instanceof BedBlock) {
               BlockState var56 = var17;
               EnumProperty var130 = BedBlock.PART;
               Comparable var57 = var56.get(var130);
               BedPart var131 = BedPart.FOOT;
               if (var57 == var131) {
                  var58 = true;
               } else {
                  var58 = false;
               }
            } else {
               var58 = false;
            }

            boolean var19 = var58;
            Direction var20;
            if (!var18) {
               if (!var19) {
                  continue;
               }

               BedAura var61 = this;
               BlockPos var132 = var16;
               Direction var62 = var61.method931(var132);
               var20 = var62;
               Direction var63 = var20;
               if (var63 == null) {
                  continue;
               }
            } else {
               BedAura var191 = this;
               BlockPos var200 = var16;
               Direction var192 = var191.method931(var200);
               var20 = var192;
               Direction var193 = var20;
               if (var193 == null) {
                  continue;
               }
            }

            var12 = var20;
            var11 = var16;
            BlockPos var133 = var16;
            Direction var5 = var20;
            var13 = this.method1022(var133, var5);
            BlockPos var68 = var11;
            if (var68 == null) {
               break;
            }
         } else {
            BlockPos var194 = var11;
            if (var194 == null) {
               break;
            }
         }

         if (var13 == null) {
            return null;
         }

         Vec3d var73 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var135 = Vec3d.ofCenter(var11);
         double var74 = var73.distanceTo(var135);
         double var158 = this.config7.getValue().floatValue();
         if (var74 > var158) {
            return null;
         }

         int var123;
         if (this.x.getValue()) {
            var123 = this.w.getValue();
         } else {
            var123 = 0;
         }

         byte var178 = (byte)var123;
         Vec3d var179 = Vec3d.ofCenter(var2);
         Vec3d var136 = var179;
         byte var7 = var178;
         float var180 = (float)ErrorInHashHelper3.method2155(var1, var136, false, 5.0F, var7, false);
         ClientPlayerEntity var94 = MINECRAFTCLIENT.player;
         Vec3d var137 = var179;
         float var181 = (float)ErrorInHashHelper3.method2155(var94, var137, false, 5.0F, 0, false);
         if (this.t.getValue()) {
            float var103 = var180;
            float var142 = this.s.getValue();
            if (var103 < var142) {
               return null;
            }

            float var105 = var181;
            float var147 = this.r.getValue();
            if (var105 > var147) {
               return null;
            }

            if (this.q.getValue()) {
               float var113 = var181;
               float var150 = MINECRAFTCLIENT.player.getHealth();
               float var164 = MINECRAFTCLIENT.player.getAbsorptionAmount();
               float var151 = var150 + var164;
               if (var113 >= var151) {
                  return null;
               }
            }

            BlockPos var195 = var11;
            Direction var201 = var12;
            BlockPos var196 = var195.offset(var201);
            BlockPos var211 = var196;
            Direction var197 = var12;
            Direction var198 = var197.getOpposite();
            Direction var212 = var198;
            Vec3d var202 = var13;
            Direction var204 = var212;
            BlockPos var207 = var211;
            boolean var209 = false;
            BlockHitResult var199 = new BlockHitResult(var202, var204, var207, var209);
            BlockHitResult var185 = var199;
            BlockPos var203 = var11;
            BlockPos var205 = var2;
            BlockPos var206 = var205.toImmutable();
            float var208 = var180;
            float var210 = var181;
            BlockHitResult var184 = var185;
            return new Data15(var203, var206, var208, var210, var184);
         }

         BlockPos var116 = var11;
         Direction var152 = var12;
         BlockPos var117 = var116.offset(var152);
         BlockPos var182 = var117;
         Direction var118 = var12;
         Direction var119 = var118.getOpposite();
         Direction var183 = var119;
         Vec3d var165 = var13;
         Direction var168 = var183;
         BlockPos var172 = var182;
         boolean var175 = false;
         BlockHitResult var120 = new BlockHitResult(var165, var168, var172, var175);
         BlockHitResult var21 = var120;
         BlockPos var166 = var11;
         BlockPos var169 = var2;
         BlockPos var170 = var169.toImmutable();
         float var173 = var180;
         float var176 = var181;
         BlockHitResult var9 = var21;
         return new Data15(var166, var170, var173, var176, var9);
      }

      return null;
   }

   private Direction method931(BlockPos var1) {
      Direction[] var5 = Direction.values();
      int var6 = var5.length;
      int var7 = 0;

      Direction var8;
      while (true) {
         int var18 = var7;
         int var3 = var6;
         if (var18 >= var3) {
            return null;
         }

         Direction[] var19 = var5;
         int var73 = var7;
         var8 = var19[var73];
         Direction var74 = var8;
         BlockPos var9 = var1.offset(var74);
         int var24 = var9.getY();
         int var77 = MINECRAFTCLIENT.world.getTopY();
         if (var24 < var77) {
            ClientWorld var26 = MINECRAFTCLIENT.world;
            BlockPos var78 = var9;
            BlockState var10 = var26.getBlockState(var78);
            boolean var71;
            if (!var10.isAir()) {
               if (!var10.isReplaceable()) {
                  var71 = true;
               } else {
                  var71 = false;
               }
            } else {
               var71 = false;
            }

            label60: {
               label59: {
                  label69: {
                     boolean var11 = var71;
                     boolean var12 = this.config10.getValue();
                     boolean var13 = this.config9.getValue();
                     if (!var11) {
                        if (!var12 && (!var13 || !var10.getFluidState().isEmpty())) {
                           break label60;
                        }

                        BedAura var48 = this;
                        Config var49 = var48.config11;
                        Object var50 = var49.getValue();
                        Boolean var51 = (Boolean)var50;
                        boolean var52 = var51;
                        if (!var52) {
                           break label69;
                        }
                     } else {
                        BedAura var90 = this;
                        Config var91 = var90.config11;
                        Object var92 = var91.getValue();
                        Boolean var93 = (Boolean)var92;
                        boolean var94 = var93;
                        if (!var94) {
                           break label69;
                        }
                     }

                     Direction var14 = var8.getOpposite();
                     Direction var56 = Helper144.method2107(var1);
                     Direction var79 = var14;
                     if (var56 != var79) {
                        break label60;
                     }

                     BedAura var57 = this;
                     Config var58 = var57.config8;
                     Object var59 = var58.getValue();
                     Boolean var60 = (Boolean)var59;
                     boolean var61 = var60;
                     if (!var61) {
                        break;
                     }
                     break label59;
                  }

                  BedAura var95 = this;
                  Config var96 = var95.config8;
                  Object var97 = var96.getValue();
                  Boolean var98 = (Boolean)var97;
                  boolean var99 = var98;
                  if (!var99) {
                     break;
                  }
               }

               Direction var4 = var8;
               Vec3d var89 = this.method1022(var1, var4);
               Vec3d var66 = MINECRAFTCLIENT.player.getEyePos();
               Vec3d var81 = var89;
               double var67 = var66.distanceTo(var81);
               double var87 = this.config7.getValue().floatValue();
               if (!(var67 > var87)) {
                  return var8;
               }
            }

            var7++;
         } else {
            var7++;
         }
      }

      return var8;
   }

   private Vec3d method1022(BlockPos var1, Direction var2) {
      Vec3d var11 = Vec3d.ofCenter(var1);
      double var16 = var2.getOffsetX() * 0.5;
      double var22 = var2.getOffsetY() * 0.5;
      double var28 = var2.getOffsetZ() * 0.5;
      return var11.add(var16, var22, var28);
   }

    private void setValue154(Runnable runnable) {
        boolean bl = BedAura.MINECRAFTCLIENT.player.isSneaking();
        if (!bl) {
            SingleplayerManager singleplayerManager = Managers.singleplayerManager;
            ClientPlayerEntity clientPlayerEntity = BedAura.MINECRAFTCLIENT.player;
            ClientCommandC2SPacket.Mode mode = ClientCommandC2SPacket.Mode.PRESS_SHIFT_KEY;
            ClientCommandC2SPacket clientCommandC2SPacket = new ClientCommandC2SPacket(clientPlayerEntity, mode);
            singleplayerManager.setValue612(clientCommandC2SPacket);
        }
        try {
            runnable.run();
            if (!bl) {
                SingleplayerManager singleplayerManager = Managers.singleplayerManager;
                ClientPlayerEntity clientPlayerEntity = BedAura.MINECRAFTCLIENT.player;
                ClientCommandC2SPacket.Mode mode = ClientCommandC2SPacket.Mode.RELEASE_SHIFT_KEY;
                ClientCommandC2SPacket clientCommandC2SPacket = new ClientCommandC2SPacket(clientPlayerEntity, mode);
                singleplayerManager.setValue612(clientCommandC2SPacket);
                return;
            }
            return;
        }
        catch (Throwable throwable) {
            if (!bl) {
                SingleplayerManager singleplayerManager = Managers.singleplayerManager;
                ClientPlayerEntity clientPlayerEntity = BedAura.MINECRAFTCLIENT.player;
                ClientCommandC2SPacket.Mode mode = ClientCommandC2SPacket.Mode.RELEASE_SHIFT_KEY;
                ClientCommandC2SPacket clientCommandC2SPacket = new ClientCommandC2SPacket(clientPlayerEntity, mode);
                singleplayerManager.setValue612(clientCommandC2SPacket);
            }
            throw throwable;
        }
    }

   private void setValue1170(Runnable var1) {
      boolean var6 = MINECRAFTCLIENT.player.isSneaking();
      if (var6) {
         SingleplayerManager var11 = Managers.singleplayerManager;
         ClientPlayerEntity var21 = MINECRAFTCLIENT.player;
         Mode var5 = Mode.RELEASE_SHIFT_KEY;
         ClientCommandC2SPacket var3 = new ClientCommandC2SPacket(var21, var5);
         var11.setValue612(var3);
      }

      try {
         var1.run();
      } catch (Throwable var28) {
         if (var6) {
            SingleplayerManager var15 = Managers.singleplayerManager;
            ClientPlayerEntity var23 = MINECRAFTCLIENT.player;
            Mode var26 = Mode.PRESS_SHIFT_KEY;
            ClientCommandC2SPacket var19 = new ClientCommandC2SPacket(var23, var26);
            var15.setValue612(var19);
         }

         throw var28;
      }

      if (var6) {
         SingleplayerManager var18 = Managers.singleplayerManager;
         ClientPlayerEntity var25 = MINECRAFTCLIENT.player;
         Mode var27 = Mode.PRESS_SHIFT_KEY;
         ClientCommandC2SPacket var20 = new ClientCommandC2SPacket(var25, var27);
         var18.setValue612(var20);
      }
   }

   private void setValue974(BlockPos var1) {
      if (MINECRAFTCLIENT.world != null) {
         if (var1 != null) {
            boolean var9 = MINECRAFTCLIENT.world.removeBlock(var1, false);
         }
      }
   }

   private float method1171(Vec3d var1, LivingEntity var2) {
      int var22;
      if (this.x.getValue()) {
         var22 = this.w.getValue();
      } else {
         var22 = 0;
      }

      byte var7 = (byte)var22;
      return (float)ErrorInHashHelper3.method2155(var2, var1, false, 5.0F, var7, false);
   }

   private Direction method932(BlockPos var1) {
      Direction[] var4 = Direction.values();
      int var5 = var4.length;
      int var6 = 0;

      while (true) {
         int var13 = var6;
         int var3 = var5;
         if (var13 >= var3) {
            return Direction.UP;
         }

         Direction[] var15 = var4;
         int var27 = var6;
         Direction var7 = var15[var27];
         Direction var28 = var7;
         BlockPos var8 = var1.offset(var28);
         ClientWorld var20 = MINECRAFTCLIENT.world;
         BlockPos var29 = var8;
         BlockState var9 = var20.getBlockState(var29);
         if (!var9.isAir()) {
            if (!var9.isReplaceable()) {
               return var7;
            }

            var6++;
         } else {
            var6++;
         }
      }
   }

   private PlayerEntity getPlayerEntity580() {
      PlayerEntity var5 = null;
      double var6 = 1.7976931348623157E308;

      for (PlayerEntity var9 : MINECRAFTCLIENT.world.getPlayers()) {
         PlayerEntity var24 = var9;
         ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
         if (var24 != var37) {
            MsgManager var25 = Managers.msgManager;
            String var40 = var9.getName().getString();
            if (!var25.method56(var40)) {
               ClientPlayerEntity var28 = MINECRAFTCLIENT.player;
               PlayerEntity var41 = var9;
               double var10 = var28.squaredDistanceTo(var41);
               double var31 = var10;
               double var3 = var6;
               if (var31 < var3) {
                  var6 = var10;
                  var5 = var9;
               }
            }
         }
      }

      return var5;
   }

   private void execute60() {
      int var5 = this.u.getValue() - 1;
      PlayerInventory var14 = MINECRAFTCLIENT.player.getInventory();
      int var28 = var5;
      if (!(var14.getStack(var28).getItem() instanceof BedItem)) {
         for (int var6 = 9; var6 < 36; var6++) {
            PlayerInventory var22 = MINECRAFTCLIENT.player.getInventory();
            int var30 = var6;
            if (var22.getStack(var30).getItem() instanceof BedItem) {
               Manager6 var26 = Managers.manager6;
               int var31 = var6;
               int var3 = var5;
               SlotActionType var4 = SlotActionType.SWAP;
               int var27 = var26.method630(var31, var3, var4);
               return;
            }
         }
      }
   }

   private boolean method1172(long var1, int var3) {
      long var8 = var3 * 50L;
      if (this.y.getValue()) {
         Manager4 var20 = Managers.manager4;
         CURRENTAVERAGEEnum var5 = CURRENTAVERAGEEnum.CURRENT;
         float var10 = var20.method741(var5);
         if (var10 > 0.0F) {
            float var26 = (float)var8;
            float var39 = var10;
            float var38 = 20.0F / var39;
            var8 = (long)(var26 * var38);
         }
      }

      long var32 = System.currentTimeMillis() - var1;
      long var42 = var8;
      boolean var35;
      if (var32 >= var42) {
         var35 = true;
      } else {
         var35 = false;
      }

      return var35;
   }

   private boolean isFlag764() {
      RegistryKey var4 = MINECRAFTCLIENT.world.getRegistryKey();
      RegistryKey var2 = World.NETHER;
      boolean var8;
      if (var4 != var2) {
         RegistryKey var7 = MINECRAFTCLIENT.world.getRegistryKey();
         RegistryKey var9 = World.END;
         if (var7 == var9) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = true;
      }

      return var8;
   }
}
