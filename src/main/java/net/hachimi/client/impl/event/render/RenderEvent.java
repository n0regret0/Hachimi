package net.hachimi.client.impl.event.render;

import java.awt.Color;
import net.hachimi.eventbus.event.Event;

public class RenderEvent extends Event {
   private int intVal;

   public int method76() {
      return this.intVal;
   }

   public void setValue354(Color var1) {
      int var4 = var1.getRGB();
      this.intVal = var4;
   }

   public void setValue83(int var1) {
      this.intVal = var1;
   }
}
