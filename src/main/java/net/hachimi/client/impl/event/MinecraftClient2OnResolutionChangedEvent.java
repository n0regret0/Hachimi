package net.hachimi.client.impl.event;

import net.hachimi.eventbus.event.Event;
import net.minecraft.client.util.Window;

public class MinecraftClient2OnResolutionChangedEvent extends Event {
   private final Window window;

   public MinecraftClient2OnResolutionChangedEvent(Window var1) {
      this.window = var1;
   }

   public Window getWindow352() {
      return this.window;
   }
}
