package net.hachimi.client.impl.module;

import java.awt.Color;
import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientEvent;
import net.hachimi.client.impl.event.MinecraftClient2DoItemUseEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager6;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.hachimi.client.util.Helper6;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class AirPlace extends Toggle {
   private static AirPlace airPlaceModule;
   Config<Boolean> config1;
   Config<Float> config2;
   Config<Boolean> config6;
   private int intVal;

   public AirPlace() {
      super("AirPlace", "Allows you to place blocks in the air", COMBATMISCEnum.PLAYER);
      Boolean var45 = true;
      BooleanConfig var24 = new BooleanConfig("Click", "Allow manual air place", var45);
      Config var17 = this.register(var24);
      this.config1 = var17;
      Float var49 = 1.0F;
      Float var56 = 4.0F;
      Float var58 = 6.0F;
      NONEDEFAULTEnum var10 = NONEDEFAULTEnum.DEFAULT;
      NumberConfig var25 = new NumberConfig<>("Range", "The range to air place", var49, var56, var58, var10);
      Config var19 = this.register(var25);
      this.config2 = var19;
      Boolean var53 = false;
      BooleanConfig var26 = new BooleanConfig("Fluids", "Place against fluids", var53);
      Config var21 = this.register(var26);
      this.config6 = var21;
      airPlaceModule = this;
   }

   public static AirPlace getAirPlaceModule1467() {
      return airPlaceModule;
   }

   @Override
   public void execute54() {
      this.intVal = 0;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (this.intVal > 0) {
         int var91 = this.intVal - 1;
         this.intVal = var91;
      }

      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.interactionManager != null && this.config1.getValue()) {
         StageEvent.EventStage var24 = var1.getStage();
         StageEvent.EventStage var92 = StageEvent.EventStage.PRE;
         if (var24 == var92) {
            label84: {
               ItemStack var131;
               if (MINECRAFTCLIENT.crosshairTarget instanceof BlockHitResult var8) {
                  ClientWorld var32 = MINECRAFTCLIENT.world;
                  BlockPos var94 = var8.getBlockPos();
                  if (!var32.isAir(var94)) {
                     return;
                  }

                  Manager6 var34 = Managers.manager6;
                  ItemStack var35 = var34.getItemStack631();
                  var131 = var35;
                  ItemStack var36 = var131;
                  if (var36 == null) {
                     break label84;
                  }
               } else {
                  Manager6 var134 = Managers.manager6;
                  ItemStack var135 = var134.getItemStack631();
                  var131 = var135;
                  ItemStack var136 = var131;
                  if (var136 == null) {
                     break label84;
                  }
               }

               if (var131.isEmpty()) {
                  AirPlace var50 = this;
                  byte var95 = 0;
                  var50.intVal = var95;
                  return;
               }

               label66:
               if (var131.getItem() instanceof BlockItem) {
                  HitResult var9;
                  if (!MINECRAFTCLIENT.options.useKey.isPressed()) {
                     if (!MINECRAFTCLIENT.options.useKey.wasPressed()) {
                        break label66;
                     }

                     MinecraftClient var51 = MINECRAFTCLIENT;
                     ClientPlayerEntity var52 = var51.player;
                     AirPlace var96 = this;
                     Config var97 = var96.config2;
                     Object var98 = var97.getValue();
                     Float var99 = (Float)var98;
                     float var100 = var99;
                     double var101 = var100;
                     float var4 = 1.0F;
                     AirPlace var5 = this;
                     Config var124 = var5.config6;
                     Object var125 = var124.getValue();
                     Boolean var126 = (Boolean)var125;
                     boolean var127 = var126;
                     HitResult var53 = var52.raycast(var101, var4, var127);
                     var9 = var53;
                     AirPlace var54 = this;
                     int var55 = var54.intVal;
                     if (var55 != 0) {
                        return;
                     }
                  } else {
                     MinecraftClient var138 = MINECRAFTCLIENT;
                     ClientPlayerEntity var139 = var138.player;
                     AirPlace var144 = this;
                     Config var145 = var144.config2;
                     Object var146 = var145.getValue();
                     Float var147 = (Float)var146;
                     float var148 = var147;
                     double var149 = var148;
                     float var132 = 1.0F;
                     AirPlace var133 = this;
                     Config var150 = var133.config6;
                     Object var151 = var150.getValue();
                     Boolean var152 = (Boolean)var151;
                     boolean var153 = var152;
                     HitResult var140 = var139.raycast(var149, var132, var153);
                     var9 = var140;
                     AirPlace var141 = this;
                     int var142 = var141.intVal;
                     if (var142 != 0) {
                        return;
                     }
                  }

                  if (!MINECRAFTCLIENT.player.isUsingItem() && var9 instanceof BlockHitResult var10) {
                     BlockPos var11 = BlockPos.ofFloored(var10.getPos());
                     ClientWorld var67 = MINECRAFTCLIENT.world;
                     BlockPos var103 = var11;
                     if (!var67.isAir(var103)) {
                        return;
                     }

                     BlockPos var104 = var11;
                     if (this.method438(var104)) {
                        return;
                     }

                     ((MinecraftClientAccessor)(Object)MINECRAFTCLIENT).hookSetItemUseCooldown(4);
                     this.intVal = 5;
                     if (AntiCheat.getAntiCheatModule756() != null && AntiCheat.getAntiCheatModule756().isFlag770()) {
                        SingleplayerManager var77 = Managers.singleplayerManager;
                        Action var119 = Action.SWAP_ITEM_WITH_OFFHAND;
                        BlockPos var128 = BlockPos.ORIGIN;
                        Direction var6 = Direction.DOWN;
                        PlayerActionC2SPacket var107 = new PlayerActionC2SPacket(var119, var128, var6);
                        var77.setValue612(var107);
                        ClientPlayerInteractionManager var79 = MINECRAFTCLIENT.interactionManager;
                        ClientPlayerEntity var109 = MINECRAFTCLIENT.player;
                        Hand var116 = Hand.OFF_HAND;
                        BlockHitResult var120 = var10;
                        ActionResult var80 = var79.interactBlock(var109, var116, var120);
                        ClientPlayerEntity var82 = MINECRAFTCLIENT.player;
                        Hand var110 = Hand.OFF_HAND;
                        var82.swingHand(var110, false);
                        SingleplayerManager var83 = Managers.singleplayerManager;
                        Hand var121 = Hand.OFF_HAND;
                        HandSwingC2SPacket var111 = new HandSwingC2SPacket(var121);
                        var83.setValue612(var111);
                        SingleplayerManager var84 = Managers.singleplayerManager;
                        Action var122 = Action.SWAP_ITEM_WITH_OFFHAND;
                        BlockPos var129 = BlockPos.ORIGIN;
                        Direction var130 = Direction.DOWN;
                        PlayerActionC2SPacket var112 = new PlayerActionC2SPacket(var122, var129, var130);
                        var84.setValue612(var112);
                     } else {
                        ClientPlayerInteractionManager var86 = MINECRAFTCLIENT.interactionManager;
                        ClientPlayerEntity var114 = MINECRAFTCLIENT.player;
                        Hand var118 = Hand.MAIN_HAND;
                        BlockHitResult var123 = var10;
                        ActionResult var87 = var86.interactBlock(var114, var118, var123);
                        ClientPlayerEntity var89 = MINECRAFTCLIENT.player;
                        Hand var115 = Hand.MAIN_HAND;
                        var89.swingHand(var115);
                     }

                     return;
                  }

                  return;
               }
            }

            AirPlace var137 = this;
            byte var143 = 0;
            var137.intVal = var143;
         }
      }
   }

   @EventListener
   public void onMinecraftClient2DoItemUseEvent(MinecraftClient2DoItemUseEvent var1) {
      if (this.intVal > 0 && this.config1.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onClientEvent(ClientEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.config1.getValue()) {
            ItemStack var73;
            if (MINECRAFTCLIENT.crosshairTarget instanceof BlockHitResult var8) {
               ClientWorld var25 = MINECRAFTCLIENT.world;
               BlockPos var52 = var8.getBlockPos();
               if (!var25.isAir(var52)) {
                  return;
               }

               Manager6 var27 = Managers.manager6;
               ItemStack var28 = var27.getItemStack631();
               var73 = var28;
               ItemStack var29 = var73;
               if (var29 == null) {
                  return;
               }
            } else {
               Manager6 var74 = Managers.manager6;
               ItemStack var75 = var74.getItemStack631();
               var73 = var75;
               ItemStack var76 = var73;
               if (var76 == null) {
                  return;
               }
            }

            if (!var73.isEmpty() && var73.getItem() instanceof BlockItem) {
               ClientPlayerEntity var36 = MINECRAFTCLIENT.player;
               double var58 = this.config2.getValue().floatValue();
               boolean var70 = this.config6.getValue();
               HitResult var9 = var36.raycast(var58, 1.0F, var70);
               if (var9 instanceof BlockHitResult) {
                  BlockPos var11 = BlockPos.ofFloored(((BlockHitResult)var9).getPos());
                  ClientWorld var46 = MINECRAFTCLIENT.world;
                  BlockPos var60 = var11;
                  if (var46.isAir(var60)) {
                     BlockPos var61 = var11;
                     if (!this.method438(var61)) {
                        Helper6 var51 = var1.helper6;
                        BlockPos var62 = var11;
                        Color var63 = Settings.getSettingsModule836().method840(40);
                        Color var66 = Settings.getSettingsModule836().method840(145);
                        LinesSidesEnum var72 = LinesSidesEnum.Both;
                        var51.method118(var62, var63, var66, var72);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method438(BlockPos var1) {
      Box var2 = new Box(var1);
      Box var4 = var2;
      Iterator var5 = MINECRAFTCLIENT.world.getEntities().iterator();

      while (var5.hasNext()) {
         Box var18 = ((Entity)var5.next()).getBoundingBox();
         Box var21 = var4;
         if (var18.intersects(var21)) {
            return true;
         }
      }

      return false;
   }
}
