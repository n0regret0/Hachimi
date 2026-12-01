package net.hachimi.client.api.config.file;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import net.hachimi.client.Hachimi;
import java.nio.file.Path;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.util.MouseClickedHelper3;

public class ClickguiConfigFile extends ConfigFile {
   public ClickguiConfigFile(Path var1) {
      super(var1, "clickgui");
   }

   @Override
    public void save() {
        try {
            final Path filepath = this.getFilepath();
            if (!Files.exists(filepath, new LinkOption[0])) {
                Files.createFile(filepath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            final JsonArray jsonArray = new JsonArray();
            final Iterator iterator = UI.clickGuiScreen.getCategoryFrames().iterator();
            while (iterator.hasNext()) {
                jsonArray.add((JsonElement)((MouseClickedHelper3)iterator.next()).toJson());
            }
            this.write(filepath, this.serialize((Object)jsonArray));
        }
        catch (final IOException ex) {
            Hachimi.error("Could not save clickgui file!");
            ex.printStackTrace();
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
            if (!obj.has("category")) {
               continue;
            }
            String cat = obj.get("category").getAsString();
            try {
               COMBATMISCEnum catEnum;
               if ("MISCELLANEOUS".equalsIgnoreCase(cat)) {
                  catEnum = COMBATMISCEnum.MISC;
               } else if ("EXPLOIT".equalsIgnoreCase(cat)) {
                  catEnum = COMBATMISCEnum.EXPLOITS;
               } else {
                  catEnum = COMBATMISCEnum.valueOf(cat);
               }
               MouseClickedHelper3 frame = this.getFrame(catEnum);
               if (frame != null) {
                  frame.fromJson(obj);
               }
            } catch (IllegalArgumentException ignored) {
            }
         }
      } catch (IOException ex) {
         Hachimi.error("Could not read clickgui file!");
         ex.printStackTrace();
      }
   }

   public MouseClickedHelper3 getFrame(COMBATMISCEnum var1) {
      for (MouseClickedHelper3 var5 : UI.clickGuiScreen.getCategoryFrames()) {
         if (var5.getCategory().equals(var1)) {
            return var5;
         }
      }

      return null;
   }
}
