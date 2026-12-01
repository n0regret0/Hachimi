package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.util.StringHelper;
import org.apache.commons.lang3.StringUtils;

@Cancelable
public class ClientEvent10 extends Event {
   private final String string;

   public ClientEvent10(String var1) {
      this.string = var1;
   }

   public String getString81() {
      String var4 = this.string;
      return this.method387(var4);
   }

   private String method387(String var1) {
      return StringHelper.truncateChat(StringUtils.normalizeSpace(var1.trim()));
   }
}
