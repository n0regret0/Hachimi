package net.hachimi.client.impl.module;

import net.hachimi.client.api.WasShotInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.TickableForceEnum;
import net.hachimi.client.api.enums.VanillaEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientEvent3;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.event.EntityGetPoseHookEvent;
import net.hachimi.client.impl.event.KeyboardInputTickPreEvent;
import net.hachimi.client.impl.event.LivingEntityTickEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.PlayerEntityTravelHeadEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.Manager8;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper40;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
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

public class FakeFly extends Toggle {
   private static FakeFly fakeFlyModule;
   public final Config<VanillaEnum> config1;
   public final Config<Boolean> config2;
   public final Config<Boolean> config6;
   public final Config<Boolean> config7;
   public final Config<Float> config8;
   public final Config<Boolean> config9;
   public final Config<Float> config10;
   public final Config<TickableForceEnum> config11;
   public final Config<Integer> config12;
   public final Config<Boolean> config13;
   public final Config<Boolean> config14;
   private final Helper98 helper98;
   private final Helper98 helper9815;
   private final Helper98 helper9816;
   private float floatVal;
   private float floatVal17;
   private boolean flag;
   private boolean z;

   public FakeFly() {
      super("FakeFly", "", COMBATMISCEnum.MOVEMENT);
      VanillaEnum var119 = VanillaEnum.Vanilla;
      VanillaEnum[] var159 = VanillaEnum.values();
      EnumConfig var53 = new EnumConfig<>("Mode", "mode.", var119, var159);
      Config var28 = this.register(var53);
      this.config1 = var28;
      Boolean var123 = false;
      BooleanConfig var54 = new BooleanConfig("SwapAlternative", "Uses inventory swap for swapping", var123);
      Config var30 = this.register(var54);
      this.config2 = var30;
      Boolean var127 = true;
      BooleanConfig var55 = new BooleanConfig("AutoBoost", "Auto release firework when you flying", var127);
      Config var32 = this.register(var55);
      this.config6 = var32;
      Boolean var131 = false;
      BooleanConfig var56 = new BooleanConfig("GrimFix", "Fix sneak state (useless)", var131);
      Config var34 = this.register(var56);
      this.config7 = var34;
      Float var135 = 0.0F;
      Float var165 = 0.5F;
      Float var179 = 5.0F;
      NumberConfig var57 = new NumberConfig<>("RocketDelay", "Delay for release rocket", var135, var165, var179, () -> this.config6.getValue());
      Config var36 = this.register(var57);
      this.config8 = var36;
      Boolean var139 = true;
      BooleanConfig var58 = new BooleanConfig("Rotate", "Rotates the player when moving", var139);
      Config var38 = this.register(var58);
      this.config9 = var38;
      Float var143 = -90.0F;
      Float var169 = 0.0F;
      Float var181 = 90.0F;
      NumberConfig var59 = new NumberConfig<>("Pitch", "Pitch", var143, var169, var181, () -> this.config9.getValue());
      Config var40 = this.register(var59);
      this.config10 = var40;
      TickableForceEnum var146 = TickableForceEnum.Tickable;
      TickableForceEnum[] var171 = TickableForceEnum.values();
      EnumConfig var60 = new EnumConfig<>("Freeze", "Freeze when not moving", var146, var171);
      Config var42 = this.register(var60);
      this.config11 = var42;
      Integer var150 = 0;
      Integer var174 = 1000;
      Integer var183 = 5000;
      NumberConfig var61 = new NumberConfig<>("Time", "Time to tick", var150, var174, var183);
      Config var44 = this.register(var61);
      this.config12 = var44;
      Boolean var154 = true;
      BooleanConfig var62 = new BooleanConfig("AutoJump", "I dont know.", var154);
      Config var46 = this.register(var62);
      this.config13 = var46;
      Boolean var158 = true;
      BooleanConfig var63 = new BooleanConfig("HighPriority", "Rotation priority.", var158, () -> this.config9.getValue());
      Config var48 = this.register(var63);
      this.config14 = var48;
      Helper98 var49 = new Helper98();
      this.helper98 = var49;
      Helper98 var50 = new Helper98();
      this.helper9815 = var50;
      Helper98 var51 = new Helper98();
      this.helper9816 = var51;
      fakeFlyModule = this;
   }

   public static FakeFly getFakeFlyModule1383() {
      return fakeFlyModule;
   }

   public void setValue416(boolean var1) {
      this.z = var1;
   }

   public boolean isFlag87() {
      return this.z;
   }

   @EventListener
   public void onLivingEntityTickEvent(LivingEntityTickEvent var1) {
      var1.cancel();
   }

   @EventListener
   public void onEntityGetPoseHookEvent(EntityGetPoseHookEvent var1) {
      var1.cancel();
   }

   @EventListener
   public void onClientEvent3(ClientEvent3 var1) {
      var1.cancel();
   }

   @Override
   public String getModuleData() {
      return this.config1.getValue().name();
   }

   @Override
   protected void execute54() {
      if (MINECRAFTCLIENT.player != null) {
         this.flag = false;
         float var9 = MINECRAFTCLIENT.player.getYaw();
         this.floatVal = var9;
         float var12 = MINECRAFTCLIENT.player.getPitch();
         this.floatVal17 = var12;
      }
   }

   @EventListener(priority = -999999)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         StageEvent.EventStage var20 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
         if (var20 == var3) {
            boolean var112;
            if (MINECRAFTCLIENT.options.forwardKey.isPressed()) {
               if (!MINECRAFTCLIENT.options.backKey.isPressed()) {
                  var112 = true;
               } else {
                  var112 = false;
               }
            } else {
               var112 = false;
            }

            boolean var8 = var112;
            boolean var37;
            if (MINECRAFTCLIENT.options.backKey.isPressed() && !MINECRAFTCLIENT.options.forwardKey.isPressed()) {
               var37 = true;
            } else {
               var37 = false;
            }

            boolean var9 = var37;
            boolean var111;
            if (MINECRAFTCLIENT.options.leftKey.isPressed()) {
               if (!MINECRAFTCLIENT.options.rightKey.isPressed()) {
                  var111 = true;
               } else {
                  var111 = false;
               }
            } else {
               var111 = false;
            }

            boolean var10 = var111;
            boolean var110;
            if (MINECRAFTCLIENT.options.rightKey.isPressed() && !MINECRAFTCLIENT.options.leftKey.isPressed()) {
               var110 = true;
            } else {
               var110 = false;
            }

            boolean var11 = var110;
            boolean var113;
            if (var8 || var9 || var10) {
               var113 = true;
            } else if (var11) {
               var113 = true;
            } else {
               var113 = false;
            }

            boolean var12;
            boolean var13;
            boolean var14;
            boolean var70;
            label146: {
               label145: {
                  var12 = var113;
                  var13 = MINECRAFTCLIENT.options.jumpKey.isPressed();
                  var14 = MINECRAFTCLIENT.options.sneakKey.isPressed();
                  if (Follower.getFollowerModule1390() != null) {
                     if (Follower.getFollowerModule1390().isFlag764()) {
                        var70 = true;
                        break label146;
                     }

                     boolean var69 = AutoSpear.isFlag764();
                     if (var69) {
                        break label145;
                     }
                  } else {
                     boolean var144 = AutoSpear.isFlag764();
                     if (var144) {
                        break label145;
                     }
                  }

                  var70 = false;
                  break label146;
               }

               var70 = true;
            }

            boolean var15 = var70;
            boolean var109;
            if (Freecam.getFreecamModule1504() != null) {
               if (Freecam.getFreecamModule1504().isFlag84()) {
                  var109 = true;
               } else {
                  var109 = false;
               }
            } else {
               var109 = false;
            }

            boolean var16 = var109;
            label135:
            if (!var12) {
               label177: {
                  if (!var13 && !var14) {
                     if (!var15) {
                        FakeFly var146 = this;
                        boolean var148 = true;
                        var146.flag = var148;
                        break label135;
                     }

                     boolean var145 = var16;
                     if (var145) {
                        break label177;
                     }
                  } else {
                     boolean var101 = var16;
                     if (var101) {
                        break label177;
                     }
                  }

                  this.flag = false;
                  if (var13) {
                     this.floatVal17 = -89.0F;
                  } else if (var14) {
                     this.floatVal17 = 89.0F;
                  } else {
                     float var134 = this.config10.getValue();
                     this.floatVal17 = var134;
                  }
                  break label135;
               }

               FakeFly var108 = this;
               boolean var136 = true;
               var108.flag = var136;
            } else {
               if (var16) {
                  this.flag = true;
               } else {
                  label174: {
                     FakeFly var97;
                     float var137;
                     label119: {
                        label118: {
                           this.flag = false;
                           if (!var13) {
                              if (!var14) {
                                 float var126 = this.config10.getValue();
                                 this.floatVal17 = var126;
                                 break label174;
                              }

                              var97 = this;
                              boolean var127 = var13;
                              if (var127) {
                                 break label118;
                              }
                           } else {
                              var97 = this;
                              boolean var147 = var13;
                              if (var147) {
                                 break label118;
                              }
                           }

                           var137 = 45.0F;
                           break label119;
                        }

                        var137 = -45.0F;
                     }

                     var97.floatVal17 = var137;
                  }
               }

               Sprint var17 = Sprint.getSprintModule1438();
               FakeFly var78 = this;
               float var138;
               if (var17 != null) {
                  Sprint var117 = var17;
                  float var140 = MINECRAFTCLIENT.player.getYaw();
                  var138 = var117.method222(var140);
               } else {
                  var138 = MINECRAFTCLIENT.player.getYaw();
               }

               var78.floatVal = var138;
            }

            if (this.config9.getValue() && !var15) {
               int var114;
               if (this.flag) {
                  var114 = 50;
               } else if (this.config14.getValue()) {
                  var114 = 99999;
               } else {
                  var114 = 200;
               }

               byte var143 = (byte)var114;
               Manager8 var92 = Managers.manager8;
               byte var5 = var143;
               float var141 = this.floatVal;
               float var142 = this.floatVal17;
               Helper40 var118 = new Helper40(var5, var141, var142);
               var92.setValue681(var118);
            }
         }
      }
   }

   @EventListener(priority = -100)
   public void onKeyboardInputTickPreEvent(KeyboardInputTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null && this.config13.getValue() && MINECRAFTCLIENT.player.isOnGround()) {
         StageEvent.EventStage var14 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var14 == var3) {
            MINECRAFTCLIENT.player.input.jumping = true;
         }
      }
   }

   @EventListener
   public void onPlayerEntityTravelHeadEvent(PlayerEntityTravelHeadEvent var1) {
      boolean var23;
      label40: {
         label39: {
            if (Follower.getFollowerModule1390() != null) {
               if (Follower.getFollowerModule1390().isFlag764()) {
                  var23 = true;
                  break label40;
               }

               boolean var7 = AutoSpear.isFlag764();
               if (var7) {
                  break label39;
               }
            } else {
               boolean var29 = AutoSpear.isFlag764();
               if (var29) {
                  break label39;
               }
            }

            var23 = false;
            break label40;
         }

         var23 = true;
      }

      boolean var4 = var23;
      if (this.flag && !var4) {
         Object var13 = this.config11.getValue();
         TickableForceEnum var3 = TickableForceEnum.Force;
         if (var13 == var3) {
            PlayerEntityTravelHeadEvent var30 = var1;
            var30.cancel();
            return;
         }

         Object var16 = this.config11.getValue();
         TickableForceEnum var24 = TickableForceEnum.Tickable;
         if (var16 == var24) {
            Helper98 var18 = this.helper9816;
            Number var28 = this.config12.getValue();
            if (var18.method1912(var28)) {
               FakeFly var31 = this;
               Helper98 var32 = var31.helper9816;
               var32.execute1919();
            } else {
               PlayerEntityTravelHeadEvent var20 = var1;
               var20.cancel();
            }

            return;
         }
      }

      FakeFly var21 = this;
      Helper98 var22 = var21.helper9816;
      var22.execute1919();
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            ClientPlayerEntity var14 = MINECRAFTCLIENT.player;
            EquipmentSlot var3 = EquipmentSlot.CHEST;
            ItemStack var16 = var14.getEquippedStack(var3);
            Item var102 = Items.ELYTRA;
            if (!var16.isOf(var102)) {
               for (int var8 = 0; var8 < 36; var8++) {
                  PlayerInventory var40 = MINECRAFTCLIENT.player.getInventory();
                  int var105 = var8;
                  if (var40.getStack(var105).getItem() instanceof ElytraItem) {
                     if (MINECRAFTCLIENT.player.isFallFlying()) {
                        Helper98 var48 = this.helper98;
                        Integer var107 = 250;
                        if (!var48.method1912(var107) || !this.config6.getValue() || this.isFlag415()) {
                           break;
                        }

                        Helper98 var58 = this.helper9815;
                        Float var114 = this.config8.getValue() * 1000.0F;
                        if (!var58.method1912(var114)) {
                           break;
                        }

                        MinecraftClient var60 = MINECRAFTCLIENT;
                        ClientPlayerEntity var61 = var60.player;
                        boolean var62 = var61.isOnGround();
                        if (var62) {
                           break;
                        }
                     } else {
                        MinecraftClient var166 = MINECRAFTCLIENT;
                        ClientPlayerEntity var167 = var166.player;
                        boolean var168 = var167.isOnGround();
                        if (var168) {
                           break;
                        }
                     }

                     if (!MINECRAFTCLIENT.player.isTouchingWater() && !this.flag) {
                        this.helper98.execute1919();
                        int var9 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
                        if (var8 >= 9) {
                           ClientPlayerInteractionManager var99 = MINECRAFTCLIENT.interactionManager;
                           int var124 = var9;
                           int var131 = var8;
                           SlotActionType var153 = SlotActionType.SWAP;
                           ClientPlayerEntity var163 = MINECRAFTCLIENT.player;
                           var99.clickSlot(var124, var131, 8, var153, var163);
                           ClientPlayerInteractionManager var101 = MINECRAFTCLIENT.interactionManager;
                           int var125 = var9;
                           SlotActionType var154 = SlotActionType.SWAP;
                           ClientPlayerEntity var165 = MINECRAFTCLIENT.player;
                           var101.clickSlot(var125, 6, 8, var154, var165);
                        } else {
                           ClientPlayerInteractionManager var76 = MINECRAFTCLIENT.interactionManager;
                           int var116 = var9;
                           int var134 = var8;
                           SlotActionType var146 = SlotActionType.SWAP;
                           ClientPlayerEntity var155 = MINECRAFTCLIENT.player;
                           var76.clickSlot(var116, 6, var134, var146, var155);
                        }

                        SingleplayerManager var77 = Managers.singleplayerManager;
                        ClientPlayerEntity var136 = MINECRAFTCLIENT.player;
                        Mode var147 = Mode.START_FALL_FLYING;
                        ClientCommandC2SPacket var117 = new ClientCommandC2SPacket(var136, var147);
                        var77.setValue612(var117);
                        if (this.config7.getValue() && !MINECRAFTCLIENT.player.isSneaking()) {
                           SingleplayerManager var86 = Managers.singleplayerManager;
                           ClientPlayerEntity var138 = MINECRAFTCLIENT.player;
                           Mode var148 = Mode.PRESS_SHIFT_KEY;
                           ClientCommandC2SPacket var118 = new ClientCommandC2SPacket(var138, var148);
                           var86.setValue612(var118);
                           SingleplayerManager var87 = Managers.singleplayerManager;
                           ClientPlayerEntity var140 = MINECRAFTCLIENT.player;
                           Mode var149 = Mode.RELEASE_SHIFT_KEY;
                           ClientCommandC2SPacket var119 = new ClientCommandC2SPacket(var140, var149);
                           var87.setValue612(var119);
                        }

                        MINECRAFTCLIENT.player.startFallFlying();
                        this.execute59();
                        if (var8 >= 9) {
                           ClientPlayerInteractionManager var93 = MINECRAFTCLIENT.interactionManager;
                           int var121 = var9;
                           SlotActionType var150 = SlotActionType.SWAP;
                           ClientPlayerEntity var157 = MINECRAFTCLIENT.player;
                           var93.clickSlot(var121, 6, 8, var150, var157);
                           ClientPlayerInteractionManager var95 = MINECRAFTCLIENT.interactionManager;
                           int var122 = var9;
                           int var129 = var8;
                           SlotActionType var151 = SlotActionType.SWAP;
                           ClientPlayerEntity var159 = MINECRAFTCLIENT.player;
                           var95.clickSlot(var122, var129, 8, var151, var159);
                        } else {
                           ClientPlayerInteractionManager var97 = MINECRAFTCLIENT.interactionManager;
                           int var123 = var9;
                           int var143 = var8;
                           SlotActionType var152 = SlotActionType.SWAP;
                           ClientPlayerEntity var161 = MINECRAFTCLIENT.player;
                           var97.clickSlot(var123, 6, var143, var152, var161);
                        }
                     }
                     break;
                  }
               }
            } else if (!MINECRAFTCLIENT.player.isFallFlying() && !MINECRAFTCLIENT.player.isOnGround() && !MINECRAFTCLIENT.player.isTouchingWater()) {
               ClientPlayNetworkHandler var28 = MINECRAFTCLIENT.getNetworkHandler();
               ClientPlayerEntity var133 = MINECRAFTCLIENT.player;
               Mode var5 = Mode.START_FALL_FLYING;
               ClientCommandC2SPacket var103 = new ClientCommandC2SPacket(var133, var5);
               var28.sendPacket(var103);
               MINECRAFTCLIENT.player.startFallFlying();
               this.execute59();
            } else if (MINECRAFTCLIENT.player.isFallFlying()) {
               this.execute59();
            }
         }
      }
   }

   private void execute59() {
      if (this.config6.getValue() && !this.flag) {
         if (this.isFlag415()) {
            return;
         }

         Helper98 var17 = this.helper9815;
         Float var50 = this.config8.getValue() * 1000.0F;
         if (var17.method1912(var50)) {
            byte var24;
            if (this.config2.getValue()) {
               var24 = 36;
            } else {
               var24 = 9;
            }

            byte var4 = var24;
            PlayerInventory var5 = MINECRAFTCLIENT.player.getInventory();
            int var6 = 0;

            while (true) {
               int var29 = var6;
               byte var51 = var4;
               if (var29 >= var51) {
                  break;
               }

               PlayerInventory var30 = var5;
               int var52 = var6;
               if (var30.getStack(var52).getItem() instanceof FireworkRocketItem) {
                  int var7 = Managers.manager6.method396();
                  if (var6 < 9) {
                     Manager6 var37 = Managers.manager6;
                     int var54 = var6;
                     var37.setValue83(var54);
                     Managers.singleplayerManager.setValue614(var0 -> {
                        Hand var2 = Hand.MAIN_HAND;
                        float var7x = MINECRAFTCLIENT.player.getYaw();
                        float var9 = MINECRAFTCLIENT.player.getPitch();
                        return new PlayerInteractItemC2SPacket(var2, var0, var7x, var9);
                     });
                     Manager6 var39 = Managers.manager6;
                     int var56 = var7;
                     var39.setValue83(var56);
                  } else {
                     Manager6 var42 = Managers.manager6;
                     int var57 = var6;
                     int var60 = var7;
                     var42.method203(var57, var60);
                     Managers.singleplayerManager.setValue614(var0 -> {
                        Hand var2 = Hand.MAIN_HAND;
                        float var7x = MINECRAFTCLIENT.player.getYaw();
                        float var9 = MINECRAFTCLIENT.player.getPitch();
                        return new PlayerInteractItemC2SPacket(var2, var0, var7x, var9);
                     });
                     Manager6 var44 = Managers.manager6;
                     int var59 = var6;
                     int var61 = var7;
                     var44.method203(var59, var61);
                  }

                  this.helper9815.execute1919();
                  return;
               }

               var6++;
            }
         }
      }
   }

   private boolean isFlag415() {
      for (Entity var4 : MINECRAFTCLIENT.world.getEntities()) {
         if (var4 instanceof FireworkRocketEntity var5 && ((WasShotInterface)var5).wasShot()) {
            Entity var24 = ((WasShotInterface)var5).getOwner();
            ClientPlayerEntity var26 = MINECRAFTCLIENT.player;
            if (var24 == var26) {
               return true;
            }
         }
      }

      return false;
   }
}
