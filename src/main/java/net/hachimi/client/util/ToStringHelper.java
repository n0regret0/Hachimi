package net.hachimi.client.util;

import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.hachimi.client.api.Interface11;
import net.hachimi.client.api.Interface12;
import net.hachimi.client.api.Interface13;
import net.hachimi.client.api.Interface14;
import net.hachimi.client.api.Interface15;
import net.hachimi.client.api.Interface16;
import net.hachimi.client.api.Interface17;
import net.hachimi.client.api.Interface18;
import net.hachimi.client.api.Interface19;
import net.hachimi.client.api.Interface20;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

public abstract class ToStringHelper<S extends AutoCloseable> implements Interface19 {
   private final Identifier identifier;
   private final Map<String, ButGotHelper> map;
   private final List<Helper22> list;
   private boolean flag;
   protected S autoCloseable;
   static final boolean FLAG;

   public ToStringHelper(Identifier var1) {
      HashMap var3 = new HashMap();
      this.map = var3;
      ArrayList var7 = new ArrayList();
      this.list = var7;
      this.identifier = var1;
   }

   public void setValue296(ResourceFactory var1) {
      try {
         this.setValue297(var1);
      } catch (IOException var10) {
         this.flag = true;
         this.setValue294(var10);
      }
   }

   protected abstract void setValue294(IOException var1);

   protected void setValue297(ResourceFactory var1) throws IOException {
      this.execute248();
      MinecraftClient var7 = MinecraftClient.getInstance();
      MinecraftClient var5 = var7;
      Identifier var18 = this.identifier;
      AutoCloseable var11 = this.method295(var1, var5, var18);
      this.autoCloseable = (S)var11;
      int var14 = var7.getWindow().getFramebufferWidth();
      int var17 = var7.getWindow().getFramebufferHeight();
      this.method292(var14, var17);
   }

   protected abstract S method295(ResourceFactory var1, MinecraftClient var2, Identifier var3) throws IOException;

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void execute248() {
      if (!this.isFlag299()) {
         ToStringHelper var24 = this;
         boolean var25 = false;
         var24.flag = var25;
      } else {
         try {
            if (!FLAG && this.autoCloseable == null) {
               AssertionError var9 = new AssertionError();
               throw var9;
            }
         } catch (Exception var22) {
            String var20 = "Failed to release shader " + this.identifier;
            RuntimeException var11 = new RuntimeException(var20, var22);
            throw var11;
         }

         try {
            this.autoCloseable.close();
            Object var16 = null;
            this.autoCloseable = (S)var16;
         } catch (Exception var21) {
            String var26 = "Failed to release shader " + this.identifier;
            RuntimeException var23 = new RuntimeException(var26, var21);
            throw var23;
         }

         ToStringHelper var15 = this;
         boolean var17 = false;
         var15.flag = var17;
      }
   }

   protected Collection<Helper22> getCollection298() {
      return this.list;
   }

   protected abstract boolean method293(Helper22 var1, AutoCloseable var2);

   public boolean isFlag299() {
      boolean var3;
      if (this.autoCloseable != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isFlag300() {
      return this.flag;
   }

   public Identifier getIdentifier301() {
      return this.identifier;
   }

   protected <U extends Helper22> U method302(Map<String, U> var1, Function<String, U> var2, String var3, String var4) {
      Helper22 var11 = (Helper22)var1.get(var3);
      if (var11 != null) {
         return (U)var11;
      }

      U var12 = var2.apply(var3);
      if (this.autoCloseable != null) {
         Helper22 var34 = var12;
         AutoCloseable var39 = this.autoCloseable;
         if (!this.method293(var34, var39)) {
            Logger var26 = LogUtils.getLogger();
            Object[] var42 = new Object[]{var4, var3, null};
            Identifier var48 = this.identifier;
            var42[2] = var48;
            var26.warn("No {} found with name {} in shader {}", var42);
         }
      }

      U var43 = var12;
      Object var28 = var1.put(var3, var43);
      List var30 = this.list;
      Helper22 var38 = var12;
      boolean var31 = var30.add(var38);
      return var12;
   }

   @Override
   public Interface12 method303(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 1), var1, "uniform");
   }

   @Override
   public Interface14 method304(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 2), var1, "uniform");
   }

   @Override
   public Interface16 method305(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 3), var1, "uniform");
   }

   @Override
   public Interface18 method306(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 4), var1, "uniform");
   }

   @Override
   public Interface11 method307(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 1), var1, "uniform");
   }

   @Override
   public Interface13 method308(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 2), var1, "uniform");
   }

   @Override
   public Interface15 method309(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 3), var1, "uniform");
   }

   @Override
   public Interface17 method310(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 4), var1, "uniform");
   }

   @Override
   public Interface20 method311(String var1) {
      Map var11 = this.map;
      return this.method302(var11, var0 -> new ButGotHelper(var0, 16), var1, "uniform");
   }

   public abstract void method292(int var1, int var2);

   @Override
   public String toString() {
      Object[] var9 = new Object[2];
      String var12 = this.getClass().getSimpleName();
      var9[0] = var12;
      Identifier var14 = this.identifier;
      var9[1] = var14;
      return "%s[%s]".formatted(var9);
   }

   static {
      boolean var9;
      if (!ToStringHelper.class.desiredAssertionStatus()) {
         var9 = true;
      } else {
         var9 = false;
      }

      FLAG = var9;
   }
}
