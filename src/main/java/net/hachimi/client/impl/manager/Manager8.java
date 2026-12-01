package net.hachimi.client.impl.manager;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.LastSpoofedYawInterface;
import net.hachimi.client.api.enums.DisableLimitEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent5;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.EntityOnTravelRotationEvent;
import net.hachimi.client.impl.event.GrimTestEvent;
import net.hachimi.client.impl.event.KeyboardInputTickPreEvent;
import net.hachimi.client.impl.event.LivingEntityJumpGetYawEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.client.impl.module.AntiCheat;
import net.hachimi.client.impl.module.ElytraFly;
import net.hachimi.client.impl.module.FakeFly;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper107;
import net.hachimi.client.util.Helper110;
import net.hachimi.client.util.Helper40;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Manager8 implements Interface30 {
   private final List<Helper40> list;
   public boolean flag;
   private float floatVal;
   private float floatVal1;
   private double doubleVal;
   private double doubleVal2;
   private double doubleVal3;
   private Helper40 helper40;
   boolean flag4;
   private float floatVal5;
   private float floatVal6;
   private boolean flag7;
   private float floatVal8;
   private float floatVal9;
   private float floatVal10;
   private Helper40 helper4011;
   private int intVal;
   private String string;
   private Helper40 helper4012;
   private float floatVal13;
   private float floatVal14;
   private static final float FLOATVAL = 360.0F;
   private static final float FLOATVAL15 = 1.0F;
   private static final float FLOATVAL16 = 5.0F;
   private static final float FLOATVAL17 = 1.25F;
   private static final float FLOATVAL18 = 2.5F;
   private static final int INTVAL = 2147483646;
   private Helper40 helper4019;
   private boolean flag20;
   private boolean flag21;

   public Manager8() {
      CopyOnWriteArrayList var2 = new CopyOnWriteArrayList();
      this.list = var2;
      this.doubleVal = 0.0 / 0.0;
      this.doubleVal2 = 0.0 / 0.0;
      this.doubleVal3 = 0.0 / 0.0;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.floatVal = 0.0F;
      this.floatVal1 = 0.0F;
      this.doubleVal = 0.0 / 0.0;
      this.doubleVal2 = 0.0 / 0.0;
      this.doubleVal3 = 0.0 / 0.0;
      Object var21 = null;
      this.helper40 = (Helper40)var21;
      Object var22 = null;
      this.helper4011 = (Helper40)var22;
      this.list.clear();
      this.flag4 = false;
      this.flag7 = false;
   }

   @EventListener(priority = 99999)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3) {
         AntiCheat var4 = AntiCheat.getAntiCheatModule756();
         Manager8 var7 = this;
         boolean var11;
         if (var4 != null && var4.isFlag773()) {
            var11 = true;
         } else {
            var11 = false;
         }

         var7.flag = var11;
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof PlayerMoveC2SPacket var5) {
               if (var5.changesPosition()) {
                  PlayerMoveC2SPacket var3 = var5;
                  double var41 = this.doubleVal;
                  double var27 = var3.getX(var41);
                  this.doubleVal = var27;
                  PlayerMoveC2SPacket var29 = var5;
                  double var44 = this.doubleVal2;
                  double var30 = var29.getY(var44);
                  this.doubleVal2 = var30;
                  PlayerMoveC2SPacket var32 = var5;
                  double var47 = this.doubleVal3;
                  double var33 = var32.getZ(var47);
                  this.doubleVal3 = var33;
               }

               if (var5.changesLook()) {
                  PlayerMoveC2SPacket var35 = var5;
                  float var50 = this.floatVal;
                  float var36 = var35.getYaw(var50);
                  this.floatVal = var36;
                  PlayerMoveC2SPacket var37 = var5;
                  float var52 = this.floatVal1;
                  float var38 = var37.getPitch(var52);
                  this.floatVal1 = var38;
                  float var26 = this.floatVal;
                  float var40 = this.floatVal1;
                  Helper110.method682(var26, var40);
               }
            }
         }
      }
   }

   @EventListener(priority = -2147483648)
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            boolean var55 = Helper107.method1028(1.0);
            this.flag20 = var55;
            AntiCheat var11 = AntiCheat.getAntiCheatModule756();
            Manager8 var19 = this;
            boolean var84;
            if (var11 != null) {
               if (var11.isFlag773()) {
                  var84 = true;
               } else {
                  var84 = false;
               }
            } else {
               var84 = false;
            }

            label39: {
               var19.flag = var84;
               float var12 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedYaw();
               float var13 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedPitch();
               float var29 = this.floatVal;
               float var59 = var12;
               if (var29 == var59) {
                  float var32 = this.floatVal1;
                  float var60 = var13;
                  if (var32 == var60) {
                     break label39;
                  }

                  AntiCheat var34 = var11;
                  if (var34 == null) {
                     break label39;
                  }
               } else {
                  AntiCheat var93 = var11;
                  if (var93 == null) {
                     break label39;
                  }
               }

               DisableLimitEnum var36 = var11.getDisableLimitEnum774();
               DisableLimitEnum var61 = DisableLimitEnum.Disable;
               if (var36 != var61) {
                  SingleplayerManager var37 = Managers.singleplayerManager;
                  double var85 = this.method138();
                  double var87 = this.method139();
                  double var89 = this.method140();
                  float var8 = var12;
                  float var9 = var13;
                  boolean var92 = MINECRAFTCLIENT.player.isOnGround();
                  Full var62 = new Full(var85, var87, var89, var8, var9, var92);
                  var37.setValue612(var62);
               }
            }

            this.list.clear();
            if (this.helper40 == null) {
               this.flag4 = false;
               Object var77 = null;
               this.helper4011 = (Helper40)var77;
               float var80 = MINECRAFTCLIENT.player.getYaw();
               this.floatVal5 = var80;
               float var83 = MINECRAFTCLIENT.player.getPitch();
               this.floatVal6 = var83;
            } else {
               this.flag4 = true;
               Helper40 var65 = this.helper40;
               this.helper4011 = var65;
               float var68 = this.helper40.method671();
               this.floatVal5 = var68;
               float var71 = this.helper40.method672();
               this.floatVal6 = var71;
               List var47 = this.list;
               Helper40 var73 = this.helper40;
               boolean var48 = var47.remove(var73);
               Object var74 = null;
               this.helper40 = (Helper40)var74;
               this.intVal = 0;
            }
         }
      }
   }

   @EventListener
   public void onEntityEvent(EntityEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.flag4) {
            var1.cancel();
            float var64 = this.floatVal5;
            var1.setValue358(var64);
            float var66 = this.floatVal6;
            var1.setValue364(var66);
         }

         float var6 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedYaw();
         float var7 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedPitch();
         float var31 = var1.method137();
         float var67 = var6;
         double var8 = var31 - var67;
         float var36 = var1.method363();
         float var68 = var7;
         double var10 = var36 - var68;
         if (var8 == 0.0 && var10 == 0.0) {
            float var47 = var1.method137();
            float var70 = this.floatVal;
            double var12 = var47 - var70;
            float var52 = var1.method363();
            float var72 = this.floatVal1;
            double var14 = var52 - var72;
            if (var12 == 0.0) {
               if (var14 != 0.0) {
                  EntityEvent var62 = var1;
                  boolean var73 = true;
                  var62.setValue88(var73);
                  EntityEvent var63 = var1;
                  var63.cancel();
               }
            } else {
               EntityEvent var74 = var1;
               boolean var76 = true;
               var74.setValue88(var76);
               EntityEvent var75 = var1;
               var75.cancel();
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent5(ClientPlayerEntitySendMovementPacketEvent5 var1) {
      if (MINECRAFTCLIENT.player != null) {
         StageEvent.EventStage var6 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var6 == var3) {
            float var20 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedYaw();
            this.floatVal8 = var20;
            float var24 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedPitch();
            this.floatVal9 = var24;
            int var11 = MINECRAFTCLIENT.player.age;
            int var25 = Helper110.intVal;
            if (var11 != var25) {
               Helper110.intVal = MINECRAFTCLIENT.player.age;
               float var16 = this.floatVal;
               float var27 = this.floatVal1;
               Helper110.method682(var16, var27);
            }
         }
      }
   }

   @EventListener
   public void onKeyboardInputTickPreEvent(KeyboardInputTickPreEvent var1) {
      StageEvent.EventStage var11 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.POST;
      if (var11 == var3 && this.flag4 && this.flag && MINECRAFTCLIENT.player != null) {
         float var6 = MINECRAFTCLIENT.player.input.movementForward;
         float var7 = MINECRAFTCLIENT.player.input.movementSideways;
         float var28 = MINECRAFTCLIENT.player.getYaw();
         float var42 = this.floatVal5;
         float var8 = (var28 - var42) * 0.017453292F;
         float var9 = MathHelper.cos(var8);
         float var10 = MathHelper.sin(var8);
         Input var37 = MINECRAFTCLIENT.player.input;
         float var44 = var7;
         float var4 = var9;
         float var45 = var44 * var4;
         float var54 = var6;
         float var5 = var10;
         float var55 = var54 * var5;
         float var48 = Math.round(var45 - var55);
         var37.movementSideways = var48;
         Input var40 = MINECRAFTCLIENT.player.input;
         float var49 = var6;
         float var56 = var9;
         float var50 = var49 * var56;
         float var57 = var7;
         float var59 = var10;
         float var58 = var57 * var59;
         float var53 = Math.round(var50 + var58);
         var40.movementForward = var53;
      }
   }

   private boolean isFlag84() {
      FakeFly var2 = FakeFly.getFakeFlyModule1383();
      ElytraFly var3;
      if (var2 != null) {
         if (var2.isFlag84() && var2.config9.getValue()) {
            return true;
         }

         ElytraFly var13 = ElytraFly.getElytraFlyModule1374();
         var3 = var13;
         ElytraFly var14 = var3;
         if (var14 == null) {
            return false;
         }
      } else {
         ElytraFly var25 = ElytraFly.getElytraFlyModule1374();
         var3 = var25;
         ElytraFly var26 = var3;
         if (var26 == null) {
            return false;
         }
      }

      return var3.isFlag84() && var3.r.getValue() && var3.isFlag765();
   }

   @EventListener
   public void onEntityOnTravelRotationEvent(EntityOnTravelRotationEvent var1) {
      if (this.flag4) {
         if (!this.flag) {
            if (this.isFlag84()) {
               EntityOnTravelRotationEvent var9 = var1;
               Manager8 var3 = this;
               float var12 = var3.floatVal5;
               var9.setValue358(var12);
               EntityOnTravelRotationEvent var10 = var1;
               Manager8 var13 = this;
               float var14 = var13.floatVal6;
               var10.setValue364(var14);
               EntityOnTravelRotationEvent var11 = var1;
               var11.cancel();
            }
         } else {
            EntityOnTravelRotationEvent var16 = var1;
            Manager8 var15 = this;
            float var19 = var15.floatVal5;
            var16.setValue358(var19);
            EntityOnTravelRotationEvent var17 = var1;
            Manager8 var20 = this;
            float var21 = var20.floatVal6;
            var17.setValue364(var21);
            EntityOnTravelRotationEvent var18 = var1;
            var18.cancel();
         }
      }
   }

   @EventListener
   public void onLivingEntityJumpGetYawEvent(LivingEntityJumpGetYawEvent var1) {
      if (this.flag4 && this.flag) {
         float var9 = this.floatVal5;
         var1.setValue358(var9);
         var1.cancel();
      }
   }

   @EventListener
   public void onGrimTestEvent(GrimTestEvent var1) {
      if (this.flag4) {
         if (!this.flag) {
            if (!this.isFlag84()) {
               return;
            }

            GrimTestEvent var9 = var1;
            LivingEntity var10 = var9.livingEntity;
            MinecraftClient var3 = MINECRAFTCLIENT;
            ClientPlayerEntity var14 = var3.player;
            if (var10 != var14) {
               return;
            }
         } else {
            GrimTestEvent var20 = var1;
            LivingEntity var21 = var20.livingEntity;
            MinecraftClient var19 = MINECRAFTCLIENT;
            ClientPlayerEntity var22 = var19.player;
            if (var21 != var22) {
               return;
            }
         }

         float var16 = this.floatVal5;
         var1.floatVal = var16;
         float var18 = this.floatVal6;
         var1.floatVal1 = var18;
         var1.cancel();
      }
   }

   public void setValue681(Helper40 var1) {
      if (AntiCheat.getAntiCheatModule756() != null && AntiCheat.getAntiCheatModule756().isFlag775()) {
         double var10 = Math.pow(MINECRAFTCLIENT.options.getMouseSensitivity().getValue() * 0.6 + 0.2, 3.0) * 1.2;
         double var57 = var1.method671();
         float var94 = var1.method671();
         float var107 = this.floatVal;
         double var96 = var94 - var107;
         double var8 = var10;
         double var98 = var96 % var8;
         float var61 = (float)(var57 - var98);
         var1.setValue669(var61);
         double var64 = var1.method672();
         float var101 = var1.method672();
         float var109 = this.floatVal1;
         double var103 = var101 - var109;
         double var110 = var10;
         double var105 = var103 % var110;
         float var68 = (float)(var64 - var105);
         var1.setValue670(var68);
      }

      label30: {
         if (this.helper40 != null) {
            int var34 = var1.method668();
            int var71 = this.helper40.method668();
            if (var34 < var71) {
               if (var1.method668() == 2147483647) {
                  Manager8 var113 = this;
                  Helper40 var114 = var1;
                  var113.helper40 = var114;
               }
               break label30;
            }
         }

         Manager8 var37 = this;
         Helper40 var73 = var1;
         var37.helper40 = var73;
      }

      if (var1.method668() == 2147483647) {
         this.helper4011 = var1;
         float var77 = var1.method671();
         this.floatVal5 = var77;
         float var79 = var1.method672();
         this.floatVal6 = var79;
      }

      Optional var47 = this.list.stream().filter(var1x -> {
         int var4 = var1.method668();
         int var6 = var1x.method668();
         boolean var5;
         if (var4 == var6) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      }).findFirst();
      Object var82 = null;
      Helper40 var112 = (Helper40)var47.orElse(var82);
      if (var112 == null) {
         boolean var55 = this.list.add(var1);
      } else {
         Helper40 var51 = var112;
         float var84 = var1.method671();
         var51.setValue669(var84);
         Helper40 var52 = var112;
         float var86 = var1.method672();
         var52.setValue670(var86);
      }
   }

   public void method682(float var1, float var2) {
      if (MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.player.setYaw(var1);
         ClientPlayerEntity var11 = MINECRAFTCLIENT.player;
         float var13 = MathHelper.clamp(var2, -90.0F, 90.0F);
         var11.setPitch(var13);
      }
   }

   public void method683(float var1, float var2) {
      if (MINECRAFTCLIENT.player != null) {
         SingleplayerManager var12 = Managers.singleplayerManager;
         double var15 = this.method138();
         double var17 = this.method139();
         double var19 = this.method140();
         boolean var22 = MINECRAFTCLIENT.player.isOnGround();
         Full var4 = new Full(var15, var17, var19, var1, var2, var22);
         var12.setValue612(var4);
         this.flag7 = true;
      }
   }

   public void execute51() {
      if (MINECRAFTCLIENT.player != null) {
         AntiCheat var9 = AntiCheat.getAntiCheatModule756();
         if (var9 != null) {
            DisableLimitEnum var16 = var9.getDisableLimitEnum774();
            DisableLimitEnum var2 = DisableLimitEnum.Disable;
            if (var16 != var2 && this.flag7) {
               float var10 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedYaw();
               float var11 = ((LastSpoofedYawInterface)MINECRAFTCLIENT.player).getLastSpoofedPitch();
               SingleplayerManager var27 = Managers.singleplayerManager;
               double var31 = this.method138();
               double var33 = this.method139();
               double var35 = this.method140();
               float var6 = var10;
               float var7 = var11;
               boolean var38 = MINECRAFTCLIENT.player.isOnGround();
               Full var29 = new Full(var31, var33, var35, var6, var7, var38);
               var27.setValue612(var29);
               this.flag7 = false;
            }
         }
      }
   }

   public void setValue359(double var1) {
      if (MINECRAFTCLIENT.player != null) {
         SingleplayerManager var11 = Managers.singleplayerManager;
         double var13 = MINECRAFTCLIENT.player.getX();
         double var18 = MINECRAFTCLIENT.player.getY() + var1;
         double var22 = MINECRAFTCLIENT.player.getZ();
         PositionAndOnGround var4 = new PositionAndOnGround(var13, var18, var22, false);
         var11.setValue612(var4);
      }
   }

   public boolean method684(Helper40 var1) {
      if (this.helper40 == var1) {
         Object var9 = null;
         this.helper40 = (Helper40)var9;
      }

      return this.list.remove(var1);
   }

   public void setValue685(Rotation var1) {
      if (this.helper40 != null) {
         int var7 = this.helper40.method668();
         int var12 = var1.method76();
         if (var7 == var12) {
            Object var13 = null;
            this.helper40 = (Helper40)var13;
         }
      }

      boolean var11 = this.list.removeIf(var1x -> {
         int var4 = var1x.method668();
         int var6 = var1.method76();
         boolean var5;
         if (var4 == var6) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
   }

   public boolean method686(int var1) {
      if (this.helper40 != null) {
         int var12 = this.helper40.method668();
         if (var1 < var12) {
            return true;
         }

         Manager8 var7 = this;
         Helper40 var8 = var7.helper4011;
         if (var8 == null) {
            return false;
         }
      } else {
         Manager8 var16 = this;
         Helper40 var17 = var16.helper4011;
         if (var17 == null) {
            return false;
         }
      }

      int var15 = this.helper4011.method668();
      boolean var10;
      if (var1 < var15) {
         var10 = true;
      } else {
         var10 = false;
      }

      return var10;
   }

   public boolean isFlag86() {
      boolean var4;
      if (this.intVal > 10) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public boolean isFlag87() {
      boolean var5;
      if (!this.flag4) {
         if (this.helper4011 != null) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = true;
      }

      return var5;
   }

   public float method137() {
      float var9;
      if (this.flag4) {
         var9 = this.floatVal5;
      } else if (this.helper4011 != null) {
         var9 = this.helper4011.method671();
      } else {
         var9 = this.floatVal;
      }

      return var9;
   }

   public float method363() {
      float var9;
      if (this.flag4) {
         var9 = this.floatVal6;
      } else if (this.helper4011 != null) {
         var9 = this.helper4011.method672();
      } else {
         var9 = this.floatVal1;
      }

      return var9;
   }

   public float method366() {
      return this.floatVal;
   }

   public float method429() {
      return MathHelper.wrapDegrees(this.floatVal);
   }

   public float method687() {
      return this.floatVal1;
   }

   public double method138() {
      double var7;
      if (Double.isNaN(this.doubleVal)) {
         var7 = MINECRAFTCLIENT.player.getX();
      } else {
         var7 = this.doubleVal;
      }

      return var7;
   }

   public double method139() {
      double var6;
      if (Double.isNaN(this.doubleVal2)) {
         var6 = MINECRAFTCLIENT.player.getY();
      } else {
         var6 = this.doubleVal2;
      }

      return var6;
   }

   public double method140() {
      double var8;
      if (Double.isNaN(this.doubleVal3)) {
         var8 = MINECRAFTCLIENT.player.getZ();
      } else {
         var8 = this.doubleVal3;
      }

      return var8;
   }

   public Helper40 getHelper40688() {
      return this.helper40;
   }

   private Helper40 getHelper40689() {
      Helper40 var3 = null;
      int var4 = -2147483648;

      for (Helper40 var6 : this.list) {
         int var17 = var6.method668();
         int var2 = var4;
         if (var17 >= var2) {
            var3 = var6;
            var4 = var6.method668();
         }
      }

      return var3;
   }

   private Vec3d method690(float var1, Vec3d var2, float var3) {
      double var12 = var2.lengthSquared();
      if (var12 < 1.0E-7) {
         return Vec3d.ZERO;
      }

      Vec3d var35;
      if (var12 > 1.0) {
         var35 = var2.normalize();
      } else {
         var35 = var2;
      }

      double var36 = var3;
      Vec3d var14 = var35.multiply(var36);
      float var15 = MathHelper.sin(var1 * 0.017453292F);
      float var16 = MathHelper.cos(var1 * 0.017453292F);
      double var43 = var14.x;
      double var49 = var16;
      double var45 = var43 * var49;
      double var52 = var14.z;
      double var59 = var15;
      double var54 = var52 * var59;
      double var47 = var45 - var54;
      double var57 = var14.y;
      double var62 = var14.z;
      double var68 = var16;
      double var64 = var62 * var68;
      double var71 = var14.x;
      double var75 = var15;
      double var73 = var71 * var75;
      double var66 = var64 + var73;
      return new Vec3d(var47, var57, var66);
   }

   public void method691(String var1, float var2, float var3) {
      this.method693(var1, var2, var3, 360.0F, 1.0F, true);
   }

   public void method692(String var1, float var2, float var3, float var4, float var5) {
      this.method693(var1, var2, var3, var4, var5, true);
   }

   public void method693(String var1, float var2, float var3, float var4, float var5, boolean var6) {
      String var73 = this.string;
      if (!var1.equals(var73)) {
         this.string = var1;
         this.floatVal13 = 0.0F;
         this.floatVal14 = 0.0F;
      }

      Helper40 var77 = new Helper40(2147483646, var2, var3);
      this.helper4012 = var77;
      float var12 = this.floatVal;
      float var13 = this.floatVal1;
      float var78 = var12;
      float var14 = MathHelper.wrapDegrees(var2 - var78);
      float var79 = var13;
      float var15 = var3 - var79;
      float var81 = this.floatVal13;
      float var119 = var14;
      float var82 = method129(var81, var119, var5);
      this.floatVal13 = var82;
      float var84 = this.floatVal14;
      float var120 = var15;
      float var85 = method129(var84, var120, var5);
      this.floatVal14 = var85;
      float var16 = MathHelper.clamp(this.floatVal13, var4, var4);
      float var17 = MathHelper.clamp(this.floatVal14, var4, var4);
      float var44 = var12;
      float var88 = var16;
      float var18 = var44 + var88;
      float var46 = var13;
      float var89 = var17;
      float var19 = MathHelper.clamp(var46 + var89, -90.0F, 90.0F);
      if (var6) {
         float var95 = (float)(Math.random() * 1.25);
         float var20 = 1.25F + var95;
         float var100 = (float)(Math.random() * 1.25);
         float var21 = 1.25F + var100;
         float var54 = var18;
         float var117;
         if (Math.random() < 0.5) {
            var117 = var20;
         } else {
            var117 = var20;
         }

         var18 = var54 + var117;
         float var56 = var19;
         float var118;
         if (Math.random() < 0.5) {
            var118 = var21;
         } else {
            var118 = var21;
         }

         var19 = MathHelper.clamp(var56 + var118, -90.0F, 90.0F);
      }

      if (this.helper4019 != null) {
         List var62 = this.list;
         Helper40 var109 = this.helper4019;
         if (var62.contains(var109)) {
            Helper40 var65 = this.helper4019;
            float var110 = var18;
            var65.setValue669(var110);
            Helper40 var67 = this.helper4019;
            float var111 = var19;
            var67.setValue670(var111);
         } else {
            Manager8 var69 = this;
            int var135 = 2147483646;
            float var136 = var18;
            float var137 = var19;
            Helper40 var114 = new Helper40(var135, var136, var137);
            var69.helper4019 = var114;
            Manager8 var70 = this;
            List var71 = var70.list;
            Manager8 var115 = this;
            Helper40 var116 = var115.helper4019;
            boolean var72 = var71.add(var116);
         }
      } else {
         Manager8 var138 = this;
         int var145 = 2147483646;
         float var146 = var18;
         float var147 = var19;
         Helper40 var142 = new Helper40(var145, var146, var147);
         var138.helper4019 = var142;
         Manager8 var139 = this;
         List var140 = var139.list;
         Manager8 var143 = this;
         Helper40 var144 = var143.helper4019;
         boolean var141 = var140.add(var144);
      }

      Helper40 var113 = this.helper4019;
      this.setValue681(var113);
   }

   public void setValue55(String var1) {
      String var18 = this.string;
      if (var1.equals(var18)) {
         Object var19 = null;
         this.string = (String)var19;
         Object var20 = null;
         this.helper4012 = (Helper40)var20;
         this.floatVal13 = 0.0F;
         this.floatVal14 = 0.0F;
         if (this.helper4019 != null) {
            Helper40 var12 = this.helper40;
            Helper40 var24 = this.helper4019;
            if (var12 == var24) {
               Object var25 = null;
               this.helper40 = (Helper40)var25;
            }

            List var15 = this.list;
            Helper40 var27 = this.helper4019;
            boolean var16 = var15.remove(var27);
            Object var28 = null;
            this.helper4019 = (Helper40)var28;
         }
      }
   }

   public boolean method56(String var1) {
      return this.method694(var1, 5.0F);
   }

   public boolean method694(String var1, float var2) {
      String var29 = this.string;
      if (!var1.equals(var29) || this.helper4012 == null) {
         return false;
      }

      if (this.helper4019 == null) {
         return false;
      }

      float var14 = this.helper4012.method671();
      float var32 = this.helper4019.method671();
      float var5 = MathHelper.wrapDegrees(var14 - var32);
      float var19 = this.helper4012.method672();
      float var35 = this.helper4019.method672();
      float var6 = var19 - var35;
      boolean var27;
      if (Math.abs(var5) <= var2 && Math.abs(var6) <= var2) {
         var27 = true;
      } else {
         var27 = false;
      }

      return var27;
   }

   private static float method129(float var0, float var1, float var2) {
      float var8 = (var1 - var0) * var2;
      return var0 + var8;
   }
}
