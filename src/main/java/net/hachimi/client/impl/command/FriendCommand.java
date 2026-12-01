package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Collection;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.enums.FRIENDEnum;
import net.hachimi.client.impl.manager.MsgManager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper4;
import net.minecraft.command.CommandSource;

public class FriendCommand extends Command {
   public FriendCommand() {
      super("Friend", "Adds/Removes a friend from the player list", literal("friend"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      StringArgumentType var21 = StringArgumentType.string();
      RequiredArgumentBuilder var14 = argument("add/del", var21);
      String[] var23 = new String[]{"add", "del", "delete", "remove", "list"};
      SuggestionProvider var24 = suggest(var23);
      RequiredArgumentBuilder var15 = var14.suggests(var24);
      ListSuggestionsHelper4 var31 = ListSuggestionsHelper4.method49();
      ArgumentBuilder var28 = argument("friend_name", var31).executes(var0 -> {
         String var5 = ListSuggestionsHelper4.method50(var0, "friend_name");
         String var6 = StringArgumentType.getString(var0, "add/del");
         if (var6.equalsIgnoreCase("add")) {
            MsgManager var28x = Managers.msgManager;
            String var50 = var5;
            if (var28x.method58(var50)) {
               HachimiHelper2.setValue1848("Player is already friended!");
               return 0;
            } else {
               HachimiHelper2.setValue55("Added friend with name §s" + var5);
               MsgManager var35 = Managers.msgManager;
               String var52 = var5;
               var35.setValue55(var52);
               return 1;
            }
         } else {
            label42: {
               if (!var6.equalsIgnoreCase("remove") && !var6.equalsIgnoreCase("del")) {
                  if (!var6.equalsIgnoreCase("delete")) {
                     return 1;
                  }

                  MsgManager var53 = Managers.msgManager;
                  String var55 = var5;
                  boolean var54 = var53.method58(var55);
                  if (!var54) {
                     break label42;
                  }
               } else {
                  MsgManager var18x = Managers.msgManager;
                  String var47 = var5;
                  boolean var19 = var18x.method58(var47);
                  if (!var19) {
                     break label42;
                  }
               }

               HachimiHelper2.setValue55("Removed friend with name §c" + var5);
               MsgManager var22 = Managers.msgManager;
               String var48 = var5;
               FRIENDEnum var23x = var22.method569(var48);
               return 1;
            }

            HachimiHelper2.setValue1848("Player is not friended!");
            return 0;
         }
      });
      ArgumentBuilder var18 = ((RequiredArgumentBuilder)var15.then(var28)).executes(var0 -> {
         if (StringArgumentType.getString(var0, "add/del").equalsIgnoreCase("list")) {
            if (Managers.msgManager.getCollection564().isEmpty()) {
               HachimiHelper2.setValue1848("No friends in list!");
               return 0;
            } else {
               Collection var29 = Managers.msgManager.getCollection564();
               HachimiHelper2.setValue55("§7Friends: §f" + String.join(", ", var29));
               return 1;
            }
         } else {
            HachimiHelper2.setValue1848("Must provide player to friend!");
            return 1;
         }
      });
      ArgumentBuilder var12 = ((LiteralArgumentBuilder)var1.then(var18)).executes(var1x -> {
         HachimiHelper2.setValue1848("Invalid usage! Usage: " + this.getUsage());
         return 1;
      });
   }
}
