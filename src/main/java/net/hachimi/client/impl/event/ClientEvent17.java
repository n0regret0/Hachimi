package net.hachimi.client.impl.event;

import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.hachimi.eventbus.event.Event;

public class ClientEvent17 extends Event {
   private final Object2ObjectLinkedOpenHashMap object2ObjectLinkedOpenH;

   public ClientEvent17(Object2ObjectLinkedOpenHashMap var1) {
      this.object2ObjectLinkedOpenH = var1;
   }

   public Object2ObjectLinkedOpenHashMap method423() {
      return this.object2ObjectLinkedOpenH;
   }
}
