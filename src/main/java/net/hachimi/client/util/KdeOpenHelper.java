package net.hachimi.client.util;

import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import net.hachimi.client.api.enums.WINDOWSLINUXEnum;

public class KdeOpenHelper {
   public static boolean method1826(URI var0) {
      return method1829(var0.toString()) ? true : method1830(var0);
   }

   public static boolean method1827(File var0) {
      return method1829(var0.getPath()) ? true : method1831(var0);
   }

   public static boolean method1828(File var0) {
      return method1829(var0.getPath()) ? true : method1832(var0);
   }

   private static boolean method1829(String var0) {
      WINDOWSLINUXEnum var5;
      label58: {
         var5 = getWINDOWSLINUXEnum1835();
         if (var5.isFlag1836()) {
            if (method1833("kde-open", "%s", var0)) {
               return true;
            }

            if (method1833("gnome-open", "%s", var0)) {
               return true;
            }

            if (method1833("xdg-open", "%s", var0)) {
               return true;
            }

            WINDOWSLINUXEnum var17 = var5;
            boolean var18 = var17.isFlag1837();
            if (!var18) {
               break label58;
            }
         } else {
            WINDOWSLINUXEnum var29 = var5;
            boolean var30 = var29.isFlag1837();
            if (!var30) {
               break label58;
            }
         }

         if (method1833("open", "%s", var0)) {
            return true;
         }

         WINDOWSLINUXEnum var22 = var5;
         boolean var23 = var22.isFlag1838();
         if (!var23) {
            return false;
         }

         return method1833("explorer", "%s", var0);
      }

      WINDOWSLINUXEnum var31 = var5;
      boolean var32 = var31.isFlag1838();
      return !var32 ? false : method1833("explorer", "%s", var0);
   }

   private static boolean method1830(URI var0) {
      try {
         if (!Desktop.isDesktopSupported()) {
            return false;
         }

         Desktop var7 = Desktop.getDesktop();
         Action var2 = Action.BROWSE;
         if (!var7.isSupported(var2)) {
            return false;
         }

         Desktop.getDesktop().browse(var0);
         return true;
      } catch (Throwable var12) {
         return false;
      }
   }

   private static boolean method1831(File var0) {
      try {
         if (!Desktop.isDesktopSupported()) {
            return false;
         }

         Desktop var7 = Desktop.getDesktop();
         Action var2 = Action.OPEN;
         if (!var7.isSupported(var2)) {
            return false;
         }

         Desktop.getDesktop().open(var0);
         return true;
      } catch (Throwable var12) {
         return false;
      }
   }

   private static boolean method1832(File var0) {
      try {
         if (!Desktop.isDesktopSupported()) {
            return false;
         }

         Desktop var8 = Desktop.getDesktop();
         Action var2 = Action.EDIT;
         if (!var8.isSupported(var2)) {
            return false;
         }

         Desktop.getDesktop().edit(var0);
         return true;
      } catch (Throwable var13) {
         var13.printStackTrace();
         return false;
      }
   }

   private static boolean method1833(String var0, String var1, String var2) {
      String[] var6 = method1834(var0, var1, var2);

      try {
         Runtime var10 = Runtime.getRuntime();
         String[] var23 = var6;
         Process var7 = var10.exec(var23);
         if (var7 == null) {
            return false;
         }

         try {
            return var7.exitValue() == 0 ? false : false;
         } catch (IllegalThreadStateException var26) {
            return true;
         }
      } catch (IOException var27) {
         return false;
      }
   }

   private static String[] method1834(String var0, String var1, String var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var7 = var3;
      boolean var13 = var7.add(var0);
      if (var1 == null) {
         ArrayList var44 = var7;
         ArrayList var46 = var7;
         int var47 = var46.size();
         String[] var48 = new String[var47];
         Object[] var45 = var44.toArray(var48);
         return (String[])var45;
      }

      String[] var8 = var1.split(" ");
      int var9 = var8.length;
      int var10 = 0;

      while (true) {
         int var20 = var10;
         int var33 = var9;
         if (var20 >= var33) {
            ArrayList var27 = var7;
            ArrayList var39 = var7;
            int var40 = var39.size();
            String[] var41 = new String[var40];
            Object[] var28 = var27.toArray(var41);
            return (String[])var28;
         }

         String[] var21 = var8;
         int var34 = var10;
         String var23 = var21[var34];
         Object[] var36 = new Object[]{var2};
         String var43 = String.format(var23, var36);
         ArrayList var25 = var7;
         String var38 = var43.trim();
         boolean var26 = var25.add(var38);
         var10++;
      }
   }

   public static WINDOWSLINUXEnum getWINDOWSLINUXEnum1835() {
      String var4 = System.getProperty("os.name").toLowerCase();
      if (var4.contains("win")) {
         return WINDOWSLINUXEnum.WINDOWS;
      } else if (var4.contains("mac")) {
         return WINDOWSLINUXEnum.MAC_OS;
      } else if (var4.contains("solaris")) {
         return WINDOWSLINUXEnum.LINUX_SOLARIS;
      } else if (var4.contains("sunos")) {
         return WINDOWSLINUXEnum.LINUX_SOLARIS;
      } else if (var4.contains("linux")) {
         return WINDOWSLINUXEnum.LINUX;
      } else {
         return var4.contains("unix") ? WINDOWSLINUXEnum.LINUX : WINDOWSLINUXEnum.OTHER;
      }
   }
}
