package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class QueueCommand extends Command {
   public QueueCommand() {
      super("Queue", "Checks the 2b2t queue", literal("queue"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         String var4x = Managers.usernameManager.getString81();
         if (var4x == null) {
            HachimiHelper2.setValue1848("Could not fetch 2b2t queue size!");
         }

         HachimiHelper2.setValue55(var4x);
         return 1;
      });
   }
}
