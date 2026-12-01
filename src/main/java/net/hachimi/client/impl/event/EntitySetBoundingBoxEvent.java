package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.Box;

public class EntitySetBoundingBoxEvent extends Event {
   private final Box box;

   public EntitySetBoundingBoxEvent(Box var1) {
      this.box = var1;
   }

   public Box getBox376() {
      return this.box;
   }
}
