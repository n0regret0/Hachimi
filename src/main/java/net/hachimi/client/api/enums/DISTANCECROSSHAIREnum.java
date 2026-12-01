package net.hachimi.client.api.enums;

import java.util.Comparator;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.util.Helper109;
import net.hachimi.client.util.Helper142;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public enum DISTANCECROSSHAIREnum {
   DISTANCE,
   CROSSHAIR;

   public Comparator<Helper142> getComparator1401() {
      DISTANCECROSSHAIREnum var2 = DISTANCE;
      return this == var2 ? Comparator.comparingDouble(var0 -> {
         Vec3d var5 = var0.getBlockPos2168().toCenterPos();
         Vec3d var6 = Interface30.MINECRAFTCLIENT.player.getPos();
         double var17 = var5.x;
         double var34 = var6.x;
         double var7 = var17 - var34;
         double var22 = var5.z;
         double var37 = var6.z;
         double var9 = var22 - var37;
         double var26 = var7;
         double var39 = var7;
         double var28 = var26 * var39;
         double var41 = var9;
         double var3 = var9;
         double var43 = var41 * var3;
         return Math.sqrt(var28 + var43);
      }) : Comparator.comparingDouble(var0 -> {
         float var3 = Interface30.MINECRAFTCLIENT.gameRenderer.getCamera().getYaw();
         Vec3d var4 = var0.getBlockPos2168().toCenterPos();
         Vec3d var14 = Interface30.MINECRAFTCLIENT.player.getEyePos();
         Vec3d var2x = var4;
         float var17 = Helper109.method1953(var14, var2x)[0];
         float var24 = var3;
         return Math.abs(MathHelper.wrapDegrees(var17 - var24));
      });
   }
}
