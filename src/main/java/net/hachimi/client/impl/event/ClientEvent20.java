package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.client.network.AbstractClientPlayerEntity;

@Cancelable
public class ClientEvent20 extends Event {
   private final AbstractClientPlayerEntity abstractClientPlayerEnti;
   private float floatVal;
   private float floatVal1;

   public ClientEvent20(AbstractClientPlayerEntity var1) {
      this.abstractClientPlayerEnti = var1;
   }

   public AbstractClientPlayerEntity method430() {
      return this.abstractClientPlayerEnti;
   }

   public float method137() {
      return this.floatVal;
   }

   public void setValue358(float var1) {
      this.floatVal = var1;
   }

   public float method363() {
      return this.floatVal1;
   }

   public void setValue364(float var1) {
      this.floatVal1 = var1;
   }
}
