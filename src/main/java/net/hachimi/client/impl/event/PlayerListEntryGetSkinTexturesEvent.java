package net.hachimi.client.impl.event;

import com.mojang.authlib.GameProfile;
import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.Identifier;

@Cancelable
public class PlayerListEntryGetSkinTexturesEvent extends Event {
   private final GameProfile gameProfile;
   private Identifier identifier;
   private boolean flag;

   public PlayerListEntryGetSkinTexturesEvent(GameProfile var1) {
      this.gameProfile = var1;
   }

   public GameProfile getGameProfile408() {
      return this.gameProfile;
   }

   public void setValue409(Identifier var1) {
      this.identifier = var1;
   }

   public Identifier getIdentifier75() {
      return this.identifier;
   }

   public void setValue85(boolean var1) {
      this.flag = var1;
   }

   public boolean isFlag84() {
      return this.flag;
   }
}
