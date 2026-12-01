package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.ErrorInHashManager2;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.SPACEHelper;
import net.minecraft.command.CommandSource;

public class PrefixCommand extends Command {
   private static final String a = "Command prefix changed to §s";

   public PrefixCommand() {
      super("Prefix", "Allows you to change the chat command prefix", literal("prefix"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      StringArgumentType var13 = StringArgumentType.string();
      ArgumentBuilder var11 = argument("prefix", var13).executes(var0 -> {
         String var5 = StringArgumentType.getString(var0, "prefix");
         if (var5.length() > 1) {
            HachimiHelper2.setValue1848("Prefix can only be one character!");
            return 0;
         } else {
            int var6 = SPACEHelper.method1843(var5);
            ErrorInHashManager2 var15 = Managers.errorInHashManager2;
            String var22 = var5;
            int var24 = var6;
            var15.method546(var22, var24);
            HachimiHelper2.setValue55(a + var5);
            return 1;
         }
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var0 -> {
         HachimiHelper2.setValue1848("Please provide a new prefix!");
         return 1;
      });
   }
}
