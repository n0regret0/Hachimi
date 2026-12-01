package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediately2Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.TridentItemOnStoppedUsingEvent;
import net.hachimi.client.impl.event.TridentItemUseEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class TridentTweaks extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;
   Config<Boolean> config7;
   Config<Integer> config8;

   public TridentTweaks() {
      super("TridentTweaks", "Tridents util", COMBATMISCEnum.EXPLOIT);
      Boolean var62 = false;
      BooleanConfig var29 = new BooleanConfig("Dupe", "Dupe exploit", var62);
      Config var18 = this.register(var29);
      this.config1 = var18;
      Boolean var66 = true;
      BooleanConfig var30 = new BooleanConfig("AllowNoWater", "Allows you to fly using tridents even without water", var66);
      Config var20 = this.register(var30);
      this.config2 = var20;
      Boolean var70 = true;
      BooleanConfig var31 = new BooleanConfig("Instant", "Removes the pullback of the trident", var70);
      Config var22 = this.register(var31);
      this.config6 = var22;
      Boolean var74 = false;
      BooleanConfig var32 = new BooleanConfig("Spam", "Automatically uses riptide", var74);
      Config var24 = this.register(var32);
      this.config7 = var24;
      Integer var78 = 0;
      Integer var84 = 3;
      Integer var85 = 20;
      NumberConfig var33 = new NumberConfig<>("Ticks", "The ticks between riptide boost", var78, var84, var85, () -> this.config7.getValue());
      Config var26 = this.register(var33);
      this.config8 = var26;
   }

   @EventListener(priority = -1000)
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (this.config1.getValue() && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.interactionManager != null) {
         Packet var8 = var1.getPacket417();
         if (var8 instanceof PlayerActionC2SPacket) {
            Action var25 = ((PlayerActionC2SPacket)var8).getAction();
            Action var3 = Action.RELEASE_USE_ITEM;
            if (var25 == var3) {
               ClientPlayerInteractionManager var27 = MINECRAFTCLIENT.interactionManager;
               int var31 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
               int var34 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
               SlotActionType var6 = SlotActionType.SWAP;
               ClientPlayerEntity var35 = MINECRAFTCLIENT.player;
               var27.clickSlot(var31, 3, var34, var6, var35);
            }
         }
      }
   }

   @EventListener(priority = 1000)
   public void onClientConnectionSendImmediately2Event(ClientConnectionSendImmediately2Event var1) {
      if (this.config1.getValue() && MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.interactionManager != null) {
         Packet var8 = var1.getPacket417();
         if (var8 instanceof PlayerActionC2SPacket) {
            Action var25 = ((PlayerActionC2SPacket)var8).getAction();
            Action var3 = Action.RELEASE_USE_ITEM;
            if (var25 == var3) {
               ClientPlayerInteractionManager var27 = MINECRAFTCLIENT.interactionManager;
               int var31 = MINECRAFTCLIENT.player.currentScreenHandler.syncId;
               int var34 = MINECRAFTCLIENT.player.getInventory().selectedSlot;
               SlotActionType var6 = SlotActionType.SWAP;
               ClientPlayerEntity var35 = MINECRAFTCLIENT.player;
               var27.clickSlot(var31, 3, var34, var6, var35);
            }
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var7 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var7 != var3 && this.config7.getValue() && MINECRAFTCLIENT.player != null) {
         Item var18 = MINECRAFTCLIENT.player.getMainHandStack().getItem();
         Item var25 = Items.TRIDENT;
         if (var18 == var25) {
            int var21 = MINECRAFTCLIENT.player.getItemUseTime();
            int var30 = this.config8.getValue();
            if (var21 >= var30) {
               SingleplayerManager var22 = Managers.singleplayerManager;
               Action var4 = Action.RELEASE_USE_ITEM;
               BlockPos var5 = BlockPos.ORIGIN;
               Direction var6 = Direction.DOWN;
               PlayerActionC2SPacket var31 = new PlayerActionC2SPacket(var4, var5, var6);
               var22.setValue612(var31);
               MINECRAFTCLIENT.player.stopUsingItem();
            }
         }
      }
   }

   @EventListener
   public void onTridentItemOnStoppedUsingEvent(TridentItemOnStoppedUsingEvent var1) {
      if (this.config6.getValue()) {
         var1.cancel();
      }
   }

   @EventListener
   public void onTridentItemUseEvent(TridentItemUseEvent var1) {
      if (this.config2.getValue()) {
         var1.cancel();
      }
   }
}
