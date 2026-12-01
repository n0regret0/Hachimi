package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper3;
import net.minecraft.command.CommandSource;

public class NotifyCommand extends Command {
   public NotifyCommand() {
      super("Notify", "Notifies in chat when a module is toggled", literal("notify"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper3 var10 = ListSuggestionsHelper3.method47();
      ArgumentBuilder var9 = argument("module", var10).executes(var0 -> {
         if (ListSuggestionsHelper3.method48(var0, "module") instanceof Toggle var6x) {
            Toggle var15 = var6x;
            boolean var29;
            if (!var6x.isFlag86()) {
               var29 = true;
            } else {
               var29 = false;
            }

            var15.setValue88(var29);
            if (var6x.isFlag86()) {
               HachimiHelper2.setValue55("Added §7" + var6x.getName() + "§f notifications to chat");
            } else {
               HachimiHelper2.setValue55("Removed §7" + var6x.getName() + "§f notifications from chat");
            }

            return 1;
         } else {
            HachimiHelper2.setValue1848("Invalid module!");
            return 0;
         }
      });
      ArgumentBuilder var6 = var1.then(var9);
   }
}
