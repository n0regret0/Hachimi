package net.hachimi.client.api;

import com.google.gson.JsonObject;
import net.minecraft.client.session.Session;

public interface UsernameInterface {
   Session getSession34();

   String string();

   default JsonObject getJsonObject35() {
      JsonObject var1 = new JsonObject();
      JsonObject var4 = var1;
      JsonObject var5 = var4;
      String var10 = this.string();
      var5.addProperty("username", var10);
      return var4;
   }
}
