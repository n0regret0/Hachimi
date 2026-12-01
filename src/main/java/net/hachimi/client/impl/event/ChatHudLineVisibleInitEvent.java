package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;

public class ChatHudLineVisibleInitEvent extends Event {
   private final Visible chatHudLine_Visible;
   private final double doubleVal;

   public ChatHudLineVisibleInitEvent(Visible var1, double var2) {
      this.chatHudLine_Visible = var1;
      this.doubleVal = var2;
   }

   public Visible getChatHudLine$Visible389() {
      return this.chatHudLine_Visible;
   }

   public double method138() {
      return this.doubleVal;
   }
}
