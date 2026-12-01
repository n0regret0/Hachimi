package net.hachimi.client.impl.event;

import net.hachimi.client.impl.event.network.PacketEvent;
import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.client.gui.DrawContext;

@Cancelable
public class InGameOverlayRendererRenderFireOverlEvent2 extends PacketEvent {
   public InGameOverlayRendererRenderFireOverlEvent2(DrawContext var1) {
      super(var1);
   }
}
