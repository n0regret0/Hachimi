package net.hachimi.client.api.config.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.impl.manager.ErrorInHashManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ToJsonHelper;

public class MacroConfig extends Config<ToJsonHelper> {
   public MacroConfig(String var1, String var2, ToJsonHelper var3) {
      super(var1, var2, var3);
   }

   public MacroConfig(String var1, String var2, ToJsonHelper var3, Supplier<Boolean> var4) {
      super(var1, var2, var3, var4);
   }

   public void setValue(int var1) {
      this.value.setValue83(var1);
      if (Managers.isFlag1796()) {
         ErrorInHashManager var8 = Managers.errorInHashManager;
         ToJsonHelper var11 = this.getValue();
         var8.method559(var11, var1);
      }
   }

   public ToJsonHelper fromJson(JsonObject var1) {
      return null;
   }

   @Override
   public JsonObject toJson() {
      return super.toJson();
   }

   public String getMacroId() {
      return this.value.getString81();
   }

   public Runnable getRunnable() {
      return this.value.getRunnable82();
   }

   public int getKeycode() {
      return this.value.method76();
   }

   public String getKeyName() {
      return this.value.getString89();
   }
}
