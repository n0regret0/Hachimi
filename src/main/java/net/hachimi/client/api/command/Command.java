package net.hachimi.client.api.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.ArrayList;
import java.util.List;
import net.hachimi.client.api.Interface30;
import net.hachimi.client.init.Managers;
import net.minecraft.command.CommandSource;

public abstract class Command implements Interface30 {
   private final String string;
   private final String string1;
   private final List<LiteralArgumentBuilder<CommandSource>> list;

   public Command(String var1, String var2, LiteralArgumentBuilder<CommandSource> var3) {
      ArrayList var5 = new ArrayList();
      this.list = var5;
      this.string = var1;
      this.string1 = var2;
      boolean var11 = this.list.add(var3);
   }

   public Command(String var1, String var2, List<LiteralArgumentBuilder<CommandSource>> var3) {
      ArrayList var5 = new ArrayList();
      this.list = var5;
      this.string = var1;
      this.string1 = var2;
      boolean var11 = this.list.addAll(var3);
   }

   public abstract void buildCommand(LiteralArgumentBuilder<CommandSource> var1);

   protected static LiteralArgumentBuilder<CommandSource> literal(String var0) {
      return LiteralArgumentBuilder.literal(var0);
   }

   protected static List<LiteralArgumentBuilder<CommandSource>> literal(String... var0) {
      ArrayList var3 = Lists.newArrayList();
      int var5 = var0.length;
      int var6 = 0;

      while (true) {
         int var12 = var6;
         int var2 = var5;
         if (var12 >= var2) {
            return var3;
         }

         int var18 = var6;
         String var7 = var0[var18];
         ArrayList var15 = var3;
         LiteralArgumentBuilder var20 = LiteralArgumentBuilder.literal(var7);
         boolean var16 = var15.add(var20);
         var6++;
      }
   }

   protected static <T> RequiredArgumentBuilder<CommandSource, T> argument(String var0, ArgumentType<T> var1) {
      return RequiredArgumentBuilder.argument(var0, var1);
   }

   protected static SuggestionProvider<CommandSource> suggest(String... var0) {
      return (var1, var2) -> CommandSource.suggestMatching(Lists.newArrayList(var0), var2);
   }

   public List<LiteralArgumentBuilder<CommandSource>> getCommandBuilders() {
      return this.list;
   }

   public String getName() {
      return this.string;
   }

   public String getDescription() {
      return this.string1;
   }

   public String getUsage() {
      LiteralArgumentBuilder var5 = this.list.getFirst();
      CommandDispatcher var10 = Managers.errorInHashManager2.getCommandDispatcher404();
      LiteralCommandNode var13 = var5.build();
      CommandSource var15 = Managers.errorInHashManager2.getCommandSource401();
      return var10.getAllUsage(var13, var15, false)[0];
   }
}
