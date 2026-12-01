package net.hachimi.client.api.config.file;


import com.google.gson.JsonObject;
import java.nio.file.attribute.FileAttribute;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.util.HachimiclientHelper2;

public class FontsConfigFile extends ConfigFile {
   public FontsConfigFile(Path var1) {
      super(var1, "fonts");
   }

   @Override
    public void save() {
        try {
            final Path filepath = this.getFilepath();
            if (!Files.exists(filepath, new LinkOption[0])) {
                Files.createFile(filepath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            final JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("fontpath", HachimiclientHelper2.string);
            this.write(this.getFilepath(), this.serialize((Object)jsonObject));
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }

   @Override
   public void load() {
      try {
         Path var5 = this.getFilepath();
         Path var9 = var5;
         LinkOption[] var20 = new LinkOption[0];
         if (Files.exists(var9, var20)) {
            Path var21 = var5;
            String var22 = this.read(var21);
            HachimiclientHelper2.string = this.parseObject(var22).get("fontpath").getAsString();
         }
      } catch (IOException var23) {
         var23.printStackTrace();
      }
   }
}
