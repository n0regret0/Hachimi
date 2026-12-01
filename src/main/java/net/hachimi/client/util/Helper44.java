package net.hachimi.client.util;

public class Helper44 {
   private long longVal;

   public Helper44() {
      long var2 = System.currentTimeMillis();
      this.longVal = var2;
   }

   public void execute719() {
      long var2 = System.currentTimeMillis();
      this.longVal = var2;
   }

   public long method720() {
      long var1 = System.currentTimeMillis();
      long var6 = this.longVal;
      return var1 - var6;
   }

   public long method721() {
      return this.method720();
   }

   public boolean method722(long var1) {
      boolean var9;
      if (this.method720() > var1) {
         var9 = true;
      } else {
         var9 = false;
      }

      return var9;
   }

   public boolean method723(double var1) {
      boolean var11;
      if (this.method720() > var1) {
         var11 = true;
      } else {
         var11 = false;
      }

      return var11;
   }
}
