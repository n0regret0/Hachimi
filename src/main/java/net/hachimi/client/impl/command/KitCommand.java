package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.manager.Manager;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.Helper4;
import net.hachimi.client.util.Helper5;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class KitCommand extends Command {
   public KitCommand() {
      super("Kit", "Save, load, and manage inventory kits", literal("kit"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      LiteralArgumentBuilder var19 = literal("save");
      StringArgumentType var68 = StringArgumentType.word();
      ArgumentBuilder var47 = argument("name", var68).executes(var0 -> {
         String var7x = StringArgumentType.getString(var0, "name");
         Manager var14 = Managers.manager;
         String var47x = var7x;
         if (var14.method552(var47x) != null) {
            Manager var17x = Managers.manager;
            String var48 = var7x;
            var17x.setValue551(var48);
            HachimiHelper2.setValue55("§7Kit §s" + var7x + "§7 overwritten.");
         }

         HashMap var20 = new HashMap();
         HashMap var9x = var20;

         for (int var10 = 0; var10 < 36; var10++) {
            PlayerInventory var38x = MINECRAFTCLIENT.player.getInventory();
            int var53 = var10;
            ItemStack var11x = var38x.getStack(var53);
            if (!var11x.isEmpty()) {
               DefaultedRegistry var42x = Registries.ITEM;
               Item var55 = var11x.getItem();
               Identifier var12 = var42x.getId(var55);
               HashMap var44 = var9x;
               Integer var57 = var10;
               String var61x = var12.toString();
               int var62 = var11x.getCount();
               Helper5 var59 = new Helper5(var61x, var62);
               Object var45 = var44.put(var57, var59);
            }
         }

         String var58 = var7x;
         HashMap var60 = var9x;
         Helper4 var23 = new Helper4(var58, var60);
         Helper4 var63 = var23;
         Manager var24 = Managers.manager;
         Helper4 var50 = var63;
         var24.setValue549(var50);
         Managers.manager.execute557();
         if (Managers.manager.getHelper4555() != null) {
            String var30 = Managers.manager.getHelper4555().string;
            String var51 = var7x;
            if (var30.equalsIgnoreCase(var51)) {
               Manager var32 = Managers.manager;
               Helper4 var52 = var63;
               var32.setValue554(var52);
            }
         } else {
            Manager var64 = Managers.manager;
            Helper4 var65 = var63;
            var64.setValue554(var65);
         }

         HachimiHelper2.setValue55("§7Kit §s" + var7x + "§7 saved successfully.");
         return 1;
      });
      ArgumentBuilder var22 = ((LiteralArgumentBuilder)var19.then(var47)).executes(var0 -> {
         HachimiHelper2.setValue1848("Usage: .kit save <name>");
         return 0;
      });
      ArgumentBuilder var7 = var1.then(var22);
      LiteralArgumentBuilder var25 = literal("load");
      StringArgumentType var72 = StringArgumentType.word();
      ArgumentBuilder var54 = argument("name", var72).suggests((var0, var1x) -> {
         Managers.manager.getList556().forEach(var1xx -> {
            String var5 = var1xx.string;
            SuggestionsBuilder var4 = var1x.suggest(var5);
         });
         return var1x.buildFuture();
      }).executes(var0 -> {
         String var5 = StringArgumentType.getString(var0, "name");
         Manager var7x = Managers.manager;
         String var15x = var5;
         if (var7x.method553(var15x)) {
            HachimiHelper2.setValue55("§7Kit §s" + var5 + "§7 loaded.");
         } else {
            HachimiHelper2.setValue1848("Kit §s" + var5 + "§c not found.");
         }

         return 1;
      });
      ArgumentBuilder var28 = ((LiteralArgumentBuilder)var25.then(var54)).executes(var0 -> {
         HachimiHelper2.setValue1848("Usage: .kit load <name>");
         return 0;
      });
      ArgumentBuilder var9 = var1.then(var28);
      LiteralArgumentBuilder var31 = literal("delete");
      StringArgumentType var77 = StringArgumentType.word();
      ArgumentBuilder var61 = argument("name", var77).suggests((var0, var1x) -> {
         Managers.manager.getList556().forEach(var1xx -> {
            String var5 = var1xx.string;
            SuggestionsBuilder var4 = var1x.suggest(var5);
         });
         return var1x.buildFuture();
      }).executes(var0 -> {
         String var5 = StringArgumentType.getString(var0, "name");
         Manager var8 = Managers.manager;
         String var27 = var5;
         if (var8.method552(var27) == null) {
            HachimiHelper2.setValue1848("Kit §s" + var5 + "§c not found.");
            return 0;
         }

         if (Managers.manager.getHelper4555() != null) {
            String var18 = Managers.manager.getHelper4555().string;
            String var28x = var5;
            if (var18.equalsIgnoreCase(var28x)) {
               Manager var20 = Managers.manager;
               Object var29 = null;
               var20.setValue554((Helper4)var29);
            }
         }

         Manager var21 = Managers.manager;
         String var30 = var5;
         var21.setValue551(var30);
         Managers.manager.execute557();
         HachimiHelper2.setValue55("§7Kit §s" + var5 + "§7 deleted.");
         return 1;
      });
      ArgumentBuilder var34 = ((LiteralArgumentBuilder)var31.then(var61)).executes(var0 -> {
         HachimiHelper2.setValue1848("Usage: .kit delete <name>");
         return 0;
      });
      ArgumentBuilder var11 = var1.then(var34);
      ArgumentBuilder var38 = literal("list").executes(var0 -> {
         List<Helper4> var4 = Managers.manager.getList556();
         if (var4.isEmpty()) {
            HachimiHelper2.setValue55("§7No kits saved.");
            return 1;
         }

         ArrayList var15x = new ArrayList();
         ArrayList var5 = var15x;

         for (Helper4 var7x : var4) {
            Helper4 var23 = var7x;
            Helper4 var33 = Managers.manager.getHelper4555();
            boolean var8 = var23.equals(var33);
            ArrayList var25x = var5;
            String var41;
            if (var8) {
               var41 = "§a" + var7x.string + " §7(Loaded)";
            } else {
               var41 = "§s" + var7x.string;
            }

            boolean var26 = var25x.add(var41);
         }

         ArrayList var40 = var5;
         HachimiHelper2.setValue55("§sSaved Kits: §7" + String.join("§7, ", var40));
         return 1;
      });
      ArgumentBuilder var13 = var1.then(var38);
      ArgumentBuilder var42 = literal("unload").executes(var0 -> {
         if (Managers.manager.getHelper4555() == null) {
            HachimiHelper2.setValue55("§7No kit is currently loaded.");
            return 1;
         } else {
            Manager var5 = Managers.manager;
            Object var2 = null;
            var5.setValue554((Helper4)var2);
            HachimiHelper2.setValue55("§7Kit unloaded.");
            return 1;
         }
      });
      ArgumentBuilder var15 = var1.then(var42);
      ArgumentBuilder var17 = var1.executes(var0 -> {
         HachimiHelper2.setValue55("§sKit Commands:");
         HachimiHelper2.setValue55("§7.kit save <name> §8— Save current inventory");
         HachimiHelper2.setValue55("§7.kit load <name> §8— Load kit for ChestStealer");
         HachimiHelper2.setValue55("§7.kit delete <name> §8— Delete a kit");
         HachimiHelper2.setValue55("§7.kit list §8— List all saved kits");
         HachimiHelper2.setValue55("§7.kit unload §8— Unload current kit");
         return 1;
      });
   }
}
