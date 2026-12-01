package net.hachimi.client.impl.event;

import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.eventbus.annotation.Cancelable;

@Cancelable
public class ClientPlayerEntitySendMovementPacketEvent3 extends EntityEvent {
   public ClientPlayerEntitySendMovementPacketEvent3() {
      super(0.0, 0.0, 0.0, 0.0F, 0.0F, false);
   }

   public ClientPlayerEntitySendMovementPacketEvent3(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      super(var1, var3, var5, var7, var8, var9);
   }
}
