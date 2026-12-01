package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.render.Camera;

@Cancelable
public class WorldRenderer2IsThirdPersonEvent extends Event {
   public Camera camera;

   public WorldRenderer2IsThirdPersonEvent(Camera var1) {
      this.camera = var1;
   }

   public Camera getCamera351() {
      return this.camera;
   }
}
