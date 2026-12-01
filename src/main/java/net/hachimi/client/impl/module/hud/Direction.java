package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.module.InfoHud;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.TWOBTWOTHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Direction.AxisDirection;

public class Direction extends InfoHud {
   Config<Boolean> x;

   public Direction() {
      super("Direction", "");
      Boolean var20 = false;
      BooleanConfig var14 = new BooleanConfig("Rotation", "Displays player yaw and pitch", var20);
      Config var12 = this.register(var14);
      this.x = var12;
   }

   @Override
   public void execute59() {
      net.minecraft.util.math.Direction var7 = MINECRAFTCLIENT.player.getHorizontalFacing();
      String var8 = TWOBTWOTHelper.method2063(var7);
      String var9 = TWOBTWOTHelper.method2064(var7.getAxis());
      Object[] var37 = new Object[1];
      Integer var53 = (int)MathHelper.wrapDegrees(Managers.manager8.method366());
      var37[0] = var53;
      String var10 = String.format(", %s", var37);
      AxisDirection var24 = var7.getDirection();
      AxisDirection var38 = AxisDirection.POSITIVE;
      String var34;
      if (var24 == var38) {
         var34 = "+";
      } else {
         var34 = "-";
      }

      String var11 = var34;
      String var35;
      if (this.x.getValue()) {
         var35 = var10;
      } else {
         var35 = "";
      }

      String var12 = var35;
      Object[] var47 = new Object[4];
      String var6 = var8;
      var47[0] = var6;
      String var58 = var9;
      var47[1] = var58;
      String var59 = var11;
      var47[2] = var59;
      String var60 = var12;
      var47[3] = var60;
      String var42 = String.format("%s §7[§f%s%s%s§7]", var47);
      this.string14 = var42;
      super.execute59();
   }
}
