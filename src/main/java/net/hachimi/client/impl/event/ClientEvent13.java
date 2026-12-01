package net.hachimi.client.impl.event;

import net.hachimi.client.impl.event.entity.EntityEvent;
import net.hachimi.eventbus.annotation.Cancelable;

@Cancelable
public class ClientEvent13 extends EntityEvent {
   public ClientEvent13(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      super(var1, var3, var5, var7, var8, var9);
   }
}
