package net.hachimi.client.api.config.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.hachimi.client.api.config.Config;

public class EnumConfig<T extends Enum<?>> extends Config<T> {
   private final T[] values;
   private int index;

   public EnumConfig(String var1, String var2, T var3, T[] var4) {
      super(var1, var2, (T)var3);
      this.values = (T[])var4;
   }

   public EnumConfig(String var1, String var2, T var3, T[] var4, Supplier<Boolean> var5) {
      super(var1, var2, (T)var3, var5);
      this.values = (T[])var4;
   }

   public void setValue(T var1) {
      super.setValue((T)var1);
      int var4 = 0;

      while (true) {
         int var6 = var4;
         int var13 = this.values.length;
         if (var6 >= var13) {
            return;
         }

         Enum[] var8 = this.values;
         int var14 = var4;
         if (var8[var14] == var1) {
            int var16 = var4;
            this.index = var16;
            return;
         }

         var4++;
      }
   }

   public String getValueName() {
      return this.getValue().name();
   }

   public T[] getValues() {
      return this.values;
   }

   public T getNextValue() {
      int var9 = this.index + 1;
      int var18 = this.values.length - 1;
      int var12;
      if (var9 > var18) {
         var12 = 0;
      } else {
         var12 = this.index + 1;
      }

      this.index = var12;
      Enum[] var6 = this.values;
      int var14 = this.index;
      return (T)var6[var14];
   }

   public T getPreviousValue() {
      int var12;
      if (this.index - 1 < 0) {
         var12 = this.values.length - 1;
      } else {
         var12 = this.index - 1;
      }

      this.index = var12;
      Enum[] var5 = this.values;
      int var14 = this.index;
      return (T)var5[var14];
   }

   @Override
   public JsonObject toJson() {
      JsonObject var5 = super.toJson();
      JsonObject var7 = var5;
      String var11 = this.getValueName();
      var7.addProperty("value", var11);
      return var5;
   }

   public T fromJson(JsonObject var1) {
      if (var1.has("value")) {
         JsonElement var6 = var1.get("value");

         try {
            Class var14 = this.getValue().getClass();
            String var27 = var6.getAsString();
            return (T)Enum.valueOf(var14, var27);
         } catch (IllegalArgumentException var28) {
            return this.getValue();
         }
      } else {
         return this.getValue();
      }
   }
}
