package net.hachimi.client.impl.event;

import net.hachimi.client.impl.event.network.PacketEvent;
import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

@Cancelable
public class InGameHudRenderHeldItemTooltipEvent extends PacketEvent {
   private int intVal;
   private int intVal1;
   private Text text;

   public InGameHudRenderHeldItemTooltipEvent(DrawContext var1) {
      super(var1);
   }

   public InGameHudRenderHeldItemTooltipEvent(DrawContext var1, Text var2) {
      super(var1);
      this.text = var2;
   }

   public Text getText391() {
      return this.text;
   }

   public boolean isFlag84() {
      boolean var5;
      if (this.intVal != 0) {
         if (this.intVal1 != 0) {
            var5 = true;
         } else {
            var5 = false;
         }
      } else {
         var5 = false;
      }

      return var5;
   }

   public int method76() {
      return this.intVal;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }

   public int method77() {
      return this.intVal1;
   }

   public void setValue199(int var1) {
      this.intVal1 = var1;
   }
}
