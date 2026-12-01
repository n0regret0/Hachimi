package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;

@Cancelable
public class EntityGetVelocityMultiplierEvent extends Event {
   private final BlockState blockState;

   public EntityGetVelocityMultiplierEvent(BlockState var1) {
      this.blockState = var1;
   }

   public Block getBlock357() {
      return this.blockState.getBlock();
   }
}
