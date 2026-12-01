package net.hachimi.client.api.enums;

public enum BothSidesEnum {
   Both,
   Sides,
   Lines,
   None;

   public boolean isFlag1641() {
      BothSidesEnum var2 = Both;
      boolean var4;
      if (this != var2) {
         BothSidesEnum var5 = Sides;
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

   public boolean isFlag1642() {
      BothSidesEnum var2 = Both;
      boolean var4;
      if (this != var2) {
         BothSidesEnum var5 = Lines;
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
