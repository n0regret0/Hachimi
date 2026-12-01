package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

@Cancelable
public class BlockRenderManagerRenderBlockEvent extends Event {
   private final BlockState blockState;
   private final BlockPos blockPos;

   public BlockRenderManagerRenderBlockEvent(BlockState var1, BlockPos var2) {
      this.blockState = var1;
      this.blockPos = var2;
   }

   public BlockState getBlockState377() {
      return this.blockState;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public Block getBlock357() {
      return this.blockState.getBlock();
   }
}
