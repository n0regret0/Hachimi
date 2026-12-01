package net.hachimi.client.api.config.file;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.impl.manager.Manager2;
import net.hachimi.client.init.Managers;

public class ClientConfigFile extends ConfigFile {
   public ClientConfigFile(Path var1, String var2) {
      super(var1, var2);
   }

   @Override
   public void save() {
      try {
         Path var10 = this.getFilepath();
         if (!Files.exists(var10)) {
            Files.createFile(var10);
         }

         JsonObject var11 = new JsonObject();
         var11.addProperty("version", String.format("%s %s", "Hachimi", "1.4.5"));
         JsonArray var12 = new JsonArray();
         for (Module var14 : Managers.manager2.getList530()) {
            var12.add(var14.toJson());
         }

         var11.add("configs", var12);
         this.write(var10, this.serialize(var11));
      } catch (IOException var58) {
         var58.printStackTrace();
      }
   }

   @Override
   public void load() {
      try {
         Path var6 = this.getFilepath();
         if (!Files.exists(var6)) {
            return;
         }

         JsonObject var8 = this.parseObject(this.read(var6));
         if (!var8.has("configs")) {
            return;
         }

         for (JsonElement elem : var8.getAsJsonArray("configs").asList()) {
            JsonObject var12 = elem.getAsJsonObject();
            if (!var12.has("id")) {
               continue;
            }
            Module var13 = Managers.manager2.method527(var12.get("id").getAsString());
            if (var13 != null) {
               var13.fromJson(var12);
            }
         }
      } catch (IOException var57) {
         var57.printStackTrace();
      }
   }
}
