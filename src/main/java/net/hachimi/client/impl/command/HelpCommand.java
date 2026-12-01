package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper;
import net.minecraft.command.CommandSource;

public class HelpCommand extends Command {
   public HelpCommand() {
      super("Help", "Displays command functionality", literal("help"));
   }

   private static String toHelpMessage(Command var0) {
      Object[] var9 = new Object[3];
      String var12 = var0.getName();
      var9[0] = var12;
      String var14 = var0.getUsage();
      var9[1] = var14;
      String var16 = var0.getDescription();
      var9[2] = var16;
      return String.format("%s %s- %s", var9);
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper var13 = ListSuggestionsHelper.method41();
      ArgumentBuilder var11 = argument("command", var13).executes(var0 -> {
         HachimiHelper2.setValue55(toHelpMessage(ListSuggestionsHelper.method42(var0, "command")));
         return 1;
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var0 -> {
         HachimiHelper2.setValue57("§s[Commands Help]");

         for (Command var5 : Managers.errorInHashManager2.getList522()) {
            if (!(var5 instanceof ClientCommand)) {
               HachimiHelper2.setValue57(toHelpMessage(var5));
            }
         }

         return 1;
      });
   }
}
