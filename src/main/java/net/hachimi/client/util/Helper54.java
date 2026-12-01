package net.hachimi.client.util;

import java.util.HashSet;
import net.hachimi.client.impl.module.AutoCrystal;
import net.minecraft.util.math.BlockPos;

public class Helper54 extends HashSet<BlockPos> {
   final BlockPos blockPos;
   final AutoCrystal autoCrystalModule;

   public Helper54(AutoCrystal var1, BlockPos var2) {
      this.blockPos = var2;
      this.autoCrystalModule = var1;
      BlockPos var12 = this.blockPos.up();
      boolean var8 = this.add(var12);
   }
}
