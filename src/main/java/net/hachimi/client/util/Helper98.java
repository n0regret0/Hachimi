package net.hachimi.client.util;

import java.util.concurrent.TimeUnit;
import net.hachimi.client.api.Interface31;

public class Helper98 implements Interface31 {
   private long longVal;
   private long longVal1;

   public Helper98() {
      long var2 = System.nanoTime();
      this.longVal = var2;
   }

   @Override
   public boolean method1912(Number var1) {
      if (var1.longValue() <= 0L) {
         return true;
      }

      long var9 = this.method1914();
      long var15 = var1.longValue();
      boolean var12;
      if (var9 > var15) {
         var12 = true;
      } else {
         var12 = false;
      }

      return var12;
   }

   public boolean method1913(Number var1, TimeUnit var2) {
      long var10 = var1.longValue();
      Long var9 = var2.toMillis(var10);
      return this.method1912(var9);
   }

   @Override
   public long method1914() {
      long var2 = System.nanoTime();
      long var9 = this.longVal;
      long var7 = var2 - var9;
      return this.method1920(var7);
   }

   @Override
   public void setValue1915(Number var1) {
      long var11;
      if (var1.longValue() == -255L) {
         var11 = 0L;
      } else {
         long var9 = System.nanoTime();
         long var14 = var1.longValue();
         var11 = var9 - var14;
      }

      this.longVal = var11;
   }

   public void setValue1916(Number var1) {
      long var4 = this.longVal;
      long var8 = var1.longValue();
      long var6 = var4 + var8;
      this.longVal = var6;
   }

   public long method1917(TimeUnit var1) {
      long var7 = this.method1914();
      TimeUnit var4 = TimeUnit.MILLISECONDS;
      return var1.convert(var7, var4);
   }

   public long method1918() {
      return this.longVal1;
   }

   @Override
   public void execute1919() {
      long var6 = System.nanoTime();
      long var3 = var6;
      long var14 = this.longVal;
      long var10 = var3 - var14;
      this.longVal1 = var10;
      long var12 = var6;
      this.longVal = var12;
   }

   private long method1920(long var1) {
      return var1 / 1000000L;
   }
}
