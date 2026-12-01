package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;

@Cancelable
public class ChatHudDrawTextWithShadowHookEvent2 extends Event {
   private final Visible chatHudLine_Visible;
   private double doubleVal;
   private boolean flag;

   public ChatHudDrawTextWithShadowHookEvent2(Visible var1) {
      this.chatHudLine_Visible = var1;
   }

   public double method138() {
      return this.doubleVal;
   }

   public void setValue359(double var1) {
      this.doubleVal = var1;
   }

   public void setValue85(boolean var1) {
      this.flag = var1;
   }

   public Visible getChatHudLine$Visible389() {
      return this.chatHudLine_Visible;
   }

   public boolean isFlag84() {
      return this.flag;
   }
}
