package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerBreakBEvent;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerInteraEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.hit.BlockHitResult;

public class NoGlitch extends Toggle {
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config6;

   public NoGlitch() {
      super("NoGlitch", "Prevents blocks from being glitched in the world", COMBATMISCEnum.EXPLOITS);
      Boolean var42 = false;
      BooleanConfig var21 = new BooleanConfig("Totem", "Remove the totem when you are popping", var42);
      Config var14 = this.register(var21);
      this.config1 = var14;
      Boolean var46 = false;
      BooleanConfig var22 = new BooleanConfig("Place", "Places blocks only after the server confirms", var46);
      Config var16 = this.register(var22);
      this.config2 = var16;
      Boolean var50 = false;
      BooleanConfig var23 = new BooleanConfig("Destroy", "Destroys blocks only after the server confirms", var50);
      Config var18 = this.register(var23);
      this.config6 = var18;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.world != null
         && MINECRAFTCLIENT.player != null
         && this.config1.getValue()
         && var1.getPacket417() instanceof EntityStatusS2CPacket var5
         && var5.getStatus() == 35) {
         EntityStatusS2CPacket var23 = var5;
         ClientWorld var46 = MINECRAFTCLIENT.world;
         Entity var54 = var23.getEntity(var46);
         if (var54 != null && var54.isAlive()) {
            Entity var28 = var54;
            ClientPlayerEntity var48 = MINECRAFTCLIENT.player;
            if (var28 == var48) {
               Item var31 = Managers.manager6.getItemStack631().getItem();
               Item var49 = Items.TOTEM_OF_UNDYING;
               if (var31 == var49) {
                  PlayerInventory var34 = MINECRAFTCLIENT.player.getInventory();
                  int var51 = Managers.manager6.method77();
                  ItemStack var35 = var34.removeStack(var51);
               } else {
                  Item var39 = MINECRAFTCLIENT.player.getOffHandStack().getItem();
                  Item var52 = Items.TOTEM_OF_UNDYING;
                  if (var39 == var52) {
                     DefaultedList var43 = MINECRAFTCLIENT.player.getInventory().offHand;
                     ItemStack var4 = ItemStack.EMPTY;
                     Object var44 = var43.set(0, var4);
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientPlayerInteractionManagerInteraEvent(ClientPlayerInteractionManagerInteraEvent var1) {
      if (this.config2.getValue()) {
         ClientPlayerEntity var9 = MINECRAFTCLIENT.player;
         Hand var19 = var1.getHand380();
         if (var9.getStackInHand(var19).getItem() instanceof BlockItem && !MINECRAFTCLIENT.isInSingleplayer()) {
            var1.cancel();
            Managers.singleplayerManager.setValue614(var1x -> {
               Hand var6 = var1.getHand380();
               BlockHitResult var7 = var1.getBlockHitResult411();
               return new PlayerInteractBlockC2SPacket(var6, var7, var1x);
            });
            ClientPlayerEntity var18 = MINECRAFTCLIENT.player;
            Hand var23 = var1.getHand380();
            var18.swingHand(var23);
         }
      }
   }

   @EventListener
   public void onClientPlayerInteractionManagerBreakBEvent(ClientPlayerInteractionManagerBreakBEvent var1) {
      if (this.config6.getValue() && !MINECRAFTCLIENT.isInSingleplayer()) {
         var1.cancel();
      }
   }
}
