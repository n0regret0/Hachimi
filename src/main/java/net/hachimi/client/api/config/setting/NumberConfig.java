package net.hachimi.client.api.config.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.Supplier;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.enums.NONEDEFAULTEnum;

public class NumberConfig<T extends Number> extends Config<T> {
   private final T min;
   private final T max;
   private final NONEDEFAULTEnum format;
   private final int roundingScale;

   public NumberConfig(String var1, String var2, T var3, T var4, T var5, NONEDEFAULTEnum var6) {
      super(var1, var2, (T)var4);
      this.min = (T)var3;
      this.max = (T)var5;
      this.format = var6;
      String var13 = String.valueOf(this.getValue());
      String var24 = var13;
      int var29 = var13.indexOf(".") + 1;
      int var26 = var24.substring(var29).length();
      this.roundingScale = var26;
   }

   public NumberConfig(String var1, String var2, T var3, T var4, T var5, NONEDEFAULTEnum var6, int var7) {
      super(var1, var2, (T)var4);
      this.min = (T)var3;
      this.max = (T)var5;
      this.format = var6;
      this.roundingScale = var7;
   }

   public NumberConfig(String var1, String var2, T var3, T var4, T var5, NONEDEFAULTEnum var6, Supplier<Boolean> var7) {
      super(var1, var2, (T)var4, var7);
      this.min = (T)var3;
      this.max = (T)var5;
      this.format = var6;
      String var14 = String.valueOf(this.getValue());
      String var25 = var14;
      int var30 = var14.indexOf(".") + 1;
      int var27 = var25.substring(var30).length();
      this.roundingScale = var27;
   }

   public NumberConfig(String var1, String var2, T var3, T var4, T var5) {
      this(var1, var2, (T)var3, (T)var4, (T)var5, NONEDEFAULTEnum.DEFAULT);
   }

   public NumberConfig(String var1, String var2, T var3, T var4, T var5, Supplier<Boolean> var6) {
      this(var1, var2, (T)var3, (T)var4, (T)var5, NONEDEFAULTEnum.DEFAULT, var6);
   }

   public T getMin() {
      return this.min;
   }

   public T getMax() {
      return this.max;
   }

   public boolean isMin() {
      double var4 = this.min.doubleValue();
      double var10 = this.getValue().doubleValue();
      boolean var7;
      if (var4 == var10) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   public boolean isMax() {
      double var4 = this.max.doubleValue();
      double var10 = this.getValue().doubleValue();
      boolean var7;
      if (var4 == var10) {
         var7 = true;
      } else {
         var7 = false;
      }

      return var7;
   }

   public int getRoundingScale() {
      return this.roundingScale;
   }

   public NONEDEFAULTEnum getFormat() {
      return this.format;
   }

   public double getValueSq() {
      Number var3 = this.getValue();
      double var7 = var3.doubleValue();
      double var11 = var3.doubleValue();
      return var7 * var11;
   }

   public void setValue(T var1) {
      if (var1 != null) {
         double var6 = var1.doubleValue();
         double var21 = this.min.doubleValue();
         if (var6 < var21) {
            Number var16 = this.min;
            super.setValue((T)var16);
         } else {
            double var11 = var1.doubleValue();
            double var25 = this.max.doubleValue();
            if (var11 > var25) {
               Number var19 = this.max;
               super.setValue((T)var19);
            } else {
               super.setValue((T)var1);
            }
         }
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var5 = super.toJson();
      if (this.getValue() instanceof Integer) {
         JsonObject var23 = var5;
         Number var45 = this.getValue();
         var23.addProperty("value", var45);
      } else if (this.getValue() instanceof Float) {
         JsonObject var22 = var5;
         Number var41 = this.getValue();
         var22.addProperty("value", var41);
      } else if (this.getValue() instanceof Double) {
         JsonObject var16 = var5;
         Number var33 = this.getValue();
         var16.addProperty("value", var33);
      } else if (this.getValue() instanceof Long) {
         JsonObject var21 = var5;
         Number var37 = this.getValue();
         var21.addProperty("value", var37);
      }

      return var5;
   }

   public T fromJson(JsonObject var1) {
      if (var1.has("value")) {
         JsonElement var6 = var1.get("value");
         if (this.getValue() instanceof Integer) {
            return (T)Integer.valueOf(var6.getAsInt());
         }

         if (this.getValue() instanceof Float) {
            return (T)Float.valueOf(var6.getAsFloat());
         }

         if (this.getValue() instanceof Double) {
            return (T)Double.valueOf(var6.getAsDouble());
         }

         if (this.getValue() instanceof Long) {
            return (T)Long.valueOf(var6.getAsLong());
         }

         NumberConfig var36 = this;
         Object var37 = var36.getValue();
         return (T)var37;
      } else {
         NumberConfig var33 = this;
         Object var34 = var33.getValue();
         return (T)var34;
      }
   }
}
