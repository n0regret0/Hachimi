package net.hachimi.client.impl.manager;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Scanner;
import java.util.TreeMap;
import javax.net.ssl.HttpsURLConnection;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.network.PlayerListEntry;
import org.apache.commons.io.IOUtils;

public class UsernameManager implements Interface30 {
   private static final Map<String, UUID> MAP;
   private static final Map<UUID, String> MAP1;
   private static final Set<UUID> SET;

   public UUID method605(String var1) {
      UUID var5 = MAP.get(var1);
      if (var5 != null) {
         return var5;
      }

      if (MINECRAFTCLIENT.getNetworkHandler() != null) {
         Collection<PlayerListEntry> var35 = MINECRAFTCLIENT.getNetworkHandler().getPlayerList();
         ArrayList<PlayerListEntry> var15 = new ArrayList<>(var35);
         Optional var19 = var15.stream().filter(var1x -> var1x.getProfile().getName().equalsIgnoreCase(var1)).findFirst();
         Object var32 = null;
         PlayerListEntry var7 = (PlayerListEntry)var19.orElse(var32);
         if (var7 != null) {
            UUID var8 = var7.getProfile().getId();
            Map var26 = MAP;
            UUID var36 = var8;
            Object var27 = var26.put(var1, var36);
            return var8;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public String method606(UUID var1) {
      if (SET.contains(var1)) {
         return null;
      }

      if (MAP1.containsKey(var1)) {
         return MAP1.get(var1);
      }

      Object[] var42 = new Object[1];
      String var55 = var1.toString();
      var42[0] = var55;
      String var8 = String.format("https://laby.net/api/v2/user/%s/get-profile", var42);

      try {
         String var48 = var8;
         URL var21 = new URL(var48);
         Charset var43 = StandardCharsets.UTF_8;
         String var11 = JsonParser.parseString(IOUtils.toString(var21, var43)).getAsJsonObject().get("username").toString();
         Map var29 = MAP1;
         String var51 = var11.replace("\"", "");
         Object var30 = var29.put(var1, var51);
         return var11;
      } catch (IOException var56) {
         var56.printStackTrace();
         boolean var35 = SET.add(var1);
         return null;
      }
   }

   public Map<String, String> method607(UUID uuid) {
      TreeMap<String, String> treeMap = new TreeMap<>(Collections.reverseOrder());
      try {
         String urlStr = String.format("https://laby.net/api/v2/user/%s/get-profile", uuid.toString());
         HttpURLConnection conn = null;
         try {
            conn = (HttpsURLConnection) new URL(urlStr).openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");
            Scanner scanner = new Scanner(conn.getInputStream());
            StringBuilder sb = new StringBuilder();
            while (scanner.hasNextLine()) {
               sb.append(scanner.nextLine());
               sb.append('\n');
            }
            scanner.close();
            JsonArray arr = JsonParser.parseString(sb.toString()).getAsJsonObject().getAsJsonArray("username_history");
            if (arr == null) {
               return null;
            }
            for (JsonElement el : arr) {
               JsonObject obj = el.getAsJsonObject();
               String username = obj.get("username").getAsString();
               String changedAt = obj.has("changed_at") ? obj.get("changed_at").getAsString() : "";
               treeMap.put(changedAt, username);
            }
            return treeMap;
         } finally {
            if (conn != null) {
               conn.disconnect();
            }
         }
      } catch (Exception ex) {
         ex.printStackTrace();
         return treeMap;
      }
   }

   public Map<String, String> method608(String playerName) {
      TreeMap<String, String> treeMap = new TreeMap<>(Collections.reverseOrder());
      try {
         String urlStr = String.format("https://api.2b2t.vc/stats/player?playerName=%s", playerName);
         HttpURLConnection conn = null;
         try {
            conn = (HttpsURLConnection) new URL(urlStr).openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");
            Scanner scanner = new Scanner(conn.getInputStream());
            StringBuilder sb = new StringBuilder();
            while (scanner.hasNextLine()) {
               sb.append(scanner.nextLine());
               sb.append('\n');
            }
            scanner.close();
            JsonObject json = JsonParser.parseString(sb.toString()).getAsJsonObject();
            if (json == null) {
               return null;
            }
            treeMap.put("Join Count", String.valueOf(json.get("joinCount").getAsInt()));
            treeMap.put("Leave Count", String.valueOf(json.get("leaveCount").getAsInt()));
            treeMap.put("Death Count", String.valueOf(json.get("deathCount").getAsInt()));
            treeMap.put("Kill Count", String.valueOf(json.get("killCount").getAsInt()));
            treeMap.put("First Seen", json.get("firstSeen").getAsString());
            treeMap.put("Last Seen", json.get("lastSeen").getAsString());
            treeMap.put("Playtime", json.get("playtimeSeconds").getAsInt() / 3600 + "hrs");
            treeMap.put("Playtime Month", json.get("playtimeSecondsMonth").getAsInt() / 3600 + "hrs");
            treeMap.put("Chats Count", String.valueOf(json.get("chatsCount").getAsInt()));
            treeMap.put("Prio", String.valueOf(json.get("prio").getAsBoolean()));
            return treeMap;
         } finally {
            if (conn != null) {
               conn.disconnect();
            }
         }
      } catch (Exception ex) {
         ex.printStackTrace();
         return treeMap;
      }
   }

   public String getString81() {
      try {
         HttpURLConnection conn = null;
         try {
            conn = (HttpsURLConnection) new URL("https://api.2b2t.vc/queue").openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Content-Type", "application/json");
            Scanner scanner = new Scanner(conn.getInputStream());
            StringBuilder sb = new StringBuilder();
            while (scanner.hasNextLine()) {
               sb.append(scanner.nextLine());
               sb.append('\n');
            }
            scanner.close();
            JsonObject json = JsonParser.parseString(sb.toString()).getAsJsonObject();
            if (json == null) {
               return null;
            }
            return String.format("\u00a77Priority: \u00a7f%d, \u00a77Regular: \u00a7f%d", json.get("prio").getAsInt(), json.get("regular").getAsInt());
         } finally {
            if (conn != null) {
               conn.disconnect();
            }
         }
      } catch (Exception ex) {
         ex.printStackTrace();
         return null;
      }
   }

   static {
      HashMap var7 = new HashMap();
      MAP = var7;
      HashMap var8 = new HashMap();
      MAP1 = var8;
      HashSet var9 = new HashSet();
      SET = var9;
   }
}
