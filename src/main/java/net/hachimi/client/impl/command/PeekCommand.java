package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.ItemsHelper;
import net.minecraft.command.CommandSource;
import net.minecraft.item.ItemStack;

public class PeekCommand extends Command {
   private static final ItemStack[] ARRAY = new ItemStack[27];

   public PeekCommand() {
      super("Peek", "Shows the contents of held shulkers", literal("peek"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         ItemStack var4x = MINECRAFTCLIENT.player.getMainHandStack();
         ItemStack[] var2 = ARRAY;
         boolean var5 = ItemsHelper.method498(var4x, var2);
         return 1;
      });
   }
}
