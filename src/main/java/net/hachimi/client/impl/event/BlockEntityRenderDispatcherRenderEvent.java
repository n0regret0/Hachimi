package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;

public class BlockEntityRenderDispatcherRenderEvent extends Event {
   private final BlockEntity blockEntity;

   public BlockEntityRenderDispatcherRenderEvent(BlockEntity var1) {
      this.blockEntity = var1;
   }

   public BlockPos getBlockPos406() {
      return this.blockEntity.getPos();
   }

   public BlockEntity getBlockEntity424() {
      return this.blockEntity;
   }

   public BlockState getBlockState377() {
      return this.blockEntity.getCachedState();
   }
}
