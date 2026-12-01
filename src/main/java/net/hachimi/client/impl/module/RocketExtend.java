package net.hachimi.client.impl.module;

import java.text.DecimalFormat;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.hachimi.client.api.Interface31;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.ClientConnectionChannelRead0Event;
import net.hachimi.client.impl.event.ClientConnectionSendImmediatelyEvent;
import net.hachimi.client.impl.event.ClientPlayNetworkHandlerOnGameJoinEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.mixin.FireworkRocketEntityAccessor;
import net.hachimi.client.util.Helper98;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;

public class RocketExtend extends Toggle {
   private static RocketExtend rocketExtendModule;
   private final List<CommonPongC2SPacket> list;
   private boolean flag;
   private final Interface31 interface31;
   private FireworkRocketEntity fireworkRocketEntity;
   Config<Integer> config1;

   public RocketExtend() {
      super("RocketExtend", "Extends firework boost duration", COMBATMISCEnum.EXPLOITS);
      CopyOnWriteArrayList var15 = new CopyOnWriteArrayList();
      this.list = var15;
      Helper98 var16 = new Helper98();
      this.interface31 = var16;
      Integer var30 = 1;
      Integer var32 = 20;
      Integer var33 = 200;
      NumberConfig var21 = new NumberConfig<>("ExtendedTicks", "The number of ticks to extends", var30, var32, var33);
      Config var18 = this.register(var21);
      this.config1 = var18;
      rocketExtendModule = this;
   }

   public static RocketExtend getRocketExtendModule1275() {
      return rocketExtendModule;
   }

   @Override
   public String getModuleData() {
      if (!this.flag) {
         this.interface31.execute1919();
      }

      DecimalFormat var8 = new DecimalFormat("0.0");
      double var17 = (float)this.interface31.method1914() / 1000.0F;
      return var8.format(var17) + "s";
   }

   @Override
   public void onDisable() {
      if (this.fireworkRocketEntity != null) {
         ((FireworkRocketEntityAccessor)(Object)this.fireworkRocketEntity).hookExplodeAndRemove();
         Object var2 = null;
         this.fireworkRocketEntity = (FireworkRocketEntity)var2;
      }

      this.flag = false;
      this.interface31.execute1919();
      this.execute59();
   }

   @EventListener
   public void onClientPlayNetworkHandlerOnGameJoinEvent(ClientPlayNetworkHandlerOnGameJoinEvent var1) {
      if (this.fireworkRocketEntity != null) {
         ((FireworkRocketEntityAccessor)(Object)this.fireworkRocketEntity).hookExplodeAndRemove();
         Object var3 = null;
         this.fireworkRocketEntity = (FireworkRocketEntity)var3;
      }

      this.flag = false;
      this.interface31.execute1919();
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var9 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var9 == var3 && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (!this.flag) {
               for (Entity var7 : MINECRAFTCLIENT.world.getEntities()) {
                  if (var7 instanceof FireworkRocketEntity var8 && ((FireworkRocketEntityAccessor)(Object)var8).hookWasShotByEntity()) {
                     LivingEntity var34 = ((FireworkRocketEntityAccessor)(Object)var8).hookGetShooter();
                     ClientPlayerEntity var55 = MINECRAFTCLIENT.player;
                     if (var34 == var55) {
                        FireworkRocketEntity var56 = var8;
                        this.fireworkRocketEntity = var56;
                        RocketExtend var36 = this;
                        Interface31 var37 = var36.interface31;
                        var37.execute1919();
                        return;
                     }
                  }
               }

               RocketExtend var70 = this;
               Interface31 var71 = var70.interface31;
               var71.execute1919();
            } else {
               label52: {
                  label51: {
                     if (!Disabler.getDisablerModule1260().isFlag764()) {
                        if (MINECRAFTCLIENT.player.isOnGround()) {
                           RocketExtend var46 = this;
                           boolean var67 = false;
                           var46.flag = var67;
                           RocketExtend var47 = this;
                           FireworkRocketEntity var48 = var47.fireworkRocketEntity;
                           if (var48 == null) {
                              break label52;
                           }
                           break label51;
                        }

                        RocketExtend var43 = this;
                        Interface31 var44 = var43.interface31;
                        RocketExtend var57 = this;
                        Config var58 = var57.config1;
                        Object var59 = var58.getValue();
                        Integer var60 = (Integer)var59;
                        int var61 = var60;
                        long var62 = var61;
                        long var4 = 50L;
                        long var64 = var62 * var4;
                        Long var66 = var64;
                        boolean var45 = var44.method1912(var66);
                        if (!var45) {
                           return;
                        }
                     } else {
                        RocketExtend var72 = this;
                        Interface31 var73 = var72.interface31;
                        RocketExtend var78 = this;
                        Config var79 = var78.config1;
                        Object var80 = var79.getValue();
                        Integer var81 = (Integer)var80;
                        int var82 = var81;
                        long var83 = var82;
                        long var69 = 50L;
                        long var84 = var83 * var69;
                        Long var85 = var84;
                        boolean var74 = var73.method1912(var85);
                        if (!var74) {
                           return;
                        }
                     }

                     RocketExtend var75 = this;
                     boolean var86 = false;
                     var75.flag = var86;
                     RocketExtend var76 = this;
                     FireworkRocketEntity var77 = var76.fireworkRocketEntity;
                     if (var77 == null) {
                        break label52;
                     }
                  }

                  ((FireworkRocketEntityAccessor)(Object)this.fireworkRocketEntity).hookExplodeAndRemove();
                  Object var68 = null;
                  this.fireworkRocketEntity = (FireworkRocketEntity)var68;
               }

               this.execute59();
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionSendImmediatelyEvent(ClientConnectionSendImmediatelyEvent var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            if (var1.getPacket417() instanceof CommonPongC2SPacket var4 && this.flag) {
               var1.cancel();
               List var19 = this.list;
               CommonPongC2SPacket var3 = var4;
               boolean var20 = var19.add(var3);
            }
         }
      }
   }

   @EventListener
   public void onClientConnectionChannelRead0Event(ClientConnectionChannelRead0Event var1) {
      if (MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world != null) {
            label44: {
               if (var1.getPacket417() instanceof EntitiesDestroyS2CPacket var4) {
                  if (this.fireworkRocketEntity == null) {
                     ClientConnectionChannelRead0Event var51 = var1;
                     Packet var52 = var51.getPacket417();
                     boolean var53 = var52 instanceof PlayerPositionLookS2CPacket;
                     if (!var53) {
                        return;
                     }
                     break label44;
                  }

                  for (int var40 : var4.getEntityIds()) {
                     int var48 = this.fireworkRocketEntity.getId();
                     if (var40 == var48) {
                        var1.cancel();
                        this.flag = true;
                        this.interface31.execute1919();
                        return;
                     }
                  }
               }

               ClientConnectionChannelRead0Event var23 = var1;
               Packet var24 = var23.getPacket417();
               boolean var25 = var24 instanceof PlayerPositionLookS2CPacket;
               if (!var25) {
                  return;
               }
            }

            if (this.flag) {
               this.flag = false;
               if (this.fireworkRocketEntity != null) {
                  ((FireworkRocketEntityAccessor)(Object)this.fireworkRocketEntity).hookExplodeAndRemove();
                  Object var45 = null;
                  this.fireworkRocketEntity = (FireworkRocketEntity)var45;
               }

               this.execute59();
            }
         }
      }
   }

   private void execute59() {
      for (CommonPongC2SPacket var4 : this.list) {
         SingleplayerManager var14 = Managers.singleplayerManager;
         CommonPongC2SPacket var2 = var4;
         var14.setValue612(var2);
      }

      this.list.clear();
   }

   public boolean isFlag87() {
      return this.flag;
   }
}
