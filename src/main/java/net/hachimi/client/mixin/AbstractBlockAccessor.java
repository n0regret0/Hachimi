package net.hachimi.client.mixin;

import net.minecraft.block.AbstractBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractBlock.class)
public interface AbstractBlockAccessor {
   @Accessor("slipperiness")
   @Mutable
   void setSlipperiness(float var1);

   @Accessor("collidable")
   boolean isCollidable();
}
