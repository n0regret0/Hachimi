package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

@Cancelable
public class AbstractBlockAbstractBlockStateOnGetEvent extends Event {
   private final BlockPos blockPos;
   private VoxelShape voxelShape;

   public AbstractBlockAbstractBlockStateOnGetEvent(BlockPos var1, VoxelShape var2) {
      this.blockPos = var1;
      this.voxelShape = var2;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public VoxelShape getVoxelShape431() {
      return this.voxelShape;
   }

   public void setValue432(VoxelShape var1) {
      this.voxelShape = var1;
      this.cancel();
   }

   public void execute51() {
      VoxelShape var2 = VoxelShapes.empty();
      this.setValue432(var2);
   }
}
