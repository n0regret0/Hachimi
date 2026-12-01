package net.hachimi.client.impl.module;

import net.hachimi.client.api.WasShotInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.CONTROLVANILLAEnum;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;
import net.hachimi.client.api.enums.StaticTimerEnum;
import net.hachimi.client.api.module.Rotation;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.EntityGetPoseHookEvent;
import net.hachimi.client.impl.event.KeyboardInputTickPreEvent;
import net.hachimi.client.impl.event.LivingEntityTickEvent;
import net.hachimi.client.impl.event.MinecraftClient2RunEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper100;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper58;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.FireworkRocketItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class ElytraFly extends Rotation {
   private static ElytraFly elytraFlyModule;
   private final Helper100 helper100;
   private final Helper100 helper1001;
   private final Helper98 helper98;
   public boolean flag;
   public final Config<CONTROLVANILLAEnum> config2;
   public final Config<Float> config6;
   public final Config<Float> config7;
   public final Config<Float> config8;
   public final Config<Boolean> config9;
   public final Config<Boolean> config10;
   public final Config<Boolean> config11;
   public final Config<Boolean> config12;
   public final Config<Boolean> config13;
   public final Config<StaticTimerEnum> config14;
   public final Config<Boolean> z;
   public final Config<Boolean> y;
   public final Config<Boolean> x;
   public final Config<Float> w;
   public final Config<Boolean> v;
   public final Config<Boolean> u;
   public final Config<Boolean> t;
   public final Config<Float> s;
   public final Config<Boolean> r;
   public final Config<Float> q;
   public final Config<Integer> p;
   boolean o;
   private float n;
   private float m;
   private boolean l;
   private boolean k;
   private boolean j;
   private int i;

   public ElytraFly() {
      super("ElytraFly", "Allows you to fly freely using an elytra", COMBATMISCEnum.MOVEMENT, 3000);
      Helper100 var38 = new Helper100();
      this.helper100 = var38;
      Helper100 var39 = new Helper100();
      this.helper1001 = var39;
      Helper98 var40 = new Helper98();
      this.helper98 = var40;
      CONTROLVANILLAEnum var213 = CONTROLVANILLAEnum.CONTROL;
      CONTROLVANILLAEnum[] var292 = CONTROLVANILLAEnum.values();
      EnumConfig var85 = new EnumConfig<>("Mode", "The mode for elytra flight", var213, var292);
      Config var42 = this.register(var85);
      this.config2 = var42;
      Float var217 = 0.1F;
      Float var295 = 2.5F;
      Float var333 = 10.0F;
      NumberConfig var86 = new NumberConfig<>("Speed", "The horizontal flight speed", var217, var295, var333, () -> {
         Object var4 = this.config2.getValue();
         CONTROLVANILLAEnum var2 = CONTROLVANILLAEnum.CONTROL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var44 = this.register(var86);
      this.config6 = var44;
      Float var221 = 0.1F;
      Float var298 = 1.0F;
      Float var335 = 5.0F;
      NumberConfig var87 = new NumberConfig<>("VSpeed", "The vertical flight speed", var221, var298, var335, () -> {
         Object var4 = this.config2.getValue();
         CONTROLVANILLAEnum var2 = CONTROLVANILLAEnum.CONTROL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var46 = this.register(var87);
      this.config7 = var46;
      Float var225 = 0.0F;
      Float var301 = 0.0F;
      Float var337 = 1.0F;
      NumberConfig var88 = new NumberConfig<>("Glide", "Constant glide descent speed", var225, var301, var337, () -> {
         Object var4 = this.config2.getValue();
         CONTROLVANILLAEnum var2 = CONTROLVANILLAEnum.CONTROL;
         boolean var5;
         if (var4 == var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      });
      Config var48 = this.register(var88);
      this.config8 = var48;
      Boolean var229 = false;
      BooleanConfig var89 = new BooleanConfig("NoMove", "Prevent move check", var229, () -> {
         Object var4 = this.config2.getValue();
         CONTROLVANILLAEnum var2 = CONTROLVANILLAEnum.VANILLA;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var50 = this.register(var89);
      this.config9 = var50;
      Boolean var233 = false;
      BooleanConfig var90 = new BooleanConfig("NoAnimation", "No elytra fly animation", var233);
      Config var52 = this.register(var90);
      this.config10 = var52;
      Boolean var237 = true;
      BooleanConfig var91 = new BooleanConfig("SneakingFix", "Fix the sneaking bug", var237);
      Config var54 = this.register(var91);
      this.config11 = var54;
      Boolean var241 = false;
      BooleanConfig var92 = new BooleanConfig("SwapAlternative", "Uses inventory swap for swapping", var241);
      Config var56 = this.register(var92);
      this.config12 = var56;
      Boolean var245 = false;
      BooleanConfig var93 = new BooleanConfig("Freeze", "Freeze when you not moving", var245);
      Config var58 = this.register(var93);
      this.config13 = var58;
      StaticTimerEnum var248 = StaticTimerEnum.Static;
      StaticTimerEnum[] var310 = StaticTimerEnum.values();
      EnumConfig var94 = new EnumConfig<>("FreezeMode", "Freeze mode", var248, var310, () -> this.config13.getValue());
      Config var60 = this.register(var94);
      this.config14 = var60;
      Boolean var252 = true;
      BooleanConfig var95 = new BooleanConfig("NoRotation", "No rotation when you freeze", var252, () -> this.config13.getValue());
      Config var62 = this.register(var95);
      this.z = var62;
      Boolean var256 = false;
      BooleanConfig var96 = new BooleanConfig("Packet", "Uses packet to fly", var256);
      Config var64 = this.register(var96);
      this.y = var64;
      Boolean var260 = false;
      BooleanConfig var97 = new BooleanConfig("GrimV3", "Bypass the packet elytra fly on 2b2t.org", var260, () -> this.getBoolean814());
      Config var66 = this.register(var97);
      this.x = var66;
      Float var263 = 0.0F;
      Float var319 = 5.0F;
      Float var341 = 20.0F;
      NumberConfig var98 = new NumberConfig<>("GrimDelay", "", var263, var319, var341, () -> {
         boolean var9;
         if (this.getBoolean814()) {
            if (this.x.getValue()) {
               var9 = true;
            } else {
               var9 = false;
            }
         } else {
            var9 = false;
         }

         return var9;
      });
      Config var68 = this.register(var98);
      this.w = var68;
      Boolean var267 = false;
      BooleanConfig var99 = new BooleanConfig("AutoJump", "Auto jump when you on ground", var267);
      Config var70 = this.register(var99);
      this.v = var70;
      Boolean var271 = false;
      BooleanConfig var100 = new BooleanConfig("AutoFly", "Auto start flying", var271);
      Config var72 = this.register(var100);
      this.u = var72;
      Boolean var275 = false;
      BooleanConfig var101 = new BooleanConfig("Fireworks", "Uses fireworks when flying", var275);
      Config var74 = this.register(var101);
      this.t = var74;
      Float var279 = 1.0F;
      Float var325 = 4.0F;
      Float var343 = 40.0F;
      NONEDEFAULTEnum var355 = NONEDEFAULTEnum.DEFAULT;
      NumberConfig var102 = new NumberConfig<>("Delay", "Delay to use fireworks in ticks", var279, var325, var343, var355, () -> this.t.getValue());
      Config var76 = this.register(var102);
      this.s = var76;
      Boolean var283 = false;
      BooleanConfig var103 = new BooleanConfig("Rotate", "Rotates the player when moving", var283);
      Config var78 = this.register(var103);
      this.r = var78;
      Float var287 = -90.0F;
      Float var329 = 0.0F;
      Float var345 = 90.0F;
      NumberConfig var104 = new NumberConfig<>("FlyPitch", "Pitch", var287, var329, var345, () -> this.r.getValue());
      Config var80 = this.register(var104);
      this.q = var80;
      Integer var291 = 0;
      Integer var332 = 0;
      Integer var347 = 20;
      NumberConfig var105 = new NumberConfig<>("RotateHold", "Rotates hold ticks", var291, var332, var347, () -> this.r.getValue());
      Config var82 = this.register(var105);
      this.p = var82;
      elytraFlyModule = this;
   }

   public static ElytraFly getElytraFlyModule1374() {
      return elytraFlyModule;
   }

   public float method137() {
      return this.config7.getValue();
   }

   public float method363() {
      return this.config8.getValue();
   }

   public void setValue199(int var1) {
      this.j = true;
      this.i = var1;
   }

   @Override
   public String getModuleData() {
      return this.config2.getValue().name();
   }

   @Override
   public void execute54() {
      this.o = false;
      this.j = false;
   }

   @Override
   public void onDisable() {
      this.j = false;
      if (this.k) {
         Managers.manager4.setValue358(1.0F);
         this.k = false;
      }

      if (this.flag) {
         if (this.p.getValue() > 0) {
            Helper58.intVal = this.p.getValue();
            EventBus var21 = EventBus.INSTANCE;
            Helper58 var35 = Helper58.HELPER58;
            var21.subscribe(var35);
         }

         this.flag = false;
      }

      if (MINECRAFTCLIENT.player != null && this.config11.getValue()) {
         ClientPlayNetworkHandler var32 = MINECRAFTCLIENT.player.networkHandler;
         ClientPlayerEntity var38 = MINECRAFTCLIENT.player;
         Mode var4 = Mode.RELEASE_SHIFT_KEY;
         ClientCommandC2SPacket var37 = new ClientCommandC2SPacket(var38, var4);
         var32.sendPacket(var37);
      }
   }

   public void setValue416(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag415() {
      return this.flag;
   }

   public void execute60() {
      this.execute61();
   }

   @EventListener
   public void onLivingEntityTickEvent(LivingEntityTickEvent var1) {
      if (this.config10.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onEntityGetPoseHookEvent(EntityGetPoseHookEvent var1) {
      if (this.config10.getValue()) {
         var1.cancel();
      }
   }

   @EventListener(priority = -50)
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            this.flag = false;
            this.o = false;
            label105:
            if (!MINECRAFTCLIENT.player.hasVehicle() && !MINECRAFTCLIENT.player.isClimbing() && !MINECRAFTCLIENT.player.isTouchingWater()) {
               ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
               EquipmentSlot var132 = EquipmentSlot.CHEST;
               ItemStack var7 = var26.getEquippedStack(var132);
               ItemStack var28 = var7;
               Item var133 = Items.ELYTRA;
               if (var28.isOf(var133)) {
                  if (ElytraItem.isUsable(var7)) {
                     if (!MINECRAFTCLIENT.player.isOnGround()) {
                        if (this.u.getValue() && !MINECRAFTCLIENT.player.isFallFlying() && MINECRAFTCLIENT.player.checkFallFlying()) {
                           ClientPlayNetworkHandler var48 = MINECRAFTCLIENT.player.networkHandler;
                           ClientPlayerEntity var162 = MINECRAFTCLIENT.player;
                           Mode var5 = Mode.START_FALL_FLYING;
                           ClientCommandC2SPacket var134 = new ClientCommandC2SPacket(var162, var5);
                           var48.sendPacket(var134);
                        }
                     } else {
                        if (!this.v.getValue()) {
                           ElytraFly var49 = this;
                           var49.execute61();
                           return;
                        }

                        MINECRAFTCLIENT.player.jump();
                     }
                     break label105;
                  }

                  ElytraFly var57 = this;
                  boolean var58 = var57.getBoolean814();
                  if (!var58) {
                     break label105;
                  }
               } else {
                  ElytraFly var191 = this;
                  boolean var192 = var191.getBoolean814();
                  if (!var192) {
                     break label105;
                  }
               }

               int var8 = -1;
               byte var130;
               if (this.config12.getValue()) {
                  var130 = 36;
               } else {
                  var130 = 9;
               }

               byte var9 = var130;
               int var10 = 0;

               while (true) {
                  int var66 = var10;
                  byte var135 = var9;
                  if (var66 >= var135) {
                     int var193 = var8;
                     byte var194 = -1;
                     if (var193 == var194) {
                        break label105;
                     }
                     break;
                  }

                  PlayerInventory var69 = MINECRAFTCLIENT.player.getInventory();
                  int var136 = var10;
                  if (var69.getStack(var136).getItem() instanceof ElytraItem) {
                     var8 = var10;
                     int var74 = var8;
                     byte var137 = -1;
                     if (var74 == var137) {
                        break label105;
                     }
                     break;
                  }

                  var10++;
               }

               if (!MINECRAFTCLIENT.player.isOnGround()) {
                  if (this.r.getValue()) {
                     this.execute62();
                  }

                  if (this.x.getValue()) {
                     Helper98 var90 = this.helper98;
                     Float var144 = this.w.getValue() * 50.0F;
                     if (!var90.method1912(var144)) {
                        return;
                     }

                     this.helper98.execute1919();
                  }

                  int var189 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                  if (var8 >= 9) {
                     ClientPlayerInteractionManager var100 = MINECRAFTCLIENT.interactionManager;
                     int var146 = var189;
                     int var156 = var8;
                     SlotActionType var171 = SlotActionType.SWAP;
                     ClientPlayerEntity var178 = MINECRAFTCLIENT.player;
                     var100.clickSlot(var146, var156, 8, var171, var178);
                     ClientPlayerInteractionManager var102 = MINECRAFTCLIENT.interactionManager;
                     int var147 = var189;
                     SlotActionType var172 = SlotActionType.SWAP;
                     ClientPlayerEntity var180 = MINECRAFTCLIENT.player;
                     var102.clickSlot(var147, 6, 8, var172, var180);
                  } else {
                     ClientPlayerInteractionManager var122 = MINECRAFTCLIENT.interactionManager;
                     int var154 = var189;
                     int var170 = var8;
                     SlotActionType var177 = SlotActionType.SWAP;
                     ClientPlayerEntity var188 = MINECRAFTCLIENT.player;
                     var122.clickSlot(var154, 6, var170, var177, var188);
                  }

                  ClientPlayNetworkHandler var104 = MINECRAFTCLIENT.getNetworkHandler();
                  ClientPlayerEntity var166 = MINECRAFTCLIENT.player;
                  Mode var173 = Mode.START_FALL_FLYING;
                  ClientCommandC2SPacket var148 = new ClientCommandC2SPacket(var166, var173);
                  var104.sendPacket(var148);
                  if (this.x.getValue()) {
                     MINECRAFTCLIENT.player.startFallFlying();
                  }

                  this.flag = true;
                  this.execute61();
                  if (var8 >= 9) {
                     ClientPlayerInteractionManager var116 = MINECRAFTCLIENT.interactionManager;
                     int var151 = var189;
                     SlotActionType var174 = SlotActionType.SWAP;
                     ClientPlayerEntity var182 = MINECRAFTCLIENT.player;
                     var116.clickSlot(var151, 6, 8, var174, var182);
                     ClientPlayerInteractionManager var118 = MINECRAFTCLIENT.interactionManager;
                     int var152 = var189;
                     int var159 = var8;
                     SlotActionType var175 = SlotActionType.SWAP;
                     ClientPlayerEntity var184 = MINECRAFTCLIENT.player;
                     var118.clickSlot(var152, var159, 8, var175, var184);
                  } else {
                     ClientPlayerInteractionManager var120 = MINECRAFTCLIENT.interactionManager;
                     int var153 = var189;
                     int var169 = var8;
                     SlotActionType var176 = SlotActionType.SWAP;
                     ClientPlayerEntity var186 = MINECRAFTCLIENT.player;
                     var120.clickSlot(var153, 6, var169, var176, var186);
                  }

                  return;
               }

               if (this.v.getValue()) {
                  MINECRAFTCLIENT.player.jump();
               }

               return;
            }

            ElytraFly var190 = this;
            var190.execute61();
         }
      }
   }

   @EventListener(priority = -100)
   public void onKeyboardInputTickPreEvent(KeyboardInputTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         Object var7 = this.config2.getValue();
         CONTROLVANILLAEnum var3 = CONTROLVANILLAEnum.VANILLA;
         if (var7 == var3 && this.config9.getValue() && this.isFlag765()) {
            MINECRAFTCLIENT.player.input.movementSideways = 0.0F;
            MINECRAFTCLIENT.player.input.movementForward = 0.0F;
         }
      }
   }

   private void execute61() {
      if (!this.isFlag765()) {
         float var106 = MINECRAFTCLIENT.player.getYaw();
         this.m = var106;
         this.n = 0.0F;
      } else {
         if (this.r.getValue()) {
            this.execute62();
         }

         label87: {
            if (this.config13.getValue()
               && !MINECRAFTCLIENT.options.forwardKey.isPressed()
               && !MINECRAFTCLIENT.options.backKey.isPressed()
               && !MINECRAFTCLIENT.options.leftKey.isPressed()
               && !MINECRAFTCLIENT.options.rightKey.isPressed()) {
               boolean var4;
               boolean var5;
               boolean var87;
               label80: {
                  label79: {
                     var4 = MINECRAFTCLIENT.options.jumpKey.isPressed();
                     var5 = MINECRAFTCLIENT.options.sneakKey.isPressed();
                     if (Follower.getFollowerModule1390() != null) {
                        if (Follower.getFollowerModule1390().isFlag764()) {
                           var87 = true;
                           break label80;
                        }

                        boolean var46 = AutoSpear.isFlag764();
                        if (var46) {
                           break label79;
                        }
                     } else {
                        boolean var113 = AutoSpear.isFlag764();
                        if (var113) {
                           break label79;
                        }
                     }

                     var87 = false;
                     break label80;
                  }

                  var87 = true;
               }

               boolean var6 = var87;
               boolean var47 = var4;
               boolean var2 = var5;
               if (var47 != var2) {
                  ElytraFly var114 = this;
                  Config var115 = var114.t;
                  Object var116 = var115.getValue();
                  Boolean var117 = (Boolean)var116;
                  boolean var118 = var117;
                  if (!var118) {
                     return;
                  }
                  break label87;
               }

               if (!var6) {
                  return;
               }
            }

            ElytraFly var49 = this;
            Config var50 = var49.t;
            Object var51 = var50.getValue();
            Boolean var52 = (Boolean)var51;
            boolean var53 = var52;
            if (!var53) {
               return;
            }
         }

         if (!this.isFlag764()) {
            Helper100 var57 = this.helper1001;
            Number var93 = this.s.getValue();
            if (var57.method1912(var93)) {
               int var109 = -1;
               byte var86;
               if (this.config12.getValue()) {
                  var86 = 36;
               } else {
                  var86 = 9;
               }

               byte var110 = var86;
               int var111 = 0;

               while (true) {
                  int var66 = var111;
                  byte var94 = var110;
                  if (var66 >= var94) {
                     int var119 = var109;
                     byte var120 = -1;
                     if (var119 == var120) {
                        return;
                     }
                     break;
                  }

                  PlayerInventory var69 = MINECRAFTCLIENT.player.getInventory();
                  int var95 = var111;
                  if (var69.getStack(var95).getItem() instanceof FireworkRocketItem) {
                     var109 = var111;
                     int var74 = var109;
                     byte var96 = -1;
                     if (var74 == var96) {
                        return;
                     }
                     break;
                  }

                  var111++;
               }

               int var112 = Managers.manager6.method396();
               if (var109 >= 9) {
                  Manager6 var83 = Managers.manager6;
                  int var101 = var109;
                  int var3 = var112;
                  var83.method203(var101, var3);
                  Managers.singleplayerManager.setValue614(var0 -> {
                     Hand var2x = Hand.MAIN_HAND;
                     float var7 = MINECRAFTCLIENT.player.getYaw();
                     float var9 = MINECRAFTCLIENT.player.getPitch();
                     return new PlayerInteractItemC2SPacket(var2x, var0, var7, var9);
                  });
                  Manager6 var85 = Managers.manager6;
                  int var103 = var109;
                  int var108 = var112;
                  var85.method203(var103, var108);
               } else {
                  Manager6 var78 = Managers.manager6;
                  int var98 = var109;
                  var78.setValue83(var98);
                  Managers.singleplayerManager.setValue614(var0 -> {
                     Hand var2x = Hand.MAIN_HAND;
                     float var7 = MINECRAFTCLIENT.player.getYaw();
                     float var9 = MINECRAFTCLIENT.player.getPitch();
                     return new PlayerInteractItemC2SPacket(var2x, var0, var7, var9);
                  });
                  Manager6 var80 = Managers.manager6;
                  int var100 = var112;
                  var80.setValue83(var100);
               }

               this.helper1001.execute1919();
            }
         }
      }
   }

   public void execute62() {
      boolean var83;
      label155: {
         label154: {
            if (Follower.getFollowerModule1390() != null) {
               if (Follower.getFollowerModule1390().isFlag764()) {
                  var83 = true;
                  break label155;
               }

               boolean var12 = AutoSpear.isFlag764();
               if (var12) {
                  break label154;
               }
            } else {
               boolean var125 = AutoSpear.isFlag764();
               if (var125) {
                  break label154;
               }
            }

            var83 = false;
            break label155;
         }

         var83 = true;
      }

      ElytraFly var44;
      boolean var115;
      label158: {
         label143: {
            label159: {
               boolean var123;
               boolean var124;
               label141: {
                  boolean var6;
                  label140: {
                     label139: {
                        var6 = var83;
                        if (!MINECRAFTCLIENT.options.forwardKey.isPressed() && !MINECRAFTCLIENT.options.backKey.isPressed()) {
                           if (MINECRAFTCLIENT.options.leftKey.isPressed()) {
                              MinecraftClient var128 = MINECRAFTCLIENT;
                              GameOptions var129 = var128.options;
                              KeyBinding var130 = var129.jumpKey;
                              boolean var131 = var130.isPressed();
                              var123 = var131;
                              MinecraftClient var132 = MINECRAFTCLIENT;
                              GameOptions var133 = var132.options;
                              KeyBinding var134 = var133.sneakKey;
                              boolean var135 = var134.isPressed();
                              var124 = var135;
                              ElytraFly var136 = this;
                              Config var137 = var136.config2;
                              Object var138 = var137.getValue();
                              CONTROLVANILLAEnum var150 = CONTROLVANILLAEnum.VANILLA;
                              if (var138 == var150) {
                                 break label141;
                              }
                              break label139;
                           }

                           if (!MINECRAFTCLIENT.options.rightKey.isPressed()) {
                              boolean var7 = MINECRAFTCLIENT.options.jumpKey.isPressed();
                              boolean var8 = MINECRAFTCLIENT.options.sneakKey.isPressed();
                              Object var39 = this.config2.getValue();
                              CONTROLVANILLAEnum var2 = CONTROLVANILLAEnum.VANILLA;
                              if (var39 == var2) {
                                 ElytraFly var62;
                                 boolean var101;
                                 label109: {
                                    label108: {
                                       label107: {
                                          label161: {
                                             if (var7) {
                                                if (!var8) {
                                                   this.n = -89.0F;
                                                   break label143;
                                                }

                                                boolean var59 = var8;
                                                if (!var59) {
                                                   break label161;
                                                }
                                             } else {
                                                boolean var127 = var8;
                                                if (!var127) {
                                                   break label161;
                                                }
                                             }

                                             if (!var7) {
                                                this.n = 89.0F;
                                                break label143;
                                             }

                                             var62 = this;
                                             ElytraFly var95 = this;
                                             Config var96 = var95.config13;
                                             Object var97 = var96.getValue();
                                             Boolean var98 = (Boolean)var97;
                                             boolean var99 = var98;
                                             if (!var99) {
                                                break label108;
                                             }
                                             break label107;
                                          }

                                          var62 = this;
                                          ElytraFly var145 = this;
                                          Config var146 = var145.config13;
                                          Object var147 = var146.getValue();
                                          Boolean var148 = (Boolean)var147;
                                          boolean var149 = var148;
                                          if (!var149) {
                                             break label108;
                                          }
                                       }

                                       if (!var6) {
                                          var101 = true;
                                       } else {
                                          var101 = false;
                                       }
                                       break label109;
                                    }

                                    var101 = false;
                                 }

                                 var62.l = var101;
                                 break label143;
                              }

                              label129: {
                                 if (var7) {
                                    if (!var8) {
                                       break label129;
                                    }

                                    boolean var42 = var8;
                                    if (!var42) {
                                       return;
                                    }
                                 } else {
                                    boolean var126 = var8;
                                    if (!var126) {
                                       return;
                                    }
                                 }

                                 if (var7) {
                                    return;
                                 }
                              }

                              var44 = this;
                              ElytraFly var84 = this;
                              Config var85 = var84.config13;
                              Object var86 = var85.getValue();
                              Boolean var87 = (Boolean)var86;
                              boolean var88 = var87;
                              if (!var88) {
                                 break label159;
                              }
                              break label140;
                           }
                        }

                        MinecraftClient var63 = MINECRAFTCLIENT;
                        GameOptions var64 = var63.options;
                        KeyBinding var65 = var64.jumpKey;
                        boolean var66 = var65.isPressed();
                        var123 = var66;
                        MinecraftClient var67 = MINECRAFTCLIENT;
                        GameOptions var68 = var67.options;
                        KeyBinding var69 = var68.sneakKey;
                        boolean var70 = var69.isPressed();
                        var124 = var70;
                        ElytraFly var71 = this;
                        Config var72 = var71.config2;
                        Object var73 = var72.getValue();
                        CONTROLVANILLAEnum var102 = CONTROLVANILLAEnum.VANILLA;
                        if (var73 == var102) {
                           break label141;
                        }
                     }

                     var44 = this;
                     ElytraFly var140 = this;
                     Config var141 = var140.config13;
                     Object var142 = var141.getValue();
                     Boolean var143 = (Boolean)var142;
                     boolean var144 = var143;
                     if (!var144) {
                        break label159;
                     }
                  }

                  if (!var6) {
                     var115 = true;
                     break label158;
                  }
                  break label159;
               }

               label90: {
                  label89: {
                     if (var123) {
                        if (!var124) {
                           this.n = -45.0F;
                           break label90;
                        }

                        boolean var79 = var124;
                        if (!var79) {
                           break label89;
                        }
                     } else {
                        boolean var139 = var124;
                        if (!var139) {
                           break label89;
                        }
                     }

                     if (!var123) {
                        this.n = 45.0F;
                        break label90;
                     }
                  }

                  float var114 = this.q.getValue();
                  this.n = var114;
               }

               Sprint var9 = Sprint.getSprintModule1438();
               ElytraFly var78 = this;
               float var107;
               if (var9 != null) {
                  Sprint var108 = var9;
                  float var120 = MINECRAFTCLIENT.player.getYaw();
                  var107 = var108.method222(var120);
               } else {
                  var107 = MINECRAFTCLIENT.player.getYaw();
               }

               var78.m = var107;
               break label143;
            }

            var115 = false;
            break label158;
         }

         if (this.l) {
            if (this.z.getValue()) {
               Manager8 var55 = Managers.manager8;
               float var121 = this.m;
               float var122 = this.n;
               Helper40 var91 = new Helper40(50, var121, var122);
               var55.setValue681(var91);
            }
         } else {
            this.helper100.execute1919();
            float var93 = this.m;
            float var117 = this.n;
            this.method682(var93, var117);
         }

         return;
      }

      var44.l = var115;
   }

   @EventListener
   public void onMinecraftClient2RunEvent(MinecraftClient2RunEvent var1) {
      if (this.config13.getValue()) {
         Object var13 = this.config14.getValue();
         StaticTimerEnum var3 = StaticTimerEnum.Timer;
         if (var13 == var3) {
            label41: {
               if (!MINECRAFTCLIENT.options.forwardKey.isPressed()
                  && !MINECRAFTCLIENT.options.backKey.isPressed()
                  && !MINECRAFTCLIENT.options.leftKey.isPressed()) {
                  if (MINECRAFTCLIENT.options.rightKey.isPressed()) {
                     ElytraFly var47 = this;
                     boolean var48 = var47.k;
                     if (!var48) {
                        return;
                     }
                     break label41;
                  }

                  boolean var4 = MINECRAFTCLIENT.options.jumpKey.isPressed();
                  boolean var5 = MINECRAFTCLIENT.options.sneakKey.isPressed();
                  boolean var41;
                  if (Follower.getFollowerModule1390() != null) {
                     if (Follower.getFollowerModule1390().isFlag764()) {
                        var41 = true;
                     } else {
                        var41 = false;
                     }
                  } else {
                     var41 = false;
                  }

                  boolean var6 = var41;
                  if (!var4 && !var5 && !var6) {
                     return;
                  }
               }

               ElytraFly var45 = this;
               boolean var46 = var45.k;
               if (!var46) {
                  return;
               }
            }

            Managers.manager4.setValue358(1.0F);
            this.k = false;
         }
      }
   }

   @EventListener
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (this.k) {
         Managers.manager4.setValue358(1.0F);
         this.k = false;
      }

      if (this.l) {
         this.l = false;
         Object var38 = this.config14.getValue();
         StaticTimerEnum var218 = StaticTimerEnum.Timer;
         if (var38 == var218) {
            Managers.manager4.setValue358(0.1F);
            this.k = true;
         }
      }

      if (MINECRAFTCLIENT.player != null && this.isFlag765()) {
         Object var47 = this.config2.getValue();
         CONTROLVANILLAEnum var221 = CONTROLVANILLAEnum.CONTROL;
         if (var47 == var221) {
            RocketBoost var10 = RocketBoost.getRocketBoostModule1418();
            double var213;
            if (var10 != null) {
               var213 = var10.method1419(false);
            } else {
               var213 = 0.0;
            }

            double var310;
            double var312;
            label109: {
               double var13;
               float var315;
               float var317;
               float var320;
               label121: {
                  label107: {
                     label122: {
                        label105: {
                           double var11 = var213;
                           double var57 = this.config6.getValue().floatValue();
                           double var4 = var11;
                           var13 = var57 + var4;
                           double var15 = var1.getVec3d349().x;
                           double var17 = var1.getVec3d349().z;
                           AutoMace var19 = AutoMace.getAutoMaceModule1109();
                           if (var19 != null) {
                              if (!var19.isFlag84()) {
                                 MinecraftClient var323 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var324 = var323.player;
                                 Input var325 = var324.input;
                                 float var326 = var325.movementForward;
                                 var315 = var326;
                                 MinecraftClient var327 = MINECRAFTCLIENT;
                                 ClientPlayerEntity var328 = var327.player;
                                 Input var329 = var328.input;
                                 float var330 = var329.movementSideways;
                                 var317 = var330;
                                 float var331 = var315;
                                 float var338 = 0.0F;
                                 float var340;
                                 int var332 = (var340 = var331 - var338) == 0.0F ? 0 : (var340 < 0.0F ? -1 : 1);
                                 if (var332 != 0) {
                                    break label122;
                                 }
                                 break label105;
                              }

                              if (var19.isFlag765()) {
                                 float[] var20 = var19.method1110();
                                 float var157;
                                 if (var20[1] >= 0.0F) {
                                    var157 = 1.0F;
                                 } else {
                                    float var227 = var20[1] / 90.0F;
                                    var157 = 1.0F - var227;
                                 }

                                 float var21 = var157;
                                 float var22 = var20[0];
                                 double var83 = var13;
                                 double var248 = var21;
                                 double var26 = Math.min(var83 * var248, 1.0);
                                 double var28 = Math.toRadians(var22);
                                 double var96 = var26;
                                 double var256 = -Math.sin(var28);
                                 var310 = var96 * var256;
                                 double var100 = var26;
                                 double var260 = Math.cos(var28);
                                 var312 = var100 * var260;
                                 break label109;
                              }
                           }

                           MinecraftClient var158 = MINECRAFTCLIENT;
                           ClientPlayerEntity var159 = var158.player;
                           Input var160 = var159.input;
                           float var161 = var160.movementForward;
                           var315 = var161;
                           MinecraftClient var162 = MINECRAFTCLIENT;
                           ClientPlayerEntity var163 = var162.player;
                           Input var164 = var163.input;
                           float var165 = var164.movementSideways;
                           var317 = var165;
                           float var166 = var315;
                           float var233 = 0.0F;
                           float var341;
                           int var167 = (var341 = var166 - var233) == 0.0F ? 0 : (var341 < 0.0F ? -1 : 1);
                           if (var167 != 0) {
                              break label122;
                           }
                        }

                        if (var317 == 0.0F) {
                           var310 = 0.0;
                           var312 = 0.0;
                           break label109;
                        }

                        MinecraftClient var174 = MINECRAFTCLIENT;
                        ClientPlayerEntity var175 = var174.player;
                        float var176 = var175.getYaw();
                        var320 = var176;
                        float var177 = var315;
                        float var235 = 0.0F;
                        float var342;
                        int var178 = (var342 = var177 - var235) == 0.0F ? 0 : (var342 < 0.0F ? -1 : 1);
                        if (var178 == 0) {
                           break label121;
                        }
                        break label107;
                     }

                     MinecraftClient var333 = MINECRAFTCLIENT;
                     ClientPlayerEntity var334 = var333.player;
                     float var335 = var334.getYaw();
                     var320 = var335;
                     float var336 = var315;
                     float var339 = 0.0F;
                     float var343;
                     int var337 = (var343 = var336 - var339) == 0.0F ? 0 : (var343 < 0.0F ? -1 : 1);
                     if (var337 == 0) {
                        break label121;
                     }
                  }

                  if (var317 > 0.0F) {
                     float var181 = var320;
                     float var240;
                     if (var315 > 0.0F) {
                        var240 = -45.0F;
                     } else {
                        var240 = 45.0F;
                     }

                     var320 = var181 + var240;
                  } else if (var317 < 0.0F) {
                     float var211 = var320;
                     float var244;
                     if (var315 > 0.0F) {
                        var244 = 45.0F;
                     } else {
                        var244 = -45.0F;
                     }

                     var320 = var211 + var244;
                  }

                  var317 = 0.0F;
                  float var215;
                  if (var315 > 0.0F) {
                     var215 = 1.0F;
                  } else {
                     var215 = -1.0F;
                  }

                  var315 = var215;
               }

               double var321 = Math.toRadians(var320);
               double var192 = var315;
               double var267 = var13;
               double var194 = var192 * var267;
               double var273 = -Math.sin(var321);
               double var196 = var194 * var273;
               double var276 = var317;
               double var296 = var13;
               double var278 = var276 * var296;
               double var300 = Math.cos(var321);
               double var280 = var278 * var300;
               var310 = var196 + var280;
               double var201 = var315;
               double var282 = var13;
               double var203 = var201 * var282;
               double var286 = Math.cos(var321);
               double var205 = var203 * var286;
               double var289 = var317;
               double var302 = var13;
               double var291 = var289 * var302;
               double var308 = -Math.sin(var321);
               double var293 = var291 * var308;
               var312 = var205 - var293;
            }

            boolean var314 = MINECRAFTCLIENT.player.input.jumping;
            boolean var316 = MINECRAFTCLIENT.player.input.sneaking;
            if (this.j) {
               boolean var116;
               if (this.i > 0) {
                  var116 = true;
               } else {
                  var116 = false;
               }

               var314 = var116;
               boolean var156;
               if (this.i < 0) {
                  var156 = true;
               } else {
                  var156 = false;
               }

               var316 = var156;
               this.j = false;
            }

            double var318;
            if (var314) {
               var318 = this.config7.getValue().floatValue();
            } else if (var316) {
               var318 = this.config7.getValue().floatValue();
            } else {
               var318 = this.config8.getValue().floatValue();
               if (MINECRAFTCLIENT.player.age % 4 == 0) {
                  var318 -= 1.0E-4;
               }
            }

            double var262 = var310;
            double var6 = var318;
            double var8 = var312;
            Vec3d var129 = new Vec3d(var262, var6, var8);
            Vec3d var25 = var129;
            ClientPlayerEntity var131 = MINECRAFTCLIENT.player;
            Vec3d var230 = var25;
            var131.setVelocity(var230);
            Vec3d var231 = var25;
            var1.setValue362(var231);
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onPlayerEntityTravelHeadEvent(PlayerEntityTravelHeadEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null && this.l) {
         Object var11 = this.config14.getValue();
         StaticTimerEnum var3 = StaticTimerEnum.Tick;
         if (var11 == var3) {
            this.l = false;
            Helper100 var14 = this.helper100;
            Integer var26 = 20;
            if (var14.method1912(var26)) {
               this.helper100.execute1919();
            } else {
               var1.cancel();
            }

            return;
         }

         Object var21 = this.config14.getValue();
         StaticTimerEnum var27 = StaticTimerEnum.Static;
         if (var21 == var27) {
            this.l = false;
            var1.cancel();
         }
      }
   }

   private boolean isFlag764() {
      for (Entity var4 : MINECRAFTCLIENT.world.getEntities()) {
         if (var4 instanceof FireworkRocketEntity var5 && ((WasShotInterface)var5).wasShot()) {
            Entity var23 = ((WasShotInterface)var5).getOwner();
            ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
            if (var23 == var26) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean isFlag765() {
      boolean var8;
      if (!this.flag) {
         if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.player.isFallFlying()) {
            var8 = true;
         } else {
            var8 = false;
         }
      } else {
         var8 = true;
      }

      return var8;
   }

   public boolean getBoolean814() {
      return this.y.getValue();
   }

   public boolean isFlag767() {
      return this.x.getValue();
   }
}
