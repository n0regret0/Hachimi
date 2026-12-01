package net.hachimi.client.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import net.fabricmc.loader.api.FabricLoader;

public class Helper32 {
   private static final Gson GSON;
   private static final File FILE;
   private static Helper33 helper33 = null;

   public static boolean isFlag491() {
      execute495();
      return helper33.flag;
   }

   public static void setValue492(boolean var0) {
      execute495();
      helper33.flag = var0;
      execute496();
   }

   public static int method493() {
      execute495();
      return helper33.intVal;
   }

   public static void setValue494(int var0) {
      execute495();
      int var5 = helper33.intVal + 1;
      int var9 = var5;
      int var13 = var0 - 1;
      if (var9 >= var13) {
         var5 = -1;
      }

      Helper33 var11 = helper33;
      int var14 = var5;
      var11.intVal = var14;
      execute496();
   }

   private static void execute495() {
      if (helper33 != null) {
         return;
      }
      if (FILE.exists()) {
         try (java.io.FileReader fileReader = new java.io.FileReader(FILE)) {
            helper33 = GSON.fromJson((java.io.Reader) fileReader, Helper33.class);
            if (helper33 == null) {
               helper33 = new Helper33();
            }
            return;
         } catch (Exception exception) {
            helper33 = new Helper33();
            return;
         }
      }
      helper33 = new Helper33();
   }

   private static void execute496() {
      try {
         File var1 = FILE;
         FileWriter var0 = new FileWriter(var1);

         try (FileWriter var2 = var0) {
            Gson var5 = GSON;
            Helper33 var14 = helper33;
            FileWriter var16 = var2;
            var5.toJson(var14, var16);
         }
      } catch (IOException var19) {
         var19.printStackTrace();
      }
   }

   static {
      GsonBuilder var7 = new GsonBuilder();
      GSON = var7.setPrettyPrinting().create();
      File var17 = FabricLoader.getInstance().getConfigDir().toFile();
      File var14 = new File(var17, "hachimi_menu.json");
      FILE = var14;
   }
}
