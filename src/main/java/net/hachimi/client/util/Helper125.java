package net.hachimi.client.util;

import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Set;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;

public class Helper125 implements Interface30 {
   private static final Set<Block> SET;
   private static final Set<Block> SET1;

   public static boolean method438(BlockPos var0) {
      return MINECRAFTCLIENT.world == null ? false : method1212(MINECRAFTCLIENT.world.getBlockState(var0).getBlock());
   }

   public static boolean method1212(Block var0) {
      boolean var4;
      if (!SET1.contains(var0)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public static boolean method603(BlockPos var0) {
      return MINECRAFTCLIENT.world == null ? false : method1532(MINECRAFTCLIENT.world.getBlockState(var0).getBlock());
   }

   public static boolean method1532(Block var0) {
      return SET1.contains(var0);
   }

   public static boolean method696(BlockPos var0) {
      return MINECRAFTCLIENT.world == null ? false : method2066(MINECRAFTCLIENT.world.getBlockState(var0).getBlock());
   }

   public static boolean method940(BlockState var0) {
      return method2066(var0.getBlock());
   }

   public static boolean method2066(Block var0) {
      return SET.contains(var0);
   }

   static {
      Block var1 = Blocks.OBSIDIAN;
      Block var2 = Blocks.ANVIL;
      Block var3 = Blocks.ENCHANTING_TABLE;
      Block var4 = Blocks.ENDER_CHEST;
      Block var5 = Blocks.BEACON;
      Set var7 = Set.of(var1, var2, var3, var4, var5);
      ReferenceOpenHashSet var0 = new ReferenceOpenHashSet(var7);
      SET = var0;
      Block var8 = Blocks.BEDROCK;
      Block var10 = Blocks.COMMAND_BLOCK;
      Block var11 = Blocks.CHAIN_COMMAND_BLOCK;
      Block var12 = Blocks.END_PORTAL_FRAME;
      Block var13 = Blocks.BARRIER;
      Set var9 = Set.of(var8, var10, var11, var12, var13);
      ReferenceOpenHashSet var6 = new ReferenceOpenHashSet(var9);
      SET1 = var6;
   }
}
