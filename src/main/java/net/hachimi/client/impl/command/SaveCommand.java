package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class SaveCommand extends Command {
   public SaveCommand() {
      super("Save", "Saves the current config", literal("save"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         Hachimi.CONFIG.execute52();
         HachimiHelper2.setValue55("Saved client config!");
         return 1;
      });
   }
}
