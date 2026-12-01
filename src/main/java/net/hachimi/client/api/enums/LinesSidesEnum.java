package net.hachimi.client.api.enums;

public enum LinesSidesEnum {
   Lines,
   Sides,
   Both,
   None;

   public boolean isFlag2023() {
      LinesSidesEnum var2 = Lines;
      boolean var4;
      if (this != var2) {
         LinesSidesEnum var5 = Both;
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

   public boolean isFlag2024() {
      LinesSidesEnum var2 = Sides;
      boolean var4;
      if (this != var2) {
         LinesSidesEnum var5 = Both;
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
