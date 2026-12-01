package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public class ClientWorldUnloadBlockEntitiesEvent extends Event {
   private final WorldChunk worldChunk;

   public ClientWorldUnloadBlockEntitiesEvent(WorldChunk var1) {
      this.worldChunk = var1;
   }

   public boolean method438(BlockPos var1) {
      int var4 = var1.getX() >> 4;
      int var5 = var1.getZ() >> 4;
      int var11 = var4;
      int var18 = this.worldChunk.getPos().x;
      if (var11 == var18) {
         int var12 = var5;
         int var22 = this.worldChunk.getPos().z;
         if (var12 == var22) {
            return true;
         }
      }

      return false;
   }
}
