package net.hachimi.client.api.config.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.hachimi.client.api.config.Config;

public class StringConfig extends Config<String> {
   public StringConfig(String var1, String var2, String var3) {
      super(var1, var2, var3);
   }

   public StringConfig(String var1, String var2, String var3, Supplier<Boolean> var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public JsonObject toJson() {
      JsonObject var5 = super.toJson();
      JsonObject var7 = var5;
      String var12 = this.getValue();
      var7.addProperty("value", var12);
      return var5;
   }

   public String fromJson(JsonObject var1) {
      return var1.has("value") ? var1.get("value").getAsString() : null;
   }
}
