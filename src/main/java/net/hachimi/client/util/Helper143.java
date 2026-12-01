package net.hachimi.client.util;

import java.util.Set;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolItem;

public class Helper143 {
   private static final Set<Item> SET;

   public static boolean method2171(Item var0) {
      return SET.contains(var0);
   }

   public static boolean method2172(Item var0) {
      return var0 instanceof SwordItem;
   }

   public static boolean method2173(Item var0) {
      return var0 instanceof ToolItem;
   }

   public static int method2174(ItemStack var0) {
      int var3 = var0.getMaxDamage();
      int var5 = var0.getDamage();
      return var3 - var5;
   }

   static {
      Item[] var3 = new Item[17];
      Item var2 = Items.SHULKER_BOX;
      var3[0] = var2;
      Item var21 = Items.WHITE_SHULKER_BOX;
      var3[1] = var21;
      Item var22 = Items.LIGHT_GRAY_SHULKER_BOX;
      var3[2] = var22;
      Item var23 = Items.GRAY_SHULKER_BOX;
      var3[3] = var23;
      Item var24 = Items.BLACK_SHULKER_BOX;
      var3[4] = var24;
      Item var25 = Items.BROWN_SHULKER_BOX;
      var3[5] = var25;
      Item var26 = Items.RED_SHULKER_BOX;
      var3[6] = var26;
      Item var27 = Items.ORANGE_SHULKER_BOX;
      var3[7] = var27;
      Item var28 = Items.YELLOW_SHULKER_BOX;
      var3[8] = var28;
      Item var29 = Items.LIME_SHULKER_BOX;
      var3[9] = var29;
      Item var30 = Items.GREEN_SHULKER_BOX;
      var3[10] = var30;
      Item var31 = Items.CYAN_SHULKER_BOX;
      var3[11] = var31;
      Item var32 = Items.LIGHT_BLUE_SHULKER_BOX;
      var3[12] = var32;
      Item var33 = Items.BLUE_SHULKER_BOX;
      var3[13] = var33;
      Item var34 = Items.PURPLE_SHULKER_BOX;
      var3[14] = var34;
      Item var35 = Items.PINK_SHULKER_BOX;
      var3[15] = var35;
      Item var36 = Items.MAGENTA_SHULKER_BOX;
      var3[16] = var36;
      SET = Set.of(var3);
   }
}
