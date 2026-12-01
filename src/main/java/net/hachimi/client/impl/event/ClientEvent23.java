package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.util.math.ChunkPos;

public class ClientEvent23 extends StageEvent {
   private final ChunkPos chunkPos;

   public ClientEvent23(ChunkPos var1) {
      this.chunkPos = var1;
   }

   public ChunkPos getChunkPos433() {
      return this.chunkPos;
   }
}
