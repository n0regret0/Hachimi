package net.hachimi.client.api.config.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.impl.event.BlockListConfigAddEvent;
import net.hachimi.eventbus.EventBus;
import net.hachimi.eventbus.event.StageEvent;
import net.minecraft.block.Block;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class BlockListConfig<T extends List<Block>> extends Config<T> {
   public BlockListConfig(String var1, String var2, Block... var3) {
      super(var1, var2, (T)(new ArrayList<Block>(Arrays.asList(var3))));
   }

   public BlockListConfig(String var1, String var2, Block var3, Supplier<Boolean> var4) {
      super(var1, var2, (T)(new ArrayList<Block>(Arrays.asList(new Block[]{var3}))), var4);
   }

   public BlockListConfig(String var1, String var2, Supplier<Boolean> var3, Block... var4) {
      super(var1, var2, (T)(new ArrayList<Block>(Arrays.asList(var4))), var3);
   }

   public void add(Block var1) {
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

   public void remove(Block var1) {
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
      if (var1 instanceof Block var4) {
         List var11 = this.value;
         Block var3 = var4;
         return var11.contains(var3);
      } else {
         return false;
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject var4 = super.toJson();
      JsonArray var10 = new JsonArray();
      JsonArray var5 = var10;

      for (Block var7 : (List<Block>)this.getValue()) {
         DefaultedRegistry var20 = Registries.BLOCK;
         Block var25 = var7;
         Identifier var8 = var20.getId(var25);
         JsonArray var22 = var5;
         String var27 = var8.toString();
         var22.add(var27);
      }

      JsonObject var23 = var4;
      JsonArray var30 = var5;
      var23.add("value", var30);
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
         DefaultedRegistry var28 = Registries.BLOCK;
         Identifier var37 = Identifier.of(var10);
         Block var11 = (Block)var28.get(var37);
         ArrayList var31 = var7;
         Block var38 = var11;
         boolean var32 = var31.add(var38);
      }

      return (T)var7;
   }
}
