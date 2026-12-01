package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;

@Cancelable
public class EntityPushAwayFromEvent extends Event {
   private final Entity entity;
   private final Entity entity1;

   public EntityPushAwayFromEvent(Entity var1, Entity var2) {
      this.entity = var1;
      this.entity1 = var2;
   }

   public Entity getEntity350() {
      return this.entity;
   }

   public Entity getEntity384() {
      return this.entity1;
   }
}
