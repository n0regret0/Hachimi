package net.hachimi.client.impl.module.hud;

import java.text.DecimalFormat;
import net.hachimi.client.api.module.InfoHud;
import net.hachimi.client.init.Managers;

public class TPS extends InfoHud {
   private final DecimalFormat x;

   public TPS() {
      super("TPS", "");
      DecimalFormat var9 = new DecimalFormat("0.0#");
      this.x = var9;
   }

   @Override
   public void execute59() {
      float var7 = Managers.manager4.method366();
      float var8 = Managers.manager4.method363();
      DecimalFormat var15 = this.x;
      double var23 = var7;
      String var16 = var15.format(var23);
      String var34;
      if (Managers.manager4.isFlag84()) {
         var34 = "";
      } else {
         var34 = "*";
      }

      String var9 = var16 + var34;
      DecimalFormat var19 = this.x;
      double var29 = var8;
      String var10 = var19.format(var29);
      Object[] var37 = new Object[2];
      String var6 = var9;
      var37[0] = var6;
      String var40 = var10;
      var37[1] = var40;
      String var33 = String.format("TPS §f%s §7[§f%s§7]", var37);
      this.string14 = var33;
      super.execute59();
   }
}
