package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public class ClientEvent24 extends Event {
   private final BlockPos blockPos;
   private final BlockState blockState;

   public ClientEvent24(BlockPos var1, BlockState var2) {
      this.blockPos = var1;
      this.blockState = var2;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public BlockState getBlockState377() {
      return this.blockState;
   }
}
