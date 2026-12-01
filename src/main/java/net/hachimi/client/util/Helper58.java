package net.hachimi.client.util;

import net.hachimi.client.impl.event.ClientPlayerEntityTickPreEvent;
import net.hachimi.client.impl.module.ElytraFly;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;

public class Helper58 {
   public static final Helper58 HELPER58;
   public static int intVal;

   @EventListener
   public void onClientPlayerEntityTickPreEvent(ClientPlayerEntityTickPreEvent var1) {
      if (intVal <= 0) {
         EventBus.INSTANCE.unsubscribe(this);
      } else {
         ElytraFly var4 = ElytraFly.getElytraFlyModule1374();
         if (var4 != null) {
            var4.execute62();
         }

         intVal--;
      }
   }

   static {
      Helper58 var0 = new Helper58();
      HELPER58 = var0;
   }
}
