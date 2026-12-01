package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.SingleplayerManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.command.CommandSource;

public class ConnectCommand extends Command {
   public ConnectCommand() {
      super("Connect", "Connects you to a server", literal("connect"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      StringArgumentType var12 = StringArgumentType.string();
      RequiredArgumentBuilder var10 = argument("server", var12);
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var10)).executes(var0 -> {
         String var8x = StringArgumentType.getString(var0, "server");
         if (MINECRAFTCLIENT.currentScreen instanceof ConnectScreen) {
            HachimiHelper2.setValue1848("Attempt to connect while already connecting");
            return 0;
         } else {
            MINECRAFTCLIENT.disconnect();
            MINECRAFTCLIENT.loadBlockList();
            SingleplayerManager var18 = Managers.singleplayerManager;
            ServerAddress var23 = ServerAddress.parse(var8x);
            Object[] var29 = new Object[0];
            String var27 = I18n.translate("selectServer.defaultName", var29);
            String var30 = var8x;
            ServerType var31 = ServerType.OTHER;
            ServerInfo var25 = new ServerInfo(var27, var30, var31);
            var18.method611(var23, var25);
            return 1;
         }
      });
   }
}
