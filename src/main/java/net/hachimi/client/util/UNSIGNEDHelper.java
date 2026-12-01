package net.hachimi.client.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.CodeSource;
import java.security.DigestOutputStream;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.interfaces.RSAKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.model.Data30;
import net.hachimi.client.api.model.Data31;
import net.hachimi.client.api.model.Data32;

public class UNSIGNEDHelper {
   public static final String STRING = "";
   public static final String STRING1 = "";
   private static final String STRING2 = "";
   private static final byte[] ARRAY = "Hachimi-Jar-Entries-V2\u0000".getBytes(StandardCharsets.US_ASCII);
   private static final int INTVAL = 100000;
   private static final long LONGVAL = 268435456L;
   private static final long LONGVAL3 = 1073741824L;
   private static final Set<String> SET = Set.of(
      "formatVersion", "buildId", "keyId", "digestAlgorithm", "signatureAlgorithm", "canonicalization", "entryCount", "hash", "signature"
   );
   public static final boolean FLAG = false;
   public static final String STRING4 = "";
   public static final String STRING5 = "";
   private static volatile Data32 data32;

   private UNSIGNEDHelper() {
   }

   public static Data32 getData321798() {
      Data32 var0 = data32;
      if (var0 != null) {
         return var0;
      }

      synchronized (UNSIGNEDHelper.class) {
         if (data32 != null) {
            return data32;
         }

         Data32 var10000;
         try {
            Path var2 = getPath1810();
            if (var2 != null && Files.isDirectory(var2)) {
               data32 = method1809(var2);
            } else {
               data32 = new Data32(
                  0, "0".repeat(64), "UNSIGNED", "DEVELOPMENT", "dev-unsigned", "DEVELOPMENT", "SHA-256", "DEVELOPMENT", "DEVELOPMENT", 0, false
               );
            }

            var10000 = data32;
         } catch (Exception var4) {
            throw new SecurityException("Client integrity verification failed", var4);
         }

         return var10000;
      }
   }

   public static Data32 getData321799() {
      return getData321798();
   }

   public static Data32 method1800(Path var0, PublicKey var1, String var2) throws Exception {
      if (var1 != null && var2 != null && !var2.isBlank()) {
         setValue1807(var0);
         Map var3 = method1806(var0);
         method1811(var3, "formatVersion", "2");
         method1811(var3, "digestAlgorithm", "SHA-256");
         method1811(var3, "signatureAlgorithm", "SHA256withRSA");
         method1811(var3, "canonicalization", "ZS-JAR-V2");
         method1811(var3, "keyId", var2);
         if (!var2.equals(method1804(var1))) {
            throw new IOException("Trusted integrity key id does not match the public key");
         } else {
            Data30 var4 = method1802(var0);
            int var5 = method1812((String)var3.get("entryCount"), "entryCount");
            if (var5 != var4.intVal()) {
               throw new IOException("Integrity entry count mismatch");
            } else {
               String var6 = (String)var3.get("hash");
               if (var6.matches("[0-9a-f]{64}")
                  && MessageDigest.isEqual(var6.getBytes(StandardCharsets.US_ASCII), var4.string().getBytes(StandardCharsets.US_ASCII))) {
                  String var7 = "zs2-" + var6.substring(0, 32);
                  method1811(var3, "buildId", var7);
                  method1808(var1, method1803(var3), (String)var3.get("signature"));
                  return new Data32(
                     2,
                     var6,
                     var0.getFileName().toString(),
                     (String)var3.get("signature"),
                     (String)var3.get("buildId"),
                     (String)var3.get("keyId"),
                     "SHA-256",
                     "SHA256withRSA",
                     "ZS-JAR-V2",
                     var5,
                     true
                  );
               } else {
                  throw new IOException("Client content hash mismatch");
               }
            }
         }
      } else {
         throw new IOException("Integrity trust root is missing");
      }
   }

   public static Path method1801(List<Path> var0) throws IOException {
      if (var0 != null && var0.size() == 1) {
         Path var1 = ((Path)var0.getFirst()).toAbsolutePath().normalize();
         if (!Files.isRegularFile(var1)) {
            throw new IOException("Production mod origin is not a regular JAR file");
         } else {
            return var1.toRealPath();
         }
      } else {
         throw new IOException("Production mod origin must contain exactly one path");
      }
   }

   public static Data30 method1802(Path var0) throws Exception {
      MessageDigest var1 = MessageDigest.getInstance("SHA-256");

      try (ZipFile var2 = new ZipFile(var0.toFile())) {
         ArrayList<Data31> var3 = new ArrayList<>();
         HashSet var4 = new HashSet();
         int var5 = 0;

         for (ZipEntry var7 : var2.stream().toList()) {
            if (!var7.isDirectory()) {
               if (!var4.add(var7.getName())) {
                  throw new IOException("Duplicate JAR entry: " + var7.getName());
               }

               if ("META-INF/hachimi-integrity.properties".equals(var7.getName())) {
                  var5++;
               } else {
                  byte[] var8 = var7.getName().getBytes(StandardCharsets.UTF_8);
                  var3.add(new Data31(var7, var8));
               }
            }
         }

         if (var5 != 1) {
            throw new IOException("JAR must contain exactly one integrity manifest");
         }

         if (var3.isEmpty() || var3.size() > 100000) {
            throw new IOException("JAR entry count is outside the integrity verification limit");
         }

         var3.sort((var0x, var1x) -> Arrays.compareUnsigned(var0x.array(), var1x.array()));
         var1.update(ARRAY);
         method1813(var1, var3.size());
         byte[] var23 = new byte[16384];
         long var24 = 0L;

         for (Data31 var10 : var3) {
            long var11 = var10.zipEntry().getSize();
            if (var11 < 0L || var11 > 268435456L) {
               throw new IOException("JAR entry size is outside the integrity verification limit: " + var10.zipEntry().getName());
            }

            var24 = Math.addExact(var24, var11);
            if (var24 > 1073741824L) {
               throw new IOException("JAR content exceeds the integrity verification limit");
            }

            method1813(var1, var10.array().length);
            var1.update(var10.array());
            method1814(var1, var11);
            long var13 = 0L;

            int var15;
            try (InputStream var16 = var2.getInputStream(var10.zipEntry())) {
               while ((var15 = var16.read(var23)) != -1) {
                  var1.update(var23, 0, var15);
                  var13 += var15;
               }
            }

            if (var13 != var11) {
               throw new IOException("JAR entry length mismatch: " + var10.zipEntry().getName());
            }
         }

         return new Data30(HexFormat.of().formatHex(var1.digest()), var3.size());
      }
   }

   public static byte[] method1803(Map<String, String> var0) {
      StringBuilder var1 = new StringBuilder("Hachimi-Integrity-V2\n");

      for (String var3 : List.of("formatVersion", "buildId", "keyId", "digestAlgorithm", "signatureAlgorithm", "canonicalization", "entryCount", "hash")) {
         var1.append(var3).append('=').append((String)var0.get(var3)).append('\n');
      }

      return var1.toString().getBytes(StandardCharsets.UTF_8);
   }

   public static String method1804(PublicKey var0) throws Exception {
      byte[] var1 = MessageDigest.getInstance("SHA-256").digest(var0.getEncoded());
      return "sha256:" + HexFormat.of().formatHex(var1);
   }

   public static PublicKey method1805(String var0) throws Exception {
      if (var0 != null && !"UNAVAILABLE".equals(var0)) {
         byte[] var1 = Base64.getDecoder().decode(var0);
         PublicKey var2 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(var1));
         if (var2 instanceof RSAKey && ((RSAKey)var2).getModulus().bitLength() >= 2048) {
            return var2;
         } else {
            throw new IllegalStateException("Integrity RSA public key is too small");
         }
      } else {
         throw new IllegalStateException("Missing production RSA public key");
      }
   }

   private static Map<String, String> method1806(Path var0) throws IOException {
      try (ZipFile var1 = new ZipFile(var0.toFile())) {
         List var2 = var1.stream().filter(var0x -> !var0x.isDirectory() && "META-INF/hachimi-integrity.properties".equals(var0x.getName())).toList();
         if (var2.size() != 1) {
            throw new IOException("Missing or duplicate integrity manifest");
         }

         try (InputStream var3 = var1.getInputStream((ZipEntry)var2.getFirst())) {
            return Helper82.method1819(var3, SET);
         }
      }
   }

   private static void setValue1807(Path var0) throws IOException {
      try (ZipFile var1 = new ZipFile(var0.toFile())) {
         ZipEntry var2 = var1.getEntry("fabric.mod.json");
         if (var2 == null || var2.isDirectory() || var2.getSize() < 1L || var2.getSize() > 131072L) {
            throw new IOException("Hachimi fabric.mod.json is missing or invalid");
         }

         try (InputStream var3 = var1.getInputStream(var2)) {
            byte[] var4 = var3.readNBytes(131073);
            if (var4.length > 131072) {
               throw new IOException("Hachimi fabric.mod.json is too large");
            }

            JsonObject var5 = JsonParser.parseString(new String(var4, StandardCharsets.UTF_8)).getAsJsonObject();
            if (!var5.has("id") || !"hachimi".equals(var5.get("id").getAsString())) {
               throw new IOException("Unexpected Fabric mod id in production origin");
            }
         } catch (IOException var9) {
            throw var9;
         } catch (Exception var10) {
            throw new IOException("Hachimi fabric.mod.json is invalid", var10);
         }
      }
   }

   private static void method1808(PublicKey var0, byte[] var1, String var2) throws Exception {
      byte[] var3;
      try {
         var3 = Base64.getDecoder().decode(var2);
         if (!Base64.getEncoder().encodeToString(var3).equals(var2)) {
            throw new IOException("Non-canonical integrity signature");
         }
      } catch (IllegalArgumentException var5) {
         throw new IOException("Invalid integrity signature encoding", var5);
      }

      Signature var4 = Signature.getInstance("SHA256withRSA");
      var4.initVerify(var0);
      var4.update(var1);
      if (!var4.verify(var3)) {
         throw new IOException("Integrity signature is invalid");
      }
   }

   private static Data32 method1809(Path var0) throws Exception {
      MessageDigest var1 = MessageDigest.getInstance("SHA-256");

      List<Path> var2;
      try (Stream<Path> var3 = Files.walk(var0)) {
         var2 = var3.filter(var0x -> Files.isRegularFile(var0x)).sorted(Comparator.comparing(var1x -> var0.relativize(var1x).toString())).toList();
      }

      for (Path var4 : var2) {
         String var5 = var0.relativize(var4).toString().replace('\\', '/');
         var1.update(var5.getBytes(StandardCharsets.UTF_8));
         var1.update((byte)0);

         try (InputStream var6 = Files.newInputStream(var4)) {
            var6.transferTo(new DigestOutputStream(OutputStream.nullOutputStream(), var1));
         }
      }

      String var14 = HexFormat.of().formatHex(var1.digest());
      return new Data32(
         0,
         var14,
         var0.getFileName().toString(),
         "DEVELOPMENT",
         "dev-" + var14.substring(0, 32),
         "DEVELOPMENT",
         "SHA-256",
         "DEVELOPMENT",
         "DEVELOPMENT",
         var2.size(),
         false
      );
   }

   private static Path getPath1810() throws Exception {
      CodeSource var0 = Hachimi.class.getProtectionDomain().getCodeSource();
      if (var0 == null) {
         return null;
      }

      URL var1 = var0.getLocation();
      return var1 == null ? null : Paths.get(var1.toURI()).toAbsolutePath().normalize();
   }

   private static void method1811(Map<String, String> var0, String var1, String var2) throws IOException {
      if (!var2.equals(var0.get(var1))) {
         throw new IOException("Unexpected integrity " + var1);
      }
   }

   private static int method1812(String var0, String var1) throws IOException {
      if (var0 != null && var0.matches("[1-9][0-9]{0,8}")) {
         return Integer.parseInt(var0);
      } else {
         throw new IOException("Invalid integrity " + var1);
      }
   }

   private static void method1813(MessageDigest var0, int var1) {
      var0.update(ByteBuffer.allocate(4).putInt(var1).array());
   }

   private static void method1814(MessageDigest var0, long var1) {
      var0.update(ByteBuffer.allocate(8).putLong(var1).array());
   }
}
