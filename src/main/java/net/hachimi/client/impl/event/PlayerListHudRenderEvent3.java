package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;

@Cancelable
public class PlayerListHudRenderEvent3 extends ClientEvent12 {
   private final String string;

   public PlayerListHudRenderEvent3(String var1) {
      this.string = var1;
   }

   public String getString81() {
      return this.string;
   }
}
