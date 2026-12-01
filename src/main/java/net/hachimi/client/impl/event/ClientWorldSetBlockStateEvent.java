package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

@Cancelable
public class ClientWorldSetBlockStateEvent extends Event {
   private final int intVal;
   private final BlockPos blockPos;
   private final BlockState blockState;

   public ClientWorldSetBlockStateEvent(int var1, BlockPos var2, BlockState var3) {
      this.intVal = var1;
      this.blockPos = var2;
      this.blockState = var3;
   }

   public int method76() {
      return this.intVal;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public BlockState getBlockState377() {
      return this.blockState;
   }
}
