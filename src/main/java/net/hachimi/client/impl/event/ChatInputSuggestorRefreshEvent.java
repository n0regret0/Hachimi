package net.hachimi.client.impl.event;

import com.mojang.brigadier.CommandDispatcher;
import net.hachimi.eventbus.event.Event;
import net.minecraft.command.CommandSource;

public class ChatInputSuggestorRefreshEvent extends Event {
   private CommandDispatcher commandDispatcher;
   private CommandSource commandSource;
   private String string;

   public String getString81() {
      return this.string;
   }

   public void setValue55(String var1) {
      this.string = var1;
   }

   public CommandSource getCommandSource401() {
      return this.commandSource;
   }

   public void setValue402(CommandSource var1) {
      this.commandSource = var1;
   }

   public void setValue403(CommandDispatcher var1) {
      this.commandDispatcher = var1;
   }

   public CommandDispatcher getCommandDispatcher404() {
      return this.commandDispatcher;
   }
}
