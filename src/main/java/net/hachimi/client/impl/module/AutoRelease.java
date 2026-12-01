package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class AutoRelease extends Toggle {
   Config<Boolean> config1;
   Config<Integer> config2;
   Config<Boolean> config6;

   public AutoRelease() {
      super("AutoRelease", "Automatically releases a charged bow", COMBATMISCEnum.COMBAT);
      Boolean var43 = false;
      BooleanConfig var22 = new BooleanConfig("Crossbow", "Automatically releases crossbow when fully charged", var43);
      Config var15 = this.register(var22);
      this.config1 = var15;
      Integer var47 = 3;
      Integer var54 = 5;
      Integer var56 = 20;
      NumberConfig var23 = new NumberConfig<>("Ticks", "Ticks before releasing the bow charge", var47, var54, var56);
      Config var17 = this.register(var23);
      this.config2 = var17;
      Boolean var51 = false;
      BooleanConfig var24 = new BooleanConfig("TPS-Sync", "Sync bow release to server ticks", var51);
      Config var19 = this.register(var24);
      this.config6 = var19;
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      if (!SelfBow.getSelfBowModule1210().isFlag84()) {
         StageEvent.EventStage var12 = var1.getStage();
         StageEvent.EventStage var3 = StageEvent.EventStage.POST;
         if (var12 == var3) {
            ItemStack var8 = MINECRAFTCLIENT.player.getMainHandStack();
            Item var17 = var8.getItem();
            Item var53 = Items.BOW;
            if (var17 == var53) {
               float var52;
               if (this.config6.getValue()) {
                  float var65 = Managers.manager4.method363();
                  var52 = 20.0F - var65;
               } else {
                  var52 = 0.0F;
               }

               float var9 = var52;
               float var46 = MINECRAFTCLIENT.player.getItemUseTime();
               float var66 = var9;
               float var47 = var46 + var66;
               float var72 = this.config2.getValue().intValue();
               if (var47 >= var72) {
                  SingleplayerManager var49 = Managers.singleplayerManager;
                  Action var76 = Action.RELEASE_USE_ITEM;
                  BlockPos var77 = BlockPos.ORIGIN;
                  Direction var78 = Direction.DOWN;
                  PlayerActionC2SPacket var73 = new PlayerActionC2SPacket(var76, var77, var78);
                  var49.setValue612(var73);
                  MINECRAFTCLIENT.player.stopUsingItem();
               }
            } else if (this.config1.getValue()) {
               Item var24 = var8.getItem();
               Item var54 = Items.CROSSBOW;
               if (var24 == var54) {
                  float var28 = MINECRAFTCLIENT.player.getItemUseTime();
                  ItemStack var57 = MINECRAFTCLIENT.player.getMainHandStack();
                  ClientPlayerEntity var74 = MINECRAFTCLIENT.player;
                  float var59 = CrossbowItem.getPullTime(var57, var74);
                  if (var28 / var59 > 1.0F) {
                     SingleplayerManager var31 = Managers.singleplayerManager;
                     Action var5 = Action.RELEASE_USE_ITEM;
                     BlockPos var6 = BlockPos.ORIGIN;
                     Direction var7 = Direction.DOWN;
                     PlayerActionC2SPacket var61 = new PlayerActionC2SPacket(var5, var6, var7);
                     var31.setValue612(var61);
                     MINECRAFTCLIENT.player.stopUsingItem();
                     ClientPlayerInteractionManager var35 = MINECRAFTCLIENT.interactionManager;
                     ClientPlayerEntity var63 = MINECRAFTCLIENT.player;
                     Hand var75 = Hand.MAIN_HAND;
                     ActionResult var36 = var35.interactItem(var63, var75);
                  }
               }
            }
         }
      }
   }
}
