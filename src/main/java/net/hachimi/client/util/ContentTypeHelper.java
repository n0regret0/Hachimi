package net.hachimi.client.util;


import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.hachimi.client.Hachimi;
import net.hachimi.client.util.Helper2;
import net.hachimi.client.util.Helper;
import net.hachimi.client.util.MessageHelper;
import org.apache.http.Header;
import org.apache.http.NameValuePair;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.mojang.util.UndashedUuid;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.awt.Desktop;
import java.awt.Toolkit;
import java.awt.Desktop.Action;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.Base64.Encoder;
import java.util.regex.Pattern;
import net.hachimi.client.api.Interface;
import net.hachimi.client.api.model.Data;
import net.hachimi.client.api.model.Data2;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.Session.AccountType;
import org.apache.http.entity.ContentType;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.LaxRedirectStrategy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ContentTypeHelper {
   private static final Logger LOGGER = LogManager.getLogger("MSA-Authenticator");
   private static final CloseableHttpClient CLOSEABLEHTTPCLIENT;
   private static final String STRING = "";
   private static final int INTVAL = 6969;
   private static final String STRING1 = "";
   private static final String STRING2 = "";
   private static final String STRING3 = "";
   private static final String STRING4 = "";
   private static final String STRING5 = "";
   private static final String STRING6 = "";
   private static final String STRING7 = "";
   private static final String STRING8 = "";
   private static final Pattern PATTERN = Pattern.compile("value=\"(.+?)\"");
   private static final Pattern PATTERN9 = Pattern.compile("urlPost:'(.+?)'");
   private HttpServer httpServer;
   private String string = "";
   private boolean flag;
   private Data2 data2;

   public Session method6(String var1, String var2) throws MessageHelper {
      Helper var8 = this.getHelper10();
      if (var8.getString26() != null) {
         if (var8.getString24() == null) {
            String var25 = "Failed to retrieve SFTT tag & Post URL";
            MessageHelper var24 = new MessageHelper(var25);
            throw var24;
         } else {
            Helper var4 = var8;
            String var20 = this.method11(var4, var1, var2);
            return this.method8(var20, false);
         }
      } else {
         String var23 = "Failed to retrieve SFTT tag & Post URL";
         MessageHelper var19 = new MessageHelper(var23);
         throw var19;
      }
   }

   public void setValue7(Interface var1) throws IOException, URISyntaxException, MessageHelper {
      if (this.flag) {
         if (this.httpServer == null) {
            ContentTypeHelper var14 = this;
            HttpServer var3 = HttpServer.create();
            var14.httpServer = var3;
            ContentTypeHelper var15 = this;
            HttpServer var16 = var15.httpServer;
            String var42 = "/login";
            ContentTypeHelper var59 = this;
            Interface var69 = var1;
            HttpHandler var60 = var2 -> {
               this.setValue21("Parsing access token from response");
               String var35 = var2.getRequestURI().getQuery();
               Map var7 = this.method19(var35);
               if (var7.containsKey("error")) {
                  String var8 = (String)var7.get("error_description");
                  if (var8 != null && !var8.isEmpty()) {
                     Logger var19 = LOGGER;
                     String var57 = var8;
                     var19.error("Failed to get token from browser login: {}", var57);
                     String var43 = "Failed to get token: " + var8;
                     this.method17(var43, var2);
                     String var44x = var8;
                     this.setValue21(var44x);
                  }
               } else {
                  String var70 = (String)var7.get("code");
                  if (var70 != null) {
                     String var51 = var70;
                     var69.setValue23(var51);
                     this.method17("Successfully got code. You may now close this window", var2);
                  } else {
                     this.method17("Failed to get code. Please try again.", var2);
                  }
               }

               this.flag = false;
               this.httpServer.stop(0);
            };
            HttpContext var17 = var16.createContext(var42, var60);
         }
      } else {
         ContentTypeHelper var88 = this;
         HttpServer var87 = HttpServer.create();
         var88.httpServer = var87;
         ContentTypeHelper var89 = this;
         HttpServer var90 = var89.httpServer;
         String var92 = "/login";
         ContentTypeHelper var93 = this;
         Interface var95 = var1;
         HttpHandler var94 = var2 -> {
            this.setValue21("Parsing access token from response");
            String var35 = var2.getRequestURI().getQuery();
            Map var7 = this.method19(var35);
            if (var7.containsKey("error")) {
               String var8 = (String)var7.get("error_description");
               if (var8 != null && !var8.isEmpty()) {
                  Logger var19 = LOGGER;
                  String var57 = var8;
                  var19.error("Failed to get token from browser login: {}", var57);
                  String var43 = "Failed to get token: " + var8;
                  this.method17(var43, var2);
                  String var44x = var8;
                  this.setValue21(var44x);
               }
            } else {
               String var70 = (String)var7.get("code");
               if (var70 != null) {
                  String var51 = var70;
                  var95.setValue23(var51);
                  this.method17("Successfully got code. You may now close this window", var2);
               } else {
                  this.method17("Failed to get code. Please try again.", var2);
               }
            }

            this.flag = false;
            this.httpServer.stop(0);
         };
         HttpContext var91 = var90.createContext(var92, var94);
      }

      Data2 var44 = this.getData220();
      this.data2 = var44;
      if (this.data2 == null) {
         MessageHelper var21 = new MessageHelper("Failed to generate PKCE keys");
         throw var21;
      }

      Object[] var47 = new Object[]{"d1bbd256-3323-4ab7-940e-e8a952ebdb83", null, null};
      Integer var83 = 6969;
      var47[1] = var83;
      String var86 = this.data2.string();
      var47[2] = var86;
      String var9 = String.format(
         "https://login.live.com/oauth20_authorize.srf?response_type=code&client_id=%s&redirect_uri=http://localhost:%s/login&code_challenge=%s&code_challenge_method=S256&scope=XboxLive.signin+offline_access&state=NOT_NEEDED&prompt=select_account",
         var47
      );
      Desktop var25 = Desktop.getDesktop();
      Action var48 = Action.BROWSE;
      if (var25.isSupported(var48)) {
         Desktop var27 = Desktop.getDesktop();
         String var74 = var9;
         URI var49 = new URI(var74);
         var27.browse(var49);
         this.setValue21("Waiting user response...");
      } else {
         Clipboard var38 = Toolkit.getDefaultToolkit().getSystemClipboard();
         String var77 = var9;
         StringSelection var54 = new StringSelection(var77);
         Object var66 = null;
         var38.setContents(var54, (ClipboardOwner)var66);
         LOGGER.warn("BROWSE action not supported on Desktop Environment, copied to clipboard instead.");
         this.setValue21("Link copied to clipboard!");
      }

      if (!this.flag) {
         HttpServer var32 = this.httpServer;
         InetSocketAddress var52 = new InetSocketAddress(6969);
         var32.bind(var52, 1);
         this.httpServer.start();
         this.flag = true;
      }
   }

   public Session method8(String var1, boolean var2) throws MessageHelper {
      this.setValue21("Logging in with Xbox Live...");
      Helper2 var11 = this.method12(var1, var2);
      Helper2 var26 = var11;
      this.setValue13(var26);
      Helper2 var27 = var11;
      String var12 = this.method14(var27);
      this.setValue21("Fetching MC profile...");
      String var30 = var12;
      Data var13 = this.method15(var30);
      Object var31 = null;
      this.data2 = (Data2)var31;
      String var35 = var13.string();
      UUID var39 = UndashedUuid.fromStringLenient(var13.string1());
      String var7 = var12;
      Optional var8 = Optional.empty();
      Optional var9 = Optional.empty();
      AccountType var10 = AccountType.MSA;
      return new Session(var35, var39, var7, var8, var9, var10);
   }

   public String method9(String code) throws MessageHelper {
      HttpPost post = new HttpPost("https://login.live.com/oauth20_token.srf");
      post.setHeader("Content-Type", ContentType.APPLICATION_FORM_URLENCODED.getMimeType());
      post.setHeader("Accept", "application/json");
      post.setHeader("Origin", "http://localhost:6969/");
      String[][] params = new String[][]{
         {"client_id", "d1bbd256-3323-4ab7-940e-e8a952ebdb83"},
         {"code_verifier", this.data2.string1()},
         {"code", code},
         {"grant_type", "authorization_code"},
         {"redirect_uri", "http://localhost:6969/login"}
      };
      post.setEntity(new StringEntity(this.method18(params), ContentType.create(ContentType.APPLICATION_FORM_URLENCODED.getMimeType(), Charset.defaultCharset())));
      try (CloseableHttpResponse response = CLOSEABLEHTTPCLIENT.execute(post)) {
         String body = EntityUtils.toString(response.getEntity());
         if (body == null || body.isEmpty()) {
            throw new MessageHelper("Failed to get login token from MSA OAuth");
         }
         JsonObject json = JsonParser.parseString(body).getAsJsonObject();
         if (json.has("error")) {
            throw new MessageHelper(json.get("error").getAsString() + ": " + json.get("error_description").getAsString());
         }
         return json.get("access_token").getAsString();
      } catch (IOException ex) {
         ex.printStackTrace();
         throw new MessageHelper("Failed to get login token");
      }
   }

   private Helper getHelper10() throws MessageHelper {
      HttpGet get = new HttpGet("https://login.live.com/oauth20_authorize.srf?client_id=000000004C12AE6F&redirect_uri=https://login.live.com/oauth20_desktop.srf&scope=service::user.auth.xboxlive.com::MBI_SSL&display=touch&response_type=token&locale=en");
      get.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:107.0) Gecko/20100101 Firefox/107.0");
      get.setHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8");
      try (CloseableHttpResponse response = CLOSEABLEHTTPCLIENT.execute(get)) {
         String body = EntityUtils.toString(response.getEntity());
         Helper helper = new Helper();
         Matcher m1 = PATTERN.matcher(body);
         if (m1.find()) {
            helper.setValue25(m1.group(1));
         }
         Matcher m2 = PATTERN9.matcher(body);
         if (m2.find()) {
            helper.setValue27(m2.group(1));
         }
         helper.setValue29(Arrays.stream(response.getHeaders("Set-Cookie")).map(NameValuePair::getValue).collect(Collectors.joining(";")));
         return helper;
      } catch (IOException ex) {
         ex.printStackTrace();
         throw new MessageHelper("Failed to login with email & password.");
      }
   }

   private String method11(Helper helper, String email, String password) throws MessageHelper {
      String mime = ContentType.APPLICATION_FORM_URLENCODED.getMimeType();
      HttpPost post = new HttpPost(helper.getString26());
      post.setHeader("Cookie", helper.getString28());
      post.setHeader("Content-Type", mime);
      String encEmail = URLEncoder.encode(email);
      String encPass = URLEncoder.encode(password);
      String[][] params = new String[][]{
         {"login", encEmail},
         {"loginfmt", encEmail},
         {"passwd", encPass},
         {"PPFT", helper.getString24()}
      };
      post.setEntity(new StringEntity(this.method18(params), ContentType.create(mime)));
      HttpClientContext context = HttpClientContext.create();
      try (CloseableHttpResponse response = CLOSEABLEHTTPCLIENT.execute(post, context)) {
         List<URI> redirects = context.getRedirectLocations();
         if (redirects == null || redirects.isEmpty()) {
            throw new MessageHelper("Failed to get valid response from Microsoft");
         }
         String[] pairs = redirects.get(redirects.size() - 1).toString().split("#")[1].split("&");
         for (String pair : pairs) {
            String[] kv = pair.split("=");
            if (kv[0].equals("access_token")) {
               return kv[1];
            }
         }
         String body = EntityUtils.toString(response.getEntity());
         if (body != null && !body.isEmpty()) {
            if (body.contains("Sign in to")) {
               throw new MessageHelper("The provided credentials were incorrect");
            }
            if (body.contains("Help us protect your account")) {
               throw new MessageHelper("2FA has been enabled on this account");
            }
         }
      } catch (IOException ex) {
         ex.printStackTrace();
      }
      throw new MessageHelper("Failed to get access token");
   }

   private Helper2 method12(String var1, boolean var2) throws MessageHelper {
      String var27;
      if (var2) {
         var27 = "d=";
      } else {
         var27 = "";
      }

      String var70 = var27;
      String var44 = "{\"Properties\":{\"AuthMethod\":\"RPS\",\"SiteName\":\"user.auth.xboxlive.com\",\"RpsTicket\":\""
         + var70
         + var1
         + "\"},\"RelyingParty\":\"http://auth.xboxlive.com\",\"TokenType\":\"JWT\"}";
      ContentType var56 = ContentType.APPLICATION_JSON;
      String var9 = this.method16("https://user.auth.xboxlive.com/user/authenticate", var44, var56);
      if (var9 != null) {
         if (!var9.isEmpty()) {
            JsonObject var10 = JsonParser.parseString(var9).getAsJsonObject();
            Helper2 var22 = new Helper2();
            Helper2 var11 = var22;
            Helper2 var23 = var11;
            String var33 = var10.get("Token").getAsString();
            var23.setValue31(var33);
            Helper2 var24 = var11;
            String var42 = var10.get("DisplayClaims").getAsJsonObject().get("xui").getAsJsonArray().get(0).getAsJsonObject().get("uhs").getAsString();
            var24.setValue33(var42);
            return var11;
         } else {
            String var72 = "Failed to authenticate with Xbox Live account";
            MessageHelper var71 = new MessageHelper(var72);
            throw var71;
         }
      } else {
         String var55 = "Failed to authenticate with Xbox Live account";
         MessageHelper var26 = new MessageHelper(var55);
         throw var26;
      }
   }

   private void setValue13(Helper2 var1) throws MessageHelper {
      String var31 = "{\"Properties\":{\"SandboxId\":\"RETAIL\",\"UserTokens\":[\""
         + var1.getString30()
         + "\"]},\"RelyingParty\":\"rp://api.minecraftservices.com/\",\"TokenType\":\"JWT\"}";
      ContentType var39 = ContentType.APPLICATION_JSON;
      String var9 = this.method16("https://xsts.auth.xboxlive.com/xsts/authorize", var31, var39);
      if (var9 != null && !var9.isEmpty()) {
         JsonObject var10 = JsonParser.parseString(var9).getAsJsonObject();
         if (var10.has("XErr")) {
            String var36 = "Xbox Live Error: " + var10.get("XErr").getAsString();
            MessageHelper var23 = new MessageHelper(var36);
            throw var23;
         }

         String var30 = var10.get("Token").getAsString();
         var1.setValue31(var30);
      }
   }

   private String method14(Helper2 var1) throws MessageHelper {
      try {
         String var11 = var1.getString32();
         String var32 = var1.getString30();
         String var41 = "{\"ensureLegacyEnabled\":true,\"identityToken\":\"XBL3.0 x=" + var11 + ";" + var32 + "\"}";
         ContentType var48 = ContentType.APPLICATION_JSON;
         String var9 = this.method16("https://api.minecraftservices.com/authentication/login_with_xbox", var41, var48);
         if (var9 != null && !var9.isEmpty()) {
            JsonObject var10 = JsonParser.parseString(var9).getAsJsonObject();
            if (var10.has("errorMessage")) {
               String var47 = var10.get("errorMessage").getAsString();
               MessageHelper var31 = new MessageHelper(var47);
               throw var31;
            }

            if (var10.has("access_token")) {
               return var10.get("access_token").getAsString();
            }
         }
      } catch (JsonSyntaxException var49) {
         var49.printStackTrace();
      }

      return null;
   }

   private Data method15(String token) throws MessageHelper {
      HttpGet get = new HttpGet("https://api.minecraftservices.com/minecraft/profile");
      get.setHeader("Accept", ContentType.APPLICATION_JSON.getMimeType());
      get.setHeader("Authorization", "Bearer " + token);
      try (CloseableHttpResponse response = CLOSEABLEHTTPCLIENT.execute(get)) {
         if (response.getStatusLine().getStatusCode() != 200) {
            throw new MessageHelper("Failed to fetch MC profile: Status code != 200, sc=" + response.getStatusLine().getStatusCode());
         }
         JsonObject json = JsonParser.parseString(EntityUtils.toString(response.getEntity())).getAsJsonObject();
         if (json.has("error")) {
            throw new MessageHelper("Failed to fetch MC profile: " + json.get("error").getAsString() + " -> " + json.get("errorMessage").getAsString());
         }
         return new Data(json.get("name").getAsString(), json.get("id").getAsString());
      } catch (IOException ex) {
         throw new MessageHelper(ex.getMessage());
      }
   }

   private String method16(String url, String payload, ContentType contentType) {
      HttpPost post = new HttpPost(url);
      post.setHeader("Content-Type", contentType.getMimeType());
      post.setHeader("Accept", "application/json");
      post.setEntity(new StringEntity(payload, ContentType.create(contentType.getMimeType(), Charset.defaultCharset())));
      try (CloseableHttpResponse response = CLOSEABLEHTTPCLIENT.execute(post)) {
         return EntityUtils.toString(response.getEntity());
      } catch (IOException ex) {
         Hachimi.error("Failed to make POST request to {}", url);
         ex.printStackTrace();
         return null;
      }
   }

   private void method17(String var1, HttpExchange var2) throws IOException {
      Charset var4 = StandardCharsets.UTF_8;
      byte[] var7 = var1.getBytes(var4);
      long var18 = var1.length();
      var2.sendResponseHeaders(200, var18);
      OutputStream var8 = var2.getResponseBody();
      OutputStream var13 = var8;
      byte[] var16 = var7;
      int var21 = var7.length;
      var13.write(var16, 0, var21);
      var8.close();
   }

   private String method18(String[][] var1) {
      StringJoiner var2 = new StringJoiner("&");
      StringJoiner var6 = var2;
      int var8 = var1.length;
      int var9 = 0;

      while (true) {
         int var15 = var9;
         int var22 = var8;
         if (var15 >= var22) {
            return var6.toString();
         }

         int var23 = var9;
         String[] var10 = var1[var23];
         StringJoiner var20 = var6;
         String var25 = var10[0];
         String var30 = var10[1];
         String var26 = var25 + "=" + var30;
         StringJoiner var21 = var20.add(var26);
         var9++;
      }
   }

   private Map<String, String> method19(String var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      LinkedHashMap var5 = var2;
      String[] var6 = var1.split("&");
      int var7 = var6.length;
      int var8 = 0;

      while (true) {
         int var16 = var8;
         int var26 = var7;
         if (var16 >= var26) {
            return var5;
         }

         String[] var18 = var6;
         int var27 = var8;
         String[] var10 = var18[var27].split("=");
         LinkedHashMap var22 = var5;
         String var31 = var10[0];
         String var37;
         if (var10.length == 1) {
            var37 = null;
         } else {
            var37 = var10[1];
         }

         Object var23 = var22.put(var31, var37);
         var8++;
      }
   }

   private Data2 getData220() {
      try {
         byte[] var4 = new byte[32];
         SecureRandom var11 = new SecureRandom();
         byte[] var29 = var4;
         var11.nextBytes(var29);
         Encoder var13 = Base64.getUrlEncoder().withoutPadding();
         byte[] var30 = var4;
         String var5 = var13.encodeToString(var30);
         String var15 = var5;
         Charset var31 = StandardCharsets.US_ASCII;
         byte[] var6 = var15.getBytes(var31);
         MessageDigest var7 = MessageDigest.getInstance("SHA-256");
         MessageDigest var20 = var7;
         byte[] var33 = var6;
         int var37 = var6.length;
         var20.update(var33, 0, var37);
         byte[] var8 = var7.digest();
         Encoder var24 = Base64.getUrlEncoder().withoutPadding();
         byte[] var34 = var8;
         String var9 = var24.encodeToString(var34);
         String var36 = var9;
         String var38 = var5;
         return new Data2(var36, var38);
      } catch (Exception var40) {
         return null;
      }
   }

   public void setValue21(String var1) {
      this.string = var1;
   }

   public String getString22() {
      return this.string;
   }

   static {
      HttpClientBuilder var12 = HttpClientBuilder.create();
      LaxRedirectStrategy var24 = new LaxRedirectStrategy();
      CLOSEABLEHTTPCLIENT = var12.setRedirectStrategy(var24).disableAuthCaching().disableCookieManagement().disableDefaultUserAgent().build();
   }
}
