package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;
import net.minecraft.item.ItemStack;

public class NbtCommand extends Command {
   public NbtCommand() {
      super("Nbt", "Displays all nbt tags on the held item", literal("nbt"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         ItemStack var4x = MINECRAFTCLIENT.player.getMainHandStack();
         if (!var4x.getComponents().isEmpty()) {
            HachimiHelper2.setValue1848("No Nbt tags on this item!");
            return 0;
         } else {
            HachimiHelper2.setValue55(var4x.getComponents().toString());
            return 1;
         }
      });
   }
}
