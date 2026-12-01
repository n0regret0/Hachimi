package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.mixin.MinecraftClientAccessor;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.command.CommandSource;

public class LeaveCommand extends Command {
   public LeaveCommand() {
      super("Leave", "Leaves the game without disconnecting from the server", literal("leave"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         if (MINECRAFTCLIENT.isInSingleplayer()) {
            HachimiHelper2.setValue1848("Not connected to a server!");
            return 0;
         } else {
            MINECRAFTCLIENT.getNetworkHandler().unloadWorld();
            MinecraftClient var10 = MINECRAFTCLIENT;
            Object var16 = null;
            var10.world = (ClientWorld)var16;
            MinecraftClient var11 = MINECRAFTCLIENT;
            Object var17 = null;
            var11.player = (ClientPlayerEntity)var17;
            MinecraftClientAccessor var13 = (MinecraftClientAccessor)(Object)MINECRAFTCLIENT;
            Object var18 = null;
            var13.hookSetWorld((ClientWorld)var18);
            MinecraftClient var14 = MINECRAFTCLIENT;
            TitleScreen var19 = new TitleScreen();
            var14.setScreenAndRender(var19);
            return 1;
         }
      });
   }
}
