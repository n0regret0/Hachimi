package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;

@Cancelable
public class EntityChangeLookDirectionEvent extends Event {
   private final Entity entity;
   private final double doubleVal;
   private final double doubleVal1;

   public EntityChangeLookDirectionEvent(Entity var1, double var2, double var4) {
      this.entity = var1;
      this.doubleVal = var2;
      this.doubleVal1 = var4;
   }

   public Entity getEntity350() {
      return this.entity;
   }

   public double method138() {
      return this.doubleVal;
   }

   public double method139() {
      return this.doubleVal1;
   }
}
