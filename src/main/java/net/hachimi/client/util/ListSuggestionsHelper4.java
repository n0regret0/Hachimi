package net.hachimi.client.util;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import net.hachimi.client.api.Interface30;
import net.minecraft.client.network.PlayerListEntry;

public class ListSuggestionsHelper4 implements ArgumentType<String>, Interface30 {
   public static ListSuggestionsHelper4 method49() {
      return new ListSuggestionsHelper4();
   }

   public static String method50(CommandContext<?> var0, String var1) {
      Class<String> var4 = String.class;
      return var0.getArgument(var1, var4);
   }

   public String parse(StringReader var1) throws CommandSyntaxException {
      return var1.readString();
   }

   @Override
   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      String[] var7 = var1.getInput().split(" ");
      Iterator var9 = MINECRAFTCLIENT.player.networkHandler.getPlayerList().iterator();

      while (var9.hasNext()) {
         String var11 = ((PlayerListEntry)var9.next()).getProfile().getName();
         String[] var12 = var7;
         int var13 = var12.length;
         int var14 = 0;

         while (true) {
            int var38 = var14;
            int var49 = var13;
            if (var38 >= var49) {
               break;
            }

            String[] var39 = var12;
            int var50 = var14;
            String var15 = var39[var50];
            if (var15.isBlank()) {
               SuggestionsBuilder var54 = var2;
               String var56 = var11;
               SuggestionsBuilder var55 = var54.suggest(var56);
               break;
            }

            String var44 = var11.toLowerCase();
            String var52 = var15.toLowerCase();
            if (var44.startsWith(var52)) {
               SuggestionsBuilder var46 = var2;
               String var53 = var11;
               SuggestionsBuilder var47 = var46.suggest(var53);
               break;
            }

            var14++;
         }
      }

      return var2.buildFuture();
   }
}
