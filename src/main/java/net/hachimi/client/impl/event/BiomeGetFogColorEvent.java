package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;

@Cancelable
public class BiomeGetFogColorEvent extends ClientEvent25 {
   private final float floatVal;

   public BiomeGetFogColorEvent(float var1) {
      this.floatVal = var1;
   }

   public float method137() {
      return this.floatVal;
   }
}
