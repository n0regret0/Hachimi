package net.hachimi.client.impl.event;

import java.util.UUID;
import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.text.Text;

@Cancelable
public class PlayerListHudGetPlayerNameEvent extends Event {
   private Text text;
   private final UUID uUID;

   public PlayerListHudGetPlayerNameEvent(Text var1, UUID var2) {
      this.text = var1;
      this.uUID = var2;
   }

   public void setValue390(Text var1) {
      this.text = var1;
   }

   public Text getText391() {
      return this.text;
   }

   public UUID getUUID395() {
      return this.uUID;
   }
}
