package net.hachimi.client.api.model;

import java.awt.Color;
import net.hachimi.client.util.Helper98;
import net.minecraft.util.math.BlockPos;

public record Data21(String string, BlockPos blockPos, Color color, Helper98 helper98) {
   public String getString1334() {
      return this.string;
   }

   public BlockPos getBlockPos1335() {
      return this.blockPos;
   }
}
