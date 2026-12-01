package net.hachimi.client.mixin;

import net.minecraft.entity.effect.StatusEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(StatusEffectInstance.class)
public interface StatusEffectInstanceAccessor {
   @Accessor("duration")
   @Mutable
   void setDuration(int var1);

   @Accessor("duration")
   int getDuration();
}
