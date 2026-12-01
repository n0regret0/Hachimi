package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.DrawContext;

@Cancelable
public class ChatScreenRenderEvent extends Event {
   private final DrawContext drawContext;
   private final float floatVal;
   private final float floatVal1;

   public ChatScreenRenderEvent(DrawContext var1, float var2, float var3) {
      this.drawContext = var1;
      this.floatVal = var2;
      this.floatVal1 = var3;
   }

   public DrawContext getDrawContext386() {
      return this.drawContext;
   }

   public float method137() {
      return this.floatVal;
   }

   public float method363() {
      return this.floatVal1;
   }
}
