package net.hachimi.client.impl.manager;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientPlayerInteractionManagerRedireEvent;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper140;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.util.math.Vec3d;

public class Manager10 implements Interface30 {
   private boolean flag;

   public Manager10() {
      EventBus.INSTANCE.subscribe(this);
   }

   public void method381(double var1, double var3, double var5) {
      if (MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.player.setVelocity(var1, var3, var5);
      }
   }

   public void setValue362(Vec3d var1) {
      double var6 = var1.x;
      double var8 = var1.y;
      double var10 = var1.z;
      this.method381(var6, var8, var10);
   }

   public void method640(double var1, double var3, double var5) {
      if (MINECRAFTCLIENT.player != null) {
         Vec3d var15 = MINECRAFTCLIENT.player.getVelocity();
         ClientPlayerEntity var21 = MINECRAFTCLIENT.player;
         double var24 = var15.x + var1;
         double var29 = var15.y + var3;
         double var34 = var15.z + var5;
         var21.setVelocity(var24, var29, var34);
      }
   }

   public void method641(double var1, double var3, double var5) {
      if (MINECRAFTCLIENT.player != null) {
         Vec3d var15 = MINECRAFTCLIENT.player.getVelocity();
         ClientPlayerEntity var21 = MINECRAFTCLIENT.player;
         double var24 = var15.x * var1;
         double var29 = var15.y * var3;
         double var34 = var15.z * var5;
         var21.setVelocity(var24, var29, var34);
      }
   }

   public void method642(double var1, double var3) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
         double var16 = MINECRAFTCLIENT.player.getVelocity().y;
         var13.setVelocity(var1, var16, var3);
      }
   }

   public void setValue359(double var1) {
      if (MINECRAFTCLIENT.player != null) {
         Vec3d var8 = MINECRAFTCLIENT.player.getVelocity();
         ClientPlayerEntity var14 = MINECRAFTCLIENT.player;
         double var15 = var8.x;
         double var17 = var8.z;
         var14.setVelocity(var15, var1, var17);
      }
   }

   public void setValue360(double var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
         double var13 = MINECRAFTCLIENT.player.getVelocity().x;
         double var17 = MINECRAFTCLIENT.player.getVelocity().z;
         var10.setVelocity(var13, var1, var17);
      }
   }

   public void method643(double var1, double var3) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
         double var16 = MINECRAFTCLIENT.player.getVelocity().y;
         var13.setVelocity(var1, var16, var3);
      }
   }

   public void setValue361(double var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
         double var13 = MINECRAFTCLIENT.player.getVelocity().y;
         double var17 = MINECRAFTCLIENT.player.getVelocity().z;
         var10.setVelocity(var1, var13, var17);
      }
   }

   public void setValue644(double var1) {
      if (MINECRAFTCLIENT.player != null) {
         ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
         double var13 = MINECRAFTCLIENT.player.getVelocity().x;
         double var17 = MINECRAFTCLIENT.player.getVelocity().y;
         var10.setVelocity(var13, var17, var1);
      }
   }

   public void execute51() {
      if (MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.player.jump();
      }
   }

   public boolean isFlag84() {
      if (MINECRAFTCLIENT.player != null) {
         if (!MINECRAFTCLIENT.player.isOnGround()) {
            return false;
         }

         this.execute51();
         return true;
      } else {
         return false;
      }
   }

   public void setValue85(boolean var1) {
      if (MINECRAFTCLIENT.player != null) {
         MINECRAFTCLIENT.player.setNoGravity(var1);
      }
   }

   public void setValue88(boolean var1) {
      this.flag = var1;
      if (var1) {
         SingleplayerManager var7 = Managers.singleplayerManager;
         ClientPlayerEntity var11 = MINECRAFTCLIENT.player;
         Mode var5 = Mode.PRESS_SHIFT_KEY;
         ClientCommandC2SPacket var9 = new ClientCommandC2SPacket(var11, var5);
         var7.setValue612(var9);
      } else {
         SingleplayerManager var8 = Managers.singleplayerManager;
         ClientPlayerEntity var13 = MINECRAFTCLIENT.player;
         Mode var14 = Mode.RELEASE_SHIFT_KEY;
         ClientCommandC2SPacket var10 = new ClientCommandC2SPacket(var13, var14);
         var8.setValue612(var10);
      }
   }

   public boolean isFlag86() {
      return this.flag;
   }

   @EventListener(priority = 1000)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var4 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var4 == var3) {
         Helper140.LIST.clear();
      }
   }

   @EventListener
   public void onClientPlayerInteractionManagerRedireEvent(ClientPlayerInteractionManagerRedireEvent var1) {
      boolean var4 = this.flag;
      var1.setCanceled(var4);
   }
}
