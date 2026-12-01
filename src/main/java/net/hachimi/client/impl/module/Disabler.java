package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.DisabledGrimEnum;
import net.hachimi.client.api.enums.NoneDropEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent2;
import net.hachimi.client.impl.event.ClientPlayerEntitySendMovementPacketEvent4;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper103;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public class Disabler extends Toggle {
   private static Disabler disablerModule;
   Config<Boolean> config1;
   Config<DisabledGrimEnum> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Boolean> config8;
   Config<Boolean> config9;
   Config<NoneDropEnum> config10;

   public static Disabler getDisablerModule1260() {
      return disablerModule;
   }

   public Disabler() {
      super("Disabler", "Disables anticheat checks", COMBATMISCEnum.EXPLOITS);
      Boolean var79 = false;
      BooleanConfig var34 = new BooleanConfig("MultiActionsC", "Bypass grim sprinting clickslot check", var79);
      Config var19 = this.register(var34);
      this.config1 = var19;
      DisabledGrimEnum var82 = DisabledGrimEnum.Disabled;
      DisabledGrimEnum[] var103 = DisabledGrimEnum.values();
      EnumConfig var35 = new EnumConfig<>("Position", "Grim position check reduce", var82, var103);
      Config var21 = this.register(var35);
      this.config2 = var21;
      Boolean var86 = false;
      BooleanConfig var36 = new BooleanConfig("OnlyPhased", "Only works in walls", var86, () -> {
         Object var4 = this.config2.getValue();
         DisabledGrimEnum var2 = DisabledGrimEnum.Grim;
         boolean var8;
         if (var4 != var2) {
            Object var7 = this.config2.getValue();
            DisabledGrimEnum var10 = DisabledGrimEnum.GrimV3;
            if (var7 == var10) {
               var8 = true;
            } else {
               var8 = false;
            }
         } else {
            var8 = true;
         }

         return var8;
      });
      Config var23 = this.register(var36);
      this.config6 = var23;
      Boolean var90 = true;
      BooleanConfig var37 = new BooleanConfig("Limited", "Limit packet skipping", var90, () -> {
         Object var4 = this.config2.getValue();
         DisabledGrimEnum var2 = DisabledGrimEnum.GrimV3;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var25 = this.register(var37);
      this.config7 = var25;
      Boolean var94 = false;
      BooleanConfig var38 = new BooleanConfig("YawOverflow", "Retard yaw overflow", var94);
      Config var27 = this.register(var38);
      this.config8 = var27;
      Boolean var98 = false;
      BooleanConfig var39 = new BooleanConfig("GrimTrident", "Trident bypass (ancient grim servers)", var98);
      Config var29 = this.register(var39);
      this.config9 = var29;
      NoneDropEnum var101 = NoneDropEnum.None;
      NoneDropEnum[] var113 = NoneDropEnum.values();
      EnumConfig var40 = new EnumConfig<>("Ping", "Ping spoof mode", var101, var113);
      Config var31 = this.register(var40);
      this.config10 = var31;
      disablerModule = this;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (this.config9.getValue()) {
         if (MINECRAFTCLIENT.player != null) {
            if (!MINECRAFTCLIENT.player.isUsingItem()) {
               int var7 = this.method76();
               if (var7 >= 0) {
                  Manager6 var20 = Managers.manager6;
                  int var3 = var7;
                  var20.setValue83(var3);
                  Managers.singleplayerManager.setValue614(var0 -> {
                     Hand var2 = Hand.MAIN_HAND;
                     float var7x = MINECRAFTCLIENT.player.getYaw();
                     float var9 = MINECRAFTCLIENT.player.getPitch();
                     return new PlayerInteractItemC2SPacket(var2, var0, var7x, var9);
                  });
                  SingleplayerManager var22 = Managers.singleplayerManager;
                  Action var4 = Action.RELEASE_USE_ITEM;
                  BlockPos var5 = BlockPos.ORIGIN;
                  Direction var6 = Direction.DOWN;
                  PlayerActionC2SPacket var25 = new PlayerActionC2SPacket(var4, var5, var6);
                  var22.setValue612(var25);
                  Managers.manager6.execute53();
               }
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerEntitySendMovementPacketEvent4(ClientPlayerEntitySendMovementPacketEvent4 var1) {
      if (this.config8.getValue() && MINECRAFTCLIENT.player != null && !MINECRAFTCLIENT.player.isFallFlying()) {
         var1.cancel();
      }
   }

   @EventListener(priority = -1000)
   public void onClientPlayerEntitySendMovementPacketEvent2(ClientPlayerEntitySendMovementPacketEvent2 var1) {
      if (MINECRAFTCLIENT.player != null) {
         boolean var139;
         if (this.config6.getValue()) {
            if (this.isFlag87()) {
               var139 = true;
            } else {
               var139 = false;
            }
         } else {
            var139 = true;
         }

         boolean var11 = var139;
         switch ((DisabledGrimEnum)this.config2.getValue()) {
            case Grim:
               if (!var11) {
                  return;
               }

               double var95 = var1.method138();
               double var178 = MINECRAFTCLIENT.player.lastX;
               double var207 = var95 - var178;
               double var100 = var1.method139();
               double var182 = MINECRAFTCLIENT.player.lastBaseY;
               double var209 = var100 - var182;
               double var105 = var1.method140();
               double var186 = MINECRAFTCLIENT.player.lastZ;
               double var211 = var105 - var186;
               float var110 = var1.method137();
               float var150 = MINECRAFTCLIENT.player.lastYaw;
               double var213 = var110 - var150;
               float var115 = var1.method363();
               float var153 = MINECRAFTCLIENT.player.lastPitch;
               double var215 = var115 - var153;
               double var119 = var207;
               double var188 = var209;
               double var200 = var211;
               double var121 = MathHelper.squaredMagnitude(var119, var188, var200);
               double var192 = MathHelper.square(2.0E-4);
               boolean var137;
               if (var121 > var192) {
                  var137 = true;
               } else {
                  var137 = false;
               }

               boolean var217 = var137;
               boolean var136;
               if (var213 == 0.0) {
                  if (var215 != 0.0) {
                     var136 = true;
                  } else {
                     var136 = false;
                  }
               } else {
                  var136 = true;
               }

               boolean var218 = var136;
               if (!var217) {
                  if (var218) {
                     ClientPlayerEntitySendMovementPacketEvent2 var223 = var1;
                     var223.execute51();
                     break;
                  }

                  if (MINECRAFTCLIENT.player.ticksSinceLastPositionPacketSent < 19) {
                     return;
                  }
               }

               ClientPlayerEntitySendMovementPacketEvent2 var135 = var1;
               var135.execute51();
               break;
            case GrimV3:
               if (!var11) {
                  return;
               }

               double var39 = var1.method138();
               double var156 = MINECRAFTCLIENT.player.lastX;
               double var12 = var39 - var156;
               double var44 = var1.method139();
               double var160 = MINECRAFTCLIENT.player.lastBaseY;
               double var14 = var44 - var160;
               double var49 = var1.method140();
               double var164 = MINECRAFTCLIENT.player.lastZ;
               double var16 = var49 - var164;
               float var54 = var1.method137();
               float var141 = MINECRAFTCLIENT.player.lastYaw;
               double var18 = var54 - var141;
               float var59 = var1.method363();
               float var144 = MINECRAFTCLIENT.player.lastPitch;
               double var20 = var59 - var144;
               double var63 = var12;
               double var166 = var14;
               double var6 = var16;
               double var65 = MathHelper.squaredMagnitude(var63, var166, var6);
               double var170 = MathHelper.square(2.0E-4);
               boolean var138;
               if (var65 > var170) {
                  var138 = true;
               } else {
                  var138 = false;
               }

               boolean var22 = var138;
               boolean var74;
               if (var18 == 0.0) {
                  if (var20 != 0.0) {
                     var74 = true;
                  } else {
                     var74 = false;
                  }
               } else {
                  var74 = true;
               }

               label115: {
                  label101: {
                     label118: {
                        boolean var23 = var74;
                        if (!var22 && !var23) {
                           if (MINECRAFTCLIENT.player.ticksSinceLastPositionPacketSent < 19) {
                              return;
                           }

                           boolean var219 = var22;
                           if (!var219) {
                              break label118;
                           }
                        } else {
                           boolean var80 = var22;
                           if (!var80) {
                              break label118;
                           }
                        }

                        if (!var23) {
                           break;
                        }

                        MinecraftClient var82 = MINECRAFTCLIENT;
                        ClientPlayerEntity var83 = var82.player;
                        int var84 = var83.ticksSinceLastPositionPacketSent;
                        byte var146 = 19;
                        if (var84 >= var146) {
                           break label115;
                        }
                        break label101;
                     }

                     MinecraftClient var220 = MINECRAFTCLIENT;
                     ClientPlayerEntity var221 = var220.player;
                     int var222 = var221.ticksSinceLastPositionPacketSent;
                     byte var224 = 19;
                     if (var222 >= var224) {
                        break label115;
                     }
                  }

                  var1.execute51();
                  if (!this.config7.getValue()) {
                     return;
                  }

                  return;
               }

               var1.execute51();
               SingleplayerManager var86 = Managers.singleplayerManager;
               double var198 = var1.method138();
               double var202 = var1.method139();
               double var204 = var1.method140();
               boolean var206 = var1.isFlag86();
               PositionAndOnGround var147 = new PositionAndOnGround(var198, var202, var204, var206);
               var86.setValue612(var147);
               break;
            default:
               return;
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.config1.getValue() && MINECRAFTCLIENT.player.isSprinting() && var1.getPacket417() instanceof ClickSlotC2SPacket var6) {
            var1.cancel();
            SingleplayerManager var24 = Managers.singleplayerManager;
            ClientPlayerEntity var50 = MINECRAFTCLIENT.player;
            Mode var5 = Mode.STOP_SPRINTING;
            ClientCommandC2SPacket var3 = new ClientCommandC2SPacket(var50, var5);
            var24.setValue612(var3);
            SingleplayerManager var25 = Managers.singleplayerManager;
            ClickSlotC2SPacket var45 = var6;
            var25.setValue612(var45);
            SingleplayerManager var26 = Managers.singleplayerManager;
            ClientPlayerEntity var52 = MINECRAFTCLIENT.player;
            Mode var57 = Mode.START_SPRINTING;
            ClientCommandC2SPacket var46 = new ClientCommandC2SPacket(var52, var57);
            var26.setValue612(var46);
         }

         if (var1.getPacket417() instanceof CommonPongC2SPacket var58) {
            switch ((NoneDropEnum)this.config10.getValue()) {
               case Drop:
                  if (var58.getParameter() % 2 != 0) {
                     var1.cancel();
                  }
                  break;
               case Duplicate:
                  var1.cancel();
                  SingleplayerManager var39 = Managers.singleplayerManager;
                  int var54 = var58.getParameter();
                  CommonPongC2SPacket var47 = new CommonPongC2SPacket(var54);
                  var39.setValue612(var47);
                  SingleplayerManager var40 = Managers.singleplayerManager;
                  int var56 = var58.getParameter();
                  CommonPongC2SPacket var48 = new CommonPongC2SPacket(var56);
                  var40.setValue612(var48);
            }
         }
      }
   }

   private boolean isFlag87() {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return false;
         }

         Box var7 = MINECRAFTCLIENT.player.getBoundingBox();
         double var17 = var7.minX;
         double var38 = var7.minY;
         double var42 = var7.minZ;
         BlockPos var19 = BlockPos.ofFloored(var17, var38, var42);
         double var34 = var7.maxX;
         double var40 = var7.maxY;
         double var44 = var7.maxZ;
         BlockPos var36 = BlockPos.ofFloored(var34, var40, var44);

         for (BlockPos var9 : BlockPos.iterate(var19, var36)) {
            ClientWorld var29 = MINECRAFTCLIENT.world;
            BlockPos var37 = var9;
            if (var29.getBlockState(var37).blocksMovement()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private int method76() {
      if (MINECRAFTCLIENT.player == null) {
         return -1;
      }

      int var3 = 0;

      while (var3 < 9) {
         PlayerInventory var12 = MINECRAFTCLIENT.player.getInventory();
         int var22 = var3;
         ItemStack var4 = var12.getStack(var22);
         if (!var4.isEmpty() && var4.getItem() instanceof TridentItem) {
            ItemStack var19 = var4;
            RegistryKey var23 = Enchantments.RIPTIDE;
            if (Helper103.method1935(var19, var23) > 0) {
               return var3;
            }

            var3++;
         } else {
            var3++;
         }
      }

      return -1;
   }

   public boolean isFlag415() {
      return this.config8.getValue();
   }

   public boolean isFlag764() {
      boolean var8;
      if (this.isFlag84() && this.config9.getValue()) {
         var8 = true;
      } else {
         var8 = false;
      }

      return var8;
   }

   public boolean isFlag765() {
      return this.isFlag764();
   }

   @Override
   public String getModuleData() {
      return this.config2.getValue().name();
   }
}
