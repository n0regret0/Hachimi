package net.hachimi.client.api.model;

import net.minecraft.util.math.BlockPos;

public record Data12(BlockPos z, long y) {
   public BlockPos getBlockPos976() {
      return this.z;
   }

   public long method977() {
      return this.y;
   }
}
