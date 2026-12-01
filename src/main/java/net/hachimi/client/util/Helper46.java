package net.hachimi.client.util;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.api.enums.COMBATMISCEnum;
import net.hachimi.client.api.model.Data8;
import net.hachimi.client.impl.module.SpeedMine;
import net.hachimi.client.impl.module.StrictDirection;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;

public class Helper46 extends StrictDirection implements Interface30 {
   protected static final BlockState BLOCKSTATE = Blocks.OBSIDIAN.getDefaultState();
   private static final List<Block> LIST;
   private static final double DOUBLEVAL = 16.0;

   public Helper46(String var1, String var2, COMBATMISCEnum var3) {
      super(var1, var2, var3);
   }

   public Helper46(String var1, String var2, COMBATMISCEnum var3, int var4) {
      super(var1, var2, var3, var4);
   }

   protected boolean method438(BlockPos var1) {
      SpeedMine var6 = SpeedMine.getSpeedMineModule1560();
      if (var6 == null || !var6.isFlag84()) {
         return false;
      }

      if (!var6.method708(var1)) {
         return false;
      }

      if (MINECRAFTCLIENT != null && MINECRAFTCLIENT.player != null) {
         if (MINECRAFTCLIENT.world == null) {
            return true;
         }

         for (PlayerEntity var8 : MINECRAFTCLIENT.world.getPlayers()) {
            PlayerEntity var30 = var8;
            ClientPlayerEntity var38 = MINECRAFTCLIENT.player;
            if (var30 != var38) {
               PlayerEntity var31 = var8;
               ClientPlayerEntity var40 = MINECRAFTCLIENT.player;
               if (var31.squaredDistanceTo(var40) <= 16.0) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   protected Data8 getData8754() {
      HashSet<Data8> var1 = new HashSet<>();
      HashSet<Data8> var4 = var1;

      for (Block var55 : LIST) {
         Block var51 = var55;
         int var56 = this.method749(var51);
         if (var56 != -1) {
            HashSet<Data8> var43 = var4;
            Block var2 = var55;
            int var3 = var56;
            Data8 var53 = new Data8(var2, var3);
            boolean var44 = var43.add(var53);
         }
      }

      Optional var15 = var4.stream().filter(var0 -> {
         Block var3x = var0.block();
         Block var2x = Blocks.OBSIDIAN;
         boolean var4x;
         if (var3x == var2x) {
            var4x = true;
         } else {
            var4x = false;
         }

         return var4x;
      }).findFirst();
      Object var46 = null;
      Data8 var54 = (Data8)var15.orElse(var46);
      if (var54 != null) {
         return var54;
      }

      Optional var23 = var4.stream().filter(var0 -> {
         Block var3x = var0.block();
         Block var2x = Blocks.CRYING_OBSIDIAN;
         boolean var4x;
         if (var3x == var2x) {
            var4x = true;
         } else {
            var4x = false;
         }

         return var4x;
      }).findFirst();
      Object var48 = null;
      Data8 var6 = (Data8)var23.orElse(var48);
      if (var6 != null) {
         return var6;
      }

      Optional var30 = var4.stream().filter(var0 -> {
         Block var3x = var0.block();
         Block var2x = Blocks.ENDER_CHEST;
         boolean var4x;
         if (var3x == var2x) {
            var4x = true;
         } else {
            var4x = false;
         }

         return var4x;
      }).findFirst();
      Object var50 = null;
      Data8 var7 = (Data8)var30.orElse(var50);
      return var7 != null ? var7 : null;
   }

   static {
      Helper47 var2 = new Helper47();
      LIST = var2;
   }
}
