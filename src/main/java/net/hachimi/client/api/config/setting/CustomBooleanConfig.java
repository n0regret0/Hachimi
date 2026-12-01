package net.hachimi.client.api.config.setting;

import java.util.function.Supplier;
import net.hachimi.client.impl.module.HUD;

public class CustomBooleanConfig extends BooleanConfig {
   final HUD hUDModule;

   public CustomBooleanConfig(HUD var1, String var2, String var3, Boolean var4, Supplier var5) {
      super(var2, var3, var4, var5);
      this.hUDModule = var1;
   }

   @Override
   public void setValue(Boolean var1) {
      Boolean var8 = false;
      super.setValue(var8);
      if (var1) {
         this.hUDModule.execute59();
      }
   }
}
