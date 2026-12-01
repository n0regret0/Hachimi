package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.KdeOpenHelper;
import net.minecraft.command.CommandSource;

public class OpenFolderCommand extends Command {
   private static final String a = "Error in hash";

   public OpenFolderCommand() {
      super("OpenFolder", "Opens the client configurations folder", literal("openfolder"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         try {
            boolean var7 = KdeOpenHelper.method1827(Hachimi.CONFIG.getPath66().toFile());
         } catch (Exception var8) {
            var8.printStackTrace();
            HachimiHelper2.setValue1848("Failed to open client folder!");
         }

         return 1;
      });
   }
}
