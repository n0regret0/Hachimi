package net.hachimi.client.api.config.setting;

import com.google.gson.JsonObject;
import net.hachimi.client.api.config.Config;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;

public class ItemConfig extends Config<Item> {
   private final Item[] values;

   public ItemConfig(String var1, String var2, Item var3, Item[] var4) {
      super(var1, var2, var3);
      this.values = var4;
   }

   public ItemConfig(String var1, String var2, Item var3) {
      this(var1, var2, var3, (Item[])Registries.ITEM.stream().toArray());
   }

   @Override
   public JsonObject toJson() {
      return null;
   }

   public Item fromJson(JsonObject var1) {
      return null;
   }
}
