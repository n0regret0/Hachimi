package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.Manager7;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class HClipCommand extends Command {
   public HClipCommand() {
      super("HClip", "Horizontally clips the player", literal("hclip"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      DoubleArgumentType var13 = DoubleArgumentType.doubleArg();
      ArgumentBuilder var11 = argument("distance", var13).executes(var0 -> {
         double var5 = DoubleArgumentType.getDouble(var0, "distance");
         double var7 = Math.toRadians(MINECRAFTCLIENT.player.getYaw() + 90.0F);
         double var25 = Math.cos(var7);
         double var44 = var5;
         double var9 = var25 * var44;
         double var31 = Math.sin(var7);
         double var46 = var5;
         double var11x = var31 * var46;
         Manager7 var35 = Managers.manager7;
         double var42 = var9;
         double var48 = var11x;
         var35.method642(var42, var48);
         HachimiHelper2.setValue55("Horizontally clipped §s" + var5 + "§f blocks");
         return 1;
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide distance!");
         return 1;
      });
   }
}
