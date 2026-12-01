package net.hachimi.client.impl.module;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper100;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;

public class PacketEat extends Toggle {
   private static PacketEat packetEatModule;
   Config<Boolean> config1;
   Config<Integer> config2;
   Config<Boolean> config6;
   private final Helper100 helper100;

   public PacketEat() {
      super("PacketEat", "Send eat packet", COMBATMISCEnum.PLAYER);
      Boolean var46 = true;
      BooleanConfig var25 = new BooleanConfig("EatDesync", "Spam send use packet", var46);
      Config var17 = this.register(var25);
      this.config1 = var17;
      Integer var50 = 0;
      Integer var57 = 3;
      Integer var59 = 10;
      NumberConfig var26 = new NumberConfig<>("Delay", "The delay of packet", var50, var57, var59);
      Config var19 = this.register(var26);
      this.config2 = var19;
      Boolean var54 = false;
      BooleanConfig var27 = new BooleanConfig("SilentEat", "Cancel the RELEASE_USE_ITEM Packet", var54);
      Config var21 = this.register(var27);
      this.config6 = var21;
      Helper100 var22 = new Helper100();
      this.helper100 = var22;
      packetEatModule = this;
   }

   public static PacketEat getPacketEatModule1537() {
      return packetEatModule;
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (this.config1.getValue()) {
            Helper100 var13 = this.helper100;
            Number var53 = this.config2.getValue();
            if (var13.method1912(var53)) {
               if (MINECRAFTCLIENT.player.isUsingItem()) {
                  ComponentMap var23 = MINECRAFTCLIENT.player.getActiveItem().getItem().getComponents();
                  ComponentType var54 = DataComponentTypes.FOOD;
                  if (var23.contains(var54)) {
                     Managers.singleplayerManager.setValue614(var0 -> {
                        Hand var7 = MINECRAFTCLIENT.player.getActiveHand();
                        float var9 = MINECRAFTCLIENT.player.getYaw();
                        float var11 = MINECRAFTCLIENT.player.getPitch();
                        return new PlayerInteractItemC2SPacket(var7, var0, var9, var11);
                     });
                     this.helper100.execute1919();
                     return;
                  }

                  MinecraftClient var28 = MINECRAFTCLIENT;
                  GameOptions var29 = var28.options;
                  KeyBinding var30 = var29.useKey;
                  boolean var31 = var30.isPressed();
                  if (!var31) {
                     return;
                  }
               } else {
                  MinecraftClient var59 = MINECRAFTCLIENT;
                  GameOptions var60 = var59.options;
                  KeyBinding var61 = var60.useKey;
                  boolean var62 = var61.isPressed();
                  if (!var62) {
                     return;
                  }
               }

               ComponentMap var36 = Managers.manager6.getItemStack631().getItem().getComponents();
               ComponentType var56 = DataComponentTypes.FOOD;
               if (var36.contains(var56)) {
                  Managers.singleplayerManager.setValue614(var0 -> {
                     Hand var2 = Hand.MAIN_HAND;
                     float var7 = MINECRAFTCLIENT.player.getYaw();
                     float var9 = MINECRAFTCLIENT.player.getPitch();
                     return new PlayerInteractItemC2SPacket(var2, var0, var7, var9);
                  });
                  this.helper100.execute1919();
               } else {
                  ComponentMap var46 = MINECRAFTCLIENT.player.getOffHandStack().getItem().getComponents();
                  ComponentType var58 = DataComponentTypes.FOOD;
                  if (var46.contains(var58)) {
                     Managers.singleplayerManager.setValue614(var0 -> {
                        Hand var2 = Hand.OFF_HAND;
                        float var7 = MINECRAFTCLIENT.player.getYaw();
                        float var9 = MINECRAFTCLIENT.player.getPitch();
                        return new PlayerInteractItemC2SPacket(var2, var0, var7, var9);
                     });
                     this.helper100.execute1919();
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && this.config6.getValue()) {
         Packet var4 = var1.getPacket417();
         if (var4 instanceof PlayerActionC2SPacket) {
            Action var20 = ((PlayerActionC2SPacket)var4).getAction();
            Action var3 = Action.RELEASE_USE_ITEM;
            if (var20 == var3) {
               ComponentMap var26 = MINECRAFTCLIENT.player.getActiveItem().getItem().getComponents();
               ComponentType var29 = DataComponentTypes.FOOD;
               if (var26.contains(var29)) {
                  var1.cancel();
               }
            }
         }
      }
   }

   public boolean isFlag87() {
      return this.config1.getValue();
   }
}
