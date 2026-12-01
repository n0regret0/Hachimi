package net.hachimi.client.impl.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.hachimi.client.api.command.Command;
import net.hachimi.client.impl.module.UI;
import net.hachimi.client.util.HachimiHelper2;
import net.hachimi.client.util.MouseClickedHelper3;
import net.minecraft.command.CommandSource;

public class ResetGuiCommand extends Command {
   public ResetGuiCommand() {
      super("ResetGui", "Resets gui frames", literal("resetgui"));
   }

   @Override
   public void buildCommand(LiteralArgumentBuilder<CommandSource> var1) {
      ArgumentBuilder var4 = var1.executes(var0 -> {
         float var4x = 15.0F;

         for (MouseClickedHelper3 var6 : UI.clickGuiScreen.getCategoryFrames()) {
            MouseClickedHelper3 var15 = var6;
            float var2 = var4x;
            var15.setPos(var2, 15.0F);
            float var16 = var4x;
            float var23 = var6.getWidth() + 2.0F;
            var4x = var16 + var23;
         }

         HachimiHelper2.setValue55("Reset clickgui screen");
         return 1;
      });
   }
}
