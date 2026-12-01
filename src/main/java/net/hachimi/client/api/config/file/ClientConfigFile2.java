package net.hachimi.client.api.config.file;


import java.nio.file.attribute.FileAttribute;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.api.module.Module;

public class ClientConfigFile2 extends ConfigFile {
   private final Module module;

   public ClientConfigFile2(Path var1, Module var2) {
      super(var1, var2.getId());
      this.module = var2;
   }

   @Override
    public void save() {
        try {
            final Path filepath = this.getFilepath();
            if (!Files.exists(filepath, new LinkOption[0])) {
                Files.createFile(filepath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            this.write(filepath, this.serialize((Object)this.module.toJson()));
        }
        catch (final IOException ex) {
            Hachimi.error("Could not save file for {}!", new Object[] { this.module.getName() });
            ex.printStackTrace();
        }
    }

   @Override
   public void load() {
      try {
         Path var6 = this.getFilepath();
         Path var9 = var6;
         LinkOption[] var20 = new LinkOption[0];
         if (Files.exists(var9, var20)) {
            Path var21 = var6;
            String var7 = this.read(var21);
            Module var14 = this.module;
            String var3 = var7;
            JsonObject var23 = this.parseObject(var3);
            Config var15 = var14.fromJson(var23);
         }
      } catch (IOException var31) {
         Object[] var26 = new Object[1];
         String var29 = this.module.getName();
         var26[0] = var29;
         Hachimi.error("Could not read file for {}!", var26);
         var31.printStackTrace();
      }
   }
}
