package net.hachimi.client.api.config.file;


import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.UsernameInterface;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.api.model.Data3;
import net.hachimi.client.impl.manager.NormalAccountFileManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.TokenHelper;

public class AccountsConfigFile extends ConfigFile {
   public AccountsConfigFile(Path var1, String var2) {
      super(var1, var2);
   }

   public AccountsConfigFile(Path var1) {
      this(var1, "accounts");
   }

   @Override
    public void save() {
        try {
            final Path filepath = this.getFilepath();
            if (!Files.exists(filepath, new LinkOption[0])) {
                Files.createFile(filepath, (FileAttribute<?>[])new FileAttribute[0]);
            }
            this.write(filepath, this.getString3());
        }
        catch (final IOException ex) {
            Hachimi.error("Could not save file for accounts.json!");
            ex.printStackTrace();
        }
    }

   @Override
   public void load() {
      try {
         Path var4 = this.getFilepath();
         Path var6 = var4;
         LinkOption[] var13 = new LinkOption[0];
         if (Files.exists(var6, var13)) {
            Path var3 = var4;
            String var15 = this.read(var3);
            this.setValue4(var15);
         }
      } catch (IOException var19) {
         Hachimi.error("Could not read file for accounts.json!");
         var19.printStackTrace();
      }
   }

   protected String getString3() {
      JsonArray var1 = new JsonArray();
      JsonArray var2 = var1;

      for (UsernameInterface var4 : Managers.normalAccountFileManager.getList522()) {
         try {
            JsonArray var14 = var2;
            JsonObject var21 = var4.getJsonObject35();
            var14.add(var21);
         } catch (RuntimeException var23) {
            Hachimi.error(var23.getMessage());
         }
      }

      JsonArray var22 = var2;
      return this.serialize(var22);
   }

   protected void setValue4(String var1) {
      JsonArray var9 = this.parseArray(var1);
      if (var9 != null) {
         for (JsonElement var11 : var9.asList()) {
            if (var11 instanceof JsonObject var12) {
               UsernameInterface var13;
               label46: {
                  label53: {
                     var13 = null;
                     if (var12.has("email")) {
                        if (var12.has("password")) {
                           String var80 = var12.get("email").getAsString();
                           String var102 = var12.get("password").getAsString();
                           TokenHelper var33 = new TokenHelper(var80, var102);
                           var13 = var33;
                           if (var12.has("username")) {
                              TokenHelper var37 = (TokenHelper)var13;
                              String var62 = var12.get("username").getAsString();
                              var37.setValue39(var62);
                           }
                           break label46;
                        }

                        JsonObject var42 = var12;
                        String var68 = "token";
                        boolean var43 = var42.has(var68);
                        if (!var43) {
                           break label53;
                        }
                     } else {
                        JsonObject var119 = var12;
                        String var121 = "token";
                        boolean var120 = var119.has(var121);
                        if (!var120) {
                           break label53;
                        }
                     }

                     if (!var12.has("username")) {
                        Hachimi.error("Browser account does not have a username set?");
                        continue;
                     }

                     String var90 = var12.get("token").getAsString();
                     TokenHelper var48 = new TokenHelper(var90);
                     var13 = var48;
                     TokenHelper var50 = (TokenHelper)var13;
                     String var74 = var12.get("username").getAsString();
                     var50.setValue39(var74);
                     break label46;
                  }

                  if (var12.has("username")) {
                     String var96 = var12.get("username").getAsString();
                     Data3 var53 = new Data3(var96);
                     var13 = var53;
                  }
               }

               if (var13 != null) {
                  NormalAccountFileManager var41 = Managers.normalAccountFileManager;
                  UsernameInterface var66 = var13;
                  var41.setValue536(var66);
               } else {
                  Object[] var65 = new Object[1];
                  String var118 = var12.toString();
                  var65[0] = var118;
                  Hachimi.error("Could not parse account JSON.\nRaw: {}", var65);
               }
            }
         }
      }
   }
}
