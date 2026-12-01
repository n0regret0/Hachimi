package net.hachimi.client.api.enums;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

public enum TOTEMGAPPLEEnum {
   TOTEM(Items.TOTEM_OF_UNDYING),
   GAPPLE(Items.ENCHANTED_GOLDEN_APPLE),
   CRYSTAL(Items.END_CRYSTAL),
   CHORUS(Items.CHORUS_FRUIT);

   private final Item item;

   TOTEMGAPPLEEnum(Item var3) {
      this.item = var3;
   }

   public Item getItem1196() {
      return this.item;
   }
}
