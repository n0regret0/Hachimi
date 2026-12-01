package net.hachimi.client.util;


import java.util.Iterator;
import java.lang.management.ManagementFactory;

public class Helper83 {
   private static volatile boolean flag;
   private static int intVal;
   private static final int INTVAL = 100;

   private Helper83() {
   }

   public static void execute1820() {
      if (isFlag1823()) {
         flag = true;
      } else if (isFlag1824()) {
         flag = true;
      } else {
         if (isFlag1825()) {
            flag = true;
         }
      }
   }

   public static void execute1821() {
      if (!flag) {
         int var3 = intVal + 1;
         intVal = var3;
         if (var3 >= 100) {
            intVal = 0;
            if (isFlag1823() || isFlag1825()) {
               boolean var9 = true;
               flag = var9;
            } else if (isFlag1824()) {
               boolean var8 = true;
               flag = var8;
            }
         }
      }
   }

   public static boolean isFlag1822() {
      return flag;
   }

    private static boolean isFlag1823() {
        block4: {
            try {
                String string;
                Iterator<String> iterator = ManagementFactory.getRuntimeMXBean().getInputArguments().iterator();
                do {
                    if (!iterator.hasNext()) return false;
                    string = iterator.next().toLowerCase();
                    if (string.startsWith("-agentlib:jdwp") || string.startsWith("-javaagent:") || string.startsWith("-agentpath:") || string.startsWith("-xdebug")) break block4;
                } while (!string.startsWith("-xrunjdwp"));
                return true;
            }
            catch (Exception exception) {
                return true;
            }
        }
        return true;
    }

   private static boolean isFlag1824() {
      try {
         Class var5 = Class.forName("sun.instrument.InstrumentationImpl");
         return true;
      } catch (ClassNotFoundException var7) {
         return false;
      }
   }

   private static boolean isFlag1825() {
      long var5 = System.nanoTime();
      int var7 = 0;

      for (int var8 = 0; var8 < 1000; var8++) {
         int var21 = var7;
         int var24 = var8;
         var7 = var21 ^ var24;
      }

      long var12 = System.nanoTime();
      long var3 = var5;
      boolean var20;
      if (var12 - var3 > 500000000L) {
         if (var7 != -2147483648) {
            var20 = true;
         } else {
            var20 = false;
         }
      } else {
         var20 = false;
      }

      return var20;
   }
}
