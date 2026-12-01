package net.hachimi.client.api.model;

import java.util.Optional;
import java.util.UUID;
import net.hachimi.client.api.UsernameInterface;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.Session.AccountType;

public record Data3(String string) implements UsernameInterface {
   @Override
   public Session getSession34() {
      String var8 = this.string();
      UUID var3 = UUID.randomUUID();
      Optional var5 = Optional.empty();
      Optional var6 = Optional.empty();
      AccountType var7 = AccountType.LEGACY;
      return new Session(var8, var3, "", var5, var6, var7);
   }
}
