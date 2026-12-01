package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;

public class GameRendererUpdateTargetedEntity1Event extends Event {
   private final float floatVal;
   private final Entity entity;

   public GameRendererUpdateTargetedEntity1Event(float var1, Entity var2) {
      this.floatVal = var1;
      this.entity = var2;
   }

   public float method137() {
      return this.floatVal;
   }

   public Entity getEntity350() {
      return this.entity;
   }
}
