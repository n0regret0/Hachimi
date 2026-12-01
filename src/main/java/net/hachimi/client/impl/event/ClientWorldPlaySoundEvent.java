package net.hachimi.client.impl.event;

import net.hachimi.eventbus.annotation.Cancelable;
import net.hachimi.eventbus.event.Event;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.Vec3d;

@Cancelable
public class ClientWorldPlaySoundEvent extends Event {
   private final Vec3d vec3d;
   private final SoundEvent soundEvent;
   private final SoundCategory soundCategory;

   public ClientWorldPlaySoundEvent(Vec3d var1, SoundEvent var2, SoundCategory var3) {
      this.vec3d = var1;
      this.soundEvent = var2;
      this.soundCategory = var3;
   }

   public Vec3d getVec3d349() {
      return this.vec3d;
   }

   public SoundEvent getSoundEvent435() {
      return this.soundEvent;
   }

   public SoundCategory getSoundCategory436() {
      return this.soundCategory;
   }
}
