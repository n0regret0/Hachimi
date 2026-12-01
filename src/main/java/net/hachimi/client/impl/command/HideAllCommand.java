package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class HideAllCommand extends Command {
   public HideAllCommand() {
      super("HideAll", "Hides all modules from the arraylist", literal("hideall"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         for (Module var5 : Managers.manager2.getList530()) {
            if (var5 instanceof Toggle var6 && !var6.isHidden()) {
               var6.setHidden(true);
            }
         }

         HachimiHelper2.setValue55("All modules are hidden");
         return 1;
      });
   }
}
