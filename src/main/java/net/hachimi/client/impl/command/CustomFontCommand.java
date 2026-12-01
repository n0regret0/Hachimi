package net.hachimi.client.impl.command;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.hachimi.client.Hachimi;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.api.config.ClientConfiguration;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.HachimiclientHelper2;
import net.minecraft.command.CommandSource;

public class CustomFontCommand extends Command {
   public CustomFontCommand() {
      super("CustomFont", "Sets the client font", literal("customfont"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      StringArgumentType var10 = StringArgumentType.string();
      ArgumentBuilder var9 = argument("font name", var10).executes(var0 -> {
         String var6x = StringArgumentType.getString(var0, "font name");
         if (!var6x.equalsIgnoreCase("verdana")) {
            if (var6x.equalsIgnoreCase("verdana.ttf")) {
               String var66 = "assets/hachimiclient/font/verdana.ttf";
               HachimiclientHelper2.string = var66;
               HachimiclientHelper2.execute1790();
               ClientConfiguration var67 = Hachimi.CONFIG;
               var67.execute61();
               String var68 = var6x;
               String var69 = "Set client font to " + var68 + "!";
               HachimiHelper2.setValue55(var69);
               return 0;
            }

            String var37;
            if (var6x.endsWith(".ttf")) {
               var37 = var6x;
            } else {
               var37 = var6x + ".ttf";
            }

            String var7 = var37;
            Object[] var47 = new Object[2];
            Path var64 = Hachimi.CONFIG.getPath66().toAbsolutePath();
            var47[0] = var64;
            String var65 = var7;
            var47[1] = var65;
            String var8 = String.format("%s/%s", var47);
            String var19 = var8;
            String[] var49 = new String[0];
            Path var20 = Path.of(var19, var49);
            LinkOption[] var51 = new LinkOption[0];
            if (!Files.exists(var20, var51)) {
               HachimiHelper2.setValue1848("Could not find font file: " + var7);
               return 0;
            } else {
               HachimiclientHelper2.string = var8;
               HachimiclientHelper2.execute1790();
               Hachimi.CONFIG.execute61();
               HachimiHelper2.setValue55("Set client font to " + var6x + "!");
               return 0;
            }
         } else {
            String var32 = "assets/hachimiclient/font/verdana.ttf";
            HachimiclientHelper2.string = var32;
            HachimiclientHelper2.execute1790();
            ClientConfiguration var33 = Hachimi.CONFIG;
            var33.execute61();
            String var34 = var6x;
            String var35 = "Set client font to " + var34 + "!";
            HachimiHelper2.setValue55(var35);
            return 0;
         }
      });
      ArgumentBuilder var6 = var1.then(var9);
   }
}
