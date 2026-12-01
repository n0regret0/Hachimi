package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.module.Module;
import net.hachimi.client.api.module.Toggle;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper3;
import net.minecraft.command.CommandSource;
import net.minecraft.util.Formatting;

public class DrawnCommand extends Command {
   public DrawnCommand() {
      super("Drawn", "Toggles the drawn state of the module", literal("drawn"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper3 var13 = ListSuggestionsHelper3.method47();
      ArgumentBuilder var11 = argument("module", var13).executes(var0 -> {
         Module var5 = ListSuggestionsHelper3.method48(var0, "module");
         if (var5 instanceof Toggle var6) {
            boolean var20;
            if (!var6.isHidden()) {
               var20 = true;
            } else {
               var20 = false;
            }

            boolean var7 = var20;
            Toggle var15 = var6;
            boolean var22 = var7;
            var15.setHidden(var22);
            String var17 = var5.getName();
            String var26;
            if (var7) {
               var26 = "§chidden§f";
            } else {
               var26 = "§svisible§f";
            }

            String var29 = String.valueOf(Formatting.RESET);
            String var36 = var29;
            String var37 = var26;
            String var38 = var17;
            HachimiHelper2.setValue55("§7" + var38 + "§f is now " + var37 + var36 + " in the Hud");
         }

         return 1;
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var0 -> {
         HachimiHelper2.setValue1848("Must provide module to draw!");
         return 1;
      });
   }
}
