package net.hachimi.client.api.module;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.RegisterHelper;

public class Module extends RegisterHelper implements Interface30 {
   public static final String STRING = "%s-module";
   private final String string;
   private final COMBATMISCEnum cOMBATMISCEnum;

   public Module(String var1, String var2, COMBATMISCEnum var3) {
      super(var1);
      this.string = var2;
      this.cOMBATMISCEnum = var3;
   }

   protected void setValue55(String var1) {
      Object[] var9 = new Object[2];
      String var11 = this.name;
      var9[0] = var11;
      var9[1] = var1;
      HachimiHelper2.method94("§s[%s]§f %s", var9);
   }

   protected void method93(String var1, Object... var2) {
      String var6 = String.format(var1, var2);
      this.setValue55(var6);
   }

   protected void setValue57(String var1) {
      Object[] var9 = new Object[2];
      String var11 = this.name;
      var9[0] = var11;
      var9[1] = var1;
      HachimiHelper2.method94("§s[%s]§c %s", var9);
   }

   protected void method94(String var1, Object... var2) {
      String var6 = String.format(var1, var2);
      this.setValue57(var6);
   }

   @Override
   public String getId() {
      Object[] var9 = new Object[1];
      String var11 = this.name.toLowerCase();
      var9[0] = var11;
      return String.format("%s-module", var9);
   }

   public String getString81() {
      return this.string;
   }

   public COMBATMISCEnum getCOMBATMISCEnum95() {
      return this.cOMBATMISCEnum;
   }

   public String getModuleData() {
      return "ARRAYLIST_INFO";
   }

   public boolean isFlag84() {
      return false;
   }
}
