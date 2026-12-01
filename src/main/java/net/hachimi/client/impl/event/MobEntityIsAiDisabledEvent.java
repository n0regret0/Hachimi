package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.passive.PigEntity;

@Cancelable
public class MobEntityIsAiDisabledEvent extends Event {
   private final PigEntity pigEntity;

   public MobEntityIsAiDisabledEvent(PigEntity var1) {
      this.pigEntity = var1;
   }

   public PigEntity getPigEntity382() {
      return this.pigEntity;
   }
}
