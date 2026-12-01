package net.hachimi.client.impl.event.network;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.DrawContext;

public class PacketEvent extends Event {
   private final DrawContext drawContext;

   public PacketEvent(DrawContext var1) {
      this.drawContext = var1;
   }

   public DrawContext getDrawContext386() {
      return this.drawContext;
   }
}
