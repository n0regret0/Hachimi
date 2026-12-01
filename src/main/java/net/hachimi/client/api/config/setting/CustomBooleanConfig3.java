package net.hachimi.client.api.config.setting;

import net.hachimi.client.impl.module.Kit;

public class CustomBooleanConfig3 extends BooleanConfig {
   final Kit kitModule;

   public CustomBooleanConfig3(Kit var1, String var2, String var3, Boolean var4) {
      super(var2, var3, var4);
      this.kitModule = var1;
   }

   @Override
   public void setValue(Boolean var1) {
      super.setValue(var1);
      if (var1) {
         Kit var7 = this.kitModule;
         String var13 = this.kitModule.config1.getValue();
         var7.setValue1315(var13);
         Boolean var15 = false;
         super.setValue(var15);
      }
   }
}
