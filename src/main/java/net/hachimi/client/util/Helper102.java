package net.hachimi.client.util;

import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

public class Helper102 implements Interface30 {
   private final CloseableHttpClient closeableHttpClient;
   private final Map<String, Identifier> map;
   private final Set<String> set;

   public Helper102() {
      this.closeableHttpClient = HttpClients.createDefault();
      this.map = new ConcurrentHashMap<>();
      this.set = new HashSet<>();
   }

   public void method1932(String string, String string2, boolean bl) {
      if (this.set.add(string)) {
         if (this.map.containsKey(string)) {
            return;
         }
         Hachimi.EXECUTOR.execute(() -> {
            HttpGet httpGet = new HttpGet(string2);
            try (CloseableHttpResponse closeableHttpResponse = this.closeableHttpClient.execute(httpGet)) {
               NativeImage nativeImage = NativeImage.read(closeableHttpResponse.getEntity().getContent());
               TextureManager textureManager = MINECRAFTCLIENT.getTextureManager();
               NativeImageBackedTexture nativeImageBackedTexture = new NativeImageBackedTexture(nativeImage);
               Identifier identifier = textureManager.registerDynamicTexture(string, nativeImageBackedTexture);
               this.map.put(string, identifier);
            } catch (IOException iOException) {
               iOException.printStackTrace();
               if (bl) {
                  this.set.remove(string);
               }
            }
         });
      }
   }

   public void setValue55(String string) {
      Identifier identifier = this.map.get(string);
      if (identifier != null) {
         MINECRAFTCLIENT.getTextureManager().destroyTexture(identifier);
         this.map.remove(string);
      }
   }

   public Identifier method1933(String string) {
      return this.map.get(string);
   }

   public boolean method56(String string) {
      return this.map.containsKey(string);
   }

   public boolean method58(String string) {
      return this.set.contains(string);
   }
}
