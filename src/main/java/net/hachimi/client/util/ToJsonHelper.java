package net.hachimi.client.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.hachimi.client.api.Identifiable;
import net.hachimi.client.api.ToJsonInterface;

public class ToJsonHelper implements Identifiable, ToJsonInterface<ToJsonHelper> {
   private final String string;
   private final Runnable runnable;
   private int intVal;
   public boolean flag;
   public boolean flag1;

   public ToJsonHelper(String var1, int var2, Runnable var3) {
      this.string = var1;
      this.intVal = var2;
      this.runnable = var3;
   }

   public ToJsonHelper(String var1, int var2, Runnable var3, boolean var4) {
      this(var1, var2, var3);
      this.flag1 = var4;
   }

   public void execute51() {
      this.runnable.run();
   }

   public String getString81() {
      return this.string;
   }

   public Runnable getRunnable82() {
      return this.runnable;
   }

   public int method76() {
      return this.intVal;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }

   public boolean isFlag84() {
      return this.flag1;
   }

   public void setValue85(boolean var1) {
      this.flag1 = var1;
   }

   public boolean isFlag86() {
      return this.flag;
   }

   public boolean isFlag87() {
      return this.flag;
   }

   public void setValue88(boolean var1) {
      this.flag = var1;
   }

   @Override
   public String getId() {
      Object[] var9 = new Object[1];
      String var11 = this.string.toLowerCase();
      var9[0] = var11;
      return String.format("%s-macro", var9);
   }

   public String getString89() {
      if (this.intVal != -1) {
         String var4 = SPACEHelper.method1842(this.intVal);
         String var14;
         if (var4 != null) {
            var14 = var4.toUpperCase();
         } else {
            var14 = "NONE";
         }

         return var14;
      } else {
         return "NONE";
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var4 = var1;
      JsonObject var5 = var4;
      String var16 = this.getId();
      var5.addProperty("id", var16);
      JsonObject var6 = var4;
      Integer var20 = this.method76();
      var6.addProperty("value", var20);
      JsonObject var7 = var4;
      Boolean var24 = this.flag1;
      var7.addProperty("runOnRelease", var24);
      return var4;
   }

   @Override
   public ToJsonHelper fromJson(JsonObject var1) {
      boolean var8 = false;
      if (var1.has("runOnRelease")) {
         var8 = var1.getAsJsonPrimitive("runOnRelease").getAsBoolean();
      }

      if (var1.has("value")) {
         JsonElement var9 = var1.get("value");
         String var32 = this.getId();
         int var37 = var9.getAsInt();
         Runnable var38 = this.getRunnable82();
         boolean var7 = var8;
         return new ToJsonHelper(var32, var37, var38, var7);
      } else {
         return null;
      }
   }
}
