package net.hachimi.client.api.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import net.hachimi.client.Hachimi;

public abstract class ConfigFile {
   protected static final Gson GSON;
   private final String string;
   private final Path path;
   private static final String a = "Error in hash";

   public ConfigFile(Path var1, String var2) {
      LinkOption[] var19 = new LinkOption[0];
      if (!Files.exists(var1, var19)) {
         try {
            FileAttribute[] var21 = new FileAttribute[0];
            Path var12 = Files.createDirectory(var1, var21);
         } catch (IOException var32) {
            Object[] var24 = new Object[]{var1};
            Hachimi.error("Could not create {} dir", var24);
            var32.printStackTrace();
         }
      }

      String var27 = var1.getFileName().toString();
      this.string = var27;
      String var31 = this.toJsonPath(var2);
      Path var29 = var1.resolve(var31);
      this.path = var29;
   }

   protected String read(Path var1) throws IOException {
      StringBuilder var2 = new StringBuilder();
      StringBuilder var3 = var2;
      OpenOption[] var16 = new OpenOption[0];
      InputStream var4 = Files.newInputStream(var1, var16);

      while (true) {
         int var9 = var4.read();
         int var5 = var9;
         if (var9 == -1) {
            var4.close();
            return var3.toString();
         }

         StringBuilder var10 = var3;
         char var19 = (char)var5;
         StringBuilder var11 = var10.append(var19);
      }
   }

   protected String serialize(Object var1) {
      return GSON.toJson(var1);
   }

   protected JsonObject parseObject(String var1) {
      Class<JsonObject> var4 = JsonObject.class;
      return this.parse(var1, var4);
   }

   protected JsonArray parseArray(String var1) {
      Class<JsonArray> var4 = JsonArray.class;
      return this.parse(var1, var4);
   }

   protected <T> T parse(String var1, Class<T> var2) {
      try {
         return GSON.fromJson(var1, var2);
      } catch (JsonSyntaxException var8) {
         Hachimi.error("Invalid json syntax!");
         var8.printStackTrace();
         return null;
      }
   }

   protected void write(Path var1, String var2) throws IOException {
      OpenOption[] var14 = new OpenOption[0];
      OutputStream var7 = Files.newOutputStream(var1, var14);
      Charset var15 = StandardCharsets.UTF_8;
      byte[] var8 = var2.getBytes(var15);
      OutputStream var12 = var7;
      byte[] var16 = var8;
      int var17 = var8.length;
      var12.write(var16, 0, var17);
      var7.close();
   }

   public String getFileName() {
      return this.string;
   }

   public Path getFilepath() {
      return this.path;
   }

   public abstract void save();

   public abstract void load();

   private String toJsonPath(String var1) {
      Object[] var11 = new Object[]{var1};
      return String.format("%s.json", var11).toLowerCase();
   }

   static {
      GsonBuilder var1 = new GsonBuilder();
      GSON = var1.setLenient().setPrettyPrinting().create();
   }
}
