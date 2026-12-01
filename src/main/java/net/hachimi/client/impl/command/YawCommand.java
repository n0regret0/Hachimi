package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.command.CommandSource;

public class YawCommand extends Command {
   private static final String a = "Set player yaw to §s";

   public YawCommand() {
      super("Yaw", "Sets the player yaw", literal("yaw"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      FloatArgumentType var10 = FloatArgumentType.floatArg();
      ArgumentBuilder var9 = argument("yaw", var10).executes(var0 -> {
         float var5 = FloatArgumentType.getFloat(var0, "yaw");
         ClientPlayerEntity var8 = MINECRAFTCLIENT.player;
         float var17 = var5;
         var8.setYaw(var17);
         ClientPlayerEntity var10x = MINECRAFTCLIENT.player;
         float var18 = var5;
         var10x.setHeadYaw(var18);
         ClientPlayerEntity var12 = MINECRAFTCLIENT.player;
         float var19 = var5;
         var12.setBodyYaw(var19);
         HachimiHelper2.setValue55(a + var5);
         return 1;
      });
      ArgumentBuilder var6 = var1.then(var9);
   }
}
