package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.option.Perspective;

public class GameOptionsSetPerspectiveEvent extends Event {
   private final Perspective perspective;

   public GameOptionsSetPerspectiveEvent(Perspective var1) {
      this.perspective = var1;
   }

   public Perspective getPerspective419() {
      return this.perspective;
   }
}
