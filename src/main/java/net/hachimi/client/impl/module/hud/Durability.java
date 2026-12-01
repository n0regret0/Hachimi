package net.hachimi.client.impl.module.hud;

import net.hachimi.client.api.module.InfoHud;

public class Durability extends InfoHud {
   private static final String a = "Durability §f";

   public Durability() {
      super("Durability", "");
   }

   @Override
   public void execute59() {
      int var4 = MINECRAFTCLIENT.player.getMainHandStack().getMaxDamage();
      int var5 = MINECRAFTCLIENT.player.getMainHandStack().getDamage();
      int var2 = var4;
      int var3 = var5;
      String var16 = a + (var2 - var3);
      this.string14 = var16;
      super.execute59();
   }
}
