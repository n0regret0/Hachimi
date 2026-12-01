package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.UsernameManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper4;
import net.minecraft.command.CommandSource;

public class HistoryCommand extends Command {
   public HistoryCommand() {
      super("History", "View the name history of a player", literal("history"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper4 var10 = ListSuggestionsHelper4.method49();
      ArgumentBuilder var9 = argument("player", var10).executes(var0 -> {
         String var6x = ListSuggestionsHelper4.method50(var0, "player");
         UsernameManager var13 = Managers.usernameManager;
         String var47 = var6x;
         UUID var7 = var13.method605(var47);
         if (var7 == null) {
            HachimiHelper2.setValue1848("Could not find player UUID!");
            return 0;
         }

         UsernameManager var16 = Managers.usernameManager;
         UUID var48 = var7;
         Map<String, String> var8 = var16.method607(var48);
         if (var8 == null) {
            HachimiHelper2.setValue1848("Could not find player name history!");
            return 0;
         }

         ArrayList var22 = new ArrayList();
         ArrayList var9x = var22;

         for (Entry<String, String> var11 : var8.entrySet()) {
            ArrayList var31 = var9x;
            String var52 = (String)var11.getValue();
            String var62 = ((String)var11.getKey()).substring(0, 10);
            String var53 = var52 + " - " + var62;
            boolean var32 = var31.add(var53);
         }

         if (var9x.isEmpty()) {
            HachimiHelper2.setValue1848("No player name history!");
            return 0;
         } else {
            ArrayList var55 = var9x;
            HachimiHelper2.setValue57("§7History: §f" + String.join(", ", var55));
            return 1;
         }
      });
      ArgumentBuilder var6 = var1.then(var9);
   }
}
