package net.hachimi.client.impl.manager;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;

public class Manager5 implements Interface30 {
   private float floatVal = 0.0F;
   private float floatVal1 = 0.0F / 0.0F;

   public Manager5() {
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (MINECRAFTCLIENT.player == null) {
         this.execute51();
      } else {
         float var5 = (float)MINECRAFTCLIENT.player.getY();
         if (Float.isNaN(this.floatVal1)) {
            float var3 = var5;
            this.floatVal1 = var3;
         } else {
            float var18 = this.floatVal1;
            float var26 = var5;
            float var6 = var18 - var26;
            if (var6 > 0.0F) {
               float var28 = this.floatVal;
               float var4 = var6;
               float var29 = var28 + var4;
               this.floatVal = var29;
            } else {
               float var33 = MINECRAFTCLIENT.player.fallDistance;
               this.floatVal = var33;
            }

            float var30 = var5;
            this.floatVal1 = var30;
         }
      }
   }

   public float method137() {
      return this.floatVal;
   }

   public void execute51() {
      this.floatVal = 0.0F;
      this.floatVal1 = 0.0F / 0.0F;
   }
}
