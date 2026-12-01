package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;

@Cancelable
public class BlockCollisionSpliteratorGetCollisioEvent extends Event {
   private final BlockPos blockPos;
   private final BlockState blockState;
   private VoxelShape voxelShape;

   public BlockCollisionSpliteratorGetCollisioEvent(VoxelShape var1, BlockPos var2, BlockState var3) {
      this.blockPos = var2;
      this.blockState = var3;
      this.voxelShape = var1;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public BlockState getBlockState377() {
      return this.blockState;
   }

   public Block getBlock357() {
      return this.blockState.getBlock();
   }

   public VoxelShape getVoxelShape431() {
      return this.voxelShape;
   }

   public void setValue432(VoxelShape var1) {
      this.voxelShape = var1;
   }
}
