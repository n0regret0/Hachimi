package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.entity.projectile.FireworkRocketEntity;

@Cancelable
public class FireworkRocketEntityTickEvent extends Event {
   private final FireworkRocketEntity fireworkRocketEntity;

   public FireworkRocketEntityTickEvent(FireworkRocketEntity var1) {
      this.fireworkRocketEntity = var1;
   }

   public FireworkRocketEntity getFireworkRocketEntity375() {
      return this.fireworkRocketEntity;
   }
}
