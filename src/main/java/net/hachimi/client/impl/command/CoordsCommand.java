package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.text.DecimalFormat;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.ListSuggestionsHelper4;
import net.minecraft.command.CommandSource;

public class CoordsCommand extends Command {
   public CoordsCommand() {
      super("Coords", "Sends player coordinates", literal("coords"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ListSuggestionsHelper4 var14 = ListSuggestionsHelper4.method49();
      ArgumentBuilder var11 = argument("player", var14).executes(var1x -> {
         String var8x = ListSuggestionsHelper4.method50(var1x, "player");
         String var13 = this.getCoords();
         HachimiHelper2.setValue1315("w " + var8x + " " + var13);
         return 1;
      });
      ArgumentBuilder var8 = ((LiteralArgumentBuilder)var1.then(var11)).executes(var1x -> {
         Clipboard var4 = Toolkit.getDefaultToolkit().getSystemClipboard();
         String var14x = this.getCoords();
         StringSelection var7 = new StringSelection(var14x);
         StringSelection var5 = var7;
         Clipboard var8x = var4;
         StringSelection var12 = var5;
         Object var15 = null;
         var8x.setContents(var12, (ClipboardOwner)var15);
         HachimiHelper2.setValue55("Copied player coordinates to clipboard!");
         return 1;
      });
   }

   public String getCoords() {
      DecimalFormat var1 = new DecimalFormat("0.0");
      DecimalFormat var5 = var1;
      double var6 = MINECRAFTCLIENT.player.getX();
      double var8 = MINECRAFTCLIENT.player.getY();
      double var10 = MINECRAFTCLIENT.player.getZ();
      DecimalFormat var24 = var5;
      double var27 = var6;
      String var25 = var24.format(var27);
      DecimalFormat var29 = var5;
      double var32 = var8;
      String var30 = var29.format(var32);
      DecimalFormat var34 = var5;
      double var36 = var10;
      String var35 = var34.format(var36);
      return var25 + ", " + var30 + ", " + var35;
   }
}
