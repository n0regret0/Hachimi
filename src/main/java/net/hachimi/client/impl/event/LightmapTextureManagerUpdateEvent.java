package net.hachimi.client.impl.event;

import java.awt.Color;
import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class LightmapTextureManagerUpdateEvent extends Event {
   private Color color;

   public Color getColor368() {
      return this.color;
   }

   public void setValue354(Color var1) {
      this.color = var1;
   }
}
