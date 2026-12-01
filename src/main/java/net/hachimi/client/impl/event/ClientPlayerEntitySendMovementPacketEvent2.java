package net.hachimi.client.impl.event;

import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.eventbus.annotation.Cancelable;

@Cancelable
public class ClientPlayerEntitySendMovementPacketEvent2 extends EntityEvent {
   public ClientPlayerEntitySendMovementPacketEvent2(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      super(var1, var3, var5, var7, var8, var9);
   }
}
