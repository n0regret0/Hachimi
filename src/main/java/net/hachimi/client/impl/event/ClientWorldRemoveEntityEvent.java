package net.hachimi.client.impl.event;

import net.hachimi.client.api.Interface30;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;

public class ClientWorldRemoveEntityEvent extends Event implements Interface30 {
   private final Entity entity;
   private final RemovalReason entity_RemovalReason;

   public ClientWorldRemoveEntityEvent(Entity var1, RemovalReason var2) {
      this.entity = var1;
      this.entity_RemovalReason = var2;
   }

   public Entity getEntity350() {
      return this.entity;
   }

   public RemovalReason getEntity$RemovalReason437() {
      return this.entity_RemovalReason;
   }
}
