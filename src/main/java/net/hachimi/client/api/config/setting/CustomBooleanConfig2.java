package net.hachimi.client.api.config.setting;

import net.hachimi.client.impl.module.Scripts;

public class CustomBooleanConfig2 extends BooleanConfig {
   public CustomBooleanConfig2(Scripts var1, String var2, String var3, Boolean var4) {
      super(var2, var3, var4);
   }

   @Override
   public void setValue(Boolean var1) {
      Boolean var6 = false;
      super.setValue(var6);
      if (var1) {
         Scripts.execute51();
      }
   }
}
