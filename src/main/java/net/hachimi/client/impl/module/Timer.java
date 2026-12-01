package net.hachimi.client.impl.module;

import java.text.DecimalFormat;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.impl.event.MinecraftClient2TickPreEvent;
import net.hachimi.client.impl.event.RenderTickCounterDynamicBeginRenderTEvent;
import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.EventListener;
import net.hachimi.eventbus.event.StageEvent;

public class Timer extends Toggle {
   private static Timer timerModule;
   Config<Float> config1;
   Config<Boolean> config2;
   private float floatVal;
   private float floatVal3;

   public Timer() {
      super("Timer", "Changes the client tick speed", COMBATMISCEnum.MISC);
      Float var38 = 0.1F;
      Float var44 = 2.0F;
      Float var46 = 50.0F;
      NumberConfig var23 = new NumberConfig<>("Ticks", "The game tick speed", var38, var44, var46);
      Config var16 = this.register(var23);
      this.config1 = var16;
      Boolean var42 = false;
      BooleanConfig var24 = new BooleanConfig("TPSSync", "Syncs game tick speed to server tick speed", var42);
      Config var18 = this.register(var24);
      this.config2 = var18;
      this.floatVal = -1.0F;
      this.floatVal3 = 1.0F;
   }

   public static Timer getTimerModule1346() {
      if (timerModule == null) {
         Timer var1 = new Timer();
         timerModule = var1;
      }

      return timerModule;
   }

   @Override
   public String getModuleData() {
      DecimalFormat var1 = new DecimalFormat("0.0#");
      DecimalFormat var6 = var1;
      double var10 = this.floatVal3;
      return var6.format(var10);
   }

   @Override
   public void execute51() {
      Speed.getSpeedModule1430().execute60();
      if (!Speed.getSpeedModule1430().isFlag768()) {
         super.execute51();
      }
   }

   @Override
   public void onDisable() {
      Managers.manager4.setValue358(1.0F);
   }

   @EventListener
   public void onMinecraftClient2TickPreEvent(MinecraftClient2TickPreEvent var1) {
      StageEvent.EventStage var5 = var1.getStage();
      StageEvent.EventStage var3 = StageEvent.EventStage.PRE;
      if (var5 == var3) {
         if (Speed.getSpeedModule1430().isFlag768()) {
            return;
         }

         if (this.config2.getValue()) {
            float var18 = Math.max(Managers.manager4.method366() / 20.0F, 0.1F);
            this.floatVal3 = var18;
            return;
         }

         float var23 = this.config1.getValue();
         this.floatVal3 = var23;
      }
   }

   @EventListener
   public void onRenderTickCounterDynamicBeginRenderTEvent(RenderTickCounterDynamicBeginRenderTEvent var1) {
      if (this.floatVal3 != 1.0F) {
         var1.cancel();
         float var9 = this.floatVal3;
         var1.setValue358(var9);
      }
   }

   public float method137() {
      return this.floatVal3;
   }

   public void setValue358(float var1) {
      float var5 = this.floatVal3;
      this.floatVal = var5;
      this.floatVal3 = var1;
   }

   public void execute59() {
      if (this.floatVal > 0.0F) {
         float var8 = this.floatVal;
         this.floatVal3 = var8;
         this.floatVal = -1.0F;
      }
   }
}
