package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;

public class ClientWorldAddEntityEvent extends Event {
   private final Entity entity;

   public ClientWorldAddEntityEvent(Entity var1) {
      this.entity = var1;
   }

   public Entity getEntity350() {
      return this.entity;
   }
}
