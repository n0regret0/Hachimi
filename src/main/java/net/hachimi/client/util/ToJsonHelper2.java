package net.hachimi.client.util;

import com.google.gson.JsonObject;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.Interface31;
import net.minecraft.util.math.Vec3d;

public class ToJsonHelper2 extends RegisterHelper implements Interface30 {
   private final String string;
   private final int intVal;
   double doubleVal;
   double doubleVal1;
   double doubleVal2;
   private final Interface31 interface31;

   public ToJsonHelper2(String var1, String var2, int var3, double var4, double var6, double var8) {
      super(var1);
      this.string = var2;
      this.intVal = var3;
      this.doubleVal = var4;
      this.doubleVal1 = var6;
      this.doubleVal2 = var8;
      Helper98 var26 = new Helper98();
      this.interface31 = var26;
   }

   private boolean method348(long var1) {
      Interface31 var6 = this.interface31;
      Long var8 = var1;
      return var6.method1912(var8);
   }

   public String getString81() {
      return this.string;
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var4 = var1;
      JsonObject var5 = var4;
      String var25 = this.getName();
      var5.addProperty("tag", var25);
      JsonObject var6 = var4;
      String var28 = this.getString81();
      var6.addProperty("ip", var28);
      JsonObject var7 = var4;
      Integer var32 = this.method76();
      var7.addProperty("dimension", var32);
      JsonObject var8 = var4;
      Double var37 = this.method138();
      var8.addProperty("x", var37);
      JsonObject var9 = var4;
      Double var42 = this.method139();
      var9.addProperty("y", var42);
      JsonObject var10 = var4;
      Double var47 = this.method140();
      var10.addProperty("z", var47);
      return var4;
   }

   public double method138() {
      return this.doubleVal;
   }

   public double method139() {
      return this.doubleVal1;
   }

   public double method140() {
      return this.doubleVal2;
   }

   public Vec3d getVec3d349() {
      double var5 = this.method138();
      double var7 = this.method139();
      double var9 = this.method140();
      return new Vec3d(var5, var7, var9);
   }

   public int method76() {
      return this.intVal;
   }
}
