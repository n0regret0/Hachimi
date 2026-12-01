package net.hachimi.client.api.enums;

public enum DisablerNewDisablerEnum {
   Disabler,
   NewDisabler,
   Strict,
   Time,
   None;

   public boolean isFlag1587() {
      DisablerNewDisablerEnum var2 = Strict;
      if (this != var2) {
         DisablerNewDisablerEnum var6 = Time;
         if (this != var6) {
            DisablerNewDisablerEnum var7 = NewDisabler;
            boolean var5;
            if (this == var7) {
               var5 = true;
            } else {
               var5 = false;
            }

            return var5;
         }
      }

      return true;
   }

   public boolean isFlag1588() {
      DisablerNewDisablerEnum var2 = Strict;
      boolean var4;
      if (this != var2) {
         DisablerNewDisablerEnum var5 = Time;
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
}
