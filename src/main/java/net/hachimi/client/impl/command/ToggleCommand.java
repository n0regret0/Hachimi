package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper3;
import net.minecraft.command.CommandSource;

public class ToggleCommand extends Command {
   public ToggleCommand() {
      super("Toggle", "Enables/Disables a module", literal("toggle"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper3 var13 = ListSuggestionsHelper3.method47();
      ArgumentBuilder var11 = argument("module", var13).executes(var0 -> {
         if (ListSuggestionsHelper3.method48(var0, "module") instanceof Toggle var9) {
            var9.execute51();
            String var17 = "%s is now %s";
            Object[] var22 = new Object[2];
            String var27 = "§7" + var9.getName() + "§f";
            var22[0] = var27;
            byte var25 = 1;
            String var32;
            if (var9.isFlag84()) {
               var32 = "§senabled§f";
            } else {
               var32 = "§cdisabled§f";
            }

            var22[var25] = var32;
            HachimiHelper2.method93(var17, var22);
         }

         return 1;
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide module to toggle!");
         return 1;
      });
   }
}
