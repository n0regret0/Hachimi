package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Map;
import java.util.Map.Entry;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.UsernameManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper4;
import net.minecraft.command.CommandSource;

public class StatsCommand extends Command {
   public StatsCommand() {
      super("Stats", "Shows 2b2t player stats", literal("stats"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper4 var10 = ListSuggestionsHelper4.method49();
      ArgumentBuilder var9 = argument("player", var10).executes(var0 -> {
         String var5 = ListSuggestionsHelper4.method50(var0, "player");
         UsernameManager var11 = Managers.usernameManager;
         String var34 = var5;
         Map<String, String> var6x = var11.method608(var34);
         if (var6x == null) {
            HachimiHelper2.setValue1848("Could not find player 2b2t stats!");
            return 0;
         }

         String var19 = var5 + "'s Stats";
         int var42 = -9957204 + -1;
         HachimiHelper2.method546(var19, -9957204);

         for (Entry<String, String> var9x : var6x.entrySet()) {
            String var30 = (String)var9x.getKey();
            String var39 = (String)var9x.getValue();
            String var31 = "§7" + var30 + ": §f" + var39;
            int var40 = var42;
            var42 += -1;
            HachimiHelper2.method1845(var31, var40);
         }

         return 1;
      });
      ArgumentBuilder var6 = var1.then(var9);
   }
}
