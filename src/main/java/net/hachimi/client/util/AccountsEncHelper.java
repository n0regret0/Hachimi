package net.hachimi.client.util;

import java.nio.file.Path;
import net.hachimi.client.api.config.file.AccountsConfigFile;

public class AccountsEncHelper extends AccountsConfigFile {
   private String string1;

   public AccountsEncHelper(Path var1) {
      super(var1, "accounts_enc");
   }

   @Override
   public void save() {
   }

   @Override
   public void load() {
   }

   public void setValue5(String var1) {
      this.string1 = var1;
   }
}
