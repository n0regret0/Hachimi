package net.hachimi.client.impl.manager;

import com.mojang.authlib.GameProfile;
import java.io.InputStream;
import java.net.URL;
import net.hachimi.client.api.Interface25;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.event.PlayerListEntryInitEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.annotation.EventListener;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

public class OfCapesManager implements Interface30 {
   public OfCapesManager() {
      EventBus.INSTANCE.subscribe(this);
   }

   @EventListener
   public void onPlayerListEntryInitEvent(PlayerListEntryInitEvent var1) {
      GameProfile var5 = var1.getGameProfile408();
      Interface25 var6 = var1.getInterface25414();
      this.method573(var5, var6);
   }

   public void method573(GameProfile var1, Interface25 var2) {
      Util.getMainWorkerExecutor().execute(() -> {
         String var8 = var1.getId().toString();
         Object[] var36 = new Object[1];
         String var44 = var1.getName();
         var36[0] = var44;
         String var9 = String.format("http://s.optifine.net/capes/%s.png", var36);

         try {
            String var41 = var9;
            URL var21 = new URL(var41);
            InputStream var11 = var21.openStream();
            NativeImage var37 = NativeImage.read(var11);
            NativeImage var13 = this.method574(var37);
            NativeImage var42 = var13;
            NativeImageBackedTexture var28 = new NativeImageBackedTexture(var42);
            NativeImageBackedTexture var14 = var28;
            TextureManager var30 = MINECRAFTCLIENT.getTextureManager();
            String var39 = "of-capes-" + var8;
            NativeImageBackedTexture var43 = var14;
            Identifier var40 = var30.registerDynamicTexture(var39, var43);
            var2.setValue575(var40);
            var11.close();
         } catch (Exception var46) {
         }
      });
   }

   private NativeImage method574(NativeImage var1) {
      int var8 = 64;
      int var9 = 32;
      int var10 = var1.getWidth();
      int var11 = var1.getHeight();
      int var12 = var1.getHeight();

      while (true) {
         int var22 = var8;
         int var3 = var10;
         if (var22 >= var3) {
            int var23 = var9;
            int var36 = var12;
            if (var23 >= var36) {
               int var4 = var8;
               int var5 = var9;
               NativeImage var24 = new NativeImage(var4, var5, true);
               NativeImage var46 = var24;
               int var13 = 0;

               while (true) {
                  int var26 = var13;
                  int var37 = var10;
                  if (var26 >= var37) {
                     var1.close();
                     return var46;
                  }

                  int var14 = 0;

                  while (true) {
                     int var30 = var14;
                     int var38 = var11;
                     if (var30 >= var38) {
                        var13++;
                        break;
                     }

                     NativeImage var31 = var46;
                     int var39 = var13;
                     int var42 = var14;
                     int var45 = var13;
                     int var7 = var14;
                     int var44 = var1.getColor(var45, var7);
                     var31.setColor(var39, var42, var44);
                     var14++;
                  }
               }
            }

            int var47 = var8;
            byte var51 = 2;
            int var48 = var47 * var51;
            var8 = var48;
            int var49 = var9;
            byte var52 = 2;
            int var50 = var49 * var52;
            var9 = var50;
         } else {
            int var32 = var8;
            byte var40 = 2;
            int var33 = var32 * var40;
            var8 = var33;
            int var34 = var9;
            byte var41 = 2;
            int var35 = var34 * var41;
            var9 = var35;
         }
      }
   }
}
