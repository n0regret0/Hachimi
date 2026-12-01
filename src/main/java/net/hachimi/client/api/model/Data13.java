package net.hachimi.client.api.model;

import net.hachimi.client.util.Helper126;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public record Data13(Entity x, BlockPos w, Helper126 v, boolean u, double t, double s) {
   public BlockPos getBlockPos997() {
      return this.w;
   }
}
