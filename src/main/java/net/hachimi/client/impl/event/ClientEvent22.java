package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

@Cancelable
public class ClientEvent22 extends StageEvent {
   private final BlockPos blockPos;
   private final Direction direction;

   public ClientEvent22(BlockPos var1, Direction var2) {
      this.blockPos = var1;
      this.direction = var2;
   }

   public BlockPos getBlockPos406() {
      return this.blockPos;
   }

   public Direction getDirection407() {
      return this.direction;
   }
}
