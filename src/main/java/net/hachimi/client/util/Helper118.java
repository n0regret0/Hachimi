package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.client.render.WorldRenderer;

public class Helper118 implements Interface30 {
   public static void setValue85(boolean var0) {
      if (var0) {
         int var9 = (int)MINECRAFTCLIENT.player.getX();
         int var10 = (int)MINECRAFTCLIENT.player.getY();
         int var11 = (int)MINECRAFTCLIENT.player.getZ();
         int var12 = MINECRAFTCLIENT.options.getViewDistance().getValue() * 16;
         WorldRenderer var36 = MINECRAFTCLIENT.worldRenderer;
         int var39 = var9;
         int var3 = var12;
         int var40 = var39 - var3;
         int var41 = var10;
         int var4 = var12;
         int var42 = var41 - var4;
         int var43 = var11;
         int var5 = var12;
         int var44 = var43 - var5;
         int var45 = var9;
         int var6 = var12;
         int var46 = var45 + var6;
         int var47 = var10;
         int var7 = var12;
         int var48 = var47 + var7;
         int var49 = var11;
         int var8 = var12;
         int var50 = var49 + var8;
         var36.scheduleBlockRenders(var40, var42, var44, var46, var48, var50);
      } else {
         MINECRAFTCLIENT.worldRenderer.reload();
      }
   }
}
