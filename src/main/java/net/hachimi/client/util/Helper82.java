package net.hachimi.client.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Helper82 {
   private static final int INTVAL = 65536;

   private Helper82() {
   }

   public static Map<String, String> method1819(InputStream var0, Set<String> var1) throws IOException {
      byte[] var2 = var0.readNBytes(65537);
      if (var2.length > 65536) {
         throw new IOException("Properties resource is too large");
      }

      for (byte var6 : var2) {
         int var7 = var6 & 255;
         if (var7 > 127 || var7 < 32 && var7 != 10 && var7 != 13 && var7 != 9) {
            throw new IOException("Properties resource must be plain ASCII text");
         }
      }

      LinkedHashMap var12 = new LinkedHashMap();
      String var13 = new String(var2, StandardCharsets.US_ASCII);

      for (String var8 : var13.split("\\r?\\n", -1)) {
         if (!var8.isBlank()) {
            if (!var8.equals(var8.trim()) || var8.startsWith("#") || var8.startsWith("!")) {
               throw new IOException("Unsupported properties syntax");
            }

            int var9 = var8.indexOf(61);
            if (var9 <= 0) {
               throw new IOException("Malformed properties entry");
            }

            String var10 = var8.substring(0, var9);
            String var11 = var8.substring(var9 + 1);
            if (!var1.contains(var10)) {
               throw new IOException("Unknown properties key: " + var10);
            }

            if (var11.isEmpty()) {
               throw new IOException("Empty properties value: " + var10);
            }

            if (var12.putIfAbsent(var10, var11) != null) {
               throw new IOException("Duplicate properties key: " + var10);
            }
         }
      }

      if (!var12.keySet().equals(var1)) {
         LinkedHashSet var15 = new LinkedHashSet(var1);
         var15.removeAll(var12.keySet());
         throw new IOException("Missing properties keys: " + var15);
      } else {
         return Map.copyOf(var12);
      }
   }
}
