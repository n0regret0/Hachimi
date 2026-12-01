package net.hachimi.client.util;


import net.hachimi.client.impl.manager.NormalAccountFileManager;
import net.hachimi.client.util.ContentTypeHelper;
import net.hachimi.client.util.MessageHelper;
import com.google.gson.JsonObject;
import net.hachimi.client.api.UsernameInterface;
import net.minecraft.client.session.Session;

public class TokenHelper implements UsernameInterface {
   private final String string;
   private final String string1;
   private String string2;
   private String string3;

   public TokenHelper(String var1) {
      this((String)null, (String)null);
      if (var1 != null && !var1.isEmpty()) {
         this.string2 = var1;
      } else {
         RuntimeException var11 = new RuntimeException("Access token should not be null");
         throw var11;
      }
   }

   public TokenHelper(String var1, String var2) {
      this.string = var1;
      this.string1 = var2;
   }

   @Override
   public Session getSession34() {
      Session session = null;
      try {
         if (this.string != null && this.string1 != null) {
            try {
               session = NormalAccountFileManager.CONTENTTYPEHELPER.method6(this.string, this.string1);
               if (session != null) {
                  NormalAccountFileManager.CONTENTTYPEHELPER.setValue21("");
                  this.string3 = session.getUsername();
                  return session;
               }
               return null;
            } catch (MessageHelper messageHelper) {
               NormalAccountFileManager.CONTENTTYPEHELPER.setValue21(messageHelper.getMessage());
               return null;
            }
         }
         if (this.string2 != null) {
            if (this.string2.startsWith("M.")) {
               this.string2 = NormalAccountFileManager.CONTENTTYPEHELPER.method9(this.string2);
            }
            session = NormalAccountFileManager.CONTENTTYPEHELPER.method8(this.string2, true);
         }
         if (session != null) {
            NormalAccountFileManager.CONTENTTYPEHELPER.setValue21("");
            this.string3 = session.getUsername();
            return session;
         }
         return null;
      } catch (MessageHelper messageHelper) {
         messageHelper.printStackTrace();
         NormalAccountFileManager.CONTENTTYPEHELPER.setValue21(messageHelper.getMessage());
         return null;
      }
   }

   @Override
   public JsonObject getJsonObject35() {
      JsonObject var6 = UsernameInterface.super.getJsonObject35();
      if (this.string2 != null) {
         JsonObject var10 = var6;
         String var25 = this.string2;
         var10.addProperty("token", var25);
      } else {
         if (this.string == null) {
            String var35 = "Email/Password & Access token is null for a MSA?";
            RuntimeException var34 = new RuntimeException(var35);
            throw var34;
         }

         if (this.string1 == null) {
            String var33 = "Email/Password & Access token is null for a MSA?";
            RuntimeException var18 = new RuntimeException(var33);
            throw var18;
         }

         JsonObject var16 = var6;
         String var28 = this.string;
         var16.addProperty("email", var28);
         JsonObject var17 = var6;
         String var31 = this.string1;
         var17.addProperty("password", var31);
      }

      return var6;
   }

   public String getString36() {
      return this.string;
   }

   public String getString37() {
      return this.string1;
   }

   @Override
   public String string() {
      return this.string3 != null ? this.string3 : this.string;
   }

   public String getString38() {
      return this.string3;
   }

   public void setValue39(String var1) {
      this.string3 = var1;
   }

   public String getString40() {
      return this.string2;
   }
}
