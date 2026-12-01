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
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.module.Module;

public class ListSuggestionsHelper2 implements ArgumentType<Config<?>> {
   private final Module module;

   private ListSuggestionsHelper2(Module var1) {
      this.module = var1;
   }

   public static ListSuggestionsHelper2 method43(Module var0) {
      return new ListSuggestionsHelper2(var0);
   }

   public static Config<?> method44(CommandContext<?> var0, String var1) {
      Class<Config> var4 = Config.class;
      return var0.getArgument(var1, var4);
   }

   public Config<?> parse(StringReader var1) throws CommandSyntaxException {
      String var6 = var1.readString();
      Config var7 = null;
      Iterator var8 = this.module.getConfigs().iterator();

      while (true) {
         if (var8.hasNext()) {
            Config var9 = (Config)var8.next();
            if (var9.getName().equalsIgnoreCase("Enabled")
               || var9.getName().equalsIgnoreCase("Keybind")
               || var9.getName().equalsIgnoreCase("Hidden")
               || var9.getName().equalsIgnoreCase("Notify")) {
               continue;
            }

            String var34 = var9.getName();
            String var49 = var6;
            if (!var34.equalsIgnoreCase(var49)) {
               continue;
            }

            var7 = var9;
            Config var37 = var7;
            if (var37 == null) {
               break;
            }
         } else {
            Config var55 = var7;
            if (var55 == null) {
               break;
            }
         }

         return var7;
      }

      DynamicCommandExceptionType var40 = CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherParseException();
      Object var54 = null;
      throw var40.createWithContext(var1, var54);
   }

   @Override
   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      for (Config var8 : this.module.getConfigs()) {
         if (!var8.getName().equalsIgnoreCase("Enabled") && !var8.getName().equalsIgnoreCase("Keybind") && !var8.getName().equalsIgnoreCase("Hidden")) {
            String var37 = var8.getName().toLowerCase();
            SuggestionsBuilder var29 = var2.suggest(var37);
         }
      }

      return var2.buildFuture();
   }
}
