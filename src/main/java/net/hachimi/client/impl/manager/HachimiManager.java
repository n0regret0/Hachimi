package net.hachimi.client.impl.manager;


import com.google.gson.JsonElement;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.attribute.FileAttribute;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Random;
import net.hachimi.client.api.Interface30;

public class HachimiManager implements Interface30 {
   private static HachimiManager hachimiManager;
   private static final Gson GSON;
   private static final String STRING = "";
   private static final Random RANDOM1;
   private JsonObject jsonObject;
   private Path path;

   public HachimiManager() {
      JsonObject var2 = new JsonObject();
      this.jsonObject = var2;
      hachimiManager = this;
      Path var13 = MINECRAFTCLIENT.runDirectory.toPath().resolve("hachimi").resolve("discord_uid.json");
      this.path = var13;
      this.execute51();
   }

   public static HachimiManager getHachimiManager547() {
      return hachimiManager;
   }

   public int method71(String var1) {
      String var5 = var1.toLowerCase();
      JsonObject var9 = this.jsonObject;
      String var3 = var5;
      if (var9.has(var3)) {
         JsonObject var18 = this.jsonObject;
         String var24 = var5;
         return var18.get(var24).getAsInt();
      } else {
         int var22 = RANDOM1.nextInt(8);
         int var6 = 3 + var22;
         JsonObject var14 = this.jsonObject;
         String var23 = var5;
         Integer var26 = var6;
         var14.addProperty(var23, var26);
         this.execute52();
         return var6;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void execute51() {
      try {
         Path var8 = this.path;
         LinkOption[] var26 = new LinkOption[0];
         if (!Files.exists(var8, var26)) {
            return;
         }
      } catch (Exception var40) {
         JsonObject var33 = new JsonObject();
         this.jsonObject = var33;
         return;
      }

      InputStream var4;
      StringBuilder var5;
      try {
         Path var11 = this.path;
         OpenOption[] var28 = new OpenOption[0];
         var4 = Files.newInputStream(var11, var28);
         StringBuilder var13 = new StringBuilder();
         var5 = var13;
      } catch (Exception var38) {
         JsonObject var41 = new JsonObject();
         this.jsonObject = var41;
         return;
      }

      while (true) {
         try {
            int var15 = var4.read();
            int var6 = var15;
            if (var15 == -1) {
               break;
            }

            StringBuilder var24 = var5;
            char var35 = (char)var6;
            StringBuilder var25 = var24.append(var35);
         } catch (Exception var39) {
            JsonObject var42 = new JsonObject();
            this.jsonObject = var42;
            return;
         }
      }

      try {
         var4.close();
         Gson var17 = GSON;
         String var31 = var5.toString();
         Class<JsonObject> var3 = JsonObject.class;
         JsonObject var7 = var17.fromJson(var31, var3);
         if (var7 != null) {
            JsonObject var32 = var7;
            this.jsonObject = var32;
         }
      } catch (Exception var37) {
         JsonObject var43 = new JsonObject();
         this.jsonObject = var43;
      }
   }

    private void execute52() {
        try {
            final Path parent = this.path.getParent();
            if (!Files.exists(parent, new LinkOption[0])) {
                Files.createDirectories(parent, (FileAttribute<?>[])new FileAttribute[0]);
            }
            final String json = HachimiManager.GSON.toJson((JsonElement)this.jsonObject);
            final OutputStream outputStream = Files.newOutputStream(this.path, new OpenOption[0]);
            final byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
            outputStream.write(bytes, 0, bytes.length);
            outputStream.close();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }

   public void execute53() {
   }

   static {
      GsonBuilder var7 = new GsonBuilder();
      GSON = var7.setPrettyPrinting().create();
      Random var10 = new Random();
      RANDOM1 = var10;
   }
}
