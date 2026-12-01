package net.hachimi.client.util;

import java.util.Set;
import net.hachimi.client.api.Interface30;
import net.minecraft.block.AbstractPressurePlateBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CartographyTableBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.GrindstoneBlock;
import net.minecraft.block.LoomBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Helper133 implements Interface30 {
   private static final Set<Block> SET;

   public static boolean method940(BlockState var0) {
      return method1212(var0.getBlock());
   }

   public static boolean method1212(Block var0) {
      return SET.contains(var0);
   }

   public static boolean method2101(BlockState var0, BlockPos var1) {
      Block var6 = var0.getBlock();
      if (!(var6 instanceof CraftingTableBlock)) {
         if (!(var6 instanceof AnvilBlock)
            && !(var6 instanceof LoomBlock)
            && !(var6 instanceof CartographyTableBlock)
            && !(var6 instanceof GrindstoneBlock)
            && !(var6 instanceof StonecutterBlock)
            && !(var6 instanceof ButtonBlock)
            && !(var6 instanceof AbstractPressurePlateBlock)
            && !(var6 instanceof BlockWithEntity)
            && !(var6 instanceof BedBlock)
            && !(var6 instanceof FenceGateBlock)
            && !(var6 instanceof DoorBlock)
            && !(var6 instanceof NoteBlock)
            && !(var6 instanceof TrapdoorBlock)) {
            if (!(var6 instanceof RedstoneWireBlock)) {
               return false;
            }

            ClientWorld var42 = MINECRAFTCLIENT.world;
            ClientPlayerEntity var43 = MINECRAFTCLIENT.player;
            if (!method2102(var0, var42, var1, var43)) {
               return false;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   public static boolean method2102(BlockState var0, World var1, BlockPos var2, PlayerEntity var3) {
      Vec3d var17 = Vec3d.ofCenter(var2);
      Direction var8 = Direction.UP;
      BlockHitResult var18 = BlockHitResult.createMissed(var17, var8, var2);
      ActionResult var10 = var0.onUse(var1, var3, var18);
      ActionResult var12 = var10;
      ActionResult var15 = ActionResult.SUCCESS;
      boolean var14;
      if (var12 != var15) {
         ActionResult var13 = var10;
         ActionResult var16 = ActionResult.CONSUME;
         if (var13 == var16) {
            var14 = true;
         } else {
            var14 = false;
         }
      } else {
         var14 = true;
      }

      return var14;
   }

   static {
      Block[] var3 = new Block[49];
      Block var2 = Blocks.CHEST;
      var3[0] = var2;
      Block var53 = Blocks.ENDER_CHEST;
      var3[1] = var53;
      Block var54 = Blocks.TRAPPED_CHEST;
      var3[2] = var54;
      Block var55 = Blocks.CRAFTING_TABLE;
      var3[3] = var55;
      Block var56 = Blocks.FURNACE;
      var3[4] = var56;
      Block var57 = Blocks.BLAST_FURNACE;
      var3[5] = var57;
      Block var58 = Blocks.FLETCHING_TABLE;
      var3[6] = var58;
      Block var59 = Blocks.CARTOGRAPHY_TABLE;
      var3[7] = var59;
      Block var60 = Blocks.ENCHANTING_TABLE;
      var3[8] = var60;
      Block var61 = Blocks.SMITHING_TABLE;
      var3[9] = var61;
      Block var62 = Blocks.STONECUTTER;
      var3[10] = var62;
      Block var63 = Blocks.JUKEBOX;
      var3[11] = var63;
      Block var64 = Blocks.NOTE_BLOCK;
      var3[12] = var64;
      Block var65 = Blocks.SHULKER_BOX;
      var3[13] = var65;
      Block var66 = Blocks.BLACK_SHULKER_BOX;
      var3[14] = var66;
      Block var67 = Blocks.BLUE_SHULKER_BOX;
      var3[15] = var67;
      Block var68 = Blocks.LIGHT_BLUE_SHULKER_BOX;
      var3[16] = var68;
      Block var69 = Blocks.GREEN_SHULKER_BOX;
      var3[17] = var69;
      Block var70 = Blocks.CYAN_SHULKER_BOX;
      var3[18] = var70;
      Block var71 = Blocks.BROWN_SHULKER_BOX;
      var3[19] = var71;
      Block var72 = Blocks.GRAY_SHULKER_BOX;
      var3[20] = var72;
      Block var73 = Blocks.LIGHT_GRAY_SHULKER_BOX;
      var3[21] = var73;
      Block var74 = Blocks.LIME_SHULKER_BOX;
      var3[22] = var74;
      Block var75 = Blocks.MAGENTA_SHULKER_BOX;
      var3[23] = var75;
      Block var76 = Blocks.ORANGE_SHULKER_BOX;
      var3[24] = var76;
      Block var77 = Blocks.PINK_SHULKER_BOX;
      var3[25] = var77;
      Block var78 = Blocks.PURPLE_SHULKER_BOX;
      var3[26] = var78;
      Block var79 = Blocks.RED_SHULKER_BOX;
      var3[27] = var79;
      Block var80 = Blocks.WHITE_SHULKER_BOX;
      var3[28] = var80;
      Block var81 = Blocks.YELLOW_SHULKER_BOX;
      var3[29] = var81;
      Block var82 = Blocks.ACACIA_TRAPDOOR;
      var3[30] = var82;
      Block var83 = Blocks.BAMBOO_TRAPDOOR;
      var3[31] = var83;
      Block var84 = Blocks.BIRCH_TRAPDOOR;
      var3[32] = var84;
      Block var85 = Blocks.CHERRY_TRAPDOOR;
      var3[33] = var85;
      Block var86 = Blocks.COPPER_TRAPDOOR;
      var3[34] = var86;
      Block var87 = Blocks.EXPOSED_COPPER_TRAPDOOR;
      var3[35] = var87;
      Block var88 = Blocks.OXIDIZED_COPPER_TRAPDOOR;
      var3[36] = var88;
      Block var89 = Blocks.WAXED_COPPER_TRAPDOOR;
      var3[37] = var89;
      Block var90 = Blocks.WAXED_EXPOSED_COPPER_TRAPDOOR;
      var3[38] = var90;
      Block var91 = Blocks.WAXED_OXIDIZED_COPPER_TRAPDOOR;
      var3[39] = var91;
      Block var92 = Blocks.WEATHERED_COPPER_TRAPDOOR;
      var3[40] = var92;
      Block var93 = Blocks.SPRUCE_TRAPDOOR;
      var3[41] = var93;
      Block var94 = Blocks.WARPED_TRAPDOOR;
      var3[42] = var94;
      Block var95 = Blocks.IRON_TRAPDOOR;
      var3[43] = var95;
      Block var96 = Blocks.DARK_OAK_TRAPDOOR;
      var3[44] = var96;
      Block var97 = Blocks.JUNGLE_TRAPDOOR;
      var3[45] = var97;
      Block var98 = Blocks.MANGROVE_TRAPDOOR;
      var3[46] = var98;
      Block var99 = Blocks.OAK_TRAPDOOR;
      var3[47] = var99;
      Block var100 = Blocks.CRIMSON_TRAPDOOR;
      var3[48] = var100;
      SET = Set.of(var3);
   }
}
