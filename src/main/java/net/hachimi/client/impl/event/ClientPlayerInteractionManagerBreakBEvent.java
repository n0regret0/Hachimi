package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.BlockPos;

@Cancelable
public class ClientPlayerInteractionManagerBreakBEvent extends Event {
   private final BlockPos blockPos;

   public ClientPlayerInteractionManagerBreakBEvent(BlockPos var1) {
      this.blockPos = var1;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }
}
