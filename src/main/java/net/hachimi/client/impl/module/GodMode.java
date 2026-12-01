package net.hachimi.client.impl.module;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.PACKETPORTALEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPostEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;

public class GodMode extends Toggle {
   private static GodMode godModeModule;
   Config<PACKETPORTALEnum> config1;
   Config<Boolean> config2;
   private double doubleVal;
   private double doubleVal3;
   private double doubleVal4;
   private boolean flag;
   private boolean flag5;
   private final Interface31 interface31;

   public GodMode() {
      super("GodMode", "Makes the player invincible", COMBATMISCEnum.EXPLOITS);
      PACKETPORTALEnum var35 = PACKETPORTALEnum.PORTAL;
      PACKETPORTALEnum[] var40 = PACKETPORTALEnum.values();
      EnumConfig var21 = new EnumConfig<>("Mode", "The mode for the invulnerability exploit", var35, var40);
      Config var15 = this.register(var21);
      this.config1 = var15;
      Boolean var39 = true;
      BooleanConfig var22 = new BooleanConfig("PositionAdjust", "Adjusts position to match server portal position", var39, () -> {
         Object var4 = this.config1.getValue();
         PACKETPORTALEnum var2 = PACKETPORTALEnum.PORTAL;
         boolean var6;
         if (var4 == var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      });
      Config var17 = this.register(var22);
      this.config2 = var17;
      Helper98 var18 = new Helper98();
      this.interface31 = var18;
      godModeModule = this;
   }

   public static GodMode getGodModeModule1266() {
      return godModeModule;
   }

   @Override
   public void execute54() {
      this.doubleVal = 0.0;
      this.doubleVal3 = 0.0;
      this.doubleVal4 = 0.0;
   }

   @Override
   public void onDisable() {
      this.flag = false;
      this.flag5 = false;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         Object var11 = this.config1.getValue();
         PACKETPORTALEnum var3 = PACKETPORTALEnum.PORTAL;
         if (var11 == var3) {
            if (MINECRAFTCLIENT.currentScreen instanceof DownloadingTerrainScreen) {
               this.flag = true;
               MinecraftClient var16 = MINECRAFTCLIENT;
               Object var40 = null;
               var16.currentScreen = (Screen)var40;
               this.interface31.execute1919();
            }

            if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var6) {
               if (this.config2.getValue() && !MINECRAFTCLIENT.player.isRiding()) {
                  double var42 = var6.getX();
                  this.doubleVal = var42;
                  double var45 = var6.getY();
                  this.doubleVal3 = var45;
                  double var48 = var6.getZ();
                  this.doubleVal4 = var48;
                  ClientPlayerEntity var37 = MINECRAFTCLIENT.player;
                  double var51 = var6.getX();
                  double var53 = var6.getY();
                  double var55 = var6.getZ();
                  var37.setPosition(var51, var53, var55);
               }

               var1.cancel();
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (var1.getPacket417() instanceof TeleportConfirmC2SPacket) {
         Object var8 = this.config1.getValue();
         PACKETPORTALEnum var3 = PACKETPORTALEnum.PACKET;
         if (var8 == var3 && this.flag5) {
            var1.cancel();
         }
      }
   }

   @EventListener
   public void onMinecraftClient2TickPostEvent(MinecraftClient2TickPostEvent var1) {
      LivingEntity var4 = var1.getLivingEntity372();
      ClientPlayerEntity var6 = MINECRAFTCLIENT.player;
      if (var4 == var6) {
         this.flag5 = true;
      }
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var8 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var8 == var3) {
         Object var11 = this.config1.getValue();
         PACKETPORTALEnum var32 = PACKETPORTALEnum.PORTAL;
         if (var11 == var32 && this.doubleVal != 0.0 && this.doubleVal3 != 0.0 && this.doubleVal4 != 0.0 && this.flag) {
            ClientPlayerEntity var27 = MINECRAFTCLIENT.player;
            double var34 = this.doubleVal;
            double var43 = this.doubleVal3;
            double var45 = this.doubleVal4;
            var27.setPosition(var34, var43, var45);
            Interface31 var29 = this.interface31;
            Integer var37 = 2500;
            if (var29.method1912(var37)) {
               this.flag = false;
            }
         }
      }
   }

   public boolean isFlag87() {
      if (this.isFlag84()) {
         Object var6 = this.config1.getValue();
         PACKETPORTALEnum var2 = PACKETPORTALEnum.PORTAL;
         if (var6 == var2) {
            return true;
         }
      }

      return false;
   }
}
