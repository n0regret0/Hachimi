package net.hachimi.client.util;

import net.hachimi.client.api.Interface30;
import net.hachimi.client.impl.module.AntiCheat;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public abstract class Helper127 implements Interface30 {
   public static Helper127 getHelper1272081() {
      AntiCheat var2 = AntiCheat.getAntiCheatModule756();
      if (var2 != null) {
         if (!var2.isFlag84()) {
            return Helper131.HELPER131;
         }

         int[] var6 = Helper128.ARRAY;
         int var11 = var2.getVanillaNCPEnum761().ordinal();

         return switch (var6[var11]) {
            case 1 -> Helper130.HELPER130;
            case 2 -> Helper129.HELPER129;
            default -> Helper131.HELPER131;
         };
      } else {
         return Helper131.HELPER131;
      }
   }

   public Direction method931(BlockPos var1) {
      ClientPlayerEntity var7 = MINECRAFTCLIENT.player;
      ClientWorld var8 = MINECRAFTCLIENT.world;
      return this.method2083(var1, var7, var8);
   }

   public boolean method1485(BlockPos var1, Direction var2) {
      return this.method2082(var1, var2);
   }

   public boolean method2082(BlockPos var1, Direction var2) {
      ClientWorld var9 = MINECRAFTCLIENT.world;
      ClientPlayerEntity var10 = MINECRAFTCLIENT.player;
      return this.method2084(var1, var2, var9, var10);
   }

   public abstract Direction method2083(BlockPos var1, PlayerEntity var2, ClientWorld var3);

   public abstract boolean method2084(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4);

   public abstract boolean method2085(BlockPos var1, Direction var2, ClientWorld var3, PlayerEntity var4, BlockPos var5, BlockState var6);
}
