package net.hachimi.client.impl.module.hud;

import java.text.DecimalFormat;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.module.InfoHud;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.World;

public class Coords extends InfoHud {
   Config<Boolean> x;
   private static final String a = "XYZ §f%s, %s, %s ";

   public Coords() {
      super("Coords", "");
      Boolean var20 = true;
      BooleanConfig var14 = new BooleanConfig("NetherCoords", "Displays nether coordinates", var20);
      Config var12 = this.register(var14);
      this.x = var12;
   }

   @Override
   public void execute59() {
      double var10 = MINECRAFTCLIENT.player.getX();
      double var12 = MINECRAFTCLIENT.player.getY();
      double var14 = MINECRAFTCLIENT.player.getZ();
      RegistryKey var33 = MINECRAFTCLIENT.world.getRegistryKey();
      RegistryKey var2 = World.NETHER;
      boolean var51;
      if (var33 == var2) {
         var51 = true;
      } else {
         var51 = false;
      }

      boolean var16 = var51;
      String var52;
      if (this.x.getValue()) {
         var52 = "§7[§f%s, %s§7]";
      } else {
         var52 = "";
      }

      String var17 = a + var52;
      String var43;
      if (var16) {
         DecimalFormat var50 = DECIMALFORMAT;
         double var70 = var10 * 8.0;
         var43 = var50.format(var70);
      } else {
         DecimalFormat var42 = DECIMALFORMAT;
         double var56 = var10 / 8.0;
         var43 = var42.format(var56);
      }

      String var18 = var43;
      String var46;
      if (var16) {
         DecimalFormat var45 = DECIMALFORMAT;
         double var60 = var14 * 8.0;
         var46 = var45.format(var60);
      } else {
         DecimalFormat var49 = DECIMALFORMAT;
         double var66 = var14 / 8.0;
         var46 = var49.format(var66);
      }

      String var19 = var46;
      String var62 = var17;
      Object[] var73 = new Object[5];
      DecimalFormat var7 = DECIMALFORMAT;
      double var8 = var10;
      String var84 = var7.format(var8);
      var73[0] = var84;
      DecimalFormat var85 = DECIMALFORMAT;
      double var91 = var12;
      String var86 = var85.format(var91);
      var73[1] = var86;
      DecimalFormat var87 = DECIMALFORMAT;
      double var93 = var14;
      String var88 = var87.format(var93);
      var73[2] = var88;
      String var89 = var18;
      var73[3] = var89;
      String var90 = var19;
      var73[4] = var90;
      String var63 = String.format(var62, var73);
      this.string14 = var63;
      super.execute59();
   }
}
