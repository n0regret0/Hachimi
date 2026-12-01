package net.hachimi.client.util;

import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class Helper5 {
   public final String string;
   public final int intVal;

   public Helper5(String var1, int var2) {
      this.string = var1;
      this.intVal = var2;
   }

   public Item getItem80() {
      DefaultedRegistry var1 = Registries.ITEM;
      Identifier var6 = Identifier.tryParse(this.string);
      return (Item)var1.get(var6);
   }
}
