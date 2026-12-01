package net.hachimi.client.api.config.setting;

import net.hachimi.client.impl.manager.Manager;
import net.hachimi.client.impl.module.Kit;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;

public class CustomBooleanConfig4 extends BooleanConfig {
   final Kit kitModule;

   public CustomBooleanConfig4(Kit var1, String var2, String var3, Boolean var4) {
      super(var2, var3, var4);
      this.kitModule = var1;
   }

   @Override
   public void setValue(Boolean var1) {
      super.setValue(var1);
      if (var1) {
         String var4 = this.kitModule.config1.getValue();
         Manager var12 = Managers.manager;
         String var19 = var4;
         if (var12.method553(var19)) {
            Kit.execute59();
            this.kitModule.execute60();
         } else {
            HachimiHelper2.setValue1848("Kit §s" + var4 + "§c not found.");
         }

         Boolean var21 = false;
         super.setValue(var21);
      }
   }
}
