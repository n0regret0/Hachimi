package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.DrawContext;

@Cancelable
public class InGameHudRenderCrosshairEvent extends Event {
   private final DrawContext drawContext;

   public InGameHudRenderCrosshairEvent(DrawContext var1) {
      this.drawContext = var1;
   }

   public DrawContext getDrawContext386() {
      return this.drawContext;
   }
}
