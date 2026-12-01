package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.Iterator;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper4;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.command.CommandSource;

public class SkinGrabCommand extends Command {
   public SkinGrabCommand() {
      super("SkinGrab", "Downloads player skins", literal("skingrab"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper4 var10 = ListSuggestionsHelper4.method49();
      ArgumentBuilder var9 = argument("player", var10).executes(var0 -> {
         String var5 = ListSuggestionsHelper4.method50(var0, "player");
         String var6x = null;
         Iterator var7 = MINECRAFTCLIENT.player.networkHandler.getPlayerList().iterator();

         while (true) {
            if (var7.hasNext()) {
               PlayerListEntry var8 = (PlayerListEntry)var7.next();
               String var9x = var8.getProfile().getName();
               String var26 = var5;
               String var55 = var9x;
               if (!var26.equals(var55)) {
                  continue;
               }

               var6x = var8.getSkinTextures().textureUrl();
               String var31 = var6x;
               if (var31 == null) {
                  break;
               }
            } else {
               String var69 = var6x;
               if (var69 == null) {
                  break;
               }
            }

            try {
               HttpURLConnection var66 = (HttpURLConnection)URI.create(var6x).toURL().openConnection();
               InputStream var67 = var66.getInputStream();
               String var61 = Hachimi.CONFIG.getPath66().toString();
               String var63 = var5;
               String var62 = var61 + "/" + var63 + ".png";
               FileOutputStream var43 = new FileOutputStream(var62);
               FileOutputStream var10x = var43;
               if (var66.getResponseCode() != 200) {
                  return 0;
               }

               FileOutputStream var46 = var10x;
               byte[] var58 = var67.readAllBytes();
               var46.write(var58);
               HachimiHelper2.setValue55(var5 + " skin downloaded to client folder");
            } catch (IOException var68) {
               HachimiHelper2.setValue1848("Failed to download skin texture for " + var5);
            }

            return 1;
         }

         HachimiHelper2.setValue1848("Failed to find skin texture for " + var5);
         return 0;
      });
      ArgumentBuilder var6 = var1.then(var9);
   }
}
