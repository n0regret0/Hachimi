package net.hachimi.client.api.config.file;


import java.nio.file.attribute.FileAttribute;
import net.hachimi.client.util.ToJsonHelper2;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.impl.manager.LastDeathManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.Helper25;

public class WaypointsConfigFile extends ConfigFile {
   public WaypointsConfigFile(Path var1) {
      super(var1, "waypoints");
   }

   @Override
    public void save() {
        try {
            final Path filepath = this.getFilepath();
            if (!Files.exists(filepath, new LinkOption[0])) {
                Files.createFile(filepath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            final JsonArray jsonArray = new JsonArray();
            for (final ToJsonHelper2 toJsonHelper2 : Managers.lastDeathManager.getList732()) {
                if (toJsonHelper2 instanceof Helper25) {
                    jsonArray.add((JsonElement)toJsonHelper2.toJson());
                }
            }
            this.write(filepath, this.serialize((Object)jsonArray));
        }
        catch (final IOException ex) {
            Hachimi.error("Could not save file for waypoints.json!");
            ex.printStackTrace();
        }
    }

   @Override
   public void load() {
      try {
         Path var10 = this.getFilepath();
         Path var23 = var10;
         LinkOption[] var63 = new LinkOption[0];
         if (!Files.exists(var23, var63)) {
            return;
         }

         Path var64 = var10;
         String var65 = this.read(var64);
         JsonArray var12 = this.parseArray(var65);
         if (var12 == null) {
            return;
         }

         Iterator var13 = var12.asList().iterator();

         while (var13.hasNext()) {
            JsonObject var15 = ((JsonElement)var13.next()).getAsJsonObject();
            if (!var15.has("tag") || !var15.has("dimension") || !var15.has("ip")) {
               continue;
            }

            JsonElement var16 = var15.get("tag");
            JsonElement var17 = var15.get("ip");
            JsonElement var18 = var15.get("dimension");
            JsonElement var19 = var15.get("x");
            JsonElement var20 = var15.get("y");
            JsonElement var21 = var15.get("z");
            LastDeathManager var58 = Managers.lastDeathManager;
            String var104 = var16.getAsString();
            String var105 = var17.getAsString();
            int var106 = var18.getAsInt();
            double var107 = var19.getAsDouble();
            double var109 = var20.getAsDouble();
            double var111 = var21.getAsDouble();
            Helper25 var84 = new Helper25(var104, var105, var106, var107, var109, var111);
            var58.setValue724(var84);
         }
      } catch (IOException var117) {
         Hachimi.error("Could not read file for waypoints.json!");
         var117.printStackTrace();
      }
   }
}
