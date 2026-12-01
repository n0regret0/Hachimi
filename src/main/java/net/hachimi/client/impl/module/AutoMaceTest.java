package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.EQUIPTAKEOFFEnum;
import net.hachimi.client.api.enums.VANILLAB2TEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent3;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper109;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper12;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper56;
import net.hachimi.client.util.Helper57;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoMaceTest extends BlockPlacer {
   private static AutoMaceTest autoMaceTestModule;
   Config<VANILLAB2TEnum> config2;
   Config<Float> config6;
   Config<Float> config7;
   Config<Float> config8;
   Config<Boolean> config9;
   Config<Boolean> config10;
   Config<Integer> config11;
   Config<Float> config12;
   Config<Boolean> config13;
   Config<Float> config14;
   Config<Float> config15;
   Config<Float> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Float> u;
   Config<Float> t;
   Config<Color> s;
   Config<Color> r;
   Config<Long> q;
   private EQUIPTAKEOFFEnum p;
   private int o;
   private int n;
   private int m;
   private double l;
   private boolean k;
   private int j;
   private boolean i;
   private boolean h;
   private int g;
   private int f;
   private boolean e;
   private int d;
   private boolean c;
   private boolean b;
   private Helper40 a;
   private boolean flag;
   private boolean flag16;
   private static final int INTVAL = 900;
   private static final int INTVAL17 = 25;
   private static final int INTVAL18 = 10;
   private boolean flag19;
   private boolean flag20;
   private int intVal21;
   private int intVal22;
   private int intVal23;
   private double doubleVal;
   private double doubleVal24;
   private boolean flag25;
   private int intVal26;
   private int intVal27;
   private double doubleVal28;
   private int intVal29;
   private boolean flag30;
   private float floatVal;
   private float floatVal31;
   private PlayerEntity playerEntity;
   private long longVal;
   private PlayerEntity playerEntity32;
   private int intVal33;
   private final List<Helper56> list;
   private final Random random;
   private static final long LONGVAL = 380L;
   private static final long LONGVAL34 = 1600L;
   private static final int INTVAL35 = 8;
   private static final String B = "[AutoMace] ";

   public AutoMaceTest() {
      super("AutoMaceTest", "Elytra-mace", COMBATMISCEnum.DEV);
      VANILLAB2TEnum var285 = VANILLAB2TEnum.VANILLA;
      VANILLAB2TEnum[] var365 = VANILLAB2TEnum.values();
      EnumConfig var157 = new EnumConfig<>("Mode", "VANILLA = Light logic | 2B2T = Night logic", var285, var365);
      Config var72 = this.register(var157);
      this.config2 = var72;
      Float var289 = 5.0F;
      Float var368 = 20.0F;
      Float var419 = 100.0F;
      NumberConfig var158 = new NumberConfig<>("Range", "Target search range", var289, var368, var419);
      Config var74 = this.register(var158);
      this.config6 = var74;
      Float var293 = 3.0F;
      Float var371 = 15.0F;
      Float var421 = 50.0F;
      NumberConfig var159 = new NumberConfig<>("Height", "Height above target to reach before diving", var293, var371, var421);
      Config var76 = this.register(var159);
      this.config7 = var76;
      Float var297 = 1.0F;
      Float var374 = 4.0F;
      Float var423 = 8.0F;
      NumberConfig var160 = new NumberConfig<>("AttackRange", "Distance to target that triggers the mace attack", var297, var374, var423);
      Config var78 = this.register(var160);
      this.config8 = var78;
      Boolean var301 = true;
      BooleanConfig var161 = new BooleanConfig("Swing", "Swing hand on attack", var301);
      Config var80 = this.register(var161);
      this.config9 = var80;
      Boolean var305 = true;
      BooleanConfig var162 = new BooleanConfig("AutoDisable", "Disable after landing a hit", var305);
      Config var82 = this.register(var162);
      this.config10 = var82;
      Integer var309 = 5;
      Integer var379 = 10;
      Integer var425 = 40;
      NumberConfig var163 = new NumberConfig<>("RocketInterval", "Ticks between firework shots (Vanilla)", var309, var379, var425, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.VANILLA;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var84 = this.register(var163);
      this.config11 = var84;
      Float var313 = 0.0F;
      Float var382 = 60.0F;
      Float var427 = 90.0F;
      NumberConfig var164 = new NumberConfig<>("Angle", "2B2T: ascend flight angle (0=flat, 90=vertical)", var313, var382, var427, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var86 = this.register(var164);
      this.config12 = var86;
      Boolean var317 = true;
      BooleanConfig var165 = new BooleanConfig("SmartTerrain", "2B2T: predict terrain and steer around obstacles", var317, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var88 = this.register(var165);
      this.config13 = var88;
      Float var321 = 2.0F;
      Float var388 = 6.0F;
      Float var429 = 15.0F;
      NumberConfig var166 = new NumberConfig<>("TerrainLookAhead", "2B2T: steps ahead to check for obstacles", var321, var388, var429, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var10;
         if (var4 == var2) {
            if (this.config13.getValue()) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var90 = this.register(var166);
      this.config14 = var90;
      Float var325 = 1.0F;
      Float var391 = 4.0F;
      Float var431 = 15.0F;
      NumberConfig var167 = new NumberConfig<>("TerrainClimbRate", "2B2T: pitch lift per tick when blocked (°)", var325, var391, var431, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var10;
         if (var4 == var2) {
            if (this.config13.getValue()) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var92 = this.register(var167);
      this.config15 = var92;
      Float var329 = 10.0F;
      Float var394 = 40.0F;
      Float var433 = 85.0F;
      NumberConfig var168 = new NumberConfig<>("TerrainMaxClimb", "2B2T: max pitch lift before escape sweep (°)", var329, var394, var433, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var11;
         if (var4 == var2 && this.config13.getValue()) {
            var11 = true;
         } else {
            var11 = false;
         }

         return var11;
      });
      Config var94 = this.register(var168);
      this.z = var94;
      Boolean var333 = false;
      BooleanConfig var169 = new BooleanConfig("FakeFly", "2B2T: cycle elytra in/out every 2t (GrimV3 bypass)", var333, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var96 = this.register(var169);
      this.y = var96;
      Boolean var337 = true;
      BooleanConfig var170 = new BooleanConfig("LeadPrediction", "2B2T: aim 4 ticks ahead of moving target", var337, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var98 = this.register(var170);
      this.x = var98;
      Boolean var341 = true;
      BooleanConfig var171 = new BooleanConfig("Render", "Show target ESP", var341);
      Config var100 = this.register(var171);
      this.w = var100;
      Boolean var345 = true;
      BooleanConfig var172 = new BooleanConfig("MaceCrack", "Ground crack effect on mace hit", var345, () -> this.w.getValue());
      Config var102 = this.register(var172);
      this.v = var102;
      Float var349 = 1.0F;
      Float var407 = 3.5F;
      Float var435 = 8.0F;
      NumberConfig var173 = new NumberConfig<>("CrackRadius", "MaceCrack max radius", var349, var407, var435, () -> {
         boolean var12;
         if (this.w.getValue()) {
            if (this.v.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var104 = this.register(var173);
      this.u = var104;
      Float var353 = 0.5F;
      Float var410 = 2.0F;
      Float var437 = 6.0F;
      NumberConfig var174 = new NumberConfig<>("CrackWidth", "MaceCrack line width", var353, var410, var437, () -> {
         boolean var12;
         if (this.w.getValue() && this.v.getValue()) {
            var12 = true;
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var106 = this.register(var174);
      this.t = var106;
      Color var356 = new Color(-419430401, true);
      ColorConfig var175 = new ColorConfig("CrackColor", "MaceCrack color", var356, true, () -> {
         boolean var12;
         if (this.w.getValue()) {
            if (this.v.getValue()) {
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            var12 = false;
         }

         return var12;
      });
      Config var108 = this.register(var175);
      this.s = var108;
      Color var359 = new Color(1140885759, true);
      ColorConfig var176 = new ColorConfig("TargetColor", "Target box/circle color", var359, true, () -> this.w.getValue());
      Config var110 = this.register(var176);
      this.r = var110;
      Long var364 = 0L;
      Long var418 = 300L;
      Long var446 = 1000L;
      NumberConfig var177 = new NumberConfig<>("FadeMs", "2B2T: ms to fade target box after losing target", var364, var418, var446, () -> {
         Object var4 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.B2T;
         boolean var10;
         if (var4 == var2) {
            if (this.w.getValue()) {
               var10 = true;
            } else {
               var10 = false;
            }
         } else {
            var10 = false;
         }

         return var10;
      });
      Config var112 = this.register(var177);
      this.q = var112;
      EQUIPTAKEOFFEnum var113 = EQUIPTAKEOFFEnum.IDLE;
      this.p = var113;
      this.o = 0;
      this.n = 0;
      this.m = 1000;
      this.l = 0.0;
      this.k = false;
      this.j = -1;
      this.i = false;
      this.h = false;
      this.g = -1;
      this.f = 0;
      this.e = false;
      this.d = -1;
      this.c = false;
      this.b = false;
      Object var129 = null;
      this.a = (Helper40)var129;
      this.flag = false;
      this.flag16 = false;
      this.flag19 = true;
      this.flag20 = false;
      this.intVal21 = -1;
      this.intVal22 = -1;
      this.intVal23 = 0;
      this.doubleVal = 0.0;
      this.doubleVal24 = -1.0;
      this.flag25 = false;
      this.intVal26 = 0;
      this.intVal27 = 0;
      this.doubleVal28 = 0.0;
      this.intVal29 = 0;
      this.flag30 = false;
      Object var148 = null;
      this.playerEntity = (PlayerEntity)var148;
      this.longVal = 0L;
      Object var151 = null;
      this.playerEntity32 = (PlayerEntity)var151;
      this.intVal33 = -1;
      CopyOnWriteArrayList var153 = new CopyOnWriteArrayList();
      this.list = var153;
      Random var154 = new Random();
      this.random = var154;
      autoMaceTestModule = this;
   }

   public static AutoMaceTest getAutoMaceTestModule1222() {
      return autoMaceTestModule;
   }

   @Override
   protected void execute54() {
      this.execute60();
      if (MINECRAFTCLIENT.player != null) {
         ItemStack var18 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
         Item var32 = Items.ELYTRA;
         boolean var19 = var18.isOf(var32);
         this.i = var19;
         double var22 = MINECRAFTCLIENT.player.getY();
         this.l = var22;
         Object var10 = this.config2.getValue();
         VANILLAB2TEnum var24 = VANILLAB2TEnum.VANILLA;
         if (var10 == var24) {
            AutoMaceTest var15 = this;
            EQUIPTAKEOFFEnum var31;
            if (this.config10.getValue()) {
               var31 = EQUIPTAKEOFFEnum.EQUIP;
            } else {
               var31 = EQUIPTAKEOFFEnum.IDLE;
            }

            var15.p = var31;
         } else {
            this.flag19 = true;
            if (this.method397() < 0) {
               this.execute51();
            }
         }
      }
   }

   @Override
   protected void onDisable() {
      if (MINECRAFTCLIENT.player == null) {
         this.execute60();
      } else {
         Object var9 = this.config2.getValue();
         VANILLAB2TEnum var2 = VANILLAB2TEnum.VANILLA;
         if (var9 == var2) {
            this.execute1228();
            if (this.h && !MINECRAFTCLIENT.player.isOnGround()) {
               this.execute1229();
            }

            this.execute1232();
            if (this.k && !this.i) {
               ItemStack var25 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
               Item var54 = Items.ELYTRA;
               if (var25.isOf(var54) && !MINECRAFTCLIENT.player.isOnGround()) {
                  int var4 = this.method396();
                  if (var4 >= 0) {
                     int var55 = var4;
                     this.setValue199(var55);
                  }
               }
            }

            this.execute1230();
         } else {
            this.execute1243();
            this.execute1240();
            this.execute1238();
            ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
            EquipmentSlot var56 = EquipmentSlot.CHEST;
            ItemStack var41 = var40.getEquippedStack(var56);
            Item var57 = Items.ELYTRA;
            if (var41.isOf(var57) && this.intVal22 == -1) {
               int var64 = this.method398();
               if (var64 >= 0) {
                  int var59 = var64;
                  this.method203(var59, 6);
               }
            }

            if (this.intVal33 != -1) {
               Manager6 var51 = Managers.manager6;
               int var62 = this.intVal33;
               var51.setValue83(var62);
               this.intVal33 = -1;
            }
         }

         this.execute60();
      }
   }

   private void execute60() {
      EQUIPTAKEOFFEnum var2 = EQUIPTAKEOFFEnum.IDLE;
      this.p = var2;
      this.o = 0;
      this.n = 0;
      this.m = 1000;
      this.k = false;
      this.j = -1;
      this.i = false;
      this.h = false;
      this.g = -1;
      this.f = 0;
      this.e = false;
      this.d = -1;
      this.c = false;
      this.b = false;
      this.flag = false;
      Object var52 = null;
      this.a = (Helper40)var52;
      this.flag16 = false;
      this.flag19 = true;
      this.flag20 = false;
      this.intVal21 = -1;
      this.intVal22 = -1;
      this.intVal23 = 0;
      this.doubleVal = 0.0;
      this.doubleVal24 = -1.0;
      this.flag25 = false;
      this.intVal26 = 0;
      this.intVal27 = 0;
      this.doubleVal28 = 0.0;
      this.intVal29 = 0;
      this.flag30 = false;
      Object var70 = null;
      this.playerEntity = (PlayerEntity)var70;
      this.longVal = 0L;
      Object var73 = null;
      this.playerEntity32 = (PlayerEntity)var73;
      this.intVal33 = -1;
      this.list.clear();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (MINECRAFTCLIENT.player.isDead()) {
               this.execute51();
            } else {
               Object var12 = this.config2.getValue();
               VANILLAB2TEnum var3 = VANILLAB2TEnum.VANILLA;
               if (var12 == var3) {
                  this.execute61();
               } else {
                  this.execute1233();
               }
            }
         }
      }
   }

   private void execute61() {
      if (!this.flag) {
         EQUIPTAKEOFFEnum var6 = this.p;
         EQUIPTAKEOFFEnum var2 = EQUIPTAKEOFFEnum.IDLE;
         if (var6 == var2) {
            this.execute62();
         } else {
            int var23 = this.n + 1;
            this.n = var23;
            int var25 = this.o + 1;
            this.o = var25;
            int var27 = this.m + 1;
            this.m = var27;
            if (this.n > 900) {
               this.execute1226();
            } else {
               switch (this.p) {
                  case EQUIP:
                     this.execute948();
                     break;
                  case TAKEOFF:
                     this.execute949();
                     break;
                  case CLIMB:
                     this.execute967();
                     break;
                  case DIVE:
                     this.execute973();
                     break;
                  case LAND:
                     this.execute1224();
               }
            }
         }
      }
   }

   private void setValue1223(EQUIPTAKEOFFEnum var1) {
      this.p = var1;
      this.o = 0;
   }

   private void execute62() {
      if (this.flag16 && MINECRAFTCLIENT.player.isOnGround()) {
         this.execute1231();
      }

      if (MINECRAFTCLIENT.player.isOnGround() && this.isFlag765()) {
         double var43 = this.config6.getValue().floatValue();
         PlayerEntity var26 = this.method751(var43);
         this.playerEntity32 = var26;
         if (this.playerEntity32 != null) {
            this.n = 0;
            this.m = 1000;
            this.h = false;
            this.g = -1;
            this.f = 0;
            this.e = false;
            this.c = false;
            double var36 = MINECRAFTCLIENT.player.getY();
            this.l = var36;
            EQUIPTAKEOFFEnum var38 = EQUIPTAKEOFFEnum.EQUIP;
            this.setValue1223(var38);
         }
      }
   }

   private void execute948() {
      ItemStack var9 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
      Item var30 = Items.ELYTRA;
      if (var9.isOf(var30)) {
         EQUIPTAKEOFFEnum var44 = EQUIPTAKEOFFEnum.TAKEOFF;
         this.setValue1223(var44);
      } else {
         Item var31 = Items.FIREWORK_ROCKET;
         if (!this.method1195(var31)) {
            this.setValue913("No fireworks found.");
         } else if (this.method397() < 0) {
            this.setValue913("No mace found.");
         } else {
            Item var34 = Items.ELYTRA;
            int var5 = this.method906(var34);
            if (var5 < 0) {
               this.setValue913("No elytra found.");
            } else if (this.isFlag765()) {
               int var37 = var5;
               int var6 = this.method626(var37);
               int var38 = var6;
               this.setValue199(var38);
               int var39 = var6;
               this.j = var39;
               this.k = true;
               EQUIPTAKEOFFEnum var41 = EQUIPTAKEOFFEnum.TAKEOFF;
               this.setValue1223(var41);
            }
         }
      }
   }

   private void execute949() {
      if (MINECRAFTCLIENT.player.isFallFlying()) {
         this.m = 1000;
         EQUIPTAKEOFFEnum var43 = EQUIPTAKEOFFEnum.CLIMB;
         this.setValue1223(var43);
      } else if (this.o > 100) {
         this.setValue913("Takeoff failed.");
      } else {
         if (MINECRAFTCLIENT.player.isOnGround()) {
            Vec3d var7 = MINECRAFTCLIENT.player.getVelocity();
            ClientPlayerEntity var29 = MINECRAFTCLIENT.player;
            double var40 = var7.x;
            double var50 = var7.z;
            var29.setVelocity(var40, 0.45, var50);
         } else {
            ItemStack var19 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
            Item var35 = Items.ELYTRA;
            if (!var19.isOf(var35)) {
               this.setValue913("No elytra equipped.");
               return;
            }

            SingleplayerManager var21 = Managers.singleplayerManager;
            ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
            Mode var5 = Mode.START_FALL_FLYING;
            ClientCommandC2SPacket var36 = new ClientCommandC2SPacket(var46, var5);
            var21.setValue612(var36);
            MINECRAFTCLIENT.player.startFallFlying();
         }
      }
   }

   private void execute967() {
      if (!MINECRAFTCLIENT.player.isFallFlying()) {
         if (this.o > 5) {
            EQUIPTAKEOFFEnum var60 = EQUIPTAKEOFFEnum.TAKEOFF;
            this.setValue1223(var60);
         }
      } else {
         double var65 = this.config6.getValue().floatValue();
         PlayerEntity var41 = this.method751(var65);
         this.playerEntity32 = var41;
         double var13 = MINECRAFTCLIENT.player.getY();
         double var68 = this.l;
         double var80 = this.config7.getValue().floatValue();
         double var70 = var68 + var80;
         if (var13 >= var70) {
            EQUIPTAKEOFFEnum var42 = EQUIPTAKEOFFEnum.DIVE;
            this.setValue1223(var42);
         } else {
            float var37;
            if (this.playerEntity32 != null) {
               PlayerEntity var44 = this.playerEntity32;
               var37 = this.method1249(var44);
            } else {
               var37 = MINECRAFTCLIENT.player.getYaw();
            }

            float var45 = var37;
            this.method1227(var45, -80.0F);
            if (this.o >= 3) {
               int var24 = this.m;
               int var51 = this.config11.getValue();
               if (var24 >= var51) {
                  ElytraFly var7 = ElytraFly.getElytraFlyModule1374();
                  if (var7 != null) {
                     var7.execute60();
                     this.m = 0;
                  } else {
                     Item var56 = Items.FIREWORK_ROCKET;
                     if (!this.method1195(var56)) {
                        this.setValue913("Out of fireworks.");
                     }
                  }
               }
            }

            if (this.o > 300) {
               this.setValue913("Could not reach height.");
            }
         }
      }
   }

   private void execute973() {
      label101: {
         if (!this.h) {
            if (!MINECRAFTCLIENT.player.isFallFlying()) {
               EQUIPTAKEOFFEnum var192 = EQUIPTAKEOFFEnum.LAND;
               this.setValue1223(var192);
               return;
            }

            AutoMaceTest var35 = this;
            AutoMaceTest var2 = this;
            AutoMaceTest var3 = this;
            Config var193 = var3.config6;
            Object var194 = var193.getValue();
            Float var195 = (Float)var194;
            float var196 = var195;
            double var197 = var196;
            PlayerEntity var168 = var2.method751(var197);
            var35.playerEntity32 = var168;
            AutoMaceTest var36 = this;
            PlayerEntity var37 = var36.playerEntity32;
            if (var37 == null) {
               break label101;
            }
         } else {
            AutoMaceTest var295 = this;
            AutoMaceTest var293 = this;
            AutoMaceTest var294 = this;
            Config var309 = var294.config6;
            Object var310 = var309.getValue();
            Float var311 = (Float)var310;
            float var312 = var311;
            double var313 = var312;
            PlayerEntity var304 = var293.method751(var313);
            var295.playerEntity32 = var304;
            AutoMaceTest var296 = this;
            PlayerEntity var297 = var296.playerEntity32;
            if (var297 == null) {
               break label101;
            }
         }

         label82: {
            label102: {
               Box var9 = this.playerEntity32.getBoundingBox();
               Vec3d var10 = MINECRAFTCLIENT.player.getEyePos();
               Vec3d var11 = var9.getCenter();
               double var47 = var11.x;
               double var200 = var10.x;
               double var12 = var47 - var200;
               double var52 = var11.y;
               double var203 = var10.y;
               double var14 = var52 - var203;
               double var57 = var11.z;
               double var206 = var10.z;
               double var16 = var57 - var206;
               double var61 = var16;
               double var208 = var12;
               float var18 = (float)(Math.toDegrees(Math.atan2(var61, var208)) - 90.0);
               double var70 = var14;
               double var212 = var12;
               double var5 = var12;
               double var214 = var212 * var5;
               double var272 = var16;
               double var7 = var16;
               double var274 = var272 * var7;
               double var218 = Math.sqrt(var214 + var274);
               float var19 = (float)(-Math.toDegrees(Math.atan2(var70, var218)));
               float var169 = var18;
               float var220 = var19;
               this.method1227(var169, var220);
               double var81 = var10.x;
               double var222 = var9.minX;
               double var277 = var9.maxX;
               double var83 = method130(var81, var222, var277);
               double var225 = var10.x;
               double var20 = var83 - var225;
               double var88 = var10.y;
               double var228 = var9.minY;
               double var280 = var9.maxY;
               double var90 = method130(var88, var228, var280);
               double var231 = var10.y;
               double var22 = var90 - var231;
               double var95 = var10.z;
               double var234 = var9.minZ;
               double var283 = var9.maxZ;
               double var97 = method130(var95, var234, var283);
               double var237 = var10.z;
               double var24 = var97 - var237;
               double var101 = var20;
               double var239 = var20;
               double var103 = var101 * var239;
               double var241 = var22;
               double var285 = var22;
               double var243 = var241 * var285;
               double var105 = var103 + var243;
               double var245 = var24;
               double var287 = var24;
               double var247 = var245 * var287;
               double var26 = Math.sqrt(var105 + var247);
               if (!this.h) {
                  double var29 = MINECRAFTCLIENT.player.getVelocity().length();
                  double var119 = var26;
                  double var291 = var29 * 2.0;
                  double var253 = 3.0 + var291 + 1.0;
                  if (var119 <= var253) {
                     if (this.isFlag764()) {
                        this.h = true;
                        this.f = 0;
                     } else {
                        double var132 = var26;
                        double var260 = this.config8.getValue().floatValue();
                        if (var132 <= var260) {
                           if (!this.c) {
                              this.c = true;
                              ClientPlayerEntity var139 = MINECRAFTCLIENT.player;
                              MutableText var177 = Text.literal("[AutoMace] Cannot swap elytra off - need a chestplate or free slot.");
                              var139.sendMessage(var177, false);
                           }

                           PlayerEntity var179 = this.playerEntity32;
                           if (this.method566(var179)) {
                              EQUIPTAKEOFFEnum var180 = EQUIPTAKEOFFEnum.LAND;
                              this.setValue1223(var180);
                              return;
                           }
                        }
                     }
                  }

                  AutoMaceTest var126 = this;
                  int var127 = var126.o;
                  short var172 = 300;
                  if (var127 <= var172) {
                     return;
                  }
               } else {
                  label96: {
                     int var182 = this.f + 1;
                     this.f = var182;
                     double var144 = var26;
                     double var270 = this.config8.getValue().floatValue();
                     label76:
                     if (var144 <= var270) {
                        if (MINECRAFTCLIENT.player.isFallFlying()) {
                           if (this.f < 3) {
                              break label76;
                           }

                           AutoMaceTest var152 = this;
                           AutoMaceTest var184 = this;
                           PlayerEntity var185 = var184.playerEntity32;
                           boolean var153 = var152.method566(var185);
                           if (var153) {
                              break label82;
                           }
                        } else {
                           AutoMaceTest var300 = this;
                           AutoMaceTest var306 = this;
                           PlayerEntity var307 = var306.playerEntity32;
                           boolean var301 = var300.method566(var307);
                           if (var301) {
                              break label82;
                           }
                        }

                        AutoMaceTest var302 = this;
                        int var303 = var302.f;
                        byte var308 = 25;
                        if (var303 > var308) {
                           break label102;
                        }
                        break label96;
                     }

                     AutoMaceTest var157 = this;
                     int var158 = var157.f;
                     byte var189 = 25;
                     if (var158 > var189) {
                        break label102;
                     }
                  }

                  AutoMaceTest var298 = this;
                  int var299 = var298.o;
                  short var305 = 300;
                  if (var299 <= var305) {
                     return;
                  }
               }

               if (this.h) {
                  this.execute1225();
               } else {
                  EQUIPTAKEOFFEnum var173 = EQUIPTAKEOFFEnum.LAND;
                  this.setValue1223(var173);
               }

               return;
            }

            this.execute1225();
            return;
         }

         this.h = false;
         this.e = true;
         EQUIPTAKEOFFEnum var188 = EQUIPTAKEOFFEnum.LAND;
         this.setValue1223(var188);
         return;
      }

      this.execute1228();
      if (this.h) {
         this.execute1225();
      } else if (this.o > 40) {
         EQUIPTAKEOFFEnum var191 = EQUIPTAKEOFFEnum.LAND;
         this.setValue1223(var191);
      }
   }

   private void execute1224() {
      this.execute1228();
      if (this.e && this.o >= 1) {
         this.execute1229();
         this.e = false;
      }

      if (!MINECRAFTCLIENT.player.isOnGround() && !MINECRAFTCLIENT.player.isFallFlying() && !this.e) {
         ItemStack var22 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
         Item var50 = Items.ELYTRA;
         if (var22.isOf(var50) && this.o % 5 == 2) {
            SingleplayerManager var27 = Managers.singleplayerManager;
            ClientPlayerEntity var58 = MINECRAFTCLIENT.player;
            Mode var4 = Mode.START_FALL_FLYING;
            ClientCommandC2SPacket var53 = new ClientCommandC2SPacket(var58, var4);
            var27.setValue612(var53);
            MINECRAFTCLIENT.player.startFallFlying();
         }
      }

      label38: {
         if (!MINECRAFTCLIENT.player.isOnGround()) {
            if (this.o <= 400) {
               return;
            }

            AutoMaceTest var35 = this;
            boolean var36 = var35.flag16;
            if (!var36) {
               break label38;
            }
         } else {
            AutoMaceTest var59 = this;
            boolean var60 = var59.flag16;
            if (!var60) {
               break label38;
            }
         }

         this.execute1231();
      }

      if (this.config10.getValue()) {
         this.execute1226();
      } else {
         this.execute1232();
         Object var55 = null;
         this.playerEntity32 = (PlayerEntity)var55;
         this.h = false;
         EQUIPTAKEOFFEnum var57 = EQUIPTAKEOFFEnum.IDLE;
         this.setValue1223(var57);
      }
   }

   private void execute1225() {
      this.execute1229();
      this.h = false;
      EQUIPTAKEOFFEnum var5 = EQUIPTAKEOFFEnum.TAKEOFF;
      this.setValue1223(var5);
   }

   private void execute1226() {
      if (!this.flag) {
         this.flag = true;
         this.execute1228();
         if (MINECRAFTCLIENT.player != null) {
            if (this.h && !MINECRAFTCLIENT.player.isOnGround()) {
               this.execute1229();
               this.h = false;
            }

            this.execute1232();
            this.execute1230();
         }

         this.execute51();
      }
   }

   private void setValue913(String var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var7 = MINECRAFTCLIENT.player;
         MutableText var10 = Text.literal(B + var1);
         var7.sendMessage(var10, false);
      }

      this.execute1226();
   }

   private void method1227(float var1, float var2) {
      float var16 = MathHelper.clamp(var2, -90.0F, 90.0F);
      Manager8 var8 = Managers.manager8;
      float var15 = var16;
      var8.method691("AutoMaceTest", var1, var15);
      this.b = true;
   }

   private void execute1228() {
      if (this.b) {
         Managers.manager8.setValue55("AutoMaceTest");
      }

      if (this.a != null) {
         Manager8 var9 = Managers.manager8;
         Helper40 var15 = this.a;
         boolean var10 = var9.method684(var15);
         Object var16 = null;
         this.a = (Helper40)var16;
      }

      this.b = false;
   }

   private boolean method566(PlayerEntity var1) {
      label31: {
         label30: {
            MaceSpoof var6 = MaceSpoof.getMaceSpoofModule1269();
            if (var6 != null) {
               if (var6.isFlag84()) {
                  SingleplayerManager var14 = Managers.singleplayerManager;
                  PlayerEntity var29 = var1;
                  MinecraftClient var4 = MINECRAFTCLIENT;
                  ClientPlayerEntity var34 = var4.player;
                  boolean var35 = var34.isSneaking();
                  PlayerInteractEntityC2SPacket var30 = PlayerInteractEntityC2SPacket.attack(var29, var35);
                  var14.setValue612(var30);
                  AutoMaceTest var15 = this;
                  Config var16 = var15.config9;
                  Object var17 = var16.getValue();
                  Boolean var18 = (Boolean)var17;
                  boolean var19 = var18;
                  if (!var19) {
                     break label31;
                  }
                  break label30;
               }

               MinecraftClient var10 = MINECRAFTCLIENT;
               ClientPlayerEntity var11 = var10.player;
               ItemStack var12 = var11.getMainHandStack();
               Item var3 = Items.MACE;
               boolean var13 = var12.isOf(var3);
               if (!var13) {
                  return false;
               }
            } else {
               MinecraftClient var38 = MINECRAFTCLIENT;
               ClientPlayerEntity var39 = var38.player;
               ItemStack var40 = var39.getMainHandStack();
               Item var36 = Items.MACE;
               boolean var41 = var40.isOf(var36);
               if (!var41) {
                  return false;
               }
            }

            SingleplayerManager var42 = Managers.singleplayerManager;
            PlayerEntity var48 = var1;
            MinecraftClient var37 = MINECRAFTCLIENT;
            ClientPlayerEntity var50 = var37.player;
            boolean var51 = var50.isSneaking();
            PlayerInteractEntityC2SPacket var49 = PlayerInteractEntityC2SPacket.attack(var48, var51);
            var42.setValue612(var49);
            AutoMaceTest var43 = this;
            Config var44 = var43.config9;
            Object var45 = var44.getValue();
            Boolean var46 = (Boolean)var45;
            boolean var47 = var46;
            if (!var47) {
               break label31;
            }
         }

         SingleplayerManager var20 = Managers.singleplayerManager;
         Hand var5 = Hand.MAIN_HAND;
         HandSwingC2SPacket var31 = new HandSwingC2SPacket(var5);
         var20.setValue612(var31);
      }

      if (this.v.getValue()) {
         Vec3d var33 = var1.getPos();
         this.setValue362(var33);
      }

      return true;
   }

   private void setValue199(int var1) {
      Manager6 var2 = Managers.manager6;
      SlotActionType var5 = SlotActionType.PICKUP;
      int var6 = var2.method629(var1, 0, var5);
      Manager6 var7 = Managers.manager6;
      SlotActionType var15 = SlotActionType.PICKUP;
      int var8 = var7.method629(6, 0, var15);
      Manager6 var9 = Managers.manager6;
      SlotActionType var16 = SlotActionType.PICKUP;
      int var10 = var9.method629(var1, 0, var16);
   }

   private boolean isFlag764() {
      if (!this.isFlag765()) {
         return false;
      }

      ItemStack var9 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
      Item var25 = Items.ELYTRA;
      if (!var9.isOf(var25)) {
         return false;
      }

      int var3 = this.j;
      if (var3 < 0) {
         var3 = this.method77();
      }

      if (var3 < 0) {
         var3 = this.method396();
      }

      if (var3 < 0) {
         return false;
      }

      int var26 = var3;
      this.setValue199(var26);
      int var27 = var3;
      this.g = var27;
      return true;
   }

   private void execute1229() {
      if (this.isFlag765()) {
         ItemStack var10 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
         Item var26 = Items.ELYTRA;
         if (!var10.isOf(var26)) {
            int var4;
            label25: {
               var4 = this.g;
               int var5;
               if (var4 >= 0) {
                  PlayerInventory var17 = MINECRAFTCLIENT.player.getInventory();
                  int var3 = var4;
                  int var28 = this.method851(var3);
                  ItemStack var18 = var17.getStack(var28);
                  Item var29 = Items.ELYTRA;
                  if (var18.isOf(var29)) {
                     break label25;
                  }

                  AutoMaceTest var20 = this;
                  Item var30 = Items.ELYTRA;
                  int var21 = var20.method906(var30);
                  var5 = var21;
                  int var22 = var5;
                  if (var22 < 0) {
                     return;
                  }
               } else {
                  AutoMaceTest var33 = this;
                  Item var36 = Items.ELYTRA;
                  int var34 = var33.method906(var36);
                  var5 = var34;
                  int var35 = var5;
                  if (var35 < 0) {
                     return;
                  }
               }

               int var31 = var5;
               var4 = this.method626(var31);
            }

            int var32 = var4;
            this.setValue199(var32);
         }
      }
   }

   private void execute1230() {
      if (!this.i) {
         if (!this.k) {
            return;
         }

         AutoMaceTest var6 = this;
         boolean var7 = var6.isFlag765();
         if (!var7) {
            return;
         }
      } else {
         AutoMaceTest var8 = this;
         boolean var9 = var8.isFlag765();
         if (!var9) {
            return;
         }
      }

      if (!MINECRAFTCLIENT.player.isOnGround()) {
         this.flag16 = true;
      } else {
         this.execute1231();
      }
   }

   private void execute1231() {
      if (!this.i) {
         if (!this.k) {
            this.flag16 = false;
            return;
         }

         AutoMaceTest var10 = this;
         boolean var11 = var10.isFlag765();
         if (!var11) {
            return;
         }
      } else {
         AutoMaceTest var50 = this;
         boolean var51 = var50.isFlag765();
         if (!var51) {
            return;
         }
      }

      ItemStack var15 = MINECRAFTCLIENT.player.getInventory().getArmorStack(2);
      Item var38 = Items.ELYTRA;
      boolean var4 = var15.isOf(var38);
      if (this.i) {
         if (!var4) {
            Item var46 = Items.ELYTRA;
            int var49 = this.method906(var46);
            if (var49 >= 0) {
               int var3 = var49;
               int var48 = this.method626(var3);
               this.setValue199(var48);
            }
         }
      } else if (var4 && this.j >= 0) {
         int var45 = this.j;
         this.setValue199(var45);
      } else if (var4) {
         int var5 = this.method396();
         if (var5 >= 0) {
            int var39 = var5;
            this.setValue199(var39);
         }
      }

      this.k = false;
      this.j = -1;
      this.g = -1;
      this.flag16 = false;
   }

   private void execute1232() {
      if (this.d >= 0 && MINECRAFTCLIENT.player != null) {
         Manager6 var6 = Managers.manager6;
         int var8 = this.d;
         var6.setValue624(var8);
         this.d = -1;
      }
   }

   private int method77() {
      int var5 = 0;

      while (var5 < 36) {
         PlayerInventory var11 = MINECRAFTCLIENT.player.getInventory();
         int var21 = var5;
         ItemStack var6 = var11.getStack(var21);
         if (!var6.isEmpty()) {
            if (var6.getItem().toString().endsWith("_chestplate")) {
               int var24 = var5;
               return this.method626(var24);
            }

            var5++;
         } else {
            var5++;
         }
      }

      return -1;
   }

   private int method396() {
      for (int var3 = 9; var3 <= 35; var3++) {
         PlayerInventory var7 = MINECRAFTCLIENT.player.getInventory();
         int var21 = var3;
         if (var7.getStack(var21).isEmpty()) {
            return var3;
         }
      }

      for (int var25 = 0; var25 <= 8; var25++) {
         PlayerInventory var15 = MINECRAFTCLIENT.player.getInventory();
         int var23 = var25;
         if (var15.getStack(var23).isEmpty()) {
            return var25 + 36;
         }
      }

      return -1;
   }

   private int method626(int var1) {
      int var5;
      if (var1 < 9) {
         var5 = var1 + 36;
      } else {
         var5 = var1;
      }

      return var5;
   }

   private int method851(int var1) {
      int var6;
      if (var1 >= 36) {
         if (var1 <= 44) {
            var6 = var1 - 36;
         } else {
            var6 = var1;
         }
      } else {
         var6 = var1;
      }

      return var6;
   }

   private boolean isFlag765() {
      boolean var5;
      if (MINECRAFTCLIENT.interactionManager != null) {
         if (MINECRAFTCLIENT.currentScreen == null) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   private void execute1233() {
      if (this.playerEntity32 != null) {
         if (!this.playerEntity32.isAlive()) {
            AutoMaceTest var9 = this;
            AutoMaceTest var2 = this;
            AutoMaceTest var3 = this;
            Config var39 = var3.config6;
            Object var40 = var39.getValue();
            Float var41 = (Float)var40;
            float var42 = var41;
            double var43 = var42;
            PlayerEntity var27 = var2.method751(var43);
            var9.playerEntity32 = var27;
         }
      } else {
         AutoMaceTest var47 = this;
         AutoMaceTest var45 = this;
         AutoMaceTest var46 = this;
         Config var49 = var46.config6;
         Object var50 = var49.getValue();
         Float var51 = (Float)var50;
         float var52 = var51;
         double var53 = var52;
         PlayerEntity var48 = var45.method751(var53);
         var47.playerEntity32 = var48;
      }

      if (this.playerEntity32 == null) {
         this.execute1240();
         this.execute1238();
         this.flag19 = true;
         this.flag30 = false;
      } else {
         if (!this.flag30) {
            float var30 = MINECRAFTCLIENT.player.getYaw();
            this.floatVal = var30;
            float var33 = MINECRAFTCLIENT.player.getPitch();
            this.floatVal31 = var33;
            this.flag30 = true;
         }

         ElytraFly var4 = ElytraFly.getElytraFlyModule1374();
         if (var4 != null) {
            if (this.flag19) {
               ElytraFly var35 = var4;
               this.setValue1234(var35);
            } else {
               ElytraFly var36 = var4;
               this.setValue1235(var36);
            }
         }
      }
   }

   private void setValue1234(ElytraFly var1) {
      this.execute1240();
      double var19 = MINECRAFTCLIENT.player.getY();
      double var119 = this.playerEntity32.getY();
      double var23 = var19 - var119;
      double var126 = this.config7.getValue().floatValue();
      if (var23 >= var126) {
         this.flag19 = false;
         this.intVal23 = 0;
         this.intVal26 = 0;
      } else if (this.method1236(var1)) {
         Vec3d var8 = this.playerEntity32.getBoundingBox().getCenter();
         Vec3d var37 = MINECRAFTCLIENT.player.getEyePos();
         Vec3d var100 = var8;
         float var10 = Helper109.method1953(var37, var100)[0] + 180.0F;
         float var11 = this.config12.getValue();
         if (this.intVal27 > 0) {
            int var104 = this.intVal27 - 1;
            this.intVal27 = var104;
            var11 = -85.0F;
         }

         boolean var12 = this.config13.getValue();
         boolean var62;
         if (MINECRAFTCLIENT.player.getVelocity().horizontalLengthSquared() < 0.0025) {
            var62 = true;
         } else {
            var62 = false;
         }

         boolean var13 = var62;
         float[] var96;
         if (var12) {
            if (!var13) {
               float var105 = var10;
               float var131 = var11;
               var96 = this.method1245(var105, var131);
            } else {
               var96 = null;
            }
         } else {
            var96 = null;
         }

         float[] var14 = var96;
         if (var14 != null) {
            this.intVal26 = 0;
            float var117 = var14[0];
            float var141 = var14[1];
            this.method1242(var117, var141);
            if (MINECRAFTCLIENT.player.isFallFlying()) {
               var1.execute60();
            }
         } else {
            boolean var89;
            if (var12) {
               if (this.isFlag767()) {
                  var89 = true;
               } else {
                  var89 = false;
               }
            } else {
               var89 = false;
            }

            boolean var15 = var89;
            boolean var88;
            if (var12) {
               if (!this.getBoolean814()) {
                  if (var13) {
                     var88 = true;
                  } else {
                     var88 = false;
                  }
               } else {
                  var88 = true;
               }
            } else {
               var88 = false;
            }

            boolean var16 = var88;
            AutoMaceTest var74 = this;
            int var114;
            if (!var15) {
               if (var16) {
                  AutoMaceTest var112 = this;
                  int var113 = var112.intVal26;
                  byte var138 = 1;
                  var114 = var113 + var138;
               } else {
                  var114 = 0;
               }
            } else {
               AutoMaceTest var149 = this;
               int var150 = var149.intVal26;
               byte var156 = 1;
               var114 = var150 + var156;
            }

            var74.intVal26 = var114;
            if (!var15) {
               if (this.intVal26 > 20) {
                  float var85 = -15.0F;
                  var11 = var85;
                  float var86 = var10;
                  float var110 = 90.0F;
                  AutoMaceTest var133 = this;
                  int var134 = var133.intVal26;
                  byte var5 = 20;
                  int var135 = var134 / var5;
                  byte var142 = 4;
                  int var136 = var135 % var142;
                  float var137 = var136;
                  float var111 = var110 * var137;
                  float var87 = var86 + var111;
                  var10 = var87;
               } else if (var16) {
                  var11 = -85.0F;
               }
            } else {
               float var144 = -15.0F;
               var11 = var144;
               float var145 = var10;
               float var147 = 90.0F;
               AutoMaceTest var151 = this;
               int var152 = var151.intVal26;
               byte var143 = 20;
               int var153 = var152 / var143;
               byte var157 = 4;
               int var154 = var153 % var157;
               float var155 = var154;
               float var148 = var147 * var155;
               float var146 = var145 + var148;
               var10 = var146;
            }

            float var109 = var10;
            float var132 = var11;
            this.method1242(var109, var132);
            if (MINECRAFTCLIENT.player.isFallFlying()) {
               var1.execute60();
            }
         }
      }
   }

   private void setValue1235(ElytraFly var1) {
      Vec3d var7 = this.playerEntity32.getBoundingBox().getCenter();
      Vec3d var201;
      if (this.x.getValue()) {
         Vec3d var34 = var7;
         Vec3d var205 = this.playerEntity32.getVelocity().multiply(4.0);
         var201 = var34.add(var205);
      } else {
         var201 = var7;
      }

      Vec3d var8 = var201;
      Vec3d var37 = MINECRAFTCLIENT.player.getEyePos();
      Vec3d var206 = var8;
      float[] var9 = Helper109.method1953(var37, var206);
      float var10 = var9[0];
      float var11 = var9[1];
      if (!this.flag20) {
         label116: {
            label132: {
               double var47 = MINECRAFTCLIENT.player.getY();
               double var263 = this.playerEntity32.getY();
               double var12 = var47 - var263;
               double var15 = this.config8.getValue().floatValue() + 3.0;
               double var62 = MINECRAFTCLIENT.player.getX();
               double var268 = var7.x;
               double var64 = var62 - var268;
               double var272 = MINECRAFTCLIENT.player.getZ();
               double var316 = var7.z;
               double var274 = var272 - var316;
               double var19 = Math.hypot(var64, var274);
               double var21 = this.config8.getValue().floatValue() * 1.5;
               if (var12 < 1.0) {
                  double var80 = var19;
                  double var280 = var21;
                  if (var80 > var280) {
                     this.flag19 = true;
                     return;
                  }

                  double var84 = var12;
                  double var282 = var15;
                  double var334;
                  int var86 = (var334 = var84 - var282) == 0.0 ? 0 : (var334 < 0.0 ? -1 : 1);
                  if (var86 > 0) {
                     break label132;
                  }
               } else {
                  double var323 = var12;
                  double var333 = var15;
                  double var335;
                  int var324 = (var335 = var323 - var333) == 0.0 ? 0 : (var335 < 0.0 ? -1 : 1);
                  if (var324 > 0) {
                     break label132;
                  }
               }

               double var87 = var19;
               double var284 = var21;
               if (!(var87 > var284)) {
                  this.execute1239();
                  this.intVal23 = 0;
                  double var214 = MINECRAFTCLIENT.player.fallDistance;
                  this.doubleVal = var214;
                  this.doubleVal24 = -1.0;
                  return;
               }

               AutoMaceTest var94 = this;
               ElytraFly var218 = var1;
               boolean var95 = var94.method1236(var218);
               if (!var95) {
                  return;
               }
               break label116;
            }

            AutoMaceTest var325 = this;
            ElytraFly var331 = var1;
            boolean var326 = var325.method1236(var331);
            if (!var326) {
               return;
            }
         }

         boolean var200;
         if (MINECRAFTCLIENT.player.getVelocity().horizontalLengthSquared() < 0.0025) {
            var200 = true;
         } else {
            var200 = false;
         }

         boolean var23 = var200;
         float[] var136;
         if (this.config13.getValue()) {
            if (!var23) {
               float var219 = var10;
               float var288 = var11;
               var136 = this.method1245(var219, var288);
            } else {
               var136 = null;
            }
         } else {
            var136 = null;
         }

         float[] var24 = var136;
         if (var24 != null) {
            this.intVal26 = 0;
            float var229 = var24[0];
            float var293 = var24[1];
            this.method1242(var229, var293);
            if (MINECRAFTCLIENT.player.isFallFlying()) {
               var1.execute60();
            }
         } else {
            boolean var118;
            if (this.config13.getValue()) {
               if (!this.getBoolean814()) {
                  if (var23) {
                     var118 = true;
                  } else {
                     var118 = false;
                  }
               } else {
                  var118 = true;
               }
            } else {
               var118 = false;
            }

            if (var118) {
               int var223 = this.intVal26 + 1;
               this.intVal26 = var223;
               if (var223 > 20) {
                  this.flag19 = true;
                  return;
               }

               float var202;
               if (var11 < 0.0F) {
                  var202 = -85.0F;
               } else {
                  var202 = 85.0F;
               }

               var11 = var202;
            } else {
               this.intVal26 = 0;
            }

            float var221 = var10;
            float var289 = var11;
            this.method1242(var221, var289);
            if (MINECRAFTCLIENT.player.isFallFlying()) {
               var1.execute60();
            }
         }
      } else {
         label134: {
            Vec3d var321 = MINECRAFTCLIENT.player.getEyePos();
            Vec3d var140 = var321;
            Box var232 = this.playerEntity32.getBoundingBox();
            Vec3d var14 = method1126(var140, var232);
            Vec3d var142 = var321;
            Vec3d var233 = var14;
            float[] var322 = Helper109.method1953(var142, var233);
            float var145 = var322[0];
            float var236 = var322[1];
            Helper110.method755(var145, var236);
            int var238 = this.intVal23 + 1;
            this.intVal23 = var238;
            Vec3d var147 = var321;
            Vec3d var239 = var14;
            double var17 = var147.distanceTo(var239);
            if (this.intVal23 >= 3) {
               double var152 = var17;
               double var301 = this.config8.getValue().floatValue();
               if (var152 <= var301 && MINECRAFTCLIENT.player.fallDistance >= 1.5F) {
                  PlayerEntity var243 = this.playerEntity32;
                  this.setValue1241(var243);
                  this.execute1243();
                  this.execute1240();
                  this.intVal27 = 10;
                  SingleplayerManager var163 = Managers.singleplayerManager;
                  ClientPlayerEntity var315 = MINECRAFTCLIENT.player;
                  Mode var318 = Mode.START_FALL_FLYING;
                  ClientCommandC2SPacket var245 = new ClientCommandC2SPacket(var315, var318);
                  var163.setValue612(var245);
                  MINECRAFTCLIENT.player.startFallFlying();
                  var1.setValue416(true);
                  this.flag19 = true;
                  this.flag25 = false;
                  if (this.config10.getValue()) {
                     this.execute51();
                     return;
                  }

                  return;
               }

               MinecraftClient var175 = MINECRAFTCLIENT;
               ClientPlayerEntity var176 = var175.player;
               boolean var177 = var176.isOnGround();
               if (var177) {
                  break label134;
               }
            } else {
               MinecraftClient var327 = MINECRAFTCLIENT;
               ClientPlayerEntity var328 = var327.player;
               boolean var329 = var328.isOnGround();
               if (var329) {
                  break label134;
               }
            }

            double var182 = MINECRAFTCLIENT.player.fallDistance + 0.01F;
            double var304 = this.doubleVal;
            if (var182 < var304) {
               this.execute1240();
               this.flag19 = true;
               return;
            }

            double var253 = MINECRAFTCLIENT.player.fallDistance;
            this.doubleVal = var253;
            if (this.doubleVal24 >= 0.0) {
               double var190 = var17;
               double var311 = this.doubleVal24 + 0.05;
               if (var190 > var311) {
                  this.execute1240();
                  this.doubleVal24 = -1.0;
                  return;
               }

               AutoMaceTest var330 = this;
               double var332 = var17;
               var330.doubleVal24 = var332;
               return;
            }

            AutoMaceTest var195 = this;
            double var257 = var17;
            var195.doubleVal24 = var257;
            return;
         }

         this.execute1240();
         this.flag19 = true;
      }
   }

   private boolean method1236(ElytraFly var1) {
      if (MINECRAFTCLIENT.player.isOnGround()) {
         Vec3d var10 = MINECRAFTCLIENT.player.getVelocity();
         if (var10.y < 0.42) {
            ClientPlayerEntity var21 = MINECRAFTCLIENT.player;
            double var63 = var10.x;
            double var88 = var10.z;
            var21.setVelocity(var63, 0.45, var88);
         }

         this.flag25 = true;
         return false;
      } else if (this.flag25) {
         this.flag25 = false;
         this.execute1237();
         this.intVal29 = 0;
         ClientPlayerEntity var30 = MINECRAFTCLIENT.player;
         EquipmentSlot var68 = EquipmentSlot.CHEST;
         ItemStack var31 = var30.getEquippedStack(var68);
         Item var69 = Items.ELYTRA;
         if (!var31.isOf(var69)) {
            this.flag25 = true;
            return false;
         } else {
            SingleplayerManager var33 = Managers.singleplayerManager;
            ClientPlayerEntity var84 = MINECRAFTCLIENT.player;
            Mode var8 = Mode.START_FALL_FLYING;
            ClientCommandC2SPacket var70 = new ClientCommandC2SPacket(var84, var8);
            var33.setValue612(var70);
            MINECRAFTCLIENT.player.startFallFlying();
            var1.setValue416(true);
            return false;
         }
      } else {
         if (this.y.getValue() && !this.flag20 && !MINECRAFTCLIENT.player.isOnGround()) {
            int var74 = this.intVal29 + 1;
            this.intVal29 = var74;
            if (var74 >= 2) {
               this.intVal29 = 0;
               ElytraFly var52 = var1;
               boolean var81;
               if (!var1.isFlag415()) {
                  var81 = true;
               } else {
                  var81 = false;
               }

               var52.setValue416(var81);
            }
         }

         if (!MINECRAFTCLIENT.player.isFallFlying()) {
            this.execute1237();
            SingleplayerManager var57 = Managers.singleplayerManager;
            ClientPlayerEntity var86 = MINECRAFTCLIENT.player;
            Mode var87 = Mode.START_FALL_FLYING;
            ClientCommandC2SPacket var79 = new ClientCommandC2SPacket(var86, var87);
            var57.setValue612(var79);
            MINECRAFTCLIENT.player.startFallFlying();
            var1.setValue416(true);
            return false;
         } else {
            return true;
         }
      }
   }

   private void execute1237() {
      if (!this.y.getValue()) {
         ClientPlayerEntity var11 = MINECRAFTCLIENT.player;
         EquipmentSlot var2 = EquipmentSlot.CHEST;
         ItemStack var12 = var11.getEquippedStack(var2);
         Item var29 = Items.ELYTRA;
         if (!var12.isOf(var29)) {
            Item var30 = Items.ELYTRA;
            int var4 = this.method906(var30);
            if (var4 >= 0) {
               if (this.intVal22 == -1) {
                  ClientPlayerEntity var20 = MINECRAFTCLIENT.player;
                  EquipmentSlot var32 = EquipmentSlot.CHEST;
                  if (!var20.getEquippedStack(var32).isEmpty()) {
                     int var5 = this.method398();
                     if (var5 >= 0) {
                        int var33 = var5;
                        this.method203(var33, 6);
                        int var34 = var5;
                        this.intVal22 = var34;
                     }
                  }
               }

               int var35 = var4;
               this.method203(var35, 6);
            }
         }
      }
   }

   private void execute1238() {
      if (this.intVal22 >= 0) {
         int var7 = this.intVal22;
         this.method203(var7, 6);
         this.intVal22 = -1;
      }
   }

   private void execute1239() {
      if (!this.flag20) {
         if (this.y.getValue()) {
            this.flag20 = true;
         } else {
            ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
            EquipmentSlot var2 = EquipmentSlot.CHEST;
            ItemStack var13 = var12.getEquippedStack(var2);
            Item var22 = Items.ELYTRA;
            if (var13.isOf(var22)) {
               int var4 = this.method398();
               if (var4 >= 0) {
                  int var23 = var4;
                  this.method203(var23, 6);
                  int var24 = var4;
                  this.intVal21 = var24;
                  this.flag20 = true;
               }
            }
         }
      }
   }

   private void execute1240() {
      if (this.flag20) {
         if (this.intVal21 >= 0) {
            int var10 = this.intVal21;
            this.method203(var10, 6);
         }

         this.flag20 = false;
         this.intVal21 = -1;
      }
   }

   private void method203(int var1, int var2) {
      if (var1 < 9) {
         Manager6 var17 = Managers.manager6;
         SlotActionType var30 = SlotActionType.SWAP;
         int var18 = var17.method629(var2, var1, var30);
      } else {
         int var16;
         if (var1 < 9) {
            var16 = var1 + 36;
         } else {
            var16 = var1;
         }

         int var7 = var16;
         Manager6 var9 = Managers.manager6;
         int var20 = var7;
         SlotActionType var6 = SlotActionType.PICKUP;
         int var10 = var9.method629(var20, 0, var6);
         Manager6 var11 = Managers.manager6;
         SlotActionType var28 = SlotActionType.PICKUP;
         int var12 = var11.method629(var2, 0, var28);
         Manager6 var13 = Managers.manager6;
         int var22 = var7;
         SlotActionType var29 = SlotActionType.PICKUP;
         int var14 = var13.method629(var22, 0, var29);
      }
   }

   private void setValue1241(PlayerEntity var1) {
      label31: {
         label30: {
            MaceSpoof var6 = MaceSpoof.getMaceSpoofModule1269();
            if (var6 != null) {
               if (var6.isFlag84()) {
                  SingleplayerManager var14 = Managers.singleplayerManager;
                  PlayerEntity var31 = var1;
                  MinecraftClient var4 = MINECRAFTCLIENT;
                  ClientPlayerEntity var37 = var4.player;
                  boolean var38 = var37.isSneaking();
                  PlayerInteractEntityC2SPacket var32 = PlayerInteractEntityC2SPacket.attack(var31, var38);
                  var14.setValue612(var32);
                  MinecraftClient var15 = MINECRAFTCLIENT;
                  ClientPlayerEntity var16 = var15.player;
                  var16.resetLastAttackedTicks();
                  AutoMaceTest var17 = this;
                  Config var18 = var17.config9;
                  Object var19 = var18.getValue();
                  Boolean var20 = (Boolean)var19;
                  boolean var21 = var20;
                  if (!var21) {
                     break label31;
                  }
                  break label30;
               }

               MinecraftClient var10 = MINECRAFTCLIENT;
               ClientPlayerEntity var11 = var10.player;
               ItemStack var12 = var11.getMainHandStack();
               Item var3 = Items.MACE;
               boolean var13 = var12.isOf(var3);
               if (!var13) {
                  return;
               }
            } else {
               MinecraftClient var41 = MINECRAFTCLIENT;
               ClientPlayerEntity var42 = var41.player;
               ItemStack var43 = var42.getMainHandStack();
               Item var39 = Items.MACE;
               boolean var44 = var43.isOf(var39);
               if (!var44) {
                  return;
               }
            }

            SingleplayerManager var45 = Managers.singleplayerManager;
            PlayerEntity var53 = var1;
            MinecraftClient var40 = MINECRAFTCLIENT;
            ClientPlayerEntity var55 = var40.player;
            boolean var56 = var55.isSneaking();
            PlayerInteractEntityC2SPacket var54 = PlayerInteractEntityC2SPacket.attack(var53, var56);
            var45.setValue612(var54);
            MinecraftClient var46 = MINECRAFTCLIENT;
            ClientPlayerEntity var47 = var46.player;
            var47.resetLastAttackedTicks();
            AutoMaceTest var48 = this;
            Config var49 = var48.config9;
            Object var50 = var49.getValue();
            Boolean var51 = (Boolean)var50;
            boolean var52 = var51;
            if (!var52) {
               break label31;
            }
         }

         ClientPlayerEntity var23 = MINECRAFTCLIENT.player;
         Hand var33 = Hand.MAIN_HAND;
         var23.swingHand(var33);
         SingleplayerManager var24 = Managers.singleplayerManager;
         Hand var5 = Hand.MAIN_HAND;
         HandSwingC2SPacket var34 = new HandSwingC2SPacket(var5);
         var24.setValue612(var34);
      }

      if (this.v.getValue()) {
         Vec3d var36 = var1.getPos();
         this.setValue362(var36);
      }
   }

   private void method1242(float var1, float var2) {
      Managers.manager8.method691("AutoMaceTest", var1, var2);
      MINECRAFTCLIENT.player.setBodyYaw(var1);
      MINECRAFTCLIENT.player.setHeadYaw(var1);
   }

   private void execute1243() {
      Managers.manager8.setValue55("AutoMaceTest");
   }

   private boolean getBoolean814() {
      Vec3d var13 = MINECRAFTCLIENT.player.getVelocity();
      if (var13.lengthSquared() < 1.0E-4) {
         return false;
      }

      Vec3d var27 = MINECRAFTCLIENT.player.getPos();
      double var58 = MINECRAFTCLIENT.player.getHeight() * 0.5;
      Vec3d var14 = var27.add(0.0, var58, 0.0);
      double var50 = var13.length() * 6.0;
      double var15 = Math.max(3.0, var50);
      Vec3d var33 = var14;
      Vec3d var43 = var13.normalize();
      double var52 = var15;
      Vec3d var44 = var43.multiply(var52);
      Vec3d var17 = var33.add(var44);
      ClientWorld var36 = MINECRAFTCLIENT.world;
      Vec3d var60 = var14;
      Vec3d var61 = var17;
      ShapeType var64 = ShapeType.COLLIDER;
      FluidHandling var11 = FluidHandling.NONE;
      ClientPlayerEntity var65 = MINECRAFTCLIENT.player;
      RaycastContext var45 = new RaycastContext(var60, var61, var64, var11, var65);
      Type var39 = var36.raycast(var45).getType();
      Type var46 = Type.BLOCK;
      boolean var41;
      if (var39 == var46) {
         var41 = true;
      } else {
         var41 = false;
      }

      return var41;
   }

   private boolean isFlag767() {
      Vec3d var16 = MINECRAFTCLIENT.player.getPos();
      double var28 = MINECRAFTCLIENT.player.getHeight();
      Vec3d var13 = var16.add(0.0, var28, 0.0);
      ClientWorld var19 = MINECRAFTCLIENT.world;
      Vec3d var30 = var13;
      Vec3d var31 = var13.add(0.0, 5.0, 0.0);
      ShapeType var34 = ShapeType.COLLIDER;
      FluidHandling var8 = FluidHandling.NONE;
      ClientPlayerEntity var36 = MINECRAFTCLIENT.player;
      RaycastContext var24 = new RaycastContext(var30, var31, var34, var8, var36);
      Type var22 = var19.raycast(var24).getType();
      Type var25 = Type.BLOCK;
      boolean var23;
      if (var22 == var25) {
         var23 = true;
      } else {
         var23 = false;
      }

      return var23;
   }

   private double method1244(float var1, float var2, double var3) {
      double var18 = Math.toRadians(var1);
      double var20 = Math.toRadians(var2);
      double var22 = Math.cos(var20);
      double var61 = -Math.sin(var18);
      double var9 = var22;
      double var63 = var61 * var9;
      double var76 = -Math.sin(var20);
      double var85 = Math.cos(var18);
      double var16 = var22;
      double var87 = var85 * var16;
      Vec3d var40 = new Vec3d(var63, var76, var87);
      Vec3d var24 = var40;
      Vec3d var43 = MINECRAFTCLIENT.player.getPos();
      double var69 = MINECRAFTCLIENT.player.getHeight() * 0.5;
      Vec3d var25 = var43.add(0.0, var69, 0.0);
      ClientWorld var46 = MINECRAFTCLIENT.world;
      Vec3d var71 = var25;
      Vec3d var78 = var25;
      Vec3d var83 = var24.multiply(var3);
      Vec3d var79 = var78.add(var83);
      ShapeType var84 = ShapeType.COLLIDER;
      FluidHandling var91 = FluidHandling.NONE;
      ClientPlayerEntity var92 = MINECRAFTCLIENT.player;
      RaycastContext var56 = new RaycastContext(var71, var79, var84, var91, var92);
      BlockHitResult var26 = var46.raycast(var56);
      Type var49 = var26.getType();
      Type var57 = Type.BLOCK;
      double var52;
      if (var49 == var57) {
         Vec3d var51 = var26.getPos();
         Vec3d var58 = var25;
         var52 = var51.distanceTo(var58);
      } else {
         var52 = var3;
      }

      return var52;
   }

   private float[] method1245(float var1, float var2) {
      int var13 = this.config14.getValue().intValue();
      double var84 = var13;
      double var14 = 8.0 / var84;
      boolean var16 = false;
      int var17 = 1;

      AutoMaceTest var57;
      double var77;
      double var125;
      label30: {
         double var123;
         while (true) {
            int var31 = var17;
            int var4 = var13;
            if (var31 <= var4) {
               double var66 = this.doubleVal28;
               double var98 = var17;
               double var68 = var66 * var98;
               double var101 = var13;
               float var72 = (float)(var68 / var101);
               float var18 = var2 - var72;
               double var34 = var14;
               double var87 = var17;
               double var19 = var34 * var87;
               float var89 = var18;
               double var103 = var19;
               double var39 = this.method1244(var1, var89, var103);
               double var92 = var19 - 0.001;
               if (!(var39 < var92)) {
                  var17++;
                  continue;
               }

               var16 = true;
               AutoMaceTest var43 = this;
               Config var44 = var43.config15;
               Object var45 = var44.getValue();
               Float var46 = (Float)var45;
               float var47 = var46;
               double var48 = var47;
               var123 = var48;
               AutoMaceTest var50 = this;
               Config var51 = var50.z;
               Object var52 = var51.getValue();
               Float var53 = (Float)var52;
               float var54 = var53;
               double var55 = var54;
               var125 = var55;
               var57 = this;
               boolean var74 = var16;
               if (var74) {
                  break;
               }
            } else {
               AutoMaceTest var127 = this;
               Config var128 = var127.config15;
               Object var129 = var128.getValue();
               Float var130 = (Float)var129;
               float var131 = var130;
               double var132 = var131;
               var123 = var132;
               AutoMaceTest var133 = this;
               Config var134 = var133.z;
               Object var135 = var134.getValue();
               Float var136 = (Float)var135;
               float var137 = var136;
               double var138 = var137;
               var125 = var138;
               var57 = this;
               boolean var140 = var16;
               if (var140) {
                  break;
               }
            }

            double var106 = this.doubleVal28;
            double var121 = var123 * 0.5;
            double var108 = var106 - var121;
            var77 = Math.max(0.0, var108);
            break label30;
         }

         double var80 = this.doubleVal28;
         double var113 = var123;
         double var82 = var80 + var113;
         double var115 = var125;
         var77 = Math.min(var82, var115);
      }

      var57.doubleVal28 = var77;
      float[] var64;
      if (var16) {
         double var60 = this.doubleVal28;
         double var94 = var125;
         if (var60 < var94) {
            byte var63 = 2;
            var64 = new float[var63];
            byte var96 = 0;
            float var110 = var1;
            var64[var96] = var110;
            byte var97 = 1;
            float var111 = var2;
            AutoMaceTest var117 = this;
            double var118 = var117.doubleVal28;
            float var120 = (float)var118;
            float var112 = var111 - var120;
            var64[var97] = var112;
         } else {
            var64 = null;
         }
      } else {
         byte var139 = 2;
         var64 = new float[var139];
         byte var141 = 0;
         float var143 = var1;
         var64[var141] = var143;
         byte var142 = 1;
         float var144 = var2;
         AutoMaceTest var146 = this;
         double var147 = var146.doubleVal28;
         float var148 = (float)var147;
         float var145 = var144 - var148;
         var64[var142] = var145;
      }

      return var64;
   }

   private void setValue362(Vec3d var1) {
      if (this.list.size() >= 8) {
         Object var26 = this.list.remove(0);
      }

      long var17 = System.currentTimeMillis();
      float var19 = this.u.getValue();
      float var20 = this.t.getValue();
      double var47 = var1.x;
      double var53 = var1.y + 0.02;
      double var64 = var1.z;
      float var13 = var19;
      float var14 = var20;
      long var15 = var17;
      Helper56 var39 = new Helper56(var47, var53, var64, var13, var14, var15);
      Helper56 var21 = var39;
      Helper56 var40 = var21;
      long var5 = var17;
      double var57 = var1.x * 31.0;
      double var67 = var1.z;
      long var61 = Double.doubleToLongBits(var57 + var67);
      long var49 = var5 ^ var61;
      Random var45 = new Random(var49);
      method1246(var40, var45);
      List var42 = this.list;
      Helper56 var46 = var21;
      boolean var43 = var42.add(var46);
   }

   private static void method1246(Helper56 var0, Random var1) {
      int var34 = var1.nextInt(5);
      int var18 = 8 + var34;
      int var19 = 0;

      while (true) {
         int var24 = var19;
         int var35 = var18;
         if (var24 >= var35) {
            return;
         }

         double var26 = var19;
         double var40 = var1.nextDouble() * 0.6;
         double var28 = var26 + var40;
         double var49 = var18;
         double var44 = 6.283185307179586 / var49;
         double var20 = var28 * var44;
         List var33 = var0.list;
         double var7 = var20;
         double var54 = var0.floatVal;
         double var63 = var1.nextDouble() * 0.25;
         double var58 = 0.75 + var63;
         double var56 = var54 * var58;
         method1247(var33, var1, 0.0, 0.0, var7, 0.0, var56, 1.0F, 0);
         var19++;
      }
   }

   private static void method1247(List<Helper57> var0, Random var1, double var2, double var4, double var6, double var8, double var10, float var12, int var13) {
      double var14 = var8;
      double var17 = var10;
      double var192;
      int var54 = (var192 = var14 - var17) == 0.0 ? 0 : (var192 < 0.0 ? -1 : 1);
      if (var54 < 0) {
         do {
            double var103 = var1.nextDouble() * 0.3;
            double var44 = 0.25 + var103;
            double var59 = var6;
            double var110 = (var1.nextDouble() - 0.5) * 0.7;
            var6 = var59 + var110;
            double var63 = var2;
            double var114 = Math.cos(var6);
            double var140 = var44;
            double var116 = var114 * var140;
            double var46 = var63 + var116;
            double var67 = var4;
            double var120 = Math.sin(var6);
            double var142 = var44;
            double var122 = var120 * var142;
            double var48 = var67 + var122;
            double var19 = var2;
            double var23 = var4;
            double var27 = var46;
            double var31 = var48;
            double var35 = var2;
            double var38 = var4;
            double var172 = Math.hypot(var35, var38);
            double var180 = var46;
            double var42 = var48;
            double var182 = Math.hypot(var180, var42);
            float var188 = var12;
            Helper57 var16 = new Helper57(var19, var23, var27, var31, var172, var182, var188);
            boolean var72 = var0.add(var16);
            if (var13 < 2 && var1.nextDouble() < 0.28) {
               double var95;
               if (var1.nextBoolean()) {
                  var95 = 1.0;
               } else {
                  var95 = -1.0;
               }

               double var50 = var95;
               double var126 = var8;
               double var144 = var44;
               double var128 = var126 + var144;
               double var25 = var8;
               double var150 = (var10 - var25) * 0.45;
               double var130 = var128 + var150;
               double var52 = Math.min(var10, var130);
               double var132 = var46;
               double var152 = var48;
               double var156 = var6;
               double var29 = var50;
               double var176 = var1.nextDouble() * 0.5;
               double var166 = 0.6 + var176;
               double var160 = var29 * var166;
               double var158 = var156 + var160;
               double var162 = var8;
               double var168 = var44;
               double var164 = var162 + var168;
               double var170 = var52;
               float var179 = var12 * 0.6F;
               int var186 = var13 + 1;
               method1247(var0, var1, var132, var152, var158, var164, var170, var179, var186);
            }

            var2 = var46;
            var4 = var48;
            double var89 = var8;
            double var134 = var44;
            var8 = var89 + var134;
            var12 *= 0.97F;
            var14 = var8;
            var17 = var10;
            double var193;
            var54 = (var193 = var14 - var17) == 0.0 ? 0 : (var193 < 0.0 ? -1 : 1);
         } while (var54 < 0);
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent3(GameRendererRenderWorldEvent3 var1) {
      if (this.w.getValue()) {
         if (MINECRAFTCLIENT.player != null) {
            MatrixStack var11 = var1.getMatrixStack135();
            PlayerEntity var12 = this.playerEntity32;
            float var13 = 1.0F;
            Object var52 = this.config2.getValue();
            VANILLAB2TEnum var3 = VANILLAB2TEnum.B2T;
            if (var52 == var3) {
               if (var12 != null) {
                  PlayerEntity var240 = var12;
                  this.playerEntity = var240;
                  long var241 = System.currentTimeMillis();
                  this.longVal = var241;
               } else if (this.playerEntity != null) {
                  long var56 = System.currentTimeMillis();
                  long var243 = this.longVal;
                  long var14 = var56 - var243;
                  long var60 = var14;
                  long var249 = this.q.getValue();
                  if (var60 < var249) {
                     var12 = this.playerEntity;
                     float var238 = (float)var14;
                     float var331 = (float)this.q.getValue().longValue();
                     float var239 = var238 / var331;
                     var13 = 1.0F - var239;
                  } else {
                     Object var191 = null;
                     this.playerEntity = (PlayerEntity)var191;
                  }
               }
            }

            if (var12 != null) {
               Color var69 = this.r.getValue();
               float var192 = var13;
               int var16 = method1250(var69, var192);
               MatrixStack var71 = var11;
               Box var194 = var12.getBoundingBox();
               int var251 = var16;
               Helper12.method156(var71, var194, var251);
               MatrixStack var72 = var11;
               Box var196 = var12.getBoundingBox();
               int var5 = var16;
               Helper12.method170(var72, var196, 1.0F, var5);
            }

            if (this.v.getValue()) {
               long var464 = System.currentTimeMillis();
               Color var17 = this.s.getValue();
               boolean var86 = this.list.removeIf(var2 -> {
                  long var10 = var2.longVal;
                  boolean var9;
                  if (var464 - var10 > 1600L) {
                     var9 = true;
                  } else {
                     var9 = false;
                  }

                  return var9;
               });

               for (Helper56 var19 : this.list) {
                  long var95 = var464;
                  long var254 = var19.longVal;
                  long var20 = var95 - var254;
                  float var203 = (float)var20 / 380.0F;
                  float var257 = Math.min(1.0F, var203);
                  float var210 = (float)Math.pow(1.0F - var257, 3.0);
                  float var23 = 1.0F - var210;
                  float var104 = var19.floatVal;
                  float var211 = var23;
                  double var24 = var104 * var211;
                  float var190;
                  if (var20 <= 380L) {
                     var190 = 1.0F;
                  } else {
                     float var235 = (float)(var20 - 380L) / 1220.0F;
                     var190 = 1.0F - var235;
                  }

                  float var26 = var190;

                  for (Helper57 var28 : var19.list) {
                     double var120 = var28.doubleVal4;
                     double var260 = var24;
                     if (!(var120 >= var260)) {
                        double var124 = var28.doubleVal5;
                        double var262 = var24;
                        double var127;
                        if (var124 <= var262) {
                           var127 = 1.0;
                        } else {
                           double var143 = var24;
                           double var282 = var28.doubleVal4;
                           double var145 = var143 - var282;
                           double var285 = var28.doubleVal5;
                           double var376 = var28.doubleVal4;
                           double var287 = var285 - var376;
                           var127 = var145 / var287;
                        }

                        double var29 = var127;
                        double var265 = var19.doubleVal;
                        double var352 = var28.doubleVal;
                        double var267 = var265 + var352;
                        double var355 = var19.doubleVal1;
                        double var401 = var19.doubleVal2;
                        double var431 = var28.doubleVal1;
                        double var403 = var401 + var431;
                        Vec3d var129 = new Vec3d(var267, var355, var403);
                        Vec3d var32 = var129;
                        double var270 = var19.doubleVal;
                        double var358 = var28.doubleVal;
                        double var272 = var270 + var358;
                        double var361 = var28.doubleVal2;
                        double var406 = var28.doubleVal;
                        double var363 = var361 - var406;
                        double var408 = var29;
                        double var365 = var363 * var408;
                        double var274 = var272 + var365;
                        double var368 = var19.doubleVal1;
                        double var411 = var19.doubleVal2;
                        double var434 = var28.doubleVal1;
                        double var413 = var411 + var434;
                        double var437 = var28.doubleVal3;
                        double var455 = var28.doubleVal1;
                        double var439 = var437 - var455;
                        double var457 = var29;
                        double var441 = var439 * var457;
                        double var415 = var413 + var441;
                        Vec3d var130 = new Vec3d(var274, var368, var415);
                        Vec3d var33 = var130;
                        double var213 = var28.doubleVal4;
                        double var336 = var19.floatVal;
                        float var218 = (float)(var213 / var336) * 0.55F;
                        float var34 = 1.0F - var218;
                        float var135 = var17.getAlpha();
                        float var219 = var26;
                        float var136 = var135 * var219;
                        float var220 = var34;
                        int var35 = MathHelper.clamp((int)(var136 * var220), 0, 255);
                        int var279 = var17.getRed();
                        int var339 = var17.getGreen();
                        int var371 = var17.getBlue();
                        int var7 = var35;
                        Color var140 = new Color(var279, var339, var371, var7);
                        int var36 = var140.getRGB();
                        MatrixStack var142 = var11;
                        Vec3d var222 = var32;
                        Vec3d var280 = var33;
                        float var341 = var19.floatVal3;
                        float var373 = var28.floatVal;
                        float var342 = var341 * var373;
                        int var374 = var36;
                        Helper12.method173(var142, var222, var280, var342, var374);
                     }
                  }

                  if (var20 <= 630L && var24 > 0.05) {
                     float var296 = (float)var20 / 630.0F;
                     float var224 = Math.min(1.0F, var296);
                     float var466 = 1.0F - var224;
                     float var158 = var17.getAlpha() * 0.6F;
                     float var226 = var466;
                     int var467 = MathHelper.clamp((int)(var158 * var226), 0, 255);
                     if (var467 > 0) {
                        int var299 = var17.getRed();
                        int var345 = var17.getGreen();
                        int var379 = var17.getBlue();
                        int var400 = var467;
                        Color var163 = new Color(var299, var345, var379, var400);
                        int var468 = var163.getRGB();
                        byte var31 = 32;
                        byte var469 = 0;

                        while (true) {
                           byte var167 = var469;
                           byte var228 = var31;
                           if (var167 >= var228) {
                              break;
                           }

                           double var301 = var469;
                           double var170 = 6.283185307179586 * var301;
                           double var304 = var31;
                           double var470 = var170 / var304;
                           double var308 = var469 + 1;
                           double var176 = 6.283185307179586 * var308;
                           double var311 = var31;
                           double var472 = var176 / var311;
                           double var314 = var19.doubleVal;
                           double var382 = Math.cos(var470);
                           double var417 = var24;
                           double var384 = var382 * var417;
                           double var316 = var314 + var384;
                           double var387 = var19.doubleVal1;
                           double var420 = var19.doubleVal2;
                           double var445 = Math.sin(var470);
                           double var459 = var24;
                           double var447 = var445 * var459;
                           double var422 = var420 + var447;
                           Vec3d var180 = new Vec3d(var316, var387, var422);
                           Vec3d var37 = var180;
                           double var319 = var19.doubleVal;
                           double var391 = Math.cos(var472);
                           double var424 = var24;
                           double var393 = var391 * var424;
                           double var321 = var319 + var393;
                           double var396 = var19.doubleVal1;
                           double var427 = var19.doubleVal2;
                           double var451 = Math.sin(var472);
                           double var461 = var24;
                           double var453 = var451 * var461;
                           double var429 = var427 + var453;
                           Vec3d var181 = new Vec3d(var321, var396, var429);
                           Vec3d var38 = var181;
                           MatrixStack var182 = var11;
                           Vec3d var229 = var37;
                           Vec3d var323 = var38;
                           float var349 = var19.floatVal3 * 0.7F;
                           int var399 = var468;
                           Helper12.method173(var182, var229, var323, var349, var399);
                           var469 += 1;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int method397() {
      for (int var3 = 0; var3 < 9; var3++) {
         PlayerInventory var7 = MINECRAFTCLIENT.player.getInventory();
         int var12 = var3;
         ItemStack var8 = var7.getStack(var12);
         Item var13 = Items.MACE;
         if (var8.isOf(var13)) {
            return var3;
         }
      }

      return -1;
   }

   private int method906(Item var1) {
      for (int var4 = 0; var4 < 36; var4++) {
         PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
         int var13 = var4;
         if (var8.getStack(var13).isOf(var1)) {
            return var4;
         }
      }

      return -1;
   }

   private boolean method1195(Item var1) {
      boolean var5;
      if (this.method906(var1) >= 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private int method398() {
      for (int var3 = 0; var3 <= 35; var3++) {
         PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
         int var12 = var3;
         if (var8.getStack(var12).isEmpty()) {
            return var3;
         }
      }

      return -1;
   }

   private float method1249(PlayerEntity var1) {
      double var5 = var1.getZ();
      double var17 = MINECRAFTCLIENT.player.getZ();
      double var7 = var5 - var17;
      double var20 = var1.getX();
      double var27 = MINECRAFTCLIENT.player.getX();
      double var22 = var20 - var27;
      return (float)(Math.toDegrees(Math.atan2(var7, var22)) - 90.0);
   }

   private static double method130(double var0, double var2, double var4) {
      double var13;
      if (var0 < var2) {
         var13 = var2;
      } else {
         var13 = Math.min(var0, var4);
      }

      return var13;
   }

   private static Vec3d method1126(Vec3d var0, Box var1) {
      double var8 = var0.x;
      double var12 = var1.minX;
      double var19 = var1.maxX;
      double var10 = method130(var8, var12, var19);
      double var15 = var0.y;
      double var22 = var1.minY;
      double var29 = var1.maxY;
      double var17 = method130(var15, var22, var29);
      double var25 = var0.z;
      double var32 = var1.minZ;
      double var34 = var1.maxZ;
      double var27 = method130(var25, var32, var34);
      return new Vec3d(var10, var17, var27);
   }

   private static int method1250(Color var0, float var1) {
      int var8 = MathHelper.clamp((int)(var0.getAlpha() * var1), 0, 255);
      int var18 = var0.getRed();
      int var19 = var0.getGreen();
      int var20 = var0.getBlue();
      int var7 = var8;
      Color var14 = new Color(var18, var19, var20, var7);
      return var14.getRGB();
   }
}
