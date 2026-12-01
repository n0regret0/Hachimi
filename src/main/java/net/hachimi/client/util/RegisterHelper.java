package net.hachimi.client.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Identifiable;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.ToJsonInterface;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.config.setting.BlockListConfig;
import net.hachimi.client.api.config.setting.BooleanConfig;
import net.hachimi.client.api.config.setting.ColorConfig;
import net.hachimi.client.api.config.setting.EnumConfig;
import net.hachimi.client.api.config.setting.ItemListConfig;
import net.hachimi.client.api.config.setting.MacroConfig;
import net.hachimi.client.api.config.setting.NumberConfig;
import net.hachimi.client.api.config.setting.StringConfig;
import net.hachimi.client.api.config.setting.ToggleConfig;

public class RegisterHelper implements Identifiable, ToJsonInterface<Config<?>>, Interface30 {
   protected final String name;
   private final Map<String, Config<?>> configurations;

   public RegisterHelper(String var1) {
      LinkedHashMap var3 = new LinkedHashMap();
      Map var6 = Collections.synchronizedMap(var3);
      this.configurations = var6;
      this.name = var1;
   }

   protected <T> Config<T> register(Config<T> var1) {
      var1.setContainer(this);
      Map var6 = this.configurations;
      String var10 = var1.getId();
      Object var7 = var6.put(var10, var1);
      return var1;
   }

   protected void register(Config<?>... var1) {
      int var5 = var1.length;
      int var6 = 0;

      while (true) {
         int var11 = var6;
         int var3 = var5;
         if (var11 >= var3) {
            return;
         }

         int var16 = var6;
         Config var17 = var1[var16];
         Config var15 = this.register(var17);
         var6++;
      }
   }

   protected void unregister(Config<?> var1) {
      Map var4 = this.configurations;
      String var6 = var1.getId();
      Object var5 = var4.remove(var6);
   }

   protected void unregister(Config<?>... var1) {
      int var5 = var1.length;
      int var6 = 0;

      while (true) {
         int var11 = var6;
         int var3 = var5;
         if (var11 >= var3) {
            return;
         }

         int var15 = var6;
         Config var16 = var1[var15];
         this.unregister(var16);
         var6++;
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var4 = var1;
      JsonObject var8 = var4;
      String var31 = this.getName();
      var8.addProperty("name", var31);
      JsonObject var9 = var4;
      String var34 = this.getId();
      var9.addProperty("id", var34);
      JsonArray var10 = new JsonArray();
      JsonArray var5 = var10;

      for (Config var7 : this.getConfigs()) {
         JsonArray var19 = var5;
         JsonObject var27 = var7.toJson();
         var19.add(var27);
      }

      JsonObject var20 = var4;
      JsonArray var36 = var5;
      var20.add("configs", var36);
      return var4;
   }

   public Config<?> fromJson(JsonObject var1) {
      if (var1.has("configs")) {
         JsonElement var7 = var1.get("configs");
         if (!var7.isJsonArray()) {
            return null;
         }

         for (JsonElement var9 : var7.getAsJsonArray()) {
            if (var9.isJsonObject()) {
               JsonObject var10 = var9.getAsJsonObject();
               String var129 = var10.get("id").getAsString();
               Config var12 = this.getConfig(var129);
               if (var12 != null) {
                  try {
                     if (var12 instanceof ToggleConfig var13) {
                        ToggleConfig var50 = var13;
                        JsonObject var130 = var10;
                        Boolean var22 = var50.fromJson(var130);
                        if (MINECRAFTCLIENT.world != null) {
                           if (var22) {
                              var13.disable();
                              var13.enable();
                           } else {
                              var13.disable();
                           }
                        } else {
                           ToggleConfig var63 = var13;
                           Boolean var134 = var22;
                           var63.setValue(var134);
                        }
                     } else if (var12 instanceof BooleanConfig var14) {
                        BooleanConfig var68 = var14;
                        JsonObject var135 = var10;
                        Boolean var159 = var68.fromJson(var135);
                        BooleanConfig var70 = var14;
                        Boolean var136 = var159;
                        var70.setValue(var136);
                     } else if (var12 instanceof ColorConfig var15) {
                        ColorConfig var119 = var15;
                        JsonObject var149 = var10;
                        Color var166 = var119.fromJson(var149);
                        ColorConfig var121 = var15;
                        Color var150 = var166;
                        var121.setValue(var150);
                     } else if (var12 instanceof EnumConfig var16) {
                        EnumConfig var77 = var16;
                        JsonObject var137 = var10;
                        Enum var160 = var77.fromJson(var137);
                        if (var160 != null) {
                           EnumConfig var80 = var16;
                           Enum var138 = var160;
                           var80.setValue(var138);
                        }
                     } else if (var12 instanceof ItemListConfig var17) {
                        ItemListConfig var114 = var17;
                        JsonObject var147 = var10;
                        List var165 = var114.fromJson(var147);
                        ItemListConfig var116 = var17;
                        List var148 = var165;
                        var116.setValue(var148);
                     } else if (var12 instanceof BlockListConfig var18) {
                        BlockListConfig var87 = var18;
                        JsonObject var139 = var10;
                        List var161 = var87.fromJson(var139);
                        BlockListConfig var89 = var18;
                        List var140 = var161;
                        var89.setValue(var140);
                     } else if (var12 instanceof NumberConfig var19) {
                        NumberConfig var94 = var19;
                        JsonObject var141 = var10;
                        Number var162 = var94.fromJson(var141);
                        NumberConfig var96 = var19;
                        Number var142 = var162;
                        var96.setValue(var142);
                     } else if (var12 instanceof StringConfig var20) {
                        StringConfig var109 = var20;
                        JsonObject var145 = var10;
                        String var164 = var109.fromJson(var145);
                        StringConfig var111 = var20;
                        String var146 = var164;
                        var111.setValue(var146);
                     } else if (var12 instanceof MacroConfig var21) {
                        MacroConfig var103 = var21;
                        JsonObject var143 = var10;
                        ToJsonHelper var163 = var103.fromJson(var143);
                        if (var163 != null) {
                           MacroConfig var106 = var21;
                           ToJsonHelper var144 = var163;
                           var106.setValue(var144);
                        }
                     }
                  } catch (Exception var167) {
                     Object[] var133 = new Object[1];
                     String var157 = var12.getName();
                     var133[0] = var157;
                     Hachimi.error("Couldn't parse Json for {}!", var133);
                     var167.printStackTrace();
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String getId() {
      Object[] var9 = new Object[1];
      String var11 = this.name.toLowerCase();
      var9[0] = var11;
      return String.format("%s-container", var9);
   }

   public Config<?> getConfig(String var1) {
      return this.configurations.get(var1);
   }

   public Collection<Config<?>> getConfigs() {
      return this.configurations.values();
   }
}
