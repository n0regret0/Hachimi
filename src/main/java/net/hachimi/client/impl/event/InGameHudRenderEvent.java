package net.hachimi.client.impl.event;

import net.hachimi.client.impl.event.network.PacketEvent;
import net.minecraft.client.gui.DrawContext;

public class InGameHudRenderEvent extends PacketEvent {
   private final float floatVal;

   public InGameHudRenderEvent(DrawContext var1, float var2) {
      super(var1);
      this.floatVal = var2;
   }

   public float method137() {
      return this.floatVal;
   }
}
