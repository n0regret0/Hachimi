package net.hachimi.client.mixin;

import net.minecraft.entity.LimbAnimator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LimbAnimator.class)
public interface LimbAnimatorAccessor {
   @Accessor("pos")
   float hookGetPos();

   @Accessor("pos")
   void hookSetPos(float var1);

   @Accessor("speed")
   float hookGetSpeed();

   @Accessor("speed")
   void hookSetSpeed(float var1);
}
