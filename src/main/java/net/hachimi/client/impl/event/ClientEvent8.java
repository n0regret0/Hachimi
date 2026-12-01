package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.world.TeleportTarget;

@Cancelable
public class ClientEvent8 extends Event {
   private final TeleportTarget teleportTarget;

   public ClientEvent8(TeleportTarget var1) {
      this.teleportTarget = var1;
   }

   public TeleportTarget getTeleportTarget385() {
      return this.teleportTarget;
   }
}
