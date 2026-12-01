package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.module.InfoHud;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.impl.module.FastLatency;
import net.hachimi.client.init.Managers;

public class Ping extends InfoHud {
   public Ping() {
      super("Ping", "");
   }

   @Override
   public void execute59() {
      int var13;
      if (FastLatency.getFastLatencyModule1265() != null) {
         if (FastLatency.getFastLatencyModule1265().isFlag84()) {
            var13 = (int)FastLatency.getFastLatencyModule1265().method808();
         } else {
            SingleplayerManager var16 = Managers.singleplayerManager;
            var13 = var16.method76();
         }
      } else {
         SingleplayerManager var22 = Managers.singleplayerManager;
         var13 = var22.method76();
      }

      int var7 = var13;
      Object[] var20 = new Object[1];
      Integer var21 = var7;
      var20[0] = var21;
      String var18 = String.format("Ping §f%dms", var20);
      this.string14 = var18;
      super.execute59();
   }
}
