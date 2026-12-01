package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;

@Cancelable
public class EntityGetTeamColorValueEvent extends Event {
   private final Entity entity;
   private int intVal;

   public EntityGetTeamColorValueEvent(Entity var1) {
      this.entity = var1;
   }

   public Entity getEntity350() {
      return this.entity;
   }

   public int method76() {
      return this.intVal;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }
}
