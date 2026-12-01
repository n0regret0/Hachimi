package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.module.InfoHud;

public class ServerBrand extends InfoHud {
   private static final String a = "Brand §f";

   public ServerBrand() {
      super("ServerBrand", "");
   }

   @Override
   public void execute59() {
      String var7 = a + MINECRAFTCLIENT.player.networkHandler.getBrand();
      this.string14 = var7;
      super.execute59();
   }
}
