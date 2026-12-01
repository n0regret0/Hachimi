package net.hachimi.client.impl.module;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import net.hachimi.client.api.EntityInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.enums.INTERACTATTACKEnum;
import net.hachimi.client.api.model.Data18;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionDisconnectEvent;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.GameRendererRenderWorldEvent2;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.util.Helper10;
import net.hachimi.client.util.Helper12;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.TrackedPosition;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Backtrack extends Toggle {
   Config<Float> config1;
   private final Queue<Data18> queue;
   private PlayerEntity playerEntity;
   private TrackedPosition trackedPosition;

   public Backtrack() {
      super("Backtrack", "Delays packets to take advantage of lag compensation", COMBATMISCEnum.EXPLOITS);
      Float var27 = 50.0F;
      Float var29 = 100.0F;
      Float var30 = 1000.0F;
      NumberConfig var18 = new NumberConfig<>("Delay", "The delay to hold packets in ms", var27, var29, var30);
      Config var14 = this.register(var18);
      this.config1 = var14;
      LinkedBlockingQueue var15 = new LinkedBlockingQueue();
      this.queue = var15;
   }

   @Override
   public void onDisable() {
      if (MINECRAFTCLIENT.world != null) {
         this.setValue416(true);
      }
   }

   @EventListener
   public void onClientConnectionDisconnectEvent(ClientConnectionDisconnectEvent var1) {
      this.queue.clear();
      Object var3 = null;
      this.playerEntity = (PlayerEntity)var3;
      Object var7 = null;
      this.trackedPosition = (TrackedPosition)var7;
   }

   @EventListener(priority = 2147483647)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         if (MINECRAFTCLIENT.player.age > 10) {
            this.setValue416(true);
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.world != null
         && MINECRAFTCLIENT.player != null
         && !(var1.getPacket417() instanceof ChatMessageS2CPacket)
         && !(var1.getPacket417() instanceof GameMessageS2CPacket)
         && !(var1.getPacket417() instanceof CommandSuggestionsS2CPacket)) {
         if (!(var1.getPacket417() instanceof PlaySoundS2CPacket)) {
            if (var1.getPacket417() instanceof PlayerPositionLookS2CPacket) {
               Backtrack var146 = this;
               boolean var145 = true;
               var146.setValue416(var145);
            } else {
               label68: {
                  Packet var12 = var1.getPacket417();
                  if (var12 instanceof HealthUpdateS2CPacket) {
                     if (((HealthUpdateS2CPacket)var12).getHealth() <= 0.0) {
                        Backtrack var42 = this;
                        boolean var3 = true;
                        var42.setValue416(var3);
                        return;
                     }

                     Backtrack var43 = this;
                     PlayerEntity var44 = var43.playerEntity;
                     if (var44 == null) {
                        break label68;
                     }
                  } else {
                     Backtrack var147 = this;
                     PlayerEntity var148 = var147.playerEntity;
                     if (var148 == null) {
                        break label68;
                     }
                  }

                  if (this.trackedPosition == null) {
                     ClientConnectionChannelRead0Event var81 = var1;
                     var81.cancel();
                     Backtrack var82 = this;
                     Queue var83 = var82.queue;
                     ClientConnectionChannelRead0Event var127 = var1;
                     Packet var128 = var127.getPacket417();
                     long var132 = System.currentTimeMillis();
                     Data18 var104 = new Data18(var128, var132);
                     boolean var84 = var83.add(var104);
                     return;
                  }

                  Packet var144;
                  if (var1.getPacket417() instanceof EntityPositionS2CPacket var141) {
                     int var54 = var141.getEntityId();
                     int var87 = this.playerEntity.getId();
                     if (var54 == var87) {
                        TrackedPosition var56 = this.trackedPosition;
                        double var119 = var141.getX();
                        double var134 = var141.getY();
                        double var139 = var141.getZ();
                        Vec3d var88 = new Vec3d(var119, var134, var139);
                        var56.setPos(var88);
                        Vec3d var59 = MINECRAFTCLIENT.player.getEyePos();
                        Vec3d var91 = this.trackedPosition.pos;
                        double var60 = var59.distanceTo(var91);
                        Vec3d var107 = MINECRAFTCLIENT.player.getEyePos();
                        Vec3d var123 = this.playerEntity.getPos();
                        double var108 = var107.distanceTo(var123);
                        if (var60 > var108) {
                           this.setValue416(true);
                           return;
                        }
                     }

                     ClientConnectionChannelRead0Event var64 = var1;
                     Packet var65 = var64.getPacket417();
                     var144 = var65;
                     Packet var66 = var144;
                     boolean var67 = var66 instanceof EntityS2CPacket;
                     if (!var67) {
                        break label68;
                     }
                  } else {
                     ClientConnectionChannelRead0Event var149 = var1;
                     Packet var150 = var149.getPacket417();
                     var144 = var150;
                     Packet var151 = var144;
                     boolean var152 = var151 instanceof EntityS2CPacket;
                     if (!var152) {
                        break label68;
                     }
                  }

                  EntityS2CPacket var142 = (EntityS2CPacket)var144;
                  EntityS2CPacket var70 = var142;
                  ClientWorld var94 = MINECRAFTCLIENT.world;
                  Entity var71 = var70.getEntity(var94);
                  PlayerEntity var96 = this.playerEntity;
                  if (var71 == var96) {
                     TrackedPosition var73 = this.trackedPosition;
                     TrackedPosition var98 = this.trackedPosition;
                     long var112 = var142.getDeltaX();
                     long var130 = var142.getDeltaY();
                     long var137 = var142.getDeltaZ();
                     Vec3d var99 = var98.withDelta(var112, var130, var137);
                     var73.setPos(var99);
                     Vec3d var76 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var102 = this.trackedPosition.pos;
                     double var77 = var76.distanceTo(var102);
                     Vec3d var116 = MINECRAFTCLIENT.player.getEyePos();
                     Vec3d var126 = this.playerEntity.getPos();
                     double var117 = var116.distanceTo(var126);
                     if (var77 > var117) {
                        this.setValue416(true);
                        return;
                     }
                  }
               }

               ClientConnectionChannelRead0Event var153 = var1;
               var153.cancel();
               Backtrack var154 = this;
               Queue var155 = var154.queue;
               ClientConnectionChannelRead0Event var158 = var1;
               Packet var159 = var158.getPacket417();
               long var160 = System.currentTimeMillis();
               Data18 var157 = new Data18(var159, var160);
               boolean var156 = var155.add(var157);
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null && MINECRAFTCLIENT.world != null) {
         if (MINECRAFTCLIENT.player.age > 10) {
            if (var1.getPacket417() instanceof EntityInterface var4) {
               INTERACTATTACKEnum var20 = var4.getType();
               INTERACTATTACKEnum var33 = INTERACTATTACKEnum.ATTACK;
               if (var20 == var33) {
                  Entity var42 = var4.getEntity();
                  if (var42 instanceof PlayerEntity var6) {
                     Entity var27 = var42;
                     PlayerEntity var35 = this.playerEntity;
                     if (var27 != var35) {
                        this.setValue416(true);
                        TrackedPosition var37 = new TrackedPosition();
                        this.trackedPosition = var37;
                        TrackedPosition var31 = this.trackedPosition;
                        Vec3d var40 = var42.getTrackedPosition().pos;
                        var31.setPos(var40);
                     }

                     PlayerEntity var41 = var6;
                     this.playerEntity = var41;
                  }
               }
            }
         }
      }
   }

   @EventListener
   public void onGameRendererRenderWorldEvent2(GameRendererRenderWorldEvent2 var1) {
      Helper10.execute142();
      if (this.playerEntity != null && this.trackedPosition != null) {
         EntityDimensions var11 = PlayerEntity.STANDING_DIMENSIONS;
         Vec3d var18 = this.trackedPosition.pos;
         Box var7 = var11.getBoxAt(var18);
         MatrixStack var14 = var1.getMatrixStack135();
         Box var19 = var7;
         int var21 = Settings.getSettingsModule836().method626(40);
         Helper12.method156(var14, var19, var21);
         MatrixStack var16 = var1.getMatrixStack135();
         Box var20 = var7;
         int var24 = Settings.getSettingsModule836().method626(145);
         Helper12.method170(var16, var20, 1.5F, var24);
      }

      Helper10.execute143();
   }

   private void setValue416(boolean var1) {
      Queue<Data18> var34 = this.queue;

      for (Data18 var5 : new LinkedBlockingQueue<>(var34)) {
         if (!var1) {
            long var15 = System.currentTimeMillis();
            long var36 = var5.a();
            float var19 = (float)(var15 - var36);
            float var31 = this.config1.getValue();
            if (var19 > var31) {
               Backtrack var21 = this;
               Data18 var32 = var5;
               Packet var33 = var32.b();
               var21.setValue612(var33);
               Backtrack var22 = this;
               Queue var23 = var22.queue;
               Object var24 = var23.remove();
            }
         } else {
            Backtrack var38 = this;
            Data18 var42 = var5;
            Packet var43 = var42.b();
            var38.setValue612(var43);
            Backtrack var39 = this;
            Queue var40 = var39.queue;
            Object var41 = var40.remove();
         }
      }

      Object var25 = null;
      this.playerEntity = (PlayerEntity)var25;
      Object var26 = null;
      this.trackedPosition = (TrackedPosition)var26;
   }

   private void setValue612(Packet<?> var1) {
      ClientPlayNetworkHandler var4 = MINECRAFTCLIENT.getNetworkHandler();
      ((Packet)var1).apply(var4);
   }
}
