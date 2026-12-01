package net.hachimi.client.util;

import java.util.List;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockCollisionSpliterator;
import net.minecraft.world.World;

public class Helper138 implements Interface30 {
   public static boolean method438(BlockPos var0) {
      if (!MINECRAFTCLIENT.world.isAir(var0)) {
         return false;
      }

      ClientWorld var9 = MINECRAFTCLIENT.world;
      BlockPos var23 = var0.add(0, -1, 0);
      if (var9.isAir(var23)) {
         return false;
      }

      ClientWorld var13 = MINECRAFTCLIENT.world;
      BlockPos var25 = var0.add(0, 1, 0);
      if (!var13.isAir(var25)) {
         return false;
      }

      ClientWorld var17 = MINECRAFTCLIENT.world;
      BlockPos var27 = var0.add(0, 2, 0);
      return var17.isAir(var27);
   }

   public static boolean method897(double var0, double var2) {
      ClientChunkManager var9 = MINECRAFTCLIENT.world.getChunkManager();
      if (var9 == null) {
         return false;
      }

      ClientChunkManager var13 = var9;
      int var16 = ChunkSectionPos.getSectionCoord(var0);
      int var17 = ChunkSectionPos.getSectionCoord(var2);
      return var13.isChunkLoaded(var16, var17);
   }

   public static boolean method922(Entity var0, Box var1) {
      ClientWorld var17 = MINECRAFTCLIENT.world;
      BlockCollisionSpliterator var2 = new BlockCollisionSpliterator<>(var17, var0, var1, false, (var0x, var1x) -> var1x);
      BlockCollisionSpliterator var8 = var2;

      while (var8.hasNext()) {
         if (!((VoxelShape)var8.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static boolean method180(Box var0) {
      return method2143(var0);
   }

   public static boolean method2143(Box var0) {
      boolean var3;
      if (method2144(var0) == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static Entity method2144(Box var0) {
      for (Entity var3 : method1202(var0)) {
         if (!var3.isRemoved() && var3.intersectionChecked) {
            return var3;
         }
      }

      return null;
   }

   public static List<Entity> method1202(Box var0) {
      ClientWorld var5 = MINECRAFTCLIENT.world;
      Object var2 = null;
      return var5.getOtherEntities((Entity)var2, var0, Helper138::method576);
   }

   public static boolean method603(BlockPos var0) {
      Block var3 = Blocks.OBSIDIAN;
      return method2145(var0, true, var3);
   }

   public static boolean method696(BlockPos var0) {
      return method603(var0);
   }

   public static boolean method2145(BlockPos var0, boolean var1, Block var2) {
      if (var0 == null) {
         return false;
      } else if (!World.isValid(var0)) {
         return false;
      } else if (!MINECRAFTCLIENT.world.getBlockState(var0).isReplaceable()) {
         return false;
      } else if (var1) {
         BlockState var7 = var2.getDefaultState();
         ClientWorld var20 = MINECRAFTCLIENT.world;
         BlockState var25 = var7;
         ShapeContext var6 = ShapeContext.absent();
         return var20.canPlace(var25, var0, var6);
      } else {
         return true;
      }
   }

   public static boolean method708(BlockPos var0) {
      Block var3 = Blocks.AIR;
      return method2145(var0, false, var3);
   }

   public static boolean method576(Entity var0) {
      boolean var5;
      if (!var0.isSpectator() && !(var0 instanceof EndCrystalEntity)) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   public static boolean method2146(Entity var0, Box var1) {
      return method922(var0, var1);
   }

   public static boolean method711(BlockPos var0) {
      return method696(var0);
   }
}
