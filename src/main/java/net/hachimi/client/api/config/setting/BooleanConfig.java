package net.hachimi.client.api.config.setting;

import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.render.Animation;

public class BooleanConfig extends Config<Boolean> {
   public BooleanConfig(String var1, String var2, Boolean var3) {
      super(var1, var2, var3);
   }

   public BooleanConfig(String var1, String var2, Boolean var3, Supplier<Boolean> var4) {
      super(var1, var2, var3, var4);
      Animation var11 = this.configAnimation;
      boolean var13 = var3;
      var11.setValue2027(var13);
   }

   public void setValue(Boolean var1) {
      super.setValue(var1);
      boolean var5 = var1;
      boolean var10 = this.configAnimation.isFlag2028();
      if (var5 != var10) {
         Animation var7 = this.configAnimation;
         boolean var12 = var1;
         var7.setValue2027(var12);
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var5 = super.toJson();
      JsonObject var7 = var5;
      Boolean var12 = this.getValue();
      var7.addProperty("value", var12);
      return var5;
   }

   public Boolean fromJson(JsonObject var1) {
      return var1.has("value") ? var1.get("value").getAsBoolean() : null;
   }
}
