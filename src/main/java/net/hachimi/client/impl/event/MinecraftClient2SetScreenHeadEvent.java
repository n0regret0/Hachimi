package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.screen.Screen;

@Cancelable
public class MinecraftClient2SetScreenHeadEvent extends Event {
   private final Screen screen;

   public MinecraftClient2SetScreenHeadEvent(Screen var1) {
      this.screen = var1;
   }

   public Screen getScreen353() {
      return this.screen;
   }
}
