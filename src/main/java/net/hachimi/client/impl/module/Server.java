package net.hachimi.client.impl.module;

import java.time.Instant;
import java.util.BitSet;
import java.util.UUID;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Concurrent;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.GameMenuScreenDisconnectEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.network.encryption.NetworkEncryptionUtils.SecureRandomUtil;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.message.LastSeenMessageList.Acknowledgment;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket.Reason;

public class Server extends Concurrent {
   Config<Boolean> config;
   Config<Boolean> config1;
   Config<Boolean> config2;
   Config<Boolean> config3;

   public Server() {
      super("Server", "Prevents servers actions on player", COMBATMISCEnum.MISC);
      Boolean var51 = true;
      BooleanConfig var24 = new BooleanConfig("NoDemo", "Prevents servers from forcing you to a demo screen", var51);
      Config var15 = this.register(var24);
      this.config = var15;
      Boolean var55 = false;
      BooleanConfig var25 = new BooleanConfig("NoResourcePack", "Prevents server from forcing resource pack", var55);
      Config var17 = this.register(var25);
      this.config1 = var17;
      Boolean var59 = false;
      BooleanConfig var26 = new BooleanConfig("NoServerCrash", "Prevents server packets from crashing the client", var59);
      Config var19 = this.register(var26);
      this.config2 = var19;
      Boolean var63 = false;
      BooleanConfig var27 = new BooleanConfig("IllegalDisconnect", "Disconnects by getting kicked from server", var63);
      Config var21 = this.register(var27);
      this.config3 = var21;
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      Packet var8 = var1.getPacket417();
      if (var8 instanceof GameStateChangeS2CPacket) {
         Reason var18 = ((GameStateChangeS2CPacket)var8).getReason();
         Reason var3 = GameStateChangeS2CPacket.DEMO_MESSAGE_SHOWN;
         if (var18 == var3 && !MINECRAFTCLIENT.isDemo() && this.config.getValue()) {
            Hachimi.info("Server attempted to use Demo mode features on you!");
            var1.cancel();
         }
      }

      if (var1.getPacket417() instanceof ResourcePackSendS2CPacket && this.config1.getValue()) {
         var1.cancel();
         SingleplayerManager var38 = Managers.singleplayerManager;
         UUID var232 = MINECRAFTCLIENT.player.getUuid();
         Status var6 = Status.DECLINED;
         ResourcePackStatusC2SPacket var173 = new ResourcePackStatusC2SPacket(var232, var6);
         var38.setValue612(var173);
      }

      if (MINECRAFTCLIENT.world != null) {
         if (this.config2.getValue()) {
            label185: {
               label186: {
                  label167: {
                     Packet var236;
                     label154: {
                        label168: {
                           Packet var235;
                           if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket var233) {
                              if (var233.getX() > 3.0E7) {
                                 break label186;
                              }

                              double var57 = var233.getY();
                              double var188 = MINECRAFTCLIENT.world.getTopY();
                              if (var57 > var188 || var233.getZ() > 3.0E7 || var233.getX() < -3.0E7) {
                                 break label186;
                              }

                              double var69 = var233.getY();
                              double var197 = MINECRAFTCLIENT.world.getBottomY();
                              if (var69 < var197) {
                                 break label186;
                              }

                              if (var233.getZ() < -3.0E7) {
                                 ClientConnectionChannelRead0Event var76 = var1;
                                 var76.cancel();
                                 return;
                              }

                              ClientConnectionChannelRead0Event var77 = var1;
                              Packet var78 = var77.getPacket417();
                              var235 = var78;
                              Packet var79 = var235;
                              boolean var80 = var79 instanceof ExplosionS2CPacket;
                              if (!var80) {
                                 break label168;
                              }
                           } else {
                              ClientConnectionChannelRead0Event var239 = var1;
                              Packet var240 = var239.getPacket417();
                              var235 = var240;
                              Packet var241 = var235;
                              boolean var242 = var241 instanceof ExplosionS2CPacket;
                              if (!var242) {
                                 break label168;
                              }
                           }

                           ExplosionS2CPacket var234 = (ExplosionS2CPacket)var235;
                           if (var234.getX() > 3.0E7) {
                              break label185;
                           }

                           double var88 = var234.getY();
                           double var206 = MINECRAFTCLIENT.world.getTopY();
                           if (var88 > var206 || var234.getZ() > 3.0E7 || var234.getX() < -3.0E7) {
                              break label185;
                           }

                           double var100 = var234.getY();
                           double var215 = MINECRAFTCLIENT.world.getBottomY();
                           if (var100 < var215
                              || var234.getZ() < -3.0E7
                              || var234.getRadius() > 1000.0F
                              || var234.getAffectedBlocks().size() > 1000
                              || var234.getPlayerVelocityX() > 1000.0F
                              || var234.getPlayerVelocityY() > 1000.0F
                              || var234.getPlayerVelocityZ() > 1000.0F
                              || var234.getPlayerVelocityX() < -1000.0F
                              || var234.getPlayerVelocityY() < -1000.0F) {
                              break label185;
                           }

                           if (var234.getPlayerVelocityZ() < -1000.0F) {
                              ClientConnectionChannelRead0Event var131 = var1;
                              var131.cancel();
                              return;
                           }

                           ClientConnectionChannelRead0Event var132 = var1;
                           Packet var133 = var132.getPacket417();
                           var236 = var133;
                           Packet var134 = var236;
                           boolean var135 = var134 instanceof EntityVelocityUpdateS2CPacket;
                           if (!var135) {
                              break label167;
                           }
                           break label154;
                        }

                        ClientConnectionChannelRead0Event var244 = var1;
                        Packet var245 = var244.getPacket417();
                        var236 = var245;
                        Packet var246 = var236;
                        boolean var247 = var246 instanceof EntityVelocityUpdateS2CPacket;
                        if (!var247) {
                           break label167;
                        }
                     }

                     EntityVelocityUpdateS2CPacket var9 = (EntityVelocityUpdateS2CPacket)var236;
                     if (var9.getVelocityX() > 1000.0
                        || var9.getVelocityY() > 1000.0
                        || var9.getVelocityZ() > 1000.0
                        || var9.getVelocityX() < -1000.0
                        || var9.getVelocityY() < -1000.0) {
                        ClientConnectionChannelRead0Event var248 = var1;
                        var248.cancel();
                        return;
                     }

                     if (var9.getVelocityZ() < -1000.0) {
                        ClientConnectionChannelRead0Event var162 = var1;
                        var162.cancel();
                        return;
                     }
                  }

                  Packet var237 = var1.getPacket417();
                  if (var237 instanceof ParticleS2CPacket && ((ParticleS2CPacket)var237).getCount() > 500) {
                     var1.cancel();
                  }

                  return;
               }

               ClientConnectionChannelRead0Event var238 = var1;
               var238.cancel();
               return;
            }

            ClientConnectionChannelRead0Event var243 = var1;
            var243.cancel();
         }
      }
   }

   @EventListener
   public void onGameMenuScreenDisconnectEvent(GameMenuScreenDisconnectEvent var1) {
      if (this.config3.getValue()) {
         SingleplayerManager var16 = Managers.singleplayerManager;
         Instant var18 = Instant.now();
         long var19 = SecureRandomUtil.nextLong();
         Object var7 = null;
         BitSet var10 = new BitSet(2);
         Acknowledgment var8 = new Acknowledgment(1, var10);
         ChatMessageC2SPacket var3 = new ChatMessageC2SPacket("§", var18, var19, (MessageSignatureData)var7, var8);
         var16.setValue612(var3);
      }
   }
}
