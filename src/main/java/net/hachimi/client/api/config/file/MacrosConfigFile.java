package net.hachimi.client.api.config.file;


import com.google.gson.JsonElement;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.ToJsonHelper;

public class MacrosConfigFile extends ConfigFile {
   public MacrosConfigFile(Path var1) {
      super(var1, "macros");
   }

   public MacrosConfigFile(Path var1, String var2) {
      super(var1, var2);
   }

   @Override
   public void save() {
      try {
         Path var5 = this.getFilepath();
         Path var10 = var5;
         LinkOption[] var29 = new LinkOption[0];
         if (!Files.exists(var10, var29)) {
            Path var12 = var5;
            FileAttribute[] var31 = new FileAttribute[0];
            Path var13 = Files.createFile(var12, var31);
         }

         JsonArray var14 = new JsonArray();
         JsonArray var6 = var14;
         Iterator var7 = Managers.errorInHashManager.getCollection564().iterator();

         while (var7.hasNext()) {
            ToJsonHelper var8 = (ToJsonHelper)var7.next();
            JsonArray var23 = var6;
            JsonObject var33 = var8.toJson();
            var23.add(var33);
         }

         Path var35 = var5;
         JsonArray var4 = var6;
         String var37 = this.serialize(var4);
         this.write(var35, var37);
      } catch (IOException var39) {
         Hachimi.error("Could not save macro file!");
         var39.printStackTrace();
      }
   }

   @Override
   public void load() {
      try {
         Path filepath = this.getFilepath();
         if (!Files.exists(filepath)) {
            return;
         }
         Iterator<JsonElement> iterator = this.parseArray(this.read(filepath)).getAsJsonArray().iterator();
         while (iterator.hasNext()) {
            JsonObject obj = iterator.next().getAsJsonObject();
            if (!obj.has("id")) {
               continue;
            }
            String id = obj.get("id").getAsString();
            ToJsonHelper macro = Managers.errorInHashManager.method563(t -> t.getId().equals(id));
            if (macro != null) {
               macro.fromJson(obj);
               Module mod = Managers.manager2.method527(id.substring(0, id.length() - 6));
               if (mod instanceof Toggle tm && obj.has("value")) {
                  tm.setValue83(obj.get("value").getAsInt());
               }
            }
         }
      } catch (IOException ex) {
         Hachimi.error("Could not read macro file!");
         ex.printStackTrace();
      }
   }
}
