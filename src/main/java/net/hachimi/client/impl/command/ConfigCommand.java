package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.config.ClientConfiguration;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class ConfigCommand extends Command {
   public ConfigCommand() {
      super("Config", "Creates a new configuration preset", literal("config"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      StringArgumentType var21 = StringArgumentType.string();
      RequiredArgumentBuilder var14 = argument("save/load", var21);
      String[] var23 = new String[]{"save", "load"};
      SuggestionProvider var24 = suggest(var23);
      RequiredArgumentBuilder var15 = var14.suggests(var24);
      StringArgumentType var31 = StringArgumentType.string();
      ArgumentBuilder var28 = argument("config_name", var31).executes(var0 -> {
         String var5 = StringArgumentType.getString(var0, "save/load");
         String var6 = StringArgumentType.getString(var0, "config_name");
         if (var5.equalsIgnoreCase("save")) {
            ClientConfiguration var19 = Hachimi.CONFIG;
            String var30 = var6;
            var19.setValue55(var30);
            HachimiHelper2.setValue55("Saved config: §s" + var6);
         } else if (var5.equalsIgnoreCase("load")) {
            ClientConfiguration var14x = Hachimi.CONFIG;
            String var29 = var6;
            if (var14x.method56(var29)) {
               HachimiHelper2.setValue55("Loaded config: §s" + var6);
            }
         }

         return 1;
      });
      ArgumentBuilder var18 = ((RequiredArgumentBuilder)var15.then(var28)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide a config to load!");
         return 1;
      });
      ArgumentBuilder var12 = ((LiteralArgumentBuilder)var1.then(var18)).executes(var1x -> {
         HachimiHelper2.setValue1848("Invalid usage! Usage: " + this.getUsage());
         return 1;
      });
   }
}
