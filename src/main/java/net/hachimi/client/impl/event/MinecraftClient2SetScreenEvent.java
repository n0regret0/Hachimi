package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.gui.screen.Screen;

public class MinecraftClient2SetScreenEvent extends Event {
   private final Screen screen;

   public MinecraftClient2SetScreenEvent(Screen var1) {
      this.screen = var1;
   }

   public Screen getScreen353() {
      return this.screen;
   }
}
