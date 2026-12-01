package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.LastDeathManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper139;
import net.hachimi.client.util.Helper25;
import net.minecraft.command.CommandSource;

public class WaypointCommand extends Command {
   public WaypointCommand() {
      super("Waypoint", "Adds/Removes a waypoint", literal("waypoint"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      StringArgumentType var21 = StringArgumentType.string();
      RequiredArgumentBuilder var14 = argument("add/del", var21);
      String[] var23 = new String[]{"add", "del", "delete", "remove"};
      SuggestionProvider var24 = suggest(var23);
      RequiredArgumentBuilder var15 = var14.suggests(var24);
      StringArgumentType var33 = StringArgumentType.string();
      RequiredArgumentBuilder var27 = argument("waypoint", var33);
      DoubleArgumentType var44 = DoubleArgumentType.doubleArg();
      RequiredArgumentBuilder var36 = argument("x", var44);
      DoubleArgumentType var58 = DoubleArgumentType.doubleArg();
      RequiredArgumentBuilder var47 = argument("y", var58);
      DoubleArgumentType var68 = DoubleArgumentType.doubleArg();
      ArgumentBuilder var62 = argument("z", var68).executes(var0 -> {
         String var13 = StringArgumentType.getString(var0, "waypoint");
         double var14x = DoubleArgumentType.getDouble(var0, "x");
         double var16 = DoubleArgumentType.getDouble(var0, "y");
         double var18x = DoubleArgumentType.getDouble(var0, "z");
         if (StringArgumentType.getString(var0, "add/del").equalsIgnoreCase("add")) {
            LastDeathManager var35 = Managers.lastDeathManager;
            String var55 = var13;
            if (var35.method730(var55)) {
               HachimiHelper2.setValue1848("Waypoint already exist!");
               return 0;
            }

            HachimiHelper2.setValue55("Added waypoint with name §s" + var13);
            LastDeathManager var39 = Managers.lastDeathManager;
            Helper25 var56;
            String var69 = var13;
            String var73;
            if (MINECRAFTCLIENT.isInSingleplayer()) {
               var73 = "Singleplayer";
            } else {
               var73 = Managers.singleplayerManager.getString81();
            }

            int var6 = Helper139.method76();
            double var7 = var14x;
            double var9 = var16;
            double var11 = var18x;
            var56 = new Helper25(var69, var73, var6, var7, var9, var11);
            var39.setValue724(var56);
         }

         return 1;
      });
      ArgumentBuilder var48 = var47.then(var62);
      ArgumentBuilder var37 = var36.then(var48);
      ArgumentBuilder var30 = ((RequiredArgumentBuilder)var27.then(var37)).executes(var0 -> {
         label28: {
            String var5 = StringArgumentType.getString(var0, "waypoint");
            String var6 = StringArgumentType.getString(var0, "add/del");
            if (!var6.equalsIgnoreCase("remove") && !var6.equalsIgnoreCase("del")) {
               if (!var6.equalsIgnoreCase("delete")) {
                  return 1;
               }

               LastDeathManager var38 = Managers.lastDeathManager;
               String var40 = var5;
               boolean var39 = var38.method730(var40);
               if (!var39) {
                  break label28;
               }
            } else {
               LastDeathManager var16 = Managers.lastDeathManager;
               String var35 = var5;
               boolean var17 = var16.method730(var35);
               if (!var17) {
                  break label28;
               }
            }

            HachimiHelper2.setValue55("Removed waypoint with name §c" + var5);
            LastDeathManager var23x = Managers.lastDeathManager;
            String var37x = var5;
            boolean var24x = var23x.method729(var37x);
            return 1;
         }

         HachimiHelper2.setValue1848("Waypoint does not exist!");
         return 0;
      });
      ArgumentBuilder var18 = ((RequiredArgumentBuilder)var15.then(var30)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide waypoint name!");
         return 1;
      });
      ArgumentBuilder var12 = ((LiteralArgumentBuilder)var1.then(var18)).executes(var1x -> {
         HachimiHelper2.setValue1848("Invalid usage! Usage: " + this.getUsage());
         return 1;
      });
   }
}
