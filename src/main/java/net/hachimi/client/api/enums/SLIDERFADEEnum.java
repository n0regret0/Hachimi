package net.hachimi.client.api.enums;

public enum SLIDERFADEEnum {
   SLIDER,
   FADE,
   OFF;

   public boolean isFlag1104() {
      SLIDERFADEEnum var2 = OFF;
      boolean var3;
      if (this != var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isFlag1105() {
      SLIDERFADEEnum var2 = SLIDER;
      boolean var3;
      if (this == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isFlag1106() {
      SLIDERFADEEnum var2 = FADE;
      boolean var3;
      if (this == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
