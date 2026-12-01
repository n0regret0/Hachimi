package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.module.SpeedMine;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;

public class Helper41 {
   private final int intVal;
   private final BlockPos blockPos;
   private long longVal;
   private float floatVal;
   private boolean flag;

   public Helper41(int var1, BlockPos var2) {
      this.intVal = var1;
      this.blockPos = var2;
   }

   public void execute700() {
      if (this.flag) {
         float var8 = this.floatVal;
         SpeedMine var2 = SpeedMine.getSpeedMineModule1560();
         ClientWorld var11 = Interface30.MINECRAFTCLIENT.world;
         BlockPos var13 = this.blockPos;
         BlockState var12 = var11.getBlockState(var13);
         ClientWorld var15 = Interface30.MINECRAFTCLIENT.world;
         BlockPos var16 = this.blockPos;
         float var10 = var2.method1581(var12, var15, var16);
         float var9 = var8 + var10;
         this.floatVal = var9;
      }
   }

   public void execute701() {
      this.flag = true;
      long var4 = System.currentTimeMillis();
      this.longVal = var4;
   }

   public BlockPos getBlockPos702() {
      return this.blockPos;
   }

   public float method703() {
      return Math.min(this.floatVal, 1.0F);
   }

   public int method704() {
      return this.intVal;
   }

   public long method705() {
      return this.longVal;
   }
}
