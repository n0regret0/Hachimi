package net.hachimi.client.impl.manager;

import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.UsernameInterface;
import net.hachimi.client.api.config.ClientConfiguration;
import net.hachimi.client.api.config.file.AccountsConfigFile;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.hachimi.client.util.AccountsEncHelper;
import net.hachimi.client.util.ContentTypeHelper;
import net.minecraft.client.session.Session;

public class NormalAccountFileManager implements Interface30 {
   public static final ContentTypeHelper CONTENTTYPEHELPER;
   private final List<UsernameInterface> list;
   private AccountsConfigFile accountsConfigFile;

   public NormalAccountFileManager() {
      LinkedList var2 = new LinkedList();
      this.list = var2;
   }

   public void execute51() {
      Path var5 = Hachimi.CONFIG.getPath66();
      if (var5.resolve("accounts_enc.json").toFile().exists()) {
         System.out.println("Encrypted account file exists");
         Path var28 = var5;
         AccountsEncHelper var19 = new AccountsEncHelper(var28);
         this.accountsConfigFile = var19;
      } else {
         System.out.println("Normal account file");
         Path var30 = var5;
         AccountsConfigFile var24 = new AccountsConfigFile(var30);
         this.accountsConfigFile = var24;
      }

      ClientConfiguration var13 = Hachimi.CONFIG;
      AccountsConfigFile var21 = this.accountsConfigFile;
      var13.setValue64(var21);
   }

   public void setValue536(UsernameInterface var1) {
      boolean var5 = this.list.add(var1);
   }

   public void setValue537(UsernameInterface var1) {
      boolean var5 = this.list.remove(var1);
   }

   public void setValue538(Session var1) {
      ((MinecraftClientAccessor)(Object)MINECRAFTCLIENT).setSession(var1);
      Object[] var12 = new Object[2];
      String var14 = var1.getUsername();
      var12[0] = var14;
      UUID var16 = var1.getUuidOrNull();
      var12[1] = var16;
      Hachimi.info("Set session to {} ({})", var12);
   }

   public List<UsernameInterface> getList522() {
      return this.list;
   }

   public boolean isFlag84() {
      return this.accountsConfigFile instanceof AccountsEncHelper;
   }

   static {
      ContentTypeHelper var0 = new ContentTypeHelper();
      CONTENTTYPEHELPER = var0;
   }
}
