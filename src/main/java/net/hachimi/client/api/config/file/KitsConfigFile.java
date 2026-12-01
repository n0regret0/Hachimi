package net.hachimi.client.api.config.file;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import net.hachimi.client.api.config.ConfigFile;
import net.hachimi.client.impl.manager.Manager;
import net.hachimi.client.util.Helper4;
import net.hachimi.client.util.Helper5;

public class KitsConfigFile extends ConfigFile {
   private final Manager manager;

   public KitsConfigFile(Path var1, Manager var2) {
      super(var1, "kits");
      this.manager = var2;
   }

   @Override
   public void save() {
      try {
         Path var5 = this.getFilepath();
         Path var16 = var5;
         LinkOption[] var58 = new LinkOption[0];
         if (!Files.exists(var16, var58)) {
            Path var18 = var5;
            FileAttribute[] var60 = new FileAttribute[0];
            Path var19 = Files.createFile(var18, var60);
         }

         JsonObject var20 = new JsonObject();
         JsonObject var6 = var20;
         JsonArray var21 = new JsonArray();
         JsonArray var7 = var21;
         Iterator var8 = this.manager.getList556().iterator();

         while (var8.hasNext()) {
            Helper4 var9 = (Helper4)var8.next();
            JsonObject var31 = new JsonObject();
            JsonObject var10 = var31;
            JsonObject var32 = var10;
            String var79 = var9.string;
            var32.addProperty("name", var79);
            JsonObject var33 = new JsonObject();
            JsonObject var11 = var33;
            Iterator var12 = var9.map.entrySet().iterator();

            while (var12.hasNext()) {
               Entry var13 = (Entry)var12.next();
               JsonObject var47 = new JsonObject();
               JsonObject var14 = var47;
               JsonObject var48 = var14;
               String var86 = ((Helper5)var13.getValue()).string;
               var48.addProperty("id", var86);
               JsonObject var49 = var14;
               Integer var92 = ((Helper5)var13.getValue()).intVal;
               var49.addProperty("count", var92);
               JsonObject var50 = var11;
               String var72 = String.valueOf(var13.getKey());
               JsonObject var93 = var14;
               var50.add(var72, var93);
            }

            JsonObject var40 = var10;
            JsonObject var81 = var11;
            var40.add("inventory", var81);
            JsonArray var41 = var7;
            JsonObject var65 = var10;
            var41.add(var65);
         }

         JsonObject var51 = var6;
         JsonArray var95 = var7;
         var51.add("Kits", var95);
         Helper4 var108 = this.manager.getHelper4555();
         if (var108 != null) {
            JsonObject var56 = var6;
            String var98 = var108.string;
            var56.addProperty("ActiveKit", var98);
         }

         Path var77 = var5;
         Gson var99 = GSON;
         JsonObject var106 = var6;
         String var100 = var99.toJson(var106);
         this.write(var77, var100);
      } catch (IOException var109) {
         var109.printStackTrace();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void load() {
      Path var7;
      try {
         var7 = this.getFilepath();
         Path var24 = var7;
         LinkOption[] var106 = new LinkOption[0];
         if (!Files.exists(var24, var106)) {
            Path var26 = var7;
            FileAttribute[] var108 = new FileAttribute[0];
            Path var27 = Files.createFile(var26, var108);
            JsonObject var28 = new JsonObject();
            JsonObject var8 = var28;
            JsonObject var29 = var8;
            JsonArray var137 = new JsonArray();
            var29.add("Kits", var137);
            Path var111 = var7;
            Gson var138 = GSON;
            JsonObject var149 = var8;
            String var139 = var138.toJson(var149);
            this.write(var111, var139);
            return;
         }
      } catch (Exception var170) {
         var170.printStackTrace();
         return;
      }

      String var160;
      try {
         Path var112 = var7;
         var160 = this.read(var112);
         if (var160 == null) {
            return;
         }

         if (var160.isBlank()) {
            return;
         }
      } catch (Exception var169) {
         var169.printStackTrace();
         return;
      }

      JsonObject var9;
      Iterator var11;
      try {
         var9 = JsonParser.parseString(var160).getAsJsonObject();
         JsonArray var10 = var9.getAsJsonArray("Kits");
         this.manager.execute550();
         var11 = var10.iterator();
      } catch (Exception var166) {
         var166.printStackTrace();
         return;
      }

      while (true) {
         String var14;
         HashMap var16;
         Iterator var17;
         try {
            if (!var11.hasNext()) {
               break;
            }

            JsonObject var13 = ((JsonElement)var11.next()).getAsJsonObject();
            var14 = var13.get("name").getAsString();
            JsonObject var15 = var13.getAsJsonObject("inventory");
            HashMap var59 = new HashMap();
            var16 = var59;
            var17 = var15.entrySet().iterator();
         } catch (Exception var167) {
            var167.printStackTrace();
            return;
         }

         while (true) {
            try {
               if (var17.hasNext()) {
                  Entry var18 = (Entry)var17.next();
                  int var19 = Integer.parseInt((String)var18.getKey());
                  JsonObject var20 = ((JsonElement)var18.getValue()).getAsJsonObject();
                  String var21 = var20.get("id").getAsString();
                  int var22 = var20.get("count").getAsInt();
                  HashMap var84 = var16;
                  Integer var125 = var19;
                  String var158 = var21;
                  int var6 = var22;
                  Helper5 var145 = new Helper5(var158, var6);
                  Object var85 = var84.put(var125, var145);
                  continue;
               }
            } catch (Exception var168) {
               var168.printStackTrace();
               return;
            }

            try {
               Manager var66 = this.manager;
               String var153 = var14;
               HashMap var5 = var16;
               Helper4 var119 = new Helper4(var153, var5);
               var66.setValue549(var119);
               break;
            } catch (Exception var165) {
               var165.printStackTrace();
               return;
            }
         }
      }

      try {
         if (this.manager.getHelper4555() == null && !this.manager.getList556().isEmpty()) {
            Manager var94 = this.manager;
            Helper4 var130 = this.manager.getList556().get(0);
            var94.setValue554(var130);
         }
      } catch (Exception var164) {
         var164.printStackTrace();
         return;
      }

      try {
         if (var9.has("ActiveKit")) {
            String var161 = var9.get("ActiveKit").getAsString();
            Manager var101 = this.manager;
            String var135 = var161;
            Helper4 var162 = var101.method552(var135);
            if (var162 != null) {
               Manager var105 = this.manager;
               Helper4 var136 = var162;
               var105.setValue554(var136);
            }
         }
      } catch (Exception var163) {
         var163.printStackTrace();
      }
   }
}
