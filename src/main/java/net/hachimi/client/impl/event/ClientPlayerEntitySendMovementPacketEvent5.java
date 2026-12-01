package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.StageEvent;

public class ClientPlayerEntitySendMovementPacketEvent5 extends StageEvent {
   private float floatVal;
   private float floatVal1;

   public float method137() {
      return this.floatVal;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public float method363() {
      return this.floatVal1;
   }

   public void setValue364(float var1) {
      this.floatVal1 = var1;
   }
}
