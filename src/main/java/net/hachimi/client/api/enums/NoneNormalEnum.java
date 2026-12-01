package net.hachimi.client.api.enums;

public enum NoneNormalEnum {
   None,
   Normal,
   SetAir;

   public boolean isFlag1585() {
      NoneNormalEnum var2 = Normal;
      boolean var3;
      if (this == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean isFlag1586() {
      NoneNormalEnum var2 = SetAir;
      boolean var3;
      if (this == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
