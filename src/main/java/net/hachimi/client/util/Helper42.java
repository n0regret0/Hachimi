package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;

public class Helper42 {
   public BlockPos blockPos;
   private final int intVal;
   public final Helper43 helper43;
   public final Helper44 helper44;
   public double doubleVal;
   public boolean flag = false;
   public boolean flag1 = false;

   public Helper42(BlockPos var1, int var2, boolean var3) {
      this.blockPos = var1;
      this.intVal = var2;
      double var22 = Math.max(Helper114.method1971(var1, var3), 50.0);
      this.doubleVal = var22;
      long var29 = (long)this.doubleVal;
      Helper43 var24 = new Helper43(var29);
      this.helper43 = var24;
      Helper44 var25 = new Helper44();
      this.helper44 = var25;
   }

   public PlayerEntity getPlayerEntity712() {
      if (Interface30.MINECRAFTCLIENT.world == null) {
         return null;
      }

      ClientWorld var8 = Interface30.MINECRAFTCLIENT.world;
      int var15 = this.intVal;
      return var8.getEntityById(var15) instanceof PlayerEntity var14 ? var14 : null;
   }

   public Entity getEntity713() {
      return this.getPlayerEntity712();
   }

   public int method714() {
      return this.intVal;
   }

   public double method715() {
      if (this.flag1) {
         return 1.0;
      }

      if (this.doubleVal <= 0.0) {
         return 0.0;
      }

      double var22 = this.helper44.method720();
      double var26 = this.doubleVal;
      double var24 = var22 / var26;
      return Math.min(1.0, var24);
   }
}
