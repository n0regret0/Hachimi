package net.hachimi.client.api.config.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ItemListConfig<T extends List<Item>> extends Config<T> {
   public ItemListConfig(String var1, String var2, Item... var3) {
      super(var1, var2, (T)(new ArrayList<Item>(Arrays.asList(var3))));
   }

   public ItemListConfig(String var1, String var2, T var3) {
      super(var1, var2, (T)var3);
   }

   public void add(Item var1) {
      BlockListConfigAddEvent var2 = new BlockListConfigAddEvent(this);
      BlockListConfigAddEvent var4 = var2;
      BlockListConfigAddEvent var5 = var4;
      StageEvent.EventStage var15 = StageEvent.EventStage.PRE;
      var5.setStage(var15);
      EventBus var6 = EventBus.INSTANCE;
      BlockListConfigAddEvent var16 = var4;
      boolean var7 = var6.dispatch(var16);
      boolean var11 = this.getValue().add(var1);
      BlockListConfigAddEvent var12 = var4;
      StageEvent.EventStage var18 = StageEvent.EventStage.POST;
      var12.setStage(var18);
      EventBus var13 = EventBus.INSTANCE;
      BlockListConfigAddEvent var19 = var4;
      boolean var14 = var13.dispatch(var19);
   }

   public void remove(Item var1) {
      BlockListConfigAddEvent var2 = new BlockListConfigAddEvent(this);
      BlockListConfigAddEvent var4 = var2;
      BlockListConfigAddEvent var5 = var4;
      StageEvent.EventStage var15 = StageEvent.EventStage.PRE;
      var5.setStage(var15);
      EventBus var6 = EventBus.INSTANCE;
      BlockListConfigAddEvent var16 = var4;
      boolean var7 = var6.dispatch(var16);
      boolean var11 = this.getValue().remove(var1);
      BlockListConfigAddEvent var12 = var4;
      StageEvent.EventStage var18 = StageEvent.EventStage.POST;
      var12.setStage(var18);
      EventBus var13 = EventBus.INSTANCE;
      BlockListConfigAddEvent var19 = var4;
      boolean var14 = var13.dispatch(var19);
   }

   public void clear() {
      BlockListConfigAddEvent var1 = new BlockListConfigAddEvent(this);
      BlockListConfigAddEvent var3 = var1;
      BlockListConfigAddEvent var4 = var3;
      StageEvent.EventStage var13 = StageEvent.EventStage.PRE;
      var4.setStage(var13);
      EventBus var5 = EventBus.INSTANCE;
      BlockListConfigAddEvent var14 = var3;
      boolean var6 = var5.dispatch(var14);
      this.getValue().clear();
      BlockListConfigAddEvent var10 = var3;
      StageEvent.EventStage var15 = StageEvent.EventStage.POST;
      var10.setStage(var15);
      EventBus var11 = EventBus.INSTANCE;
      BlockListConfigAddEvent var16 = var3;
      boolean var12 = var11.dispatch(var16);
   }

   public boolean contains(Object var1) {
      return var1 instanceof Item ? this.value.contains(var1) : false;
   }

   @Override
   public JsonObject toJson() {
      JsonObject var4 = super.toJson();
      JsonArray var10 = new JsonArray();
      JsonArray var5 = var10;

      for (Item var7 : (List<Item>)this.getValue()) {
         DefaultedRegistry var22 = Registries.ITEM;
         Item var27 = var7;
         Identifier var8 = var22.getId(var27);
         JsonArray var24 = var5;
         String var29 = var8.toString();
         var24.add(var29);
      }

      JsonObject var17 = var4;
      JsonArray var30 = var5;
      var17.add("value", var30);
      return var4;
   }

   public T fromJson(JsonObject var1) {
      if (!var1.has("value")) {
         return null;
      }

      JsonElement var6 = var1.get("value");
      ArrayList var16 = new ArrayList();
      ArrayList var7 = var16;
      Iterator var8 = var6.getAsJsonArray().iterator();

      while (var8.hasNext()) {
         String var10 = ((JsonElement)var8.next()).getAsString();
         DefaultedRegistry var28 = Registries.ITEM;
         Identifier var37 = Identifier.of(var10);
         Item var11 = (Item)var28.get(var37);
         ArrayList var31 = var7;
         Item var38 = var11;
         boolean var32 = var31.add(var38);
      }

      return (T)var7;
   }
}
