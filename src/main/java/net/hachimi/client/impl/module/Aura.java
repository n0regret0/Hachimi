package net.hachimi.client.impl.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.function.Predicate;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.BabyAdultEnum2;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.CURRENTAVERAGEEnum;
import net.hachimi.client.api.enums.IgnoreBreakEnum;
import net.hachimi.client.api.enums.LowestDistanceHighestDistanceEnum;
import net.hachimi.client.api.enums.NONECURRENTEnum;
import net.hachimi.client.api.enums.NoneSilentEnum;
import net.hachimi.client.api.enums.NormalPacketEnum6;
import net.hachimi.client.api.enums.PACKETPACKETSTRICTEnum;
import net.hachimi.client.api.enums.ScreenHotbarEnum;
import net.hachimi.client.api.enums.SwitchRandomEnum;
import net.hachimi.client.api.enums.SwordAxeEnum;
import net.hachimi.client.api.module.BlockPlacer;
import net.hachimi.client.impl.event.AuraEvent;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager4;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper112;
import net.hachimi.client.util.Helper149;
import net.hachimi.client.util.Helper51;
import net.hachimi.client.util.Helper88;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.AttributeModifiersComponent.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.TridentItem;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Aura extends BlockPlacer {
   private static Aura auraModule;
   Config<SwordAxeEnum> config2;
   Config<Boolean> config6;
   Config<NormalPacketEnum6> config7;
   Config<NoneSilentEnum> config8;
   Config<ScreenHotbarEnum> config9;
   Config<IgnoreBreakEnum> config10;
   Config<LowestDistanceHighestDistanceEnum> config11;
   Config<Integer> config12;
   Config<SwitchRandomEnum> config13;
   public Config<Float> config14;
   public Config<Float> config15;
   Config<BabyAdultEnum2> z;
   Config<Boolean> y;
   Config<Boolean> x;
   Config<Boolean> w;
   Config<Boolean> v;
   Config<Boolean> u;
   Config<NONECURRENTEnum> t;
   Config<Boolean> s;
   Config<Boolean> r;
   Config<Float> q;
   Config<Float> p;
   Config<Integer> o;
   Config<Boolean> n;
   Config<Boolean> m;
   Config<Boolean> l;
   Config<Boolean> k;
   Config<Boolean> j;
   private final List<Entity> i;
   private final Helper98 h;
   private int g;
   private int f;
   private int e;
   public boolean d;
   private int c;
   private int b;
   private double a;
   private double doubleVal;
   private static final Random RANDOM16;

   public static Aura getAuraModule982() {
      return auraModule;
   }

   public Aura() {
      super("Aura", "Attacks specified entities around you", COMBATMISCEnum.COMBAT, 700);
      SwordAxeEnum var282 = SwordAxeEnum.All;
      SwordAxeEnum[] var383 = SwordAxeEnum.values();
      EnumConfig var111 = new EnumConfig<>("Weapon", "Only attacks when specified weapon is held", var282, var383);
      Config var48 = this.register(var111);
      this.config2 = var48;
      Boolean var286 = true;
      BooleanConfig var112 = new BooleanConfig("Rotate", "Automatically faces towards the target", var286);
      Config var50 = this.register(var112);
      this.config6 = var50;
      NormalPacketEnum6 var289 = NormalPacketEnum6.Normal;
      NormalPacketEnum6[] var386 = NormalPacketEnum6.values();
      EnumConfig var113 = new EnumConfig<>("Swing", "Swing side for attack", var289, var386);
      Config var52 = this.register(var113);
      this.config7 = var52;
      NoneSilentEnum var292 = NoneSilentEnum.None;
      NoneSilentEnum[] var388 = NoneSilentEnum.values();
      EnumConfig var114 = new EnumConfig<>("AutoSwitch", "Switches to weapon when attacking", var292, var388);
      Config var54 = this.register(var114);
      this.config8 = var54;
      ScreenHotbarEnum var295 = ScreenHotbarEnum.Hotbar;
      ScreenHotbarEnum[] var390 = ScreenHotbarEnum.values();
      EnumConfig var115 = new EnumConfig<>("SwapAction", "Decide which swap mode to use", var295, var390);
      Config var56 = this.register(var115);
      this.config9 = var56;
      IgnoreBreakEnum var298 = IgnoreBreakEnum.Break;
      IgnoreBreakEnum[] var392 = IgnoreBreakEnum.values();
      EnumConfig var116 = new EnumConfig<>("ShieldMode", "Will try and use an axe to break target shields", var298, var392);
      Config var58 = this.register(var116);
      this.config10 = var58;
      LowestDistanceHighestDistanceEnum var301 = LowestDistanceHighestDistanceEnum.ClosestAngle;
      LowestDistanceHighestDistanceEnum[] var394 = LowestDistanceHighestDistanceEnum.values();
      EnumConfig var117 = new EnumConfig<>("SortPriority", "How to filter targets within range", var301, var394);
      Config var60 = this.register(var117);
      this.config11 = var60;
      Integer var305 = 1;
      Integer var397 = 1;
      Integer var431 = 10;
      NumberConfig var118 = new NumberConfig<>("MaxTargets", "How many entities to target at once", var305, var397, var431);
      Config var62 = this.register(var118);
      this.config12 = var62;
      SwitchRandomEnum var308 = SwitchRandomEnum.Switch;
      SwitchRandomEnum[] var399 = SwitchRandomEnum.values();
      EnumConfig var119 = new EnumConfig<>("Mode", "Attack mode when multiple targets", var308, var399, () -> {
         boolean var7;
         if (this.config12.getValue() > 1) {
            var7 = true;
         } else {
            var7 = false;
         }

         return var7;
      });
      Config var64 = this.register(var119);
      this.config13 = var64;
      Float var312 = 0.0F;
      Float var402 = 3.0F;
      Float var435 = 6.5F;
      NumberConfig var120 = new NumberConfig<>("Range", "Maximum range to attack entities", var312, var402, var435);
      Config var66 = this.register(var120);
      this.config14 = var66;
      Float var316 = 0.0F;
      Float var405 = 3.0F;
      Float var437 = 6.5F;
      NumberConfig var121 = new NumberConfig<>("WallsRange", "Maximum range to attack through walls", var316, var405, var437);
      Config var68 = this.register(var121);
      this.config15 = var68;
      BabyAdultEnum2 var319 = BabyAdultEnum2.Adult;
      BabyAdultEnum2[] var407 = BabyAdultEnum2.values();
      EnumConfig var122 = new EnumConfig<>("MobAgeFilter", "Age of mobs to target", var319, var407);
      Config var70 = this.register(var122);
      this.z = var70;
      Boolean var323 = false;
      BooleanConfig var123 = new BooleanConfig("IgnoreNamed", "Whether or not to attack mobs with a name", var323);
      Config var72 = this.register(var123);
      this.y = var72;
      Boolean var327 = true;
      BooleanConfig var124 = new BooleanConfig("IgnorePassive", "Only attack passive mobs if targeting you", var327);
      Config var74 = this.register(var124);
      this.x = var74;
      Boolean var331 = false;
      BooleanConfig var125 = new BooleanConfig("IgnoreTamed", "Avoid attacking mobs you tamed", var331);
      Config var76 = this.register(var125);
      this.w = var76;
      Boolean var335 = false;
      BooleanConfig var126 = new BooleanConfig("IgnoreNakeds", "Ignores players without armor", var335);
      Config var78 = this.register(var126);
      this.v = var78;
      Boolean var339 = false;
      BooleanConfig var127 = new BooleanConfig("Reverse", "Reverse the entity knock back (Magnet)", var339);
      Config var80 = this.register(var127);
      this.u = var80;
      NONECURRENTEnum var342 = NONECURRENTEnum.NONE;
      NONECURRENTEnum[] var414 = NONECURRENTEnum.values();
      EnumConfig var128 = new EnumConfig<>("TpsSync", "Sync attacks with server TPS", var342, var414);
      Config var82 = this.register(var128);
      this.t = var82;
      Boolean var346 = true;
      BooleanConfig var129 = new BooleanConfig("WaitCrit", "Wait until falling when airborne to land full critical hits", var346);
      Config var84 = this.register(var129);
      this.s = var84;
      Boolean var350 = false;
      BooleanConfig var130 = new BooleanConfig("CustomDelay", "Use a custom delay instead of vanilla cooldown", var350);
      Config var86 = this.register(var130);
      this.r = var86;
      Float var354 = 0.0F;
      Float var419 = 11.0F;
      Float var439 = 60.0F;
      NumberConfig var131 = new NumberConfig<>("HitDelay", "How fast you hit (in ticks x 50ms)", var354, var419, var439, () -> this.r.getValue());
      Config var88 = this.register(var131);
      this.q = var88;
      Float var358 = 0.0F;
      Float var422 = 1.0F;
      Float var441 = 2.0F;
      NumberConfig var132 = new NumberConfig<>("AttackCD", "Cooldown threshold to attack", var358, var422, var441, () -> {
         boolean var6;
         if (!this.r.getValue()) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var90 = this.register(var132);
      this.p = var90;
      Integer var362 = 0;
      Integer var425 = 0;
      Integer var443 = 10;
      NumberConfig var133 = new NumberConfig<>("SwitchDelay", "Ticks to wait before hitting after slot switch", var362, var425, var443);
      Config var92 = this.register(var133);
      this.o = var92;
      Boolean var366 = true;
      BooleanConfig var134 = new BooleanConfig("Players", "Target players", var366);
      Config var94 = this.register(var134);
      this.n = var94;
      Boolean var370 = false;
      BooleanConfig var135 = new BooleanConfig("Mobs", "Target mobs", var370);
      Config var96 = this.register(var135);
      this.m = var96;
      Boolean var374 = false;
      BooleanConfig var136 = new BooleanConfig("Animals", "Target animals", var374);
      Config var98 = this.register(var136);
      this.l = var98;
      Boolean var378 = false;
      BooleanConfig var137 = new BooleanConfig("Villagers", "Target villagers", var378);
      Config var100 = this.register(var137);
      this.k = var100;
      Boolean var382 = false;
      BooleanConfig var138 = new BooleanConfig("Slimes", "Target slimes", var382);
      Config var102 = this.register(var138);
      this.j = var102;
      ArrayList var103 = new ArrayList();
      this.i = var103;
      Helper98 var104 = new Helper98();
      this.h = var104;
      this.g = 0;
      this.f = 0;
      this.e = -1;
      this.b = 20;
      auraModule = this;
   }

   @Override
   protected void execute54() {
      this.i.clear();
      this.f = 0;
      this.e = -1;
      this.d = false;
      this.c = 0;
      this.b = 20;
      if (MINECRAFTCLIENT.player != null) {
         double var19 = MINECRAFTCLIENT.player.getY();
         this.doubleVal = var19;
         this.a = var19;
      }
   }

   @Override
   protected void onDisable() {
      this.i.clear();
      this.d = false;
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            Aura var10 = this;
            byte var11 = -1;
            var10.e = var11;
         } else {
            this.execute62();
         }
      } else {
         Aura var12 = this;
         byte var13 = -1;
         var12.e = var13;
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.i.clear();
      this.e = -1;
      this.d = false;
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof UpdateSelectedSlotC2SPacket) {
         int var24 = this.o.getValue();
         this.f = var24;
      }

      if (var1.getPacket417() instanceof PlayerInteractEntityC2SPacket var4) {
         try {
            if (((EntityInterface)var4).isAttack()) {
               this.b = 0;
            }
         } catch (Exception var28) {
            this.b = 0;
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (!MINECRAFTCLIENT.player.isSpectator()) {
            double var101 = this.doubleVal;
            this.a = var101;
            double var105 = MINECRAFTCLIENT.player.getY();
            this.doubleVal = var105;
            Aura var23 = this;
            int var112;
            if (MINECRAFTCLIENT.player.isOnGround()) {
               var112 = this.c + 1;
            } else {
               var112 = 0;
            }

            var23.c = var112;
            int var114 = this.b + 1;
            this.b = var114;
            if (this.f > 0) {
               int var116 = this.f - 1;
               this.f = var116;
            }

            label124: {
               label114: {
                  label125: {
                     SpeedMine var5 = SpeedMine.getSpeedMineModule1560();
                     AntiCheat var6;
                     if (var5 != null) {
                        if (var5.isFlag779()) {
                           return;
                        }

                        AntiCheat var32 = AntiCheat.getAntiCheatModule756();
                        var6 = var32;
                        MinecraftClient var33 = MINECRAFTCLIENT;
                        ClientPlayerEntity var34 = var33.player;
                        ScreenHandler var35 = var34.currentScreenHandler;
                        MinecraftClient var117 = MINECRAFTCLIENT;
                        ClientPlayerEntity var118 = var117.player;
                        PlayerScreenHandler var119 = var118.playerScreenHandler;
                        if (var35 == var119) {
                           break label125;
                        }
                     } else {
                        AntiCheat var142 = AntiCheat.getAntiCheatModule756();
                        var6 = var142;
                        MinecraftClient var143 = MINECRAFTCLIENT;
                        ClientPlayerEntity var144 = var143.player;
                        ScreenHandler var145 = var144.currentScreenHandler;
                        MinecraftClient var154 = MINECRAFTCLIENT;
                        ClientPlayerEntity var155 = var154.player;
                        PlayerScreenHandler var156 = var155.playerScreenHandler;
                        if (var145 == var156) {
                           break label125;
                        }
                     }

                     if (var6 != null && var6.isFlag784()) {
                        return;
                     }

                     Aura var39 = this;
                     List var40 = var39.i;
                     var40.clear();
                     Aura var41 = this;
                     var41.execute61();
                     Aura var42 = this;
                     List var43 = var42.i;
                     boolean var44 = var43.isEmpty();
                     if (var44) {
                        break label124;
                     }
                     break label114;
                  }

                  Aura var146 = this;
                  List var147 = var146.i;
                  var147.clear();
                  Aura var148 = this;
                  var148.execute61();
                  Aura var149 = this;
                  List var150 = var149.i;
                  boolean var151 = var150.isEmpty();
                  if (var151) {
                     break label124;
                  }
               }

               Entity var7 = this.i.get(0);
               int var8 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
               int var9 = var8;
               boolean var10 = false;
               boolean var11 = false;
               if (!this.isFlag765()) {
                  Object var62 = this.config8.getValue();
                  NoneSilentEnum var122 = NoneSilentEnum.None;
                  if (var62 == var122) {
                     this.d = false;
                     return;
                  }

                  int var12 = this.method397();
                  if (var12 < 0) {
                     this.d = false;
                     return;
                  }

                  var9 = var12;
                  var10 = true;
                  Object var72 = this.config8.getValue();
                  NoneSilentEnum var125 = NoneSilentEnum.Silent;
                  boolean var73;
                  if (var72 == var125) {
                     var73 = true;
                  } else {
                     var73 = false;
                  }

                  var11 = var73;
               }

               ItemStack var79;
               if (var9 >= 0) {
                  if (var9 < 36) {
                     PlayerInventory var78 = MINECRAFTCLIENT.player.getInventory();
                     int var127 = var9;
                     var79 = var78.getStack(var127);
                  } else {
                     MinecraftClient var99 = MINECRAFTCLIENT;
                     ClientPlayerEntity var100 = var99.player;
                     var79 = var100.getMainHandStack();
                  }
               } else {
                  MinecraftClient var152 = MINECRAFTCLIENT;
                  ClientPlayerEntity var153 = var152.player;
                  var79 = var153.getMainHandStack();
               }

               ItemStack var128 = var79;
               float var13 = this.method984(var128);
               Entity var129 = var7;
               float var140 = var13;
               if (!this.method986(var129, var140)) {
                  return;
               }

               if (var10) {
                  if (var11) {
                     int var137 = var9;
                     this.setValue199(var137);
                  } else {
                     int var130 = var9;
                     this.setValue624(var130);
                     int var87 = var8;
                     int var131 = var9;
                     if (var87 != var131) {
                        int var132 = var8;
                        this.e = var132;
                     }
                  }
               }

               try {
                  this.execute60();
               } catch (Throwable var141) {
                  if (var11 && var9 != -1) {
                     int var136 = var9;
                     this.setValue625(var136);
                  }

                  throw var141;
               }

               if (var11 && var9 != -1) {
                  int var134 = var9;
                  this.setValue625(var134);
                  return;
               }

               return;
            }

            this.d = false;
            this.execute62();
         }
      }
   }

   private void execute60() {
      if (this.i.size() > 1) {
         switch ((SwitchRandomEnum)this.config13.getValue()) {
            case Switch:
               int var18 = this.g;
               int var30 = this.i.size();
               if (var18 >= var30) {
                  this.g = 0;
               }

               List var33 = this.i;
               int var45 = this.g;
               int var46 = var45 + 1;
               this.g = var46;
               Entity var35 = (Entity)var33.get(var45);
               this.setValue983(var35);
               break;
            case Random:
               List var25 = this.i;
               Random var3 = RANDOM16;
               int var44 = this.i.size();
               int var40 = var3.nextInt(var44);
               Entity var27 = (Entity)var25.get(var40);
               this.setValue983(var27);
               break;
            case Multi:
               this.i.forEach(this::setValue983);
         }
      } else {
         Entity var39 = this.i.get(0);
         this.setValue983(var39);
      }

      this.h.execute1919();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void setValue983(Entity var1) {
      Vec3d var7 = MINECRAFTCLIENT.player.getEyePos();
      Box var21 = var1.getBoundingBox();
      Vec3d var3 = var7;
      Vec3d var8 = method994(var21, var3);
      Vec3d var23 = var7;
      Vec3d var146 = var8;
      double var24 = var23.distanceTo(var146);
      double var181 = this.config14.getValue().floatValue();
      if (!(var24 > var181)) {
         float[] var9 = null;
         if (this.config6.getValue()) {
            Vec3d var33 = var7;
            Vec3d var147 = var8;
            var9 = Helper110.method1954(var33, var147);
            float var36 = var9[0];
            float var150 = var9[1];
            Helper110.method755(var36, var150);
            if (this.u.getValue()) {
               float var44 = var9[0] - 180.0F;
               float var154 = var9[1];
               Helper110.method755(var44, var154);
            }

            float var156 = var9[0];
            float var187 = var9[1];
            this.method682(var156, var187);
         }

         boolean var10 = false;
         int var11 = -1;
         Object var50 = this.config10.getValue();
         IgnoreBreakEnum var157 = IgnoreBreakEnum.Break;
         if (var50 == var157 && this.method938(var1)) {
            var11 = this.method398();
            if (var11 >= 0) {
               int var159 = var11;
               this.setValue199(var159);
               var10 = true;
            }
         }

         boolean varCompleted = false;
         try {
            if (MINECRAFTCLIENT.interactionManager != null) {
               boolean var12 = MINECRAFTCLIENT.player.isSprinting();
               boolean var145 = !this.u.getValue() || !this.config6.getValue();
               boolean var144 = var145 == var12;
               boolean var14 = var144;
               AntiCheat var15 = AntiCheat.getAntiCheatModule756();
               if (var15 != null && var15.isFlag784() && var15.isFlag773() && var12 && var14) {
                  var14 = false;
               }

               if (var1 instanceof EndCrystalEntity) {
                  var14 = false;
               }

               if (var14) {
                  Mode var143 = var12 ? Mode.STOP_SPRINTING : Mode.START_SPRINTING;
                  Mode var16 = var143;
                  SingleplayerManager var88 = Managers.singleplayerManager;
                  ClientPlayerEntity var194 = MINECRAFTCLIENT.player;
                  Mode var6 = var16;
                  ClientCommandC2SPacket var161 = new ClientCommandC2SPacket(var194, var6);
                  var88.setValue612(var161);
               }

               EventBus var89 = EventBus.INSTANCE;
               StageEvent.EventStage var195 = StageEvent.EventStage.PRE;
               int var200 = var1.getId();
               AuraEvent var162 = new AuraEvent(var195, var200);
               boolean var90 = var89.dispatch(var162);
               SingleplayerManager var91 = Managers.singleplayerManager;
               boolean var190 = MINECRAFTCLIENT.player.isSneaking();
               PlayerInteractEntityC2SPacket var164 = PlayerInteractEntityC2SPacket.attack(var1, var190);
               var91.setValue612(var164);
               if (var14) {
                  Mode var94 = var12 ? Mode.START_SPRINTING : Mode.STOP_SPRINTING;
                  Mode var204 = var94;
                  SingleplayerManager var95 = Managers.singleplayerManager;
                  ClientPlayerEntity var197 = MINECRAFTCLIENT.player;
                  Mode var201 = var204;
                  ClientCommandC2SPacket var165 = new ClientCommandC2SPacket(var197, var201);
                  var95.setValue612(var165);
               }

               if (!MINECRAFTCLIENT.player.isFallFlying()) {
                  MINECRAFTCLIENT.player.attack(var1);
               }

               MINECRAFTCLIENT.player.resetLastAttackedTicks();
               this.b = 0;
            }

            this.execute948();
            varCompleted = true;
         } finally {
            if (this.config6.getValue()) {
               if (this.u.getValue() && var9 != null) {
                  float var117 = var9[0];
                  float var170 = var9[1];
                  Helper110.method755(var117, var170);
               }

               Managers.manager8.execute51();
            }

            if (!varCompleted && var10 && var11 >= 0) {
               int var176 = var11;
               this.setValue625(var176);
            }
         }

         if (var10) {
            if (var11 < 0) {
               EventBus var221 = EventBus.INSTANCE;
               StageEvent.EventStage var224 = StageEvent.EventStage.POST;
               Entity var225 = var1;
               int var226 = var225.getId();
               AuraEvent var223 = new AuraEvent(var224, var226);
               boolean var222 = var221.dispatch(var223);
               return;
            }

            int var171 = var11;
            this.setValue625(var171);
         }

         EventBus var122 = EventBus.INSTANCE;
         StageEvent.EventStage var198 = StageEvent.EventStage.POST;
         Entity var202 = var1;
         int var203 = var202.getId();
         AuraEvent var172 = new AuraEvent(var198, var203);
         boolean var123 = var122.dispatch(var172);
      }
   }

   public float method984(ItemStack var1) {
      if (MINECRAFTCLIENT.player == null) {
         return 0.0F;
      }

      float var8 = 0.5F;
      Object var20 = this.t.getValue();
      NONECURRENTEnum var3 = NONECURRENTEnum.NONE;
      if (var20 != var3) {
         CURRENTAVERAGEEnum var9 = switch ((NONECURRENTEnum)this.t.getValue()) {
            case NONE -> CURRENTAVERAGEEnum.NONE;
            case CURRENT -> CURRENTAVERAGEEnum.CURRENT;
            case AVERAGE -> CURRENTAVERAGEEnum.AVERAGE;
            default -> {
               Object var88 = null;
               Object var89 = null;
               MatchException var68 = new MatchException((String)var88, (Throwable)var89);
               throw var68;
            }
         };
         float var26 = var8;
         Manager4 var4 = Managers.manager4;
         CURRENTAVERAGEEnum var5 = var9;
         float var79 = var4.method741(var5);
         float var71 = 20.0F - var79;
         var8 = var26 - var71;
      }

      double var10;
      ClientPlayerEntity var29 = MINECRAFTCLIENT.player;
      RegistryEntry var72 = EntityAttributes.GENERIC_ATTACK_SPEED;
      double var90 = var29.getAttributeBaseValue(var72);
      var10 = var90;
      label37:
      if (var1 != null && !var1.isEmpty()) {
         Item var73 = Items.MACE;
         AttributeModifiersComponent var12;
         if (var1.isOf(var73)) {
            if (this.method137() > 1.0F) {
               var10 = var90;
               break label37;
            }

            ItemStack var42 = var1;
            ComponentType var75 = DataComponentTypes.ATTRIBUTE_MODIFIERS;
            Object var43 = var42.get(var75);
            AttributeModifiersComponent var44 = (AttributeModifiersComponent)var43;
            var12 = var44;
            AttributeModifiersComponent var45 = var12;
            if (var45 == null) {
               break label37;
            }
         } else {
            ItemStack var92 = var1;
            ComponentType var96 = DataComponentTypes.ATTRIBUTE_MODIFIERS;
            Object var93 = var92.get(var96);
            AttributeModifiersComponent var94 = (AttributeModifiersComponent)var93;
            var12 = var94;
            AttributeModifiersComponent var95 = var12;
            if (var95 == null) {
               break label37;
            }
         }

         double var46 = var90;
         AttributeModifiersComponent var80 = var12;
         var10 = method985(var46, var80);
      }

      double var6 = var10;
      double var83 = Math.max(0.1, var6);
      float var13 = (float)(1.0 / var83 * 20.0);
      float var61 = this.b;
      float var76 = var8;
      float var62 = var61 + var76;
      float var77 = var13;
      return MathHelper.clamp(var62 / var77, 0.0F, 1.0F);
   }

   private static double method985(double var0, AttributeModifiersComponent var2) {
      double var9 = var0;

      for (Entry var12 : var2.modifiers()) {
         RegistryEntry var25 = var12.attribute();
         RegistryEntry var5 = EntityAttributes.GENERIC_ATTACK_SPEED;
         if (var25.equals(var5)) {
            EntityAttributeModifier var13 = var12.modifier();
            int[] var29 = Helper51.ARRAY;
            int var49 = var13.operation().ordinal();

            double var14 = switch (var29[var49]) {
               case 1 -> var13.value();
               case 2 -> var13.value() * var0;
               case 3 -> {
                  double var43 = var13.value();
                  double var53 = var9;
                  yield var43 * var53;
               }
               default -> {
                  Object var52 = null;
                  Object var8 = null;
                  MatchException var40 = new MatchException((String)var52, (Throwable)var8);
                  throw var40;
               }
            };
            double var36 = var9;
            double var50 = var14;
            var9 = var36 + var50;
         }
      }

      return var9;
   }

   private boolean method986(Entity var1, float var2) {
      if (this.f > 0) {
         return false;
      }

      if (this.r.getValue()) {
         Helper98 var67 = this.h;
         Float var91 = this.q.getValue() * 50.0F;
         return var67.method1912(var91);
      }

      if (var1 instanceof EndCrystalEntity) {
         this.d = false;
         return true;
      }

      boolean var69;
      label91: {
         label90: {
            Criticals var6;
            if (this.s.getValue()) {
               if (this.method576(var1)) {
                  return false;
               }

               Criticals var32 = Criticals.getCriticalsModule1178();
               var6 = var32;
               Criticals var33 = var6;
               if (var33 == null) {
                  break label90;
               }
            } else {
               Criticals var95 = Criticals.getCriticalsModule1178();
               var6 = var95;
               Criticals var96 = var6;
               if (var96 == null) {
                  break label90;
               }
            }

            if (var6.isFlag84()) {
               PACKETPACKETSTRICTEnum var37 = var6.method1181();
               PACKETPACKETSTRICTEnum var72 = PACKETPACKETSTRICTEnum.GRIM_V3;
               if (var37 == var72) {
                  var69 = true;
               } else {
                  var69 = false;
               }
               break label91;
            }
         }

         var69 = false;
      }

      boolean var7 = var69;
      Aura var38 = this;
      boolean var84;
      if (!var7 && !MINECRAFTCLIENT.player.isOnGround() && this.method137() > 0.0F) {
         var84 = true;
      } else {
         var84 = false;
      }

      var38.d = var84;
      AntiCheat var8 = AntiCheat.getAntiCheatModule756();
      boolean var43;
      if (var8 != null && var8.isFlag784()) {
         var43 = true;
      } else {
         var43 = false;
      }

      boolean var9 = var43;
      if (!(var1 instanceof PlayerEntity) && var1 instanceof LivingEntity var10 && !var9 && Helper88.method989(var10) <= 1.0) {
         if (var10.getMaxHealth() <= 4.0F) {
            boolean var63;
            if (var2 >= 0.2F) {
               var63 = true;
            } else {
               var63 = false;
            }

            return var63;
         }

         float var97 = var2;
         Aura var99 = this;
         Entity var101 = var1;
         float var100 = var99.method989(var101);
         float var102;
         int var98 = (var102 = var97 - var100) == 0.0F ? 0 : (var102 < 0.0F ? -1 : 1);
         if (var98 >= 0) {
            return true;
         }
      } else {
         float var64 = var2;
         Aura var82 = this;
         Entity var94 = var1;
         float var83 = var82.method989(var94);
         float var103;
         int var65 = (var103 = var64 - var83) == 0.0F ? 0 : (var103 < 0.0F ? -1 : 1);
         if (var65 >= 0) {
            return true;
         }
      }

      return false;
   }

   private boolean method576(Entity var1) {
      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      if (MINECRAFTCLIENT.world == null) {
         return false;
      }

      Flight var4 = Flight.getFlightModule1387();
      boolean var51;
      if (var4 != null) {
         if (var4.isFlag84()) {
            var51 = true;
         } else {
            var51 = false;
         }
      } else {
         var51 = false;
      }

      if (var51 || MINECRAFTCLIENT.player.getAbilities().flying || MINECRAFTCLIENT.player.isFallFlying() || MINECRAFTCLIENT.player.isClimbing()) {
         return false;
      }

      if (this.isFlag767()) {
         return false;
      }

      Criticals var6 = Criticals.getCriticalsModule1178();
      if (var6 != null) {
         if (var6.isFlag84()) {
            PACKETPACKETSTRICTEnum var7 = var6.method1181();
            PACKETPACKETSTRICTEnum var34 = var7;
            PACKETPACKETSTRICTEnum var3 = PACKETPACKETSTRICTEnum.GRIM_V3;
            if (var34 == var3) {
               boolean var47;
               if (!var6.isFlag415()) {
                  var47 = true;
               } else {
                  var47 = false;
               }

               return var47;
            }

            PACKETPACKETSTRICTEnum var35 = var7;
            PACKETPACKETSTRICTEnum var52 = PACKETPACKETSTRICTEnum.GRIM;
            if (var35 == var52) {
               return false;
            }
         }

         MinecraftClient var37 = MINECRAFTCLIENT;
         ClientPlayerEntity var38 = var37.player;
         RegistryEntry var53 = StatusEffects.LEVITATION;
         boolean var39 = var38.hasStatusEffect(var53);
         if (var39) {
            return false;
         }
      } else {
         MinecraftClient var54 = MINECRAFTCLIENT;
         ClientPlayerEntity var55 = var54.player;
         RegistryEntry var57 = StatusEffects.LEVITATION;
         boolean var56 = var55.hasStatusEffect(var57);
         if (var56) {
            return false;
         }
      }

      boolean var50;
      if (var1 instanceof LivingEntity) {
         if (this.isFlag764()) {
            var50 = true;
         } else {
            var50 = false;
         }
      } else {
         var50 = false;
      }

      return var50;
   }

   private boolean isFlag764() {
      boolean var3 = MINECRAFTCLIENT.player.isOnGround();
      if (!this.getBoolean814()) {
         if (MINECRAFTCLIENT.player.hasVehicle()) {
            return false;
         }

         AntiCheat var4 = AntiCheat.getAntiCheatModule756();
         boolean var17;
         if (var4 != null) {
            if (var4.isFlag773()) {
               var17 = true;
            } else {
               var17 = false;
            }
         } else {
            var17 = false;
         }

         if (var17) {
            boolean var24 = var3;
            return this.method988(var24);
         } else {
            boolean var2 = var3;
            return this.method987(var2);
         }
      } else {
         return false;
      }
   }

   private boolean method987(boolean var1) {
      if (this.method137() <= 0.0F) {
         if (!var1) {
            return true;
         }

         boolean var8 = var1;
         if (!var8) {
            return false;
         }
      } else {
         boolean var12 = var1;
         if (!var12) {
            return false;
         }
      }

      boolean var11;
      if (this.c <= 1) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }

   private boolean method988(boolean var1) {
      double var19 = this.doubleVal;
      double var67 = this.a;
      float var15 = (float)(var19 - var67);
      Box var16 = MINECRAFTCLIENT.player.getBoundingBox();
      Box var103;
      if (var15 > 0.0F) {
         double var104 = var16.maxY;
         double var75 = var16.minX;
         double var82 = var104;
         double var89 = var16.minZ;
         double var94 = var16.maxX;
         double var96 = var104;
         double var101 = var16.maxZ;
         Box var53 = new Box(var75, var82, var89, var94, var96, var101);
         double var80 = var15;
         var103 = var53.contract(0.0, var80, 0.0);
      } else {
         double var17 = var16.minY;
         double var70 = var16.minX;
         double var6 = var17;
         double var86 = var16.minZ;
         double var91 = var16.maxX;
         double var12 = var17;
         double var98 = var16.maxZ;
         Box var32 = new Box(var70, var6, var86, var91, var12, var98);
         double var77 = var15;
         var103 = var32.contract(0.0, var77, 0.0);
      }

      label39: {
         label45: {
            ClientWorld var35 = MINECRAFTCLIENT.world;
            ClientPlayerEntity var59 = MINECRAFTCLIENT.player;
            Box var72 = var103;
            if (!var35.isSpaceEmpty(var59, var72)) {
               if (var15 < 0.0F) {
                  return true;
               }

               MinecraftClient var40 = MINECRAFTCLIENT;
               ClientWorld var41 = var40.world;
               MinecraftClient var61 = MINECRAFTCLIENT;
               ClientPlayerEntity var62 = var61.player;
               Box var73 = var103;
               boolean var42 = var41.isSpaceEmpty(var62, var73);
               if (var42) {
                  break label45;
               }
            } else {
               MinecraftClient var106 = MINECRAFTCLIENT;
               ClientWorld var107 = var106.world;
               MinecraftClient var112 = MINECRAFTCLIENT;
               ClientPlayerEntity var113 = var112.player;
               Box var115 = var103;
               boolean var108 = var107.isSpaceEmpty(var113, var115);
               if (var108) {
                  break label45;
               }
            }

            if (var15 > 0.0F) {
               return false;
            }

            Aura var46 = this;
            float var47 = var46.method137();
            float var64 = 0.0F;
            float var116;
            int var48 = (var116 = var47 - var64) == 0.0F ? 0 : (var116 < 0.0F ? -1 : 1);
            if (var48 > 0) {
               return false;
            }
            break label39;
         }

         Aura var109 = this;
         float var110 = var109.method137();
         float var114 = 0.0F;
         float var117;
         int var111 = (var117 = var110 - var114) == 0.0F ? 0 : (var117 < 0.0F ? -1 : 1);
         if (var111 > 0) {
            return false;
         }
      }

      boolean var55;
      if (!var1) {
         var55 = true;
      } else {
         var55 = false;
      }

      return var55;
   }

   private float method989(Entity var1) {
      return var1 == null ? this.p.getValue() : this.p.getValue();
   }

   public int method77() {
      return this.c;
   }

   public float method990(Config<Float> var1) {
      Float var9;
      if (var1 != null) {
         var9 = (Float)var1.getValue();
      } else {
         var9 = this.config14.getValue();
      }

      return var9;
   }

   public float method137() {
      if (Managers.manager5 != null) {
         float var5 = MINECRAFTCLIENT.player.fallDistance;
         float var12 = Managers.manager5.method137();
         return Math.max(var5, var12);
      }

      float var11;
      if (MINECRAFTCLIENT.player != null) {
         var11 = MINECRAFTCLIENT.player.fallDistance;
      } else {
         var11 = 0.0F;
      }

      return var11;
   }

   private int method991(Predicate<ItemStack> var1, int var2) {
      for (int var6 = 0; var6 < var2; var6++) {
         PlayerInventory var14 = MINECRAFTCLIENT.player.getInventory();
         int var5 = var6;
         ItemStack var15 = var14.getStack(var5);
         if (var1.test(var15)) {
            return var6;
         }
      }

      return -1;
   }

   private void execute61() {
      int var3 = this.config12.getValue();
      Vec3d var4 = MINECRAFTCLIENT.player.getEyePos();
      ArrayList var15 = new ArrayList();
      ArrayList var5 = var15;

      for (Entity var7 : MINECRAFTCLIENT.world.getEntities()) {
         Entity var35 = var7;
         Vec3d var2 = var4;
         if (this.method992(var35, var2)) {
            ArrayList var27 = var5;
            Entity var36 = var7;
            boolean var28 = var27.add(var36);
         }
      }

      ArrayList var29 = var5;
      Comparator var38 = this.getComparator993();
      var29.sort(var38);
      int var47 = 0;

      while (true) {
         int var31 = var47;
         int var39 = var3;
         int var45 = var5.size();
         int var40 = Math.min(var39, var45);
         if (var31 >= var40) {
            return;
         }

         List var33 = this.i;
         ArrayList var41 = var5;
         int var46 = var47;
         Entity var43 = (Entity)var41.get(var46);
         boolean var34 = var33.add(var43);
         var47++;
      }
   }

   public boolean method992(Entity var1, Vec3d var2) {
      ClientPlayerEntity var125 = MINECRAFTCLIENT.player;
      if (var1 == var125) {
         return false;
      }

      Entity var128 = MINECRAFTCLIENT.player.getVehicle();
      if (var1 == var128) {
         return false;
      }

      label167: {
         label175: {
            ClientPlayerEntity var14 = MINECRAFTCLIENT.player;
            Entity var130 = MINECRAFTCLIENT.cameraEntity;
            if (var14.equals(var130)) {
               Entity var132 = MINECRAFTCLIENT.cameraEntity;
               if (var1 == var132) {
                  return false;
               }

               Entity var18 = var1;
               boolean var19 = var18 instanceof LivingEntity;
               if (!var19) {
                  break label175;
               }
            } else {
               Entity var162 = var1;
               boolean var163 = var162 instanceof LivingEntity;
               if (!var163) {
                  break label175;
               }
            }

            if (((LivingEntity)var1).isDead()) {
               return false;
            }

            Entity var25 = var1;
            boolean var26 = var25.isAlive();
            if (!var26) {
               return false;
            }
            break label167;
         }

         Entity var164 = var1;
         boolean var165 = var164.isAlive();
         if (!var165) {
            return false;
         }
      }

      Vec3d var156 = method994(var1.getBoundingBox(), var2);
      Vec3d var134 = var156;
      double var7 = var2.distanceTo(var134);
      double var33 = var7;
      double var147 = this.config14.getValue().floatValue();
      if (var33 > var147) {
         return false;
      }

      if (!this.method937(var1)) {
         return false;
      }

      label149: {
         label176: {
            label147: {
               label177: {
                  label145: {
                     label144: {
                        label178: {
                           label142: {
                              label179: {
                                 label140: {
                                    label180: {
                                       if (this.y.getValue()) {
                                          if (var1.hasCustomName()) {
                                             return false;
                                          }

                                          Vec3d var47 = var156;
                                          boolean var48 = Helper149.method1017(var47);
                                          if (var48) {
                                             break label180;
                                          }
                                       } else {
                                          Vec3d var166 = var156;
                                          boolean var167 = Helper149.method1017(var166);
                                          if (var167) {
                                             break label180;
                                          }
                                       }

                                       double var49 = var7;
                                       double var154 = this.config15.getValue().floatValue();
                                       if (var49 > var154) {
                                          return false;
                                       }

                                       Aura var52 = this;
                                       Config var53 = var52.w;
                                       Object var54 = var53.getValue();
                                       Boolean var55 = (Boolean)var54;
                                       boolean var56 = var55;
                                       if (!var56) {
                                          break label179;
                                       }
                                       break label140;
                                    }

                                    Aura var168 = this;
                                    Config var169 = var168.w;
                                    Object var170 = var169.getValue();
                                    Boolean var171 = (Boolean)var170;
                                    boolean var172 = var171;
                                    if (!var172) {
                                       break label179;
                                    }
                                 }

                                 if (!(var1 instanceof Tameable var9)) {
                                    Aura var67 = this;
                                    Config var68 = var67.x;
                                    Object var69 = var68.getValue();
                                    Boolean var70 = (Boolean)var69;
                                    boolean var71 = var70;
                                    if (!var71) {
                                       break label178;
                                    }
                                    break label142;
                                 }

                                 if (var9.getOwnerUuid() != null) {
                                    UUID var64 = var9.getOwnerUuid();
                                    UUID var138 = MINECRAFTCLIENT.player.getUuid();
                                    if (var64.equals(var138)) {
                                       return false;
                                    }
                                 }
                              }

                              Aura var173 = this;
                              Config var174 = var173.x;
                              Object var175 = var174.getValue();
                              Boolean var176 = (Boolean)var175;
                              boolean var177 = var176;
                              if (!var177) {
                                 break label178;
                              }
                           }

                           label124: {
                              label181: {
                                 if (var1 instanceof EndermanEntity) {
                                    if (!((EndermanEntity)var1).isAngry()) {
                                       return false;
                                    }

                                    Entity var78 = var1;
                                    boolean var79 = var78 instanceof ZombifiedPiglinEntity;
                                    if (!var79) {
                                       break label181;
                                    }
                                 } else {
                                    Entity var178 = var1;
                                    boolean var179 = var178 instanceof ZombifiedPiglinEntity;
                                    if (!var179) {
                                       break label181;
                                    }
                                 }

                                 if (!((ZombifiedPiglinEntity)var1).isAttacking()) {
                                    return false;
                                 }

                                 Entity var85 = var1;
                                 boolean var86 = var85 instanceof WolfEntity;
                                 if (!var86) {
                                    break label144;
                                 }
                                 break label124;
                              }

                              Entity var180 = var1;
                              boolean var181 = var180 instanceof WolfEntity;
                              if (!var181) {
                                 break label144;
                              }
                           }

                           if (!((WolfEntity)var1).isAttacking()) {
                              return false;
                           }
                        }

                        Entity var182 = var1;
                        boolean var183 = var182 instanceof PlayerEntity;
                        if (!var183) {
                           break label177;
                        }
                        break label145;
                     }

                     Entity var92 = var1;
                     boolean var93 = var92 instanceof PlayerEntity;
                     if (!var93) {
                        break label177;
                     }
                  }

                  PlayerEntity var160 = (PlayerEntity)var1;
                  MsgManager var96 = Managers.msgManager;
                  Text var140 = var160.getName();
                  if (var96.method567(var140)) {
                     return false;
                  }

                  Aura var99 = this;
                  Config var100 = var99.config10;
                  Object var101 = var100.getValue();
                  IgnoreBreakEnum var141 = IgnoreBreakEnum.Ignore;
                  if (var101 != var141) {
                     break label176;
                  }
                  break label147;
               }

               Aura var184 = this;
               Config var185 = var184.config10;
               Object var186 = var185.getValue();
               IgnoreBreakEnum var189 = IgnoreBreakEnum.Ignore;
               if (var186 != var189) {
                  break label176;
               }
            }

            if (this.method938(var1)) {
               return false;
            }

            Entity var104 = var1;
            boolean var105 = var104 instanceof AnimalEntity;
            if (!var105) {
               return true;
            }
            break label149;
         }

         Entity var187 = var1;
         boolean var188 = var187 instanceof AnimalEntity;
         if (!var188) {
            return true;
         }
      }

      AnimalEntity var161 = (AnimalEntity)var1;
      switch ((BabyAdultEnum2)this.z.getValue()) {
         case Baby:
            if (!var161.isBaby()) {
               return false;
            }
            break;
         case Adult:
            if (var161.isBaby()) {
               return false;
            }
            break;
         default:
            return true;
      }

      return true;
   }

   public boolean method936(Entity var1) {
      if (MINECRAFTCLIENT.player == null) {
         return false;
      }

      Vec3d var10 = MINECRAFTCLIENT.player.getEyePos();
      return this.method992(var1, var10);
   }

   private boolean method937(Entity var1) {
      if (var1 instanceof PlayerEntity var3) {
         if (!this.n.getValue()) {
            return false;
         } else if (var3.isCreative()) {
            return false;
         } else {
            return this.v.getValue() ? method917(var3) : true;
         }
      } else {
         if (var1 instanceof SlimeEntity) {
            return this.j.getValue();
         }

         if (!(var1 instanceof VillagerEntity)) {
            if (var1 instanceof WanderingTraderEntity) {
               Aura var56 = this;
               Config var57 = var56.k;
               Object var58 = var57.getValue();
               Boolean var59 = (Boolean)var58;
               return var59;
            } else if (var1 instanceof AnimalEntity) {
               return this.l.getValue();
            } else {
               return var1 instanceof MobEntity ? this.m.getValue() : false;
            }
         } else {
            Aura var51 = this;
            Config var52 = var51.k;
            Object var53 = var52.getValue();
            Boolean var54 = (Boolean)var53;
            return var54;
         }
      }
   }

   private boolean isFlag765() {
      ItemStack var4 = MINECRAFTCLIENT.player.getMainHandStack();
      if (SpearFix.method499(var4)) {
         return false;
      }

      Item var5 = var4.getItem();

      return switch ((SwordAxeEnum)this.config2.getValue()) {
         case Sword -> var5 instanceof SwordItem;
         case Axe -> var5 instanceof AxeItem;
         case Mace -> var5 instanceof MaceItem;
         case Trident -> var5 instanceof TridentItem;
         case All -> {
            if (var5 instanceof SwordItem || var5 instanceof AxeItem || var5 instanceof MaceItem || var5 instanceof TridentItem) {
               yield true;
            } else if (var5 instanceof PickaxeItem) {
               if (this.method396() == -1) {
                  yield true;
               } else {
                  yield false;
               }
            } else {
               yield false;
            }
         }
         case Any -> true;
         default -> {
            Object var2 = null;
            Object var3 = null;
            MatchException var19 = new MatchException((String)var2, (Throwable)var3);
            throw var19;
         }
      };
   }

   private int method396() {
      for (int var3 = 0; var3 < 9; var3++) {
         PlayerInventory var8 = MINECRAFTCLIENT.player.getInventory();
         int var17 = var3;
         Item var4 = var8.getStack(var17).getItem();
         if (var4 instanceof SwordItem) {
            return var3;
         }

         if (var4 instanceof AxeItem) {
            return var3;
         }
      }

      return -1;
   }

   private boolean method938(Entity var1) {
      if (var1 instanceof PlayerEntity var4) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         DamageSources var14 = MINECRAFTCLIENT.world.getDamageSources();
         ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
         DamageSource var5 = var14.playerAttack(var18);
         PlayerEntity var16 = var4;
         DamageSource var19 = var5;
         return var16.blockedByShield(var19);
      } else {
         return false;
      }
   }

   private int method397() {
      ScreenHotbarEnum var13 = this.config9.getValue();
      Helper112 var1 = new Helper112(var1x -> {
         Item var5 = var1x.getItem();

         return switch ((SwordAxeEnum)this.config2.getValue()) {
            case Sword -> var5 instanceof SwordItem;
            case Axe -> var5 instanceof AxeItem;
            case Mace -> var5 instanceof MaceItem;
            case Trident -> var5 instanceof TridentItem;
            case All -> {
               if (var5 instanceof SwordItem || var5 instanceof AxeItem || var5 instanceof MaceItem) {
                  yield true;
               } else if (var5 instanceof TridentItem) {
                  yield true;
               } else {
                  yield false;
               }
            }
            case Any -> {
               if (!var1x.isEmpty()) {
                  yield true;
               } else {
                  yield false;
               }
            }
            default -> {
               Object var3 = null;
               Object var4x = null;
               MatchException var22 = new MatchException((String)var3, (Throwable)var4x);
               throw var22;
            }
         };
      }, var13);
      Helper112 var4 = var1.getHelper1121968();
      int var9;
      if (var4.isFlag84()) {
         var9 = var4.method76();
      } else {
         var9 = -1;
      }

      return var9;
   }

   private int method398() {
      for (int var3 = 0; var3 < 9; var3++) {
         PlayerInventory var7 = MINECRAFTCLIENT.player.getInventory();
         int var13 = var3;
         if (var7.getStack(var13).getItem() instanceof AxeItem) {
            return var3;
         }
      }

      return -1;
   }

   private void setValue199(int var1) {
      int var5 = Managers.manager6.method77();
      if (var1 >= 9) {
         ScreenHotbarEnum var8 = ScreenHotbarEnum.Pick;
         int var4 = var5;
         boolean var9 = var8.swapTo(var1, var4);
      } else {
         ScreenHotbarEnum var13 = this.config9.getValue();
         int var17 = var5;
         boolean var14 = var13.swapTo(var1, var17);
      }
   }

   private void setValue624(int var1) {
      int var5 = Managers.manager6.method77();
      ScreenHotbarEnum var10 = this.config9.getValue();
      int var4 = var5;
      boolean var11 = var10.swapTo(var1, var4);
      Object var14 = this.config9.getValue();
      ScreenHotbarEnum var20 = ScreenHotbarEnum.Hotbar;
      if (var14 == var20 && var1 >= 0 && var1 < 9) {
         MINECRAFTCLIENT.player.getInventory().selectedSlot = var1;
      }
   }

   private void setValue625(int var1) {
      int var5 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
      if (var1 >= 9) {
         ScreenHotbarEnum var14 = ScreenHotbarEnum.Pick;
         int var17 = var5;
         var14.swapBack(var1, var17);
      } else {
         ScreenHotbarEnum var13 = this.config9.getValue();
         int var4 = var5;
         var13.swapBack(var1, var4);
      }
   }

   private void execute62() {
      Object var4 = this.config8.getValue();
      NoneSilentEnum var2 = NoneSilentEnum.SwapBack;
      if (var4 == var2 && this.e != -1) {
         int var11 = this.e;
         this.setValue624(var11);
         this.e = -1;
      }
   }

   private void execute948() {
      int[] var1 = Helper51.ARRAY1;
      int var13 = this.config7.getValue().ordinal();
      switch (var1[var13]) {
         case 1:
            ClientPlayerEntity var7 = MINECRAFTCLIENT.player;
            Hand var15 = Hand.MAIN_HAND;
            var7.swingHand(var15);
            break;
         case 2:
            SingleplayerManager var5 = Managers.singleplayerManager;
            Hand var3 = Hand.MAIN_HAND;
            HandSwingC2SPacket var14 = new HandSwingC2SPacket(var3);
            var5.setValue612(var14);
            break;
         case 3:
            ClientPlayerEntity var9 = MINECRAFTCLIENT.player;
            Hand var16 = Hand.MAIN_HAND;
            var9.swingHand(var16, false);
      }
   }

   private boolean getBoolean814() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         ClientWorld var8 = MINECRAFTCLIENT.world;
         Box var12 = MINECRAFTCLIENT.player.getBoundingBox();
         return var8.getStatesInBox(var12).anyMatch(var0 -> {
            Block var2 = Blocks.COBWEB;
            return var0.isOf(var2);
         });
      } else {
         return false;
      }
   }

   private boolean isFlag767() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         double var12 = MINECRAFTCLIENT.player.getX();
         double var32 = MINECRAFTCLIENT.player.getBoundingBox().minY;
         double var35 = MINECRAFTCLIENT.player.getZ();
         BlockPos var5 = BlockPos.ofFloored(var12, var32, var35);
         ClientWorld var16 = MINECRAFTCLIENT.world;
         BlockPos var2 = var5;
         BlockState var17 = var16.getBlockState(var2);
         Block var29 = Blocks.WATER;
         boolean var28;
         if (!var17.isOf(var29)) {
            if (MINECRAFTCLIENT.player.isTouchingWater()) {
               var28 = true;
            } else {
               var28 = false;
            }
         } else {
            var28 = true;
         }

         boolean var27;
         if (!var28) {
            if (MINECRAFTCLIENT.player.isInLava()) {
               var27 = true;
            } else {
               var27 = false;
            }
         } else {
            var27 = true;
         }

         return var27;
      } else {
         return false;
      }
   }

   private static boolean method917(LivingEntity var0) {
      Iterator var2 = var0.getArmorItems().iterator();

      while (var2.hasNext()) {
         if (!((ItemStack)var2.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private Comparator<Entity> getComparator993() {
      return switch ((LowestDistanceHighestDistanceEnum)this.config11.getValue()) {
         case LowestDistance -> Comparator.comparingDouble(var0 -> MINECRAFTCLIENT.player.squaredDistanceTo(var0));
         case HighestDistance -> (var0, var1) -> {
            double var7 = MINECRAFTCLIENT.player.squaredDistanceTo(var1);
            double var11 = MINECRAFTCLIENT.player.squaredDistanceTo(var0);
            return Double.compare(var7, var11);
         };
         case LowestHealth -> Comparator.comparingDouble(var0 -> {
            float var7;
            if (var0 instanceof LivingEntity) {
               var7 = Helper88.method989(var0);
            } else {
               var7 = 3.4028235E38F;
            }

            return var7;
         });
         case HighestHealth -> (var0, var1) -> {
            float var10x;
            if (var1 instanceof LivingEntity) {
               var10x = Helper88.method989((LivingEntity)var1);
            } else {
               var10x = 0.0F;
            }

            float var12;
            if (var0 instanceof LivingEntity) {
               var12 = Helper88.method989((LivingEntity)var0);
            } else {
               var12 = 0.0F;
            }

            return Float.compare(var10x, var12);
         };
         case ClosestAngle -> (var0, var1) -> {
            float[] var6 = Helper110.method1962(var0.getPos());
            float[] var7 = Helper110.method1962(var1.getPos());
            float var18 = var6[0];
            float var36 = MINECRAFTCLIENT.player.getYaw();
            double var8 = Math.abs(MathHelper.wrapDegrees(var18 - var36));
            float var25 = var7[0];
            float var40 = MINECRAFTCLIENT.player.getYaw();
            double var10x = Math.abs(MathHelper.wrapDegrees(var25 - var40));
            double var31 = var8;
            double var4 = var10x;
            return Double.compare(var31, var4);
         };
         default -> {
            Object var2 = null;
            Object var3 = null;
            MatchException var10 = new MatchException((String)var2, (Throwable)var3);
            throw var10;
         }
      };
   }

   private static Vec3d method994(Box var0, Vec3d var1) {
      double var8 = var0.minX;
      double var12 = var1.x;
      double var21 = var0.maxX;
      double var14 = Math.min(var12, var21);
      double var10 = Math.max(var8, var14);
      double var17 = var0.minY;
      double var24 = var1.y;
      double var33 = var0.maxY;
      double var26 = Math.min(var24, var33);
      double var19 = Math.max(var17, var26);
      double var29 = var0.minZ;
      double var36 = var1.z;
      double var40 = var0.maxZ;
      double var38 = Math.min(var36, var40);
      double var31 = Math.max(var29, var38);
      return new Vec3d(var10, var19, var31);
   }

   public Entity getEntity350() {
      Entity var8;
      if (this.i.isEmpty()) {
         var8 = null;
      } else {
         var8 = this.i.get(0);
      }

      return var8;
   }

   public Entity getEntity384() {
      return this.getEntity350();
   }

   @Override
   public String getModuleData() {
      Entity var2 = this.getEntity350();
      String var7;
      if (var2 != null) {
         var7 = var2.getName().getString();
      } else {
         var7 = null;
      }

      return var7;
   }

   static {
      Random var7 = new Random();
      RANDOM16 = var7;
   }
}
