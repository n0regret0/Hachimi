package net.hachimi.client.impl.event;

import net.hachimi.client.api.config.Config;
import net.hachimi.eventbus.event.StageEvent;

public class BlockListConfigAddEvent extends StageEvent {
   private final Config<?> config;

   public BlockListConfigAddEvent(Config<?> var1) {
      this.config = var1;
   }

   public Config<?> getConfig97() {
      return this.config;
   }
}
