package net.hachimi.client.api.enums;

public enum WINDOWSLINUXEnum {
   WINDOWS,
   LINUX,
   MAC_OS,
   LINUX_SOLARIS,
   OTHER;

   public boolean isFlag1836() {
      WINDOWSLINUXEnum var2 = LINUX;
      boolean var4;
      if (this != var2) {
         WINDOWSLINUXEnum var5 = LINUX_SOLARIS;
         if (this == var5) {
            var4 = true;
         } else {
            var4 = false;
         }
      } else {
         var4 = true;
      }

      return var4;
   }

   public boolean isFlag1837() {
      WINDOWSLINUXEnum var2 = MAC_OS;
      boolean var3;
      if (this == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isFlag1838() {
      WINDOWSLINUXEnum var2 = WINDOWS;
      boolean var3;
      if (this == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
