package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper3;
import net.hachimi.client.util.SPACEHelper;
import net.minecraft.command.CommandSource;

public class BindCommand extends Command {
   private static final String a = "Invalid usage! Usage: ";

   public BindCommand() {
      super("Bind", "Keybinds a module", literal("bind"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper3 var17 = ListSuggestionsHelper3.method47();
      RequiredArgumentBuilder var11 = argument("module", var17);
      StringArgumentType var24 = StringArgumentType.string();
      ArgumentBuilder var21 = argument("key", var24).executes(var0 -> {
         Module var6 = ListSuggestionsHelper3.method48(var0, "module");
         if (var6 instanceof Toggle var7) {
            String var8 = StringArgumentType.getString(var0, "key");
            if (var8 == null) {
               HachimiHelper2.setValue1848("Invalid key!");
               return 0;
            }

            int var9x = SPACEHelper.method1843(var8);
            if (var9x == -1) {
               HachimiHelper2.setValue1848("Failed to parse key!");
               return 0;
            }

            Toggle var27 = var7;
            int var37 = var9x;
            var27.setValue83(var37);
            Object[] var40 = new Object[2];
            String var48 = var6.getName();
            var40[0] = var48;
            String var50 = var8.toUpperCase();
            var40[1] = var50;
            HachimiHelper2.method93("§7%s§f is now bound to §s%s", var40);
         }

         return 1;
      });
      ArgumentBuilder var14 = ((RequiredArgumentBuilder)var11.then(var21)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide a module to keybind!");
         return 1;
      });
      ArgumentBuilder var9 = ((LiteralArgumentBuilder)var1.then(var14)).executes(var1x -> {
         HachimiHelper2.setValue1848(a + this.getUsage());
         return 1;
      });
   }
}
