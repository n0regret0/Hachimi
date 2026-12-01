package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.config.Config;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper3;
import net.minecraft.command.CommandSource;

public class ResetCommand extends Command {
   public ResetCommand() {
      super("Reset", "Resets the values of modules", literal("reset"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper3 var13 = ListSuggestionsHelper3.method47();
      ArgumentBuilder var11 = argument("module", var13).executes(var0 -> {
         Module var5 = ListSuggestionsHelper3.method48(var0, "module");
         if (var5 == null) {
            HachimiHelper2.setValue1848("Invalid module!");
            return 0;
         }

         for (Config var7 : var5.getConfigs()) {
            if (!var7.getName().equalsIgnoreCase("Enabled") && !var7.getName().equalsIgnoreCase("Keybind") && !var7.getName().equalsIgnoreCase("Hidden")) {
               var7.resetValue();
            }
         }

         HachimiHelper2.setValue55("§7" + var5.getName() + "§f settings were reset to default values");
         return 1;
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide module to reset!");
         return 1;
      });
   }
}
