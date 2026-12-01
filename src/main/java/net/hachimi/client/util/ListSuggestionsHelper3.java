package net.hachimi.client.util;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.impl.manager.Manager2;
import net.hachimi.client.init.Managers;
import net.minecraft.command.CommandSource;

public class ListSuggestionsHelper3 implements ArgumentType<Module> {
   public static ListSuggestionsHelper3 method47() {
      return new ListSuggestionsHelper3();
   }

   public static Module method48(CommandContext<?> var0, String var1) {
      Class<Module> var4 = Module.class;
      return var0.getArgument(var1, var4);
   }

   public Module parse(StringReader var1) throws CommandSyntaxException {
      String var7 = var1.readString();
      Object[] var22 = new Object[1];
      String var26 = var7.toLowerCase();
      var22[0] = var26;
      String var8 = String.format("%s-module", var22);
      Manager2 var14 = Managers.manager2;
      String var23 = var8;
      Module var9 = var14.method527(var23);
      if (var9 == null) {
         DynamicCommandExceptionType var18 = CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherParseException();
         Object var25 = null;
         throw var18.createWithContext(var1, var25);
      } else {
         return var9;
      }
   }

   @Override
   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      return CommandSource.suggestMatching(Managers.manager2.getList530().stream().map(RegisterHelper::getName), var2);
   }

   @Override
   public Collection<String> getExamples() {
      return Managers.manager2.getList530().stream().map(RegisterHelper::getName).limit(10L).toList();
   }
}
