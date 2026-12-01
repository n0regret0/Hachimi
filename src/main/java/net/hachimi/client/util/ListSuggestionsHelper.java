package net.hachimi.client.util;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.ErrorInHashManager2;
import net.hachimi.client.init.Managers;

public class ListSuggestionsHelper implements ArgumentType<Command> {
   public static ListSuggestionsHelper method41() {
      return new ListSuggestionsHelper();
   }

   public static Command method42(CommandContext<?> var0, String var1) {
      Class<Command> var4 = Command.class;
      return var0.getArgument(var1, var4);
   }

   public Command parse(StringReader var1) throws CommandSyntaxException {
      String var5 = var1.readString();
      ErrorInHashManager2 var8 = Managers.errorInHashManager2;
      String var15 = var5.toLowerCase();
      Command var6 = var8.method545(var15);
      if (var6 == null) {
         DynamicCommandExceptionType var13 = CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherParseException();
         Object var4 = null;
         throw var13.createWithContext(var1, var4);
      } else {
         return var6;
      }
   }

   @Override
   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      Iterator var5 = Managers.errorInHashManager2.getList522().iterator();

      while (var5.hasNext()) {
         String var19 = ((Command)var5.next()).getName().toLowerCase();
         SuggestionsBuilder var15 = var2.suggest(var19);
      }

      return var2.buildFuture();
   }
}
