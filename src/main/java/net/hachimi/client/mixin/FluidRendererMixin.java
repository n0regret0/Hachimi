package net.hachimi.client.mixin;

import net.minecraft.client.render.block.FluidRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;

@Mixin(value = FluidRenderer.class, priority = 2147483647)
public class FluidRendererMixin {
   @ModifyVariable(method = "render", at = @At(value = "CONSTANT", args = "intValue=16", ordinal = 0, shift = Shift.BEFORE), ordinal = 0)
   private int hookI(int var1) {
      return var1;
   }
}
