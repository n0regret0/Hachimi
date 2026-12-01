package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.Manager7;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class VClipCommand extends Command {
   public VClipCommand() {
      super("VClip", "Vertically clips the player", literal("vclip"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      DoubleArgumentType var13 = DoubleArgumentType.doubleArg();
      ArgumentBuilder var11 = argument("distance", var13).executes(var0 -> {
         double var5 = DoubleArgumentType.getDouble(var0, "distance");
         double var7 = Managers.manager7.method139();
         if (Math.abs(var7) != 256.0) {
            Manager7 var19 = Managers.manager7;
            double var25 = var7;
            double var31 = var5;
            double var27 = var25 + var31;
            var19.setValue359(var27);
            HachimiHelper2.setValue55("Vertically clipped §s" + var5 + "§f blocks");
         }

         return 1;
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide distance!");
         return 1;
      });
   }
}
