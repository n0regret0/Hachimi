package net.hachimi.client.api.config.file;


import com.google.gson.JsonPrimitive;
import java.nio.file.attribute.FileAttribute;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Iterator;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.api.enums.FRIENDEnum;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;

public class ClientConfigFile3 extends ConfigFile {
   private final FRIENDEnum fRIENDEnum;

   public ClientConfigFile3(Path var1, FRIENDEnum var2) {
      super(var1, var2.name());
      this.fRIENDEnum = var2;
   }

   @Override
    public void save() {
        try {
            final Path filepath = this.getFilepath();
            if (!Files.exists(filepath, new LinkOption[0])) {
                Files.createFile(filepath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            final JsonArray jsonArray = new JsonArray();
            final Iterator iterator = Managers.msgManager.method571(this.fRIENDEnum).iterator();
            while (iterator.hasNext()) {
                jsonArray.add((JsonElement)new JsonPrimitive((String)iterator.next()));
            }
            this.write(filepath, this.serialize((Object)jsonArray));
        }
        catch (final IOException ex) {
            Hachimi.error("Could not save file for {}.json!", new Object[] { this.fRIENDEnum.name().toLowerCase() });
            ex.printStackTrace();
        }
    }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void load() {
      try {
         Path var6 = this.getFilepath();
         Path var12 = var6;
         LinkOption[] var32 = new LinkOption[0];
         if (!Files.exists(var12, var32)) {
            return;
         }

         Path var33 = var6;
         String var34 = this.read(var33);
         JsonArray var8 = this.parseArray(var34);
         if (var8 == null) {
            return;
         }

         Iterator var9 = var8.asList().iterator();

         while (var9.hasNext()) {
            JsonElement var10 = (JsonElement)var9.next();
            MsgManager var27 = Managers.msgManager;
            String var36 = var10.getAsString();
            FRIENDEnum var40 = this.fRIENDEnum;
            var27.method568(var36, var40);
         }
      } catch (IOException var48) {
         Object[] var39 = new Object[1];
         String var44 = this.fRIENDEnum.name().toLowerCase();
         var39[0] = var44;
         Hachimi.error("Could not read file for {}.json!", var39);
         var48.printStackTrace();
      }
   }
}
