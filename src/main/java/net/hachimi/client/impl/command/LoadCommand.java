package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class LoadCommand extends Command {
   public LoadCommand() {
      super("Load", "Loads the current config", literal("load"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         Hachimi.CONFIG.execute54();
         HachimiHelper2.setValue55("Loaded client config!");
         return 1;
      });
   }
}
