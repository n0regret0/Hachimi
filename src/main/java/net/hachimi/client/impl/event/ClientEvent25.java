package net.hachimi.client.impl.event;

import java.awt.Color;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.math.Vec3d;

public class ClientEvent25 extends Event {
   private Color color;

   public Color getColor368() {
      return this.color;
   }

   public Vec3d getVec3d349() {
      double var13 = this.color.getRed() / 255.0;
      double var20 = this.color.getGreen() / 255.0;
      double var27 = this.color.getBlue() / 255.0;
      return new Vec3d(var13, var20, var27);
   }

   public int method76() {
      return this.color.getRGB();
   }

   public void setValue354(Color var1) {
      this.color = var1;
   }
}
