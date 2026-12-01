package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.manager.Manager11;
import net.hachimi.client.impl.module.HoleSnap;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.util.math.Vec3d;

public class Helper59 implements Interface30 {
   private final HoleSnap holeSnapModule;
   public int intVal;
   private boolean flag;
   private boolean flag1;
   private int intVal2;

   public Helper59(HoleSnap var1) {
      this.holeSnapModule = var1;
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var8 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var8 == var3) {
         if (MINECRAFTCLIENT.player != null) {
            Helper59 var11 = this;
            int var40;
            if (MINECRAFTCLIENT.player.isOnGround()) {
               var40 = this.intVal2 + 1;
            } else {
               var40 = 0;
            }

            var11.intVal2 = var40;
            if (this.flag1) {
               this.flag = true;
               this.flag1 = false;
            }

            boolean var6 = this.isFlag84();
            if (!var6) {
               this.flag = false;
            }

            if (var6 && this.flag) {
               int var43 = this.intVal - 1;
               int var37 = Math.max(0, var43);
               this.intVal = var37;
            } else {
               int var38 = this.holeSnapModule.method77();
               int var46 = this.intVal + 1;
               int var39 = Math.min(var38, var46);
               this.intVal = var39;
            }
         }
      }
   }

   public void execute51() {
      if (this.intVal > 0 && this.isFlag84() && MINECRAFTCLIENT.player.isOnGround()) {
         if (this.intVal2 > 1) {
            float var4 = this.holeSnapModule.method76();
            this.flag1 = true;
            Manager11 var18 = Managers.manager11;
            HoleSnap var21 = this.holeSnapModule;
            float var3 = var4;
            var18.method744(var21, var3);
         }
      }
   }

   private boolean isFlag84() {
      boolean var14;
      if (MINECRAFTCLIENT.player != null) {
         Vec3d var10 = MINECRAFTCLIENT.player.getPos();
         double var16 = MINECRAFTCLIENT.player.prevX;
         double var19 = MINECRAFTCLIENT.player.prevY;
         double var22 = MINECRAFTCLIENT.player.prevZ;
         if (var10.squaredDistanceTo(var16, var19, var22) > 0.0) {
            var14 = true;
         } else {
            var14 = false;
         }
      } else {
         var14 = false;
      }

      return var14;
   }
}
