package net.hachimi.client.impl.event;

import com.mojang.authlib.GameProfile;
import net.hachimi.client.api.Interface25;
import net.hachimi.eventbus.event.Event;

public class PlayerListEntryInitEvent extends Event {
   private final GameProfile gameProfile;
   private final Interface25 interface25;

   public PlayerListEntryInitEvent(GameProfile var1, Interface25 var2) {
      this.gameProfile = var1;
      this.interface25 = var2;
   }

   public Interface25 getInterface25414() {
      return this.interface25;
   }

   public GameProfile getGameProfile408() {
      return this.gameProfile;
   }
}
