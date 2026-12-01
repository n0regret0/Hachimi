package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class DisableAllCommand extends Command {
   public DisableAllCommand() {
      super("DisableAll", "Disables all enabled modules", literal("disableall"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         for (Module var5 : Managers.manager2.getList530()) {
            if (var5 instanceof Toggle var6 && var6.isFlag84()) {
               var6.execute53();
            }
         }

         HachimiHelper2.setValue55("All modules are disabled");
         return 1;
      });
   }
}
