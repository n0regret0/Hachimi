package net.hachimi.client.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.WorldChunk;

public class Helper134 implements Interface30 {
   public static List<BlockEntity> getList522() {
      ArrayList var0 = new ArrayList();
      ArrayList var1 = var0;

      for (WorldChunk var3 : getList2103()) {
         ArrayList var11 = var1;
         Collection var16 = var3.getBlockEntities().values();
         boolean var12 = var11.addAll(var16);
      }

      return var1;
   }

   public static List<WorldChunk> getList2103() {
      ArrayList var0 = new ArrayList();
      ArrayList var3 = var0;
      int var4 = MINECRAFTCLIENT.options.getViewDistance().getValue();
      int var5 = -var4;

      while (true) {
         int var16 = var5;
         int var28 = var4;
         if (var16 > var28) {
            return var3;
         }

         int var6 = -var4;

         while (true) {
            int var19 = var6;
            int var29 = var4;
            if (var19 > var29) {
               var5++;
               break;
            }

            ClientChunkManager var22 = MINECRAFTCLIENT.world.getChunkManager();
            int var35 = (int)MINECRAFTCLIENT.player.getX() / 16;
            int var38 = var5;
            int var36 = var35 + var38;
            int var44 = (int)MINECRAFTCLIENT.player.getZ() / 16;
            int var46 = var6;
            int var45 = var44 + var46;
            WorldChunk var7 = var22.getWorldChunk(var36, var45);
            if (var7 != null) {
               ArrayList var25 = var3;
               WorldChunk var37 = var7;
               boolean var26 = var25.add(var37);
            }

            var6++;
         }
      }
   }

   public static boolean method438(BlockPos var0) {
      if (MINECRAFTCLIENT.world.isAir(var0)) {
         ClientWorld var9 = MINECRAFTCLIENT.world;
         BlockPos var19 = var0.add(0, -1, 0);
         if (!var9.isAir(var19)) {
            ClientWorld var12 = MINECRAFTCLIENT.world;
            BlockPos var21 = var0.add(0, 1, 0);
            if (var12.isAir(var21)) {
               ClientWorld var15 = MINECRAFTCLIENT.world;
               BlockPos var23 = var0.add(0, 2, 0);
               boolean var17;
               if (var15.isAir(var23)) {
                  var17 = true;
               } else {
                  var17 = false;
               }

               return var17;
            }
         }
      }

      return false;
   }

   public static boolean method897(double var0, double var2) {
      ClientChunkManager var9 = MINECRAFTCLIENT.world.getChunkManager();
      if (var9 != null) {
         ClientChunkManager var14 = var9;
         int var16 = ChunkSectionPos.getSectionCoord(var0);
         int var17 = ChunkSectionPos.getSectionCoord(var2);
         return var14.isChunkLoaded(var16, var17);
      } else {
         return false;
      }
   }
}
