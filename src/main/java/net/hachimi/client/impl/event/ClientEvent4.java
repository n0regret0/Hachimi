package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.Entity;
import net.minecraft.world.event.GameEvent;

public class ClientEvent4 extends Event {
   private final GameEvent gameEvent;
   private final Entity entity;

   public ClientEvent4(GameEvent var1, Entity var2) {
      this.gameEvent = var1;
      this.entity = var2;
   }

   public GameEvent getGameEvent373() {
      return this.gameEvent;
   }

   public Entity getEntity350() {
      return this.entity;
   }
}
