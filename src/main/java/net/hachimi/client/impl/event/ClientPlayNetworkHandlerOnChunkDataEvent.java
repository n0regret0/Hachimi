package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.world.chunk.Chunk;

public class ClientPlayNetworkHandlerOnChunkDataEvent extends Event {
   private final Chunk chunk;

   public ClientPlayNetworkHandlerOnChunkDataEvent(Chunk var1) {
      this.chunk = var1;
   }

   public Chunk getChunk434() {
      return this.chunk;
   }
}
