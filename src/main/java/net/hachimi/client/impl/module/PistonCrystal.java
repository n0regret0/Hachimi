package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.Predicate;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum3;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.model.Data16;
import net.hachimi.client.api.model.Data17;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.ClientWorldAddEntityEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ErrorInHashHelper;
import net.hachimi.client.util.ErrorInHashHelper3;
import net.hachimi.client.util.Helper100;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper126;
import net.hachimi.client.util.Helper137;
import net.hachimi.client.util.Helper144;
import net.hachimi.client.util.Helper149;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FacingBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class PistonCrystal extends BlockPlacer {
   public final Config<Boolean> config2;
   public final Config<Float> config6;
   public final Config<Float> config7;
   public final Config<Integer> config8;
   public final Config<Integer> config9;
   public final Config<Boolean> config10;
   public final Config<Float> config11;
   public final Config<LowestDistanceHighestDistanceEnum3> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   public final Config<Boolean> config15;
   public final Config<Boolean> config16;
   public final Config<Double> z;
   public final Config<Double> y;
   public final Config<ScreenHotbarEnum> x;
   public final Config<Boolean> w;
   public final Config<Boolean> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Integer> s;
   public final Config<Boolean> r;
   public final Config<Boolean> q;
   private static final Box p;
   private static final Map<Entity, BlockPos> o;
   private static PistonCrystal n;
   private final List<Entity> m;
   private final Helper100 l;
   private final ExecutorService k;
   private final Vec3i[] j;
   private final int[] i;
   private final int[] h;
   private final List<Data17> g;
   public Entity f;
   private Helper112 e;
   private Runnable d;

   public PistonCrystal() {
      super("PistonCrystal", "Using a piston to push the crystal to damage player", COMBATMISCEnum.COMBAT);
      Boolean var250 = true;
      BooleanConfig var97 = new BooleanConfig("Asynchronous", "Performs calculations on separate threads", var250);
      Config var42 = this.register(var97);
      this.config2 = var42;
      Float var254 = 0.0F;
      Float var337 = 7.0F;
      Float var376 = 36.0F;
      NumberConfig var98 = new NumberConfig<>("MinDamage", "Minimum damage required to consider attacking or placing an end crystal", var254, var337, var376);
      Config var44 = this.register(var98);
      this.config6 = var44;
      Float var258 = 4.0F;
      Float var340 = 12.0F;
      Float var378 = 20.0F;
      NumberConfig var99 = new NumberConfig<>("MaxLocalDamage", "The maximum player damage", var258, var340, var378);
      Config var46 = this.register(var99);
      this.config7 = var46;
      Integer var262 = 0;
      Integer var343 = 2;
      Integer var380 = 20;
      NumberConfig var100 = new NumberConfig<>("Delay", "Delay between place", var262, var343, var380);
      Config var48 = this.register(var100);
      this.config8 = var48;
      Integer var266 = 0;
      Integer var346 = 2;
      Integer var382 = 20;
      NumberConfig var101 = new NumberConfig<>("AttackWait", "Delay attack", var266, var346, var382);
      Config var50 = this.register(var101);
      this.config9 = var50;
      Boolean var270 = false;
      BooleanConfig var102 = new BooleanConfig("1.12", "Use 1.12 placement", var270);
      Config var52 = this.register(var102);
      this.config10 = var52;
      Float var274 = 0.0F;
      Float var350 = 6.0F;
      Float var384 = 12.0F;
      NumberConfig var103 = new NumberConfig<>("TargetRange", "Range of target", var274, var350, var384);
      Config var54 = this.register(var103);
      this.config11 = var54;
      LowestDistanceHighestDistanceEnum3 var277 = LowestDistanceHighestDistanceEnum3.ClosestAngle;
      LowestDistanceHighestDistanceEnum3[] var352 = LowestDistanceHighestDistanceEnum3.values();
      EnumConfig var104 = new EnumConfig<>("Sort", "How to filter targets within range", var277, var352);
      Config var56 = this.register(var104);
      this.config12 = var56;
      Boolean var281 = true;
      BooleanConfig var105 = new BooleanConfig("InAirTarget", "Regard people in the air as targets", var281);
      Config var58 = this.register(var105);
      this.config13 = var58;
      Boolean var285 = true;
      BooleanConfig var106 = new BooleanConfig("Rotate", "Rotate before placing and breaking", var285);
      Config var60 = this.register(var106);
      this.config14 = var60;
      Boolean var289 = false;
      BooleanConfig var107 = new BooleanConfig("GrimDesync", "Grim hitbox check is fucking bad", var289);
      Config var62 = this.register(var107);
      this.config15 = var62;
      Boolean var293 = false;
      BooleanConfig var108 = new BooleanConfig("BreakCrystal", "Break crystal before place", var293);
      Config var64 = this.register(var108);
      this.config16 = var64;
      Double var298 = 0.0;
      Double var360 = 4.5;
      Double var387 = 8.0;
      NumberConfig var109 = new NumberConfig<>("PlaceRange", "Interact block reach", var298, var360, var387);
      Config var66 = this.register(var109);
      this.z = var66;
      Double var303 = 0.0;
      Double var364 = 3.0;
      Double var390 = 8.0;
      NumberConfig var110 = new NumberConfig<>("BreakRange", "Break crystal reach", var303, var364, var390);
      Config var68 = this.register(var110);
      this.y = var68;
      ScreenHotbarEnum var306 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var366 = ScreenHotbarEnum.values();
      EnumConfig var111 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var306, var366);
      Config var70 = this.register(var111);
      this.x = var70;
      Boolean var310 = false;
      BooleanConfig var112 = new BooleanConfig("AirPlace", "Replace block exploit allow you place block at air", var310);
      Config var72 = this.register(var112);
      this.w = var72;
      Boolean var314 = true;
      BooleanConfig var113 = new BooleanConfig("Safety", "Accounts for total player safety when attacking and placing crystals", var314);
      Config var74 = this.register(var113);
      this.v = var74;
      Boolean var318 = false;
      BooleanConfig var114 = new BooleanConfig("BlockDestruction", "Accounts for explosion block destruction when calculating damages", var318);
      Config var76 = this.register(var114);
      this.u = var76;
      Boolean var322 = false;
      BooleanConfig var115 = new BooleanConfig("SelfExtrapolate", "Accounts for motion when calculating self damage", var322);
      Config var78 = this.register(var115);
      this.t = var78;
      Integer var326 = 0;
      Integer var373 = 0;
      Integer var392 = 10;
      NumberConfig var116 = new NumberConfig<>(
         "ExtrapolationTicks", "Accounts for motion when calculating enemy positions, not fully accurate.", var326, var373, var392
      );
      Config var80 = this.register(var116);
      this.s = var80;
      Boolean var330 = false;
      BooleanConfig var117 = new BooleanConfig("AssumeBestArmor", "Assumes Prot 0 armor is max armor", var330);
      Config var82 = this.register(var117);
      this.r = var82;
      Boolean var334 = false;
      BooleanConfig var118 = new BooleanConfig("IgnoreNakeds", "Ignore players with no items", var334);
      Config var84 = this.register(var118);
      this.q = var84;
      ArrayList var85 = new ArrayList();
      this.m = var85;
      Helper100 var86 = new Helper100();
      this.l = var86;
      ExecutorService var87 = Executors.newSingleThreadExecutor();
      this.k = var87;
      Vec3i[] var89 = new Vec3i[2];
      Vec3i var174 = method1206(0);
      var89[0] = var174;
      Vec3i var176 = method1206(1);
      var89[1] = var176;
      this.j = var89;
      int[] var91 = new int[]{0, -1, 1};
      this.i = var91;
      int[] var93 = new int[]{1, 2, 3};
      this.h = var93;
      CopyOnWriteArrayList var94 = new CopyOnWriteArrayList();
      this.g = var94;
      n = this;
   }

   public static PistonCrystal getPistonCrystalModule1199() {
      return n;
   }

   public Entity getEntity350() {
      return this.f;
   }

   public Entity getEntity384() {
      return this.f;
   }

   @Override
   public void onDisable() {
      o.clear();
      Object var2 = null;
      this.f = (Entity)var2;
      this.m.clear();
   }

   @Override
   public String getModuleData() {
      String var6;
      if (this.f != null) {
         var6 = this.f.getName().getString();
      } else {
         var6 = super.getModuleData();
      }

      return var6;
   }

   @EventListener
   public void onClientWorldAddEntityEvent(ClientWorldAddEntityEvent var1) {
      if (var1.getEntity350() instanceof EndCrystalEntity && this.config15.getValue()) {
         BlockPos var5 = var1.getEntity350().getBlockPos();
         Entity var6 = var1.getEntity350();
         Map var19 = o;
         Entity var3 = var6;
         BlockPos var4 = var5;
         Object var20 = var19.put(var3, var4);
      }
   }

   public boolean method1200(Entity var1, double var2, boolean var4) {
      Box var9 = var1.getBoundingBox();
      if (o.containsKey(var1)) {
         Vec3d var10 = o.get(var1).toBottomCenterPos();
         Box var21 = p;
         Vec3d var66 = var10;
         var9 = var21.offset(var66);
      }

      Vec3d var81 = Helper137.method1020(var9);
      Vec3d var27 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var67 = var81;
      if (var27.distanceTo(var67) > var2) {
         return false;
      }

      if (Helper126.isFlag84()) {
         Helper100 var34 = this.l;
         Number var71 = this.config9.getValue();
         if (var34.method1912(var71)) {
            if (var4) {
               float[] var11 = Helper110.method1962(var81);
               float var40 = var11[0];
               float var74 = var11[1];
               Helper110.method755(var40, var74);
            }

            if (!Helper144.flag5) {
               ClientPlayerEntity var82 = MINECRAFTCLIENT.player;
               ClientPlayerInteractionManager var45 = MINECRAFTCLIENT.interactionManager;
               ClientPlayerEntity var75 = var82;
               var45.attackEntity(var75, var1);
            } else {
               ClientPlayNetworkHandler var83 = MINECRAFTCLIENT.player.networkHandler;
               boolean var77 = MINECRAFTCLIENT.player.isSneaking();
               PlayerInteractEntityC2SPacket var13 = PlayerInteractEntityC2SPacket.attack(var1, var77);
               ClientPlayNetworkHandler var61 = var83;
               PlayerInteractEntityC2SPacket var78 = var13;
               var61.sendPacket(var78);
               MINECRAFTCLIENT.player.resetLastAttackedTicks();
            }

            Sprint.flag = true;
            NormalPacketEnum6 var47 = Helper144.normalPacketEnum6;
            Hand var76 = Hand.MAIN_HAND;
            var47.swing(var76);
            if (var4) {
               Helper110.execute52();
            }

            MINECRAFTCLIENT.player.resetLastAttackedTicks();
            Helper126.execute51();
            Helper144.flag = true;
            return true;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label57: {
               if (!this.config1.getValue()) {
                  if (this.isFlag415()) {
                     Object var50 = null;
                     this.f = (Entity)var50;
                     return;
                  }

                  boolean var16 = Blink.isFlag87();
                  if (var16) {
                     break label57;
                  }
               } else {
                  boolean var54 = Blink.isFlag87();
                  if (var54) {
                     break label57;
                  }
               }

               if (!this.isFlag765()) {
                  Item var4 = Items.END_CRYSTAL;
                  ScreenHotbarEnum var53 = this.x.getValue();
                  Helper112 var42 = new Helper112(var4, var53);
                  Helper112 var43 = var42.getHelper1121968();
                  this.e = var43;
                  if (this.e.isFlag84()) {
                     if (!this.config2.getValue()) {
                        this.execute60();
                     }

                     if (!this.isFlag764() && this.d != null) {
                        Helper100 var36 = this.l;
                        Number var48 = this.config8.getValue();
                        if (var36.method1912(var48)) {
                           this.d.run();
                           Object var49 = null;
                           this.d = (Runnable)var49;
                        }

                        return;
                     }
                  } else {
                     Object var44 = null;
                     this.f = (Entity)var44;
                  }

                  return;
               }

               return;
            }

            Object var3 = null;
            this.f = (Entity)var3;
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && !MINECRAFTCLIENT.player.isSpectator()) {
         StageEvent.EventStage var11 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var11 == var3 && this.config2.getValue()) {
            Future var19 = this.k.submit(this::execute60);
         }
      }
   }

   public void execute60() {
      if (this.e != null) {
         if (!this.getBoolean814()) {
            Iterator var8 = this.g.iterator();
            if (var8.hasNext()) {
               Data17 var9 = (Data17)var8.next();
               Direction[] var10 = Helper137.ARRAY1;
               int var11 = 0;

               while (true) {
                  Direction[] var38 = var10;
                  int var2 = var11;
                  Direction var12 = var38[var2];
                  BlockPos var80 = var9.getBlockPos1207().down();
                  Direction var3 = var12;
                  BlockPos var81 = var80.offset(var3);
                  if (this.method603(var81)) {
                     Vec3i[] var13 = this.j;
                     int var14 = var13.length;
                     int var15 = 0;

                     while (true) {
                        int var47 = var15;
                        int var82 = var14;
                        if (var47 >= var82) {
                           var11++;
                           break;
                        }

                        Vec3i[] var48 = var13;
                        int var83 = var15;
                        Vec3i var16 = var48[var83];
                        int[] var17 = this.i;
                        int var18 = var17.length;
                        int var19 = 0;

                        while (true) {
                           int var55 = var19;
                           int var84 = var18;
                           if (var55 >= var84) {
                              var15++;
                              break;
                           }

                           int[] var56 = var17;
                           int var85 = var19;
                           int var20 = var56[var85];
                           int[] var21 = this.h;
                           int var22 = var21.length;
                           int var23 = 0;

                           while (true) {
                              int var63 = var23;
                              int var86 = var22;
                              if (var63 >= var86) {
                                 var19++;
                                 break;
                              }

                              int[] var64 = var21;
                              int var87 = var23;
                              int var24 = var64[var87];
                              if (var24 == 1) {
                                 if (var20 == 0) {
                                    var23++;
                                    continue;
                                 }

                                 PistonCrystal var68 = this;
                                 Data17 var89 = var9;
                                 Direction var91 = var12;
                                 Vec3i var4 = var16;
                                 int var5 = var20;
                                 int var6 = var24;
                                 PistonCrystal var7 = this;
                                 Helper112 var92 = var7.e;
                                 boolean var69 = var68.method1201(var89, var91, var4, var5, var6, var92);
                                 if (var69) {
                                    return;
                                 }
                              } else {
                                 PistonCrystal var97 = this;
                                 Data17 var99 = var9;
                                 Direction var100 = var12;
                                 Vec3i var93 = var16;
                                 int var94 = var20;
                                 int var95 = var24;
                                 PistonCrystal var96 = this;
                                 Helper112 var101 = var96.e;
                                 boolean var98 = var97.method1201(var99, var100, var93, var94, var95, var101);
                                 if (var98) {
                                    return;
                                 }
                              }

                              var23++;
                           }
                        }
                     }
                  } else {
                     var11++;
                  }

                  while (var11 >= 4) {
                     if (!var8.hasNext()) {
                        return;
                     }

                     var9 = (Data17)var8.next();
                     var10 = Helper137.ARRAY1;
                     var11 = 0;
                  }
               }
            }
         }
      }
   }

   private boolean isFlag764() {
      for (Data17 var6 : this.g) {
         BlockPos var96 = var6.getBlockPos1207();
         Box var2 = new Box(var96);

         for (Entity var9 : this.method1202(var2)) {
            if (!var9.isRemoved() && var9.intersectionChecked) {
               int var65;
               if (this.t.getValue()) {
                  var65 = this.s.getValue();
               } else {
                  var65 = 0;
               }

               byte var10 = (byte)var65;
               ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
               Vec3d var67 = var9.getPos();
               boolean var77 = this.u.getValue();
               byte var97 = var10;
               double var68 = ErrorInHashHelper3.method1011(var46, var67, var77, var97, false);
               if (!this.method1028(var68)) {
                  Entity var52 = this.f;
                  Vec3d var71 = var9.getPos();
                  boolean var82 = this.u.getValue();
                  int var102 = this.s.getValue();
                  boolean var107 = this.r.getValue();
                  double var55 = ErrorInHashHelper3.method1011(var52, var71, var82, var102, var107);
                  double var88 = this.config6.getValue().floatValue();
                  if (var55 >= var88) {
                     if (AutoCrystal.getAutoCrystalModule1001() != null) {
                        if (AutoCrystal.getAutoCrystalModule1001().isFlag84()) {
                           return true;
                        }

                        PistonCrystal var62 = this;
                        Entity var72 = var9;
                        PistonCrystal var90 = this;
                        Config var91 = var90.y;
                        Object var92 = var91.getValue();
                        Double var93 = (Double)var92;
                        double var94 = var93;
                        PistonCrystal var108 = this;
                        Config var109 = var108.config14;
                        Object var110 = var109.getValue();
                        Boolean var111 = (Boolean)var110;
                        boolean var112 = var111;
                        boolean var63 = var62.method1200(var72, var94, var112);
                        if (var63) {
                           return true;
                        }
                     } else {
                        PistonCrystal var113 = this;
                        Entity var115 = var9;
                        PistonCrystal var116 = this;
                        Config var117 = var116.y;
                        Object var118 = var117.getValue();
                        Double var119 = (Double)var118;
                        double var120 = var119;
                        PistonCrystal var121 = this;
                        Config var122 = var121.config14;
                        Object var123 = var122.getValue();
                        Boolean var124 = (Boolean)var123;
                        boolean var125 = var124;
                        boolean var114 = var113.method1200(var115, var120, var125);
                        if (var114) {
                           return true;
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private boolean isFlag765() {
      List var5 = this.m;
      Comparator var21 = this.config12.getValue();
      ErrorInHashHelper.method1861(var5, this::method576, var21, 1);
      if (this.m.isEmpty()) {
         Object var14 = null;
         this.f = (Entity)var14;
         return true;
      } else {
         Entity var18 = this.m.getFirst();
         this.f = var18;
         return false;
      }
   }

   private boolean method1201(Data17 var1, Direction var2, Vec3i var3, int var4, int var5, Helper112 var6) {
      BlockPos var13 = var1.getBlockPos1207().add(var3).offset(var2, var5);
      int var14 = var2.getOffsetX() * var4;
      int var15 = var2.getOffsetZ() * var4;
      BlockPos var32 = var13;
      int var54 = var15;
      int var10 = var14;
      BlockPos var63 = var32.add(var54, 0, var10);
      Direction var16 = var2.getOpposite();
      boolean var17 = this.config16.getValue();
      BlockPos var55 = var63;
      Direction var59 = var16;
      boolean var61 = var17;
      Data16 var18 = this.method1203(var55, var59, var61);
      if (var18 == null) {
         return false;
      }

      Data16 var60 = var18;
      this.d = () -> this.method1205(var60, var2, var6, var1);
      return true;
   }

   private boolean getBoolean814() {
      this.g.clear();
      Vec3d var69 = this.f.getPos();

      for (BlockPos var7 : this.method599(var69)) {
         Vec3d var8 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var71 = var7.toBottomCenterPos();
         Vec3d var9 = this.method1019(var71);
         Vec3d var29 = var8;
         Vec3d var72 = var9;
         double var30 = var29.distanceTo(var72);
         double var88 = this.y.getValue();
         if (var30 <= var88) {
            int var38;
            if (this.t.getValue()) {
               var38 = this.s.getValue();
            } else {
               var38 = 0;
            }

            int var10 = var38;
            ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
            Vec3d var74 = var7.toBottomCenterPos();
            boolean var94 = this.u.getValue();
            int var4 = var10;
            double var75 = ErrorInHashHelper3.method1011(var40, var74, var94, var4, false);
            if (!this.method1028(var75)) {
               Entity var46 = this.f;
               Vec3d var78 = var7.toBottomCenterPos();
               boolean var99 = this.u.getValue();
               int var111 = this.s.getValue();
               boolean var117 = this.r.getValue();
               double var13 = ErrorInHashHelper3.method1011(var46, var78, var99, var111, var117);
               double var49 = var13;
               double var105 = this.config6.getValue().floatValue();
               if (var49 >= var105) {
                  if (AutoCrystal.getAutoCrystalModule1001() != null && AutoCrystal.getAutoCrystalModule1001().isFlag84()) {
                     BlockPos var80 = var7.down();
                     if (this.method603(var80)) {
                        return true;
                     }
                  }

                  List var59 = this.g;
                  BlockPos var112 = var7;
                  double var118 = var13;
                  Data17 var81 = new Data17(var112, var118);
                  boolean var60 = var59.add(var81);
               }
            }
         }
      }

      List var66 = this.g;
      Comparator var84 = Comparator.comparingDouble(Data17::c).reversed();
      var66.sort(var84);
      return false;
   }

   private boolean method1017(Vec3d var1) {
      Vec3d var5 = this.method1019(var1);
      Vec3d var9 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var14 = var5;
      double var10 = var9.distanceTo(var14);
      double var18 = this.y.getValue();
      boolean var13;
      if (var10 <= var18) {
         var13 = true;
      } else {
         var13 = false;
      }

      return var13;
   }

   private boolean method438(BlockPos var1) {
      Vec3d var10 = var1.up().toBottomCenterPos();
      if (!this.method1017(var10)) {
         return false;
      }

      double var15 = this.z.getValue();
      boolean var8;
      if (Helper144.method2180(var1, var15) != null) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public boolean method603(BlockPos var1) {
      BlockState var4 = MINECRAFTCLIENT.world.getBlockState(var1);
      BlockState var7 = var4;
      Block var17 = Blocks.OBSIDIAN;
      if (!var7.isOf(var17)) {
         BlockState var9 = var4;
         Block var18 = Blocks.BEDROCK;
         if (!var9.isOf(var18)) {
            return false;
         }

         PistonCrystal var12 = this;
         BlockPos var19 = var1;
         boolean var13 = var12.method696(var19);
         if (!var13) {
            return false;
         }
      } else {
         PistonCrystal var20 = this;
         BlockPos var22 = var1;
         boolean var21 = var20.method696(var22);
         if (!var21) {
            return false;
         }
      }

      boolean var16;
      if (this.method438(var1)) {
         var16 = true;
      } else {
         var16 = false;
      }

      return var16;
   }

   public boolean method696(BlockPos var1) {
      label34: {
         label38: {
            BlockPos var5 = var1.up();
            ClientWorld var10 = MINECRAFTCLIENT.world;
            BlockPos var3 = var5;
            BlockState var6 = var10.getBlockState(var3);
            if (this.config10.getValue()) {
               BlockPos var7 = var5.up();
               ClientWorld var20 = MINECRAFTCLIENT.world;
               BlockPos var34 = var7;
               if (!var20.isAir(var34)) {
                  return false;
               }

               MinecraftClient var22 = MINECRAFTCLIENT;
               ClientWorld var23 = var22.world;
               BlockPos var35 = var5;
               boolean var24 = var23.isAir(var35);
               if (var24) {
                  break label38;
               }
            } else {
               MinecraftClient var41 = MINECRAFTCLIENT;
               ClientWorld var42 = var41.world;
               BlockPos var46 = var5;
               boolean var43 = var42.isAir(var46);
               if (var43) {
                  break label38;
               }
            }

            BlockState var25 = var6;
            Block var36 = Blocks.FIRE;
            if (!var25.isOf(var36)) {
               return false;
            }

            PistonCrystal var27 = this;
            BlockPos var37 = var1;
            BlockPos var38 = var37.up();
            boolean var28 = var27.method708(var38);
            if (!var28) {
               return false;
            }
            break label34;
         }

         PistonCrystal var44 = this;
         BlockPos var47 = var1;
         BlockPos var48 = var47.up();
         boolean var45 = var44.method708(var48);
         if (!var45) {
            return false;
         }
      }

      BlockPos var40 = var1.up(2);
      boolean var31;
      if (this.method708(var40)) {
         var31 = true;
      } else {
         var31 = false;
      }

      return var31;
   }

   private boolean method708(BlockPos var1) {
      ClientWorld var6 = MINECRAFTCLIENT.world;
      Box var11 = new Box(var1);
      Box var7 = var11;
      ClientWorld var23 = var6;
      Object var4 = null;
      Box var5 = var7;
      List var24 = var23.getOtherEntities((Entity)var4, var5);
      CopyOnWriteArrayList var12 = new CopyOnWriteArrayList(var24);
      Iterator var8 = var12.iterator();

      while (var8.hasNext()) {
         if (((Entity)var8.next()).isAlive()) {
            return false;
         }
      }

      return true;
   }

   public List<Entity> method1202(Box var1) {
      ClientWorld var6 = MINECRAFTCLIENT.world;
      Object var3 = null;
      return var6.getOtherEntities((Entity)var3, var1, PistonCrystal::method936);
   }

   private Vec3d method1019(Vec3d var1) {
      Box var4 = p.offset(var1);
      Vec3d var8 = MINECRAFTCLIENT.player.getEyePos();
      Box var10 = var4;
      return Helper137.method1126(var8, var10);
   }

   private boolean method1028(double var1) {
      if (MINECRAFTCLIENT.player.isCreative()) {
         return false;
      }

      float var13 = MINECRAFTCLIENT.player.getHealth();
      float var29 = MINECRAFTCLIENT.player.getAbsorptionAmount();
      float var7 = var13 + var29;
      if (this.v.getValue()) {
         double var31 = var7 - 0.5F;
         if (var1 >= var31) {
            return true;
         }

         double var24 = var1;
         PistonCrystal var33 = this;
         Config var34 = var33.config7;
         Object var35 = var34.getValue();
         Float var36 = (Float)var35;
         float var37 = var36;
         double var38 = var37;
         double var48;
         int var26 = (var48 = var24 - var38) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
         if (var26 > 0) {
            return true;
         }
      } else {
         double var40 = var1;
         PistonCrystal var42 = this;
         Config var43 = var42.config7;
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

   private List<BlockPos> method599(Vec3d var1) {
      double var19 = var1.getX() - 2.0;
      double var24 = var1.getY() - 1.0;
      double var29 = var1.getZ() - 2.0;
      double var34 = var1.getX() + 2.0;
      double var39 = var1.getY() + 3.0;
      double var44 = var1.getZ() + 2.0;
      Box var2 = new Box(var19, var24, var29, var34, var39, var44);
      return Helper137.method2079(var2);
   }

   private Data16 method1203(BlockPos var1, Direction var2, boolean var3) {
      ClientWorld var10 = MINECRAFTCLIENT.world;
      BlockPos var11 = var1.offset(var2);
      ClientWorld var25 = var10;
      BlockPos var176 = var11;
      PistonBehavior var27 = var25.getBlockState(var176).getPistonBehavior();
      PistonBehavior var177 = PistonBehavior.DESTROY;
      Direction[] var12;
      int var13;
      int var14;
      if (var27 != var177) {
         ClientWorld var28 = var10;
         BlockPos var178 = var11;
         if (!var28.isAir(var178)) {
            return null;
         }

         Direction[] var31 = Helper137.ARRAY;
         var12 = var31;
         Direction[] var32 = var12;
         int var33 = var32.length;
         var13 = var33;
         byte var34 = 0;
         var14 = var34;
      } else {
         Direction[] var307 = Helper137.ARRAY;
         var12 = var307;
         Direction[] var308 = var12;
         int var309 = var308.length;
         var13 = var309;
         byte var310 = 0;
         var14 = var310;
      }

      boolean var286;
      Helper126 var287;
      while (true) {
         int var35 = var14;
         int var179 = var13;
         if (var35 < var179) {
            Direction[] var125 = var12;
            int var215 = var14;
            Direction var289 = var125[var215];
            if (var289 == var2) {
               var14++;
               continue;
            }

            Direction var217 = var289;
            BlockPos var293 = var1.offset(var217);
            ClientWorld var131 = MINECRAFTCLIENT.world;
            BlockPos var218 = var293;
            Block var296 = var131.getBlockState(var218).getBlock();
            Block var134 = var296;
            Block var219 = Blocks.REDSTONE_BLOCK;
            if (var134 != var219) {
               Block var135 = var296;
               Block var220 = Blocks.REDSTONE_TORCH;
               if (var135 != var220) {
                  var14++;
                  continue;
               }

               MinecraftClient var136 = MINECRAFTCLIENT;
               ClientWorld var137 = var136.world;
               BlockPos var221 = var1;
               BlockState var138 = var137.getBlockState(var221);
               Block var139 = var138.getBlock();
               boolean var140 = var139 instanceof PistonBlock;
               if (var140) {
                  return null;
               }
            } else {
               MinecraftClient var324 = MINECRAFTCLIENT;
               ClientWorld var325 = var324.world;
               BlockPos var343 = var1;
               BlockState var326 = var325.getBlockState(var343);
               Block var327 = var326.getBlock();
               boolean var328 = var327 instanceof PistonBlock;
               if (var328) {
                  return null;
               }
            }

            boolean var174;
            label205: {
               label204: {
                  label242: {
                     if (this.config10.getValue()) {
                        ClientPlayerEntity var223 = MINECRAFTCLIENT.player;
                        Direction var298 = Helper137.method2137(var1, var223);
                        Direction var148 = var298;
                        Direction var224 = Direction.UP;
                        if (var148 == var224) {
                           return null;
                        }

                        Direction var149 = var298;
                        Direction var225 = Direction.DOWN;
                        if (var149 == var225) {
                           return null;
                        }

                        Predicate<ItemStack> var151 = PistonCrystal::method499;
                        Predicate<ItemStack> var299 = var151;
                        BlockPos var238 = var1;
                        Predicate<ItemStack> var249 = var299;
                        PistonCrystal var266 = this;
                        Config var267 = var266.w;
                        Object var268 = var267.getValue();
                        Boolean var269 = (Boolean)var268;
                        boolean var270 = var269;
                        PistonCrystal var282 = this;
                        Config var283 = var282.x;
                        Object var284 = var283.getValue();
                        ScreenHotbarEnum var285 = (ScreenHotbarEnum)var284;
                        Helper126 var152 = new Helper126(var238, var249, var270, var285);
                        var287 = var152;
                        Helper126 var153 = var287;
                        PistonCrystal var226 = this;
                        Config var227 = var226.z;
                        Object var228 = var227.getValue();
                        Double var229 = (Double)var228;
                        double var230 = var229;
                        boolean var250 = var3;
                        boolean var154 = var153.method2067(var230, var250);
                        Helper126 var155 = var287;
                        boolean var156 = var155.flag4;
                        if (!var156) {
                           break label242;
                        }
                     } else {
                        Predicate<ItemStack> var329 = PistonCrystal::method499;
                        Predicate<ItemStack> var370 = var329;
                        BlockPos var349 = var1;
                        Predicate<ItemStack> var351 = var370;
                        PistonCrystal var357 = this;
                        Config var358 = var357.w;
                        Object var359 = var358.getValue();
                        Boolean var360 = (Boolean)var359;
                        boolean var361 = var360;
                        PistonCrystal var365 = this;
                        Config var366 = var365.x;
                        Object var367 = var366.getValue();
                        ScreenHotbarEnum var368 = (ScreenHotbarEnum)var367;
                        Helper126 var330 = new Helper126(var349, var351, var361, var368);
                        var287 = var330;
                        Helper126 var331 = var287;
                        PistonCrystal var344 = this;
                        Config var345 = var344.z;
                        Object var346 = var345.getValue();
                        Double var347 = (Double)var346;
                        double var348 = var347;
                        boolean var352 = var3;
                        boolean var332 = var331.method2067(var348, var352);
                        Helper126 var333 = var287;
                        boolean var334 = var333.flag4;
                        if (!var334) {
                           break label242;
                        }
                     }

                     if (!var287.flag5) {
                        var174 = false;
                        break label205;
                     }

                     if (!var3) {
                        if (var287.flag6) {
                           Helper126 var162 = var287;
                           Helper112 var163 = var162.helper112;
                           boolean var164 = var163.isFlag84();
                           if (var164) {
                              break label204;
                           }
                        }
                     } else {
                        Helper126 var335 = var287;
                        Helper112 var336 = var335.helper112;
                        boolean var337 = var336.isFlag84();
                        if (var337) {
                           break label204;
                        }
                     }
                  }

                  var174 = false;
                  break label205;
               }

               var174 = true;
            }

            if (!var174) {
               return null;
            }

            boolean var170;
            if (var287.direction == null) {
               if (var287.direction3 != null) {
                  var170 = true;
               } else {
                  var170 = false;
               }
            } else {
               var170 = true;
            }

            var286 = var170;
            if (var286) {
               Helper126 var239 = var287;
               Object var251 = null;
               return new Data16(var239, (Helper126)var251);
            }
            break;
         }

         BlockState var15 = MINECRAFTCLIENT.world.getBlockState(var1);
         if (var15.getBlock() instanceof PistonBlock) {
            DirectionProperty var292 = FacingBlock.FACING;
            BlockState var109 = var15;
            DirectionProperty var204 = var292;
            if (var109.get(var204) == var2) {
               Direction[] var295 = Helper137.ARRAY;
               int var297 = var295.length;
               byte var300 = 0;

               while (true) {
                  byte var115 = var300;
                  int var206 = var297;
                  if (var115 >= var206) {
                     return null;
                  }

                  Direction[] var117 = var295;
                  byte var207 = var300;
                  Direction var302 = var117[var207];
                  if (var302 != var2) {
                     Direction var245 = var302;
                     BlockPos var236 = var1.offset(var245);
                     Item var246 = Items.REDSTONE_BLOCK;
                     boolean var265 = this.w.getValue();
                     ScreenHotbarEnum var281 = this.x.getValue();
                     Helper126 var120 = new Helper126(var236, var246, var265, var281);
                     Helper126 var21 = var120;
                     Helper126 var121 = var21;
                     double var213 = this.z.getValue();
                     if (var121.method2067(var213, var3)) {
                        Helper126 var237 = var21;
                        Object var248 = null;
                        return new Data16(var237, (Helper126)var248);
                     }

                     var300 += 1;
                  } else {
                     var300 += 1;
                  }
               }
            }

            return null;
         }

         boolean var106;
         label228: {
            label227: {
               label226: {
                  if (this.config10.getValue()) {
                     ClientPlayerEntity var182 = MINECRAFTCLIENT.player;
                     Direction var16 = Helper137.method2137(var1, var182);
                     Direction var49 = var16;
                     Direction var183 = Direction.UP;
                     if (var49 == var183) {
                        return null;
                     }

                     Direction var50 = var16;
                     Direction var184 = Direction.DOWN;
                     if (var50 == var184) {
                        return null;
                     }

                     Predicate<ItemStack> var51 = PistonCrystal::method499;
                     Predicate<ItemStack> var290 = var51;
                     BlockPos var6 = var1;
                     Predicate<ItemStack> var7 = var290;
                     PistonCrystal var8 = this;
                     Config var252 = var8.w;
                     Object var253 = var252.getValue();
                     Boolean var254 = (Boolean)var253;
                     boolean var255 = var254;
                     PistonCrystal var9 = this;
                     Config var271 = var9.x;
                     Object var272 = var271.getValue();
                     ScreenHotbarEnum var273 = (ScreenHotbarEnum)var272;
                     Helper126 var52 = new Helper126(var6, var7, var255, var273);
                     var287 = var52;
                     Helper126 var53 = var287;
                     PistonCrystal var185 = this;
                     Config var186 = var185.z;
                     Object var187 = var186.getValue();
                     Double var188 = (Double)var187;
                     double var189 = var188;
                     boolean var240 = var3;
                     boolean var54 = var53.method2067(var189, var240);
                     Helper126 var55 = var287;
                     boolean var56 = var55.flag4;
                     if (!var56) {
                        break label226;
                     }
                  } else {
                     Predicate<ItemStack> var311 = PistonCrystal::method499;
                     Predicate<ItemStack> var369 = var311;
                     BlockPos var303 = var1;
                     Predicate<ItemStack> var304 = var369;
                     PistonCrystal var305 = this;
                     Config var353 = var305.w;
                     Object var354 = var353.getValue();
                     Boolean var355 = (Boolean)var354;
                     boolean var356 = var355;
                     PistonCrystal var306 = this;
                     Config var362 = var306.x;
                     Object var363 = var362.getValue();
                     ScreenHotbarEnum var364 = (ScreenHotbarEnum)var363;
                     Helper126 var312 = new Helper126(var303, var304, var356, var364);
                     var287 = var312;
                     Helper126 var313 = var287;
                     PistonCrystal var338 = this;
                     Config var339 = var338.z;
                     Object var340 = var339.getValue();
                     Double var341 = (Double)var340;
                     double var342 = var341;
                     boolean var350 = var3;
                     boolean var314 = var313.method2067(var342, var350);
                     Helper126 var315 = var287;
                     boolean var316 = var315.flag4;
                     if (!var316) {
                        break label226;
                     }
                  }

                  if (var287.flag5) {
                     if (!var3) {
                        if (!var287.flag6) {
                           var106 = false;
                           break label228;
                        }

                        Helper126 var62 = var287;
                        Helper112 var63 = var62.helper112;
                        boolean var64 = var63.isFlag84();
                        if (var64) {
                           break label227;
                        }
                     } else {
                        Helper126 var317 = var287;
                        Helper112 var318 = var317.helper112;
                        boolean var319 = var318.isFlag84();
                        if (var319) {
                           break label227;
                        }
                     }
                  }
               }

               var106 = false;
               break label228;
            }

            var106 = true;
         }

         if (!var106) {
            return null;
         }

         boolean var105;
         if (var287.direction == null) {
            if (var287.direction3 != null) {
               var105 = true;
            } else {
               var105 = false;
            }
         } else {
            var105 = true;
         }

         var286 = var105;
         break;
      }

      Direction[] var288 = Helper137.ARRAY;
      int var291 = var288.length;
      byte var294 = 0;

      while (true) {
         byte var75 = var294;
         int var191 = var291;
         if (var75 >= var191) {
            return null;
         }

         Helper126 var20;
         label173: {
            label251: {
               Direction[] var77 = var288;
               byte var192 = var294;
               Direction var18 = var77[var192];
               if (var18 != var2) {
                  Direction var194 = var18;
                  BlockPos var19 = var1.offset(var194);
                  BlockPos var232 = var19;
                  Item var241 = Items.REDSTONE_BLOCK;
                  boolean var260 = this.w.getValue();
                  ScreenHotbarEnum var277 = this.x.getValue();
                  Helper126 var82 = new Helper126(var232, var241, var260, var277);
                  var20 = var82;
                  Helper126 var83 = var20;
                  double var199 = this.z.getValue();
                  label169:
                  if (var83.method2067(var199, var3)) {
                     if (!var286) {
                        Direction var201 = var18;
                        if (!Helper144.method1485(var1, var201)) {
                           break label169;
                        }
                     }

                     boolean var320 = var286;
                     if (!var320) {
                        break label173;
                     }
                     break label251;
                  } else {
                     label157:
                     if (var20.flag4 && var20.flag5) {
                        label166: {
                           if (!var3) {
                              if (!var20.flag6) {
                                 break label157;
                              }

                              Helper126 var98 = var20;
                              Helper112 var99 = var98.helper112;
                              boolean var100 = var99.isFlag84();
                              if (!var100) {
                                 break label166;
                              }
                           } else {
                              Helper126 var321 = var20;
                              Helper112 var322 = var321.helper112;
                              boolean var323 = var322.isFlag84();
                              if (!var323) {
                                 break label166;
                              }
                           }

                           BlockPos var102 = var20.blockPos;
                           Direction var203 = var18.getOpposite();
                           if (Helper144.method1485(var102, var203) && var286) {
                              boolean var88 = var286;
                              if (!var88) {
                                 break label173;
                              }
                              break label251;
                           }
                           break label157;
                        }

                        var294 += 1;
                        continue;
                     }
                  }
               }

               var294 += 1;
               continue;
            }

            Helper126 var233 = var287;
            Helper126 var243 = var20;
            return new Data16(var233, var243);
         }

         Helper126 var234 = var20;
         Helper126 var244 = var287;
         return new Data16(var234, var244);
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

   public boolean method576(Entity var1) {
      if (var1 instanceof PlayerEntity var4) {
         if (this.q.getValue()) {
            if (Helper149.method917(var4)) {
               return false;
            }

            Entity var16 = var1;
            MinecraftClient var3 = MINECRAFTCLIENT;
            ClientPlayerEntity var44 = var3.player;
            boolean var17 = var16.equals(var44);
            if (var17) {
               return false;
            }
         } else {
            Entity var57 = var1;
            MinecraftClient var56 = MINECRAFTCLIENT;
            ClientPlayerEntity var63 = var56.player;
            boolean var58 = var57.equals(var63);
            if (var58) {
               return false;
            }
         }

         Entity var46 = MINECRAFTCLIENT.cameraEntity;
         if (!var1.equals(var46)) {
            if (var4.isDead()) {
               return false;
            }

            if (var1.isAlive()) {
               if (!this.config13.getValue()) {
                  if (!var4.isOnGround()) {
                     return false;
                  }

                  MinecraftClient var31 = MINECRAFTCLIENT;
                  ClientPlayerEntity var32 = var31.player;
                  Entity var47 = var1;
                  float var33 = var32.distanceTo(var47);
                  PistonCrystal var48 = this;
                  Config var49 = var48.config11;
                  Object var50 = var49.getValue();
                  Float var51 = (Float)var50;
                  float var52 = var51;
                  float var70;
                  int var34 = (var70 = var33 - var52) == 0.0F ? 0 : (var70 < 0.0F ? -1 : 1);
                  if (var34 > 0) {
                     return false;
                  }
               } else {
                  MinecraftClient var59 = MINECRAFTCLIENT;
                  ClientPlayerEntity var60 = var59.player;
                  Entity var64 = var1;
                  float var61 = var60.distanceTo(var64);
                  PistonCrystal var65 = this;
                  Config var66 = var65.config11;
                  Object var67 = var66.getValue();
                  Float var68 = (Float)var67;
                  float var69 = var68;
                  float var71;
                  int var62 = (var71 = var61 - var69) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1);
                  if (var62 > 0) {
                     return false;
                  }
               }

               if (var4.isCreative()) {
                  return false;
               }

               MsgManager var38 = Managers.msgManager;
               String var55 = var4.getName().getString();
               boolean var43;
               if (!var38.method56(var55)) {
                  var43 = true;
               } else {
                  var43 = false;
               }

               return var43;
            }
         }
      }

      return false;
   }

   public static boolean method499(ItemStack var0) {
      Item var2 = var0.getItem();
      boolean var12;
      if (var2 instanceof BlockItem && ((BlockItem)var2).getBlock() instanceof PistonBlock) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   public static boolean method936(Entity var0) {
      return var0 instanceof EndCrystalEntity;
   }

   public void method1205(Data16 var1, Direction var2, Helper112 var3, Data17 var4) {
      label72: {
         Item var11 = var1.f().helper112.itemStack.getItem();
         Helper126 var241;
         if (var11 instanceof BlockItem) {
            if (((BlockItem)var11).getBlock() instanceof PistonBlock) {
               Helper126 var13 = var1.f();
               Helper126 var28 = var13;
               double var122 = this.z.getValue();
               boolean var192 = this.config16.getValue();
               if (!var28.method2067(var122, var192)) {
                  return;
               }

               if (this.config14.getValue()) {
                  if (var13.direction3 != null) {
                     Direction var14 = var13.direction3;
                     BlockPos var40 = var13.blockPos;
                     Direction var124 = var14;
                     BlockPos var41 = var40.offset(var124);
                     Direction var127 = var13.direction3.getOpposite();
                     Helper110.method1961(var41, var127);
                  } else {
                     BlockPos var76 = var13.blockPos;
                     Direction var152 = var13.direction;
                     Helper110.method1961(var76, var152);
                  }
               }

               Direction var129 = var2.getOpposite();
               this.setValue1204(var129);
               Helper126 var43 = var13;
               boolean var183 = this.config16.getValue();
               double var197 = this.y.getValue();
               var43.method2073(false, var183, var197);
               if (this.config14.getValue()) {
                  if (var13.direction3 != null) {
                     Direction var243 = var13.direction3;
                     BlockPos var73 = var13.blockPos;
                     Direction var147 = var243;
                     BlockPos var74 = var73.offset(var147);
                     Direction var150 = var13.direction3.getOpposite();
                     Helper110.method1961(var74, var150);
                  } else if (var13.direction != null) {
                     BlockPos var54 = var13.blockPos;
                     Direction var132 = var13.direction;
                     Helper110.method1961(var54, var132);
                  }
               }

               Helper126 var242 = var1.e();
               if (var242 != null) {
                  Helper126 var58 = var242;
                  double var137 = this.z.getValue();
                  boolean var203 = this.config14.getValue();
                  boolean var223 = this.config16.getValue();
                  double var232 = this.y.getValue();
                  if (!var58.method2075(var137, var203, var223, var232)) {
                     return;
                  }
               }
               break label72;
            }

            Data16 var77 = var1;
            Helper126 var78 = var77.f();
            PistonCrystal var153 = this;
            Config var154 = var153.z;
            Object var155 = var154.getValue();
            Double var156 = (Double)var155;
            double var157 = var156;
            PistonCrystal var204 = this;
            Config var205 = var204.config14;
            Object var206 = var205.getValue();
            Boolean var207 = (Boolean)var206;
            boolean var208 = var207;
            PistonCrystal var224 = this;
            Config var225 = var224.config16;
            Object var226 = var225.getValue();
            Boolean var227 = (Boolean)var226;
            boolean var228 = var227;
            PistonCrystal var234 = this;
            Config var235 = var234.y;
            Object var236 = var235.getValue();
            Double var237 = (Double)var236;
            double var238 = var237;
            boolean var79 = var78.method2075(var157, var208, var228, var238);
            Data16 var80 = var1;
            Helper126 var81 = var80.e();
            var241 = var81;
            Helper126 var82 = var241;
            if (var82 == null) {
               break label72;
            }
         } else {
            Data16 var246 = var1;
            Helper126 var247 = var246.f();
            PistonCrystal var252 = this;
            Config var253 = var252.z;
            Object var254 = var253.getValue();
            Double var255 = (Double)var254;
            double var256 = var255;
            PistonCrystal var257 = this;
            Config var258 = var257.config14;
            Object var259 = var258.getValue();
            Boolean var260 = (Boolean)var259;
            boolean var261 = var260;
            PistonCrystal var262 = this;
            Config var263 = var262.config16;
            Object var264 = var263.getValue();
            Boolean var265 = (Boolean)var264;
            boolean var266 = var265;
            PistonCrystal var267 = this;
            Config var268 = var267.y;
            Object var269 = var268.getValue();
            Double var270 = (Double)var269;
            double var271 = var270;
            boolean var248 = var247.method2075(var256, var261, var266, var271);
            Data16 var249 = var1;
            Helper126 var250 = var249.e();
            var241 = var250;
            Helper126 var251 = var241;
            if (var251 == null) {
               break label72;
            }
         }

         Helper126 var83 = var241;
         double var163 = this.z.getValue();
         boolean var213 = this.config16.getValue();
         if (!var83.method2067(var163, var213)) {
            return;
         }

         if (this.config14.getValue()) {
            if (var241.direction3 != null) {
               Direction var245 = var241.direction3;
               BlockPos var117 = var241.blockPos;
               Direction var176 = var245;
               BlockPos var118 = var117.offset(var176);
               Direction var179 = var241.direction3.getOpposite();
               Helper110.method1961(var118, var179);
            } else if (var241.direction != null) {
               BlockPos var95 = var241.blockPos;
               Direction var166 = var241.direction;
               Helper110.method1961(var95, var166);
            }
         }

         Direction var168 = var2.getOpposite();
         this.setValue1204(var168);
         Helper126 var97 = var241;
         boolean var188 = this.config16.getValue();
         double var218 = this.y.getValue();
         var97.method2073(false, var188, var218);
         if (this.config14.getValue()) {
            if (var241.direction3 != null) {
               Direction var244 = var241.direction3;
               BlockPos var108 = var241.blockPos;
               Direction var170 = var244;
               BlockPos var109 = var108.offset(var170);
               Direction var173 = var241.direction3.getOpposite();
               Helper110.method1961(var109, var173);
            } else if (var241.direction != null) {
               BlockPos var113 = var241.blockPos;
               Direction var175 = var241.direction;
               Helper110.method1961(var113, var175);
            }
         }
      }

      int var240 = Helper126.method76();
      int var139 = var240;
      var3.setValue83(var139);
      BlockPos var65 = var4.getBlockPos1207().down().offset(var2);
      boolean var145 = this.config14.getValue();
      boolean var66 = Helper144.method709(var65, var145);
      int var146 = var240;
      var3.setValue199(var146);
      this.l.execute1919();
   }

   private static Vec3i method1206(int var0) {
      return new Vec3i(0, var0, 0);
   }

   static {
      Box var0 = new Box(-1.0, 0.0, -1.0, 1.0, 2.0, 1.0);
      p = var0;
      ConcurrentHashMap var13 = new ConcurrentHashMap();
      o = var13;
   }
}
