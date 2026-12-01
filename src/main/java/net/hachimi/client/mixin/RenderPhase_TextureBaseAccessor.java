package net.hachimi.client.mixin;

import java.util.Optional;
import net.minecraft.client.render.RenderPhase.TextureBase;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(TextureBase.class)
public interface RenderPhase_TextureBaseAccessor {
   @Invoker("getId")
   Optional<Identifier> hookGetId();
}
