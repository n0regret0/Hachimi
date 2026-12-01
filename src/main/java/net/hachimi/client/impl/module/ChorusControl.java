package net.hachimi.client.impl.module;

import java.awt.Color;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.LinesSidesEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayerEntityMoveEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper6;
import net.hachimi.client.util.ToJsonHelper;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ChorusFruitItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class ChorusControl extends Toggle {
   Config<ToJsonHelper> config1;
   private PlayerPositionLookS2CPacket playerPositionLookS2CPac;
   private boolean flag;
   private static final String a = "-confirm";

   public ChorusControl() {
      super("ChorusControl", "Allows player to control chorus teleports", COMBATMISCEnum.EXPLOITS);
      String var34 = this.getId() + a;
      ToJsonHelper var32 = new ToJsonHelper(var34, -1, () -> {});
      MacroConfig var24 = new MacroConfig("Confirm", "Confirm the teleport", var32);
      Config var17 = this.register(var24);
      this.config1 = var17;
      if (Managers.errorInHashManager != null) {
         ErrorInHashManager var14 = Managers.errorInHashManager;
         ToJsonHelper var21 = this.config1.getValue();
         var14.setValue561(var21);
      }
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.getNetworkHandler() != null && this.playerPositionLookS2CPac != null) {
         PlayerPositionLookS2CPacket var7 = this.playerPositionLookS2CPac;
         ClientPlayNetworkHandler var10 = MINECRAFTCLIENT.getNetworkHandler();
         var7.apply(var10);
      }

      Object var11 = null;
      this.playerPositionLookS2CPac = (PlayerPositionLookS2CPacket)var11;
      this.flag = false;
   }

   @EventListener(priority = 999999)
   public void onClientPlayerEntityMoveEvent(ClientPlayerEntityMoveEvent var1) {
      if (this.playerPositionLookS2CPac != null) {
         var1.setValue359(0.0);
         var1.setValue360(0.0);
         var1.setValue361(0.0);
         var1.cancel();
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            if (!this.flag && MINECRAFTCLIENT.player.isUsingItem()) {
               ClientPlayerEntity var14 = MINECRAFTCLIENT.player;
               Hand var44 = MINECRAFTCLIENT.player.getActiveHand();
               ItemStack var4 = var14.getStackInHand(var44);
               if (var4.getItem() instanceof ChorusFruitItem) {
                  ItemStack var19 = var4;
                  ClientPlayerEntity var46 = MINECRAFTCLIENT.player;
                  int var20 = var19.getMaxUseTime(var46);
                  int var49 = MINECRAFTCLIENT.player.getItemUseTime();
                  if (var20 - var49 <= 1) {
                     this.flag = true;
                  }
               }
            }

            if (!MINECRAFTCLIENT.player.isSneaking()) {
               if (this.config1.getValue() == null || !this.config1.getValue().isFlag86()) {
                  return;
               }

               ChorusControl var34 = this;
               PlayerPositionLookS2CPacket var35 = var34.playerPositionLookS2CPac;
               if (var35 == null) {
                  return;
               }
            } else {
               ChorusControl var55 = this;
               PlayerPositionLookS2CPacket var56 = var55.playerPositionLookS2CPac;
               if (var56 == null) {
                  return;
               }
            }

            if (MINECRAFTCLIENT.getNetworkHandler() != null) {
               PlayerPositionLookS2CPacket var39 = this.playerPositionLookS2CPac;
               ClientPlayNetworkHandler var53 = MINECRAFTCLIENT.getNetworkHandler();
               var39.apply(var53);
            }

            Object var54 = null;
            this.playerPositionLookS2CPac = (PlayerPositionLookS2CPacket)var54;
            this.flag = false;
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var4 && this.flag) {
         PlayerPositionLookS2CPacket var3 = var4;
         this.playerPositionLookS2CPac = var3;
         var1.cancel();
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (this.playerPositionLookS2CPac != null) {
         if (!(var1.getPacket417() instanceof PlayerMoveC2SPacket)) {
            if (var1.getPacket417() instanceof TeleportConfirmC2SPacket) {
               ClientConnectionSendImmediatelyEvent var10 = var1;
               var10.cancel();
            }
         } else {
            ClientConnectionSendImmediatelyEvent var11 = var1;
            var11.cancel();
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      if (this.playerPositionLookS2CPac != null && var1.helper6 != null) {
         double var21 = this.playerPositionLookS2CPac.getX();
         double var28 = this.playerPositionLookS2CPac.getY();
         double var33 = this.playerPositionLookS2CPac.getZ();
         Vec3d var13 = new Vec3d(var21, var28, var33);
         Vec3d var8 = var13;
         EntityDimensions var14 = PlayerEntity.STANDING_DIMENSIONS;
         Vec3d var18 = var8;
         Box var9 = var14.getBoxAt(var18);
         Helper6 var17 = var1.helper6;
         Box var19 = var9;
         Color var24 = Settings.getSettingsModule836().method840(60);
         Color var26 = Settings.getSettingsModule836().method840(100);
         LinesSidesEnum var31 = LinesSidesEnum.Both;
         var17.method119(var19, var24, var26, var31, 0);
      }
   }
}
