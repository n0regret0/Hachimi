package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.ArrayList;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.init.Managers;
import net.hachimi.client.util.HachimiHelper2;
import net.minecraft.command.CommandSource;

public class ModulesCommand extends Command {
   private static final String a = " §7Modules:§f ";

   public ModulesCommand() {
      super("Modules", "Displays all client modules", literal("modules"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         ArrayList var1x = new ArrayList();
         ArrayList var3 = var1x;

         for (Module var5 : Managers.manager2.getList530()) {
            String var31;
            if (var5 instanceof Toggle && ((Toggle)var5).isFlag84()) {
               var31 = "§s";
            } else {
               var31 = "§f";
            }

            String var6 = var31;
            ArrayList var23 = var3;
            String var33 = var6;
            String var39 = var5.getName();
            String var34 = var33 + var39;
            boolean var24 = var23.add(var34);
         }

         ArrayList var37 = var3;
         HachimiHelper2.setValue57(a + String.join(", ", var37));
         return 1;
      });
   }
}
