package net.hachimi.client.impl.event;

import net.hachimi.client.init.Managers;
import net.hachimi.eventbus.annotation.Cancelable;
import net.minecraft.network.packet.Packet;

@Cancelable
public class ClientConnectionSendImmediatelyEvent extends ClientEvent14 {
   private final boolean flag;

   public ClientConnectionSendImmediatelyEvent(Packet<?> var1) {
      super(var1);
      boolean var7 = Managers.singleplayerManager.method618(var1);
      this.flag = var7;
   }

   public boolean isFlag84() {
      return this.flag;
   }
}
