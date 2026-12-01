package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.block.BlockState;

@Cancelable
public class EntitySlowMovementEvent extends Event {
   private final BlockState blockState;
   private float floatVal = 1.0F;

   public EntitySlowMovementEvent(BlockState var1) {
      this.blockState = var1;
   }

   public BlockState getBlockState377() {
      return this.blockState;
   }

   public float method137() {
      return this.floatVal;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }
}
