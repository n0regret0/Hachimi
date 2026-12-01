package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

@Cancelable
public class ClientPlayerInteractionManagerAttackEvent extends Event {
   private final BlockPos blockPos;
   private final BlockState blockState;
   private final Direction direction;

   public ClientPlayerInteractionManagerAttackEvent(BlockPos var1, BlockState var2, Direction var3) {
      this.blockPos = var1;
      this.blockState = var2;
      this.direction = var3;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public BlockState getBlockState377() {
      return this.blockState;
   }

   public Direction getDirection407() {
      return this.direction;
   }
}
