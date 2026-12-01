package net.hachimi.client.util;

import net.hachimi.client.api.Interface31;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;

public class Helper100 implements Interface31 {
   private long longVal = 0L;

   public Helper100() {
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener(priority = 2147483647)
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var6 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var6 == var3) {
         long var10 = this.longVal + 1L;
         this.longVal = var10;
      }
   }

   @Override
   public boolean method1912(Number var1) {
      long var4 = this.longVal;
      long var8 = var1.longValue();
      boolean var7;
      if (var4 >= var8) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   @Override
   public void execute1919() {
      Integer var3 = 0;
      this.setValue1915(var3);
   }

   @Override
   public long method1914() {
      return this.longVal;
   }

   @Override
   public void setValue1915(Number var1) {
      long var4 = var1.longValue();
      this.longVal = var4;
   }
}
