package net.hachimi.client.api.enums;

public enum COMBATMISCEnum {
   COMBAT("b"),
   MISC("["),
   RENDER("a"),
   MOVEMENT("8"),
   PLAYER("5"),
   EXPLOITS("6"),
   CLIENT("7"),
   DEV(""),
   HUD("d");

   public static final COMBATMISCEnum EXPLOIT = EXPLOITS;
   public static final COMBATMISCEnum MISCELLANEOUS = MISC;
   private final String string;

   COMBATMISCEnum(String var3) {
      this.string = var3;
   }

   public String getString96() {
      return this.string;
   }
}
