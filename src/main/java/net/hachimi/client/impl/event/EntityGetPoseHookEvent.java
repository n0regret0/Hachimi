package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;

@Cancelable
public class EntityGetPoseHookEvent extends Event {
   private final Entity entity;

   public EntityGetPoseHookEvent(Entity var1) {
      this.entity = var1;
   }

   public Entity getEntity350() {
      return this.entity;
   }
}
