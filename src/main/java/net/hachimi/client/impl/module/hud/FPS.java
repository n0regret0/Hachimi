package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.module.InfoHud;
import net.hachimi.client.util.ErrorInHashHelper2;

public class FPS extends InfoHud {
   Config<Boolean> x;
   private final ErrorInHashHelper2 w;
   private static long v;
   private static long u;
   private static long t;
   private static long s;
   private static final String a = "§7[";

   public FPS() {
      super("FPS", "");
      Boolean var22 = true;
      BooleanConfig var16 = new BooleanConfig("ShowLow", "0.1% low fps", var22);
      Config var13 = this.register(var16);
      this.x = var13;
      ErrorInHashHelper2 var14 = new ErrorInHashHelper2();
      this.w = var14;
   }

   @Override
   public void execute59() {
      this.w.execute1903();
      Object[] var56 = new Object[1];
      Integer var74 = this.w.method1904();
      var56[0] = var74;
      String var51 = String.format("FPS §f%d", var56);
      this.string14 = var51;
      if (this.x.getValue()) {
         long var7 = System.nanoTime();
         long var22 = var7;
         long var57 = u;
         long var9 = var22 - var57;
         u = var7;
         long var28 = var9;
         long var59 = t;
         if (var28 > var59) {
            t = var9;
         }

         long var33 = var7;
         long var61 = v;
         if (var33 - var61 > 1000000000L) {
            v = var7;
            s = t;
            t = 0L;
         }

         double var67 = s;
         double var11 = 1.0E9 / var67;
         String var53 = this.string14;
         int var71 = (int)var11;
         String var54 = var53 + a + var71 + "]";
         this.string14 = var54;
      }

      super.execute59();
   }
}
