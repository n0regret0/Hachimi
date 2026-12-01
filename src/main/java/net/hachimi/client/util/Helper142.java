package net.hachimi.client.util;

import net.hachimi.client.api.enums.SAFEUNSAFEEnum;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class Helper142 {
   private final SAFEUNSAFEEnum sAFEUNSAFEEnum;
   private final BlockPos blockPos;
   private final Box box;
   private final boolean flag;

   public Helper142(SAFEUNSAFEEnum var1, BlockPos var2, Box var3, boolean var4) {
      this.sAFEUNSAFEEnum = var1;
      this.blockPos = var2;
      this.box = var3;
      this.flag = var4;
   }

   public SAFEUNSAFEEnum getSAFEUNSAFEEnum2167() {
      return this.sAFEUNSAFEEnum;
   }

   public BlockPos getBlockPos2168() {
      return this.blockPos;
   }

   public Box getBox2169() {
      return this.box;
   }

   public boolean isFlag2170() {
      return this.flag;
   }
}
