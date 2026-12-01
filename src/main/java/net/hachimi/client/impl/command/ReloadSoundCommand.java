package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class ReloadSoundCommand extends Command {
   public ReloadSoundCommand() {
      super("ReloadSound", "Reloads the Minecraft sound system", literal("reloadsound"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         MINECRAFTCLIENT.getSoundManager().reloadSounds();
         HachimiHelper2.setValue55("Reloaded the SoundSystem");
         return 1;
      });
   }
}
