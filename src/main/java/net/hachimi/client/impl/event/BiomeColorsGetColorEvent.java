package net.hachimi.client.impl.event;

import java.awt.Color;
import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.world.biome.ColorResolver;

@Cancelable
public class BiomeColorsGetColorEvent extends Event {
   private final ColorResolver colorResolver;
   private Color color;

   public BiomeColorsGetColorEvent(ColorResolver var1) {
      this.colorResolver = var1;
   }

   public ColorResolver getColorResolver367() {
      return this.colorResolver;
   }

   public void setValue354(Color var1) {
      this.color = var1;
   }

   public Color getColor368() {
      return this.color;
   }

   public int method76() {
      return this.color.getRGB();
   }
}
