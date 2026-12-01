package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;

@Cancelable
public class ClientPlayNetworkHandlerOnPlayerPosiEvent extends Event {
   private float floatVal = 0.0F / 0.0F;
   private float floatVal1 = 0.0F / 0.0F;

   public float method137() {
      return this.floatVal;
   }

   public float method363() {
      return this.floatVal1;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public void setValue364(float var1) {
      this.floatVal1 = var1;
   }
}
